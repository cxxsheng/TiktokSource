package X;

import com.bytedance.android.live.broadcast.api.scope.BroadcastInLiveInstanceScope;
import com.bytedance.android.live.broadcast.live.streampage.scope.BroadcastStreamScope;
import com.bytedance.android.scope.ScopeManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0no8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453090no8 extends C0QKC implements InterfaceC1453140noD {
    public final C0QK6 a;
    public final Map<Class<?>, InterfaceC1530005s7> b;
    public final BroadcastStreamScope c;

    @Override // X.InterfaceC1453140noD
    public final InterfaceC1445080nbD getScene() {
        return this.a;
    }

    @Override // X.InterfaceC1453140noD
    public final BroadcastStreamScope getScope() {
        return this.c;
    }

    @Override // X.C0QKA
    public final void onCreate() {
        this.a.LIZJ();
        C1454220npx.LIZ(this.c, "StreamScope", "");
    }

    @Override // X.C0QKA
    public final void onDestroy() {
        C1454220npx.LIZIZ(this.c, "StreamScope", "");
    }

    @Override // X.InterfaceC1453890npQ
    public final <T extends InterfaceC638270Oty> T getService(Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        InterfaceC1530005s7 interfaceC1530005s7 = (InterfaceC1530005s7) ((HashMap) this.b).get(serviceCls);
        if (interfaceC1530005s7 != null) {
            ScopeManager.LIZ.getClass();
            return (T) ScopeManager.LJFF(interfaceC1530005s7, serviceCls);
        }
        return null;
    }

    @Override // X.InterfaceC1453890npQ
    public final void LJII(KClass serviceCls, BroadcastInLiveInstanceScope scope) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        Intrinsics.checkNotNullParameter(scope, "scope");
        LIZJ(scope, JvmClassMappingKt.getJavaClass(serviceCls));
    }

    public C1453090no8(BroadcastInLiveInstanceScope parentScope, C0QK6 streamScene) {
        Intrinsics.checkNotNullParameter(parentScope, "parentScope");
        Intrinsics.checkNotNullParameter(streamScene, "streamScene");
        this.a = streamScene;
        this.b = new HashMap();
        new C0QJO(null);
        BroadcastStreamScope.__ScopeImpl __scopeimpl = new BroadcastStreamScope.__ScopeImpl(parentScope);
        __scopeimpl.setStreamInstance(this);
        __scopeimpl.__buildScope();
        this.c = __scopeimpl;
    }

    @Override // X.InterfaceC1453890npQ
    public final void LIZJ(BroadcastInLiveInstanceScope scope, Class serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        Intrinsics.checkNotNullParameter(scope, "scope");
        ScopeManager.LIZ.getClass();
        if (ScopeManager.LJFF(scope, serviceCls) != null) {
            ((HashMap) this.b).put(serviceCls, scope);
            return;
        }
        throw new IllegalArgumentException("Service is not accessible");
    }
}
