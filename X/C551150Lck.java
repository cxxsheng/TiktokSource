package X;

import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551150Lck {
    public final C551180Lcn LIZ;
    public final C546390LOg LIZIZ;
    public final AbstractC546470LOo LIZJ;
    public final C565270LzW LIZLLL;
    public final Map<String, Object> LJ;

    public C551150Lck() {
        this(new C551180Lcn(), new C546390LOg(), new C546550LOw(), new C565270LzW(false, null, null, 7), MapsKt__MapsKt.emptyMap());
    }

    public final <T> T LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) this.LJ.get(key);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public C551150Lck(C551180Lcn style, C546390LOg ability, AbstractC546470LOo dataSource, C565270LzW mobConfig, Map<String, ? extends Object> extra) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(mobConfig, "mobConfig");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = style;
        this.LIZIZ = ability;
        this.LIZJ = dataSource;
        this.LIZLLL = mobConfig;
        this.LJ = extra;
    }
}
