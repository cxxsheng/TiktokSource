package X;

import com.facebook.cache.disk.FileCache;
import com.facebook.imagepipeline.image.EncodedImage;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.0z9S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889150z9S {
    public static boolean LIZ = false;
    public static boolean LIZIZ = false;
    public static long LIZJ = 2097152;
    public static boolean LIZLLL = false;
    public static boolean LJ = false;
    public static boolean LJFF = false;
    public static Map<String, String> LJI = null;
    public static boolean LJII = false;
    public static boolean LJIIIIZZ = false;
    public static boolean LJIIIZ = false;
    public static boolean LJIIJ = false;
    public static boolean LJIIJJI = false;
    public static boolean LJIIL = false;
    public static int LJIILIIL = 1;
    public static boolean LJIILJJIL = false;
    public static int LJIILL = 1;
    public static boolean LJIILLIIL = false;
    public static int LJIIZILJ = 1;
    public static boolean LJIJ;
    public static boolean LJIJI;
    public static boolean LJIJJ;
    public static int LJIJJLI;
    public static int LJIL;
    public static boolean LJJ;
    public static long LJJI;
    public static boolean LJJIFFI;
    public static float LJJII;
    public static boolean LJJIII;
    public static boolean LJJIIJ;
    public static boolean LJJIIJZLJL;
    public static boolean LJJIIZ;
    public static boolean LJJIIZI;
    public static boolean LJJIJ;
    public static boolean LJJIJIIJI;
    public static C1889070z9K LJJIJIIJIL;
    public static FileCache LJJIJIL;
    public static boolean LJJIJL;
    public static boolean LJJIJLIJ;
    public static boolean LJJIL;
    public static boolean LJJIZ;
    public static boolean LJJJ;
    public static boolean LJJJI;
    public static boolean LJJJIL;

    public static boolean isLocalVideoThumbOpt() {
        return false;
    }

    public static boolean isRemoveVvicUseSystemApi() {
        return false;
    }

    public static void setOptPrefetchCacheKey(boolean z) {
    }

    public static void setRetainPreviousImage(boolean z) {
    }

    public static long getBigImgSizeLimit() {
        return LIZJ;
    }

    public static long getDelayTime() {
        return LJJI;
    }

    public static int getHeicDecodeThreads() {
        return LJIILL;
    }

    public static int getHeifDecodeThreads() {
        return LJIIZILJ;
    }

    public static FileCache getMainFileCache() {
        return LJJIJIL;
    }

    public static C1889070z9K getMainStagingArea() {
        return LJJIJIIJIL;
    }

    public static int getMaxSizeHardCap() {
        return LJIL;
    }

    public static ScheduledExecutorService getNewIoBoundExecutor() {
        return C1889390z9q.mIoBoundExecutor;
    }

    public static float getStretchAboveForSR() {
        return LJJII;
    }

    public static boolean getTTHeifAnimDecOpt() {
        return LJJIIZI;
    }

    public static boolean getTTHeifDecOpt() {
        return LJJIIZ;
    }

    public static int getUsedBytes() {
        return LJIJJLI;
    }

    public static int getVvicDecodeThreads() {
        return LJIILIIL;
    }

    public static Map<String, String> getWaitParseParamFromUrl() {
        return LJI;
    }

    public static boolean isAddMDLCancel() {
        return LJJIJLIJ;
    }

    public static boolean isDelayWriteDisk() {
        return LJJ;
    }

    public static boolean isEnableBigImgCache() {
        return LIZIZ;
    }

    public static boolean isEnableCalculateColor() {
        return LJJIZ;
    }

    public static boolean isEnableFileProviderOpt() {
        return LJJJ;
    }

    public static boolean isFallBackMainDisk() {
        return LJJIJIIJI;
    }

    public static boolean isFixVvicDecode() {
        return LJJIJ;
    }

    public static boolean isHeicUseWpp() {
        return LJIILJJIL;
    }

    public static boolean isHeifUseWpp() {
        return LJIILLIIL;
    }

    public static boolean isMultiUrlCacheOpt() {
        return LJJIII;
    }

    public static boolean isNewLocalVideoThumbnailOptEnabled() {
        return LJFF;
    }

    public static boolean isOptAnimCacheClear() {
        return LJJIJL;
    }

    public static boolean isOptAutoSr() {
        return LJJIFFI;
    }

    public static boolean isOptBitmapCacheKey() {
        return LJIJI;
    }

    public static boolean isOptHardWareForSRProcessor() {
        return LJJJIL;
    }

    public static boolean isOptHeifParse() {
        return LJIJJ;
    }

    public static boolean isOptMDLCancel() {
        return LJJIL;
    }

    public static boolean isOptMultiOriginListener() {
        return LJIIJ;
    }

    public static boolean isOptRgbaForPostProcessor() {
        return LJJJI;
    }

    public static boolean isOptSensibleMonitor() {
        return LJJIIJ;
    }

    public static boolean isOptSimpleDraweeViewAnr() {
        return LJJIIJZLJL;
    }

    public static boolean isSRAutoScaleLowerFirst() {
        return LJIIJJI;
    }

    public static boolean isSaveAfterPostBitmap() {
        return LJ;
    }

    public static boolean isSavePrePostBitmap() {
        return LIZLLL;
    }

    public static boolean isSplitMemCache() {
        return LIZ;
    }

    public static boolean isSplitPrefetchCache() {
        return LJIJ;
    }

    public static boolean isUseNewOptHeifBitmap() {
        return LJIIIIZZ;
    }

    public static boolean isUseOptHeifBitmap() {
        return LJII;
    }

    public static boolean isUseUltimateOptHeifBitmap() {
        return LJIIIZ;
    }

    public static boolean isVvicUseWpp() {
        return LJIIL;
    }

    public static void setAddMDLCancel(boolean z) {
        LJJIJLIJ = z;
    }

    public static void setBigImgSizeLimit(long j) {
        LIZJ = j;
    }

    public static void setEnableBigImgCache(boolean z) {
        LIZIZ = z;
    }

    public static void setEnableCalculateColor(boolean z) {
        LJJIZ = z;
    }

    public static void setEnableFileProviderOpt(boolean z) {
        LJJJ = z;
    }

    public static void setEnableSaveAfterSrPostBitmap(boolean z) {
        LJ = z;
    }

    public static void setEnableSavePreSrPostBitmap(boolean z) {
        LIZLLL = z;
    }

    public static void setFixVvicDecode(boolean z) {
        LJJIJ = z;
    }

    public static void setHeicDecodeThreads(int i) {
        LJIILL = i;
    }

    public static void setHeicUseWpp(boolean z) {
        LJIILJJIL = z;
    }

    public static void setHeifDecodeThreads(int i) {
        LJIIZILJ = i;
    }

    public static void setHeifUseWpp(boolean z) {
        LJIILLIIL = z;
    }

    public static void setIsFallBackMainDisk(boolean z) {
        LJJIJIIJI = z;
    }

    public static void setMainFileCache(FileCache fileCache) {
        LJJIJIL = fileCache;
    }

    public static void setMainStagingArea(C1889070z9K c1889070z9K) {
        LJJIJIIJIL = c1889070z9K;
    }

    public static void setMaxSizeHardCap(int i) {
        LJIL = i;
    }

    public static void setMultiUrlCacheOpt(boolean z) {
        LJJIII = z;
    }

    public static void setNewLocalVideoThumbnailOptEnabled(boolean z) {
        LJFF = z;
    }

    public static void setOptAnimCacheClear(boolean z) {
        LJJIJL = z;
    }

    public static void setOptAutoSr(boolean z) {
        LJJIFFI = z;
    }

    public static void setOptBitmapCacheKey(boolean z) {
        LJIJI = z;
    }

    public static void setOptHardWareForSRProcessor(boolean z) {
        LJJJIL = z;
    }

    public static void setOptMDLCancel(boolean z) {
        LJJIL = z;
    }

    public static void setOptMultiOriginListener(boolean z) {
        LJIIJ = z;
    }

    public static void setOptRgbaForPostProcessor(boolean z) {
        LJJJI = z;
    }

    public static void setOptSensibleMonitor(boolean z) {
        LJJIIJ = z;
    }

    public static void setOptSimpleDraweeViewAnr(boolean z) {
        LJJIIJZLJL = z;
    }

    public static void setSRAutoScaleLowerFirst(boolean z) {
        LJIIJJI = z;
    }

    public static void setSplitMemCache(boolean z) {
        LIZ = z;
    }

    public static void setSplitPrefetchCache(boolean z) {
        LJIJ = z;
    }

    public static void setStretchAboveForSR(float f) {
        LJJII = f;
    }

    public static void setTTHeifAnimDecOpt(boolean z) {
        LJJIIZI = z;
    }

    public static void setTTHeifDecOpt(boolean z) {
        LJJIIZ = z;
    }

    public static void setUseNewOptHeifBitmap(boolean z) {
        LJIIIIZZ = z;
    }

    public static void setUseOptHeifBitmap(boolean z) {
        LJII = z;
    }

    public static void setUsedBytes(int i) {
        LJIJJLI = i;
    }

    public static void setVvicDecodeThreads(int i) {
        LJIILIIL = i;
    }

    public static void setVvicUseWpp(boolean z) {
        LJIIL = z;
    }

    public static void setWaitParseParamFromUrl(Map<String, String> map) {
        LJI = map;
    }

    public static void setUseUltimateOptHeifBitmap(boolean z) {
        EncodedImage.setUseUltimateOptHeifBitmap(z);
        LJIIIZ = z;
    }

    public static void setOptHeifParse(boolean z) {
        if (z) {
            EncodedImage.setOptHeifParse(true);
        }
        LJIJJ = z;
    }

    public static void setDelayWriteDisk(boolean z, long j) {
        LJJ = z;
        LJJI = j;
        if (!z && getNewIoBoundExecutor() != null) {
            getNewIoBoundExecutor().shutdown();
        }
    }
}
