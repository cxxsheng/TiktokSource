package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B6v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287060B6v {
    public TextView LIZ;
    public TextView LIZIZ;
    public FrameLayout LIZJ;
    public C0B5X LIZLLL;
    public View.OnClickListener LJ;
    public Integer LJFF;
    public Integer LJI;

    public final void LIZJ() {
        this.LJI = 1;
        TextView textView = this.LIZIZ;
        if (textView != null) {
            textView.setSelected(true);
        }
        TextView textView2 = this.LIZ;
        if (textView2 != null) {
            textView2.setSelected(false);
        }
    }

    public final void LIZLLL() {
        this.LJI = 0;
        TextView textView = this.LIZ;
        if (textView != null) {
            textView.setSelected(true);
        }
        TextView textView2 = this.LIZIZ;
        if (textView2 != null) {
            textView2.setSelected(false);
        }
    }

    public static ColorStateList LIZIZ(Context context) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[0]}, new int[]{-1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), com.ss.android.ugc.aweme.R.color.__res_0x7f061962)});
    }

    public final void LIZ(ViewGroup root) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView4;
        Intrinsics.checkNotNullParameter(root, "root");
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewInflate = PluginResourcesKt.inflate(context, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0cbd, root, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        this.LIZJ = frameLayout;
        root.addView(frameLayout);
        Integer num = this.LJFF;
        TextView textView5 = null;
        if (num != null) {
            int iIntValue = num.intValue();
            FrameLayout frameLayout2 = this.LIZJ;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(iIntValue);
            }
            this.LJFF = null;
        }
        FrameLayout frameLayout3 = this.LIZJ;
        if (frameLayout3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, com.ss.android.ugc.aweme.R.id._2g0_res_0x7f0ab921);
        } else {
            textView = null;
        }
        this.LIZ = textView;
        FrameLayout frameLayout4 = this.LIZJ;
        if (frameLayout4 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, com.ss.android.ugc.aweme.R.id._2gz_res_0x7f0ab920);
        } else {
            textView2 = null;
        }
        this.LIZIZ = textView2;
        FrameLayout frameLayout5 = this.LIZJ;
        if (frameLayout5 != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout5, com.ss.android.ugc.aweme.R.id._2g0_res_0x7f0ab921)) != null) {
            Context context2 = textView3.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView3.setTextColor(LIZIZ(context2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS43S0100000_6(this, 315));
        } else {
            textView3 = null;
        }
        this.LIZ = textView3;
        FrameLayout frameLayout6 = this.LIZJ;
        if (frameLayout6 != null && (textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout6, com.ss.android.ugc.aweme.R.id._2gz_res_0x7f0ab920)) != null) {
            Context context3 = textView4.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView4.setTextColor(LIZIZ(context3));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS43S0100000_6(this, 316));
            textView5 = textView4;
        }
        this.LIZIZ = textView5;
        FrameLayout frameLayout7 = this.LIZJ;
        if (frameLayout7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout7, com.ss.android.ugc.aweme.R.id.iv_close)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 878));
        }
        Integer num2 = this.LJI;
        if (num2 != null) {
            if (num2.intValue() == 1) {
                LIZJ();
            } else {
                if (num2.intValue() != 0) {
                    return;
                }
                LIZLLL();
            }
        }
    }
}
