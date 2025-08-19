package X;

import android.os.SystemClock;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08iq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2236908iq extends AbstractViewOnClickListenerC326440CkB {
    public final /* synthetic */ Function1<View, Unit> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2236908iq(Function1 function1, final Long l) {
        new View.OnClickListener(l) { // from class: X.0CkB
            public final long a;
            public long b;

            {
                long jIntValue;
                if (l != null) {
                    jIntValue = l.longValue();
                } else {
                    Object obj = 750;
                    try {
                        Object obj2 = ExperimentEntityUtiilKt.setting("ec_client_click_interval_time", Integer.class, obj, Setting.INSTANCE.isSticky());
                        if (obj2 == null) {
                            Intrinsics.throwNpe();
                        }
                        obj = obj2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.CommerceSettings", "getcli4cli5int13tim5", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    jIntValue = ((Number) obj).intValue();
                }
                this.a = jIntValue;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (view != null && SystemClock.uptimeMillis() - this.b > this.a) {
                    this.b = SystemClock.uptimeMillis();
                    ((C2236908iq) this).c.invoke(view);
                }
            }
        };
        this.c = function1;
    }
}
