package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12RQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12RQ {

    @SerializedName("hint_style")
    public final int LIZ;

    @SerializedName("cancelable")
    public final int LIZIZ;

    @SerializedName("hint_title")
    public final String LIZJ;

    @SerializedName("hint_msg")
    public final String LIZLLL;

    @SerializedName("btn_cancel")
    public final String LJ;

    @SerializedName("btn_sure")
    public final String LJFF;

    public final Object[] LJI() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12RQ) {
            return CheckNpe.checkEqual(((C12RQ) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LaggingRestartConfigData:%s,%s,%s,%s,%s,%s", LJI());
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public C12RQ() {
        this(-1, 0, "建议重启抖音", "目前卡顿严重，影响使用", "取消", "立即重启");
    }

    public C12RQ(int i, int i2, String hintTitle, String hintMsg, String btnCancel, String btnSure) {
        Intrinsics.checkNotNullParameter(hintTitle, "hintTitle");
        Intrinsics.checkNotNullParameter(hintMsg, "hintMsg");
        Intrinsics.checkNotNullParameter(btnCancel, "btnCancel");
        Intrinsics.checkNotNullParameter(btnSure, "btnSure");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = hintTitle;
        this.LIZLLL = hintMsg;
        this.LJ = btnCancel;
        this.LJFF = btnSure;
    }
}
