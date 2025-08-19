package X;

import android.content.Context;
import com.ss.android.ecom.pigeon.base.debug.IPigeonDebugDepend;
import com.ss.android.ecom.pigeon.base.init.impl.AbsPigeonBridge;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers;
import com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend;
import com.ss.android.ecom.pigeon.depend.http.IPigeonHttpDepend;
import com.ss.android.ecom.pigeon.depend.log.ILogDepend;
import com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0edl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100700edl implements InterfaceC1100100ecn {
    public final Context a;
    public final AbsPigeonBridge b;
    public final PigeonOptions c;
    public final CoroutineContext d;

    @Override // X.InterfaceC1100100ecn
    public final Context getAppContext() {
        return this.a;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.d;
    }

    @Override // X.InterfaceC1100100ecn
    public final IPigeonDebugDepend Ed1() {
        return this.b.getDebugDepend();
    }

    @Override // X.InterfaceC1100100ecn
    public final IPigeonHttpDepend Hi1() {
        return this.b.getHttpDepend();
    }

    @Override // X.InterfaceC1100100ecn
    public final IPigeonFrontierDepend dZ0() {
        return this.b.getFrontierDepend();
    }

    @Override // X.InterfaceC1100100ecn
    public final ILogDepend getLogDepend() {
        return this.b.getLogDepend();
    }

    @Override // X.InterfaceC1100100ecn
    public final boolean isForCMode() {
        this.c.LIZIZ();
        return true;
    }

    @Override // X.InterfaceC1100100ecn
    public final IPigeonKVCacheDepend r41() {
        return this.b.getKVCacheDepend(this.a);
    }

    public C1100700edl(Context context, AbsPigeonBridge pigeonBridge, PigeonOptions pigeonOptions, InterfaceC1101100eeP myPigeonClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pigeonBridge, "pigeonBridge");
        Intrinsics.checkNotNullParameter(pigeonOptions, "pigeonOptions");
        Intrinsics.checkNotNullParameter(myPigeonClient, "myPigeonClient");
        this.a = context;
        this.b = pigeonBridge;
        this.c = pigeonOptions;
        this.d = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(PigeonDispatchers.INSTANCE.getMain()).plus(new C1100890ee4(CoroutineExceptionHandler.Key, this));
    }
}
