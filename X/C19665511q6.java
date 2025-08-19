package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11q6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19665511q6<P extends DetailPageViewItemProps> implements DetailPageViewItemProps {
    public final P LIZ;
    public final List<DetailPageViewItemProps> LIZIZ;
    public final List<C19665011q1> LIZJ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZ.getId();
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return this.LIZ.getType();
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19665511q6(P attrProp, List<? extends DetailPageViewItemProps> childProps, List<C19665011q1> childLayoutProps) {
        Intrinsics.checkNotNullParameter(attrProp, "attrProp");
        Intrinsics.checkNotNullParameter(childProps, "childProps");
        Intrinsics.checkNotNullParameter(childLayoutProps, "childLayoutProps");
        this.LIZ = attrProp;
        this.LIZIZ = childProps;
        this.LIZJ = childLayoutProps;
    }
}
