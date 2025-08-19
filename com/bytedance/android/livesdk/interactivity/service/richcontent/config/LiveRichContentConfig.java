package com.bytedance.android.livesdk.interactivity.service.richcontent.config;

import X.C039N;
import X.C039O;
import X.C039P;
import X.C039Q;
import X.C1589200rLf;
import X.C1589550rME;
import X.C1595730rWC;
import X.C1595800rWJ;
import X.C1595840rWN;
import X.C1595850rWO;
import X.C1595900rWT;
import X.C1596030rWg;
import X.C1596150rWs;
import X.C1596830rXy;
import X.C1596890rY4;
import X.C1596910rY6;
import X.C1596930rY8;
import X.InterfaceC1589480rM7;
import X.InterfaceC1593020rRp;
import X.InterfaceC1593040rRr;
import X.InterfaceC1595700rW9;
import X.InterfaceC1595720rWB;
import X.InterfaceC1595860rWP;
import X.InterfaceC1595940rWX;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.text.SpannableString;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.service.richcontent.resourceloader.LiveImageResourceLoader;
import com.bytedance.android.livesdk.interactivity.service.richcontent.resourceloader.LiveNinePatchResourceLoader;
import com.bytedance.android.livesdk.interactivity.service.textrender.inject.IGiftImageGetter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.richcontent.engine.SpanRendClient;
import com.bytedance.live.richcontent.model.style.ImageStyle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes27.dex */
public final class LiveRichContentConfig implements InterfaceC1595700rW9 {
    public final C1595730rWC LIZ = C1595730rWC.LIZ;
    public final LiveImageResourceLoader LIZIZ;
    public final LiveNinePatchResourceLoader LIZJ;
    public final Map<Class<? extends C039O>, InterfaceC1595940rWX<? extends C039O>> LIZLLL;
    public final Map<Class<? extends InterfaceC1589480rM7>, InterfaceC1593020rRp<? extends InterfaceC1589480rM7>> LJ;
    public final List<InterfaceC1593040rRr> LJFF;
    public final LiveRichContentConfig$executorServiceProvider$1 LJI;

    @Override // X.InterfaceC1595700rW9
    public final List<InterfaceC1593040rRr> LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1595700rW9
    public final Map<Class<? extends C039O>, InterfaceC1595940rWX<? extends C039O>> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1595700rW9
    public final Map<Class<? extends InterfaceC1589480rM7>, InterfaceC1593020rRp<? extends InterfaceC1589480rM7>> LIZJ() {
        return this.LJ;
    }

    public LiveRichContentConfig() {
        LiveImageResourceLoader liveImageResourceLoader = new LiveImageResourceLoader();
        this.LIZIZ = liveImageResourceLoader;
        LiveNinePatchResourceLoader liveNinePatchResourceLoader = new LiveNinePatchResourceLoader();
        this.LIZJ = liveNinePatchResourceLoader;
        this.LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C1595900rWT.class, new InterfaceC1595720rWB<C1595900rWT>() { // from class: X.0rWM
            @Override // X.InterfaceC1595720rWB
            public final Drawable LIZ(C1594230rTm loadConfig, C039O c039o, InterfaceC1589480rM7 content) {
                C1595900rWT resourceInfo = (C1595900rWT) c039o;
                Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
                Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
                Intrinsics.checkNotNullParameter(content, "content");
                return C1621630sBy.LJIIJJI(resourceInfo.LIZ);
            }
        }), TuplesKt.to(C1596150rWs.class, liveImageResourceLoader), TuplesKt.to(C039P.class, new C1595840rWN()), TuplesKt.to(C039N.class, new C1595850rWO()), TuplesKt.to(C1589200rLf.class, new InterfaceC1595860rWP<C1589200rLf>() { // from class: X.0rYG
            @Override // X.InterfaceC1595860rWP
            public final void LIZIZ(C1594230rTm loadConfig, C039O c039o, final InterfaceC1589480rM7 content, final C1595820rWL callback) {
                final C1589200rLf resourceInfo = (C1589200rLf) c039o;
                Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
                Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
                Intrinsics.checkNotNullParameter(content, "content");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    C1595730rWC c1595730rWC = C1595730rWC.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LiveLottieResourceLoader, load lottie resource ");
                    sb.append(resourceInfo);
                    c1595730rWC.LIZ(StringBuilderCache.release(sb));
                    LottieTask<LottieComposition> lottieTaskFromAsset = LottieCompositionFactory.fromAsset(C1621630sBy.LJI(), resourceInfo.LIZ);
                    lottieTaskFromAsset.addListener(new LottieListener() { // from class: X.0rYH
                        @Override // com.airbnb.lottie.LottieListener
                        public final void onResult(Object obj) {
                            ImageStyle imageStyleLIZLLL;
                            ImageStyle.AdjustType adjustType;
                            C1596880rY3 c1596880rY3;
                            ImageStyle imageStyleLIZLLL2;
                            C1596880rY3 c1596880rY32;
                            ImageStyle imageStyleLIZLLL3;
                            C1596880rY3 c1596880rY33;
                            ImageStyle imageStyleLIZLLL4;
                            float f;
                            float f2;
                            LottieComposition lottieComposition = (LottieComposition) obj;
                            LottieDrawable lottieDrawable = new LottieDrawable();
                            C1597010rYG c1597010rYG = this.LIZ;
                            Intrinsics.checkNotNull(lottieComposition);
                            InterfaceC1589480rM7 interfaceC1589480rM7 = content;
                            c1597010rYG.getClass();
                            boolean z = interfaceC1589480rM7 instanceof C1596880rY3;
                            C1596880rY3 c1596880rY34 = null;
                            if (z) {
                                c1596880rY34 = (C1596880rY3) interfaceC1589480rM7;
                            }
                            float f3 = 1.0f;
                            if (c1596880rY34 != null && (imageStyleLIZLLL = c1596880rY34.LIZLLL()) != null && (adjustType = imageStyleLIZLLL.LIZ) != null && z && (c1596880rY3 = (C1596880rY3) interfaceC1589480rM7) != null && (imageStyleLIZLLL2 = c1596880rY3.LIZLLL()) != null) {
                                int i = imageStyleLIZLLL2.LIZIZ;
                                if (z && (c1596880rY32 = (C1596880rY3) interfaceC1589480rM7) != null && (imageStyleLIZLLL3 = c1596880rY32.LIZLLL()) != null) {
                                    int i2 = imageStyleLIZLLL3.LIZJ;
                                    if (z && (c1596880rY33 = (C1596880rY3) interfaceC1589480rM7) != null && (imageStyleLIZLLL4 = c1596880rY33.LIZLLL()) != null) {
                                        float f4 = imageStyleLIZLLL4.LIZLLL;
                                        int iHeight = lottieComposition.getBounds().height();
                                        int iWidth = lottieComposition.getBounds().width();
                                        if (adjustType != ImageStyle.AdjustType.ORIGIN) {
                                            if (adjustType == ImageStyle.AdjustType.SCALE && f4 > 0.0f) {
                                                f3 = f4;
                                            } else {
                                                if ((adjustType == ImageStyle.AdjustType.ADJUST_HEIGHT || adjustType == ImageStyle.AdjustType.EXACTLY) && iHeight > 0 && i > 0) {
                                                    f = i * 1.0f;
                                                    f2 = iHeight;
                                                } else if ((adjustType == ImageStyle.AdjustType.ADJUST_WIDTH || adjustType == ImageStyle.AdjustType.EXACTLY) && iWidth > 0 && i2 > 0) {
                                                    f = i2 * 1.0f;
                                                    f2 = iWidth;
                                                }
                                                f3 = f / f2;
                                            }
                                        }
                                    }
                                }
                            }
                            lottieDrawable.setScale(f3);
                            lottieDrawable.setComposition(lottieComposition);
                            lottieDrawable.setRepeatCount(-1);
                            lottieDrawable.setRepeatMode(1);
                            C1595730rWC c1595730rWC2 = C1595730rWC.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("LiveLottieResourceLoader, load lottie resource success ");
                            sb2.append(resourceInfo);
                            c1595730rWC2.LIZ(StringBuilderCache.release(sb2));
                            callback.LIZ(lottieDrawable);
                        }
                    });
                    lottieTaskFromAsset.addFailureListener(new LottieListener() { // from class: X.0rYJ
                        @Override // com.airbnb.lottie.LottieListener
                        public final void onResult(Object obj) {
                            Throwable th = (Throwable) obj;
                            C1595730rWC c1595730rWC2 = C1595730rWC.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("LiveLottieResourceLoader, load lottie resource failed ");
                            sb2.append(resourceInfo);
                            c1595730rWC2.LIZIZ(StringBuilderCache.release(sb2), th);
                            callback.LIZIZ(null, th);
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.ric4.res1.liv536", "loas", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C1595730rWC c1595730rWC2 = C1595730rWC.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("LiveLottieResourceLoader, load lottie resource error ");
                    sb2.append(resourceInfo);
                    c1595730rWC2.LIZIZ(StringBuilderCache.release(sb2), e);
                    callback.LIZIZ("load error", e);
                }
            }
        }), TuplesKt.to(C039Q.class, liveNinePatchResourceLoader), TuplesKt.to(C1596030rWg.class, new InterfaceC1595720rWB<C1596030rWg>() { // from class: X.0rWf
            @Override // X.InterfaceC1595720rWB
            public final Drawable LIZ(C1594230rTm loadConfig, C039O c039o, InterfaceC1589480rM7 content) {
                IImageModel giftImage;
                String strLJJL;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                C1596030rWg resourceInfo = (C1596030rWg) c039o;
                Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
                Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
                Intrinsics.checkNotNullParameter(content, "content");
                long j = resourceInfo.LIZ;
                IGiftImageGetter iGiftImageGetter = (IGiftImageGetter) ServiceManager.getService(IGiftImageGetter.class);
                if (iGiftImageGetter != null && (giftImage = iGiftImageGetter.getGiftImage(j)) != null && (strLJJL = ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJL(giftImage)) != null && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLJJL)) != null) {
                    return new BitmapDrawable(C1621630sBy.LJIJI(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                }
                return null;
            }
        }));
        this.LJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C1589550rME.class, new C1595800rWJ<C1589550rME>() { // from class: X.0rWZ
        }), TuplesKt.to(C1596930rY8.class, new C1596830rXy<C1596930rY8>() { // from class: X.0rXz
            @Override // X.C1596830rXy, X.InterfaceC1593020rRp
            public final String LJI(InterfaceC1589480rM7 interfaceC1589480rM7) {
                C1596880rY3 content = (C1596880rY3) interfaceC1589480rM7;
                Intrinsics.checkNotNullParameter(content, "content");
                String strLJII = super.LJII(content);
                if (TextUtils.equals(strLJII, "$")) {
                    return "**";
                }
                return strLJII;
            }

            @Override // X.C1596830rXy
            public final String LJII(C1596880rY3 content) {
                Intrinsics.checkNotNullParameter(content, "content");
                String strLJII = super.LJII(content);
                if (TextUtils.equals(strLJII, "$")) {
                    return "**";
                }
                return strLJII;
            }

            @Override // X.C1596830rXy, X.InterfaceC1593020rRp
            public final /* bridge */ /* synthetic */ void LIZIZ(InterfaceC1596820rXx interfaceC1596820rXx, InterfaceC1589480rM7 interfaceC1589480rM7, C039O c039o, Drawable drawable) {
                LJIIIZ(interfaceC1596820rXx, (C1596930rY8) interfaceC1589480rM7, c039o, drawable);
            }

            @Override // X.C1596830rXy
            public final /* bridge */ /* synthetic */ void LJIIIIZZ(InterfaceC1596820rXx interfaceC1596820rXx, C1596880rY3 c1596880rY3, C039O c039o, Drawable drawable) {
                LJIIIZ(interfaceC1596820rXx, (C1596930rY8) c1596880rY3, c039o, drawable);
            }

            public static void LJIIIZ(InterfaceC1596820rXx editor, C1596930rY8 content, C039O resourceInfo, Drawable drawable) {
                Intrinsics.checkNotNullParameter(editor, "editor");
                Intrinsics.checkNotNullParameter(content, "content");
                Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                C1596990rYE c1596990rYE = new C1596990rYE(drawable);
                ImageStyle style = content.LJ;
                if (style == null) {
                    style = C1596830rXy.LIZ;
                }
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Intrinsics.checkNotNullParameter(style, "style");
                C1596870rY2.LIZIZ(c1596990rYE, style, intrinsicWidth, intrinsicHeight);
                c1596990rYE.n = content.LJI;
                editor.LIZ(content, c1596990rYE);
            }
        }), TuplesKt.to(C1596910rY6.class, new C1596830rXy<C1596910rY6>() { // from class: X.0rY1
            @Override // X.C1596830rXy, X.InterfaceC1593020rRp
            public final String LJI(InterfaceC1589480rM7 interfaceC1589480rM7) {
                C1596880rY3 content = (C1596880rY3) interfaceC1589480rM7;
                Intrinsics.checkNotNullParameter(content, "content");
                String strLJII = super.LJII(content);
                if (TextUtils.equals(strLJII, "$")) {
                    return "**";
                }
                return strLJII;
            }

            @Override // X.C1596830rXy
            public final String LJII(C1596880rY3 content) {
                Intrinsics.checkNotNullParameter(content, "content");
                String strLJII = super.LJII(content);
                if (TextUtils.equals(strLJII, "$")) {
                    return "**";
                }
                return strLJII;
            }

            @Override // X.C1596830rXy, X.InterfaceC1593020rRp
            public final /* bridge */ /* synthetic */ void LIZIZ(InterfaceC1596820rXx interfaceC1596820rXx, InterfaceC1589480rM7 interfaceC1589480rM7, C039O c039o, Drawable drawable) {
                LJIIIZ(interfaceC1596820rXx, (C1596910rY6) interfaceC1589480rM7, c039o, drawable);
            }

            @Override // X.C1596830rXy
            public final /* bridge */ /* synthetic */ void LJIIIIZZ(InterfaceC1596820rXx interfaceC1596820rXx, C1596880rY3 c1596880rY3, C039O c039o, Drawable drawable) {
                LJIIIZ(interfaceC1596820rXx, (C1596910rY6) c1596880rY3, c039o, drawable);
            }

            public static void LJIIIZ(InterfaceC1596820rXx editor, C1596910rY6 content, C039O resourceInfo, final Drawable drawable) {
                final float f;
                final int i;
                final float f2;
                Intrinsics.checkNotNullParameter(editor, "editor");
                Intrinsics.checkNotNullParameter(content, "content");
                Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                int i2 = content.LIZLLL;
                final boolean z = true;
                final float f3 = 0.5f;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3 && i2 == 4) {
                            f = 0.54f;
                        } else {
                            f = 0.5f;
                        }
                        f2 = 0.5f;
                    } else {
                        f = 0.47f;
                        f2 = 0.6f;
                        f3 = 0.47f;
                    }
                    z = false;
                    i = 0;
                } else {
                    f = 0.57f;
                    i = 4;
                    f2 = 0.5f;
                }
                final String str = content.LJ;
                final int i3 = content.LJFF;
                C1596990rYE c1596990rYE = new C1596990rYE(drawable, str, i3, f, f3, f2, z, i) { // from class: X.0rYd
                    public static final Paint v = new Paint();
                    public final String o;
                    public final int p;
                    public final float q;
                    public final float r;
                    public final float s;

                    /* renamed from: t, reason: collision with root package name */
                    public final boolean f3483t;
                    public final int u;

                    @Override // X.C1602220rgf
                    public final void LJIIIIZZ(Canvas canvas, CharSequence charSequence, int i4, int i5, Paint paint) {
                        float f4;
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        super.LJIIIIZZ(canvas, charSequence, i4, i5, paint);
                        Paint paint2 = v;
                        float f5 = i5;
                        paint2.setTextSize(this.q * f5);
                        paint2.setColor(this.p);
                        int iMeasureText = (int) paint2.measureText(this.o);
                        if (this.f3483t) {
                            i4 -= i5;
                        }
                        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iMeasureText, i4);
                        float f6 = ((i5 / 2) + ((paint2.getFontMetrics().descent - paint2.getFontMetrics().ascent) * this.s)) - paint2.getFontMetrics().descent;
                        if (this.f3483t) {
                            f4 = ((i4 - iCoerceAtMost) * this.r) + f5;
                            float f7 = f4 - f5;
                            int i6 = this.u;
                            if (f7 >= i6) {
                                f4 -= i6;
                            }
                        } else {
                            f4 = (i4 - iCoerceAtMost) * this.r;
                        }
                        canvas.drawText(this.o, f4, f6, paint2);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(drawable);
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        Intrinsics.checkNotNullParameter(str, "contentText");
                        this.o = str;
                        this.p = i3;
                        this.q = f;
                        this.r = f3;
                        this.s = f2;
                        this.f3483t = z;
                        this.u = i;
                        Paint paint = v;
                        paint.setStyle(Paint.Style.FILL_AND_STROKE);
                        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
                    }
                };
                ImageStyle style = content.LIZIZ;
                if (style == null) {
                    style = C1596830rXy.LIZ;
                }
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Intrinsics.checkNotNullParameter(style, "style");
                C1596870rY2.LIZIZ(c1596990rYE, style, intrinsicWidth, intrinsicHeight);
                c1596990rYE.n = content.LJI;
                editor.LIZIZ(content, c1596990rYE);
            }
        }), TuplesKt.to(C1596890rY4.class, new C1596830rXy<C1596890rY4>() { // from class: X.0rY0
            @Override // X.C1596830rXy, X.InterfaceC1593020rRp
            public final String LJI(InterfaceC1589480rM7 interfaceC1589480rM7) {
                C1596880rY3 content = (C1596880rY3) interfaceC1589480rM7;
                Intrinsics.checkNotNullParameter(content, "content");
                String strLJII = super.LJII(content);
                if (TextUtils.equals(strLJII, "$")) {
                    return "**";
                }
                return strLJII;
            }

            @Override // X.C1596830rXy
            public final String LJII(C1596880rY3 content) {
                Intrinsics.checkNotNullParameter(content, "content");
                String strLJII = super.LJII(content);
                if (TextUtils.equals(strLJII, "$")) {
                    return "**";
                }
                return strLJII;
            }

            @Override // X.C1596830rXy, X.InterfaceC1593020rRp
            public final /* bridge */ /* synthetic */ void LIZIZ(InterfaceC1596820rXx interfaceC1596820rXx, InterfaceC1589480rM7 interfaceC1589480rM7, C039O c039o, Drawable drawable) {
                LJIIIZ(interfaceC1596820rXx, (C1596890rY4) interfaceC1589480rM7, c039o, drawable);
            }

            @Override // X.C1596830rXy
            public final /* bridge */ /* synthetic */ void LJIIIIZZ(InterfaceC1596820rXx interfaceC1596820rXx, C1596880rY3 c1596880rY3, C039O c039o, Drawable drawable) {
                LJIIIZ(interfaceC1596820rXx, (C1596890rY4) c1596880rY3, c039o, drawable);
            }

            public static void LJIIIZ(InterfaceC1596820rXx editor, C1596890rY4 content, C039O resourceInfo, Drawable drawable) {
                C1596990rYE c1596990rYE;
                Intrinsics.checkNotNullParameter(editor, "editor");
                Intrinsics.checkNotNullParameter(content, "content");
                Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                if (drawable instanceof NinePatchDrawable) {
                    final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) drawable;
                    final String str = content.LIZLLL;
                    final int i = content.LJ;
                    final float minimumHeight = ninePatchDrawable.getMinimumHeight() * content.LJFF;
                    c1596990rYE = new C1596990rYE(ninePatchDrawable, str, i, minimumHeight) { // from class: X.0rYc

                        /* renamed from: t, reason: collision with root package name */
                        public static final Paint f3482t;
                        public final NinePatchDrawable o;
                        public final String p;
                        public final int q;
                        public final float r;
                        public final Rect s;

                        @Override // X.C1602220rgf, X.InterfaceC1596920rY7
                        public final void LIZ(int i2, int i3) {
                        }

                        static {
                            Paint paint = new Paint();
                            paint.setTextAlign(Paint.Align.LEFT);
                            paint.setAntiAlias(true);
                            paint.setStyle(Paint.Style.FILL_AND_STROKE);
                            paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
                            f3482t = paint;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(ninePatchDrawable);
                            Intrinsics.checkNotNullParameter(ninePatchDrawable, "drawable");
                            Intrinsics.checkNotNullParameter(str, "content");
                            this.o = ninePatchDrawable;
                            this.p = str;
                            this.q = i;
                            this.r = minimumHeight;
                            Rect rect = new Rect();
                            this.s = rect;
                            ninePatchDrawable.getPadding(rect);
                            Rect rect2 = new Rect();
                            Paint paint = f3482t;
                            paint.setTextSize(minimumHeight);
                            paint.getTextBounds(str, 0, str.length(), rect2);
                            ninePatchDrawable.getBounds().right += Math.max(0, rect2.width() - ((ninePatchDrawable.getBounds().width() - rect.left) - rect.right));
                            int iWidth = ninePatchDrawable.getBounds().width();
                            int iHeight = ninePatchDrawable.getBounds().height();
                            this.a = iWidth;
                            this.b = iHeight;
                        }

                        @Override // X.C1596990rYE, X.C1602220rgf, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                        public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
                            Intrinsics.checkNotNullParameter(paint, "paint");
                            return super.getSize(paint, charSequence, i2, i3, fontMetricsInt);
                        }

                        @Override // X.C1602220rgf
                        public final void LJIIIIZZ(Canvas canvas, CharSequence charSequence, int i2, int i3, Paint paint) {
                            Intrinsics.checkNotNullParameter(canvas, "canvas");
                            Intrinsics.checkNotNullParameter(paint, "paint");
                            super.LJIIIIZZ(canvas, charSequence, i2, i3, paint);
                            Paint paint2 = f3482t;
                            paint2.setTextSize(this.r);
                            paint2.setColor(this.q);
                            canvas.drawText(this.p, this.s.left, ((this.o.getIntrinsicHeight() / 2) + ((paint2.getFontMetrics().descent - paint2.getFontMetrics().ascent) / 2)) - paint2.getFontMetrics().descent, paint2);
                        }
                    };
                } else {
                    c1596990rYE = new C1596990rYE(drawable);
                }
                ImageStyle style = content.LIZIZ;
                if (style == null) {
                    style = C1596830rXy.LIZ;
                }
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Intrinsics.checkNotNullParameter(style, "style");
                C1596870rY2.LIZIZ(c1596990rYE, style, intrinsicWidth, intrinsicHeight);
                c1596990rYE.n = content.LJI;
                editor.LIZIZ(content, c1596990rYE);
            }
        }));
        this.LJFF = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1593040rRr() { // from class: X.0rMD
            public final int LIZ = C1621630sBy.LIZJ(16.0f);

            @Override // X.InterfaceC1593040rRr
            public final void LIZ(SpanRendClient client, C1592990rRm rendItem) {
                boolean z;
                int i;
                C961290b0u c961290b0u;
                C1594220rTl c1594220rTl;
                C1594220rTl c1594220rTl2;
                Intrinsics.checkNotNullParameter(client, "client");
                Intrinsics.checkNotNullParameter(rendItem, "rendItem");
                C1594230rTm c1594230rTm = rendItem.LIZIZ;
                boolean z2 = c1594230rTm instanceof C1594220rTl;
                if (z2 && (c1594220rTl2 = (C1594220rTl) c1594230rTm) != null) {
                    z = c1594220rTl2.LIZJ;
                } else {
                    z = false;
                }
                SpannableString spannableString = rendItem.LIZJ;
                if (z && spannableString != null) {
                    if (!z2 || (c1594220rTl = (C1594220rTl) c1594230rTm) == null || (i = c1594220rTl.LIZLLL) <= 0) {
                        i = this.LIZ;
                    }
                    if (new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PUBLIC_SCREEN_USER_IGNORE_EMOJI
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue().booleanValue()) {
                        ArrayList arrayList = new ArrayList();
                        List<InterfaceC1589480rM7> list = rendItem.LIZ.LIZ;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : list) {
                            InterfaceC1589480rM7 interfaceC1589480rM7 = (InterfaceC1589480rM7) obj;
                            if (((interfaceC1589480rM7 instanceof C1589550rME) && !((C1589550rME) interfaceC1589480rM7).LJI) || (interfaceC1589480rM7 instanceof C1596930rY8)) {
                                arrayList2.add(obj);
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Object content = it.next();
                            Intrinsics.checkNotNullParameter(content, "content");
                            Map<InterfaceC1589480rM7, C961290b0u> map = rendItem.LIZLLL;
                            if (map != null && (c961290b0u = map.get(content)) != null) {
                                arrayList.add(c961290b0u);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            C1585110rF4.LIZ().LIZIZ.getClass();
                            Iterator it2 = ((ArrayList) C1585120rF5.LIZJ(spannableString)).iterator();
                            while (it2.hasNext()) {
                                C1585140rF7 c1585140rF7 = (C1585140rF7) it2.next();
                                int i2 = c1585140rF7.LIZIZ;
                                int i3 = c1585140rF7.LIZJ;
                                int i4 = 0;
                                while (true) {
                                    if (i4 < arrayList.size()) {
                                        if (i2 < ((C961290b0u) arrayList.get(i4)).LIZ || i3 > ((C961290b0u) arrayList.get(i4)).LIZIZ) {
                                            i4++;
                                        }
                                    } else {
                                        Drawable drawable = c1585140rF7.LIZ;
                                        if (drawable != null) {
                                            C1585120rF5.LIZ(spannableString, drawable, c1585140rF7.LIZIZ, c1585140rF7.LIZJ, (int) (C1586550rHO.LIZ(drawable, i) + 0.5f), i, null);
                                        }
                                    }
                                }
                            }
                            return;
                        }
                        C1585110rF4.LIZ().LIZIZ(spannableString, i);
                        return;
                    }
                    C1585110rF4.LIZ().LIZIZ(spannableString, i);
                }
            }
        });
        this.LJI = new LiveRichContentConfig$executorServiceProvider$1();
    }
}
