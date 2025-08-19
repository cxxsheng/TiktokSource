package com.bytedance.android.livesdk.interactivity.like.utils;

import X.C1621630sBy;
import Y.AFunctionS464S0100000_32;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DoubleLikeUtils {
    public static final int LIZ = C1621630sBy.LIZJ(32.0f);
    public static final int LIZIZ = C1621630sBy.LIZJ(36.0f);
    public static final int LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BDBDBE");
    public static final int LIZLLL = -1;
    public static final float LJ = C1621630sBy.LIZJ(1.3f);
    public static final float LJFF = C1621630sBy.LIZJ(11.0f);
    public static final int LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF308A");
    public static final int LJII = -C1621630sBy.LIZJ(2.0f);
    public static final int LJIIIIZZ = -1;
    public static final float LJIIIZ = C1621630sBy.LIZJ(2.0f);
    public static final int LJIIJ;
    public static final String LJIIJJI;
    public static final String LJIIL;

    static {
        C1621630sBy.LIZJ(54.0f);
        LJIIJ = C1621630sBy.LIZJ(22.0f);
        OfflineImageUtils offlineImageUtils = OfflineImageUtils.INSTANCE;
        LJIIJJI = offlineImageUtils.getRealKey("/digg/live_digg_double_like_stmosphere.webp");
        LJIIL = offlineImageUtils.getRealKey("/digg/live_digg_double_like_stmosphere_begin.webp");
    }

    public static AbstractDraweeController LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uri);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        return abstractDraweeControllerBuild;
    }

    public static Observable LIZJ(List userRank) {
        Intrinsics.checkNotNullParameter(userRank, "userRank");
        Observable observableFromIterable = Observable.fromIterable(userRank);
        final AFLambdaS357S0000000_5 aFLambdaS357S0000000_5 = AFLambdaS357S0000000_5.get$arr$(59);
        Observable map = observableFromIterable.filter(new Predicate(aFLambdaS357S0000000_5) { // from class: X.0rqV
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS357S0000000_5, "function");
                this.a = aFLambdaS357S0000000_5;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).flatMap(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(275), 33)).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(276), 33));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Bitmap LIZ(int i, Bitmap avatar) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        int i2 = LIZ;
        int i3 = LIZIZ;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_4444);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, i2, i2);
        RectF rectF = new RectF(rect);
        float f = i2 / 2;
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(LIZJ);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(avatar, (Rect) null, rect, paint);
        paint.setColor(LIZLLL);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(LJ);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2, paint);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('+');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setTextSize(LJFF);
        paint2.setTextSkewX(-0.25f);
        paint2.setFakeBoldText(true);
        float f2 = f + LJII;
        float f3 = i3 - paint2.getFontMetrics().bottom;
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setColor(LJIIIIZZ);
        paint2.setStrokeWidth(LJIIIZ);
        canvas.drawText(strRelease, f2, f3, paint2);
        paint2.setColor(LJI);
        paint2.setStrokeWidth(0.0f);
        canvas.drawText(strRelease, f2, f3, paint2);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
