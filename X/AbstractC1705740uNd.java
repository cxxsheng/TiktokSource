package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CombineCellBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1705740uNd {
    public final List<InterfaceC1710700uVd<?>> LIZ = new ArrayList();
    public final List<Class<?>> LIZIZ = new ArrayList();

    public abstract void LIZ();

    public List<InterfaceC1710700uVd<?>> LIZIZ() {
        return this.LIZ;
    }

    public final CombineCellBuilder LIZJ(AbstractC1705740uNd other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new CombineCellBuilder(CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1705740uNd[]{this, other}));
    }
}
