package Y;

import X.AnonymousClass1768;
import X.C0XNL;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C20936016pX;
import X.C269600Aah;
import X.InterfaceC20867216eR;
import android.view.View;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTopTipView;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.utils.PinContainerAppLogger;
import com.bytedance.android.livesdk.interactivity.pin.ui.PinTipsDialog;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public class ACListenerS10S0110000_32 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public ACListenerS10S0110000_32(PkTopTipView pkTopTipView, int i) {
        this.$t = i;
        this.l0 = pkTopTipView;
        this.z1 = true;
    }

    public static final void onClick$0(ACListenerS10S0110000_32 aCListenerS10S0110000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS10S0110000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0110000_32.class.getName());
            LIZ$0(aCListenerS10S0110000_32, view);
        }
    }

    public static void LIZ$0(ACListenerS10S0110000_32 aCListenerS10S0110000_32, View view) {
        String simpleName;
        C269600Aah.LIZ(((PinTipsDialog) aCListenerS10S0110000_32.l0).getEvent());
        PinContainerAppLogger pinContainerAppLogger = PinContainerAppLogger.LIZ;
        boolean z = aCListenerS10S0110000_32.z1;
        PinType pinType = ((PinTipsDialog) aCListenerS10S0110000_32.l0).getEvent().LIZ;
        pinContainerAppLogger.getClass();
        PinContainerAppLogger.LIZLLL(z, pinType);
        ((PinTipsDialog) aCListenerS10S0110000_32.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0110000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.ui.PinTipsDialog$onCreate$2", "com_bytedance_android_livesdk_interactivity_pin_ui_PinTipsDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$1(ACListenerS10S0110000_32 aCListenerS10S0110000_32, View view) {
        String str;
        PkTopTipView pkTopTipView = (PkTopTipView) aCListenerS10S0110000_32.l0;
        boolean z = aCListenerS10S0110000_32.z1;
        pkTopTipView.D1(R.id.wi6).setVisibility(8);
        String strValueOf = String.valueOf(Calendar.getInstance().get(6));
        KProperty<Object>[] kPropertyArr = AnonymousClass1768.LIZ;
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        AnonymousClass1768.LJLIIIL.setValue(null, AnonymousClass1768.LIZ[76], strValueOf);
        HashMap map = new HashMap();
        map.put("hint_type", ProfileManager.VERSION);
        if (z) {
            str = "pk_tab";
        } else {
            str = "connection_tab";
        }
        map.put("located_tab", str);
        map.put("button_type", "close");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_hint_bar_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public ACListenerS10S0110000_32(PinTipsDialog pinTipsDialog, boolean z, int i) {
        this.$t = i;
        this.l0 = pinTipsDialog;
        this.z1 = z;
    }
}
