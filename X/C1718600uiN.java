package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uiN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718600uiN {

    @SerializedName("show_item_list")
    public final List<Integer> LIZ;

    @SerializedName("not_show_item_list")
    public final List<Integer> LIZIZ;

    @SerializedName("input_style")
    public final int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1718600uiN) {
            return CheckNpe.checkEqual(((C1718600uiN) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterChatResponse$ServiceMsgContainerItemInfo:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final List<Integer> LIZJ() {
        return this.LIZ;
    }

    public C1718600uiN(List<Integer> showItemList, List<Integer> notShowItemList, int i) {
        Intrinsics.checkNotNullParameter(showItemList, "showItemList");
        Intrinsics.checkNotNullParameter(notShowItemList, "notShowItemList");
        this.LIZ = showItemList;
        this.LIZIZ = notShowItemList;
        this.LIZJ = i;
    }
}
