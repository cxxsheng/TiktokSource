package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.outertest.cn.OuterTestServiceImplCN;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.update.OuterSdkDepend;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.12Gg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19769112Gg implements InterfaceC19770312Gs {
    public static final C19769112Gg LIZ = new C19769112Gg();
    public static boolean LIZIZ;
    public static InterfaceC19769212Gh LIZJ;

    static {
        C19770412Gt.LIZ.LIZ = OuterSdkDepend.a;
        C19769412Gj.LIZJ("Service init", null);
    }

    @Override // X.InterfaceC19770312Gs
    public final void LIZ() {
        CrashlyticsWrapper.log(4, "OuterTestHelper", "check versions success");
        LIZJ = null;
        LIZIZ = true;
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC19770312Gs
    public final void LIZIZ(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        CrashlyticsWrapper.log(4, "OuterTestHelper", O.C("check failed with ", e.getMessage()));
        LIZIZ = false;
        try {
            InterfaceC19769212Gh interfaceC19769212Gh = LIZJ;
            if (interfaceC19769212Gh != null) {
                interfaceC19769212Gh.LIZ();
            }
            LIZJ = null;
            EventBusWrapper.unregister(this);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.upd.out11", "ochfa", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e2);
        }
    }

    @Subscribe
    public final void onHighPriorityDialogEvent(C998803od event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dialog control ");
        sb.append(event.LIZ);
        CrashlyticsWrapper.log(4, "OuterTestHelper", StringBuilderCache.release(sb));
        boolean z = !event.LIZ;
        OuterTestServiceImplCN outerTestServiceImplCN = C19770412Gt.LIZ;
        if (outerTestServiceImplCN != null) {
            outerTestServiceImplCN.LIZLLL = z;
            C12HD c12hd = outerTestServiceImplCN.LJ;
            if (c12hd != null) {
                outerTestServiceImplCN.LIZLLL(c12hd);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.outertest.cn.OuterTestServiceImplCN");
    }
}
