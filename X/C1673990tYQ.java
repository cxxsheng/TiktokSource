package X;

import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ExtsKt;
import com.ss.android.ugc.aweme.feed.adapter.snapshot.VideoSnapshotAbility;
import kotlin.jvm.internal.ALambdaS506S0200000_33;

/* renamed from: X.0tYQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673990tYQ {
    public final /* synthetic */ VideoSnapshotAbility LIZ;

    public C1673990tYQ(VideoSnapshotAbility videoSnapshotAbility) {
        this.LIZ = videoSnapshotAbility;
    }

    public final boolean LIZ(C1CSQ c1csq) {
        boolean z;
        VideoSnapshotAbility videoSnapshotAbility = this.LIZ;
        if (videoSnapshotAbility.LIZLLL == 2) {
            z = true;
        } else {
            z = false;
        }
        ExtsKt.onTrue(z, new ALambdaS506S0200000_33(videoSnapshotAbility, c1csq, 20));
        return z;
    }
}
