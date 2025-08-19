package com.bytedance.android.livesdk.ktvimpl.base.lyrics.gl;

import X.C1637570sbg;
import X.C652880PcR;
import X.C656440PiB;
import X.C945080aal;
import Y.AConsumerS102S0100000_15;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.gl.KtvMvLyricsBitmapCache;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS119S0101000_15;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvMvLyricsBitmapCache {
    public LyricsDisplayConfig LIZJ;
    public Disposable LJ;
    public int LJFF;
    public int LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;
    public final int LIZ = ((Number) KtvSettingHelper.LJJJLIIL.getValue()).intValue();
    public final int LIZIZ = ((Number) KtvSettingHelper.LJJJLZIJ.getValue()).intValue();
    public final Map<String, C656440PiB> LIZLLL = new LinkedHashMap();

    public final void LIZIZ() {
        this.LJIIJ = false;
        this.LJIIJJI = 0;
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        for (Map.Entry entry : ((LinkedHashMap) this.LIZLLL).entrySet()) {
            Bitmap bitmap = ((C656440PiB) entry.getValue()).LIZ;
            if (bitmap != null) {
                bitmap.recycle();
            }
            Bitmap bitmap2 = ((C656440PiB) entry.getValue()).LIZJ;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            Bitmap bitmap3 = ((C656440PiB) entry.getValue()).LIZIZ;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
        }
        ((LinkedHashMap) this.LIZLLL).clear();
    }

    public final void LIZ(int i, List list) {
        int i2 = this.LJIIJJI;
        if (i2 >= 0 && i >= i2 - this.LIZIZ && !this.LJIIJ) {
            LIZJ(list, i2 + 1, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ);
        }
    }

    public final void LIZJ(final List<C652880PcR> list, int i, int i2, int i3, final float f, final float f2, final float f3) {
        final int i4;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = f;
        this.LJIIIIZZ = f2;
        this.LJIIIZ = f3;
        if (i % 2 != 0) {
            i4 = i - 1;
        } else {
            i4 = i;
        }
        this.LJIIJ = true;
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0Pi7
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<Pair<String, C656440PiB>>> emitter) {
                String str;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                List<C652880PcR> list2 = list;
                KtvMvLyricsBitmapCache ktvMvLyricsBitmapCache = this;
                LyricsDisplayConfig lyricsDisplayConfig = ktvMvLyricsBitmapCache.LIZJ;
                float f4 = f;
                float f5 = f3;
                float f6 = f2;
                int i5 = i4;
                if (list2 != null && lyricsDisplayConfig != null) {
                    float f7 = (lyricsDisplayConfig.LJIIJ.getFontMetrics().bottom - lyricsDisplayConfig.LJIIJ.getFontMetrics().top) + lyricsDisplayConfig.LJIIJ.getFontMetrics().leading;
                    float f8 = (lyricsDisplayConfig.LJIIJJI.getFontMetrics().bottom - lyricsDisplayConfig.LJIIJJI.getFontMetrics().top) + lyricsDisplayConfig.LJIIJJI.getFontMetrics().leading;
                    float f9 = (lyricsDisplayConfig.LJIIIIZZ.getFontMetrics().bottom - lyricsDisplayConfig.LJIIIIZZ.getFontMetrics().top) + lyricsDisplayConfig.LJIIIIZZ.getFontMetrics().leading;
                    float f10 = (f7 / 2.0f) + f4;
                    float f11 = (f8 / 2.0f) + f5;
                    float f12 = (f9 / 2.0f) + f6;
                    int i6 = 0;
                    for (T t2 : list2) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C652880PcR c652880PcR = (C652880PcR) t2;
                        if (i6 >= i5 && i6 < ktvMvLyricsBitmapCache.LIZ + i5 && (str = c652880PcR.LIZLLL) != null && !ktvMvLyricsBitmapCache.LIZLLL.containsKey(str)) {
                            float fMeasureText = lyricsDisplayConfig.LJIIJ.measureText(str);
                            if (fMeasureText > 0.0f && f7 > 0.0f) {
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) fMeasureText, (int) f7, Bitmap.Config.ARGB_8888);
                                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                lyricsDisplayConfig.LJIIJ.setStrokeWidth(0.0f);
                                canvas.drawText(str, 0.0f, f10, lyricsDisplayConfig.LJIIJ);
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) lyricsDisplayConfig.LJIIJJI.measureText(str), (int) f8, Bitmap.Config.ARGB_8888);
                                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                                Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                                lyricsDisplayConfig.LJIIJ.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIIZ(2.0f));
                                canvas2.drawText(str, 0.0f, f11, lyricsDisplayConfig.LJIIJ);
                                canvas2.drawText(str, 0.0f, f11, lyricsDisplayConfig.LJIIJJI);
                                lyricsDisplayConfig.LJIIJ.setStrokeWidth(0.0f);
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) lyricsDisplayConfig.LJIIIIZZ.measureText(str), (int) f9, Bitmap.Config.ARGB_8888);
                                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3, "createBitmap(...)");
                                new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3).drawText(str, 0.0f, f12, lyricsDisplayConfig.LJIIIIZZ);
                                C656440PiB c656440PiB = new C656440PiB();
                                c656440PiB.LIZIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
                                c656440PiB.LIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                c656440PiB.LIZJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3;
                                arrayList.add(new Pair(str, c656440PiB));
                            }
                        }
                        i6 = i7;
                    }
                }
                emitter.onNext(arrayList);
            }
        });
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJ = observableCreate.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS119S0101000_15(this, i, 10), 199), new AConsumerS102S0100000_15((Function1) new ALambdaS896S0100000_12(this, 40), 199));
    }
}
