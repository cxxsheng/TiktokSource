package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.LabelCandidate;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20274414Ep {
    public final Context LIZ;
    public final VideoItemParams LIZIZ;
    public final LabelCandidate LIZJ;
    public final Function0<Map<String, String>> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20274414Ep) {
            return CheckNpe.checkEqual(((C20274414Ep) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateTagProduceParam:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20274414Ep(Context context, VideoItemParams videoItemParams, LabelCandidate label, Function0<? extends Map<String, String>> clickTrack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(clickTrack, "clickTrack");
        this.LIZ = context;
        this.LIZIZ = videoItemParams;
        this.LIZJ = label;
        this.LIZLLL = clickTrack;
    }
}
