package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19624411jT implements DetailPageViewItemProps {
    public int LIZ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public String getId() {
        return "";
    }

    public C19624411jT() {
        this(1);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public int getType() {
        return LIZ().hashCode();
    }

    public C19624411jT(int i) {
        this.LIZ = i;
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }
}
