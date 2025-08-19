package X;

import com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerFilter;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RVp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701180RVp implements C0RP8 {
    public final List<AbstractC701220RVt> LIZ = new ArrayList();
    public final /* synthetic */ DefaultStickerFilter LIZIZ;

    public final void LIZIZ() {
        List<AbstractC701220RVt> list = this.LIZ;
        DefaultStickerFilter defaultStickerFilter = this.LIZIZ;
        Iterator<AbstractC701220RVt> it = list.iterator();
        while (it.hasNext()) {
            it.next().LIZ(defaultStickerFilter.LIZJ);
        }
        DefaultStickerFilter defaultStickerFilter2 = this.LIZIZ;
        defaultStickerFilter2.LIZIZ.onNext(defaultStickerFilter2.LIZJ);
    }

    public C701180RVp(DefaultStickerFilter defaultStickerFilter) {
        this.LIZIZ = defaultStickerFilter;
    }

    @Override // X.C0RP8
    public final void LIZ(final C0G78 filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        ((ArrayList) this.LIZ).add(new AbstractC701220RVt(filter) { // from class: X.0RVr
            public final C0G78 LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("Operation$Add:%s", this.LIZ);
            }

            {
                Intrinsics.checkNotNullParameter(filter, "filter");
                this.LIZ = filter;
            }

            @Override // X.AbstractC701220RVt
            public final void LIZ(List<C0G78> target) {
                Intrinsics.checkNotNullParameter(target, "target");
                if (!target.contains(this.LIZ)) {
                    target.add(this.LIZ);
                }
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C701200RVr)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C701200RVr) obj).LIZ}, new Object[]{this.LIZ});
            }
        });
    }

    public final void LIZJ(final Function1<? super C0G78, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ((ArrayList) this.LIZ).add(new AbstractC701220RVt(predicate) { // from class: X.0RVq
            public final Function1<C0G78, Boolean> LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("Operation$RemoveWithPredicate:%s", this.LIZ);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(predicate, "predicate");
                this.LIZ = predicate;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C701190RVq)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C701190RVq) obj).LIZ}, new Object[]{this.LIZ});
            }

            @Override // X.AbstractC701220RVt
            public final void LIZ(List<C0G78> target) {
                Intrinsics.checkNotNullParameter(target, "target");
                Iterator<C0G78> it = target.iterator();
                while (it.hasNext()) {
                    if (this.LIZ.invoke(it.next()).booleanValue()) {
                        it.remove();
                    }
                }
            }
        });
    }

    public final void LIZLLL(final C699290ROi filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        ((ArrayList) this.LIZ).add(new AbstractC701220RVt(filter) { // from class: X.0RVs
            public final C0G78 LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("Operation$Remove:%s", this.LIZ);
            }

            {
                Intrinsics.checkNotNullParameter(filter, "filter");
                this.LIZ = filter;
            }

            @Override // X.AbstractC701220RVt
            public final void LIZ(List<C0G78> target) {
                Intrinsics.checkNotNullParameter(target, "target");
                target.remove(this.LIZ);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C701210RVs)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C701210RVs) obj).LIZ}, new Object[]{this.LIZ});
            }
        });
    }
}
