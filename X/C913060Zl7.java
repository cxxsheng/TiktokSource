package X;

import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowView;
import com.bytedance.android.livesdk.floatview.mob.VideoFloatWindowLogger;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.view.ILivePlayerView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import t.TimonTransmit;

/* renamed from: X.0Zl7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913060Zl7 implements ILivePlayerView.PlayerCallback {
    public final /* synthetic */ VideoFloatWindowView LIZ;

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onBufferingEnd() {
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onBufferingStart() {
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onInteractSeiUpdate(Object obj) {
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onPlayComplete() {
        this.LIZ.LJIIL();
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onRoomFinish() {
        this.LIZ.LJIIJ();
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onPlayDisplayed() {
        InnerContextEntity.InnerFloatExtra innerFloatExtra;
        FloatWindowBusinessLine businessLine;
        this.LIZ.LJ(R.id.i_b_res_0x7f0a3f38).setVisibility(0);
        VideoFloatWindowView videoFloatWindowView = this.LIZ;
        Room room = videoFloatWindowView.h;
        if (room != null && room.getStreamType() != LiveMode.AUDIO) {
            ((ImageView) videoFloatWindowView.LJ(R.id.i_8)).setVisibility(8);
        }
        ALogger.i("VideoFloatWindowView", "onfirstframe: view become visible");
        VideoFloatWindowView videoFloatWindowView2 = this.LIZ;
        C913940ZmX c913940ZmX = videoFloatWindowView2.n;
        if (c913940ZmX != null) {
            c913940ZmX.LJIIIZ(true, videoFloatWindowView2.h, videoFloatWindowView2.getContainContext());
        }
        String value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null) {
            VideoFloatWindowView videoFloatWindowView3 = this.LIZ;
            if (roomContextLIZLLL.i7 != null) {
                Lazy<VideoFloatWindowLogger> lazy = VideoFloatWindowLogger.LIZ;
                VideoFloatWindowLogger videoFloatWindowLoggerLIZ = C04KN.LIZ();
                InnerContextEntity innerContextEntity = videoFloatWindowView3.l;
                if (innerContextEntity != null && (innerFloatExtra = innerContextEntity.LJFF) != null && (businessLine = innerFloatExtra.getBusinessLine()) != null) {
                    value = businessLine.getValue();
                }
                videoFloatWindowLoggerLIZ.getClass();
                VideoFloatWindowLogger.LJFF(value);
            }
        }
    }

    public C913060Zl7(VideoFloatWindowView videoFloatWindowView) {
        this.LIZ = videoFloatWindowView;
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onError(String str) {
        this.LIZ.LJIIL();
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onMute(boolean z) {
        this.LIZ.LJ(R.id.i_u_res_0x7f0a3f9e).setSelected(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMute: ");
        sb.append(z);
        ALogger.i("VideoFloatWindowView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onVideoSizeChanged(int i, int i2) {
        boolean z;
        DataCenter mDataCenter;
        DataCenter mDataCenter2;
        if (i < i2) {
            z = true;
        } else {
            z = false;
        }
        if (!VrUtils.LIZLLL(this.LIZ.getMDataCenter()) || (((mDataCenter = this.LIZ.getMDataCenter()) == null || !DataCenterExtensionsKt.isPortrait(mDataCenter, true) || z) && (((mDataCenter2 = this.LIZ.getMDataCenter()) != null && DataCenterExtensionsKt.isPortrait(mDataCenter2, true)) || !z))) {
            VideoFloatWindowView videoFloatWindowView = this.LIZ;
            videoFloatWindowView.j = i;
            videoFloatWindowView.k = i2;
        } else {
            VideoFloatWindowView videoFloatWindowView2 = this.LIZ;
            videoFloatWindowView2.j = i2;
            videoFloatWindowView2.k = i;
        }
        this.LIZ.LJIILIIL();
        View viewLJ = this.LIZ.LJ(R.id.i_f_res_0x7f0a3f8f);
        final VideoFloatWindowView videoFloatWindowView3 = this.LIZ;
        TimonTransmit.android_view_View_post(viewLJ, new Runnable() { // from class: X.0ZlB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Rect rect = new Rect();
                videoFloatWindowView3.LJ(R.id.i_f_res_0x7f0a3f8f).getGlobalVisibleRect(rect);
                VideoFloatWindowView videoFloatWindowView4 = videoFloatWindowView3;
                InterfaceC913090ZlA interfaceC913090ZlA = videoFloatWindowView4.b;
                if (interfaceC913090ZlA != null) {
                    interfaceC913090ZlA.LIZIZ(rect.left, rect.top, videoFloatWindowView4.LJ(R.id.i_f_res_0x7f0a3f8f).getMeasuredWidth(), videoFloatWindowView3.LJ(R.id.i_f_res_0x7f0a3f8f).getMeasuredHeight());
                }
                ALogger.i("VideoFloatWindowView", "onShow --- x: " + rect.left + ", y: " + rect.top + ", width: " + videoFloatWindowView3.LJ(R.id.i_f_res_0x7f0a3f8f).getMeasuredWidth() + ", height: " + videoFloatWindowView3.LJ(R.id.i_f_res_0x7f0a3f8f).getMeasuredHeight());
            }
        });
    }
}
