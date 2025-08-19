package X;

import com.ss.android.ugc.aweme.port.internal.InfiniSaveLocalType;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679730Qee {
    public final InterfaceC756950Tfu LIZ;
    public final CreationData LIZIZ;
    public final List<InterfaceC741680SwN> LIZJ;
    public final InfiniSaveLocalType LIZLLL;
    public final Pair<Integer, Integer> LJ;
    public final List<BaseSticker> LJFF;
    public final boolean LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C679730Qee) {
            return CheckNpe.checkEqual(((C679730Qee) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniSaveLocalParams:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C679730Qee(InterfaceC756950Tfu interfaceC756950Tfu, CreationData creationData, List list, InfiniSaveLocalType infiniSaveLocalType, Pair pair, List list2) {
        this(interfaceC756950Tfu, creationData, list, infiniSaveLocalType, pair, list2, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C679730Qee(InterfaceC756950Tfu infProject, CreationData creationData, List<? extends InterfaceC741680SwN> selectedPacks, InfiniSaveLocalType type, Pair<Integer, Integer> previewSize, List<? extends BaseSticker> stickers, boolean z) {
        Intrinsics.checkNotNullParameter(infProject, "infProject");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(selectedPacks, "selectedPacks");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        this.LIZ = infProject;
        this.LIZIZ = creationData;
        this.LIZJ = selectedPacks;
        this.LIZLLL = type;
        this.LJ = previewSize;
        this.LJFF = stickers;
        this.LJI = z;
    }
}
