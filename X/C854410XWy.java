package X;

import Y.AObjectS158S0100000_20;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854410XWy extends LinearLayout implements InterfaceC854330XWq {
    public final int a;
    public Map<Integer, View> b;
    public final C0XXT c;
    public View d;
    public final AObjectS158S0100000_20 e;

    public final View getHeaderLayout() {
        return this.d;
    }

    public final C0XXT getHomePageControllerAbility() {
        return this.c;
    }

    public final int getPanelType() {
        return this.a;
    }

    @Override // X.InterfaceC854330XWq
    public final void onOpen() {
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && bottomTabAbility.jg0() && C218300m2.LIZ) {
            int i = C14HE.LJIIL;
            if (!C920003bv.LIZ.LJJ() && bottomTabAbility != null) {
                bottomTabAbility.c40("homepage_controller", true);
            }
        }
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null && (viewModel = bottomTabAbility2.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            Object context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData.observe((LifecycleOwner) context, this.e);
        }
    }

    public final void setHeaderLayout(View view) {
        this.d = view;
    }

    public final View LIZ(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC854330XWq
    public final void onClose(String enterMethod) {
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && bottomTabAbility.jg0() && C218300m2.LIZ) {
            int i = C14HE.LJIIL;
            if (!C920003bv.LIZ.LJJ() && bottomTabAbility != null) {
                bottomTabAbility.c40("homepage_controller", false);
            }
        }
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null && (viewModel = bottomTabAbility2.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.removeObserver(this.e);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.con2.tem2.HomePageControllerPanelLayout", "com_ss_android_ugc_aweme_homepage_controller_templateui_HomePageControllerPanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C854410XWy(int i, String title, FragmentActivity context) {
        super(context);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        this.b = new LinkedHashMap();
        C0XXT mPFHomePageControllerAbility = EzHomePage.getMPFHomePageControllerAbility();
        this.c = mPFHomePageControllerAbility;
        this.e = new AObjectS158S0100000_20(this, 142);
        if (i == 1) {
            setPadding(DuxUnitExtensionKt.dp2px(16), 0, DuxUnitExtensionKt.dp2px(16), DuxUnitExtensionKt.dp2px(12));
        } else {
            setPadding(DuxUnitExtensionKt.dp2px(16), DuxUnitExtensionKt.dp2px(12), DuxUnitExtensionKt.dp2px(16), DuxUnitExtensionKt.dp2px(12));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -2));
        setBackgroundResource(R.drawable.__res_0x7f08248f);
        setOrientation(1);
        if (i == 0) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1583, this);
            LIZ(R.id.s2__res_0x7f0a7d83).setVisibility(8);
            ((ImageView) LIZ(R.id.s2__res_0x7f0a7d82)).setVisibility(8);
            this.d = viewInflate;
        } else {
            View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1582, this);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s2f);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            LIZ(R.id.s2m).setPadding(0, 0, 0, DuxUnitExtensionKt.dp2px(8));
            this.d = viewInflate2;
        }
        if (mPFHomePageControllerAbility != null) {
            mPFHomePageControllerAbility.pt0(this);
        }
    }
}
