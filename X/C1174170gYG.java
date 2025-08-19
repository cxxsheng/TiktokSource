package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gYG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174170gYG {
    public static final /* synthetic */ int LIZLLL = 0;
    public List<? extends TabFeedModel> LIZ;
    public List<? extends TabFeedModel> LIZIZ;
    public AbstractC1170260gRx LIZJ = new C1170250gRw();

    public C1174170gYG() {
        LIZJ();
    }

    public final List<TabFeedModel> LIZIZ() {
        List list = this.LIZIZ;
        if (list != null && list.size() > 0) {
            return list;
        }
        return LIZ();
    }

    public final List<TabFeedModel> LIZ() {
        List<? extends TabFeedModel> list = this.LIZ;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() > 0) {
                List list2 = this.LIZ;
                Intrinsics.checkNotNull(list2);
                return list2;
            }
        }
        return this.LIZJ.LIZ();
    }

    public final void LIZJ() {
        try {
            this.LIZ = this.LIZJ.LIZIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.tab.ect16", "otabsocha", "java/lang/Throwable", ProfileManager.VERSION);
            C1174860gZN c1174860gZN = new C1174860gZN();
            c1174860gZN.LJ("crash_catch");
            c1174860gZN.LIZLLL();
        }
        this.LIZIZ = LIZ();
    }

    public final boolean LIZLLL(List<? extends TabFeedModel> list) {
        List<? extends TabFeedModel> list2 = this.LIZIZ;
        if (list2 != null && list2.size() == list.size()) {
            int size = list2.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(list2.get(i), list.get(i))) {
                }
            }
            return false;
        }
        this.LIZIZ = list;
        return true;
    }
}
