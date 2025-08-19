package X;

import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1405640mZb<T> implements InterfaceC1403920mWp<T> {
    public final DataNodeMutationType LIZ;
    public final List<T> LIZIZ;
    public final List<T> LIZJ;

    @Override // X.InterfaceC1403920mWp
    public final List<T> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1403920mWp
    public final List<T> getDataList() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1403920mWp
    public DataNodeMutationType getReason() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1405640mZb(DataNodeMutationType reason, List<? extends T> originDataList, List<? extends T> diffList) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(originDataList, "originDataList");
        Intrinsics.checkNotNullParameter(diffList, "diffList");
        this.LIZ = reason;
        this.LIZIZ = diffList;
        this.LIZJ = CollectionsKt___CollectionsKt.toList(originDataList);
    }
}
