package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TTk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751570TTk {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LJ(int i) {
        int i2 = i / ExtractFrameConfig.LIZIZ;
        if (i2 == 0 && i > 0) {
            return 1;
        }
        return i2;
    }

    @JvmStatic
    public static final ArrayList<C0TRS> LIZ(List<String> list) {
        int size;
        if (C676810QZw.LIZ(list)) {
            return null;
        }
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        ArrayList<C0TRS> arrayList = new ArrayList<>(size);
        if (list != null) {
            for (String str : list) {
                C0TRS c0trs = new C0TRS();
                c0trs.LIZ = str;
                arrayList.add(c0trs);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final ArrayList<C0TRS> LIZLLL(List<VideoImageExtractBean> list) {
        int size;
        if (C676810QZw.LIZ(list)) {
            return null;
        }
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        ArrayList<C0TRS> arrayList = new ArrayList<>(size);
        if (list != null) {
            for (VideoImageExtractBean videoImageExtractBean : list) {
                C0TRS c0trs = new C0TRS();
                c0trs.LIZ = videoImageExtractBean.getSourcePath();
                videoImageExtractBean.getStartPosition();
                c0trs.LIZIZ = videoImageExtractBean.getCutDuration();
                arrayList.add(c0trs);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final ArrayList<C0TRS> LIZIZ(List<? extends EditVideoSegment> list) {
        int size;
        if (C676810QZw.LIZ(list)) {
            return null;
        }
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        ArrayList<C0TRS> arrayList = new ArrayList<>(size);
        if (list != null) {
            for (EditVideoSegment editVideoSegment : list) {
                if (editVideoSegment != null) {
                    C0TRS c0trs = new C0TRS();
                    c0trs.LIZ = editVideoSegment.getVideoPath();
                    if (editVideoSegment.getVideoCutInfo() != null) {
                        VideoCutInfo videoCutInfo = editVideoSegment.getVideoCutInfo();
                        Intrinsics.checkNotNull(videoCutInfo);
                        videoCutInfo.getStart();
                        VideoCutInfo videoCutInfo2 = editVideoSegment.getVideoCutInfo();
                        Intrinsics.checkNotNull(videoCutInfo2);
                        long end = videoCutInfo2.getEnd();
                        VideoCutInfo videoCutInfo3 = editVideoSegment.getVideoCutInfo();
                        Intrinsics.checkNotNull(videoCutInfo3);
                        c0trs.LIZIZ = end - videoCutInfo3.getStart();
                    } else {
                        c0trs.LIZIZ = editVideoSegment.getVideoFileInfo().getDuration();
                    }
                    arrayList.add(c0trs);
                }
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final ArrayList<C0TRS> LIZJ(InterfaceC744940T3x interfaceC744940T3x) {
        String strKo;
        String videoPath;
        long jLongValue;
        EditContextModel editContextModel;
        String creationId = null;
        if (interfaceC744940T3x != null) {
            strKo = interfaceC744940T3x.ko();
        } else {
            strKo = null;
        }
        ArrayList<TimeSpeedModelExtension> arrayListLJLLL = ShortVideoContext.LJLLL(strKo);
        if (C676810QZw.LIZ(arrayListLJLLL)) {
            return null;
        }
        if (interfaceC744940T3x != null && (editContextModel = interfaceC744940T3x.getEditContextModel()) != null) {
            creationId = editContextModel.getCreationId();
        }
        Intrinsics.checkNotNull(arrayListLJLLL);
        ArrayList arrayList = new ArrayList();
        Iterator<TimeSpeedModelExtension> it = arrayListLJLLL.iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension next = it.next();
            if (next.getBackgroundVideo() != null) {
                arrayList.add(next);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            TimeSpeedModelExtension timeSpeedModelExtension = (TimeSpeedModelExtension) it2.next();
            BackgroundVideo backgroundVideo = timeSpeedModelExtension.getBackgroundVideo();
            if (backgroundVideo != null && (videoPath = backgroundVideo.getVideoPath()) != null) {
                String separator = File.separator;
                Intrinsics.checkNotNullExpressionValue(separator, "separator");
                String strSubstring = videoPath.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) videoPath, separator, 0, false, 6, (Object) null) + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C0RUV.LIZ(creationId));
                sb.append(strSubstring);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[genExtractPath]: draftPath = ");
                sb2.append(strRelease);
                sb2.append(" exist = ");
                sb2.append(FileUtils.LIZJ(strRelease));
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                if (FileUtils.LIZJ(strRelease)) {
                    videoPath = strRelease;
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
        ArrayList<C0TRS> arrayList2 = new ArrayList<>(arrayListLJLLL.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            long jLongValue2 = ((Number) entry.getValue()).longValue();
            C0TRS c0trs = new C0TRS();
            c0trs.LIZ = str;
            c0trs.LIZIZ = jLongValue2;
            arrayList2.add(c0trs);
        }
        return arrayList2;
    }
}
