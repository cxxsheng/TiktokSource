package X;

import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RFS, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RFS implements InterfaceC700170RRs {
    public final ShortVideoContext a;
    public final IMediaController b;
    public final C0RFU c;

    @Override // X.InterfaceC700170RRs
    public final int getPriority() {
        return C700190RRu.LIZ();
    }

    public final void LIZ(boolean z) {
        if (z && this.a.isMuted() && !this.a.LJJJ()) {
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "ToolMusicStickerHandler#recoverAudioRecord setMuted");
            this.a.setMuted(false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0RFU] */
    public C0RFS(ShortVideoContext shortVideoContext, IMediaController mediaController) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(mediaController, "mediaController");
        this.a = shortVideoContext;
        this.b = mediaController;
        this.c = new InterfaceC1761450vpU() { // from class: X.0RFU
            @Override // X.InterfaceC1761450vpU
            public final void LIZ() {
            }

            @Override // X.InterfaceC1761450vpU
            public final void LIZIZ(String str) {
                if (str == null || str.length() == 0) {
                    this.LIZ.b.LJJIIJ();
                }
            }
        };
    }

    @Override // X.InterfaceC700170RRs
    public final StickerHandleResponse LJJIJLIJ(C0RFV chain, C0R8K session) {
        ShortVideoSegments shortVideoSegmentsLIZLLL;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.b.LJJLI(this.c);
        CameraComponentModel cameraComponentModel = this.a.b;
        boolean z = cameraComponentModel.p;
        cameraComponentModel.p = false;
        cameraComponentModel.o = false;
        if (session instanceof C700330RSi) {
            C700330RSi c700330RSi = (C700330RSi) session;
            if (C701330RWe.LJJJJLI(c700330RSi.LIZ)) {
                this.b.LJIJJLI(this.c);
            }
            if (C0RQX.LIZ(c700330RSi.LIZ)) {
                this.a.b.o = true;
                if (C0RQX.LJIILLIIL(c700330RSi.LIZ)) {
                    ToolsLogUtil.i(C1339120kqJ.LIZIZ, "ToolMusicStickerHandler AudioGraph disableMic");
                    this.a.b.p = true;
                } else if ((!this.a.LJJJ() || (shortVideoSegmentsLIZLLL = this.a.LIZLLL()) == null || shortVideoSegmentsLIZLLL.isEmpty()) && this.a.isMuted()) {
                    ToolsLogUtil.i(C1339120kqJ.LIZIZ, "ToolMusicStickerHandler disableMic");
                    this.a.b.p = true;
                } else {
                    LIZ(z);
                }
            } else {
                LIZ(z);
            }
        } else if (session instanceof C700320RSh) {
            LIZ(z);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return chain.LIZ(session);
    }
}
