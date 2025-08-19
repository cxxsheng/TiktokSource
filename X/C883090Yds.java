package X;

import android.os.Message;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.search.components.media.longvideo.SearchLongVideoPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.longvideo.model.EpisodeInfo;
import com.ss.android.ugc.aweme.search.components.media.longvideo.model.LongAweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883090Yds implements WeakHandler.IHandler, InterfaceC872110Y3a {
    public final InterfaceC873680Y9b a;
    public final C883120Ydv b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 894));

    @Override // X.InterfaceC872110Y3a
    public final void LJJLI() {
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            interfaceC873680Y9b.LJJLI();
        }
    }

    public final WeakHandler LIZ() {
        return (WeakHandler) this.c.getValue();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIIZZ() {
        QmiHandler.removeMessages2(LIZ(), 16);
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            interfaceC873680Y9b.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIZ() {
        QmiHandler.removeMessages2(LIZ(), 16);
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            interfaceC873680Y9b.LJIIIZ();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void onDestroy() {
        QmiHandler.removeCallbacksAndMessages2(LIZ(), null);
        QmiHandler.removeMessages2(LIZ(), 16);
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            interfaceC873680Y9b.releaseMedia();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJLJLLL(long j) {
        String albumId;
        LongAweme longAweme;
        EpisodeInfo episodeInfo;
        QmiHandler.removeMessages2(LIZ(), 16);
        Message message = new Message();
        message.what = 16;
        C883120Ydv c883120Ydv = this.b;
        if (c883120Ydv == null || (longAweme = c883120Ydv.LJFF) == null || (episodeInfo = longAweme.getEpisodeInfo()) == null || (albumId = episodeInfo.getAlbumId()) == null) {
            albumId = "null";
        }
        message.obj = albumId;
        LIZ().sendMessageDelayed(message, j);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        String albumId;
        LongAweme longAweme;
        EpisodeInfo episodeInfo;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 16) {
            Object obj = msg.obj;
            if (obj instanceof String) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                C883120Ydv c883120Ydv = this.b;
                if (c883120Ydv != null && (longAweme = c883120Ydv.LJFF) != null && (episodeInfo = longAweme.getEpisodeInfo()) != null) {
                    albumId = episodeInfo.getAlbumId();
                } else {
                    albumId = null;
                }
                if (StringUtils.equal(str, albumId)) {
                    InterfaceC873680Y9b interfaceC873680Y9b = this.a;
                    if (interfaceC873680Y9b != null) {
                        interfaceC873680Y9b.LJJLIIIJLJLI();
                    }
                    EventBusWrapper.post(new C873320Y7r());
                }
            }
        }
    }

    public C883090Yds(SearchLongVideoPlayerCore searchLongVideoPlayerCore, C883120Ydv c883120Ydv) {
        this.a = searchLongVideoPlayerCore;
        this.b = c883120Ydv;
    }
}
