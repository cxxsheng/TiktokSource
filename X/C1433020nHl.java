package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1433020nHl {

    @SerializedName("sticker_id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LIZIZ;

    @SerializedName("tea_log_params")
    public final String LIZJ;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public final String LIZLLL;

    @SerializedName("arg1")
    public final String LJ;

    @SerializedName("arg2")
    public final String LJFF;

    @SerializedName("arg3")
    public final String LJI;

    public final Object[] LJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1433020nHl) {
            return CheckNpe.checkEqual(((C1433020nHl) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveInteractStickerInfoManager$InteractStickerInfo:%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public C1433020nHl(String stickerID, String extra, String teaLogParams, String messageType, String arg1, String arg2, String arg3) {
        Intrinsics.checkNotNullParameter(stickerID, "stickerID");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(teaLogParams, "teaLogParams");
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(arg1, "arg1");
        Intrinsics.checkNotNullParameter(arg2, "arg2");
        Intrinsics.checkNotNullParameter(arg3, "arg3");
        this.LIZ = stickerID;
        this.LIZIZ = extra;
        this.LIZJ = teaLogParams;
        this.LIZLLL = messageType;
        this.LJ = arg1;
        this.LJFF = arg2;
        this.LJI = arg3;
    }
}
