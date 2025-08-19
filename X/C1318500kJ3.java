package X;

import Y.ACListenerS40S0100000_2;
import Y.AConsumerS114S0100000_27;
import Y.AOSubscribeS49S0201000_19;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS154S1200000_26;
import kotlin.jvm.internal.ALambdaS500S0200000_27;
import kotlin.jvm.internal.ALambdaS77S0201000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0kJ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318500kJ3 implements InterfaceC1230490i16 {
    public final View LIZ;
    public final Fragment LIZIZ;
    public final LinearLayout LIZJ;
    public final ImageView LIZLLL;
    public final DmtTextView LJ;
    public int LJFF;
    public long LJI;
    public boolean LJII;
    public final QArchLiveData<String> LJIIIIZZ;
    public final QArchLiveData<String> LJIIIZ;
    public final CompositeDisposable LJIIJ;
    public Aweme LJIIJJI;

    @Override // X.InterfaceC1230490i16
    public final void unBind() {
        CompositeDisposable compositeDisposable = this.LJIIJ;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    public final void LJ() {
        int userDigg;
        long diggCount;
        AwemeStatistics statistics;
        Aweme aweme = this.LJIIJJI;
        boolean z = false;
        if (aweme != null) {
            userDigg = aweme.getUserDigg();
        } else {
            userDigg = 0;
        }
        this.LJFF = userDigg;
        Aweme aweme2 = this.LJIIJJI;
        if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        this.LJI = diggCount;
        if (this.LJFF == 1) {
            z = true;
        }
        LJFF(z);
    }

    public final void LIZLLL() {
        boolean z;
        Aweme aweme = this.LJIIJJI;
        if (aweme == null) {
            return;
        }
        ALambdaS154S1200000_26 aLambdaS154S1200000_26 = new ALambdaS154S1200000_26(this, "", new AccountProxyService.OnLoginCallback() { // from class: X.05Oc
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                this.a.LIZLLL();
            }
        }, 0);
        boolean z2 = false;
        if (!AccountProxyService.userService().isLogin()) {
            aLambdaS154S1200000_26.invoke();
            return;
        }
        if (aweme.getUserDigg() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!this.LJII) {
            if (z) {
                if (aweme.isCanPlay() && !aweme.isDelete()) {
                    if (PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                        FragmentActivity activity = this.LIZIZ.getActivity();
                        if (activity != null) {
                            DmtToast.makeNeutralToast(activity, R.string.__res_0x7f116c94).show();
                            return;
                        }
                        return;
                    }
                    LJFF(true);
                    LIZIZ(1, aweme);
                    return;
                }
                FragmentActivity activity2 = this.LIZIZ.getActivity();
                if (activity2 != null) {
                    DmtToast.makeNeutralToast(activity2, R.string.__res_0x7f113023).show();
                    return;
                }
                return;
            }
        } else if (!z) {
            LJFF(false);
            LIZIZ(0, aweme);
            return;
        }
        if (aweme.getUserDigg() == 1) {
            z2 = true;
        }
        this.LJII = z2;
        LJFF(z2);
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.LIZIZ;
        if ((obj instanceof String) && obj != null && event.LIZ == 13) {
            this.LJIIIZ.setValue(obj);
        }
    }

    public final String LIZJ(long j) {
        FragmentActivity activity = this.LIZIZ.getActivity();
        if (activity != null) {
            Long lValueOf = Long.valueOf(j);
            String string = activity.getString(R.string.__res_0x7f112493);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Lazy lazy = UtilsKt.LIZ;
            if (lValueOf != null) {
                lValueOf.longValue();
                if (lValueOf.longValue() > 0) {
                    String strLIZ = C1HGI.LIZ(lValueOf.longValue());
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "getDisplayCount(...)");
                    return strLIZ;
                }
                return string;
            }
            return string;
        }
        return "0";
    }

    public final void LJFF(boolean z) {
        boolean z2;
        int i;
        String string;
        boolean z3;
        this.LJII = z;
        this.LIZLLL.setSelected(z);
        if (z) {
            DmtTextView dmtTextView = this.LJ;
            long j = this.LJI;
            if (this.LJFF == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            Lazy lazy = UtilsKt.LIZ;
            if (z3) {
                j++;
            }
            dmtTextView.setText(LIZJ(j));
        } else {
            DmtTextView dmtTextView2 = this.LJ;
            long j2 = this.LJI;
            if (this.LJFF == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Lazy lazy2 = UtilsKt.LIZ;
            if (z2) {
                j2--;
            }
            dmtTextView2.setText(LIZJ(j2));
        }
        if (this.LJII) {
            i = R.string.__res_0x7f110dc7;
        } else {
            i = R.string.__res_0x7f110dc9;
        }
        FragmentActivity activity = this.LIZIZ.getActivity();
        if (activity != null) {
            string = activity.getString(i, this.LJ.getText());
        } else {
            string = null;
        }
        this.LIZJ.setContentDescription(string);
    }

    @Override // X.InterfaceC1230490i16
    public final void LIZ(Aweme aweme, Integer num) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LJIIJJI = aweme;
        LJ();
        this.LJIIIZ.observe(this.LIZIZ, new C1319204zD(new ALambdaS500S0200000_27(aweme, this, 22)));
        this.LJIIIIZZ.observe(this.LIZIZ, new C1319204zD(new ALambdaS500S0200000_27(aweme, this, 23)));
    }

    public C1318500kJ3(Fragment fragment, View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = itemView;
        this.LIZIZ = fragment;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pbr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZJ = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mgh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZLLL = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1h__res_0x7f0ab30d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIIIIZZ = new QArchLiveData<>();
        this.LJIIIZ = new QArchLiveData<>();
        this.LJIIJ = new CompositeDisposable();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 2096));
        LJ();
        EventBusWrapper.register(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(int i, Aweme aweme) {
        String str;
        T tLJIIJJI;
        String str2;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
            str = "getCurrentCityCode(...)";
            tLJIIJJI = C1006140cBF.LIZJ();
        } else {
            str = "getSelectCityCode(...)";
            tLJIIJJI = C1006140cBF.LJIIJJI();
        }
        Intrinsics.checkNotNullExpressionValue(tLJIIJJI, str);
        objectRef.element = tLJIIJJI;
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS49S0201000_19(i, aweme, objectRef, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS377S0000000_19.get$arr$(334), 48), new AConsumerS114S0100000_27((Function1) new ALambdaS77S0201000_27(this, aweme, i, 0), 48));
        if (disposableSubscribe != null) {
            this.LJIIJ.add(disposableSubscribe);
        }
        if (i != 0) {
            if (i != 1) {
                str2 = "";
            } else {
                str2 = "like";
            }
        } else {
            str2 = "like_cancel";
        }
        LikeVideoEvent likeVideoEvent = new LikeVideoEvent(str2);
        likeVideoEvent.LJJJJIZL(aweme);
        likeVideoEvent.LIZJ = "recommend_page";
        likeVideoEvent.LJJLIIIJ = "click_like";
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(aweme.getRequestId());
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        likeVideoEvent.LJ("log_pb", strLIZIZ, c8398039t);
        likeVideoEvent.LJ("is_in_client_show", ProfileManager.VERSION, c8398039t);
        likeVideoEvent.LJ("to_user_id", aweme.getAuthorUid(), c8398039t);
        likeVideoEvent.post();
    }
}
