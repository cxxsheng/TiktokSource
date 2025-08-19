package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nlR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451420nlR {
    public final MessageSource LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1451420nlR) {
            return CheckNpe.checkEqual(((C1451420nlR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatWindowTipsV2:%s,%s,%s,%s", LIZ());
    }

    public C1451420nlR(MessageSource messageSource, String content, String actionName, int i) {
        Intrinsics.checkNotNullParameter(messageSource, "messageSource");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        this.LIZ = messageSource;
        this.LIZIZ = content;
        this.LIZJ = actionName;
        this.LIZLLL = i;
    }
}
