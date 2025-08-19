package X;

import android.content.Context;
import android.text.TextUtils;
import bytedance.io.BdFile;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.playable.ad3dvideo.AlphaVideoFileModel;
import com.ss.android.ugc.aweme.playable.ad3dvideo.AlphaVideoOrientationConfig;
import com.ss.android.ugc.aweme.playable.ad3dvideo.util.Playable3dVideoResourceManager$preloadAlphaResource$1;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.18jv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21410818jv {
    public static boolean LIZ;
    public static C19780312Ko LIZIZ;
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
            C19780312Ko c19780312Ko = new C19780312Ko();
            LIZIZ = c19780312Ko;
            C1289480jYF.LJ(c19780312Ko);
            LIZ = true;
        }
    }

    public static String LIZJ(List list) throws NoSuchAlgorithmException {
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

    public static String LIZLLL(List list) throws NoSuchAlgorithmException {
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

    public static void LJ(List list, Map map) {
        C21411018jx c21411018jx = C21411018jx.LIZ;
        if (list.isEmpty()) {
            return;
        }
        LIZ();
        BuildersKt__Builders_commonKt.launch$default(C835860Wjt.LIZIZ(), null, null, new Playable3dVideoResourceManager$preloadAlphaResource$1(list, map, c21411018jx, null), 3, null);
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
}
