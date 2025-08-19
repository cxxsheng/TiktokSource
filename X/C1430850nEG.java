package X;

import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.mime.TypedInput;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0nEG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430850nEG extends AbstractC1430860nEH {
    public final /* synthetic */ LinkedHashMap<String, String> LIZ;
    public final /* synthetic */ Ref.IntRef LIZIZ;
    public final /* synthetic */ Ref.ObjectRef<InputStream> LIZJ;
    public final /* synthetic */ Ref.ObjectRef<String> LIZLLL;
    public final /* synthetic */ Ref.ObjectRef<Throwable> LJ;
    public final /* synthetic */ Ref.IntRef LJFF;
    public final /* synthetic */ Ref.ObjectRef<WeakReference<Call<TypedInput>>> LJI;

    public final String LIZJ() {
        return this.LIZLLL.element;
    }

    public final Throwable LIZLLL() {
        return this.LJ.element;
    }

    public final InputStream LJ() {
        return this.LIZJ.element;
    }

    public final Integer LIZIZ() {
        return Integer.valueOf(this.LJFF.element);
    }

    public final void LIZ() {
        Call<TypedInput> call;
        try {
            InputStream inputStream = this.LIZJ.element;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.se.n.XNetworkRequestImpl$requestForStream$3", "can1", "java/lang/Throwable", ProfileManager.VERSION);
            List<C18N8> list = C18N3.LIZ;
            C18N3.LIZ(new C18N5("HostNetworkDependImpl", LogLevel.ERROR, th, "close inputStream failed"), true);
        }
        try {
            WeakReference<Call<TypedInput>> weakReference = this.LJI.element;
            if (weakReference != null && (call = weakReference.get()) != null && !call.isCanceled()) {
                call.cancel();
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ann.se.n.XNetworkRequestImpl$requestForStream$3", "can1", "java/lang/Throwable", ProfileManager.VERSION);
            List<C18N8> list2 = C18N3.LIZ;
            C18N3.LIZ(new C18N5("HostNetworkDependImpl", LogLevel.ERROR, th2, "close call failed"), true);
        }
    }

    public C1430850nEG(LinkedHashMap<String, String> linkedHashMap, Ref.IntRef intRef, Ref.ObjectRef<InputStream> objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<Throwable> objectRef3, Ref.IntRef intRef2, Ref.ObjectRef<WeakReference<Call<TypedInput>>> objectRef4) {
        this.LIZ = linkedHashMap;
        this.LIZIZ = intRef;
        this.LIZJ = objectRef;
        this.LIZLLL = objectRef2;
        this.LJ = objectRef3;
        this.LJFF = intRef2;
        this.LJI = objectRef4;
    }
}
