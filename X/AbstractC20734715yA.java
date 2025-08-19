package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15yA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20734715yA {
    public volatile boolean LIZLLL;
    public int LJ;
    public InterfaceC20737315ya LJFF;
    public long LIZ = -1;
    public int LIZIZ = 1;
    public String LIZJ = "";
    public int LJI = 0;
    public InterfaceC20737215yZ LJII = new InterfaceC20737215yZ() { // from class: X.15yb
        @Override // X.InterfaceC20737215yZ
        public final void LIZ(AbstractC20734715yA task, C20736215yP c20736215yP) {
            Intrinsics.checkNotNullParameter(task, "task");
        }

        @Override // X.InterfaceC20737215yZ
        public final boolean LIZIZ(AbstractC20734715yA task) {
            Intrinsics.checkNotNullParameter(task, "task");
            return false;
        }
    };
    public AbstractC20736115yO LJIIIIZZ = new AbstractC20736115yO(this) { // from class: X.15yT
        @Override // X.AbstractC20736115yO
        public final void LIZIZ() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(this);
            Intrinsics.checkNotNullParameter(this, "task");
        }

        @Override // X.AbstractC20736115yO
        public final synchronized void LIZ(InterfaceC20737515yc newStatus) {
            Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        }
    };

    public abstract boolean LIZ();

    public abstract ImageUrlStruct LIZJ();

    public abstract String LIZLLL();

    public abstract UrlModel LJ();

    public abstract void LJFF(Runnable runnable);

    public List<String> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.LIZJ);
    }

    public final void LJI(InterfaceC20737515yc status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LJIIIIZZ.LIZ(status);
    }
}
