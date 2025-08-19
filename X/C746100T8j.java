package X;

import com.bytedance.keva.Keva;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746100T8j {
    public static final ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LIZIZ = new ConcurrentHashMap<>();
    public static final Keva LIZJ;

    static {
        Keva repo = Keva.getRepo("nearby_subpage_bar_frequency");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZJ = repo;
    }
}
