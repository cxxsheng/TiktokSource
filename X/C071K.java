package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.statusbar.StatusBarInfoType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.071K, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C071K {
    public static final C071L LIZJ = new C071L();
    public static volatile C071K LIZLLL;
    public C04Y6 LIZ;
    public final Set<C071M> LIZIZ = new LinkedHashSet();

    public final void LIZIZ() {
        synchronized (this.LIZIZ) {
            this.LIZIZ.clear();
        }
        this.LIZ = null;
    }

    public static void LIZ(int i, StatusBarInfoType StatusBarInfoType) {
        Intrinsics.checkNotNullParameter(StatusBarInfoType, "StatusBarInfoType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("statusbar ");
        sb.append(StatusBarInfoType.name());
        sb.append(", result = ");
        sb.append(i);
        ALogger.i("ImmersiveStatusBarMgr", StringBuilderCache.release(sb));
    }

    public final void LIZJ(int i, boolean z) {
        List list;
        C04Y6 c04y6 = new C04Y6(z, i);
        if (!Intrinsics.areEqual(this.LIZ, c04y6)) {
            this.LIZ = c04y6;
            synchronized (this.LIZIZ) {
                list = CollectionsKt___CollectionsKt.toList(this.LIZIZ);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((C071M) it.next()).onConfigChanged();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.sta14.ImmersiveStatusBarManager", "notifyConfigChanged", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("ImmersiveStatusBarMgr", "Error notifying listener", e);
                }
            }
        }
    }
}
