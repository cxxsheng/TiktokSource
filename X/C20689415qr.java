package X;

import Y.ACListenerS79S0100000_42;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.OnPermissionResult;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadExtensionsKt;
import com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadProgressLayout;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15qr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20689415qr extends AbstractC20683915py {
    public final Aweme LJIILIIL;
    public final SharePackage LJIILJJIL;
    public final String LJIILL;
    public final Activity LJIILLIIL;
    public final InterfaceC1094210eTI LJIIZILJ;
    public final boolean LJIJ;
    public ShareDownloadProgressLayout LJIJI;
    public TextView LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public final boolean LJJI;

    public int LJIILLIIL() {
        return R.layout.__res_0x7f0d3365;
    }

    @Override // X.C297980BfN
    public void LIZ() {
        ComponentCallbacks2 componentCallbacks2 = this.LJIILLIIL;
        if (componentCallbacks2 instanceof InterfaceC20689715qu) {
            ((InterfaceC20689715qu) componentCallbacks2).LIZIZ();
        }
        LJII(true);
        EventBusWrapper.post(new C20658115lo(false));
    }

    @Override // X.AbstractC20683915py
    public final String LJIIIZ() throws Resources.NotFoundException {
        if (this.LJIJ) {
            return super.LJIIIZ();
        }
        String string = this.LIZ.getResources().getString(R.string.__res_0x7f11807c);
        Intrinsics.checkNotNull(string);
        return string;
    }

    @Override // X.C297980BfN
    public final void LJ() {
        ComponentCallbacks2 componentCallbacks2 = this.LJIILLIIL;
        if (componentCallbacks2 instanceof InterfaceC20689715qu) {
            ((InterfaceC20689715qu) componentCallbacks2).LIZ();
        }
        EventBusWrapper.post(new C20658115lo(true));
        Boolean boolValueOf = Boolean.valueOf(this.LJII);
        Boolean boolValueOf2 = Boolean.valueOf(this.LJIJ);
        Aweme aweme = this.LJIILIIL;
        String str = this.LJIILL;
        String string = this.LJIILJJIL.getExtras().getString("panel_type", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ShareDownloadExtensionsKt.LIZLLL(boolValueOf, boolValueOf2, aweme, str, string, this.LJIIZILJ.key(), null);
    }

    @Override // X.AbstractC20683915py
    public final void LJIIIIZZ(boolean z) {
        boolean z2 = this.LJIJ;
        Aweme aweme = this.LJIILIIL;
        String str = this.LJIILL;
        String string = this.LJIILJJIL.getExtras().getString("panel_type", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ShareDownloadExtensionsKt.LIZJ(z, z2, aweme, str, string, this.LJIIZILJ.key(), "cross", this.LJIJJLI, this.LJIL);
    }

    @Override // X.AbstractC20683915py
    public void LJFF(FrameLayout operationContainer) {
        int i;
        Intrinsics.checkNotNullParameter(operationContainer, "operationContainer");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), LJIILLIIL(), operationContainer, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(operationContainer, R.id.x2f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIJI = (ShareDownloadProgressLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(operationContainer, R.id._2___res_0x7f0abdea);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIJJ = textView;
        if (this.LJIJ) {
            i = 0;
        } else {
            i = 8;
        }
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenView");
            textView = null;
        }
        textView.setVisibility(i);
        ShareDownloadProgressLayout shareDownloadProgressLayout = this.LJIJI;
        if (shareDownloadProgressLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressLayout");
            shareDownloadProgressLayout = null;
        }
        ShareDownloadExtensionsKt.LJFF(shareDownloadProgressLayout);
        TextView textView3 = this.LJIJJ;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenView");
            textView3 = null;
        }
        ShareDownloadExtensionsKt.LJFF(textView3);
        ShareDownloadProgressLayout shareDownloadProgressLayout2 = this.LJIJI;
        if (shareDownloadProgressLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressLayout");
            shareDownloadProgressLayout2 = null;
        }
        shareDownloadProgressLayout2.LJFF(this.LJIIZILJ, this.LIZ);
        ShareDownloadProgressLayout shareDownloadProgressLayout3 = this.LJIJI;
        if (shareDownloadProgressLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressLayout");
            shareDownloadProgressLayout3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(shareDownloadProgressLayout3, new ACListenerS79S0100000_42(this, 69));
        TextView textView4 = this.LJIJJ;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenView");
        } else {
            textView2 = textView4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS79S0100000_42(this, 70));
        Activity activity = this.LJIILLIIL;
        UGPermissionsCert.LIZ.getClass();
        UGFileUtilsKt.doWithStoragePermission(activity, UGPermissionsCert.LJ, new OnPermissionResult() { // from class: X.15qs
            @Override // com.bytedance.android.ug.OnPermissionResult
            public final void onFailed() {
                super.onFailed();
                ShareDownloadProgressLayout shareDownloadProgressLayout4 = this.LIZ.LJIJI;
                if (shareDownloadProgressLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressLayout");
                    shareDownloadProgressLayout4 = null;
                }
                shareDownloadProgressLayout4.LIZIZ();
                DuxToast.showToast(this.LIZ.LIZ, "取消下载", 1);
            }

            @Override // com.bytedance.android.ug.OnPermissionResult
            public final void onSuccess() {
                final C20689415qr c20689415qr = this.LIZ;
                c20689415qr.LJIJJLI = true;
                InterfaceC20702915t2 interfaceC20702915t2 = new InterfaceC20702915t2() { // from class: X.15qt
                    @Override // X.InterfaceC20702915t2
                    public final void onDownloadFailure() throws JSONException {
                        C20689415qr c20689415qr2 = c20689415qr;
                        c20689415qr2.LJIJJLI = false;
                        ShareDownloadProgressLayout shareDownloadProgressLayout4 = c20689415qr2.LJIJI;
                        if (shareDownloadProgressLayout4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("progressLayout");
                            shareDownloadProgressLayout4 = null;
                        }
                        shareDownloadProgressLayout4.LIZIZ();
                        String enterFrom = c20689415qr.LJIILL;
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("enter_from", enterFrom);
                        C1289380jY5.LIZIZ(1, "feed", "share", jSONObject);
                    }

                    @Override // X.InterfaceC20702915t2
                    public final void onDownloadProgress(int i2, long j) {
                        ShareDownloadProgressLayout shareDownloadProgressLayout4 = c20689415qr.LJIJI;
                        if (shareDownloadProgressLayout4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("progressLayout");
                            shareDownloadProgressLayout4 = null;
                        }
                        shareDownloadProgressLayout4.LJ(i2, j);
                    }

                    @Override // X.InterfaceC20702915t2
                    public final void onDownloadSuccess(String str, Boolean bool) throws JSONException, Resources.NotFoundException {
                        boolean zBooleanValue = bool.booleanValue();
                        C20689415qr c20689415qr2 = c20689415qr;
                        c20689415qr2.LJIJJLI = false;
                        c20689415qr2.LJIL = true;
                        ShareDownloadProgressLayout shareDownloadProgressLayout4 = c20689415qr2.LJIJI;
                        if (shareDownloadProgressLayout4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("progressLayout");
                            shareDownloadProgressLayout4 = null;
                        }
                        C20689415qr c20689415qr3 = c20689415qr;
                        shareDownloadProgressLayout4.LIZLLL(c20689415qr3.LJIIZILJ, c20689415qr3.LJJ, !zBooleanValue, c20689415qr3.LJJI);
                        String enterFrom = c20689415qr.LJIILL;
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("enter_from", enterFrom);
                        C1289380jY5.LJI("feed", "share", jSONObject);
                    }
                };
                C20728915xE c20728915xE = c20689415qr.LJIIL;
                if (c20728915xE != null) {
                    c20728915xE.LJJJJJ = c20689415qr.LJ;
                    c20728915xE.LJJLIIIIJ = interfaceC20702915t2;
                    c20728915xE.LIZ("pinch_zoom", String.valueOf(FeedPinchService.INSTANCE.isFromPinchStableView(c20689415qr.LIZ, c20689415qr.LJ, c20689415qr.LIZJ)));
                }
                C20728915xE c20728915xE2 = c20689415qr.LJIIL;
                if (c20728915xE2 != null) {
                    c20728915xE2.LJIJI(c20689415qr.LIZJ, c20689415qr.LJI.key());
                }
            }
        });
        LJIILL(this.LJIJ, this.LJII);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20689415qr(Aweme aweme, SharePackage sharePackage, String enterFrom, AbstractC20673315oG content, Activity activity, InterfaceC1094210eTI channel, boolean z, boolean z2) {
        super(aweme, sharePackage, enterFrom, content, activity, channel, z);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LJIILIIL = aweme;
        this.LJIILJJIL = sharePackage;
        this.LJIILL = enterFrom;
        this.LJIILLIIL = activity;
        this.LJIIZILJ = channel;
        this.LJIJ = z2;
        this.LJJI = true;
    }
}
