package com.bytedance.android.live.broadcast.scope.service;

import X.C06GV;
import X.C07VH;
import X.InterfaceC1450020njB;
import X.InterfaceC1452270nmo;
import com.bytedance.android.live.broadcast.api.scope.BroadcastInLiveInstanceScope;
import com.bytedance.android.live.broadcast.api.scope.BroadcastInstanceScope;
import com.bytedance.android.live.broadcast.api.scope.BroadcastOnlyGlobalScope;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class GlobalStartLiveInitService implements C07VH, InterfaceC1450020njB {
    public final HashMap<Long, InterfaceC1452270nmo> a = new HashMap<>();

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        ALogger.i("BroadcastGlobalOnlyScope", "GlobalStartLiveInitService onStart");
    }

    @Override // X.InterfaceC1450020njB
    public final InterfaceC1452270nmo LIZ(long j) {
        return this.a.get(Long.valueOf(j));
    }

    @Override // X.InterfaceC1450020njB
    public final InterfaceC1452270nmo LIZIZ(final long j) {
        HashMap<Long, InterfaceC1452270nmo> map = this.a;
        Long lValueOf = Long.valueOf(j);
        InterfaceC1452270nmo interfaceC1452270nmo = map.get(lValueOf);
        if (interfaceC1452270nmo == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create BroadcastInstance ");
            sb.append(j);
            ALogger.i("BroadcastGlobalOnlyScope", StringBuilderCache.release(sb));
            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.live.broadcast.scope.service.GlobalStartLiveInitService$requireBroadcastInstance$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    if (C06GV.LIZ.getValue().booleanValue()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("remove BroadcastInstance ");
                        sb2.append(j);
                        ALogger.i("BroadcastGlobalOnlyScope", StringBuilderCache.release(sb2));
                        this.a.remove(Long.valueOf(j));
                    }
                    return Unit.INSTANCE;
                }
            };
            interfaceC1452270nmo = new InterfaceC1452270nmo(function0) { // from class: X.0npE
                public final Function0<Unit> LIZ;
                public InterfaceC1453780npF LIZIZ;
                public final BroadcastInstanceScope LIZJ;
                public final BroadcastInstanceScope LIZLLL;

                @Override // X.InterfaceC1452270nmo
                public final InterfaceC1453780npF getInLiveInstance() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC1452270nmo
                public final BroadcastInstanceScope getScope() {
                    return this.LIZLLL;
                }

                @Override // X.InterfaceC1452270nmo
                public final DataCenter LIZIZ() {
                    InterfaceC1453780npF interfaceC1453780npF = this.LIZIZ;
                    if (interfaceC1453780npF != null) {
                        return interfaceC1453780npF.getDataCenter();
                    }
                    return null;
                }

                @Override // X.InterfaceC1452270nmo
                public final BroadcastInLiveInstanceScope LIZ() {
                    BroadcastInLiveInstanceScope scope;
                    InterfaceC1453780npF interfaceC1453780npF = this.LIZIZ;
                    if (interfaceC1453780npF != null && (scope = interfaceC1453780npF.getScope()) != null) {
                        return scope;
                    }
                    "Required value was null.".toString();
                    throw new IllegalArgumentException("Required value was null.");
                }

                @Override // X.InterfaceC1452270nmo
                public final void LIZJ(InterfaceC1453780npF inLiveInstance) {
                    Intrinsics.checkNotNullParameter(inLiveInstance, "inLiveInstance");
                    this.LIZIZ = inLiveInstance;
                }

                @Override // X.InterfaceC1452270nmo
                public final void start(String source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    C1454220npx.LIZ(this.LIZLLL, "BroadcastScope", source);
                }

                {
                    Intrinsics.checkNotNullParameter(function0, "clearCallback");
                    this.LIZ = function0;
                    BroadcastInstanceScope.__ScopeImpl __scopeimpl = new BroadcastInstanceScope.__ScopeImpl(BroadcastOnlyGlobalScope.Companion);
                    __scopeimpl.setBroadcastInstance(this);
                    __scopeimpl.__buildScope();
                    this.LIZJ = __scopeimpl;
                    this.LIZLLL = __scopeimpl;
                }

                @Override // X.InterfaceC1452270nmo
                public final <T> T LIZLLL(Class<T> c) {
                    BroadcastInLiveInstanceScope scope;
                    Intrinsics.checkNotNullParameter(c, "c");
                    InterfaceC1453780npF interfaceC1453780npF = this.LIZIZ;
                    if (interfaceC1453780npF != null && (scope = interfaceC1453780npF.getScope()) != null) {
                        ScopeManager.LIZ.getClass();
                        return (T) ScopeManager.LJFF(scope, c);
                    }
                    return null;
                }

                @Override // X.InterfaceC1452270nmo
                public final void stop(String source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    C1454220npx.LIZIZ(this.LIZLLL, "BroadcastScope", source);
                    this.LIZ.invoke();
                }
            };
            map.put(lValueOf, interfaceC1452270nmo);
        }
        return interfaceC1452270nmo;
    }
}
