package X;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.familiar.canvas.PhotoCanvasBackground;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L9w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542650L9w {
    public final InfiniComposer LIZ;

    public C542650L9w(long j) {
        InfiniComposer infiniComposer = new InfiniComposer();
        this.LIZ = infiniComposer;
        infiniComposer.setFirstFrameStartTime(j);
        AVPerformance.a.step("av_video_infini_edit_first_frame", "Entrance_build_data");
    }

    public final void LIZ(Intent intent) {
        String filePath;
        int videoFrameWidth;
        Bitmap firstFrameBitmap;
        int startColor;
        int endColor;
        Intrinsics.checkNotNullParameter(intent, "intent");
        System.currentTimeMillis();
        Serializable serializableExtra = intent.getSerializableExtra("extra_photo_canvas_data");
        if (serializableExtra != null && (serializableExtra instanceof CanvasVideoData)) {
            CanvasVideoData canvasVideoData = (CanvasVideoData) serializableExtra;
            if (canvasVideoData.getExtra() != null) {
                InfiniComposer infiniComposer = this.LIZ;
                infiniComposer.pack(new ALambdaS485S0200000_12(this, serializableExtra, 35));
                infiniComposer.audio(new ALambdaS896S0100000_12(intent, 130));
                int videoFrameHeight = 0;
                if (canvasVideoData.getBackground() != null && 1 != 0) {
                    Pair<Integer, Integer> pairLJJIFFI = C2268221DjV.LIZ().LJJIIJ().LJJIFFI();
                    Pair pair = TuplesKt.to(Integer.valueOf((pairLJJIFFI.getSecond().intValue() * 9) / 16), pairLJJIFFI.getSecond());
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), Bitmap.Config.RGB_565);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    PhotoCanvasBackground background = canvasVideoData.getBackground();
                    if (background != null) {
                        filePath = background.getFilePath();
                    } else {
                        filePath = null;
                    }
                    if (!FileUtils.LIZ(filePath)) {
                        Pair<Integer, Integer> pairLJJIFFI2 = C2268221DjV.LIZ().LJJIIJ().LJJIFFI();
                        Pair pair2 = TuplesKt.to(Integer.valueOf((pairLJJIFFI2.getSecond().intValue() * 9) / 16), pairLJJIFFI2.getSecond());
                        float fIntValue = ((Number) pair2.getFirst()).intValue();
                        float fIntValue2 = ((Number) pair2.getSecond()).intValue();
                        int[] iArr = new int[2];
                        PhotoCanvasBackground background2 = canvasVideoData.getBackground();
                        if (background2 != null) {
                            startColor = background2.getStartColor();
                        } else {
                            startColor = 0;
                        }
                        iArr[0] = startColor;
                        PhotoCanvasBackground background3 = canvasVideoData.getBackground();
                        if (background3 != null) {
                            endColor = background3.getEndColor();
                        } else {
                            endColor = 0;
                        }
                        iArr[1] = endColor;
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, fIntValue, fIntValue2, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        Paint paint = new Paint();
                        paint.setShader(linearGradient);
                        canvas.drawRect(0.0f, 0.0f, ((Number) pair2.getFirst()).intValue(), ((Number) pair2.getSecond()).intValue(), paint);
                    }
                    if (canvasVideoData.getExtra() != null) {
                        CanvasExtra extra = canvasVideoData.getExtra();
                        Intrinsics.checkNotNull(extra);
                        if (extra.getVideoFrameWidth() > 0) {
                            CanvasExtra extra2 = canvasVideoData.getExtra();
                            Intrinsics.checkNotNull(extra2);
                            if (extra2.getVideoFrameHeight() > 0) {
                                Pair<Integer, Integer> pairLJJIFFI3 = C2268221DjV.LIZ().LJJIIJ().LJJIFFI();
                                Pair pair3 = TuplesKt.to(Integer.valueOf((pairLJJIFFI3.getSecond().intValue() * 9) / 16), pairLJJIFFI3.getSecond());
                                int iIntValue = ((Number) pair3.getFirst()).intValue();
                                int iIntValue2 = ((Number) pair3.getSecond()).intValue();
                                CanvasExtra extra3 = canvasVideoData.getExtra();
                                if (extra3 != null) {
                                    videoFrameWidth = extra3.getVideoFrameWidth();
                                } else {
                                    videoFrameWidth = 0;
                                }
                                CanvasExtra extra4 = canvasVideoData.getExtra();
                                if (extra4 != null) {
                                    videoFrameHeight = extra4.getVideoFrameHeight();
                                }
                                IStoryService iStoryServiceStoryService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService();
                                if (iStoryServiceStoryService != null && (firstFrameBitmap = iStoryServiceStoryService.getFirstFrameBitmap()) != null) {
                                    int i = iIntValue / 2;
                                    int i2 = iIntValue2 / 2;
                                    int i3 = videoFrameWidth / 2;
                                    int i4 = videoFrameHeight / 2;
                                    canvas.drawBitmap(firstFrameBitmap, (Rect) null, new Rect(i - i3, i2 - i4, i + i3, i2 + i4), new Paint());
                                }
                            }
                        }
                    }
                    InfiniComposer.Companion.setFirstFrameUltraBitmap("infini_composer_share", bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                }
            }
        }
    }
}
