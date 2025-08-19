package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import java.io.File;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GTB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GTB {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String creationId, String coverType) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(coverType, "coverType");
        String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(creationId, DraftResourceType.ROOT);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ailora-");
        sb.append(coverType);
        sb.append("-mask-");
        sb.append(creationId);
        sb.append(".jpg");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZIZ);
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }

    public static C0GIP LIZLLL(Context activity, String creationId, String localImagePath) {
        Object objCreateFailure;
        Object obj = null;
        C0GTE c0gte = new C0GTE(null, 31);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(localImagePath, "localImagePath");
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(localImagePath);
            Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
            Pair pairLIZIZ = LIZIZ(activity, creationId, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, true, c0gte);
            objCreateFailure = new C0GIP(true, localImagePath, (String) pairLIZIZ.getFirst(), (String) pairLIZIZ.getSecond());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.ai.ext2.OverlayMaskImageUtils", "ove1masolocim", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C0GIP) obj;
    }

    public static Pair LIZIZ(Context activity, String creationId, Bitmap originalBitmap, boolean z, C0GTE markInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(originalBitmap, "originalBitmap");
        Intrinsics.checkNotNullParameter(markInfo, "markInfo");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(originalBitmap.getWidth(), originalBitmap.getHeight(), originalBitmap.getConfig());
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(originalBitmap.getWidth(), originalBitmap.getHeight(), originalBitmap.getConfig());
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
        String strLIZJ = LIZJ(activity, creationId, "draft", originalBitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, (int) (originalBitmap.getHeight() * markInfo.LIZIZ), z, markInfo);
        String strLIZJ2 = LIZJ(activity, creationId, "notice", originalBitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, (int) (originalBitmap.getHeight() * markInfo.LIZJ), z, markInfo);
        C1120920fAN.LIZJ(originalBitmap);
        C1120920fAN.LIZJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        C1120920fAN.LIZJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
        return TuplesKt.to(strLIZJ, strLIZJ2);
    }

    public static Object LJ(final Context context, final String str, final String str2, Continuation continuation, int i) {
        final boolean z;
        final C0GTE c0gte;
        if ((i & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 16) != 0) {
            c0gte = new C0GTE(null, 31);
        } else {
            c0gte = null;
        }
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (str2 != null && str2.length() != 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str2);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
            lightenImageRequestBuilderLoad.LJJJJIZL = true;
            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0GIV
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    Continuation<C0GIP> continuation2 = safeContinuation;
                    Result.m1866constructorimpl(null);
                    continuation2.resumeWith(null);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    Object objCreateFailure;
                    C1275970jCS.LIZ(bitmap);
                    if (bitmap != null) {
                        Continuation<C0GIP> continuation2 = safeContinuation;
                        String str3 = str2;
                        try {
                            objCreateFailure = C0GTB.LIZIZ(context, str, bitmap, z, c0gte);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.ai.ext2.OverlayMaskImageUtils$overlayMaskOnRemoteImage$2$1", "com_ss_android_ugc_aweme_tools_infini_effect_ai_ext_OverlayMaskImageUtils$overlayMaskOnRemoteImage$2$1__onCompleted$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                            objCreateFailure = null;
                        }
                        Pair pair = (Pair) objCreateFailure;
                        if (pair == null) {
                            Result.m1866constructorimpl(null);
                            continuation2.resumeWith(null);
                        } else {
                            C0GIP c0gip = new C0GIP(false, str3, (String) pair.getFirst(), (String) pair.getSecond());
                            Result.m1866constructorimpl(c0gip);
                            continuation2.resumeWith(c0gip);
                        }
                    }
                }
            });
        } else {
            Result.m1866constructorimpl(null);
            safeContinuation.resumeWith(null);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static String LIZJ(Context context, String creationId, String coverType, Bitmap originalBitmap, Bitmap resultBitmap, int i, boolean z, C0GTE markInfo) {
        Drawable drawable;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(coverType, "coverType");
        Intrinsics.checkNotNullParameter(originalBitmap, "originalBitmap");
        Intrinsics.checkNotNullParameter(resultBitmap, "resultBitmap");
        Intrinsics.checkNotNullParameter(markInfo, "markInfo");
        String strLIZ = LIZ(creationId, coverType);
        if (C0HQ8.LJIILL(strLIZ)) {
            C0HQ8.LJII(strLIZ);
        }
        File file = new File(strLIZ);
        Rect rect = new Rect(0, 0, resultBitmap.getWidth(), resultBitmap.getHeight());
        Rect rect2 = new Rect(0, 0, resultBitmap.getWidth(), resultBitmap.getHeight());
        Canvas canvas = new Canvas(resultBitmap);
        canvas.drawBitmap(originalBitmap, rect, rect2, (Paint) null);
        if (z) {
            Paint paint = new Paint();
            Integer num = markInfo.LJ;
            if (num != null) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = num.intValue();
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06058e);
            }
            paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            canvas.drawRect(rect2, paint);
        }
        Integer num2 = markInfo.LIZ;
        if (num2 != null && num2.intValue() != 0 && (drawable = ContextCompat.getDrawable(context, markInfo.LIZ.intValue())) != null) {
            Integer num3 = markInfo.LIZLLL;
            if (num3 != null) {
                try {
                    drawable.setTint(num3.intValue());
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.ai.ext2.OverlayMaskImageUtils", "overlayMaskOnImage", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            int width = (resultBitmap.getWidth() - i) / 2;
            int height = (resultBitmap.getHeight() - i) / 2;
            drawable.setBounds(width, height, width + i, i + height);
            drawable.draw(canvas);
        }
        C1120920fAN.LIZLLL(100, Bitmap.CompressFormat.JPEG, resultBitmap, file);
        return strLIZ;
    }
}
