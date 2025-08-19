package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19624311jS implements DetailPageViewItemProps {
    public final String LIZ;
    public final C19614011hn LIZIZ;
    public final C19614911hw LIZJ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 21;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    public C19624311jS(String ID, C19614011hn c19614011hn, C19614911hw c19614911hw) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = c19614011hn;
        this.LIZJ = c19614911hw;
    }
}
