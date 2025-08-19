package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.replay.floatwindow.ReplayFloatWindowManager;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06h9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1716806h9 {
    public final Context LIZ;
    public VideoContext LIZIZ;
    public final C1716906hA LIZJ;
    public final Lazy LIZLLL;
    public final List<InterfaceC1717706hI> LJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.06hA] */
    public C1716806h9(Context context, final C1718006hL c1718006hL) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZJ = new IVideoPlayListener.Stub(c1718006hL) { // from class: X.06hA
            public final C1718006hL a;

            {
                this.a = c1718006hL;
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                ReplayFloatWindowManager replayFloatWindowManagerLIZIZ;
                InterfaceC1725006iT interfaceC1725006iT = (InterfaceC1725006iT) this.b.LIZLLL.getValue();
                if (interfaceC1725006iT != null && (replayFloatWindowManagerLIZIZ = interfaceC1725006iT.LIZIZ()) != null && replayFloatWindowManagerLIZIZ.LIZLLL()) {
                    return;
                }
                Iterator it = ((ArrayList) this.b.LJ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1717706hI) it.next()).LJIJ();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                ReplayFloatWindowManager replayFloatWindowManagerLIZIZ;
                InterfaceC1725006iT interfaceC1725006iT = (InterfaceC1725006iT) this.b.LIZLLL.getValue();
                if (interfaceC1725006iT != null && (replayFloatWindowManagerLIZIZ = interfaceC1725006iT.LIZIZ()) != null && replayFloatWindowManagerLIZIZ.LIZLLL()) {
                    return;
                }
                Iterator it = ((ArrayList) this.b.LJ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1717706hI) it.next()).onRenderStart();
                }
                C1718006hL c1718006hL2 = this.a;
                if (c1718006hL2 != null && playEntity != null) {
                    ((InterfaceC1162304Zu) c1718006hL2.c.LIZ(c1718006hL2, C1718006hL.F[0])).setValue(playEntity);
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSeekStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
                ReplayFloatWindowManager replayFloatWindowManagerLIZIZ;
                InterfaceC1725006iT interfaceC1725006iT = (InterfaceC1725006iT) this.b.LIZLLL.getValue();
                if (interfaceC1725006iT != null && (replayFloatWindowManagerLIZIZ = interfaceC1725006iT.LIZIZ()) != null && replayFloatWindowManagerLIZIZ.LIZLLL()) {
                    return;
                }
                Iterator it = ((ArrayList) this.b.LJ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1717706hI) it.next()).LIZIZ();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
                ReplayFloatWindowManager replayFloatWindowManagerLIZIZ;
                InterfaceC1725006iT interfaceC1725006iT = (InterfaceC1725006iT) this.b.LIZLLL.getValue();
                if (interfaceC1725006iT != null && (replayFloatWindowManagerLIZIZ = interfaceC1725006iT.LIZIZ()) != null && replayFloatWindowManagerLIZIZ.LIZLLL()) {
                    return;
                }
                Iterator it = ((ArrayList) this.b.LJ).iterator();
                while (it.hasNext()) {
                    InterfaceC1717706hI interfaceC1717706hI = (InterfaceC1717706hI) it.next();
                    if (videoStateInquirer != null) {
                        interfaceC1717706hI.onProgressUpdate(videoStateInquirer.getCurrentPosition(), videoStateInquirer.getDuration());
                    }
                    interfaceC1717706hI.LIZ();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                ReplayFloatWindowManager replayFloatWindowManagerLIZIZ;
                InterfaceC1725006iT interfaceC1725006iT = (InterfaceC1725006iT) this.b.LIZLLL.getValue();
                if (interfaceC1725006iT != null && (replayFloatWindowManagerLIZIZ = interfaceC1725006iT.LIZIZ()) != null && replayFloatWindowManagerLIZIZ.LIZLLL()) {
                    return;
                }
                if (videoStateInquirer != null) {
                    i = videoStateInquirer.getCurrentPosition();
                    i2 = videoStateInquirer.getDuration();
                }
                Iterator it = ((ArrayList) this.b.LJ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1717706hI) it.next()).onProgressUpdate(i, i2);
                }
                C1718006hL c1718006hL2 = this.a;
                if (c1718006hL2 != null && playEntity != null) {
                    ((InterfaceC1162304Zu) c1718006hL2.c.LIZ(c1718006hL2, C1718006hL.F[0])).setValue(playEntity);
                }
            }
        };
        this.LIZLLL = C18444074d.LIZ(AFLambdaS299S0000000_3.get$arr$(244));
        this.LJ = new ArrayList();
    }
}
