package X;

import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.LiveStreamType;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.player.FeedShareVideoPlayerManager$getLiveAudioProcessor$1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.144l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202480144l extends AbstractC202471144c {
    public final InterfaceC202478144j g;
    public final LivePlayerView h;
    public final ILivePlayerClient i;
    public final ImageView j;

    @Override // X.AbstractC202471144c, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
    }

    public final void onRenderPlayPreparedEvent() {
        if (AnonymousClass1477.a.LIZIZ()) {
            this.i.setAudioProcessor(new FeedShareVideoPlayerManager$getLiveAudioProcessor$1(), true);
        }
    }

    public final void onRenderFirstFrameEvent() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mAweme.aid = ");
        Aweme aweme = this.b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C147P.LIZ("FeedLiveViewHolder", StringBuilderCache.release(sb));
        C147P.LIZ("floatWindowViewHolder", "@@@ mCover.visibility");
        this.e = false;
        this.a.onRenderFirstFrame(null);
        this.d = true;
        this.f.setVisibility(4);
    }

    @Override // X.C146V
    public final void f2(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy recoveryCall: ");
        sb.append(z);
        C147P.LIZ("FeedLiveViewHolder", StringBuilderCache.release(sb));
        this.d = false;
        this.i.release();
    }

    @Override // X.C146V
    public final void LLZLL(Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPausePlay aweme.aid = ");
        sb.append(aweme.getAid());
        sb.append(", mAweme.aid = ");
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C147P.LIZ("FeedLiveViewHolder", StringBuilderCache.release(sb));
    }

    @Override // X.C146V
    public final void C0(Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryResumePlay aweme.aid = ");
        sb.append(aweme.getAid());
        sb.append(", mAweme.aid = ");
        Aweme aweme2 = this.b;
        String aid2 = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C147P.LIZ("FeedLiveViewHolder", StringBuilderCache.release(sb));
        String aid3 = aweme.getAid();
        Aweme aweme3 = this.b;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        }
        if (Intrinsics.areEqual(aid3, aid2)) {
            i2();
            this.i.resume();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C202480144l(View view, C146Q playStatusCallback) {
        super(view, playStatusCallback);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(playStatusCallback, "playStatusCallback");
        this.g = playStatusCallback;
        LivePlayerView livePlayerView = (LivePlayerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oz2);
        this.h = livePlayerView;
        this.i = livePlayerView.getClient();
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tia);
    }

    @Override // X.C146V
    public final void LLJJIJI(int i, int i2, Aweme aweme) {
        String aid;
        Aweme aweme2;
        IRoom liveRoom;
        long jLJIILJJIL;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPlay aweme.aid = ");
        sb.append(aweme.getAid());
        sb.append(", mAweme.aid = ");
        Aweme aweme3 = this.b;
        String aid2 = null;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C147P.LIZ("FeedLiveViewHolder", StringBuilderCache.release(sb));
        h2(aweme);
        String aid3 = aweme.getAid();
        Aweme aweme4 = this.b;
        if (aweme4 != null) {
            aid2 = aweme4.getAid();
        }
        if (Intrinsics.areEqual(aid3, aid2) && (aweme2 = this.b) != null && (liveRoom = aweme2.getLiveRoom()) != null) {
            AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
            AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
            if (anonymousClass1478 != null) {
                jLJIILJJIL = anonymousClass1478.LJIILJJIL();
            } else {
                jLJIILJJIL = -1;
            }
            LiveRequest.Builder builder = new LiveRequest.Builder();
            String multiStreamData = liveRoom.getMultiStreamData();
            Intrinsics.checkNotNullExpressionValue(multiStreamData, "getMultiStreamData(...)");
            builder.streamData(multiStreamData);
            builder.LIZJ(LiveStreamType.VIDEO);
            if (!anonymousClass1477.LIZIZ()) {
                builder.LJIILIIL = jLJIILJJIL;
            }
            this.i.stream(builder.build(), new ALambdaS924S0100000_40(this, 143));
            C20167913ow.LIZ.c = aweme.getAid();
        }
    }
}
