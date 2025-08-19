package X;

import Y.ACallableS67S0300000_39;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import bytedance.io.BdFile;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.ad.feed.ad3dvideo.AlphaVideoFileModel;
import com.ss.android.ugc.aweme.ad.feed.ad3dvideo.AlphaVideoOrientationConfig;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21410718ju {
    public static boolean LIZ;
    public static C19780212Kn LIZIZ;
    public static final ConcurrentHashMap<String, AlphaVideoFileModel> LIZJ = new ConcurrentHashMap<>();

    public static void LIZ() {
        Context applicationContext;
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null) {
            applicationContext = iHostContextDepend.getApplicationContext();
        } else {
            applicationContext = null;
        }
        if (!LIZ && applicationContext != null) {
            C19780212Kn c19780212Kn = new C19780212Kn();
            LIZIZ = c19780212Kn;
            C1289480jYF.LJ(c19780212Kn);
            LIZ = true;
        }
    }

    public static boolean LJ(List list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        return LIZJ.containsKey(LIZJ(list));
    }

    public static String LIZJ(List list) {
        if (list == null) {
            return "";
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!TextUtils.isEmpty((CharSequence) list.get(i))) {
                String strMd5Hex = DownloadUtils.md5Hex((String) list.get(i));
                if (strMd5Hex == null) {
                    return "";
                }
                return strMd5Hex;
            }
        }
        return "";
    }

    public static String LIZLLL(List list) {
        String strRelease;
        LIZ();
        String strLIZJ = LIZJ(list);
        if (strLIZJ.length() == 0) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        if (LIZIZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            String absolutePath = new BdFile("y+6T0e/qfIqkZDbYHfFiN/8XI5fyqrwX5d+bZ2FLxi1E6LD99U2nJ/bJeiPYfy87Fdxb").getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            sb2.append(absolutePath);
            sb2.append(File.separator);
            sb2.append("resource");
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = null;
        }
        sb.append(strRelease);
        sb.append(File.separator);
        sb.append(strLIZJ);
        return StringBuilderCache.release(sb);
    }

    public static DataSource LIZIZ(List list, boolean z) {
        AlphaVideoOrientationConfig portrait;
        int[] intArray;
        int[] intArray2 = null;
        if (list != null) {
            AlphaVideoFileModel alphaVideoFileModel = LIZJ.get(LIZJ(list));
            if (alphaVideoFileModel != null && (portrait = alphaVideoFileModel.getPortrait()) != null) {
                DataSource dataSource = new DataSource();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LIZLLL(list));
                sb.append(File.separator);
                sb.append(portrait.getPath());
                DataSource.DataInfo dataInfo = new DataSource.DataInfo(StringBuilderCache.release(sb));
                dataInfo.setScaleType(portrait.getAlign());
                dataInfo.setVersion(portrait.getVersion());
                dataInfo.setTotalFrame(portrait.getTotalFrame());
                dataInfo.setVideoWidth(portrait.getVideoWidth());
                dataInfo.setVideoHeight(portrait.getVideoHeight());
                dataInfo.setActualWidth(portrait.getActualWidth());
                dataInfo.setActualHeight(portrait.getActualHeight());
                List<Integer> alphaFrame = portrait.getAlphaFrame();
                if (alphaFrame != null) {
                    intArray = CollectionsKt___CollectionsKt.toIntArray(alphaFrame);
                } else {
                    intArray = null;
                }
                dataInfo.setAlphaArea(intArray);
                List<Integer> rgbFrame = portrait.getRgbFrame();
                if (rgbFrame != null) {
                    intArray2 = CollectionsKt___CollectionsKt.toIntArray(rgbFrame);
                }
                dataInfo.setRgbArea(intArray2);
                dataSource.setPortraitDataInfo(dataInfo);
                dataSource.setLoop(z);
                return dataSource;
            }
        }
        return null;
    }

    public static void LJFF(List list, Map map, C12EO c12eo) {
        if (list != null && !list.isEmpty()) {
            LIZ();
            Task.callInBackground(new ACallableS67S0300000_39(list, map, c12eo, 1));
        }
    }
}
