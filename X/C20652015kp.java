package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15kp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20652015kp {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("TokenCmd")
    public Command LIZ;

    @SerializedName("QrcodeUrl")
    public QRCodeInfo LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20652015kp)) {
            return false;
        }
        C20652015kp c20652015kp = (C20652015kp) obj;
        return Intrinsics.areEqual(this.LIZ, c20652015kp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20652015kp.LIZIZ);
    }

    public final int hashCode() {
        Command command = this.LIZ;
        int iHashCode = (command == null ? 0 : command.hashCode()) * 31;
        QRCodeInfo qRCodeInfo = this.LIZIZ;
        return iHashCode + (qRCodeInfo != null ? qRCodeInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownGradeShareInfo(command=");
        sb.append(this.LIZ);
        sb.append(", qrCodeInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Command LIZ() {
        return this.LIZ;
    }

    public final QRCodeInfo LIZIZ() {
        return this.LIZIZ;
    }

    public C20652015kp() {
        this(null, null);
    }

    public C20652015kp(Command command, QRCodeInfo qRCodeInfo) {
        this.LIZ = command;
        this.LIZIZ = qRCodeInfo;
    }
}
