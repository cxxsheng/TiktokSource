package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import com.GlobalProxyLancet;
import com.bytedance.android.live.soloktv.template.layer.MidiLayer;
import com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import com.ss.bytedance.ies.videoclip.api.timeline.ITimeLine;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import com.ss.bytedance.ies.videoclip.canvas.IGLCanvasDrawable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660760Pp9 implements InterfaceC661140Ppl {
    public final C660980PpV LIZ = new IGLCanvasDrawable(this) { // from class: X.0PpV
        public final InterfaceC661140Ppl LIZ;

        {
            Intrinsics.checkNotNullParameter(this, "template");
            this.LIZ = this;
        }

        @Override // com.ss.bytedance.ies.videoclip.canvas.IGLCanvasDrawable
        public final void draw(int i, int i2, float f, float f2, CMTime time) {
            Intrinsics.checkNotNullParameter(time, "time");
            this.LIZ.LIZ(f, f2, (long) (time.getTimeSeconds() * 1000), i, i2);
        }
    };
    public final CopyOnWriteArrayList<AbstractC660370PoW<? extends C661020PpZ>> LIZIZ = new CopyOnWriteArrayList<>();
    public final Map<InterfaceC661080Ppf, C661070Ppe> LIZJ = new LinkedHashMap();

    public final void LIZLLL(Bitmap bitmap) {
        AbstractC660370PoW<? extends C661020PpZ> next;
        C660780PpB c660780PpB;
        Iterator<AbstractC660370PoW<? extends C661020PpZ>> it = this.LIZIZ.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!(next instanceof C660780PpB));
        if ((next instanceof C660780PpB) && (c660780PpB = (C660780PpB) next) != null) {
            c660780PpB.b = bitmap;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0Ppi] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0Pph] */
    public final void LIZIZ(C660770PpA model, C660360PoV context) {
        Integer numValueOf;
        final String strLJFF;
        C653870Pe2 c653870Pe2LIZJ;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ.clear();
        C660710Pp4 c660710Pp4LIZ = model.LIZ();
        if (c660710Pp4LIZ != null) {
            this.LIZIZ.add(new C660180PoD(c660710Pp4LIZ));
        }
        final C660960PpT c660960PpTLIZJ = model.LIZJ();
        if (c660960PpTLIZJ != null) {
            this.LIZIZ.add(new AbstractC660370PoW<C660960PpT>(c660960PpTLIZJ) { // from class: X.0PpI
                public final C660900PpN b;
                public AbstractC660870PpK c;
                public SegmentSelectResult d;

                @Override // X.AbstractC660370PoW
                public final void LJFF(IPlayer.PlayerStatus playerStatus) {
                    AbstractC660870PpK abstractC660870PpK = this.c;
                    if (abstractC660870PpK != null) {
                        abstractC660870PpK.LIZJ(playerStatus);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c660960PpTLIZJ);
                    Intrinsics.checkNotNullParameter(c660960PpTLIZJ, "model");
                    this.b = new C660900PpN();
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:95:0x024f  */
                /* JADX WARN: Type inference failed for: r0v38 */
                /* JADX WARN: Type inference failed for: r0v39, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r0v4, types: [E extends X.0PpZ, X.0PpZ] */
                /* JADX WARN: Type inference failed for: r0v96 */
                @Override // X.InterfaceC661080Ppf
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(X.C660360PoV r19) {
                    /*
                        Method dump skipped, instructions count: 599
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C660850PpI.LIZ(X.0PoV):void");
                }

                @Override // X.InterfaceC661080Ppf
                public final void LIZIZ(C661070Ppe subLayerCanvas, long j) {
                    Intrinsics.checkNotNullParameter(subLayerCanvas, "subLayerCanvas");
                    C661020PpZ c661020PpZ = this.a;
                    if (c661020PpZ != null) {
                        SegmentSelectResult segmentSelectResult = this.d;
                        if (segmentSelectResult != null) {
                            j += segmentSelectResult.LIZLLL();
                        }
                        AbstractC660870PpK abstractC660870PpK = this.c;
                        if (abstractC660870PpK != null) {
                            abstractC660870PpK.LIZIZ(subLayerCanvas, c661020PpZ, j);
                        }
                    }
                }
            });
        }
        C661150Ppm c661150PpmLIZLLL = model.LIZLLL();
        if (c661150PpmLIZLLL != null) {
            this.LIZIZ.add(new MidiLayer(c661150PpmLIZLLL));
        }
        final C661160Ppn c661160PpnLJ = model.LJ();
        if (c661160PpnLJ != null) {
            String nickName = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser().getNickName();
            Intrinsics.checkNotNullExpressionValue(nickName, "<get-nickName>(...)");
            final String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11afbb, nickName);
            Intrinsics.checkNotNull(strLJJIIJ);
            this.LIZIZ.add(new AbstractC660370PoW<C661160Ppn>(strLJJIIJ, c661160PpnLJ) { // from class: X.0PpC
                public final String b;
                public final String c;
                public final TextPaint d;
                public final TextPaint e;
                public Bitmap f;

                @Override // X.InterfaceC661080Ppf
                public final void LIZ(C660360PoV context2) {
                    C660910PpO c660910PpOLIZJ;
                    float f;
                    float f2;
                    float fLIZIZ;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    String strSubstring = this.b;
                    C661030Ppa c661030Ppa = (C661030Ppa) this.a;
                    if (c661030Ppa != null && (c660910PpOLIZJ = c661030Ppa.LIZJ()) != null) {
                        C661050Ppc c661050PpcLIZIZ = c660910PpOLIZJ.LIZIZ();
                        C660860PpJ.LIZJ(c660910PpOLIZJ, this.d, this.e, context2.LIZLLL / 1920.0f);
                        if (c661050PpcLIZIZ != null) {
                            f = this.e.getFontMetrics().bottom - this.e.getFontMetrics().top;
                            f2 = this.e.getFontMetrics().leading;
                        } else {
                            f = this.d.getFontMetrics().bottom - this.d.getFontMetrics().top;
                            f2 = this.d.getFontMetrics().leading;
                        }
                        float f3 = f + f2;
                        Paint.FontMetrics fontMetrics = this.d.getFontMetrics();
                        float f4 = fontMetrics.bottom;
                        float f5 = ((f4 - fontMetrics.top) / 2) - f4;
                        float fMeasureText = this.d.measureText(strSubstring);
                        C660930PpQ c660930PpQLIZIZ = this.a.LIZIZ();
                        if (c660930PpQLIZIZ != null) {
                            fLIZIZ = c660930PpQLIZIZ.LIZIZ();
                        } else {
                            fLIZIZ = 0.0f;
                        }
                        float f6 = context2.LIZJ * fLIZIZ;
                        if (fMeasureText > f6) {
                            while (true) {
                                int length = strSubstring.length() - 2;
                                if (length <= 0) {
                                    break;
                                }
                                strSubstring = strSubstring.substring(0, length);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                TextPaint textPaint = this.d;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strSubstring);
                                sb.append(this.c);
                                if (textPaint.measureText(StringBuilderCache.release(sb)) <= f6) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strSubstring);
                                    sb2.append(this.c);
                                    strSubstring = StringBuilderCache.release(sb2);
                                    break;
                                }
                            }
                        }
                        float fMeasureText2 = this.d.measureText(strSubstring);
                        if (fMeasureText2 > 0.0f && f3 > 0.0f) {
                            LinearGradient linearGradientLIZ = C660860PpJ.LIZ(fMeasureText2, c660910PpOLIZJ.LIZJ());
                            if (linearGradientLIZ != null) {
                                this.d.setShader(linearGradientLIZ);
                            }
                            float f7 = (f3 / 2.0f) + f5;
                            this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) fMeasureText2, (int) f3, Bitmap.Config.ARGB_8888);
                            Bitmap bitmap = this.f;
                            Intrinsics.checkNotNull(bitmap);
                            Canvas canvas = new Canvas(bitmap);
                            float f8 = fMeasureText2 / 2.0f;
                            if (c661050PpcLIZIZ != null) {
                                canvas.drawText(strSubstring, f8, f7, this.e);
                            }
                            canvas.drawText(strSubstring, f8, f7, this.d);
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c661160PpnLJ);
                    Intrinsics.checkNotNullParameter(strLJJIIJ, "pendingRendText");
                    Intrinsics.checkNotNullParameter(c661160PpnLJ, "model");
                    this.b = strLJJIIJ;
                    this.c = "...";
                    this.d = new TextPaint();
                    this.e = new TextPaint();
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
                @Override // X.InterfaceC661080Ppf
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(X.C661070Ppe r7, long r8) {
                    /*
                        r6 = this;
                        java.lang.String r0 = "subLayerCanvas"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        android.graphics.Bitmap r3 = r6.f
                        if (r3 == 0) goto L46
                        E extends X.0PpZ r0 = r6.a
                        if (r0 == 0) goto L46
                        X.0PpQ r0 = r0.LIZIZ()
                        if (r0 == 0) goto L46
                        int r5 = r3.getWidth()
                        r3.getHeight()
                        int r4 = r7.LIZIZ
                        E extends X.0PpZ r0 = r6.a
                        X.0Ppa r0 = (X.C661030Ppa) r0
                        X.0PpO r0 = r0.LIZJ()
                        if (r0 == 0) goto L58
                        int r0 = r0.LIZ()
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                        if (r2 == 0) goto L58
                        int r1 = r2.intValue()
                        r0 = 3
                        if (r1 != r0) goto L47
                        int r4 = r4 - r5
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                    L3c:
                        X.1H1H r2 = r7.LIZ
                        int r1 = r0.intValue()
                        r0 = 0
                        r2.LIZIZ(r1, r0, r3)
                    L46:
                        return
                    L47:
                        int r1 = r2.intValue()
                        r0 = 2
                        if (r1 != r0) goto L58
                        int r4 = r4 - r5
                        float r1 = (float) r4
                        r0 = 1073741824(0x40000000, float:2.0)
                        float r1 = r1 / r0
                        java.lang.Float r0 = java.lang.Float.valueOf(r1)
                        goto L3c
                    L58:
                        r0 = 0
                        java.lang.Float r0 = java.lang.Float.valueOf(r0)
                        goto L3c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C660790PpC.LIZIZ(X.0Ppe, long):void");
                }
            });
        }
        final C661160Ppn c661160PpnLJFF = model.LJFF();
        if (c661160PpnLJFF != null) {
            C653900Pe5 c653900Pe5 = context.LIZIZ;
            if (c653900Pe5 == null || (c653870Pe2LIZJ = c653900Pe5.LIZJ()) == null || (strLJFF = c653870Pe2LIZJ.LJFF()) == null) {
                strLJFF = "";
            }
            this.LIZIZ.add(new AbstractC660370PoW<C661160Ppn>(strLJFF, c661160PpnLJFF) { // from class: X.0PpC
                public final String b;
                public final String c;
                public final TextPaint d;
                public final TextPaint e;
                public Bitmap f;

                @Override // X.InterfaceC661080Ppf
                public final void LIZ(C660360PoV context2) {
                    C660910PpO c660910PpOLIZJ;
                    float f;
                    float f2;
                    float fLIZIZ;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    String strSubstring = this.b;
                    C661030Ppa c661030Ppa = (C661030Ppa) this.a;
                    if (c661030Ppa != null && (c660910PpOLIZJ = c661030Ppa.LIZJ()) != null) {
                        C661050Ppc c661050PpcLIZIZ = c660910PpOLIZJ.LIZIZ();
                        C660860PpJ.LIZJ(c660910PpOLIZJ, this.d, this.e, context2.LIZLLL / 1920.0f);
                        if (c661050PpcLIZIZ != null) {
                            f = this.e.getFontMetrics().bottom - this.e.getFontMetrics().top;
                            f2 = this.e.getFontMetrics().leading;
                        } else {
                            f = this.d.getFontMetrics().bottom - this.d.getFontMetrics().top;
                            f2 = this.d.getFontMetrics().leading;
                        }
                        float f3 = f + f2;
                        Paint.FontMetrics fontMetrics = this.d.getFontMetrics();
                        float f4 = fontMetrics.bottom;
                        float f5 = ((f4 - fontMetrics.top) / 2) - f4;
                        float fMeasureText = this.d.measureText(strSubstring);
                        C660930PpQ c660930PpQLIZIZ = this.a.LIZIZ();
                        if (c660930PpQLIZIZ != null) {
                            fLIZIZ = c660930PpQLIZIZ.LIZIZ();
                        } else {
                            fLIZIZ = 0.0f;
                        }
                        float f6 = context2.LIZJ * fLIZIZ;
                        if (fMeasureText > f6) {
                            while (true) {
                                int length = strSubstring.length() - 2;
                                if (length <= 0) {
                                    break;
                                }
                                strSubstring = strSubstring.substring(0, length);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                TextPaint textPaint = this.d;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strSubstring);
                                sb.append(this.c);
                                if (textPaint.measureText(StringBuilderCache.release(sb)) <= f6) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strSubstring);
                                    sb2.append(this.c);
                                    strSubstring = StringBuilderCache.release(sb2);
                                    break;
                                }
                            }
                        }
                        float fMeasureText2 = this.d.measureText(strSubstring);
                        if (fMeasureText2 > 0.0f && f3 > 0.0f) {
                            LinearGradient linearGradientLIZ = C660860PpJ.LIZ(fMeasureText2, c660910PpOLIZJ.LIZJ());
                            if (linearGradientLIZ != null) {
                                this.d.setShader(linearGradientLIZ);
                            }
                            float f7 = (f3 / 2.0f) + f5;
                            this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) fMeasureText2, (int) f3, Bitmap.Config.ARGB_8888);
                            Bitmap bitmap = this.f;
                            Intrinsics.checkNotNull(bitmap);
                            Canvas canvas = new Canvas(bitmap);
                            float f8 = fMeasureText2 / 2.0f;
                            if (c661050PpcLIZIZ != null) {
                                canvas.drawText(strSubstring, f8, f7, this.e);
                            }
                            canvas.drawText(strSubstring, f8, f7, this.d);
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c661160PpnLJFF);
                    Intrinsics.checkNotNullParameter(strLJFF, "pendingRendText");
                    Intrinsics.checkNotNullParameter(c661160PpnLJFF, "model");
                    this.b = strLJFF;
                    this.c = "...";
                    this.d = new TextPaint();
                    this.e = new TextPaint();
                }

                @Override // X.InterfaceC661080Ppf
                public final void LIZIZ(C661070Ppe v, long v2) {
                    /*
                        this = this;
                        java.lang.String r0 = "subLayerCanvas"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        android.graphics.Bitmap r3 = r6.f
                        if (r3 == 0) goto L46
                        E extends X.0PpZ r0 = r6.a
                        if (r0 == 0) goto L46
                        X.0PpQ r0 = r0.LIZIZ()
                        if (r0 == 0) goto L46
                        int r5 = r3.getWidth()
                        r3.getHeight()
                        int r4 = r7.LIZIZ
                        E extends X.0PpZ r0 = r6.a
                        X.0Ppa r0 = (X.C661030Ppa) r0
                        X.0PpO r0 = r0.LIZJ()
                        if (r0 == 0) goto L58
                        int r0 = r0.LIZ()
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                        if (r2 == 0) goto L58
                        int r1 = r2.intValue()
                        r0 = 3
                        if (r1 != r0) goto L47
                        int r4 = r4 - r5
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                    L3c:
                        X.1H1H r2 = r7.LIZ
                        int r1 = r0.intValue()
                        r0 = 0
                        r2.LIZIZ(r1, r0, r3)
                    L46:
                        return
                    L47:
                        int r1 = r2.intValue()
                        r0 = 2
                        if (r1 != r0) goto L58
                        int r4 = r4 - r5
                        float r1 = (float) r4
                        r0 = 1073741824(0x40000000, float:2.0)
                        float r1 = r1 / r0
                        java.lang.Float r0 = java.lang.Float.valueOf(r1)
                        goto L3c
                    L58:
                        r0 = 0
                        java.lang.Float r0 = java.lang.Float.valueOf(r0)
                        goto L3c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C660790PpC.LIZIZ(X.0Ppe, long):void");
                }
            });
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.LIZIZ);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.0PpH
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    Integer numValueOf2;
                    E e = ((AbstractC660370PoW) t2).a;
                    Integer numValueOf3 = null;
                    if (e != 0) {
                        numValueOf2 = Integer.valueOf(e.LIZ());
                    } else {
                        numValueOf2 = null;
                    }
                    E e2 = ((AbstractC660370PoW) t3).a;
                    if (e2 != 0) {
                        numValueOf3 = Integer.valueOf(e2.LIZ());
                    }
                    return ComparisonsKt__ComparisonsKt.compareValues(numValueOf2, numValueOf3);
                }
            });
        }
        this.LIZIZ.clear();
        this.LIZIZ.addAll(arrayList);
        C660710Pp4 c660710Pp4LIZ2 = model.LIZ();
        if (c660710Pp4LIZ2 != null && (numValueOf = Integer.valueOf(c660710Pp4LIZ2.LIZ())) != null) {
            final ?? r3 = new C661020PpZ() { // from class: X.0Pph
            };
            this.LIZIZ.add(numValueOf.intValue() + 1, new AbstractC660370PoW<C661100Pph>(r3) { // from class: X.0PpD
                public final C660940PpR b;
                public final String c;
                public final RectF d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(r3);
                    Intrinsics.checkNotNullParameter(r3, "config");
                    this.b = new C660940PpR();
                    this.c = "#56000000";
                    this.d = new RectF();
                }

                @Override // X.InterfaceC661080Ppf
                public final void LIZ(C660360PoV context2) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    this.b.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.c);
                    this.d.set(0.0f, 0.0f, context2.LIZJ, context2.LIZLLL);
                }

                @Override // X.InterfaceC661080Ppf
                public final void LIZIZ(C661070Ppe subLayerCanvas, long j) {
                    Intrinsics.checkNotNullParameter(subLayerCanvas, "subLayerCanvas");
                    subLayerCanvas.LIZ.LJI(this.d, this.b);
                }
            });
        }
        if (context.LJ == SoloKtvTimelineManager.LJJIZ) {
            this.LIZIZ.add(new C660780PpB(new C661020PpZ() { // from class: X.0Ppi
            }));
        }
        Iterator<AbstractC660370PoW<? extends C661020PpZ>> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(context);
        }
        ITimeLine iTimeLine = context.LIZ;
        if (iTimeLine != null) {
            iTimeLine.setGlobalCanvasDrawable(this.LIZ);
        }
    }

    public final void LIZJ(List list, Function0 function0, boolean z) {
        AbstractC660370PoW<? extends C661020PpZ> next;
        C660180PoD c660180PoD;
        Iterator<AbstractC660370PoW<? extends C661020PpZ>> it = this.LIZIZ.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!(next instanceof C660180PoD));
        if ((next instanceof C660180PoD) && (c660180PoD = (C660180PoD) next) != null) {
            c660180PoD.LJI(list, function0, z);
        }
    }

    @Override // X.InterfaceC661140Ppl
    public final void LIZ(float f, float f2, long j, int i, int i2) {
        Pair pair;
        C660930PpQ c660930PpQLIZIZ;
        C660930PpQ c660930PpQLIZIZ2;
        Iterator<AbstractC660370PoW<? extends C661020PpZ>> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            AbstractC660370PoW<? extends C661020PpZ> next = it.next();
            C661070Ppe c661070Ppe = (C661070Ppe) ((LinkedHashMap) this.LIZJ).get(next);
            if (c661070Ppe != null) {
                next.LIZIZ(c661070Ppe, j);
            } else {
                C1H1H c1h1h = new C1H1H();
                C1H1F c1h1f = (C1H1F) c1h1h.LIZIZ;
                c1h1f.LJJIJIIJI = i;
                c1h1f.LJJIJIIJIL = i2;
                Intrinsics.checkNotNull(next);
                E e = next.a;
                if (e != 0 && (c660930PpQLIZIZ2 = e.LIZIZ()) != null) {
                    int iLIZIZ = (int) (c660930PpQLIZIZ2.LIZIZ() * f);
                    int iLIZ = (int) (c660930PpQLIZIZ2.LIZ() * f2);
                    c1h1h.LIZLLL = iLIZIZ;
                    c1h1h.LJ = iLIZ;
                    ((C1H1F) c1h1h.LIZIZ).LJIIIZ(iLIZIZ, iLIZ);
                    pair = new Pair(Integer.valueOf(iLIZIZ), Integer.valueOf(iLIZ));
                } else {
                    int i3 = (int) f;
                    int i4 = (int) f2;
                    c1h1h.LIZLLL = i3;
                    c1h1h.LJ = i4;
                    ((C1H1F) c1h1h.LIZIZ).LJIIIZ(i3, i4);
                    pair = new Pair(Integer.valueOf(i3), Integer.valueOf(i4));
                }
                E e2 = next.a;
                if (e2 != 0 && (c660930PpQLIZIZ = e2.LIZIZ()) != null) {
                    float fLIZ = (f2 - (c660930PpQLIZIZ.LIZ() * f2)) - (c660930PpQLIZIZ.LIZLLL() * f2);
                    int iLIZJ = (int) (c660930PpQLIZIZ.LIZJ() * f);
                    C1H1F c1h1f2 = (C1H1F) c1h1h.LIZIZ;
                    c1h1f2.LJJIJIL = iLIZJ;
                    c1h1f2.LJJIJL = (int) fLIZ;
                }
                C661070Ppe c661070Ppe2 = new C661070Ppe(c1h1h, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
                this.LIZJ.put(next, c661070Ppe2);
                next.LIZIZ(c661070Ppe2, j);
            }
        }
    }
}
