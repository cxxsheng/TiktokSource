package X;

import com.bytedance.android.atm.api.model.trackconfig.TrackConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.18mQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21426318mQ implements ReadOnlyProperty<Object, InterfaceC21426118mO> {
    public C21426218mP a;
    public final String b;
    public final CoroutineScope c;

    public C21426318mQ(String eventName, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.b = eventName;
        this.c = scope;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.18mO, X.18mP, java.lang.Object] */
    @Override // kotlin.properties.ReadOnlyProperty
    public final InterfaceC21426118mO getValue(Object obj, KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        C21426218mP c21426218mP = this.a;
        if (c21426218mP == null) {
            final String str = this.b;
            final CoroutineScope coroutineScope = this.c;
            ?? r2 = new InterfaceC21426118mO(str, coroutineScope) { // from class: X.18mP
                public List<TrackConfig> LIZ;
                public final CoroutineScope LIZIZ;

                @Override // X.InterfaceC21426118mO
                public final List<TrackConfig> LIZ() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC21426118mO
                public final void LIZIZ(List<TrackConfig> trackConfig) {
                    Intrinsics.checkNotNullParameter(trackConfig, "trackConfig");
                    this.LIZ = trackConfig;
                }

                {
                    Intrinsics.checkNotNullParameter(str, "eventName");
                    Intrinsics.checkNotNullParameter(coroutineScope, "scope");
                    this.LIZIZ = coroutineScope;
                    this.LIZ = CollectionsKt__CollectionsKt.emptyList();
                }
            };
            this.a = r2;
            Intrinsics.checkNotNull(r2);
            return r2;
        }
        return c21426218mP;
    }
}
