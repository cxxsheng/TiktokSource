package X;

import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.normalize.NormalizedConstants$Mob$BarType;
import com.ss.android.ugc.pendant.normalize.NormalizedConstants$PendantClickArea;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fKM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class ViewOnClickListenerC1127110fKM implements View.OnClickListener {
    public final String a;
    public final String b;
    public final C1133120fU3 d;
    public final Map<String, String> e;
    public final String c = null;
    public final C1132360fSp f = new C1132360fSp();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1127110fKM.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ViewOnClickListenerC1127110fKM viewOnClickListenerC1127110fKM, View view) {
        boolean z;
        String enterFrom;
        String type;
        String simpleName;
        String str;
        InterfaceC1132230fSc interfaceC1132230fSc;
        viewOnClickListenerC1127110fKM.getClass();
        C1134430fWA.LIZ.getClass();
        if (C1134430fWA.LJIILLIIL.get()) {
            C1134430fWA.LJIILIIL.set(true);
        }
        if (!Intrinsics.areEqual(viewOnClickListenerC1127110fKM.b, NormalizedExtendData.ExtendType.PERMANENT.getType()) && (str = viewOnClickListenerC1127110fKM.a) != null && str.length() != 0 && (interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class)) != null) {
            interfaceC1132230fSc.LLI(viewOnClickListenerC1127110fKM.a, null);
        }
        String str2 = viewOnClickListenerC1127110fKM.c;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str3 = "";
        if (z) {
            InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) GoldPendantService.INSTANCE.query(InterfaceC1128920fNH.class);
            if (interfaceC1126420fJF == null || (enterFrom = interfaceC1126420fJF.getEnterFrom()) == null) {
                enterFrom = "";
            }
        } else {
            enterFrom = viewOnClickListenerC1127110fKM.c;
        }
        Pair[] pairArr = new Pair[2];
        String str4 = viewOnClickListenerC1127110fKM.a;
        if (str4 != null) {
            str3 = str4;
        }
        pairArr[0] = TuplesKt.to("activity_name", str3);
        if (Intrinsics.areEqual(viewOnClickListenerC1127110fKM.b, NormalizedExtendData.ExtendType.GUIDE.getType())) {
            type = NormalizedConstants$Mob$BarType.ACQUISITION.getType();
        } else {
            type = NormalizedConstants$Mob$BarType.NOTICE.getType();
        }
        pairArr[1] = TuplesKt.to("bar_type", type);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Map<String, String> map = viewOnClickListenerC1127110fKM.e;
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        C1132100fSP.LJI(enterFrom, mapMutableMapOf, false);
        viewOnClickListenerC1127110fKM.f.LIZ(view, viewOnClickListenerC1127110fKM.d, NormalizedConstants$PendantClickArea.CLICK_AREA_EXTEND, enterFrom);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1127110fKM.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.nor3.com3.NormalizedExtendClickListener", "com_ss_android_ugc_pendant_base_normalize_component_NormalizedExtendClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ViewOnClickListenerC1127110fKM(String str, String str2, C1133120fU3 c1133120fU3, Map map) {
        this.a = str;
        this.b = str2;
        this.d = c1133120fU3;
        this.e = map;
    }
}
