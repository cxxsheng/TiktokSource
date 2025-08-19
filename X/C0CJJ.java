package X;

import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CJJ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CJJ {
    @JvmStatic
    public static QuickInteractTask LIZ(String score, ILinkMicQuickInteract quickInteract) {
        Intrinsics.checkNotNullParameter(score, "score");
        Intrinsics.checkNotNullParameter(quickInteract, "quickInteract");
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        C307130Bu8.e.getClass();
        return new QuickInteractTask(strLJJJJZI, C307120Bu7.LIZIZ(score), 4, quickInteract);
    }
}
