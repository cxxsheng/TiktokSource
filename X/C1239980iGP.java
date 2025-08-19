package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iGP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239980iGP {
    public final List<InterfaceC1240020iGT> LIZ;
    public final boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final long LIZJ() {
        return ((Number) this.LJFF.getValue()).longValue();
    }

    public final long LIZLLL() {
        return ((Number) this.LJ.getValue()).longValue();
    }

    public final int LIZ() {
        int iIntValue = ((Number) this.LIZLLL.getValue()).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("availableCount: ");
        sb.append(iIntValue);
        StringBuilderCache.release(sb);
        return iIntValue;
    }

    public final List<String> LIZIZ() {
        List list = (List) this.LIZJ.getValue();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) ((Pair) it.next()).getSecond());
        }
        return arrayList;
    }

    public C1239980iGP(List depDistributors) {
        Intrinsics.checkNotNullParameter(depDistributors, "depDistributors");
        this.LIZ = depDistributors;
        this.LIZIZ = true;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS858S0100000_27(this, 145));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS858S0100000_27(this, 146));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS858S0100000_27(this, 148));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS858S0100000_27(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }
}
