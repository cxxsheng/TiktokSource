package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.VECacheManagerConfig;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEImageCacheManager;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0SDU, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SDU {
    public static volatile Pair<String, ? extends WeakReference<Bitmap>> LIZLLL;
    public static ExecutorService LJ;
    public static final ConcurrentHashMap<String, Triple<String, String, String>> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Pair<VEImageCacheManager, ArrayList<C0SD9>>> LIZJ = new ConcurrentHashMap<>();
    public static final String LJFF = "horizontal_all_1440";
    public static final String LJI = "vertical_1920_horizontal_1440";

    public static void LIZIZ() {
        Enumeration<Triple<String, String, String>> enumerationElements = LIZ.elements();
        Intrinsics.checkNotNullExpressionValue(enumerationElements, "elements(...)");
        ArrayList list = Collections.list(enumerationElements);
        Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FileUtils.LJIJI((String) ((Triple) it.next()).getThird());
        }
        LIZ.clear();
        C2268221DjV.LIZ().LJJLI().LIZLLL();
        LIZIZ.clear();
        ExecutorService executorService = LJ;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public static Triple LJII(String imagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Triple<String, String, String> triple = LIZ.get(imagePath);
        Intrinsics.checkNotNull(triple);
        return triple;
    }

    public static VEImageCacheManager LJIIIIZZ(String creationId) {
        Pair<VEImageCacheManager, ArrayList<C0SD9>> pair;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        ConcurrentHashMap<String, Pair<VEImageCacheManager, ArrayList<C0SD9>>> concurrentHashMap = LIZJ;
        if (concurrentHashMap.containsKey(creationId) && (pair = concurrentHashMap.get(creationId)) != null) {
            return pair.getFirst();
        }
        return null;
    }

    public static boolean LJIIIZ(String str) {
        Pair<Integer, Integer> pairLIZJ = C527300KfN.LIZJ(str);
        if (pairLIZJ.getFirst().intValue() < pairLIZJ.getSecond().intValue()) {
            return true;
        }
        return false;
    }

    public static Bitmap LJI(String path) {
        String first;
        Pair<String, ? extends WeakReference<Bitmap>> pair;
        WeakReference<Bitmap> second;
        Intrinsics.checkNotNullParameter(path, "path");
        Pair<String, ? extends WeakReference<Bitmap>> pair2 = LIZLLL;
        if (pair2 != null) {
            first = pair2.getFirst();
        } else {
            first = null;
        }
        if (!TextUtils.equals(first, path) || (pair = LIZLLL) == null || (second = pair.getSecond()) == null) {
            return null;
        }
        return second.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0SDV[] LJIIL(java.util.List r13) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0SDU.LJIIL(java.util.List):X.0SDV[]");
    }

    public static void LIZ(C0SD9 imageEditor, String str) {
        Pair<VEImageCacheManager, ArrayList<C0SD9>> pair;
        Intrinsics.checkNotNullParameter(imageEditor, "imageEditor");
        if (str != null) {
            ConcurrentHashMap<String, Pair<VEImageCacheManager, ArrayList<C0SD9>>> concurrentHashMap = LIZJ;
            if (concurrentHashMap.containsKey(str) && (pair = concurrentHashMap.get(str)) != null) {
                ArrayList<C0SD9> second = pair.getSecond();
                if (!second.contains(imageEditor)) {
                    second.add(imageEditor);
                }
                concurrentHashMap.put(str, new Pair<>(pair.getFirst(), new ArrayList(second)));
            }
        }
    }

    public static boolean LJFF(String imagePath, String creationId) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (!LIZ.containsKey(imagePath) || !StringsKt__StringsKt.contains$default((CharSequence) LJII(imagePath).getThird(), (CharSequence) creationId, false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static Bitmap LIZLLL(int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inMutable = true;
        if (i > 0) {
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path, options);
            options.inSampleSize = (int) Math.ceil(options.outWidth / i);
            options.inJustDecodeBounds = false;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path, options);
        int iLJ = FileMetaInfoQueryManager.LJ(10, path);
        if (iLJ != 0) {
            int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth();
            int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight();
            Matrix matrix = new Matrix();
            matrix.setRotate(iLJ);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0, 0, width, height, matrix, false);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
    }

    public static void LJ(C0SD9 imageEditor, String creationId) {
        Pair<VEImageCacheManager, ArrayList<C0SD9>> pair;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(imageEditor, "imageEditor");
        ConcurrentHashMap<String, Pair<VEImageCacheManager, ArrayList<C0SD9>>> concurrentHashMap = LIZJ;
        if (concurrentHashMap.containsKey(creationId) && (pair = concurrentHashMap.get(creationId)) != null) {
            ArrayList<C0SD9> second = pair.getSecond();
            second.remove(imageEditor);
            if (second.isEmpty()) {
                VEImageCacheManager first = pair.getFirst();
                if (first != null) {
                    synchronized (first) {
                        first.LIZ.destroy();
                    }
                }
                concurrentHashMap.remove(creationId);
                return;
            }
            concurrentHashMap.put(creationId, new Pair<>(pair.getFirst(), new ArrayList(second)));
        }
    }

    public static void LIZJ(String creationId, List pathList) {
        VEImageCacheManager.VEImageCacheType vEImageCacheType;
        VEImageCacheManager.VEImageCacheType vEImageCacheType2;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        C0SDR c0sdr = C0SDR.LIZ;
        File fileLIZLLL = C2268221DjV.LIZ().LJLL().LJ(creationId).LIZLLL(DraftResourceType.MULTI_IMAGE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileLIZLLL);
        sb.append("image_buffer/");
        String strRelease = StringBuilderCache.release(sb);
        if (!new File(strRelease).exists()) {
            new File(strRelease).mkdirs();
        }
        VECacheManagerConfig vECacheManagerConfig = new VECacheManagerConfig(1, 1, 1, 3);
        int leftCacheLen = vECacheManagerConfig.getLeftCacheLen();
        int rightCacheLen = vECacheManagerConfig.getRightCacheLen();
        int type0 = vECacheManagerConfig.getType0();
        if (type0 != 1) {
            if (type0 != 2) {
                if (type0 != 3) {
                    vEImageCacheType = VEImageCacheManager.VEImageCacheType.NoCache;
                } else {
                    vEImageCacheType = VEImageCacheManager.VEImageCacheType.DiskCache;
                }
            } else {
                vEImageCacheType = VEImageCacheManager.VEImageCacheType.CPUCache;
            }
        } else {
            vEImageCacheType = VEImageCacheManager.VEImageCacheType.GPUCache;
        }
        int type1 = vECacheManagerConfig.getType1();
        if (type1 != 1) {
            if (type1 != 2) {
                if (type1 != 3) {
                    vEImageCacheType2 = VEImageCacheManager.VEImageCacheType.NoCache;
                } else {
                    vEImageCacheType2 = VEImageCacheManager.VEImageCacheType.DiskCache;
                }
            } else {
                vEImageCacheType2 = VEImageCacheManager.VEImageCacheType.CPUCache;
            }
        } else {
            vEImageCacheType2 = VEImageCacheManager.VEImageCacheType.GPUCache;
        }
        VEImageCacheManager vEImageCacheManager = new VEImageCacheManager(strRelease, leftCacheLen, rightCacheLen, vEImageCacheType, vEImageCacheType2);
        vEImageCacheManager.LIZIZ(LJIIL(pathList));
        String str = (String) pathList.get(0);
        synchronized (vEImageCacheManager) {
            vEImageCacheManager.LIZ.asynDecodeImage(str);
        }
        LIZJ.put(creationId, new Pair<>(vEImageCacheManager, new ArrayList()));
    }

    public static void LJIIJ(String draftFilePath, String str, boolean z, boolean z2) {
        Bitmap bitmapLIZLLL;
        Intrinsics.checkNotNullParameter(draftFilePath, "draftFilePath");
        if (!z2) {
            return;
        }
        C2268221DjV.LIZ().LJJLI().LJI(str, C500380Jd3.LIZ(), draftFilePath);
        if (z && C2268221DjV.LIZ().LJJLI().LJIILIIL(draftFilePath) && (bitmapLIZLLL = LIZLLL(C2317371Fga.LIZ.getResources().getDisplayMetrics().widthPixels, draftFilePath)) != null) {
            LIZLLL = new Pair<>(draftFilePath, new WeakReference(bitmapLIZLLL));
        }
    }

    public static void LJIIJJI(final MediaModel mediaModel, final String srcFilePath, final String str, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(srcFilePath, "srcFilePath");
        ExecutorService executorService = LJ;
        if (executorService == null || executorService.isShutdown()) {
            LJ = ThreadPoolHelper.getIOExecutor();
        }
        ExecutorService executorService2 = LJ;
        if (executorService2 != null) {
            executorService2.submit(new Runnable() { // from class: X.0GiB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String imagePath = srcFilePath;
                    String str2 = str;
                    MediaModel mediaModel2 = mediaModel;
                    if (z2) {
                        DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(str2);
                        String strLJIILIIL = FileAdapterUtils.LJIILIIL(imagePath, false);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(C0HJ8.LIZIZ(imagePath));
                        sb.append('.');
                        sb.append(strLJIILIIL);
                        File fileLIZJ = draftPathServiceLJ.LIZJ(imagePath, StringBuilderCache.release(sb), DraftResourceType.MULTI_IMAGE);
                        if (fileLIZJ != null) {
                            if (mediaModel2 == null) {
                                C429360Gln.LIZJ(imagePath);
                            }
                            String absolutePath = fileLIZJ.getAbsolutePath();
                            Triple<String, String, String> triple = new Triple<>(fileLIZJ.getAbsolutePath(), imagePath, absolutePath);
                            Intrinsics.checkNotNullParameter(imagePath, "imagePath");
                            C0SDU.LIZ.put(imagePath, triple);
                            if (absolutePath != null) {
                                if (z2) {
                                    C0SDU.LJIIJ(absolutePath, str, z, z2);
                                    return;
                                }
                                if (z) {
                                    C0SDU.LJIIJ(absolutePath, str, z, false);
                                }
                                C0SDU.LIZIZ.put(absolutePath, Boolean.valueOf(C0SDU.LJIIIZ(absolutePath)));
                            }
                        }
                    }
                }
            });
        }
    }
}
