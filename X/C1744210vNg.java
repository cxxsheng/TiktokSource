package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744210vNg {

    @SerializedName("link_report_rate")
    public final double LIZ;

    @SerializedName("uncover_report_rate")
    public final double LIZIZ;

    @SerializedName("in_chat_room_enter_from")
    public final List<String> LIZJ;

    @SerializedName("in_chat_room_enter_method")
    public final List<String> LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1744210vNg) {
            return CheckNpe.checkEqual(((C1744210vNg) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMMessageCheckExtraConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZLLL;
    }

    public final double LIZJ() {
        return this.LIZ;
    }

    public final double LJ() {
        return this.LIZIZ;
    }

    public C1744210vNg() {
        this(0.0d, 0.0d, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"chat_video_detail", "chat_setting"}), CollectionsKt__CollectionsJVMKt.listOf("click_action_bar"));
    }

    public C1744210vNg(double d, double d2, List<String> inChatRoomEnterFrom, List<String> inChatRoomEnterMethod) {
        Intrinsics.checkNotNullParameter(inChatRoomEnterFrom, "inChatRoomEnterFrom");
        Intrinsics.checkNotNullParameter(inChatRoomEnterMethod, "inChatRoomEnterMethod");
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = inChatRoomEnterFrom;
        this.LIZLLL = inChatRoomEnterMethod;
    }
}
