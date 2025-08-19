package X;

import android.opengl.GLSurfaceView;
import android.util.Log;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TaskState;
import com.bytedance.android.livesdk.revenue.interact.animation.RevTaskState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.0QGT, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QGT implements C0QHI {
    public final /* synthetic */ InterfaceC671660QGb LIZ;

    @Override // X.C0QHI
    public final FrameLayout LIZ() {
        InterfaceC671660QGb interfaceC671660QGb = this.LIZ;
        if (interfaceC671660QGb != null) {
            return interfaceC671660QGb.LIZ();
        }
        return null;
    }

    @Override // X.C0QHI
    public final GLSurfaceView LIZIZ() {
        InterfaceC671660QGb interfaceC671660QGb = this.LIZ;
        if (interfaceC671660QGb != null) {
            return interfaceC671660QGb.LIZIZ();
        }
        return null;
    }

    public C0QGT(InterfaceC671660QGb interfaceC671660QGb) {
        this.LIZ = interfaceC671660QGb;
    }

    @Override // X.C0QHI
    public final void LIZJ(GiftMetaInfo giftMetaInfo, TaskState taskState) {
        C671840QGt c671840QGt;
        RevTaskState revTaskState;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("3d兼容-notifyAnimationPlayComplete stacktrace ");
        sb.append(Log.getStackTraceString(new Throwable()));
        ALogger.e("3d兼容", StringBuilderCache.release(sb));
        InterfaceC671660QGb interfaceC671660QGb = this.LIZ;
        if (interfaceC671660QGb != null) {
            if (giftMetaInfo != null) {
                c671840QGt = new C671840QGt(giftMetaInfo.LIZ, giftMetaInfo.getSenderUid(), giftMetaInfo.getReceiverUids(), giftMetaInfo.LIZLLL, giftMetaInfo.LJ, giftMetaInfo.LJFF, giftMetaInfo.LJI, giftMetaInfo.LJII, giftMetaInfo.LJIIIIZZ, giftMetaInfo.getSchema(), giftMetaInfo.getGift(), giftMetaInfo.getScript(), giftMetaInfo.LJIIL);
            } else {
                c671840QGt = null;
            }
            if (taskState != null) {
                int i = C0QGX.LIZ[taskState.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            revTaskState = RevTaskState.CANCEL;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        revTaskState = RevTaskState.COMPLETE;
                    }
                } else {
                    revTaskState = RevTaskState.START;
                }
            } else {
                revTaskState = null;
            }
            interfaceC671660QGb.LIZJ(c671840QGt, revTaskState);
        }
    }
}
