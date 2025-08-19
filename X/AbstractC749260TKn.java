package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty0;

/* renamed from: X.0TKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC749260TKn<T> implements InterfaceC428300Gk5, InterfaceC749240TKl<T>, InterfaceC749250TKm<T> {
    public final KMutableProperty0<T> LIZ;
    public final CreationData LIZIZ;

    @Override // X.InterfaceC428300Gk5
    public final void LIZ() {
        LJ(this.LIZ.get());
    }

    @Override // X.InterfaceC428300Gk5
    public final void LIZLLL() {
        this.LIZ.set(LIZJ());
    }

    public AbstractC749260TKn(KMutableProperty0<T> draftProperty, CreationData creationData) {
        Intrinsics.checkNotNullParameter(draftProperty, "draftProperty");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = draftProperty;
        this.LIZIZ = creationData;
    }

    public static Object LJFF(Class child, Object obj) {
        Intrinsics.checkNotNullParameter(child, "child");
        Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
        try {
            Object objFromJson = gson.fromJson(gson.toJson(obj), child);
            if (objFromJson == null) {
                return child.newInstance();
            }
            return objFromJson;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.dr.inf161", "con1tmod", "java/lang/Throwable", ProfileManager.VERSION);
            return child.newInstance();
        }
    }
}
