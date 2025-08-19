package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968450bCS implements DetailPageViewItemProps {
    public final String LIZ;
    public final C19614011hn LIZIZ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C968450bCS) {
            return CheckNpe.checkEqual(((C968450bCS) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 29;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TitleMiniPlayButtonProps:%s,%s", LIZJ());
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

    public C968450bCS(String ID, C19614011hn data) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = ID;
        this.LIZIZ = data;
    }
}
