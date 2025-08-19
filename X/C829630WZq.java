package X;

import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarLoadOptV1AB;
import com.ss.android.ugc.aweme.sidebar.templateui.BaseSideBarItemView;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829630WZq extends BaseSideBarItemView implements InterfaceC828980WXd<C829490WZc> {
    public Map<Integer, View> h;
    public View.OnClickListener i;

    @Override // X.InterfaceC828980WXd
    public final void LLI(int i, Integer num) {
    }

    @Override // X.InterfaceC828980WXd
    public final void updateDotTip(boolean z) {
    }

    @Override // X.InterfaceC828980WXd
    public final void updateSubTitle(String str) {
    }

    @Override // X.InterfaceC828980WXd
    public final AbstractC829770Wa4 LLJJJ() {
        return C829780Wa5.LIZ;
    }

    @Override // X.InterfaceC828980WXd
    public View getBubbleAnchorView() {
        return C829000WXf.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.templateui.BaseSideBarItemView
    public final void D1() {
        if (SideBarLoadOptV1AB.LIZJ()) {
            C2234501CQz.LIZJ(getContext(), R.layout.__res_0x7f0d1598, this);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1598, this);
        }
        C849930XFs.LIZ.LJI(C849930XFs.LJIIIZ().LIZLLL().LIZ(), I1(R.id._0vk_res_0x7f0aaedb));
    }

    @Override // X.InterfaceC828980WXd
    public final boolean LL(String subTitle) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return false;
    }

    @Override // X.InterfaceC828980WXd
    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C829630WZq(C849860XFl sideBarContext) {
        Intrinsics.checkNotNullParameter(sideBarContext, "sideBarContext");
        Context contextRequireContext = sideBarContext.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(sideBarContext, contextRequireContext, null, 0);
        this.h = new LinkedHashMap();
    }

    public final View I1(int i) {
        if (this.h == null) {
            this.h = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.h).get(Integer.valueOf(R.id._0vk_res_0x7f0aaedb));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0vk_res_0x7f0aaedb);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.h.put(Integer.valueOf(R.id._0vk_res_0x7f0aaedb), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.templateui.BaseSideBarItemView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.TopAreaHorizontalItemView", "com_ss_android_ugc_aweme_sidebar_templateui_TopAreaHorizontalItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC828980WXd
    public final void updateData(C829490WZc c829490WZc) {
        String strLIZIZ;
        int i;
        C829490WZc data = c829490WZc;
        Intrinsics.checkNotNullParameter(data, "data");
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082a00);
        String str = "";
        if (getSContext().LIZIZ) {
            C829430WYw c829430WYwLIZ = data.LIZ();
            if (c829430WYwLIZ == null || (strLIZIZ = c829430WYwLIZ.LIZ()) == null) {
                strLIZIZ = "";
            }
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060098));
            }
            setClickable(true);
            i = R.drawable.__res_0x7f082728;
        } else {
            C829430WYw c829430WYwLIZ2 = data.LIZ();
            if (c829430WYwLIZ2 == null || (strLIZIZ = c829430WYwLIZ2.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate2 = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate2, "mutate(...)");
                DrawableCompat.setTint(drawableMutate2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06016f));
            }
            setClickable(true);
            i = R.drawable.__res_0x7f0828d2;
        }
        E1(new C829680WZv(i, (SmartImageView) I1(R.id._0vk_res_0x7f0aaedb), getSContext().LIZJ, strLIZIZ));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS57S0100000_20(this, 178));
        setImportantForAccessibility(1);
        String strLIZLLL = data.LIZLLL();
        if (strLIZLLL != null) {
            str = strLIZLLL;
        }
        setContentDescription(str);
    }

    @Override // X.InterfaceC828980WXd
    public final void LJJLIIIJJIZ(Bundle bundle, String schema) {
        List<String> list;
        Intrinsics.checkNotNullParameter(schema, "schema");
        FragmentActivity activity = getSContext().LIZ.getActivity();
        if (activity != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Object obj = getSContext().LJ.get("dependent_plugins");
            if (obj instanceof List) {
                list = (List) obj;
            } else {
                list = null;
            }
            H1(schema, activity, bundle, list);
        }
    }
}
