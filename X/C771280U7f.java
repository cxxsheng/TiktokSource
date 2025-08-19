package X;

import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U7f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771280U7f extends AbstractC771380U7p {
    public final NPApplyTarget LIZ;
    public final ArrayList<TrackChangeInfo> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C771280U7f)) {
            return false;
        }
        C771280U7f c771280U7f = (C771280U7f) obj;
        return Intrinsics.areEqual(this.LIZ, c771280U7f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c771280U7f.LIZIZ);
    }

    public final int hashCode() {
        NPApplyTarget nPApplyTarget = this.LIZ;
        int iHashCode = (nPApplyTarget == null ? 0 : nPApplyTarget.hashCode()) * 31;
        ArrayList<TrackChangeInfo> arrayList = this.LIZIZ;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateApplySuccess(target=");
        sb.append(this.LIZ);
        sb.append(", trackChangeInfos=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C771280U7f(NPApplyTarget nPApplyTarget, ArrayList<TrackChangeInfo> arrayList) {
        this.LIZ = nPApplyTarget;
        this.LIZIZ = arrayList;
    }
}
