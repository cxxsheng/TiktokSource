package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Yzl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896660Yzl {
    public final String LIZ = "/aweme/v2/search/ai/stream/";

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchSseDataAppendModuleConfig:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C896660Yzl)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C896660Yzl) obj).LIZ}, new Object[]{this.LIZ});
    }
}
