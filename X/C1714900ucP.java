package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ucP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1714900ucP {
    public final String LIZ;
    public final Message LIZIZ;
    public boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1714900ucP) {
            return CheckNpe.checkEqual(((C1714900ucP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DspMusicMessageClickEvent:%s,%s,%s", LIZ());
    }

    public C1714900ucP(Message message, String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = musicId;
        this.LIZIZ = message;
        this.LIZJ = false;
    }
}
