package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968420bCP implements DetailPageViewItemProps {
    public final String LIZ;
    public final C968390bCM LIZIZ;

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
        if (obj instanceof C968420bCP) {
            return CheckNpe.checkEqual(((C968420bCP) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 28;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TitleMiniGameButtonProps:%s,%s", LIZJ());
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

    public C968420bCP(String ID, C968390bCM data) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = ID;
        this.LIZIZ = data;
    }
}
