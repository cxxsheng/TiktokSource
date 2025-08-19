package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2382161I6x {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("title_description_for_new")
    public final String LIZIZ;

    @SerializedName("title_description")
    public final String LIZJ;

    @SerializedName("material_process_percentage")
    public final int LIZLLL;

    @SerializedName("material_process_percentage_internal")
    public final int LJ;

    @SerializedName("recommend_template_process_percentage")
    public final int LJFF;

    @SerializedName("recommend_template_process_percentage_interval")
    public final int LJI;

    @SerializedName("download_resource_process_percentage")
    public final int LJII;

    @SerializedName("download_resource_process_percentage_interval")
    public final int LJIIIIZZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2382161I6x) {
            return CheckNpe.checkEqual(((C2382161I6x) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadingUiConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public C2382161I6x() {
        this("合成中，很快就好…", "作品发布前素材仅在你的手机上进行处理，不会上传服务器", "请不要在完成加载前退出", 20, 100, 50, 100, 30, 400);
    }

    public C2382161I6x(String title, String titleDescForNew, String titleDesc, int i, int i2, int i3, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleDescForNew, "titleDescForNew");
        Intrinsics.checkNotNullParameter(titleDesc, "titleDesc");
        this.LIZ = title;
        this.LIZIZ = titleDescForNew;
        this.LIZJ = titleDesc;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = i5;
        this.LJIIIIZZ = i6;
    }
}
