package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.homepage.controller.setting.HomePageControllerSetting;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0XX5, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XX5 extends C0XX3 implements C0XXG<C0XX8> {
    public Map<Integer, View> f;
    public C0XX8 g;
    public View h;
    public View.OnClickListener i;
    public View.OnClickListener j;
    public final AObjectS158S0100000_20 k;

    public final View.OnClickListener getItemClickListenerLeft() {
        return this.i;
    }

    public final View.OnClickListener getItemClickListenerRight() {
        return this.j;
    }

    public final View getRadioBoxLayout() {
        return this.h;
    }

    @Override // X.C0XX3
    public final void LIZJ() {
        this.h = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d157f, this);
        setOrientation(1);
        ((AppCompatTextView) LJFF(R.id.vbk)).setTextSize(1, 15.0f);
        setRadius(DuxUnitExtensionKt.dp2px(16));
        LJI(true);
    }

    @Override // X.C0XX3, X.InterfaceC854330XWq
    public final void onOpen() {
        String strLJIIJ;
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        List<C0XX8> listLIZLLL;
        C0XX8 c0xx8;
        super.onOpen();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("radio box onOpen ");
        C0XX8 c0xx82 = this.g;
        if (c0xx82 != null && (listLIZLLL = c0xx82.LIZLLL()) != null && (c0xx8 = listLIZLLL.get(0)) != null) {
            strLJIIJ = c0xx8.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        sb.append(strLJIIJ);
        StringBuilderCache.release(sb);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.observe(getCContext().LIZ.requireActivity(), this.k);
        }
    }

    public final void setItemClickListenerLeft(View.OnClickListener onClickListener) {
        this.i = onClickListener;
    }

    public final void setItemClickListenerRight(View.OnClickListener onClickListener) {
        this.j = onClickListener;
    }

    public final void setRadioBoxLayout(View view) {
        this.h = view;
    }

    @Override // X.C0XXG
    public void setItemOnClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.C0XX3, X.InterfaceC854330XWq
    public final void onClose(String enterMethod) {
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        super.onClose(enterMethod);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.removeObserver(this.k);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0XX5(C0XX2 cContext) {
        Intrinsics.checkNotNullParameter(cContext, "cContext");
        Context contextRequireContext = cContext.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(cContext, contextRequireContext);
        this.f = new LinkedHashMap();
        this.k = new AObjectS158S0100000_20(this, 141);
    }

    public final View LJFF(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C0XX3, com.ss.android.ugc.aweme.views.RoundedLinearLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.con2.tem2.GridDoubleRadioBoxView", "com_ss_android_ugc_aweme_homepage_controller_templateui_GridDoubleRadioBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        setPadding(0, 0, 0, 0);
        ((TextView) LJFF(R.id.vbk)).setPadding(0, DuxUnitExtensionKt.dp2px(12), 0, DuxUnitExtensionKt.dp2px(12));
        LJFF(R.id.vbj).setPadding(0, DuxUnitExtensionKt.dp2px(16), 0, DuxUnitExtensionKt.dp2px(16));
        LJFF(R.id.t_t_res_0x7f0a852c).setVisibility(0);
        if (z) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1E161823");
        }
        LJFF(R.id.t_t_res_0x7f0a852c).setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }

    @Override // X.C0XXG
    public final void LIZ(View.OnClickListener listenerLeft, View.OnClickListener listenerRight) {
        Intrinsics.checkNotNullParameter(listenerLeft, "listenerLeft");
        Intrinsics.checkNotNullParameter(listenerRight, "listenerRight");
        this.i = listenerLeft;
        this.j = listenerRight;
    }

    @Override // X.C0XXG
    public final void LJJLIIIJJIZ(Bundle bundle, String schema) {
        List<String> list;
        Intrinsics.checkNotNullParameter(schema, "schema");
        FragmentActivity activity = getCContext().LIZ.getActivity();
        if (activity != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Object obj = getCContext().LJ.get("dependent_plugins");
            if (obj instanceof List) {
                list = (List) obj;
            } else {
                list = null;
            }
            LIZLLL(schema, activity, bundle, list);
        }
    }

    @Override // X.C0XXG
    public final void LIZIZ(C0XX8 data, Function0 function0) {
        String strLJIIJ;
        boolean z;
        List<C854340XWr> listLIZIZ;
        C0XX8 c0xx8;
        List<C0XX8> listLIZLLL;
        C0XX8 c0xx82;
        Intrinsics.checkNotNullParameter(data, "data");
        this.g = data;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("double radio box updateData data ");
        C0XX8 c0xx83 = this.g;
        String strLIZLLL = null;
        if (c0xx83 != null && (listLIZLLL = c0xx83.LIZLLL()) != null && (c0xx82 = listLIZLLL.get(0)) != null) {
            strLJIIJ = c0xx82.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        sb.append(strLJIIJ);
        StringBuilderCache.release(sb);
        C0XX8 c0xx84 = this.g;
        if (c0xx84 != null && c0xx84.LJII() == 0) {
            setBackgroundColor(0);
        }
        C0XX8 c0xx85 = this.g;
        if (c0xx85 != null && c0xx85.LJII() == 1) {
            setPadding(0, DuxUnitExtensionKt.dp2px(16), 0, DuxUnitExtensionKt.dp2px(20));
            C1044620dBJ.LJJJLL(LJFF(R.id.dip), DuxUnitExtensionKt.dp2px(76));
            C1044620dBJ.LJJJZ(LJFF(R.id.dip), DuxUnitExtensionKt.dp2px(76));
            C1044620dBJ.LJJJLL(LJFF(R.id.dit), DuxUnitExtensionKt.dp2px(76));
            C1044620dBJ.LJJJZ(LJFF(R.id.dit), DuxUnitExtensionKt.dp2px(76));
        }
        LJI(true);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && bottomTabAbility.jg0()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((TextView) LJFF(R.id.vbk)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
            ((AppCompatRadioButton) LJFF(R.id.diq)).setButtonDrawable(R.drawable.__res_0x7f082492);
            ((AppCompatRadioButton) LJFF(R.id.diu)).setButtonDrawable(R.drawable.__res_0x7f082492);
        } else {
            ((TextView) LJFF(R.id.vbk)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
            ((AppCompatRadioButton) LJFF(R.id.diq)).setButtonDrawable(R.drawable.__res_0x7f082493);
            ((AppCompatRadioButton) LJFF(R.id.diu)).setButtonDrawable(R.drawable.__res_0x7f082493);
        }
        setClickable(true);
        C0XX8 c0xx86 = this.g;
        if (c0xx86 != null && (strLIZLLL = c0xx86.LJIIJ()) != null && !StringsKt__StringsKt.isBlank(strLIZLLL) && (c0xx8 = this.g) != null && c0xx8.LJII() == 1) {
            LJFF(R.id.vbk).setVisibility(0);
            ((TextView) LJFF(R.id.vbk)).setText(strLIZLLL);
        } else {
            HomePageControllerSetting.LIZ.getClass();
            C0XX1 c0xx1LIZ = HomePageControllerSetting.LIZ();
            if (c0xx1LIZ.LIZIZ() == null || ((listLIZIZ = c0xx1LIZ.LIZIZ()) != null && listLIZIZ.size() == 0)) {
                c0xx1LIZ = HomePageControllerSetting.LIZIZ;
            }
            if (strLIZLLL == null || StringsKt__StringsKt.isBlank(strLIZLLL)) {
                if (true ^ StringsKt__StringsKt.isBlank(c0xx1LIZ.LIZLLL())) {
                    strLIZLLL = c0xx1LIZ.LIZLLL();
                } else {
                    strLIZLLL = "视图切换";
                }
            }
            LJFF(R.id.vbk).setVisibility(0);
            ((TextView) LJFF(R.id.vbk)).setText(strLIZLLL);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJFF(R.id.j80), new ACListenerS40S0100000_2(this, 4526));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJFF(R.id.j81), new ACListenerS40S0100000_2(this, 4527));
        if (function0 != null) {
            function0.invoke();
        }
    }
}
