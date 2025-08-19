package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams;
import com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult;
import com.ss.android.ugc.aweme.publish.FixSlidesRecommendDecodeFrame;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880100yur {
    public final FrameExtractParams LIZ;

    public C1880100yur(FrameExtractParams extractParams) {
        Intrinsics.checkNotNullParameter(extractParams, "extractParams");
        this.LIZ = extractParams;
    }

    public final Object LIZ(ContinuationImpl continuationImpl) {
        List<C1879630yu6> listEmptyList;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Tarot tarotLIZ = null;
        TarotV2 tarotV2LIZLLL = null;
        MediaExtractResult mediaExtractResult = new MediaExtractResult(new ArrayList(), new ArrayList(), null);
        try {
            if (TextUtils.isEmpty(this.LIZ.getCreationId())) {
                Result.m1866constructorimpl(null);
                safeContinuation.resumeWith(null);
            } else {
                if (!EnableTarotV2.LIZ()) {
                    C676230QXq c676230QXq = Tarot.LJIIIIZZ;
                    String creationId = this.LIZ.getCreationId();
                    Intrinsics.checkNotNull(creationId);
                    tarotLIZ = c676230QXq.LIZ(C765500Tth.LIZIZ(), creationId);
                } else {
                    String creationId2 = this.LIZ.getCreationId();
                    Intrinsics.checkNotNull(creationId2);
                    tarotV2LIZLLL = C0QZ8.LIZLLL(creationId2);
                }
                if (tarotLIZ == null) {
                    if (tarotV2LIZLLL != null) {
                        listEmptyList = tarotV2LIZLLL.LJIIIIZZ(TarotProcessorScene.VideoRecommendFrameProcessorScene, TarotProcessorScene.ImageRecommendFrameProcessorScene);
                    } else {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                } else {
                    listEmptyList = Tarot.LJIIJ(tarotLIZ, 4);
                }
                if (!listEmptyList.isEmpty()) {
                    if (C1880110yus.LIZ(this.LIZ)) {
                        Iterator it = C1880080yup.LIZLLL(C0SHI.LIZ(), CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList)).iterator();
                        while (it.hasNext()) {
                            String str = ((C1879630yu6) it.next()).LIZJ().get(0).LIZIZ;
                            if (str != null) {
                                mediaExtractResult.getExtractImages().add(str);
                            }
                        }
                    } else if (listEmptyList.size() > 1) {
                        LIZIZ(listEmptyList, mediaExtractResult);
                    } else {
                        for (C1880060yun c1880060yun : listEmptyList.get(0).LIZJ()) {
                            if (!TextUtils.isEmpty(c1880060yun.LIZIZ)) {
                                ArrayList<String> extractImages = mediaExtractResult.getExtractImages();
                                String str2 = c1880060yun.LIZIZ;
                                Intrinsics.checkNotNull(str2);
                                extractImages.add(str2);
                            }
                        }
                    }
                    C1G59.LJIILIIL(C0UAS.LIZIZ, "waitForStageFinished 4 waited " + (System.currentTimeMillis() - jCurrentTimeMillis));
                    final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    CreativeMonitorExperiment.LJII("tarot_pipeline_duration", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.xray.frame.extract.TarotFrameExtractTask$execute$2$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                            EventMapBuilder creativeMobEvent = eventMapBuilder;
                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                            creativeMobEvent.appendParam("duration", jCurrentTimeMillis2);
                            creativeMobEvent.appendParam("name", "TarotFrameExtractTask");
                            creativeMobEvent.appendParam("status", "success");
                            return Unit.INSTANCE;
                        }
                    });
                    Result.m1866constructorimpl(mediaExtractResult);
                    safeContinuation.resumeWith(mediaExtractResult);
                } else {
                    Result.m1866constructorimpl(null);
                    safeContinuation.resumeWith(null);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xra.fra2.ext3.tar2", "exe", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIIZZ(C0UAS.LIZIZ, "extract frames", e);
            CreativeMonitorExperiment.LJII("tarot_pipeline_duration", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.xray.frame.extract.TarotFrameExtractTask$execute$2$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("duration", System.currentTimeMillis() - jCurrentTimeMillis);
                    creativeMobEvent.appendParam("name", "TarotFrameExtractTask");
                    creativeMobEvent.appendParam("status", "failed");
                    creativeMobEvent.appendParam("message", e.getMessage());
                    return Unit.INSTANCE;
                }
            });
            Result.m1866constructorimpl(null);
            safeContinuation.resumeWith(null);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return orThrow;
    }

    public final void LIZIZ(List<? extends C1879630yu6> list, MediaExtractResult mediaExtractResult) {
        int i;
        String strRelease;
        long jLongValue;
        int i2;
        int[] iArrLIZJ = C1880080yup.LIZJ(this.LIZ.getStartTime(), this.LIZ.getEndTime());
        Iterator<T> it = list.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            C1879630yu6 c1879630yu6 = (C1879630yu6) it.next();
            C756160Ted c756160Ted = c1879630yu6.LIZIZ;
            if (c756160Ted.LJIIL) {
                if (Intrinsics.areEqual(this.LIZ.getContentType(), "slides")) {
                    i2 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                } else {
                    i2 = 3000;
                }
                c756160Ted.LJFF = i2;
                c1879630yu6.LIZJ().get(0).LIZ = Long.valueOf(c1879630yu6.LIZIZ.LJFF / 2);
            }
        }
        ArrayList arrayList = new ArrayList();
        if (iArrLIZJ != null) {
            int length = iArrLIZJ.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = iArrLIZJ[i3];
                int size = list.size();
                int i5 = UserPublishActiveness.INVALID_VALUE;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                while (i6 < size) {
                    if (i4 > list.get(i6).LIZIZ.LJFF + i9) {
                        i9 += list.get(i6).LIZIZ.LJFF;
                    } else {
                        int i10 = i4 - i9;
                        int size2 = list.get(i6).LIZJ().size();
                        while (i < size2) {
                            long j = i10;
                            Long l = list.get(i6).LIZJ().get(i).LIZ;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            int iAbs = (int) Math.abs(j - jLongValue);
                            if (iAbs < i5) {
                                i5 = iAbs;
                                i8 = i;
                                i7 = i6;
                            }
                            i++;
                        }
                    }
                    i6++;
                    i = 0;
                }
                C1880060yun c1880060yun = list.get(i7).LIZJ().get(i8);
                if (((Boolean) FixSlidesRecommendDecodeFrame.LIZ.getValue()).booleanValue()) {
                    if (arrayList.contains(c1880060yun)) {
                        C1880060yun c1880060yun2 = new C1880060yun();
                        c1880060yun2.LIZ = c1880060yun.LIZ;
                        String strValueOf = String.valueOf(c1880060yun.LIZIZ);
                        String strSubstring = strValueOf.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) strValueOf, ".", 0, false, 6, (Object) null));
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        int i11 = 0;
                        do {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strSubstring);
                            sb.append("_copy");
                            sb.append(i11);
                            sb.append(".jpg");
                            strRelease = StringBuilderCache.release(sb);
                            i11++;
                        } while (C1898770zOy.LIZ(strRelease, false).exists());
                        c1880060yun2.LIZIZ = strRelease;
                        FileUtils.LJFF(strValueOf, strRelease);
                        String str = c1880060yun2.LIZIZ;
                        Intrinsics.checkNotNull(str);
                        Long l2 = c1880060yun2.LIZ;
                        Intrinsics.checkNotNull(l2);
                        c1880060yun2.LIZJ = new C731170SfQ(str, l2.longValue());
                        c1880060yun2.LIZLLL = list.get(i7).LIZIZ.LJIILLIIL;
                        arrayList.add(c1880060yun2);
                    } else {
                        c1880060yun.LIZLLL = list.get(i7).LIZIZ.LJIILLIIL;
                        arrayList.add(c1880060yun);
                    }
                } else if (arrayList.contains(c1880060yun)) {
                    C1880060yun c1880060yun3 = new C1880060yun();
                    c1880060yun3.LIZ = c1880060yun.LIZ;
                    String strValueOf2 = String.valueOf(c1880060yun.LIZIZ);
                    StringBuilder sb2 = StringBuilderCache.get();
                    String strSubstring2 = strValueOf2.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) strValueOf2, ".", 0, false, 6, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    sb2.append(strSubstring2);
                    sb2.append("_copy.jpg");
                    String strRelease2 = StringBuilderCache.release(sb2);
                    c1880060yun3.LIZIZ = strRelease2;
                    FileUtils.LJFF(strValueOf2, strRelease2);
                    String str2 = c1880060yun3.LIZIZ;
                    Intrinsics.checkNotNull(str2);
                    Long l3 = c1880060yun3.LIZ;
                    Intrinsics.checkNotNull(l3);
                    c1880060yun3.LIZJ = new C731170SfQ(str2, l3.longValue());
                    c1880060yun3.LIZLLL = list.get(i7).LIZIZ.LJIILLIIL;
                    arrayList.add(c1880060yun3);
                } else {
                    c1880060yun.LIZLLL = list.get(i7).LIZIZ.LJIILLIIL;
                    arrayList.add(c1880060yun);
                }
                i3++;
                i = 0;
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C1880060yun c1880060yun4 = (C1880060yun) it2.next();
            if (!TextUtils.isEmpty(c1880060yun4.LIZIZ)) {
                ArrayList<String> extractImages = mediaExtractResult.getExtractImages();
                String str3 = c1880060yun4.LIZIZ;
                Intrinsics.checkNotNull(str3);
                extractImages.add(str3);
            }
        }
    }
}
