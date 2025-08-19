package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ugg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782910Ugg {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChannelMemberSubTitleViewBinder$SubTitle:%s", this.LIZ);
    }

    public C782910Ugg(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C782910Ugg)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C782910Ugg) obj).LIZ}, new Object[]{this.LIZ});
    }
}
