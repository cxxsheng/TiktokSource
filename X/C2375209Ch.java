package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.09Ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2375209Ch {
    public static final C2375209Ch LIZ = new C2375209Ch();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r4, java.lang.String r5, java.lang.String r6) {
        /*
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r1 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            r1.appendParam(r0, r4)
            int r0 = r5.hashCode()
            switch(r0) {
                case -2076770877: goto L29;
                case -493561241: goto L34;
                case 3449699: goto L3f;
                case 104263205: goto L4a;
                case 1402633315: goto L55;
                default: goto L10;
            }
        L10:
            java.lang.String r0 = ""
        L12:
            r1.appendParam(r0, r6)
            java.lang.String r0 = "click_favourite_hint"
            java.util.Map r1 = r1.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.detail.CollectUtil"
            java.lang.String r3 = "com.ss.android.ugc.aweme.detail.CollectUtil"
            java.lang.String r4 = "mobClickEvent"
            java.lang.String r5 = "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            return
        L29:
            java.lang.String r0 = "compilation"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L10
            java.lang.String r0 = "compilation_id"
            goto L12
        L34:
            java.lang.String r0 = "playlet"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L10
            java.lang.String r0 = "playlet_id"
            goto L12
        L3f:
            java.lang.String r0 = "prop"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L10
            java.lang.String r0 = "prop_id"
            goto L12
        L4a:
            java.lang.String r0 = "music"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L10
            java.lang.String r0 = "music_id"
            goto L12
        L55:
            java.lang.String r0 = "challenge"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L10
            java.lang.String r0 = "challenge_id"
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2375209Ch.LIZ(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static BubblePopupWindow LIZIZ(final View view, final FragmentActivity activity, final Function0 function0, final Function0 function02) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (view == null) {
            return null;
        }
        final BubblePopupWindow bubblePopupWindow = new BubblePopupWindow(activity, true);
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0kdp
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean c = false;
            public final /* synthetic */ int d = 0;

            @Override // java.lang.Runnable
            public final void run() {
                Object systemService = activity.getApplicationContext().getSystemService("layout_inflater");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d0afc, (ViewGroup) null);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_z_res_0x7f0aab61);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(R.string.__res_0x7f1123b5);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_0_res_0x7f0aab62);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setText(R.string.__res_0x7f11245c);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lpe);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "null cannot be cast to non-null type android.widget.LinearLayout");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS16S0200000_2(function02, bubblePopupWindow, 414));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.leftMargin = (int) UIUtils.dip2Px(activity, 4.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_0_res_0x7f0aab62), layoutParams);
                bubblePopupWindow.LJIILJJIL((int) UIUtils.dip2Px(activity, 202.0f), (int) UIUtils.dip2Px(activity, 50.0f));
                bubblePopupWindow.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF"));
                BubblePopupWindow bubblePopupWindow2 = bubblePopupWindow;
                bubblePopupWindow2.LJIIZILJ = 200L;
                bubblePopupWindow2.LJIJ = 300L;
                bubblePopupWindow2.LJIIL(viewInflate);
                BubblePopupWindow bubblePopupWindow3 = bubblePopupWindow;
                bubblePopupWindow3.LJIILJJIL = PageSessionHandleDelay.DEFAULT;
                if (this.c) {
                    int i = this.d;
                    if (i != 0) {
                        bubblePopupWindow3.LJIILL(i, 48, view, false);
                    } else {
                        bubblePopupWindow3.LJIILL(0.0f, 48, view, true);
                    }
                } else {
                    bubblePopupWindow3.LJIILL(0.0f, 80, view, true);
                }
                Function0<Unit> function03 = function0;
                if (function03 != null) {
                    function03.invoke();
                }
            }
        });
        return bubblePopupWindow;
    }
}
