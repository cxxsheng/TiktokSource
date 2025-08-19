package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kLc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1320090kLc {
    public C1320140kLh LIZ = new C1320140kLh();
    public List<? extends Aweme> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public int LIZJ;
    public int LIZLLL;
    public AbstractC1320090kLc LJ;
    public boolean LJFF;
    public boolean LJI;
    public Function4<? super AbstractC1320090kLc, ? super List<? extends Aweme>, ? super Integer, Object, Unit> LJII;
    public Function3<? super AbstractC1320090kLc, ? super Throwable, ? super Integer, Unit> LJIIIIZZ;
    public Function1<? super AbstractC1320090kLc, Unit> LJIIIZ;
    public boolean LJIIJ;

    public Object LIZ() {
        return null;
    }

    public AbstractC1320090kLc LIZIZ() {
        return null;
    }

    public abstract String LIZLLL();

    public abstract int LJ();

    public boolean LJFF() {
        return true;
    }

    public abstract Disposable LJII(int i);

    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZLLL());
        sb.append(LJ());
        return StringBuilderCache.release(sb);
    }

    public final void LJI(List<? extends Aweme> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZJ = value.size();
        this.LIZIZ = value;
    }
}
