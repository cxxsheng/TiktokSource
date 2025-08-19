package com.bytedance.android.livesdk.ktvimpl.base.view;

import X.C0XNL;
import X.C1631590sS2;
import X.C1752906my;
import X.C269880Ab9;
import X.C652880PcR;
import X.C668970Q5s;
import X.InterfaceC652700Pc9;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public final class KtvAudienceLyricsDisplayView extends KtvAnchorLyricsDisplayView {
    public long K;
    public final HashSet<Integer> L;
    public Disposable M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f6707O;
    public final List<InterfaceC652700Pc9> P;

    @Override // com.bytedance.android.livesdk.ktvimpl.base.view.KtvAnchorLyricsDisplayView
    public int getAddedLyricsLineByLine() {
        if (this.L.isEmpty()) {
            return 0;
        }
        return getLyricsLineInfos().size();
    }

    public final void LJIIIIZZ() {
        Disposable disposable = this.M;
        if (disposable != null && !disposable.isDisposed()) {
            return;
        }
        this.M = C1631590sS2.LIZIZ(0L, 33L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 497), 212));
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.view.KtvAnchorLyricsDisplayView, android.view.View
    public final void onDetachedFromWindow() {
        Disposable disposable;
        super.onDetachedFromWindow();
        Disposable disposable2 = this.M;
        if (disposable2 != null && !disposable2.isDisposed() && ((Boolean) C668970Q5s.l.getValue(null, C668970Q5s.LIZ[244])).booleanValue() && (disposable = this.M) != null) {
            disposable.dispose();
        }
    }

    public final void LJI() {
        this.d = false;
        this.c = 0;
        this.b = 0L;
        this.n = 0;
        Iterator it = ((LinkedHashMap) this.a).entrySet().iterator();
        while (it.hasNext()) {
            ((Function1) ((Map.Entry) it.next()).getValue()).invoke(0L);
        }
        this.e.clear();
        Disposable disposable = this.M;
        if (disposable != null) {
            disposable.dispose();
        }
        this.M = null;
        getLyricsLineInfos().clear();
        this.L.clear();
        this.K = 0L;
        this.N = true;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.view.KtvAnchorLyricsDisplayView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.v.KtvAudienceLyricsDisplayView", "com_bytedance_android_livesdk_ktvimpl_base_view_KtvAudienceLyricsDisplayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJII(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCommand:");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append("KtvAudienceLyricsDisplayView");
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        if (i != 0) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6) {
                            LJI();
                            invalidate();
                            return;
                        }
                        return;
                    }
                    this.f6707O = false;
                    LJIIIIZZ();
                    return;
                }
                this.f6707O = true;
                Disposable disposable = this.M;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.M = null;
                return;
            }
            this.f6707O = false;
            LJI();
            LJIIIIZZ();
            return;
        }
        if (this.f6707O) {
            return;
        }
        LJIIIIZZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvAudienceLyricsDisplayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.L = new HashSet<>();
        this.N = true;
        this.P = new ArrayList();
        ((Boolean) C668970Q5s.j.getValue(null, C668970Q5s.LIZ[242])).booleanValue();
    }

    public final void LJFF(int i, C652880PcR lyricsLineInfo, long j) {
        boolean z;
        Intrinsics.checkNotNullParameter(lyricsLineInfo, "lyricsLineInfo");
        if (!getHasAddedFullLyrics() && !this.L.contains(Integer.valueOf(i))) {
            String str = lyricsLineInfo.LIZLLL;
            Paint paint = new Paint();
            if (this.u == 0.0f && getMeasuredWidth() > 0) {
                setOneLineMaxWidth(getMeasuredWidth());
            } else if (this.u == 0.0f) {
                setOneLineMaxWidth(C1752906my.LIZ(getContext(), 240.0f));
            }
            paint.setTextSize(this.f.getTextSize() * 1.1f);
            float fMeasureText = this.u - paint.measureText("   ");
            int addedLyricsLineByLine = getAddedLyricsLineByLine();
            if (paint.measureText(str) > fMeasureText && !lyricsLineInfo.LJII) {
                int i2 = this.f6705m;
                if (i2 == 2) {
                    C652880PcR c652880PcR = new C652880PcR();
                    C652880PcR c652880PcR2 = new C652880PcR();
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sb3 = new StringBuilder();
                    String str2 = lyricsLineInfo.LIZLLL;
                    if (str2 != null) {
                        int length = str2.length();
                        for (int i3 = 0; i3 < length; i3++) {
                            char cCharAt = str2.charAt(i3);
                            sb.append(cCharAt);
                            if (paint.measureText(sb.toString()) > fMeasureText) {
                                sb3.append(cCharAt);
                            } else {
                                sb2.append(cCharAt);
                            }
                        }
                        c652880PcR.LIZIZ = lyricsLineInfo.LIZIZ;
                        c652880PcR.LIZLLL = sb2.toString();
                        int i4 = this.c + 1;
                        this.c = i4;
                        if (addedLyricsLineByLine < i4) {
                            this.e.add(c652880PcR);
                        }
                        c652880PcR2.LIZIZ = lyricsLineInfo.LIZIZ + ReportExperiment.REPORT_RANDOM_MAX;
                        c652880PcR2.LIZLLL = sb3.toString();
                        int i5 = this.c + 1;
                        this.c = i5;
                        if (addedLyricsLineByLine < i5) {
                            this.e.add(c652880PcR2);
                        }
                    }
                } else if (i2 == 3) {
                    C652880PcR c652880PcR3 = new C652880PcR();
                    C652880PcR c652880PcR4 = new C652880PcR();
                    StringBuilder sb4 = new StringBuilder();
                    String[] strArr = lyricsLineInfo.LJFF;
                    if (strArr != null) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        StringBuilder sb5 = new StringBuilder();
                        StringBuilder sb6 = new StringBuilder();
                        ArrayList arrayList4 = new ArrayList();
                        int i6 = lyricsLineInfo.LIZIZ;
                        int length2 = strArr.length;
                        for (int i7 = 0; i7 < length2; i7++) {
                            String str3 = strArr[i7];
                            sb4.append(str3);
                            if (paint.measureText(sb4.toString()) > fMeasureText) {
                                arrayList3.add(str3);
                                sb6.append(str3);
                                int[] iArr = lyricsLineInfo.LJI;
                                if (iArr != null && i7 < iArr.length) {
                                    arrayList4.add(Integer.valueOf(iArr[i7]));
                                }
                            } else {
                                arrayList.add(str3);
                                sb5.append(str3);
                                int[] iArr2 = lyricsLineInfo.LJI;
                                if (iArr2 != null && i7 < iArr2.length) {
                                    arrayList2.add(Integer.valueOf(iArr2[i7]));
                                    i6 += iArr2[i7];
                                }
                            }
                        }
                        c652880PcR3.LIZIZ = lyricsLineInfo.LIZIZ;
                        c652880PcR3.LJFF = (String[]) arrayList.toArray(new String[0]);
                        c652880PcR3.LJI = new int[arrayList2.size()];
                        int size = arrayList2.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            int[] iArr3 = c652880PcR3.LJI;
                            if (iArr3 != null) {
                                Object obj = arrayList2.get(i8);
                                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                iArr3[i8] = ((Number) obj).intValue();
                            }
                        }
                        if (this.H) {
                            String string = sb5.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            c652880PcR3.LIZLLL = StringsKt__StringsKt.trim((CharSequence) string).toString();
                        } else {
                            c652880PcR3.LIZLLL = sb5.toString();
                        }
                        int i9 = this.c + 1;
                        this.c = i9;
                        if (addedLyricsLineByLine < i9) {
                            this.e.add(c652880PcR3);
                        }
                        c652880PcR4.LIZIZ = i6;
                        c652880PcR4.LJFF = (String[]) arrayList3.toArray(new String[0]);
                        c652880PcR4.LJI = new int[arrayList4.size()];
                        int size2 = arrayList4.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            int[] iArr4 = c652880PcR4.LJI;
                            if (iArr4 != null) {
                                Object obj2 = arrayList4.get(i10);
                                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                                iArr4[i10] = ((Number) obj2).intValue();
                            }
                        }
                        c652880PcR4.LIZLLL = sb6.toString();
                        int i11 = this.c + 1;
                        this.c = i11;
                        if (addedLyricsLineByLine < i11) {
                            this.e.add(c652880PcR4);
                        }
                    }
                }
            } else {
                int i12 = this.c + 1;
                this.c = i12;
                if (addedLyricsLineByLine < i12) {
                    this.e.add(lyricsLineInfo);
                }
            }
            this.L.add(Integer.valueOf(i));
            this.K = j;
            System.currentTimeMillis();
            if (getConfig().LJIILJJIL != 4 && this.N) {
                if (getLyricsLineInfos().size() > 0 && getLyricsLineInfos().get(0).LIZIZ > 3000) {
                    C652880PcR c652880PcR5 = new C652880PcR();
                    c652880PcR5.LJII = true;
                    c652880PcR5.LIZIZ = getLyricsLineInfos().get(0).LIZIZ - 3000;
                    c652880PcR5.LIZLLL = "...";
                    c652880PcR5.LJFF = new String[]{".", ".", "."};
                    c652880PcR5.LJI = new int[]{1000, 1000, 1000};
                    z = false;
                    getLyricsLineInfos().add(0, c652880PcR5);
                    setCurToAddLineIndex(getCurToAddLineIndex() + 1);
                } else {
                    z = false;
                }
                this.N = z;
            }
        }
    }
}
