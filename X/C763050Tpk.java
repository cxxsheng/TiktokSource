package X;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.experiment.StyleItem;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.TemplateGestureListener;
import com.ss.android.vesdk.VESize;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tpk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763050Tpk extends AbstractC707590RiU {
    public final C763040Tpj a;
    public final CanvasVideoData b;
    public final Function1<Boolean, Unit> c;
    public boolean d;
    public int e;
    public final HashMap<Integer, PointF> f;
    public VESize g;
    public int h;
    public boolean i;
    public Pair<Float, Float> j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2289m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final StyleItem[] f2290t;

    public final void LJ() {
        if (this.i) {
            C0SXG c0sxg = this.a.LIZJ;
            if (c0sxg != null) {
                c0sxg.LIZIZ();
            }
            this.c.invoke(Boolean.TRUE);
        }
        this.i = false;
        this.f.clear();
        this.n = false;
    }

    public final boolean LIZIZ() {
        CanvasVideoData canvasVideoData = this.b;
        if (canvasVideoData != null && canvasVideoData.getExtra() != null) {
            CanvasExtra extra = this.b.getExtra();
            Intrinsics.checkNotNull(extra);
            if (extra.getHeight() != 0) {
                CanvasExtra extra2 = this.b.getExtra();
                Intrinsics.checkNotNull(extra2);
                if (extra2.getWidth() != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean LIZJ() {
        boolean z;
        if (this.e >= this.r && this.d) {
            z = true;
        } else {
            z = false;
        }
        if (this.s) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isGestureValid ");
            sb.append(this.e);
            sb.append(' ');
            sb.append(this.r);
            sb.append(' ');
            sb.append(this.d);
            C0RX7.LIZ(StringBuilderCache.release(sb));
        }
        return z;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMoveEnd(C1FYK c1fyk) {
        this.l = false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotationBegin(C1FYP c1fyp) {
        if (LIZJ() && this.p) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotationEnd(float f) {
        if (LIZJ() && this.p) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        if (LIZJ() && this.o) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScaleEnd(float f) {
        if (LIZJ() && this.o) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        if (scaleGestureDetector == null) {
            return false;
        }
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        if (!LIZJ() || !this.o) {
            return false;
        }
        if (scaleFactor != 1.0f) {
            this.i = true;
            this.f2289m = true;
            this.a.LJ(scaleFactor);
        }
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotation(float f) {
        float degrees = (float) Math.toDegrees(f);
        if (!LIZJ() || !this.p) {
            return false;
        }
        if (Math.abs(degrees) < 10.0f && degrees != 0.0f) {
            this.i = true;
            this.f2289m = true;
            C763040Tpj c763040Tpj = this.a;
            float f2 = -degrees;
            C0SXG c0sxg = c763040Tpj.LIZJ;
            if (c0sxg != null) {
                float f3 = c763040Tpj.LIZ + f2;
                c763040Tpj.LIZ = f3;
                float f4 = 360;
                float fLIZ = f3 % f4;
                if (c0sxg != null && 4 == c0sxg.LJII(c763040Tpj.LIZ(), true, false, true)) {
                    fLIZ = c0sxg.LIZ(fLIZ);
                }
                c763040Tpj.LIZ = fLIZ;
                C763070Tpm c763070Tpm = c763040Tpj.LJFF;
                if (c763070Tpm.LIZ != null) {
                    float f5 = fLIZ % f4;
                    if (f5 < 0.0f) {
                        f5 += f4;
                    }
                    c763070Tpm.LIZJ.degree = f5;
                    CanvasFilterParam canvasFilterParam = c763070Tpm.LJ;
                    if (canvasFilterParam != null) {
                        canvasFilterParam.setDegree(f5);
                    }
                    C731600Sg7 c731600Sg7 = c763070Tpm.LIZLLL;
                    c731600Sg7.LIZ = false;
                    c763070Tpm.LJFF.setValue(c731600Sg7);
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a6  */
    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onMove(X.C1FYK r6) {
        /*
            r5 = this;
            if (r6 == 0) goto La6
            android.graphics.PointF r3 = r6.LJIIJ
            int r1 = r5.e
            int r0 = r5.r
            if (r1 < r0) goto La6
            boolean r0 = r5.d
            if (r0 == 0) goto La6
            boolean r0 = r5.q
            if (r0 == 0) goto La6
            boolean r0 = r5.k
            if (r0 == 0) goto La6
            boolean r0 = r5.i
            r4 = 1
            if (r0 != 0) goto L31
            float r0 = r3.x
            float r0 = java.lang.Math.abs(r0)
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L31
            float r0 = r3.y
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L3e
        L31:
            r5.i = r4
            r5.f2289m = r4
            X.0Tpj r2 = r5.a
            float r1 = r3.x
            float r0 = r3.y
            r2.LIZLLL(r1, r0)
        L3e:
            r5.l = r4
            boolean r0 = r5.s
            if (r0 == 0) goto La1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "isMoving="
            r1.<init>(r0)
            boolean r0 = r5.l
            r1.append(r0)
            java.lang.String r0 = ", focusDelta="
            r1.append(r0)
            if (r6 == 0) goto La4
            android.graphics.PointF r0 = r6.LJIIJ
        L59:
            r1.append(r0)
            java.lang.String r0 = ", isGestureEnable="
            r1.append(r0)
            boolean r0 = r5.d
            r1.append(r0)
            java.lang.String r0 = ",enableMoveGesture="
            r1.append(r0)
            boolean r0 = r5.q
            r1.append(r0)
            java.lang.String r0 = ",moveTouchInCanvas="
            r1.append(r0)
            boolean r0 = r5.k
            r1.append(r0)
            java.lang.String r0 = ",touchFingerCount="
            r1.append(r0)
            int r0 = r5.e
            r1.append(r0)
            java.lang.String r0 = ",moveTouchFingerCount="
            r1.append(r0)
            int r0 = r5.r
            r1.append(r0)
            java.lang.String r0 = ",isGestureDoing="
            r1.append(r0)
            boolean r0 = r5.i
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
        La1:
            boolean r0 = r5.l
            return r0
        La4:
            r0 = 0
            goto L59
        La6:
            r4 = 0
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C763050Tpk.onMove(X.1FYK):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00e7  */
    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onSingleTapConfirmed(android.view.MotionEvent r16) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C763050Tpk.onSingleTapConfirmed(android.view.MotionEvent):boolean");
    }

    @Override // X.AbstractC707590RiU, X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public void onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                this.e--;
                                boolean z = this.s;
                                return;
                            }
                            return;
                        }
                        this.e++;
                        this.f.put(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())), new PointF(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex())));
                        return;
                    }
                } else {
                    if (!this.i) {
                        return;
                    }
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i = 0; i < pointerCount; i++) {
                        PointF pointF = this.f.get(Integer.valueOf(motionEvent.getPointerId(i)));
                        if (pointF != null) {
                            float f = pointF.x;
                            float f2 = pointF.y;
                            double d = 2;
                            if (Math.sqrt(Math.pow(f - motionEvent.getX(i), d) + Math.pow(f2 - motionEvent.getY(i), d)) > 5.0d) {
                                if (this.n) {
                                    return;
                                }
                                this.c.invoke(Boolean.FALSE);
                                this.n = true;
                                return;
                            }
                        }
                    }
                    return;
                }
            }
            this.e = 0;
            LJ();
            return;
        }
        boolean z2 = this.s;
        this.e = 1;
        this.f.put(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())), new PointF(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex())));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(float r16, float r17) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C763050Tpk.LIZLLL(float, float):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C763050Tpk(C763040Tpj transformAssist, CanvasVideoData canvasVideoData, Function1<? super Boolean, Unit> editPanelVisibleProcessor) {
        String canvasNewStyleArray;
        CanvasExtra extra;
        Intrinsics.checkNotNullParameter(transformAssist, "transformAssist");
        Intrinsics.checkNotNullParameter(editPanelVisibleProcessor, "editPanelVisibleProcessor");
        this.a = transformAssist;
        this.b = canvasVideoData;
        this.c = editPanelVisibleProcessor;
        this.d = true;
        this.f = new HashMap<>();
        Float fValueOf = Float.valueOf(0.0f);
        this.j = TuplesKt.to(fValueOf, fValueOf);
        this.o = true;
        this.p = true;
        this.q = true;
        this.r = 2;
        this.s = true;
        if (canvasVideoData != null && (extra = canvasVideoData.getExtra()) != null) {
            canvasNewStyleArray = extra.getCanvasNewStyleArray();
        } else {
            canvasNewStyleArray = null;
        }
        StyleItem[] styleItemArr = (StyleItem[]) ((Object[]) GsonProtectorUtils.fromJson(C2325508x8.LIZIZ(), canvasNewStyleArray, StyleItem[].class));
        this.f2290t = styleItemArr == null ? new StyleItem[0] : styleItemArr;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onMoveBegin(C1FYK c1fyk, float f, float f2) {
        Pair<Float, Float> pair = TuplesKt.to(Float.valueOf(f), Float.valueOf(f2));
        this.j = pair;
        this.k = LIZLLL(pair.getFirst().floatValue(), this.j.getSecond().floatValue());
        if (this.s) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMoveBegin ");
            sb.append(LIZJ());
            sb.append(' ');
            sb.append(this.q);
            sb.append(' ');
            sb.append(LIZIZ());
            sb.append(' ');
            sb.append(this.k);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
        if (LIZJ() && this.q && LIZIZ() && this.k) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.l) {
            return true;
        }
        return this instanceof TemplateGestureListener;
    }
}
