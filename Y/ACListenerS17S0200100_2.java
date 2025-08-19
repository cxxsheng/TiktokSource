package Y;

import X.C0XNL;
import X.InterfaceC13358054n;
import android.view.View;
import com.bytedance.android.format.profile.FormatProfileInfoView;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogV2;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public class ACListenerS17S0200100_2 implements View.OnClickListener {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS17S0200100_2 aCListenerS17S0200100_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS17S0200100_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200100_2.class.getName());
            LIZ$0(aCListenerS17S0200100_2, view);
        }
    }

    public static final void onClick$1(ACListenerS17S0200100_2 aCListenerS17S0200100_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS17S0200100_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200100_2.class.getName());
            LIZ$1(aCListenerS17S0200100_2, view);
        }
    }

    public static final void onClick$2(ACListenerS17S0200100_2 aCListenerS17S0200100_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS17S0200100_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200100_2.class.getName());
            LIZ$2(aCListenerS17S0200100_2, view);
        }
    }

    public static final void onClick$3(ACListenerS17S0200100_2 aCListenerS17S0200100_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS17S0200100_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0200100_2.class.getName());
            LIZ$3(aCListenerS17S0200100_2, view);
        }
    }

    public static void LIZ$0(ACListenerS17S0200100_2 aCListenerS17S0200100_2, View view) {
        String simpleName;
        aCListenerS17S0200100_2.getClass();
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        FormatUtil.LJIIJJI(aCListenerS17S0200100_2.j2, ((FormatProfileInfoView) aCListenerS17S0200100_2.l0).getContext());
        InterfaceC13358054n interfaceC13358054n = (InterfaceC13358054n) aCListenerS17S0200100_2.l1;
        if (interfaceC13358054n != null) {
            interfaceC13358054n.LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200100_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.for.pr.FormatProfileInfoView$setData$1$1", "com_bytedance_android_format_profile_FormatProfileInfoView$setData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS17S0200100_2 aCListenerS17S0200100_2, View view) {
        String simpleName;
        ((LiveStickerDialog) aCListenerS17S0200100_2.l0).hideAigcInstruction((Sticker) aCListenerS17S0200100_2.l1, aCListenerS17S0200100_2.j2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200100_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.LiveStickerDialog$showAigcInstruction$1$1", "com_bytedance_android_live_effect_sticker_ui_LiveStickerDialog$showAigcInstruction$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS17S0200100_2 aCListenerS17S0200100_2, View view) {
        String simpleName;
        ((LiveStickerDialogV2) aCListenerS17S0200100_2.l0).hideAigcInstruction((Sticker) aCListenerS17S0200100_2.l1, aCListenerS17S0200100_2.j2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200100_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.stickerdialogv2.LiveStickerDialogV2$tryShowAigcInstruction$1$1", "com_bytedance_android_live_effect_sticker_ui_stickerdialogv2_LiveStickerDialogV2$tryShowAigcInstruction$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS17S0200100_2 aCListenerS17S0200100_2, View view) {
        String simpleName;
        Function0 function0;
        aCListenerS17S0200100_2.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - ((Ref.LongRef) aCListenerS17S0200100_2.l0).element;
        if (Math.abs(jCurrentTimeMillis) >= aCListenerS17S0200100_2.j2 && (function0 = (Function0) aCListenerS17S0200100_2.l1) != null) {
            function0.invoke();
        }
        ((Ref.LongRef) aCListenerS17S0200100_2.l0).element += jCurrentTimeMillis;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0200100_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.ba.ut.KtExtensionKt$onFastCheckClick$1", "com_bytedance_android_live_openplatform_impl_base_utils_KtExtensionKt$onFastCheckClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS17S0200100_2(long j, Object obj, Object obj2, int i) {
        this.$t = i;
        this.j2 = j;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
