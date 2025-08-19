package X;

import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18jF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21406618jF implements InterfaceC21407218jL {
    public static final /* synthetic */ int j = 0;
    public final InterfaceC21407218jL a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public InterfaceC21407118jK e;
    public InterfaceC21406918jI f;
    public final C21407018jJ g = new InterfaceC21407118jK() { // from class: X.18jJ
        @Override // X.InterfaceC21407118jK
        public final void LIZ() {
            InterfaceC21407118jK interfaceC21407118jK = this.LIZ.e;
            if (interfaceC21407118jK != null) {
                interfaceC21407118jK.LIZ();
            }
        }

        @Override // X.InterfaceC21407118jK
        public final void LIZLLL() {
            InterfaceC21407118jK interfaceC21407118jK = this.LIZ.e;
            if (interfaceC21407118jK != null) {
                interfaceC21407118jK.LIZLLL();
            }
        }

        @Override // X.InterfaceC21407118jK
        public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
            InterfaceC21407118jK interfaceC21407118jK = this.LIZ.e;
            if (interfaceC21407118jK != null) {
                interfaceC21407118jK.LIZIZ(i, i2, scaleType);
            }
        }
    };
    public final C21406818jH h = new InterfaceC21406918jI() { // from class: X.18jH
        @Override // X.InterfaceC21406918jI
        public final /* synthetic */ void LIZJ(Map map) {
        }

        @Override // X.InterfaceC21406918jI
        public final void LIZIZ(Exception exc, String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("controller:: monitorInit, ");
            sb.append(exc.getMessage());
            Logger.e("AdAlphaVideoView", StringBuilderCache.release(sb));
            InterfaceC21406918jI interfaceC21406918jI = this.LIZ.f;
            if (interfaceC21406918jI != null) {
                interfaceC21406918jI.LIZIZ(exc, str);
            }
        }

        @Override // X.InterfaceC21406918jI
        public final void LIZ(int i, int i2, String str, String str2, boolean z) {
            InterfaceC21406918jI interfaceC21406918jI = this.LIZ.f;
            if (interfaceC21406918jI != null) {
                interfaceC21406918jI.LIZ(i, i2, str, str2, z);
            }
        }
    };
    public final C21406718jG i = new InterfaceC2354661Gzd() { // from class: X.18jG
        @Override // X.InterfaceC2354661Gzd
        public final boolean LIZ() {
            return !this.LIZ.b;
        }

        @Override // X.InterfaceC2354661Gzd
        public final void onPrepared() {
            C21406618jF c21406618jF = this.LIZ;
            c21406618jF.c = true;
            if (c21406618jF.d) {
                c21406618jF.LIZLLL();
            }
            this.LIZ.getClass();
        }
    };

    @Override // X.InterfaceC21407218jL
    public final void LJII(DataSource dataSource, boolean z) {
    }

    @Override // X.InterfaceC21407218jL
    public final int LJ() {
        return this.a.LJ();
    }

    @Override // X.InterfaceC21407218jL
    public final void cancel() {
        this.a.cancel();
    }

    @Override // X.InterfaceC21407218jL
    public final int getDuration() {
        return this.a.getDuration();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // X.InterfaceC21407218jL
    public final boolean isPlaying() {
        return this.a.isPlaying();
    }

    @Override // X.InterfaceC21407218jL
    public final void pause() {
        this.a.pause();
    }

    @Override // X.InterfaceC21407218jL
    public final void resume() {
        this.a.resume();
    }

    @Override // X.InterfaceC21407218jL
    public final void stop() {
        this.a.stop();
    }

    @Override // X.InterfaceC21407218jL
    public final void LIZLLL() {
        if (this.c) {
            this.a.LIZLLL();
        } else {
            this.d = true;
        }
    }

    @Override // X.InterfaceC21407218jL
    public final String getPlayerType() {
        String playerType = this.a.getPlayerType();
        Intrinsics.checkNotNullExpressionValue(playerType, "getPlayerType(...)");
        return playerType;
    }

    @Override // X.InterfaceC21407218jL
    public final View getView() {
        View view = this.a.getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }

    @Override // X.InterfaceC21407218jL
    public final void release() {
        this.a.release();
        this.c = false;
        this.d = false;
    }

    @Override // X.InterfaceC21407218jL
    public final void reset() {
        this.a.reset();
        this.c = false;
        this.d = false;
    }

    @Override // X.InterfaceC21407218jL
    public final void LIZIZ(InterfaceC21406918jI interfaceC21406918jI) {
        this.f = interfaceC21406918jI;
    }

    @Override // X.InterfaceC21407218jL
    public final InterfaceC21407218jL LJIIIIZZ(InterfaceC21407118jK interfaceC21407118jK) {
        this.e = interfaceC21407118jK;
        return this;
    }

    @Override // X.InterfaceC21407218jL
    public final void LJIIIZ(MaskSrc maskSrc) {
        this.a.LJIIIZ(maskSrc);
    }

    @Override // X.InterfaceC21407218jL
    public final void seekTo(int i) {
        this.a.seekTo(i);
    }

    @Override // X.InterfaceC21407218jL
    public final void setSurface(Surface surface) {
        this.a.setSurface(surface);
    }

    @Override // X.InterfaceC21407218jL
    public final void LJI(DataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.a.LJI(dataSource);
    }

    public final boolean equals(Object obj) {
        C21406618jF c21406618jF;
        InterfaceC21407218jL interfaceC21407218jL = this.a;
        InterfaceC21407218jL interfaceC21407218jL2 = null;
        if ((obj instanceof C21406618jF) && (c21406618jF = (C21406618jF) obj) != null) {
            interfaceC21407218jL2 = c21406618jF.a;
        }
        return Intrinsics.areEqual(interfaceC21407218jL, interfaceC21407218jL2);
    }

    @Override // X.InterfaceC21407218jL
    public final void LIZ(ViewGroup viewGroup) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("controller:: attachAlphaView, parentView: ");
        if (viewGroup != null) {
            numValueOf = Integer.valueOf(viewGroup.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        Logger.d("AdAlphaVideoView", StringBuilderCache.release(sb));
        this.a.LIZ(viewGroup);
    }

    @Override // X.InterfaceC21407218jL
    public final void LIZJ(ViewGroup viewGroup) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("controller:: detachAlphaView, parentView: ");
        if (viewGroup != null) {
            numValueOf = Integer.valueOf(viewGroup.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        Logger.d("AdAlphaVideoView", StringBuilderCache.release(sb));
        this.a.LIZJ(viewGroup);
    }

    @Override // X.InterfaceC21407218jL
    public final void LJFF(InterfaceC2335641GNz interfaceC2335641GNz, long j2) {
        this.a.LJFF(interfaceC2335641GNz, j2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.18jJ] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.18jH] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.18jG] */
    public C21406618jF(C2354571GzU c2354571GzU, boolean z) {
        this.a = c2354571GzU;
        this.b = z;
    }
}
