package X;

import Y.ARunnableS376S0100000_40;
import com.ss.android.ugc.playerkit.videoview.SurfaceViewWrapper;
import t.TimonTransmit;

/* renamed from: X.13qc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20178313qc implements InterfaceC791210Uu4<C20080513aq> {
    public final /* synthetic */ SurfaceViewWrapper a;

    public C20178313qc(SurfaceViewWrapper surfaceViewWrapper) {
        this.a = surfaceViewWrapper;
    }

    @Override // X.InterfaceC791210Uu4
    public final void accept(C20080513aq c20080513aq) {
        if (this.a.a.getTranslationX() != 0.0f) {
            TimonTransmit.android_view_View_post(this.a.a, new ARunnableS376S0100000_40(this, 35));
        }
    }
}
