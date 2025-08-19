package X;

import android.content.Context;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.PageAbilityType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977220bQb {
    public final Context LIZ;
    public final String LIZIZ;
    public final Map<PageAbilityType, AbstractC977160bQV> LIZJ;
    public final Map<String, C977360bQp> LIZLLL;
    public C0UPY LJ;
    public C991430bnW LJFF;
    public C977190bQY LJI;

    public C977220bQb(Context context, String scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = context;
        this.LIZIZ = scene;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
    }
}
