package X;

import android.graphics.Canvas;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SSX, reason: invalid class name */
/* loaded from: classes10.dex */
public abstract class C0SSX implements InterfaceC725990STa {
    public static final int LJI = C726000STb.LIZLLL;
    public static final int LJII = C726000STb.LJ;
    public final TrackGroup LIZ;
    public final C0SSA LIZIZ;
    public final InterfaceC725790SSg LIZJ;
    public final C0SSQ LIZLLL;
    public boolean LJ;
    public final Map<NLETrackSlot, C0SSS> LJFF;

    @Override // X.InterfaceC725990STa
    public boolean LJ() {
        return !(this instanceof C0SSU);
    }

    @Override // X.InterfaceC725990STa
    public int LJFF() {
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // X.InterfaceC725990STa
    public boolean LJI() {
        return !(this instanceof C0SSU);
    }

    @Override // X.InterfaceC725990STa
    public void LJII() {
    }

    @Override // X.InterfaceC725990STa
    public long LJIIJ() {
        return 100L;
    }

    @Override // X.InterfaceC725990STa
    public void LJIIJJI(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    @Override // X.InterfaceC725990STa
    public void onScrollChanged() {
    }

    @Override // X.InterfaceC725990STa
    public final int LJIILIIL() {
        return LJII;
    }

    @Override // X.InterfaceC725990STa
    public int getItemHeight() {
        return LJI;
    }

    @Override // X.InterfaceC725990STa
    public void LJIIL() {
        this.LIZJ.pause();
    }

    @Override // X.InterfaceC725990STa
    public int LIZJ(int i) {
        return this.LIZ.getPaddingTop() + (i * (getItemHeight() + LJII));
    }

    @Override // X.InterfaceC725990STa
    public final void LIZ(NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        InterfaceC725820SSj trackGroupActionListener = this.LIZ.getTrackGroupActionListener();
        if (trackGroupActionListener != null) {
            trackGroupActionListener.LIZ(slot);
        }
    }

    public final void LJIILL(Pair<? extends NLETrackSlot, C0SSS> pair) {
        double dFloor;
        if (pair == null) {
            return;
        }
        NLETrackSlot first = pair.getFirst();
        int itemHeight = pair.getSecond().LIZ * (getItemHeight() + LJII);
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.LIZ);
        int itemHeight2 = itemHeight - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        if (itemHeight2 >= 0) {
            itemHeight2 = ((itemHeight + getItemHeight()) - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) - this.LIZ.getMeasuredHeight();
            if (itemHeight2 <= 0) {
                itemHeight2 = 0;
            }
        }
        this.LIZ.LJIIJJI(itemHeight2);
        long duration = first.getDuration() / 1000;
        float scrollX = this.LIZ.getScrollX() / this.LIZ.getTimelineScale();
        if (scrollX < first.LJIIJJI() / r4) {
            dFloor = Math.ceil((first.LJIIJJI() / r4) * this.LIZ.getTimelineScale());
        } else if (scrollX < (first.LJIIJJI() / r4) + duration) {
            return;
        } else {
            dFloor = Math.floor(((first.LIZLLL() / r4) * this.LIZ.getTimelineScale()) - 2);
        }
        int i = (int) dFloor;
        if (i >= 0) {
            C0SSB callback = this.LIZ.getCallback();
            if (callback != null) {
                callback.LIZIZ();
            }
            this.LIZIZ.LJLL(i - this.LIZ.getScrollX());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c7, code lost:
    
        r9.put(r7, r10);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(java.util.List r20) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0SSX.LJIILLIIL(java.util.List):void");
    }

    @Override // X.InterfaceC725990STa
    public void LJIIIZ(boolean z, Pair pair) {
        if (!z && pair != null) {
            this.LIZJ.pause();
        }
    }

    public void LJIILJJIL(C0STW holder, NLETrackSlot slot, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(slot, "slot");
        holder.setSegment(slot);
        if (holder.getView() instanceof AbstractC726050STg) {
            View view = holder.getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.ugc.android.editor.track.fuctiontrack.keyframe.BaseTrackKeyframeItemView");
            ((AbstractC726050STg) view).setFrameDelegate(this.LIZLLL);
        }
    }

    public C0SSX(TrackGroup trackGroup, C0SSA container, InterfaceC725790SSg controller, C0SSQ frameDelegate) {
        Intrinsics.checkNotNullParameter(trackGroup, "trackGroup");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(frameDelegate, "frameDelegate");
        this.LIZ = trackGroup;
        this.LIZIZ = container;
        this.LIZJ = controller;
        this.LIZLLL = frameDelegate;
        this.LJ = true;
        this.LJFF = new LinkedHashMap();
    }
}
