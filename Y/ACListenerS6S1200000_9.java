package Y;

import X.C0GH3;
import X.C0GIK;
import X.C0XNL;
import X.C419900GRt;
import X.InterfaceC419370GPs;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes2.dex */
public class ACListenerS6S1200000_9 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS6S1200000_9 aCListenerS6S1200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS6S1200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S1200000_9.class.getName());
            LIZ$0(aCListenerS6S1200000_9, view);
        }
    }

    public static final void onClick$1(ACListenerS6S1200000_9 aCListenerS6S1200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS6S1200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S1200000_9.class.getName());
            LIZ$1(aCListenerS6S1200000_9, view);
        }
    }

    public static void LIZ$0(ACListenerS6S1200000_9 aCListenerS6S1200000_9, View view) {
        String simpleName;
        aCListenerS6S1200000_9.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (aCListenerS6S1200000_9.s0 == null) {
                ToolsLogUtil.e(C0GIK.LIZIZ, "LoraMultiPortraitManagerUIAdapter", "retry model id is null");
            } else if (!AIGCRetryConfig.LIZ() && !C0GH3.LIZ((AiPortraitModelStruct) aCListenerS6S1200000_9.l2)) {
                ((C419900GRt) aCListenerS6S1200000_9.l1).c.LJFF(aCListenerS6S1200000_9.s0);
                ToolsLogUtil.e(C0GIK.LIZIZ, "LoraMultiPortraitManagerUIAdapter", "retry model enableRetry is false");
            } else {
                ((C419900GRt) aCListenerS6S1200000_9.l1).c.LIZ((AiPortraitModelStruct) aCListenerS6S1200000_9.l2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S1200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.multi_portrait.LoraMultiPortraitManagerUIAdapter$PortraitRetryViewHolder$bind$2", "com_ss_android_ugc_gamora_recorder_aicreation_multi_portrait_LoraMultiPortraitManagerUIAdapter$PortraitRetryViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS6S1200000_9 aCListenerS6S1200000_9, View view) {
        String str;
        String modeIdImpl;
        Long lValueOf;
        UrlStruct downloadAddrImpl;
        List<String> urlListImpl;
        aCListenerS6S1200000_9.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            AiPortraitModelStruct aiPortraitModelStruct = (AiPortraitModelStruct) aCListenerS6S1200000_9.l1;
            if (aiPortraitModelStruct != null && (downloadAddrImpl = aiPortraitModelStruct.getDownloadAddrImpl()) != null && (urlListImpl = downloadAddrImpl.getUrlListImpl()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlListImpl);
            } else {
                str = null;
            }
            InterfaceC419370GPs interfaceC419370GPs = ((C419900GRt) aCListenerS6S1200000_9.l2).c;
            String str2 = aCListenerS6S1200000_9.s0;
            AiPortraitModelStruct aiPortraitModelStruct2 = (AiPortraitModelStruct) aCListenerS6S1200000_9.l1;
            if (aiPortraitModelStruct2 != null) {
                modeIdImpl = aiPortraitModelStruct2.getModeIdImpl();
            } else {
                modeIdImpl = null;
            }
            AiPortraitModelStruct aiPortraitModelStruct3 = (AiPortraitModelStruct) aCListenerS6S1200000_9.l1;
            if (aiPortraitModelStruct3 != null) {
                lValueOf = Long.valueOf(aiPortraitModelStruct3.getCreateTimeImpl());
            } else {
                lValueOf = null;
            }
            interfaceC419370GPs.LIZJ(lValueOf, str2, str, modeIdImpl);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S1200000_9.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.multi_portrait.LoraMultiPortraitManagerUIAdapter$PortraitViewHolder$bind$4", "com_ss_android_ugc_gamora_recorder_aicreation_multi_portrait_LoraMultiPortraitManagerUIAdapter$PortraitViewHolder$bind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS6S1200000_9(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r2, X.C419900GRt r3, java.lang.String r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            if (r5 == 0) goto Lf
            r0 = r1
            r0.l1 = r2
            r0.l2 = r3
            r0.s0 = r4
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.s0 = r4
            r0.l1 = r3
            r0.l2 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS6S1200000_9.<init>(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct, X.0GRt, java.lang.String, int):void");
    }
}
