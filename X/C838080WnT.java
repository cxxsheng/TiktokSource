package X;

import android.os.Bundle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WnT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838080WnT {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final String LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C838080WnT) {
            return CheckNpe.checkEqual(((C838080WnT) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VoiceChatEnterParams:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final Bundle LIZ() {
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", this.LIZ);
        bundle.putString("enter_method", this.LIZIZ);
        bundle.putString("format_digital_human_id", this.LIZJ);
        bundle.putString("format_owner_id", String.valueOf(this.LIZLLL));
        bundle.putString("format_id", String.valueOf(this.LJ));
        bundle.putString("chat_id", this.LJFF);
        return bundle;
    }

    public C838080WnT(String enterFrom, String enterMethod, String digitalId, long j, long j2, String chatId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(digitalId, "digitalId");
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        this.LIZ = enterFrom;
        this.LIZIZ = enterMethod;
        this.LIZJ = digitalId;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = chatId;
    }
}
