package Y;

import X.C0XNL;
import X.C1944807cp;
import X.C270760AcZ;
import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi.KtvMvMidiMicLabelAnim;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMicLabelAnimData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class ACListenerS16S0300000_15 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void onClick$0(ACListenerS16S0300000_15 aCListenerS16S0300000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS16S0300000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0300000_15.class.getName());
            LIZ$0(aCListenerS16S0300000_15, view);
        }
    }

    public static final void onClick$1(ACListenerS16S0300000_15 aCListenerS16S0300000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS16S0300000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0300000_15.class.getName());
            LIZ$1(aCListenerS16S0300000_15, view);
        }
    }

    public static void LIZ$1(ACListenerS16S0300000_15 aCListenerS16S0300000_15, View view) {
        String idString;
        String toUserIdString;
        String str;
        String str2;
        aCListenerS16S0300000_15.getClass();
        Context context = ((KtvMvMidiMicLabelAnim) aCListenerS16S0300000_15.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strEl1 = KtvRoomViewModel.el1((KtvRoomViewModel) aCListenerS16S0300000_15.l1);
        InteractiveSongUserInfo interactiveSongUserInfoBl1 = ((KtvRoomViewModel) aCListenerS16S0300000_15.l1).bl1();
        String simpleName = null;
        if (interactiveSongUserInfoBl1 != null) {
            idString = interactiveSongUserInfoBl1.getIdString();
        } else {
            idString = null;
        }
        C1944807cp.LIZ(context, strEl1, idString, "ktv_stage", ProfileManager.VERSION);
        KtvMvMidiMicLabelAnim ktvMvMidiMicLabelAnim = ((KtvStageWidget) aCListenerS16S0300000_15.l2).n;
        if (ktvMvMidiMicLabelAnim != null) {
            KtvMicLabelAnimData value = ((KtvRoomViewModel) aCListenerS16S0300000_15.l1).g.getValue();
            if (value != null) {
                toUserIdString = value.getToUserIdString();
            } else {
                toUserIdString = null;
            }
            String strLJFF = "";
            if (toUserIdString == null) {
                str = "";
            } else {
                str = toUserIdString;
            }
            if (Intrinsics.areEqual(ktvMvMidiMicLabelAnim.e.getIdString(), toUserIdString)) {
                str2 = "oneself";
            } else {
                str2 = "others";
            }
            IRoom iRoom = ktvMvMidiMicLabelAnim.d;
            if (iRoom != null) {
                strLJFF = C270760AcZ.LJFF(iRoom);
            }
            KtvLoggerHelper.LJJIJIL("ktv_stage", str, str2, strLJFF);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0300000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.w.KtvStageWidget$dealHighScoreSongLabel$1$1", "com_bytedance_android_livesdk_ktvimpl_ktvroom_widget_KtvStageWidget$dealHighScoreSongLabel$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS16S0300000_15 r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS16S0300000_15.LIZ$0(Y.ACListenerS16S0300000_15, android.view.View):void");
    }

    public ACListenerS16S0300000_15(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
