package X;

import Y.ACallableS110S0200000_13;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import bytedance.io.BdFile;
import bytedance.io.BdFileSystem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.IMEditUseIncreaseModeExp;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.camera.ImShootBaseData;
import com.ss.android.ugc.aweme.im.camera.InputMediaInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.photo.PhotoPermissionChecker;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0M7I, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M7I {
    public static InterfaceC560570Lrw LIZ;

    public static String LIZJ(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HHmmssSSS", Locale.US);
        Date time = Calendar.getInstance(TimeZone.getTimeZone("GMT+8")).getTime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleDateFormat.format(time));
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LJII(C0M7K c0m7k) throws Throwable {
        String str;
        boolean zLIZ = C1900090zR6.LIZ(c0m7k.getPath());
        IMLog.i("ImageSaveHelper", "saveMedia " + c0m7k.getPath() + ' ' + zLIZ + " path " + c0m7k.getPath());
        if (zLIZ) {
            if (c0m7k.isVideo().booleanValue()) {
                str = C483580Ir3.LIZ(C1740710vI2.LIZIZ()) + LIZJ(".mp4");
            } else {
                str = C483580Ir3.LIZ(C1740710vI2.LIZIZ()) + LIZJ(".png");
            }
            IMLog.i("ImageSaveHelper", "outputPath = " + str);
            try {
                BdFileSystem.LIZJ(new BdFile(c0m7k.getPath()), new BdFile(str));
                Application applicationLIZIZ = C1740710vI2.LIZIZ();
                Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                intent.setData(Uri.fromFile(new File(str)));
                applicationLIZIZ.sendBroadcast(intent);
                c0m7k.LIZ(Boolean.TRUE);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.edi.h.ime6", "samed", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.i("ImageSaveHelper", "saveMedia error " + e);
                c0m7k.LIZ(Boolean.FALSE);
                return;
            }
        }
        c0m7k.LIZ(Boolean.FALSE);
    }

    public static void LJI(Activity activity, List list) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(list, "list");
        ImTask.callInBackground("IMEditMediaHelper_saveEditMediaToAlbum", new ACallableS110S0200000_13(activity, list, 6));
    }

    public static void LIZ(MediaModel mediaModel, VideoParam editInfo) {
        String checkPic;
        Intrinsics.checkNotNullParameter(editInfo, "editInfo");
        if (!TextUtils.isEmpty(editInfo.getThumbnailPath())) {
            checkPic = editInfo.getThumbnailPath();
        } else {
            checkPic = editInfo.getCheckPic();
        }
        if (mediaModel != null) {
            mediaModel.setMimeType("video/mp4");
            mediaModel.setThumbnail(checkPic);
            mediaModel.setType(1);
        }
    }

    public static void LJIIIIZZ(Activity activity, final C0M7K c0m7k) throws Throwable {
        IMLog.i("ImageSaveHelper", "saveWithCheckPermission");
        if (Build.VERSION.SDK_INT < 30) {
            PhotoPermissionChecker.newInstance().getClass();
            if (!PhotoPermissionChecker.LIZLLL()) {
                IMLog.i("ImageSaveHelper", "saveWithCheckPermission2");
                PhotoPermissionChecker.newInstance().checkPermission(activity, "bpea-im_save_edit_image", new Callback() { // from class: X.0M7J
                    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                    public final void run(Object obj) throws Throwable {
                        IMLog.i("ImageSaveHelper", "saveWithCheckPermission3");
                        if (!((Boolean) obj).booleanValue()) {
                            IMLog.i("ImageSaveHelper", "saveWithCheckPermission4");
                            c0m7k.LIZ(Boolean.FALSE);
                        } else {
                            IMLog.i("ImageSaveHelper", "saveWithCheckPermission5");
                            C0M7I.LJII(c0m7k);
                        }
                    }
                });
                return;
            }
        }
        IMLog.i("ImageSaveHelper", "saveWithCheckPermission1");
        LJII(c0m7k);
    }

    public static boolean LJIIIZ(MediaModel mediaModel, Object obj) {
        if (mediaModel == null) {
            return false;
        }
        if (obj instanceof PhotoParam) {
            PhotoParam photoParam = (PhotoParam) obj;
            mediaModel.setFilePath(photoParam.getPath());
            mediaModel.setRelativePath(photoParam.getPath());
            mediaModel.setThumbnail(photoParam.getPath());
            mediaModel.setWidth(photoParam.getWidth());
            mediaModel.setHeight(photoParam.getHeight());
            mediaModel.setCheckTexts(photoParam.getCheckTexts());
            mediaModel.setEdited(true);
        } else {
            if (!(obj instanceof VideoParam)) {
                return false;
            }
            VideoParam videoParam = (VideoParam) obj;
            mediaModel.setFilePath(videoParam.getVideoPath());
            mediaModel.setRelativePath(videoParam.getVideoPath());
            mediaModel.setThumbnail(videoParam.getThumbnailPath());
            mediaModel.setWidth(videoParam.getWidth());
            mediaModel.setHeight(videoParam.getHeight());
            mediaModel.setDuration(videoParam.getDuration());
            mediaModel.setCheckTexts(videoParam.getCheckTexts());
            mediaModel.setEdited(true);
            LIZ(mediaModel, videoParam);
        }
        return true;
    }

    public static void LJFF(MediaModel mediaModel, Activity activity) {
        Pair pair;
        Object first;
        Object second;
        int width;
        int height;
        Display defaultDisplay;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (mediaModel == null) {
            return;
        }
        mediaModel.isVideo();
        MediaHelper.INSTANCE.getClass();
        String strLIZLLL = MediaHelper.LIZLLL(mediaModel);
        UrlModel urlModel = new UrlModel();
        ArrayList arrayList = new ArrayList();
        arrayList.add(strLIZLLL);
        urlModel.setUrlList(arrayList);
        int width2 = mediaModel.getWidth();
        int height2 = mediaModel.getHeight();
        if (width2 > 0 && height2 > 0) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager = activity.getWindowManager();
            if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            float f = height2 / width2;
            float f2 = i2;
            float f3 = i;
            if (f > f2 / f3) {
                i = (int) (f2 / f);
            } else {
                i2 = (int) (f3 * f);
            }
            pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            pair = null;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_ALBUM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadUrlModelWithPreCache url ");
        sb.append(strLIZLLL);
        sb.append(' ');
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        sb.append(first);
        sb.append(' ');
        if (pair != null) {
            second = pair.getSecond();
        } else {
            second = null;
        }
        sb.append(second);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ImFrescoHelper imFrescoHelper = ImFrescoHelper.LIZ;
        if (pair != null) {
            width = ((Number) pair.getFirst()).intValue();
        } else {
            width = mediaModel.getWidth();
        }
        Integer numValueOf = Integer.valueOf(width);
        if (pair != null) {
            height = ((Number) pair.getSecond()).intValue();
        } else {
            height = mediaModel.getHeight();
        }
        ImFrescoHelper.LJJIJLIJ(imFrescoHelper, new C1746200vQt(urlModel, null, numValueOf, Integer.valueOf(height), Bitmap.Config.RGB_565, false, false, null, null, false, null, null, 8162), false, false, "prefetchToBitmapCache", 14);
    }

    public static void LIZIZ(Activity activity, MediaModel mediaModel, int i, String str, String str2, String str3) {
        String str4;
        if (mediaModel != null && activity != null) {
            if (IMEditUseIncreaseModeExp.LIZ()) {
                InterfaceC1745160vPD avTools = PlatformAbility.LIZIZ.getAvTools();
                IMStartEditPageParam iMStartEditPageParam = new IMStartEditPageParam(new ImShootBaseData(), 0, false, null, null, -1, null, null, false);
                iMStartEditPageParam.setEnterMode(i);
                iMStartEditPageParam.getBaseData().setConversationId(str);
                iMStartEditPageParam.getBaseData().setImEntrance(str2);
                iMStartEditPageParam.setEditMediaList(CollectionsKt__CollectionsKt.mutableListOf(new InputMediaInfo(mediaModel.getFilePath(), mediaModel.getMimeType())));
                iMStartEditPageParam.setForceUseIncreaseMode(true);
                avTools.startEditPageForAlbum(activity, iMStartEditPageParam, str3);
                return;
            }
            Intent intent = new Intent();
            ArrayList arrayList = new ArrayList();
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            arrayList.add(platformAbility.getAvTools().LJJJJZ(mediaModel));
            intent.putExtra("key_choose_media_data", arrayList);
            String strLJJIJLIJ = platformAbility.getAvTools().LJJIJLIJ();
            String mimeType = mediaModel.getMimeType();
            if (mimeType != null && StringsKt__StringsJVMKt.startsWith$default(mimeType, "image", false, 2, null)) {
                str4 = UGCMonitor.TYPE_PHOTO;
            } else {
                str4 = UGCMonitor.TYPE_VIDEO;
            }
            intent.putExtra(strLJJIJLIJ, str4);
            intent.putExtra("key_im_enter_mode", i);
            intent.putExtra("key_im_conversation_id", str);
            intent.putExtra("key_im_entrance", str2);
            intent.putExtra("key_edit_starter", str3);
            platformAbility.getAvTools().LJIL(activity, mediaModel, intent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(final android.app.Activity r17, com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2 r18, com.ss.android.ugc.aweme.im.service.model.MediaModel r19, android.database.Cursor r20, java.lang.String r21, java.lang.String r22, final androidx.activity.result.ActivityResultLauncher r23, final android.view.View r24) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0M7I.LIZLLL(android.app.Activity, com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2, com.ss.android.ugc.aweme.im.service.model.MediaModel, android.database.Cursor, java.lang.String, java.lang.String, androidx.activity.result.ActivityResultLauncher, android.view.View):void");
    }
}
