package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10LS, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10LS {
    public AwemeListPanelParams.ShareFeedStreamType LIZ = AwemeListPanelParams.ShareFeedStreamType.RECOMMEND;
    public Aweme LIZIZ;
    public FeedShareAwemeSimpleInfo LIZJ;
    public String LIZLLL;
    public Object LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public MixStruct LJIIJ;
    public Long LJIIJJI;

    public final String LIZ() {
        switch (C10LQ.LIZ[this.LIZ.ordinal()]) {
            case 1:
                return this.LIZ.toString();
            case 2:
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(this.LJFF);
                return StringBuilderCache.release(sb);
            case 3:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZ);
                sb2.append(this.LJFF);
                return StringBuilderCache.release(sb2);
            case 4:
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LIZ);
                sb3.append(this.LJII);
                return StringBuilderCache.release(sb3);
            case 5:
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.LIZ);
                sb4.append(this.LJIIIIZZ);
                return StringBuilderCache.release(sb4);
            case 6:
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.LIZ);
                sb5.append(this.LJIIIZ);
                return StringBuilderCache.release(sb5);
            default:
                return this.LIZ.toString();
        }
    }

    public final void LIZJ(AwemeListPanelParams.ShareFeedStreamType shareFeedStreamType) {
        Intrinsics.checkNotNullParameter(shareFeedStreamType, "<set-?>");
        this.LIZ = shareFeedStreamType;
    }

    public final void LIZIZ(Aweme aweme) {
        Integer numValueOf;
        if (aweme != null && (numValueOf = Integer.valueOf(aweme.getAwemeType())) != null && numValueOf.intValue() == 128 && aweme != null) {
            VideoControl videoControl = aweme.getVideoControl();
            if (videoControl != null) {
                videoControl.showProgressBar = 0;
            }
            VideoControl videoControl2 = aweme.getVideoControl();
            if (videoControl2 != null) {
                videoControl2.draftProgressBar = 0;
            }
        }
        this.LIZIZ = aweme;
    }
}
