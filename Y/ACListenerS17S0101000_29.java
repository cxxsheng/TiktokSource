package Y;

import X.C0XNL;
import X.C1359070lMU;
import X.C1359760lNb;
import X.C1366850lZ2;
import X.InterfaceC1359090lMW;
import android.content.res.Resources;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.learning.page.XTabInterestSelectionDialogFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class ACListenerS17S0101000_29 implements View.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$1(ACListenerS17S0101000_29 aCListenerS17S0101000_29, View view) throws Resources.NotFoundException {
        C1366850lZ2 c1366850lZ2 = (C1366850lZ2) aCListenerS17S0101000_29.l0;
        c1366850lZ2.a.setCurrentItem(aCListenerS17S0101000_29.i1, true);
    }

    public static final void onClick$0(ACListenerS17S0101000_29 aCListenerS17S0101000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS17S0101000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0101000_29.class.getName());
            LIZ$0(aCListenerS17S0101000_29, view);
        }
    }

    public static void LIZ$0(ACListenerS17S0101000_29 aCListenerS17S0101000_29, View view) {
        String simpleName;
        int iIntValue = ((Number) ((ArrayList) ((C1359070lMU) aCListenerS17S0101000_29.l0).b).get(aCListenerS17S0101000_29.i1)).intValue();
        XTabInterestSelectionDialogFragment.Companion.getClass();
        if (iIntValue == XTabInterestSelectionDialogFragment.LABEL_BG_DEFAULT_COLOR) {
            C1359760lNb c1359760lNb = new C1359760lNb("click");
            String interestType = ((C1359070lMU) aCListenerS17S0101000_29.l0).a.get(aCListenerS17S0101000_29.i1);
            Intrinsics.checkNotNullParameter(interestType, "interestType");
            c1359760lNb.LIZJ = interestType;
            c1359760lNb.LIZ();
        }
        InterfaceC1359090lMW interfaceC1359090lMW = ((C1359070lMU) aCListenerS17S0101000_29.l0).c;
        if (interfaceC1359090lMW != null) {
            interfaceC1359090lMW.onItemClick(aCListenerS17S0101000_29.i1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0101000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.pag.LearningInterestDialogAdapter$onBindViewHolder$1", "com_bytedance_ies_ugc_aweme_learning_page_LearningInterestDialogAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS17S0101000_29(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
