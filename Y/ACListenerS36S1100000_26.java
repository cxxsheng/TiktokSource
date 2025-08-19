package Y;

import X.C0XNL;
import X.C1202560hI3;
import X.C1205770hNE;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.copilotpanel.mob.CopilotPanelOptionClick;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public class ACListenerS36S1100000_26 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS36S1100000_26 aCListenerS36S1100000_26, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS36S1100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S1100000_26.class.getName());
            LIZ$0(aCListenerS36S1100000_26, view);
        }
    }

    public static final void onClick$1(ACListenerS36S1100000_26 aCListenerS36S1100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS36S1100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S1100000_26.class.getName());
            LIZ$1(aCListenerS36S1100000_26, view);
        }
    }

    public static void LIZ$1(ACListenerS36S1100000_26 aCListenerS36S1100000_26, View view) {
        String enterFrom;
        String enterFromSecond;
        EnterMobParams enterMobParams;
        EnterMobParams enterMobParams2;
        ((C1205770hNE) aCListenerS36S1100000_26.l1).LIZJ.f.setValue(Boolean.TRUE);
        Function2<View, String, Unit> function2 = ((C1205770hNE) aCListenerS36S1100000_26.l1).LJFF;
        Intrinsics.checkNotNull(view);
        function2.invoke(view, aCListenerS36S1100000_26.s0);
        CopilotPanelOptionClick copilotPanelOptionClick = new CopilotPanelOptionClick();
        C1202560hI3 c1202560hI3Yk1 = ((C1205770hNE) aCListenerS36S1100000_26.l1).LJ.Yk1();
        String simpleName = null;
        if (c1202560hI3Yk1 != null && (enterMobParams2 = c1202560hI3Yk1.LIZ) != null) {
            enterFrom = enterMobParams2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        copilotPanelOptionClick.LJJIJIIJI(enterFrom);
        C1202560hI3 c1202560hI3Yk12 = ((C1205770hNE) aCListenerS36S1100000_26.l1).LJ.Yk1();
        if (c1202560hI3Yk12 != null && (enterMobParams = c1202560hI3Yk12.LIZ) != null) {
            enterFromSecond = enterMobParams.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        copilotPanelOptionClick.LJJJLL(enterFromSecond);
        copilotPanelOptionClick.LJJI("page_name", "ai_chat");
        copilotPanelOptionClick.LJJI("module_name", "ai_chat_follow_up_question");
        String text = aCListenerS36S1100000_26.s0;
        Intrinsics.checkNotNullParameter(text, "text");
        copilotPanelOptionClick.LJJI("click_text", text);
        copilotPanelOptionClick.LJJI("module_type", "tag");
        String value = ((C1205770hNE) aCListenerS36S1100000_26.l1).LIZJ.e.getValue();
        if (value == null) {
            value = "";
        }
        copilotPanelOptionClick.LJJI("search_id", value);
        copilotPanelOptionClick.LJJI("btm", "a1128.b91781.c403345.d0");
        copilotPanelOptionClick.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S1100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.inp.copilotpanel.str.OptionalManager$bindOptionData$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_input_copilotpanel_strategy_OptionalManager$bindOptionData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS36S1100000_26 r14, android.view.View r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS36S1100000_26.LIZ$0(Y.ACListenerS36S1100000_26, android.view.View):void");
    }

    public ACListenerS36S1100000_26(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
