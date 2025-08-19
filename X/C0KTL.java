package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.mime.TypedInput;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0KTL, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KTL extends C0KTN {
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
            CatcherTrace.reportThrowable(th, "c.b.ie.xb.ba.ru.ut.XNetworkRequestImpl$requestForStream$3", "can1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            WeakReference<Call<TypedInput>> weakReference = this.LJI.element;
            if (weakReference != null && (call = weakReference.get()) != null && !call.isCanceled()) {
                call.cancel();
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.xb.ba.ru.ut.XNetworkRequestImpl$requestForStream$3", "can1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public C0KTL(LinkedHashMap<String, String> linkedHashMap, Ref.IntRef intRef, Ref.ObjectRef<InputStream> objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<Throwable> objectRef3, Ref.IntRef intRef2, Ref.ObjectRef<WeakReference<Call<TypedInput>>> objectRef4) {
        this.LIZ = linkedHashMap;
        this.LIZIZ = intRef;
        this.LIZJ = objectRef;
        this.LIZLLL = objectRef2;
        this.LJ = objectRef3;
        this.LJFF = intRef2;
        this.LJI = objectRef4;
    }
}
