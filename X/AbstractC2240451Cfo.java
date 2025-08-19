package X;

import Y.ACListenerS114S0300000_48;
import android.content.Context;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2240451Cfo implements InterfaceC2240611Cg4 {
    public final Context LIZ;
    public final InterfaceC194722110b LIZIZ;
    public AlertDialog LIZJ;
    public BaseNotice LIZLLL;
    public INoticeMobParams LJ;
    public int LJFF;
    public boolean LJI;

    @Override // X.InterfaceC2240611Cg4
    public abstract String LIZJ();

    public abstract void LJFF(Boolean bool);

    public abstract void LJI();

    public abstract CharSequence[] LJII();

    public abstract int LJIIIIZZ();

    public abstract InterfaceC2240471Cfq LJIIIZ();

    public abstract boolean LJIIJ();

    @Override // X.InterfaceC2240611Cg4
    public final void LIZLLL() {
        AlertDialog alertDialog;
        AlertDialog alertDialog2 = this.LIZJ;
        if (alertDialog2 != null && alertDialog2.isShowing() && (alertDialog = this.LIZJ) != null) {
            alertDialog.dismiss();
        }
    }

    public final String LJ() {
        int i;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (C2240661Cg9.LJIIIIZZ(this.LIZLLL)) {
            i = R.string.__res_0x7f112315;
        } else {
            i = R.string.__res_0x7f11230c;
        }
        String string = applicationContext.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void LJIIJJI(Observable<C20461814vF> observer) throws Throwable {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (LJIIJ()) {
            Context context = this.LIZ;
            DmtToast.makeNegativeToast(context, context.getResources().getString(R.string.__res_0x7f110af3)).show();
        } else if (!NetworkUtils.isNetworkAvailable(this.LIZ)) {
            DmtToast.makeNegativeToast(this.LIZ, R.string.network_unavailable).show();
        } else {
            Single.fromObservable(observer).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C20461814vF>() { // from class: X.1Cfp
                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.a.LJIIIZ().LIZ(e);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.LIZIZ.addDisposable(d);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C20461814vF c20461814vF) {
                    Boolean boolLJFF;
                    boolean zBooleanValue;
                    C20461814vF response = c20461814vF;
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.LJFF() != null) {
                        if (Intrinsics.areEqual(this.a.LIZJ(), "mute_strategy_for_type_notice")) {
                            boolLJFF = response.LJII();
                        } else {
                            boolLJFF = response.LJFF();
                        }
                        InterfaceC2240471Cfq interfaceC2240471CfqLJIIIZ = this.a.LJIIIZ();
                        if (boolLJFF != null) {
                            zBooleanValue = boolLJFF.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        this.a.LJIIIIZZ();
                        interfaceC2240471CfqLJIIIZ.success(zBooleanValue);
                    }
                }
            });
        }
    }

    public AbstractC2240451Cfo(Context context, C2241321ChD adapter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZ = context;
        this.LIZIZ = adapter;
        this.LJFF = -1;
    }

    @Override // X.InterfaceC2240611Cg4
    public final void LIZ(BaseNotice baseNotice, int i, INoticeMobParams iNoticeMobParams) {
        Intrinsics.checkNotNullParameter(baseNotice, "baseNotice");
        this.LIZLLL = baseNotice;
        this.LJ = iNoticeMobParams;
        this.LJFF = i;
        AlertDialogHelper alertDialogHelper = new AlertDialogHelper(this.LIZ);
        CharSequence[] charSequenceArrLJII = LJII();
        alertDialogHelper.setAdapter(new C1079080e4t(this.LIZ, charSequenceArrLJII), new ACListenerS114S0300000_48(charSequenceArrLJII, this, iNoticeMobParams, 1));
        AlertDialog alertDialogCreate = alertDialogHelper.LIZ.create();
        this.LIZJ = alertDialogCreate;
        if (alertDialogCreate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(alertDialogCreate);
        }
    }
}
