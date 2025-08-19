package X;

import X.C0LEF;
import Y.ACallableS1S2400000_12;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.core.util.Consumer;
import androidx.core.view.ViewCompat;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Canvas;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.social.util.ImageBitmapUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS0S3110000_12;
import kotlin.jvm.internal.ALambdaS0S3511000_12;
import kotlin.jvm.internal.ALambdaS0S4110000_12;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS16S1101000_12;
import kotlin.jvm.internal.ALambdaS1S1311000_12;
import kotlin.jvm.internal.ALambdaS25S0500000_12;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.0KJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C519730KJs {
    public static final String[] LIZJ(MusicModel musicModel) {
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        UrlModel coverLarge = musicModel.convertToMusic().getCoverLarge();
        boolean z = true;
        Bitmap bitmapLIZ = null;
        if (coverLarge != null) {
            final Bitmap[] bitmapArr = {null};
            try {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                AVFrescoHelper.loadBitmapSynchronized(coverLarge, 340, 340, new Consumer() { // from class: X.0KJv
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // androidx.core.util.Consumer
                    public final void accept(Object obj) {
                        bitmapArr[0] = obj;
                        countDownLatch.countDown();
                    }
                });
                countDownLatch.await();
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eco1.i.uti.BitmapUtilKt", "loadBitmapSynchronized", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            bitmapLIZ = bitmapArr[0];
        }
        if (bitmapLIZ == null || bitmapLIZ.getWidth() != 340) {
            z = false;
        }
        if (!z || bitmapLIZ.getHeight() != 340) {
            bitmapLIZ = C527200KfD.LIZ(bitmapLIZ, 340, 340);
        }
        return (String[]) ((ArrayList) ImageBitmapUtils.LIZLLL(bitmapLIZ)).toArray(new String[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, int[]] */
    public static final void LIZLLL(Bitmap bitmap, MusicModel musicModel, final Function5<? super String, ? super String, ? super Integer, ? super Integer, ? super String, Unit> function5) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new int[]{ViewCompat.MEASURED_STATE_MASK, ViewCompat.MEASURED_STATE_MASK};
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = bitmap;
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(string, DraftResourceType.CANVAS);
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZIZ);
        sb.append("origin_");
        sb.append(jCurrentTimeMillis);
        sb.append("_share_music_bg.png");
        final String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZIZ);
        sb2.append("origin_transparent.png");
        final String strRelease2 = StringBuilderCache.release(sb2);
        Task.callInBackground(new ACallableS1S2400000_12(bitmap, objectRef2, objectRef, musicModel, strRelease2, strRelease, 1)).continueWithTask(new Continuation() { // from class: X.0JhJ
            @Override // bolts.Continuation
            public final Object then(Task task) {
                function5.invoke(strRelease, strRelease2, Integer.valueOf(ArraysKt___ArraysKt.first(objectRef.element)), Integer.valueOf(ArraysKt___ArraysKt.last(objectRef.element)), string);
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public static final void LIZ(final Function1 function1, final Context context, final MusicModel musicModel, final String enterFrom, final String str, final boolean z, final Function1 whenReadyGoNext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(whenReadyGoNext, "whenReadyGoNext");
        final Function5<String, String, Integer, Integer, String, Unit> function5 = new Function5<String, String, Integer, Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.social.music.MusicShareVideoComposerKt$composerStartShareMusic$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3, Integer num, Integer num2, String str4) {
                final String newPath = str2;
                final String transparentPath = str3;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                final String creationId = str4;
                Intrinsics.checkNotNullParameter(newPath, "newPath");
                Intrinsics.checkNotNullParameter(transparentPath, "transparentPath");
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                Function1<VideoComposer, Unit> function12 = whenReadyGoNext;
                final Context context2 = context;
                final MusicModel musicModel2 = musicModel;
                final String str5 = enterFrom;
                final String str6 = str;
                final Integer numValueOf = Integer.valueOf(iIntValue);
                final Integer numValueOf2 = Integer.valueOf(iIntValue2);
                final boolean z2 = z;
                final Function1<VideoComposer, Unit> function13 = function1;
                final int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(60000, RangesKt___RangesKt.coerceAtLeast(5000, musicModel2.getDuration()));
                function12.invoke(VideoComposerDslKt.videoComposer(new Function1<VideoComposer, Unit>() { // from class: com.ss.android.ugc.aweme.social.music.MusicShareVideoComposerKt$getMusicShareStoryVideoComposer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(VideoComposer videoComposer) {
                        VideoComposer videoComposer2 = videoComposer;
                        Intrinsics.checkNotNullParameter(videoComposer2, "$this$videoComposer");
                        videoComposer2.setCreationId(creationId);
                        videoComposer2.setStory(true);
                        videoComposer2.setCover(null);
                        Function1<VideoComposer, Unit> function14 = function13;
                        if (function14 != null) {
                            function14.invoke(videoComposer2);
                        }
                        final C0LEF musicForwardingProtocolHelper = DspBaseHelper.LJIIJ().getMusicForwardingProtocolHelper();
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        final int i = iCoerceAtMost;
                        final String str7 = str6;
                        final String str8 = transparentPath;
                        final Integer num3 = numValueOf;
                        final Integer num4 = numValueOf2;
                        final MusicModel musicModel3 = musicModel2;
                        videoComposer2.canvas(new Function1<Canvas, Unit>() { // from class: com.ss.android.ugc.aweme.social.music.MusicShareVideoComposerKt$getMusicShareStoryVideoComposer$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
                                Canvas canvas2 = canvas;
                                Intrinsics.checkNotNullParameter(canvas2, "$this$canvas");
                                canvas2.setDuration(i);
                                canvas2.setScale(Float.valueOf(1.0f));
                                canvas2.segment(new ALambdaS63S1000000_12(str8, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                                canvas2.background(new ALambdaS25S0500000_12(num3, num4, (Integer) musicModel3, (MusicModel) musicForwardingProtocolHelper, (C0LEF) objectRef, (Ref.ObjectRef<String[]>) 12));
                                canvas2.gesture(AFLambdaS365S0000000_12.get$arr$(784));
                                try {
                                    String str9 = str7;
                                    if (str9 != null && StringUtilsKt.isNonNullOrEmpty(str9)) {
                                        canvas2.interactInfo(new ALambdaS137S1100000_12(str8, new JSONObject(str7), 86));
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.mu.MusicShareVideoComposerKt$getMusicShareStoryVideoComposer$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        videoComposer2.music(new ALambdaS896S0100000_12(musicModel2, 875));
                        videoComposer2.lyricSticker(new ALambdaS1S1311000_12(iCoerceAtMost, (int) musicModel2, (MusicModel) newPath, (String) z2, (boolean) musicForwardingProtocolHelper, (C0LEF) objectRef, (Ref.ObjectRef<String[]>) 0));
                        if (TextUtils.isEmpty(musicModel2.getLrcUrl()) && (TextUtils.equals("0", musicModel2.getBindChallengeId()) || TextUtils.isEmpty(musicModel2.getBindChallengeId()))) {
                            String stringValue = ABManager.getInstance().getStringValue(true, "studio_music_detail_share_to_story_video_text", 31744, "");
                            if (!TextUtils.isEmpty(stringValue)) {
                                videoComposer2.textSticker(new ALambdaS16S1101000_12(stringValue, iCoerceAtMost, context2, 9));
                            }
                        }
                        videoComposer2.bizData(new ALambdaS0S3110000_12(newPath, musicModel2, z2, str6, str5, 1));
                        videoComposer2.mob(new ALambdaS63S1000000_12(str5, 148));
                        return Unit.INSTANCE;
                    }
                }));
                return Unit.INSTANCE;
            }
        };
        AVFrescoHelper.loadBitmapSynchronized(musicModel.convertToMusic().getCoverLarge(), 340, 340, new Consumer() { // from class: X.0KJt
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap == null) {
                    whenReadyGoNext.invoke(null);
                } else {
                    C519730KJs.LIZLLL(bitmap, musicModel, function5);
                }
            }
        });
    }

    public static final void LIZIZ(final Function1 function1, final Context context, final MusicModel musicModel, final String enterFrom, final String str, final boolean z, final Function1 whenReadyGoNext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(whenReadyGoNext, "whenReadyGoNext");
        final Function5<String, String, Integer, Integer, String, Unit> function5 = new Function5<String, String, Integer, Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.social.music.MusicShareVideoComposerKt$composerStartShareMusicNew$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3, Integer num, Integer num2, String str4) {
                final String newPath = str2;
                final String transparentPath = str3;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                final String creationId = str4;
                Intrinsics.checkNotNullParameter(newPath, "newPath");
                Intrinsics.checkNotNullParameter(transparentPath, "transparentPath");
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                Function1<Creation, Unit> function12 = whenReadyGoNext;
                final MusicModel musicModel2 = musicModel;
                final String str5 = enterFrom;
                final String str6 = str;
                final Integer numValueOf = Integer.valueOf(iIntValue);
                final Integer numValueOf2 = Integer.valueOf(iIntValue2);
                final boolean z2 = z;
                final Function1<Creation, Unit> function13 = function1;
                final int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(60000, RangesKt___RangesKt.coerceAtLeast(5000, musicModel2.getDuration()));
                function12.invoke(CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.social.music.MusicShareVideoComposerKt$getMusicShareStoryVideoComposerNew$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Creation creation) {
                        Creation creation2 = creation;
                        Intrinsics.checkNotNullParameter(creation2, "$this$creation");
                        creation2.setBizData(CreationDslKt.bizData(new ALambdaS0S4110000_12(creationId, newPath, musicModel2, z2, str6, str5, 1)));
                        Function1<Creation, Unit> function14 = function13;
                        if (function14 != null) {
                            function14.invoke(creation2);
                        }
                        creation2.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS0S3511000_12(str6, transparentPath, iCoerceAtMost, numValueOf, numValueOf2, musicModel2, DspBaseHelper.LJIIJ().getMusicForwardingProtocolHelper(), new Ref.ObjectRef(), newPath, z2, 1)));
                        return Unit.INSTANCE;
                    }
                }));
                return Unit.INSTANCE;
            }
        };
        AVFrescoHelper.loadBitmapSynchronized(musicModel.convertToMusic().getCoverLarge(), 340, 340, new Consumer() { // from class: X.0KJu
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap == null) {
                    whenReadyGoNext.invoke(null);
                } else {
                    C519730KJs.LIZLLL(bitmap, musicModel, function5);
                }
            }
        });
    }
}
