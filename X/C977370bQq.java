package X;

import android.content.Context;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.ContainerAbilityType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977370bQq {
    public final String LIZ;
    public final C977220bQb LIZIZ;
    public final Map<ContainerAbilityType, AbstractC977140bQT> LIZJ;
    public GuessLikeRecyclerView LIZLLL;
    public C991430bnW LJ;

    public C977370bQq(Context context, String scene, C977220bQb pagePerfContext, String containerKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(pagePerfContext, "pagePerfContext");
        Intrinsics.checkNotNullParameter(containerKey, "containerKey");
        this.LIZ = scene;
        this.LIZIZ = pagePerfContext;
        this.LIZJ = new LinkedHashMap();
    }
}
