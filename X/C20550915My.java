package X;

import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.WebcastAnnouncementInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15My, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20550915My {
    public final WebcastAnnouncementInfo LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveAnnouncementInfoEvent:%s", this.LIZ);
    }

    public C20550915My(WebcastAnnouncementInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = info;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20550915My)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C20550915My) obj).LIZ}, new Object[]{this.LIZ});
    }
}
