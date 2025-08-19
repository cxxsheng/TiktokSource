package X;

import android.widget.ImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15NS, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15NS {
    public final String LIZ;
    public final StreakState LIZIZ;
    public final String LIZJ;
    public final WeakReference<ImageView> LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15NS)) {
            return false;
        }
        C15NS c15ns = (C15NS) obj;
        return Intrinsics.areEqual(this.LIZ, c15ns.LIZ) && this.LIZIZ == c15ns.LIZIZ && Intrinsics.areEqual(this.LIZJ, c15ns.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c15ns.LIZLLL) && Intrinsics.areEqual(this.LJ, c15ns.LJ) && Intrinsics.areEqual(this.LJFF, c15ns.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        WeakReference<ImageView> weakReference = this.LIZLLL;
        return ((((iHashCode + (weakReference == null ? 0 : weakReference.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContinuesChatLoadImageParams(level=");
        sb.append(this.LIZ);
        sb.append(", state=");
        sb.append(this.LIZIZ);
        sb.append(", petElfInfo=");
        sb.append(this.LIZJ);
        sb.append(", imageView=");
        sb.append(this.LIZLLL);
        sb.append(", callId=");
        sb.append(this.LJ);
        sb.append(", from=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C15NS(StreakState state, WeakReference weakReference, String callId) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(callId, "callId");
        this.LIZ = LiveAudienceAvatarConfig.DEFAULT;
        this.LIZIZ = state;
        this.LIZJ = "";
        this.LIZLLL = weakReference;
        this.LJ = callId;
        this.LJFF = "open_push_dialog";
    }
}
