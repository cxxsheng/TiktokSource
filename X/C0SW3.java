package X;

import Y.AObjectS308S0100000_17;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.InfoStickerEditView;
import com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper;
import com.ss.android.ugc.aweme.tools.infini.nativetext.NativeTextTextStickerGestureInterceptor;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SW3, reason: invalid class name */
/* loaded from: classes10.dex */
public class C0SW3 extends AbstractC707590RiU {
    public final /* synthetic */ InfoStickerEditView a;

    public C0SW3(InfoStickerEditView infoStickerEditView) {
        this.a = infoStickerEditView;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScaleEnd(float f) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.k) {
            return false;
        }
        if (infoStickerEditView.p.LIZ != null && infoStickerEditView.LJ() && (this.a.p.LIZ.c.isLyric() || C726890SWm.LIZ(this.a.p.LIZ.c))) {
            return false;
        }
        this.a.LJFF();
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMoveEnd(C1FYK c1fyk) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.k) {
            return;
        }
        if (infoStickerEditView.p.LIZ != null && infoStickerEditView.LJ() && (this.a.p.LIZ.c.isLyric() || C726890SWm.LIZ(this.a.p.LIZ.c))) {
            return;
        }
        InfoStickerEditView infoStickerEditView2 = this.a;
        infoStickerEditView2.y.LIZLLL(infoStickerEditView2.p.LIZ, true, false);
        this.a.LJFF();
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotationBegin(C1FYP c1fyp) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.k) {
            return false;
        }
        if (infoStickerEditView.p.LIZ != null && infoStickerEditView.LJ() && (this.a.p.LIZ.c.isLyric() || C726890SWm.LIZ(this.a.p.LIZ.c))) {
            return false;
        }
        this.a.LJI(c1fyp.LJIILJJIL, c1fyp.LJIILL);
        InfoStickerEditView infoStickerEditView2 = this.a;
        if (infoStickerEditView2.p.LIZ != null) {
            infoStickerEditView2.B = infoStickerEditView2.C;
            infoStickerEditView2.i.LIZ();
            InfoStickerEditView infoStickerEditView3 = this.a;
            C0SE6 c0se6 = infoStickerEditView3.i;
            C0SVZ c0svz = infoStickerEditView3.p.LIZ;
            c0se6.getClass();
            c0svz.getClass();
            c0svz.e = true;
            c0se6.LIZIZ = c0svz;
            InfoStickerEditView infoStickerEditView4 = this.a;
            C0SVZ c0svz2 = infoStickerEditView4.p.LIZ;
            c0svz2.e = false;
            infoStickerEditView4.i.LJIIIIZZ(c0svz2);
            this.a.invalidate();
            return true;
        }
        return this instanceof C731880SgZ;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotationEnd(float f) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.k) {
            return false;
        }
        if (infoStickerEditView.p.LIZ != null && infoStickerEditView.LJ() && (this.a.p.LIZ.c.isLyric() || C726890SWm.LIZ(this.a.p.LIZ.c))) {
            return false;
        }
        this.a.LJFF();
        InfoStickerEditView infoStickerEditView2 = this.a;
        infoStickerEditView2.y.LIZLLL(infoStickerEditView2.p.LIZ, true, true);
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.k) {
            return false;
        }
        if (infoStickerEditView.p.LIZ != null && infoStickerEditView.LJ() && (this.a.p.LIZ.c.isLyric() || C726890SWm.LIZ(this.a.p.LIZ.c))) {
            return false;
        }
        InfoStickerEditView infoStickerEditView2 = this.a;
        C0SVZ c0svz = infoStickerEditView2.p.LIZ;
        if (c0svz != null) {
            infoStickerEditView2.q = 2;
            C0SE6 c0se6 = infoStickerEditView2.i;
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            c0se6.getClass();
            if (c0svz.c.isMagnifier()) {
                c0se6.LJIIIZ(c0svz, scaleFactor, c0svz.a, c0svz.b);
            } else {
                c0se6.LJIIIZ(c0svz, scaleFactor, c0svz.a, Float.MAX_VALUE);
            }
            this.a.getClass();
            this.a.invalidate();
            return true;
        }
        return this instanceof NativeTextTextStickerGestureInterceptor;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.k) {
            return false;
        }
        if (infoStickerEditView.p.LIZ != null && infoStickerEditView.LJ() && (this.a.p.LIZ.c.isLyric() || C726890SWm.LIZ(this.a.p.LIZ.c))) {
            return false;
        }
        this.a.LJI(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
        InfoStickerEditView infoStickerEditView2 = this.a;
        if (infoStickerEditView2.p.LIZ == null) {
            return false;
        }
        infoStickerEditView2.B = infoStickerEditView2.C;
        infoStickerEditView2.i.LIZ();
        InfoStickerEditView infoStickerEditView3 = this.a;
        C0SE6 c0se6 = infoStickerEditView3.i;
        C0SVZ c0svz = infoStickerEditView3.p.LIZ;
        c0se6.getClass();
        c0svz.getClass();
        c0svz.e = true;
        c0se6.LIZIZ = c0svz;
        InfoStickerEditView infoStickerEditView4 = this.a;
        C0SVZ c0svz2 = infoStickerEditView4.p.LIZ;
        c0svz2.e = false;
        infoStickerEditView4.i.LJIIIIZZ(c0svz2);
        this.a.invalidate();
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (infoStickerEditView.f12966t) {
            if (!infoStickerEditView.C) {
                return false;
            }
            infoStickerEditView.C = false;
            return true;
        }
        if (infoStickerEditView.i != null) {
            float y = motionEvent.getY() - this.a.j.LIZLLL();
            C0SE6 c0se6 = this.a.i;
            int x = (int) motionEvent.getX();
            int i = (int) y;
            List<C0SVZ> list = c0se6.LIZ;
            if (list != null && ((ArrayList) list).size() != 0) {
                Iterator it = ((ArrayList) c0se6.LIZ).iterator();
                while (it.hasNext()) {
                    if (((C0SVZ) it.next()).f2195m.contains(x, i)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotation(float f) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.k) {
            return false;
        }
        if (infoStickerEditView.p.LIZ != null && infoStickerEditView.LJ() && (this.a.p.LIZ.c.isLyric() || C726890SWm.LIZ(this.a.p.LIZ.c))) {
            return false;
        }
        InfoStickerEditView infoStickerEditView2 = this.a;
        if (infoStickerEditView2.p.LIZ != null) {
            infoStickerEditView2.q = 2;
            float degrees = (float) Math.toDegrees(f);
            if (Math.abs(degrees) > 10.0f) {
                degrees = 0.0f;
            }
            InfoStickerEditView infoStickerEditView3 = this.a;
            if (4 == infoStickerEditView3.y.LIZLLL(infoStickerEditView3.p.LIZ, false, true)) {
                degrees = this.a.y.LIZ(degrees).floatValue();
            }
            InfoStickerEditView infoStickerEditView4 = this.a;
            infoStickerEditView4.i.LJ(infoStickerEditView4.p.LIZ, -degrees);
            this.a.getClass();
            this.a.invalidate();
            return true;
        }
        return this instanceof NativeTextTextStickerGestureInterceptor;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onDown(MotionEvent motionEvent) {
        C726780SWb c726780SWb;
        C0SVZ c0svz;
        C0SVZ c0svz2;
        PinHelper pinHelper;
        this.a.r = false;
        float y = motionEvent.getY() - this.a.j.LIZLLL();
        this.a.u = motionEvent.getX();
        InfoStickerEditView infoStickerEditView = this.a;
        infoStickerEditView.v = y;
        infoStickerEditView.w = motionEvent.getX();
        InfoStickerEditView infoStickerEditView2 = this.a;
        infoStickerEditView2.x = y;
        infoStickerEditView2.s = System.currentTimeMillis();
        InfoStickerEditView infoStickerEditView3 = this.a;
        infoStickerEditView3.q = -1;
        infoStickerEditView3.p.LIZ = null;
        if (infoStickerEditView3.k) {
            float x = motionEvent.getX();
            if (infoStickerEditView3.o == 2 || !C410370FwG.LIZ(infoStickerEditView3.i.LIZ)) {
                Iterator it = ((ArrayList) infoStickerEditView3.i.LIZ).iterator();
                while (it.hasNext()) {
                    C0SVZ c0svz3 = (C0SVZ) it.next();
                    if (c0svz3.c.isPin) {
                        infoStickerEditView3.LJIIIIZZ(c0svz3);
                    }
                }
                int curPosition = infoStickerEditView3.g.getCurPosition();
                Iterator it2 = ((ArrayList) infoStickerEditView3.i.LIZ).iterator();
                while (it2.hasNext()) {
                    C0SVZ c0svz4 = (C0SVZ) it2.next();
                    StickerItemModel stickerItemModel = c0svz4.c;
                    if (stickerItemModel.isEnableInteraction && !stickerItemModel.isSubtitleRule() && infoStickerEditView3.o != 2 && (12 != c0svz4.c.type || !infoStickerEditView3.LIZLLL())) {
                        C0SE6 c0se6 = infoStickerEditView3.i;
                        c0se6.getClass();
                        StickerItemModel stickerItemModel2 = c0svz4.c;
                        if ((curPosition >= stickerItemModel2.startTime && curPosition <= stickerItemModel2.endTime) || c0svz4.equals(c0se6.LIZIZ)) {
                            if (!infoStickerEditView3.i.LIZIZ(c0svz4) && infoStickerEditView3.LIZIZ(c0svz4, x, y)) {
                                C0SVZ c0svz5 = infoStickerEditView3.p.LIZ;
                                if (c0svz5 != null) {
                                    infoStickerEditView3.i.getClass();
                                    if (c0svz4.c.layerWeight - c0svz5.c.layerWeight > 0) {
                                    }
                                }
                                C726780SWb c726780SWb2 = infoStickerEditView3.p;
                                c726780SWb2.LIZ = c0svz4;
                                c726780SWb2.LIZIZ = c0svz4.e;
                            }
                        }
                    }
                }
                C0SVZ c0svz6 = infoStickerEditView3.p.LIZ;
                if (c0svz6 != null && (pinHelper = infoStickerEditView3.f12964J) != null) {
                    StickerItemModel stickerItemModel3 = c0svz6.c;
                    if (stickerItemModel3.isPin) {
                        pinHelper.LIZ(c0svz6);
                        infoStickerEditView3.LJIIIIZZ(c0svz6);
                        c0svz6.c.setPin(false);
                        FileUtils.LJIJI(c0svz6.c.pinAlgorithmFile);
                        c0svz6.c.setPinAlgorithmFile(null);
                    } else if (!TextUtils.isEmpty(stickerItemModel3.pinAlgorithmFile) && FileUtils.LIZJ(infoStickerEditView3.p.LIZ.c.pinAlgorithmFile)) {
                        FileUtils.LJIJI(infoStickerEditView3.p.LIZ.c.pinAlgorithmFile);
                        infoStickerEditView3.p.LIZ.c.setPinAlgorithmFile(null);
                    }
                }
                if (infoStickerEditView3.o == 2) {
                    infoStickerEditView3.p.LIZ.getClass();
                }
                if (infoStickerEditView3.p.LIZ == null || !infoStickerEditView3.LJ() || (!infoStickerEditView3.p.LIZ.c.isLyric() && !C726890SWm.LIZ(infoStickerEditView3.p.LIZ.c))) {
                    infoStickerEditView3.i.LJFF(infoStickerEditView3.p.LIZ);
                }
                C726780SWb c726780SWb3 = infoStickerEditView3.p;
                if (c726780SWb3 != null && (c0svz2 = c726780SWb3.LIZ) != null) {
                    StickerItemModel stickerItemModel4 = c0svz2.c;
                    infoStickerEditView3.K = new C726600SVj(stickerItemModel4.rotateAngle, stickerItemModel4.scale, stickerItemModel4.currentOffsetX, stickerItemModel4.currentOffsetY);
                }
            }
        }
        InfoStickerEditView infoStickerEditView4 = this.a;
        if ((infoStickerEditView4.p.LIZ == null || !infoStickerEditView4.LJ() || (!this.a.p.LIZ.c.isLyric() && !C726890SWm.LIZ(this.a.p.LIZ.c))) && (c726780SWb = this.a.p) != null && (c0svz = c726780SWb.LIZ) != null && c0svz.c.isLyric()) {
            C0SEB.LIZ("", this.a.g, new AObjectS308S0100000_17(this, 42));
            this.a.E = true;
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onMove(C1FYK c1fyk) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.k) {
            return false;
        }
        PointF pointF = c1fyk.LJIIJ;
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = infoStickerEditView.u + f;
        float f4 = infoStickerEditView.v + f2;
        float fAbs = Math.abs(f3 - infoStickerEditView.w);
        float fAbs2 = Math.abs(f4 - this.a.x);
        C0SVZ c0svz = this.a.p.LIZ;
        if (c0svz != null && !c0svz.c.isSubtitleRule()) {
            InfoStickerEditView infoStickerEditView2 = this.a;
            int i = infoStickerEditView2.o;
            if (i == 2) {
                infoStickerEditView2.p.LIZ.getClass();
            } else {
                if (i == 1) {
                    infoStickerEditView2.p.LIZ.getClass();
                }
                if (this.a.LJ() && (this.a.p.LIZ.c.isLyric() || C726890SWm.LIZ(this.a.p.LIZ.c))) {
                    return false;
                }
                if (fAbs < 5.0f && fAbs2 < 5.0f) {
                    return true;
                }
                InfoStickerEditView infoStickerEditView3 = this.a;
                if (3 == infoStickerEditView3.y.LIZLLL(infoStickerEditView3.p.LIZ, false, false)) {
                    InfoStickerEditView infoStickerEditView4 = this.a;
                    PointF pointFLIZIZ = infoStickerEditView4.y.LIZIZ(infoStickerEditView4.p.LIZ, f, f2);
                    f = pointFLIZIZ.x;
                    f2 = pointFLIZIZ.y;
                    InfoStickerEditView infoStickerEditView5 = this.a;
                    f3 = infoStickerEditView5.u + f;
                    f4 = infoStickerEditView5.v + f2;
                }
                this.a.p.getClass();
                InfoStickerEditView infoStickerEditView6 = this.a;
                InterfaceC726630SVm interfaceC726630SVm = infoStickerEditView6.y;
                if (interfaceC726630SVm != null) {
                    C0SVZ c0svz2 = infoStickerEditView6.p.LIZ;
                    if (c0svz2.e) {
                        infoStickerEditView6.B = true;
                    }
                    interfaceC726630SVm.LJ(c0svz2, (int) f3, (int) f4, false, null);
                }
                InfoStickerEditView infoStickerEditView7 = this.a;
                infoStickerEditView7.u = f3;
                infoStickerEditView7.v = f4;
                infoStickerEditView7.q = 2;
                infoStickerEditView7.p.getClass();
                InfoStickerEditView infoStickerEditView8 = this.a;
                infoStickerEditView8.i.LIZLLL(infoStickerEditView8.p.LIZ, f, f2);
                InfoStickerEditView infoStickerEditView9 = this.a;
                infoStickerEditView9.p.LIZIZ = false;
                C0SEA c0sea = infoStickerEditView9.i.LJII;
                if (c0sea != null) {
                    if (c0sea.a == null) {
                        c0sea.a = new MutableLiveData<>();
                    }
                    MutableLiveData<Boolean> mutableLiveData = c0sea.a;
                    Intrinsics.checkNotNull(mutableLiveData);
                    mutableLiveData.postValue(Boolean.TRUE);
                }
                this.a.getClass();
                this.a.invalidate();
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onUp(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        C0SVZ c0svz;
        this.a.getClass();
        this.a.G.set(motionEvent.getRawX(), motionEvent.getRawY());
        InfoStickerEditView infoStickerEditView = this.a;
        boolean z3 = false;
        if (!infoStickerEditView.k) {
            return false;
        }
        if (infoStickerEditView.p.LIZ != null && infoStickerEditView.LJ() && (this.a.p.LIZ.c.isLyric() || C726890SWm.LIZ(this.a.p.LIZ.c))) {
            return false;
        }
        C0SVZ c0svz2 = this.a.p.LIZ;
        if (c0svz2 != null && c0svz2.c.isLyric()) {
            C0SEB.LIZ("", this.a.g, new AObjectS308S0100000_17(this, 41));
            this.a.E = false;
        }
        InfoStickerEditView infoStickerEditView2 = this.a;
        InterfaceC726630SVm interfaceC726630SVm = infoStickerEditView2.y;
        if (interfaceC726630SVm != null && (c0svz = infoStickerEditView2.p.LIZ) != null) {
            interfaceC726630SVm.LJ(c0svz, (int) infoStickerEditView2.u, (int) infoStickerEditView2.v, true, infoStickerEditView2.K);
            C0SVZ c0svz3 = this.a.p.LIZ;
            if (c0svz3 == null || (!c0svz3.c.isLyric() && !C726890SWm.LIZ(this.a.p.LIZ.c))) {
                InfoStickerEditView infoStickerEditView3 = this.a;
                if (infoStickerEditView3.B) {
                    infoStickerEditView3.B = false;
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InfoStickerEditView infoStickerEditView4 = this.a;
        if (jCurrentTimeMillis - infoStickerEditView4.s < 200) {
            if (infoStickerEditView4.p.LIZ == null) {
                C0SE6 c0se6 = infoStickerEditView4.i;
                if (c0se6.LIZIZ != null) {
                    z3 = true;
                }
                c0se6.LIZ();
                infoStickerEditView4.f12966t = z3;
                this.a.F.LIZIZ(true);
                this.a.invalidate();
            } else {
                infoStickerEditView4.f12966t = false;
                infoStickerEditView4.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onClickContent");
                if (infoStickerEditView4.p.LIZ == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(" ");
                if (infoStickerEditView4.p.LIZ == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb.append(z2);
                sb.append(" ");
                sb.append(!infoStickerEditView4.p.LIZ.c.isLyric());
                StringBuilderCache.release(sb);
                StickerItemModel stickerItemModel = infoStickerEditView4.p.LIZ.c;
                Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
                if (stickerItemModel.type == -1 && infoStickerEditView4.B) {
                    InterfaceC726810SWe interfaceC726810SWe = infoStickerEditView4.H;
                    if (interfaceC726810SWe != null) {
                        interfaceC726810SWe.Qn0(infoStickerEditView4.p.LIZ.c);
                    }
                    infoStickerEditView4.setShowHelpBox(false);
                    infoStickerEditView4.q = 1;
                } else {
                    C0SWA c0swa = infoStickerEditView4.F;
                    if (c0swa != null) {
                        infoStickerEditView4.p.LIZ.getClass();
                        c0swa.LIZJ = false;
                        C0SWA c0swa2 = infoStickerEditView4.F;
                        StickerItemModel stickerItemModel2 = infoStickerEditView4.p.LIZ.c;
                        Intrinsics.checkNotNullParameter(stickerItemModel2, "<this>");
                        if (stickerItemModel2.type == -1) {
                            z3 = true;
                        }
                        c0swa2.LIZLLL = z3;
                    }
                    infoStickerEditView4.setShowHelpBox(true);
                    infoStickerEditView4.q = 1;
                    C0SE6 c0se62 = infoStickerEditView4.i;
                    C0SVZ c0svz4 = infoStickerEditView4.p.LIZ;
                    c0se62.getClass();
                    if (!c0svz4.c.isLyric()) {
                        C0SX2 c0sx2 = c0se62.LJI;
                        if (c0sx2 != null) {
                            c0sx2.LIZ();
                        }
                        if (c0se62.LIZIZ != c0svz4) {
                            c0se62.LIZ();
                            c0se62.LIZIZ = c0svz4;
                        }
                        C0SVZ c0svz5 = c0se62.LIZIZ;
                        c0svz5.getClass();
                        c0svz5.e = true;
                        C0SEB.LIZ("infosep#onStickerClick", c0se62.LJ, new AObjectS308S0100000_17(c0se62, 39));
                    }
                    InterfaceC726810SWe interfaceC726810SWe2 = infoStickerEditView4.H;
                    if (interfaceC726810SWe2 != null) {
                        interfaceC726810SWe2.I51(infoStickerEditView4.p.LIZ.c);
                    }
                }
                C0SEA c0sea = this.a.i.LJII;
                if (c0sea != null) {
                    if (c0sea.a == null) {
                        c0sea.a = new MutableLiveData<>();
                    }
                    MutableLiveData<Boolean> mutableLiveData = c0sea.a;
                    Intrinsics.checkNotNull(mutableLiveData);
                    mutableLiveData.postValue(Boolean.TRUE);
                }
                this.a.LJFF();
                this.a.invalidate();
            }
            InfoStickerEditView infoStickerEditView5 = this.a;
            if (!infoStickerEditView5.C) {
                infoStickerEditView5.LJII();
                C726780SWb c726780SWb = this.a.p;
                if (c726780SWb != null && c726780SWb.LIZ != null) {
                    c726780SWb.LIZ = null;
                }
            }
            return true;
        }
        if (!infoStickerEditView4.C) {
            infoStickerEditView4.LJII();
            C726780SWb c726780SWb2 = this.a.p;
            if (c726780SWb2 != null && c726780SWb2.LIZ != null) {
                c726780SWb2.LIZ = null;
            }
        }
        return this instanceof C731880SgZ;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onMoveBegin(C1FYK c1fyk, float f, float f2) {
        float fLIZLLL = f2 - this.a.j.LIZLLL();
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.k) {
            return false;
        }
        if (infoStickerEditView.p.LIZ != null && infoStickerEditView.LJ() && (this.a.p.LIZ.c.isLyric() || C726890SWm.LIZ(this.a.p.LIZ.c))) {
            return false;
        }
        InfoStickerEditView infoStickerEditView2 = this.a;
        if (infoStickerEditView2.p.LIZ == null) {
            infoStickerEditView2.LJI(f, fLIZLLL);
        }
        InfoStickerEditView infoStickerEditView3 = this.a;
        if (infoStickerEditView3.p.LIZ == null) {
            return false;
        }
        infoStickerEditView3.B = infoStickerEditView3.C;
        infoStickerEditView3.i.LIZ();
        InfoStickerEditView infoStickerEditView4 = this.a;
        C0SE6 c0se6 = infoStickerEditView4.i;
        C0SVZ c0svz = infoStickerEditView4.p.LIZ;
        c0se6.getClass();
        c0svz.getClass();
        c0svz.e = true;
        c0se6.LIZIZ = c0svz;
        this.a.setShowHelpBox(false);
        InfoStickerEditView infoStickerEditView5 = this.a;
        infoStickerEditView5.i.LJIIIIZZ(infoStickerEditView5.p.LIZ);
        this.a.invalidate();
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.k || infoStickerEditView.p.LIZ == null) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        InfoStickerEditView infoStickerEditView = this.a;
        if (!infoStickerEditView.k) {
            return false;
        }
        if (infoStickerEditView.p.LIZ != null && infoStickerEditView.LJ() && (this.a.p.LIZ.c.isLyric() || C726890SWm.LIZ(this.a.p.LIZ.c))) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFling: ");
        if (this.a.p.LIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        InfoStickerEditView infoStickerEditView2 = this.a;
        if (infoStickerEditView2.r) {
            infoStickerEditView2.r = false;
            return true;
        }
        if (infoStickerEditView2.p.LIZ == null) {
            return false;
        }
        return true;
    }
}
