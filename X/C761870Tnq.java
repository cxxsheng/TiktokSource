package X;

import android.util.LruCache;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.data.CreationModel;
import com.ss.android.ugc.aweme.data.CreationModelManager$updateScope$1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0Tnq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761870Tnq {
    public static final C761880Tnr LIZJ = new C761880Tnr();
    public static volatile C761870Tnq LIZLLL;
    public final CoroutineScope LIZ;
    public final LruCache<String, C761890Tns> LIZIZ = new LruCache<>(3);

    public C761870Tnq(CoroutineScope coroutineScope) {
        this.LIZ = coroutineScope;
    }

    public final void LIZIZ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        synchronized (this.LIZIZ) {
            this.LIZIZ.remove(creationId);
        }
    }

    public final CreationModel LIZ(String creationId, InterfaceC673080QLn scope) {
        C761890Tns c761890Tns;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(scope, "scope");
        synchronized (this.LIZIZ) {
            c761890Tns = this.LIZIZ.get(creationId);
            if (c761890Tns == null) {
                c761890Tns = new C761890Tns();
                this.LIZIZ.put(creationId, c761890Tns);
            }
        }
        return c761890Tns.LIZ(scope);
    }

    public final void LIZJ(String creationId, Function2 transformation) {
        C717890Rz6 scope = C717890Rz6.LIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(transformation, "transformation");
        BuildersKt__Builders_commonKt.launch$default(this.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new CreationModelManager$updateScope$1(this, creationId, scope, transformation, null), 2, null);
    }
}
