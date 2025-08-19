package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y7D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849320y7D implements InterfaceC559030LpS {
    public final EventMapBuilder LIZ;

    @Override // X.C15EJ
    public final Object LIZ() {
        return this.LIZ;
    }

    @Override // X.C15EJ
    public final <T> T LJIJ() {
        return (T) this.LIZ;
    }

    public final Map<String, String> LJIILLIIL() {
        Map<String, String> mapBuilder = this.LIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    @Override // X.InterfaceC559030LpS
    public final Map<String, String> builder() {
        Map<String, String> mapBuilder = this.LIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    public C1849320y7D(EventMapBuilder eventMapBuilder) {
        this.LIZ = eventMapBuilder;
    }

    @Override // X.InterfaceC559030LpS
    public final C1849320y7D LJIIZILJ(Map map) {
        this.LIZ.appendParam((Map<? extends String, ? extends String>) map);
        return this;
    }

    @Override // X.InterfaceC559030LpS
    public final C1849320y7D LJI(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.appendParam(key, obj);
        return this;
    }

    public final C1849320y7D LJIILIIL(CharSequence charSequence, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.appendParam(key, charSequence);
        return this;
    }

    @Override // X.InterfaceC559030LpS
    public final C1849320y7D LJIJJLI(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.appendParam(key, j);
        return this;
    }

    @Override // X.InterfaceC559030LpS
    public final C1849320y7D LJIL(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.appendParam(key, i);
        return this;
    }

    @Override // X.InterfaceC559030LpS
    public final C1849320y7D LJJ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.appendParamIfNotNull(key, str);
        return this;
    }

    @Override // X.InterfaceC559030LpS
    public final C1849320y7D LJJIFFI(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.appendParam(key, str);
        return this;
    }
}
