package X;

import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ytK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879150ytK extends AbstractC1879160ytL {
    public final NPApplyTarget LIZIZ;
    public final ArrayList<TrackChangeInfo> LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1879150ytK(TaskStatus taskStatus, NPApplyTarget nPApplyTarget, ArrayList<TrackChangeInfo> arrayList) {
        super(taskStatus);
        Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
        this.LIZIZ = nPApplyTarget;
        this.LIZJ = arrayList;
    }
}
