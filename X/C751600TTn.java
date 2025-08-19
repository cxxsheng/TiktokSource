package X;

import Y.AContinuationS304S0200000_18;
import android.app.Application;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.0TTn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751600TTn extends C0TU4 {
    public final VideoPublishEditModel LJFF;

    @Override // X.C0TU9
    public final String LIZ() {
        return "extract_bgv";
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        return C751570TTk.LIZJ(C2268221DjV.LIZ().LJIIJJI().LIZIZ(this.LJFF, null));
    }

    @Override // X.C0TU4
    public final void LJI(C0TUA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.LJI(listener);
        if (!C0TU4.LIZJ()) {
            return;
        }
        Task.callInBackground(new Callable() { // from class: X.0TTm
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                String videoPath;
                long jLongValue;
                ArrayList<TimeSpeedModelExtension> arrayListLJLLL = ShortVideoContext.LJLLL(this.a.LJFF.mVideoSegmentsDesc);
                String strRelease = this.a.LIZIZ.LIZIZ;
                Intrinsics.checkNotNull(strRelease);
                String separator = File.separator;
                Intrinsics.checkNotNullExpressionValue(separator, "separator");
                char c = 0;
                if (!StringsKt__StringsJVMKt.endsWith$default(strRelease, separator, false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(separator);
                    strRelease = StringBuilderCache.release(sb);
                }
                C751600TTn c751600TTn = this.a;
                Intrinsics.checkNotNull(arrayListLJLLL);
                ArrayList arrayList = new ArrayList();
                Iterator<TimeSpeedModelExtension> it = arrayListLJLLL.iterator();
                while (it.hasNext()) {
                    TimeSpeedModelExtension next = it.next();
                    if (next.getBackgroundVideo() != null) {
                        arrayList.add(next);
                    }
                }
                c751600TTn.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    TimeSpeedModelExtension timeSpeedModelExtension = (TimeSpeedModelExtension) it2.next();
                    BackgroundVideo backgroundVideo = timeSpeedModelExtension.getBackgroundVideo();
                    if (backgroundVideo != null && (videoPath = backgroundVideo.getVideoPath()) != null) {
                        String separator2 = File.separator;
                        Intrinsics.checkNotNullExpressionValue(separator2, "separator");
                        String strSubstring = videoPath.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) videoPath, separator2, 0, false, 6, (Object) null) + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(C0RUV.LIZ(c751600TTn.LJFF.getEditContextModel().getCreationId()));
                        sb2.append(strSubstring);
                        String strRelease2 = StringBuilderCache.release(sb2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("BackgroundVideoExtractor [genExtractPath]: draftPath = ");
                        sb3.append(strRelease2);
                        sb3.append(" exist = ");
                        sb3.append(FileUtils.LIZJ(strRelease2));
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                        if (FileUtils.LIZJ(strRelease2)) {
                            videoPath = strRelease2;
                        }
                        if (FileUtils.LIZJ(videoPath)) {
                            Intrinsics.checkNotNull(videoPath);
                            Long l = (Long) linkedHashMap.get(videoPath);
                            if (timeSpeedModelExtension.getSpeed() > 0.0d) {
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                linkedHashMap.put(videoPath, Long.valueOf(jLongValue + TimeSpeedModelExtension.calculateRealTime(timeSpeedModelExtension.getDuration(), timeSpeedModelExtension.getSpeed())));
                            }
                        }
                    }
                }
                Iterator it3 = linkedHashMap.keySet().iterator();
                int i = 0;
                int i2 = 0;
                while (it3.hasNext()) {
                    if (C429380Glp.LIZIZ(C429380Glp.LIZ, (String) it3.next())) {
                        i++;
                    } else {
                        i2++;
                    }
                }
                int i3 = 0;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str = (String) entry.getKey();
                    long jLongValue2 = ((Number) entry.getValue()).longValue();
                    this.a.getClass();
                    int iLJ = C751570TTk.LJ((int) jLongValue2);
                    int[] iArr = new int[iLJ];
                    for (int i4 = 0; i4 < iLJ; i4++) {
                        iArr[i4] = ExtractFrameConfig.LIZIZ * i4;
                    }
                    int i5 = ExtractFrameConfig.LIZ[c];
                    StringBuilder sb4 = StringBuilderCache.get();
                    int i6 = i3 + 1;
                    sb4.append(i3);
                    sb4.append("_extract_frame");
                    int iSaveVideoFrames = VEUtils.saveVideoFrames(str, iArr, i5, -1, false, strRelease, StringBuilderCache.release(sb4), 1);
                    if (iSaveVideoFrames != 0) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("BackgroundVideoExtractor-");
                        sb5.append("path:");
                        sb5.append(str);
                        sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        sb5.append("content_type:");
                        sb5.append(VideoPublishEditModelExtKt.LJIL(this.a.LJFF));
                        sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        sb5.append("content_source:");
                        sb5.append(VideoPublishEditModelExtKt.LJIJJ(this.a.LJFF));
                        sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        sb5.append("video_cnt:");
                        sb5.append(i2);
                        sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        sb5.append("pic_cnt:");
                        sb5.append(i);
                        String strRelease3 = StringBuilderCache.release(sb5);
                        Intrinsics.checkNotNullExpressionValue(strRelease3, "toString(...)");
                        this.a.LJ(iSaveVideoFrames, strRelease3);
                    } else {
                        this.a.LJ(iSaveVideoFrames, "");
                    }
                    i3 = i6;
                    c = 0;
                }
                String extractFramesDir = this.a.LJFF.extractFramesModel.getExtractFramesDir();
                String separator3 = File.separator;
                Intrinsics.checkNotNullExpressionValue(separator3, "separator");
                if (!StringsKt__StringsJVMKt.endsWith$default(extractFramesDir, separator3, false, 2, null)) {
                    extractFramesDir = extractFramesDir + separator3;
                }
                File[] fileArrListFiles = new File(strRelease).listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                    Iterator it4 = ArrayIteratorKt.iterator(fileArrListFiles);
                    while (it4.hasNext()) {
                        File file = (File) it4.next();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(extractFramesDir);
                        sb6.append(file.getName());
                        String strRelease4 = StringBuilderCache.release(sb6);
                        FileUtils.LJFF(file.getAbsolutePath(), strRelease4);
                        this.a.LJFF.extractFramesModel.addFrameAtLastSegment(new FrameItem(strRelease4, 1, -1, false, null, null));
                    }
                }
                FileUtils.LJIJ(strRelease);
                FileUtils.LJIJI(strRelease);
                return null;
            }
        }).continueWith(new AContinuationS304S0200000_18(listener, this, 9));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C751600TTn(Application application, VideoPublishEditModel videoPublishEditModel) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        this.LJFF = videoPublishEditModel;
    }
}
