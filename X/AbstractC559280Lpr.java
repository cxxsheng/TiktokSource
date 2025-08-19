package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Message;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.IMDetailFeedContextImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lpr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC559280Lpr implements InterfaceC559400Lq3 {
    public final IMDetailFeedContextImpl LIZ;

    public final String LJ() {
        Message messageLJIIL = this.LIZ.LJIIL();
        this.LIZ.LJIIJJI();
        if (C559290Lps.LIZIZ((FragmentActivity) this.LIZ.LJIIIZ(), messageLJIIL)) {
            return "im_item_play_page";
        }
        return "chat_video_detail";
    }

    public final String LIZLLL() {
        Message messageLJIIL = this.LIZ.LJIIL();
        if (messageLJIIL != null && C1729600v07.LJJJIL(messageLJIIL)) {
            return "pic";
        }
        Message messageLJIIL2 = this.LIZ.LJIIL();
        if (messageLJIIL2 != null && C1729600v07.LJJJJ(messageLJIIL2)) {
            return UGCMonitor.TYPE_VIDEO;
        }
        return "share_video";
    }

    public AbstractC559280Lpr(IMDetailFeedContextImpl imContext) {
        Intrinsics.checkNotNullParameter(imContext, "imContext");
        this.LIZ = imContext;
    }
}
