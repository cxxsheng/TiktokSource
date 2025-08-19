package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745440vPf {
    public static final String LIZ = new File(C1900090zR6.LJIIL(C1740710vI2.LIZJ()), "exchangeImageTmp").getAbsolutePath();

    public static void LIZJ() {
        long j = C1754050vdY.LJ().LIZIZ.getLong("key_exchange_image_cache_update_time", 0L);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - j < 86400000) {
            return;
        }
        C1754050vdY.LJ().LIZIZ.storeLong("key_exchange_image_cache_update_time", jCurrentTimeMillis);
        File[] fileArrListFiles = new File(LIZ).listFiles(new FileFilter() { // from class: X.0vPg
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                if (jCurrentTimeMillis - file.lastModified() > 86400000) {
                    return true;
                }
                return false;
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }

    public static String LIZ(String str) {
        if (str == null) {
            return null;
        }
        String strLJIIJ = C1900090zR6.LJIIJ(C1740710vI2.LIZJ(), str);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLJIIJ);
        int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth() / 2;
        int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight() / 2;
        int iMin = Math.min(width, height);
        int i = iMin * 2;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, width - iMin, height - iMin, i, i, null, false);
        Bitmap bitmapRotateBitmap = BitmapUtils.rotateBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, C1745420vPd.LJIIJ(strLJIIJ));
        String str2 = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.nanoTime());
        sb.append(".jpg");
        String absolutePath = new File(str2, StringBuilderCache.release(sb)).getAbsolutePath();
        File file = new File(absolutePath);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        } else {
            C1900090zR6.LJFF(str2);
        }
        boolean zLIZLLL = C1120920fAN.LIZLLL(80, Bitmap.CompressFormat.JPEG, bitmapRotateBitmap, new File(absolutePath));
        if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.isRecycled()) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
        }
        if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
        }
        if (!bitmapRotateBitmap.isRecycled()) {
            bitmapRotateBitmap.recycle();
        }
        if (zLIZLLL) {
            return absolutePath;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        return null;
    }

    public static void LIZIZ(final String conversationId, List selectedList, final ImageUploadLogParams imageUploadLogParams, final boolean z, Long l) {
        final long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(selectedList, "selectedList");
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        final ArrayList arrayList = new ArrayList();
        Context contextLIZJ = C1740710vI2.LIZJ();
        Iterator it = selectedList.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            MediaModel mediaModel = (MediaModel) it.next();
            if (mediaModel.isGif()) {
                z2 = true;
            } else {
                arrayList.add(mediaModel);
            }
        }
        if (z2) {
            C1745020vOz.LIZIZ(contextLIZJ, R.string.__res_0x7f113efa, 0, 12);
        }
        ImTask.callInBackground("ImExchangeImageHelper_sendExchangeImageMsg", new Callable() { // from class: X.0MM4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String availableUploadPath;
                List<MediaModel> list = arrayList;
                String str = conversationId;
                long j = jCurrentTimeMillis;
                ImageUploadLogParams imageUploadLogParams2 = imageUploadLogParams;
                boolean z3 = z;
                for (MediaModel mediaModel2 : list) {
                    if (mediaModel2.isVideo()) {
                        VideoParam videoParamLIZ = C0MM3.LIZ(mediaModel2, false);
                        videoParamLIZ.isChangeView = true;
                        videoParamLIZ.setCreateType(0);
                        C1744080vNT.LJI(mediaModel2, videoParamLIZ, LinkScene.UPLOAD);
                        videoParamLIZ.setFromGroup(Boolean.valueOf(z3));
                        C1754270vdu.LIZIZ().LJJL(str, videoParamLIZ, StoryVideoContent.Companion.obtain(videoParamLIZ), j, imageUploadLogParams2);
                    } else {
                        try {
                            availableUploadPath = MediaHelper.INSTANCE.getAvailableUploadPath(mediaModel2, 2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.inp.med.ImExchangeImageHelper$sendExchangeImageMsg$2", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                            C559630LqQ.LJI(th, false, false, 14);
                            availableUploadPath = null;
                        }
                        int width = mediaModel2.getWidth();
                        int height = mediaModel2.getHeight();
                        if (availableUploadPath != null) {
                            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                            PhotoParam photoParamConvertToPhotoParam = mediaModel2.convertToPhotoParam(width, height);
                            photoParamConvertToPhotoParam.isChangeView = true;
                            photoParamConvertToPhotoParam.setCreateType(0);
                            photoParamConvertToPhotoParam.logParams = imageUploadLogParams2;
                            photoParamConvertToPhotoParam.setPath(availableUploadPath);
                            photoParamConvertToPhotoParam.setFromGroup(Boolean.valueOf(z3));
                            C1744080vNT.LJI(mediaModel2, photoParamConvertToPhotoParam, LinkScene.UPLOAD);
                            iChatRoomServiceLIZIZ.LLILLJJLI(str, CollectionsKt__CollectionsJVMKt.listOf(photoParamConvertToPhotoParam), j);
                        }
                    }
                }
                C1745440vPf.LIZJ();
                return Unit.INSTANCE;
            }
        });
    }
}
