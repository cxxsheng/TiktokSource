package X;

import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.NLETimeLine;

/* renamed from: X.1EVR, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EVR {
    public final C2194108bw LIZ;
    public final /* synthetic */ NLETimeLine LIZIZ;

    public C1EVR(NLETimeLine nLETimeLine) {
        this.LIZIZ = nLETimeLine;
        C2194108bw c2194108bw = new C2194108bw(nLETimeLine.getContext(), nLETimeLine.w);
        float scaleRuler = c2194108bw.getScaleRuler();
        long j = nLETimeLine.getRulerLevel().LIZIZ;
        c2194108bw.d = scaleRuler;
        c2194108bw.e = j;
        c2194108bw.LIZJ();
        c2194108bw.invalidate();
        this.LIZ = c2194108bw;
        nLETimeLine.addView(c2194108bw);
    }
}
