package X;

import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.fuctiontrack.video.VideoItemView;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SSY, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SSY extends C0SSX {
    public final AppCompatActivity LJIIIIZZ;
    public final TrackPanel LJIIIZ;
    public final String LJIIJ;
    public final C0STM LJIIJJI;
    public C0STW LJIIL;
    public final VideoItemView.LabelType LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;

    @Override // X.C0SSX, X.InterfaceC725990STa
    public final int LJFF() {
        return 6;
    }

    @Override // X.C0SSX, X.InterfaceC725990STa
    public final long LJIIJ() {
        return 33L;
    }

    @Override // X.C0SSX, X.InterfaceC725990STa
    public final int getItemHeight() {
        int i = C0STN.f;
        return C0STN.f;
    }

    @Override // X.C0SSX, X.InterfaceC725990STa
    public final void onScrollChanged() {
        if (this.LJ) {
            return;
        }
        float f = C0STN.f / 2.0f;
        if (Math.abs(this.LJIILJJIL - this.LIZ.getScrollX()) >= C0STN.g / 2.0f) {
            this.LJIILJJIL = this.LIZ.getScrollX();
            TrackPanel.LJIJJ(this.LJIIIZ, false, null, 3);
        } else {
            if (Math.abs(this.LJIILL - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.LIZ)) < f) {
                return;
            }
            this.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.LIZ);
            TrackPanel.LJIJJ(this.LJIIIZ, false, null, 3);
        }
    }

    @Override // X.C0SSX, X.InterfaceC725990STa
    public final void LJIIIZ(boolean z, Pair pair) {
        AbstractC726070STi abstractC726070STi;
        VideoItemView videoItemView;
        AbstractC726070STi abstractC726070STi2;
        VideoItemView videoItemView2;
        C0SSS c0sss;
        super.LJIIIZ(z, pair);
        if (!z) {
            LJIILL(pair);
        }
        C0STW c0stw = null;
        if (pair != null && (c0sss = (C0SSS) pair.getSecond()) != null) {
            c0stw = c0sss.LIZIZ;
        }
        if (!Intrinsics.areEqual(this.LJIIL, c0stw)) {
            C0STW c0stw2 = this.LJIIL;
            if ((c0stw2 instanceof C0STN) && (abstractC726070STi2 = (AbstractC726070STi) c0stw2) != null && (videoItemView2 = (VideoItemView) abstractC726070STi2.LJIIIZ()) != null) {
                videoItemView2.LJFF(VideoItemView.LabelType.NONE);
            }
            if ((c0stw instanceof C0STN) && (abstractC726070STi = (AbstractC726070STi) c0stw) != null && (videoItemView = (VideoItemView) abstractC726070STi.LJIIIZ()) != null) {
                videoItemView.LJFF(this.LJIILIIL);
            }
        }
        this.LJIIL = c0stw;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0SSb] */
    @Override // X.InterfaceC725990STa
    public final C0STW LJIIIIZZ(TrackGroup parent, NLETrackSlot slot, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(slot, "slot");
        return new C0STN(this.LJIIIIZZ, new C0STO() { // from class: X.0SSb
            @Override // X.C0STO
            public final void LIZIZ() {
                TrackPanel.LJIJJ(this.LIZ.LJIIIZ, false, null, 3);
            }

            @Override // X.C0STO
            public final Bitmap LIZ(int i2, String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                return this.LIZ.LJIIIZ.LJIILL(i2, path);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0SSY(AppCompatActivity activity, TrackPanel trackPanel, TrackGroup trackGroup, C0SSA container, C0SSO playController, C0SSM frameDelegate) {
        super(trackGroup, container, playController, frameDelegate);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(trackPanel, "trackPanel");
        Intrinsics.checkNotNullParameter(trackGroup, "trackGroup");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(playController, "playController");
        Intrinsics.checkNotNullParameter(frameDelegate, "frameDelegate");
        this.LJIIIIZZ = activity;
        this.LJIIIZ = trackPanel;
        this.LJIIJ = "MuxerTrackAdapter";
        C0STM c0stm = new C0STM(trackGroup, C0STN.f, C0SSX.LJII);
        trackPanel.LJII(c0stm);
        this.LJIIJJI = c0stm;
        this.LJIILIIL = VideoItemView.LabelType.NONE;
    }

    @Override // X.InterfaceC725990STa
    public final void LIZIZ(NLETrackSlot slot, long j, long j2, long j3, boolean z, HorizontallyState side) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(side, "side");
        String str = this.LJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClip  ");
        sb.append(slot);
        sb.append(' ');
        sb.append(j);
        sb.append(' ');
        sb.append(j2);
        sb.append(' ');
        sb.append(j3);
        C721270SAw.LIZIZ(str, StringBuilderCache.release(sb));
        InterfaceC725820SSj trackGroupActionListener = this.LIZ.getTrackGroupActionListener();
        if (trackGroupActionListener != null) {
            trackGroupActionListener.LIZIZ(slot, j, j2, j3, z, side);
        }
    }

    @Override // X.InterfaceC725990STa
    public final void LIZLLL(int i, int i2, long j, long j2, long j3, NLETrackSlot slot, boolean z) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        C721270SAw.LIZIZ(this.LJIIJ, "onMove ");
    }
}
