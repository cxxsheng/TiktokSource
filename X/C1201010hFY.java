package X;

import android.app.Activity;
import androidx.lifecycle.ViewModel;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0hFY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201010hFY extends ViewModel implements InterfaceC1075960dzr {
    public static final /* synthetic */ int f = 0;
    public VideoItemParams a;
    public C1191590h0M b;
    public IDuxToastOperation c;
    public String d = "click_video";
    public final NextLiveData<Integer> e = new NextLiveData<>();

    public final void Yk1(int i) {
        Aweme aweme;
        Video video;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Activity activityP;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        FeedPlayerContext feedPlayerContext;
        VideoItemParams videoItemParams = this.a;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (video = aweme.getVideo()) != null) {
            float duration = (i / video.getDuration()) * 100.0f;
            VideoItemParams videoItemParams2 = this.a;
            if (videoItemParams2 != null && (interfaceC1659530tB62 = videoItemParams2.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB62.feedPlayerContext()) != null) {
                feedPlayerContext.seek(aweme, duration);
            }
            VideoItemParams videoItemParams3 = this.a;
            if (videoItemParams3 != null && (interfaceC1659530tB6 = videoItemParams3.mFeedContext) != null && (activityP = interfaceC1659530tB6.getActivityP()) != null) {
                IDuxToastOperation iDuxToastOperation = this.c;
                if (iDuxToastOperation != null) {
                    iDuxToastOperation.dismiss();
                }
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("已定位至 ");
                sb.append(C0QY6.LIZ(i));
                this.c = duxToastV2.LJFF(activityP, new DuxToastContent.DuxToastTextContent(StringBuilderCache.release(sb)), null, new DuxToastTopLocation(C850710XIs.LIZJ(84), 1, 0), Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, false, false, false);
                this.e.postValue(Integer.valueOf(i));
            }
        }
    }
}
