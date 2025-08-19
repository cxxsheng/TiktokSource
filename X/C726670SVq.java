package X;

import Y.AObjectS308S0100000_17;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.interact.ext.StickerItemModelExtKt;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.InfoStickerEditView;
import com.ss.android.ugc.aweme.shortvideo.edit.pin.PinHelper;
import com.ss.android.ugc.aweme.tools.infini.nativetext.NativeTextTextStickerGestureInterceptor;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0SVq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C726670SVq extends AbstractC707590RiU {
    public final /* synthetic */ InfoStickerEditView a;

    public C726670SVq(InfoStickerEditView infoStickerEditView) {
        this.a = infoStickerEditView;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScaleEnd(float f) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.l) {
            return false;
        }
        if (infoStickerEditView.o.LIZ != null && infoStickerEditView.LIZLLL() && (this.a.o.LIZ.c.isLyric() || StickerItemModelExtKt.LIZLLL(this.a.o.LIZ.c))) {
            return false;
        }
        this.a.LJ();
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMoveEnd(C1FYK c1fyk) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.l) {
            return;
        }
        if (infoStickerEditView.o.LIZ != null && infoStickerEditView.LIZLLL() && (this.a.o.LIZ.c.isLyric() || StickerItemModelExtKt.LIZLLL(this.a.o.LIZ.c))) {
            return;
        }
        InfoStickerEditView infoStickerEditView2 = this.a;
        infoStickerEditView2.x.LIZLLL(infoStickerEditView2.o.LIZ, true, false);
        this.a.LJ();
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotationBegin(C1FYP c1fyp) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.l) {
            return false;
        }
        if (infoStickerEditView.o.LIZ != null && infoStickerEditView.LIZLLL() && (this.a.o.LIZ.c.isLyric() || StickerItemModelExtKt.LIZLLL(this.a.o.LIZ.c))) {
            return false;
        }
        this.a.LJFF(c1fyp.LJIILJJIL, c1fyp.LJIILL);
        InfoStickerEditView infoStickerEditView2 = this.a;
        if (infoStickerEditView2.o.LIZ != null) {
            infoStickerEditView2.A = infoStickerEditView2.B;
            infoStickerEditView2.i.LIZ();
            InfoStickerEditView infoStickerEditView3 = this.a;
            infoStickerEditView3.i.LJIIIIZZ(infoStickerEditView3.o.LIZ);
            InfoStickerEditView infoStickerEditView4 = this.a;
            C0SVY c0svy = infoStickerEditView4.o.LIZ;
            c0svy.e = false;
            infoStickerEditView4.i.LJIIIZ(c0svy);
            this.a.invalidate();
            return true;
        }
        return this instanceof C731880SgZ;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotationEnd(float f) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.l) {
            return false;
        }
        if (infoStickerEditView.o.LIZ != null && infoStickerEditView.LIZLLL() && (this.a.o.LIZ.c.isLyric() || StickerItemModelExtKt.LIZLLL(this.a.o.LIZ.c))) {
            return false;
        }
        this.a.LJ();
        InfoStickerEditView infoStickerEditView2 = this.a;
        infoStickerEditView2.x.LIZLLL(infoStickerEditView2.o.LIZ, true, true);
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.l) {
            return false;
        }
        if (infoStickerEditView.o.LIZ != null && infoStickerEditView.LIZLLL() && (this.a.o.LIZ.c.isLyric() || StickerItemModelExtKt.LIZLLL(this.a.o.LIZ.c))) {
            return false;
        }
        InfoStickerEditView infoStickerEditView2 = this.a;
        C0SVY c0svy = infoStickerEditView2.o.LIZ;
        if (c0svy != null) {
            infoStickerEditView2.p = 2;
            infoStickerEditView2.i.LJFF(c0svy, scaleGestureDetector.getScaleFactor());
            this.a.getClass();
            this.a.invalidate();
            return true;
        }
        return this instanceof NativeTextTextStickerGestureInterceptor;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.l) {
            return false;
        }
        if (infoStickerEditView.o.LIZ != null && infoStickerEditView.LIZLLL() && (this.a.o.LIZ.c.isLyric() || StickerItemModelExtKt.LIZLLL(this.a.o.LIZ.c))) {
            return false;
        }
        this.a.LJFF(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
        InfoStickerEditView infoStickerEditView2 = this.a;
        if (infoStickerEditView2.o.LIZ == null) {
            return false;
        }
        infoStickerEditView2.A = infoStickerEditView2.B;
        infoStickerEditView2.i.LIZ();
        InfoStickerEditView infoStickerEditView3 = this.a;
        infoStickerEditView3.i.LJIIIIZZ(infoStickerEditView3.o.LIZ);
        InfoStickerEditView infoStickerEditView4 = this.a;
        C0SVY c0svy = infoStickerEditView4.o.LIZ;
        c0svy.e = false;
        infoStickerEditView4.i.LJIIIZ(c0svy);
        this.a.invalidate();
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (infoStickerEditView.s) {
            if (!infoStickerEditView.B) {
                return false;
            }
            infoStickerEditView.B = false;
            return true;
        }
        if (infoStickerEditView.i != null) {
            float y = motionEvent.getY() - this.a.j.LIZLLL();
            C718760S1f c718760S1f = this.a.i;
            int x = (int) motionEvent.getX();
            int i = (int) y;
            List<C0SVY> list = c718760S1f.LIZ;
            if (list != null && ((ArrayList) list).size() != 0) {
                Iterator it = ((ArrayList) c718760S1f.LIZ).iterator();
                while (it.hasNext()) {
                    if (((C0SVY) it.next()).f2194m.contains(x, i)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onMove(C1FYK c1fyk) {
        InfoStickerEditView infoStickerEditView;
        int i;
        InfoStickerEditView infoStickerEditView2 = this.a;
        if (!infoStickerEditView2.l) {
            return false;
        }
        PointF pointF = c1fyk.LJIIJ;
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = infoStickerEditView2.f12434t + f;
        float f4 = infoStickerEditView2.u + f2;
        float fAbs = Math.abs(f3 - infoStickerEditView2.v);
        float fAbs2 = Math.abs(f4 - this.a.w);
        C0SVY c0svy = this.a.o.LIZ;
        if (c0svy == null || c0svy.c.isSubtitleRule() || (((i = (infoStickerEditView = this.a).n) == 2 && !infoStickerEditView.o.LIZ.q) || ((i == 1 && infoStickerEditView.o.LIZ.q) || (infoStickerEditView.LIZLLL() && (this.a.o.LIZ.c.isLyric() || StickerItemModelExtKt.LIZLLL(this.a.o.LIZ.c)))))) {
            return false;
        }
        if (fAbs < 5.0f && fAbs2 < 5.0f) {
            return true;
        }
        InfoStickerEditView infoStickerEditView3 = this.a;
        if (3 == infoStickerEditView3.x.LIZLLL(infoStickerEditView3.o.LIZ, false, false)) {
            InfoStickerEditView infoStickerEditView4 = this.a;
            PointF pointFLIZIZ = infoStickerEditView4.x.LIZIZ(infoStickerEditView4.o.LIZ, f, f2);
            f = pointFLIZIZ.x;
            f2 = pointFLIZIZ.y;
            InfoStickerEditView infoStickerEditView5 = this.a;
            f3 = infoStickerEditView5.f12434t + f;
            f4 = infoStickerEditView5.u + f2;
        }
        this.a.o.getClass();
        InfoStickerEditView infoStickerEditView6 = this.a;
        InterfaceC726580SVh interfaceC726580SVh = infoStickerEditView6.x;
        if (interfaceC726580SVh != null) {
            C0SVY c0svy2 = infoStickerEditView6.o.LIZ;
            if (c0svy2.e) {
                infoStickerEditView6.A = true;
            }
            interfaceC726580SVh.LIZJ(c0svy2, (int) f3, (int) f4, false, null);
        }
        InfoStickerEditView infoStickerEditView7 = this.a;
        infoStickerEditView7.f12434t = f3;
        infoStickerEditView7.u = f4;
        infoStickerEditView7.p = 2;
        infoStickerEditView7.o.getClass();
        InfoStickerEditView infoStickerEditView8 = this.a;
        infoStickerEditView8.i.LIZLLL(infoStickerEditView8.o.LIZ, f, f2);
        InfoStickerEditView infoStickerEditView9 = this.a;
        infoStickerEditView9.o.LIZIZ = false;
        infoStickerEditView9.invalidate();
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotation(float f) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.l) {
            return false;
        }
        if (infoStickerEditView.o.LIZ != null && infoStickerEditView.LIZLLL() && (this.a.o.LIZ.c.isLyric() || StickerItemModelExtKt.LIZLLL(this.a.o.LIZ.c))) {
            return false;
        }
        InfoStickerEditView infoStickerEditView2 = this.a;
        if (infoStickerEditView2.o.LIZ != null) {
            infoStickerEditView2.p = 2;
            float degrees = (float) Math.toDegrees(f);
            if (Math.abs(degrees) > 10.0f) {
                degrees = 0.0f;
            }
            InfoStickerEditView infoStickerEditView3 = this.a;
            if (4 == infoStickerEditView3.x.LIZLLL(infoStickerEditView3.o.LIZ, false, true)) {
                degrees = this.a.x.LIZ(degrees).floatValue();
            }
            InfoStickerEditView infoStickerEditView4 = this.a;
            infoStickerEditView4.i.LJ(infoStickerEditView4.o.LIZ, -degrees);
            this.a.getClass();
            this.a.invalidate();
            return true;
        }
        return this instanceof NativeTextTextStickerGestureInterceptor;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onDown(MotionEvent motionEvent) {
        InterfaceC726580SVh interfaceC726580SVh;
        C0SVY c0svy;
        C0SVY c0svy2;
        PinHelper pinHelper;
        this.a.q = false;
        float y = motionEvent.getY() - this.a.j.LIZLLL();
        this.a.f12434t = motionEvent.getX();
        InfoStickerEditView infoStickerEditView = this.a;
        infoStickerEditView.u = y;
        infoStickerEditView.v = motionEvent.getX();
        InfoStickerEditView infoStickerEditView2 = this.a;
        infoStickerEditView2.w = y;
        infoStickerEditView2.r = System.currentTimeMillis();
        InfoStickerEditView infoStickerEditView3 = this.a;
        infoStickerEditView3.p = -1;
        infoStickerEditView3.o.LIZ = null;
        if (infoStickerEditView3.l) {
            float x = motionEvent.getX();
            if (infoStickerEditView3.n == 2 || !C410370FwG.LIZ(infoStickerEditView3.i.LIZ)) {
                Iterator it = ((ArrayList) infoStickerEditView3.i.LIZ).iterator();
                while (it.hasNext()) {
                    C0SVY c0svy3 = (C0SVY) it.next();
                    if (c0svy3.c.isPin) {
                        infoStickerEditView3.LJIIIIZZ(c0svy3);
                    }
                }
                int curPosition = infoStickerEditView3.g.getCurPosition();
                Iterator it2 = ((ArrayList) infoStickerEditView3.i.LIZ).iterator();
                while (it2.hasNext()) {
                    C0SVY c0svy4 = (C0SVY) it2.next();
                    StickerItemModel stickerItemModel = c0svy4.c;
                    if (stickerItemModel.isEnableInteraction && !stickerItemModel.isSubtitleRule()) {
                        int i = infoStickerEditView3.n;
                        if (i == 2) {
                            if (c0svy4.q) {
                                if (!infoStickerEditView3.i.LIZJ(c0svy4, curPosition) && !infoStickerEditView3.i.LIZIZ(c0svy4) && infoStickerEditView3.LIZIZ(c0svy4, x, y)) {
                                    C0SVY c0svy5 = infoStickerEditView3.o.LIZ;
                                    if (c0svy5 != null) {
                                        infoStickerEditView3.i.getClass();
                                        if (c0svy4.c.layerWeight - c0svy5.c.layerWeight > 0) {
                                        }
                                    }
                                    C726730SVw c726730SVw = infoStickerEditView3.o;
                                    c726730SVw.LIZ = c0svy4;
                                    c726730SVw.LIZIZ = c0svy4.e;
                                }
                            }
                        } else if (i != 1 || !c0svy4.q) {
                            if (!infoStickerEditView3.i.LIZJ(c0svy4, curPosition)) {
                            }
                        }
                    }
                }
                C0SVY c0svy6 = infoStickerEditView3.o.LIZ;
                if (c0svy6 != null && (pinHelper = infoStickerEditView3.G) != null) {
                    StickerItemModel stickerItemModel2 = c0svy6.c;
                    if (stickerItemModel2.isPin) {
                        pinHelper.LIZ(c0svy6);
                        infoStickerEditView3.LJIIIIZZ(c0svy6);
                        c0svy6.c.setPin(false);
                        FileUtils.LJIJI(c0svy6.c.pinAlgorithmFile);
                        c0svy6.c.setPinAlgorithmFile(null);
                    } else if (!TextUtils.isEmpty(stickerItemModel2.pinAlgorithmFile) && FileUtils.LIZJ(infoStickerEditView3.o.LIZ.c.pinAlgorithmFile)) {
                        FileUtils.LJIJI(infoStickerEditView3.o.LIZ.c.pinAlgorithmFile);
                        infoStickerEditView3.o.LIZ.c.setPinAlgorithmFile(null);
                    }
                }
                if (infoStickerEditView3.o.LIZ == null || !infoStickerEditView3.LIZLLL() || (!infoStickerEditView3.o.LIZ.c.isLyric() && !StickerItemModelExtKt.LIZLLL(infoStickerEditView3.o.LIZ.c))) {
                    infoStickerEditView3.i.LJI(infoStickerEditView3.o.LIZ);
                }
                C726730SVw c726730SVw2 = infoStickerEditView3.o;
                if (c726730SVw2 != null && (c0svy2 = c726730SVw2.LIZ) != null) {
                    StickerItemModel stickerItemModel3 = c0svy2.c;
                    infoStickerEditView3.H = new C726610SVk(stickerItemModel3.rotateAngle, stickerItemModel3.scale, stickerItemModel3.currentOffsetX, stickerItemModel3.currentOffsetY);
                }
            }
        }
        InfoStickerEditView infoStickerEditView4 = this.a;
        if (infoStickerEditView4.o.LIZ != null && infoStickerEditView4.LIZLLL() && (this.a.o.LIZ.c.isLyric() || StickerItemModelExtKt.LIZLLL(this.a.o.LIZ.c))) {
            return false;
        }
        C726730SVw c726730SVw3 = this.a.o;
        if (c726730SVw3 != null && (c0svy = c726730SVw3.LIZ) != null && c0svy.c.isLyric()) {
            C715310Ruw.LIZLLL("", this.a.g, new AObjectS308S0100000_17(this, 10));
            this.a.D = true;
        }
        InfoStickerEditView infoStickerEditView5 = this.a;
        C726730SVw c726730SVw4 = infoStickerEditView5.o;
        if (c726730SVw4 != null && c726730SVw4.LIZ != null && (interfaceC726580SVh = infoStickerEditView5.x) != null) {
            interfaceC726580SVh.LJIJ();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0177  */
    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onUp(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C726670SVq.onUp(android.view.MotionEvent):boolean");
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onMoveBegin(C1FYK c1fyk, float f, float f2) {
        float fLIZLLL = f2 - this.a.j.LIZLLL();
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.l) {
            return false;
        }
        if (infoStickerEditView.o.LIZ != null && infoStickerEditView.LIZLLL() && (this.a.o.LIZ.c.isLyric() || StickerItemModelExtKt.LIZLLL(this.a.o.LIZ.c))) {
            return false;
        }
        InfoStickerEditView infoStickerEditView2 = this.a;
        if (infoStickerEditView2.o.LIZ == null) {
            infoStickerEditView2.LJFF(f, fLIZLLL);
        }
        InfoStickerEditView infoStickerEditView3 = this.a;
        if (infoStickerEditView3.o.LIZ == null) {
            return false;
        }
        infoStickerEditView3.A = infoStickerEditView3.B;
        infoStickerEditView3.i.LIZ();
        InfoStickerEditView infoStickerEditView4 = this.a;
        infoStickerEditView4.i.LJIIIIZZ(infoStickerEditView4.o.LIZ);
        this.a.setShowHelpBox(false);
        InfoStickerEditView infoStickerEditView5 = this.a;
        infoStickerEditView5.i.LJIIIZ(infoStickerEditView5.o.LIZ);
        this.a.invalidate();
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.l || infoStickerEditView.o.LIZ == null) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.l) {
            return false;
        }
        if (infoStickerEditView.o.LIZ != null && infoStickerEditView.LIZLLL() && (this.a.o.LIZ.c.isLyric() || StickerItemModelExtKt.LIZLLL(this.a.o.LIZ.c))) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFling: ");
        if (this.a.o.LIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        InfoStickerEditView infoStickerEditView2 = this.a;
        if (infoStickerEditView2.q) {
            infoStickerEditView2.q = false;
            return true;
        }
        if (infoStickerEditView2.o.LIZ == null) {
            return false;
        }
        return true;
    }
}
