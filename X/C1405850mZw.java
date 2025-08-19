package X;

import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405850mZw<T> extends C1405640mZb<T> implements InterfaceC1405680mZf {
    public final DataNodeMutationType LIZLLL;
    public final String LJ;
    public final String LJFF;

    @Override // X.InterfaceC1405680mZf
    public final String LIZIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1405680mZf
    public final String LIZJ() {
        return this.LJ;
    }

    @Override // X.C1405640mZb, X.InterfaceC1403920mWp
    public final DataNodeMutationType getReason() {
        return this.LIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1405850mZw(DataNodeMutationType reason, List<? extends T> dataList, List<? extends T> diffList, String upStreamNodeTag, String sourceStreamNodeTag) {
        super(reason, dataList, diffList);
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(diffList, "diffList");
        Intrinsics.checkNotNullParameter(upStreamNodeTag, "upStreamNodeTag");
        Intrinsics.checkNotNullParameter(sourceStreamNodeTag, "sourceStreamNodeTag");
        this.LIZLLL = reason;
        this.LJ = upStreamNodeTag;
        this.LJFF = sourceStreamNodeTag;
    }
}
