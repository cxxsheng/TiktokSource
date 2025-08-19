package X;

import com.bytedance.im.core.client.IMEnum;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L1A, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L1A {

    @SerializedName("max_send_count")
    public final int LIZ;

    @SerializedName("max_file_size")
    public final long LIZIZ;

    @SerializedName("show_in_conversation_type")
    public final List<Integer> LIZJ;

    @SerializedName("file_meta_life_time")
    public final long LIZLLL;

    @SerializedName("upload_reuse_time")
    public final long LJ;

    @SerializedName("support_format")
    public final List<String> LJFF;

    @SerializedName("preview_format")
    public final List<String> LJI;

    @SerializedName("support_search")
    public final boolean LJII;

    @SerializedName("support_ref_type")
    public final List<Integer> LJIIIIZZ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ, Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), this.LJFF, this.LJI, Boolean.valueOf(this.LJII), this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0L1A) {
            return CheckNpe.checkEqual(((C0L1A) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FileMessageConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final List<String> LJ() {
        return this.LJI;
    }

    public final List<Integer> LJFF() {
        return this.LIZJ;
    }

    public final List<String> LJI() {
        return this.LJFF;
    }

    public final List<Integer> LJII() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJII;
    }

    public final long LJIIIZ() {
        return this.LJ;
    }

    public C0L1A() {
        this(9, 10485760L, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(IMEnum.ConversationType.SINGLE_CHAT), Integer.valueOf(IMEnum.ConversationType.GROUP_CHAT)}), 600000L, 259200000L, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"doc", "docx", "xls", "xlsx", "csv", "ppt", "pptx", "pdf"}), true, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7, 104}));
    }

    public C0L1A(int i, long j, List<Integer> showInConversationType, long j2, long j3, List<String> supportFormat, List<String> previewFormat, boolean z, List<Integer> supportRefType) {
        Intrinsics.checkNotNullParameter(showInConversationType, "showInConversationType");
        Intrinsics.checkNotNullParameter(supportFormat, "supportFormat");
        Intrinsics.checkNotNullParameter(previewFormat, "previewFormat");
        Intrinsics.checkNotNullParameter(supportRefType, "supportRefType");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = showInConversationType;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = supportFormat;
        this.LJI = previewFormat;
        this.LJII = z;
        this.LJIIIIZZ = supportRefType;
    }
}
