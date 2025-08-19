package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.03CD, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03CD implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ VideoItemParams b;
    public final /* synthetic */ Aweme c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ float f;

    public C03CD(boolean z, VideoItemParams videoItemParams, Aweme aweme, boolean z2, boolean z3, float f) {
        this.a = z;
        this.b = videoItemParams;
        this.c = aweme;
        this.d = z2;
        this.e = z3;
        this.f = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String eventType;
        String aid;
        Object obj;
        if (this.a) {
            str = "mask_video_click";
        } else {
            str = "video_mask_type";
        }
        Pair[] pairArr = new Pair[6];
        VideoItemParams videoItemParams = this.b;
        Long l = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        pairArr[0] = TuplesKt.to("enter_from", String.valueOf(eventType));
        Aweme aweme = this.c;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[1] = TuplesKt.to("group_id", String.valueOf(aid));
        Aweme aweme2 = this.c;
        if (aweme2 != null) {
            l = aweme2.authorUserId;
        }
        pairArr[2] = TuplesKt.to("author_id", String.valueOf(l));
        boolean z = this.d;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("is_white", obj);
        if (!this.e) {
            str2 = "0";
        }
        pairArr[4] = TuplesKt.to("is_veins", str2);
        pairArr[5] = TuplesKt.to("left_hight_percent", String.valueOf(this.f));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.mask.utils.VideoMaskTracker", "com.ss.android.ugc.aweme.feed.mask.utils.VideoMaskTracker$reportMaskType$1", "run", "()V", "0");
    }
}
