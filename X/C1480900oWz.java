package X;

import O.O;
import Y.ACListenerS0S0121000_30;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Pair;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.core.utils.TTLiveFileProvider;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.event.ReleaseSensitivePermissionEvent;
import com.bytedance.android.live.effect.event.ReleaseStatus;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.IEntranceContext;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.PermissionGrantStatus;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_PICKED_EMOJI_PHOTO_MAX_SIZE;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.crop.CustomCoverCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomEmojiCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomPortraitCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomThemeCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomVipGiftCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomVipGiftNPCropFragment;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.ThemeShowArea;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oWz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480900oWz implements C0Q7I {
    public static int LJJIFFI;
    public static final TokenCert LJJII = TokenCert.with("bpea-imagepicker_reqeust_permission");
    public static SimpleDateFormat LJJIII = null;
    public final Activity LIZ;
    public final Resources LIZIZ;
    public final Fragment LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public String LJFF;
    public final InterfaceC1480980oX7 LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;
    public InterfaceC945220aaz LJIILIIL;
    public ProgressDialog LJIILJJIL;
    public Uri LJIILL;
    public final IEntranceContext LJIILLIIL;
    public long LJIIZILJ;
    public final Map<String, String> LJIIL = new HashMap();
    public String LJIJ = "";
    public String LJIJI = "";
    public int LJIJJ = 0;
    public int LJIJJLI = -1;
    public String LJIL = "";
    public int LJJ = 60;
    public final C315180CGz LJJI = new C315180CGz();

    public static String LIZ(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100020, exifInterface)) {
            return exifInterface.getAttribute("DateTime");
        }
        Object[] objArr = {"DateTime"};
        if (HeliosOptimize.shouldSkip(100020, exifInterface, objArr)) {
            return exifInterface.getAttribute("DateTime");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(1898651180);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100020, "android/media/ExifInterface", "getAttribute", exifInterface, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : exifInterface.getAttribute("DateTime");
    }

    public final void LIZIZ() {
        ProgressDialog progressDialog = this.LJIILJJIL;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    public final String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append("_");
        sb.append(this.LJFF);
        sb.append(this.LJIIJJI);
        return StringBuilderCache.release(sb);
    }

    public final void LJIILL() {
        RxBus.LIZJ().LIZ(new ReleaseSensitivePermissionEvent(ReleaseStatus.End));
        InterfaceC1480980oX7 interfaceC1480980oX7 = this.LJI;
        if (interfaceC1480980oX7 != null) {
            interfaceC1480980oX7.onCanceled();
        }
    }

    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJ);
        sb2.append("_");
        sb2.append(this.LJFF);
        sb.append(StringBuilderCache.release(sb2));
        sb.append(".jpeg");
        return StringBuilderCache.release(sb);
    }

    public final void LJIJI() {
        ((IRoomService) ServiceManager.getService(IRoomService.class)).savePermissionGrantStatus(PermissionGrantStatus.GRANT_DOING);
        this.LJFF = String.valueOf(System.currentTimeMillis());
        String[] stringArray = this.LIZIZ.getStringArray(R.array.__res_0x7f030068);
        AlertDialog.Builder builder = new AlertDialog.Builder(this.LIZ);
        builder.setItems(stringArray, new ACListenerS0S0121000_30(this, 0));
        builder.setCancelable(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShowX(builder);
    }

    public final void LJIJJ() {
        if (this.LJIILJJIL == null) {
            ProgressDialog progressDialog = new ProgressDialog(this.LIZ);
            this.LJIILJJIL = progressDialog;
            progressDialog.setMessage(this.LIZ.getString(R.string.__res_0x7f11a516));
            this.LJIILJJIL.setIndeterminate(true);
            this.LJIILJJIL.setCancelable(true);
        }
        if (!this.LJIILJJIL.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.LJIILJJIL);
        }
    }

    public final Pair<Uri, String> LIZLLL() throws IOException {
        String strLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append("/");
        sb.append(strLIZJ);
        String strRelease = StringBuilderCache.release(sb);
        File file = new File(strRelease);
        if (!file.exists()) {
            try {
                File file2 = new File(this.LIZLLL);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ut.ima3", "gcamtem1uri", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        Activity activity = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZ.getPackageName());
        sb2.append(".ttlive_provider");
        return new Pair<>(TTLiveFileProvider.getUri(activity, StringBuilderCache.release(sb2), file), strRelease);
    }

    public final Uri LJFF() throws IOException {
        String strLJ = LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        new StringBuilder();
        File file = new File(O.C(this.LIZLLL, "/", strLJ));
        if (!file.exists()) {
            try {
                File file2 = new File(this.LIZLLL);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ut.ima3", "guribna", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return Uri.fromFile(file);
    }

    public static String LJI(String str) {
        File file = new File(str);
        if (file.exists()) {
            try {
                String strLIZ = LIZ(new ExifInterface(str));
                if (!TextUtils.isEmpty(strLIZ)) {
                    if (LJJIII == null) {
                        LJJIII = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
                    }
                    return String.valueOf(LJJIII.parse(strLIZ).getTime());
                }
            } catch (IOException | ParseException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ut.ima3", "gimda", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return String.valueOf(file.lastModified());
        }
        return null;
    }

    public static boolean LJIIIIZZ(File file) {
        int i = 0;
        if (!file.exists()) {
            return false;
        }
        String strSubstring = file.getName().substring(file.getName().lastIndexOf(".") + 1);
        String[] strArrLJIILLIIL = new String[0];
        Boolean bool = Boolean.FALSE;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if ((iInteractService == null || iInteractService.getThemeManager(true) == null || (strArrLJIILLIIL = iInteractService.getThemeManager(true).LJIILLIIL()) != null) && strArrLJIILLIIL.length != 0) {
            int length = strArrLJIILLIIL.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (strArrLJIILLIIL[i].equals(strSubstring)) {
                    bool = Boolean.TRUE;
                    break;
                }
                i++;
            }
        }
        return bool.booleanValue();
    }

    public static boolean LJIIL(File file) {
        int i = 0;
        if (!file.exists()) {
            return false;
        }
        String strSubstring = file.getName().substring(file.getName().lastIndexOf(".") + 1);
        String[] strArrLJIIJJI = new String[0];
        Boolean bool = Boolean.FALSE;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if ((iInteractService == null || iInteractService.getThemeManager(true) == null || (strArrLJIIJJI = iInteractService.getThemeManager(true).LJIIJJI()) != null) && strArrLJIIJJI.length != 0) {
            int length = strArrLJIIJJI.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (strArrLJIIJJI[i].equals(strSubstring)) {
                    bool = Boolean.TRUE;
                    break;
                }
                i++;
            }
        }
        return bool.booleanValue();
    }

    public final boolean LJIIJJI(String str) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
                if (this.LJIIIZ <= options.outWidth && this.LJIIJ <= options.outHeight) {
                    if (new File(str).length() > 5242880) {
                        ToastUtil.centerToast(R.string.__res_0x7f11aa36);
                        fileInputStream.close();
                        return false;
                    }
                    fileInputStream.close();
                    return true;
                }
                ToastUtil.centerToast(R.string.__res_0x7f11aa37);
                fileInputStream.close();
                return false;
            } finally {
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.ima3", "isImageValidForCustomPanel", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("ImagePicker", O.C("isImageValidForCustomPanel throws exception: ", e.getMessage()));
            return true;
        }
    }

    public final void LJJ(String originalUrl) {
        this.LJIIZILJ = System.currentTimeMillis();
        if (this.LIZ instanceof FragmentActivity) {
            int iIntValue = this.LJJ;
            if (iIntValue <= 0) {
                iIntValue = C1408160mdf.LIZ.getValue().intValue();
            }
            FragmentActivity fragmentActivity = (FragmentActivity) this.LIZ;
            C1481030oXC c1481030oXC = CustomVipGiftCropFragment.Companion;
            FragmentManager fragmentManager = fragmentActivity.getSupportFragmentManager();
            int iLIZIZ = (int) C1621630sBy.LIZIZ(16.0f);
            String requestPage = this.LJIJ;
            InterfaceC2295071Eli interfaceC2295071Eli = new InterfaceC2295071Eli() { // from class: X.0oX4
                @Override // X.InterfaceC2295071Eli
                public final void LIZIZ(String filePath, ThemeShowArea themeShowArea, C1481060oXF c1481060oXF) {
                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                }

                @Override // X.InterfaceC2295071Eli
                public final /* synthetic */ void LJ(Drawable drawable, String str) {
                    C1480990oX8.LIZIZ(drawable, str);
                }

                @Override // X.InterfaceC2295071Eli
                public final /* synthetic */ void LJFF(String str, String str2, String str3) {
                    C1480990oX8.LIZ(str, str2, str3);
                }

                @Override // X.InterfaceC2295071Eli
                public final void LIZ(boolean z) {
                    this.LIZ.LJIILL();
                    ALogger.i("ImagePicker", "startCropImageFragment: onPickCanceled");
                }

                @Override // X.InterfaceC2295071Eli
                public final void LIZJ(Throwable th) {
                    this.LIZ.LJIILL();
                    ALogger.e("ImagePicker", "onCropError: ", th);
                }

                @Override // X.InterfaceC2295071Eli
                public final void LIZLLL(File file, C0QAJ c0qaj, int i) {
                    InterfaceC1480980oX7 interfaceC1480980oX7;
                    if (file.exists() && (interfaceC1480980oX7 = this.LIZ.LJI) != null) {
                        interfaceC1480980oX7.onCustomEmojiPicked(file.getAbsolutePath(), i);
                        ALogger.i("ImagePicker", "startCropImageFragment: onPicked");
                    }
                }
            };
            c1481030oXC.getClass();
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
            Intrinsics.checkNotNullParameter(requestPage, "requestPage");
            CustomVipGiftCropFragment customVipGiftCropFragment = new CustomVipGiftCropFragment();
            Bundle bundle = new Bundle();
            bundle.putString("originalUrl", originalUrl);
            bundle.putFloat("rectRatio", this.LJIIIIZZ / this.LJII);
            bundle.putInt("rectMargin", iLIZIZ);
            bundle.putInt("max_file_size_kb", iIntValue);
            bundle.putString("requestPage", requestPage);
            customVipGiftCropFragment.setArguments(bundle);
            customVipGiftCropFragment.setMCropCallback(interfaceC2295071Eli);
            customVipGiftCropFragment.show(fragmentManager, "CustomVipGiftCropFragment");
        }
    }

    public final void LJJI(String str) {
        this.LJIIZILJ = System.currentTimeMillis();
        if (this.LIZ instanceof FragmentActivity) {
            int iIntValue = this.LJJ;
            if (iIntValue <= 0) {
                iIntValue = C1408160mdf.LIZ.getValue().intValue();
            }
            FragmentActivity fragmentActivity = (FragmentActivity) this.LIZ;
            C1481050oXE c1481050oXE = CustomVipGiftNPCropFragment.Companion;
            FragmentManager fragmentManager = fragmentActivity.getSupportFragmentManager();
            int iLIZIZ = (int) C1621630sBy.LIZIZ(16.0f);
            String requestPage = this.LJIJ;
            InterfaceC2295071Eli interfaceC2295071Eli = new InterfaceC2295071Eli() { // from class: X.0oX5
                @Override // X.InterfaceC2295071Eli
                public final void LIZIZ(String filePath, ThemeShowArea themeShowArea, C1481060oXF c1481060oXF) {
                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                }

                @Override // X.InterfaceC2295071Eli
                public final /* synthetic */ void LJ(Drawable drawable, String str2) {
                    C1480990oX8.LIZIZ(drawable, str2);
                }

                @Override // X.InterfaceC2295071Eli
                public final /* synthetic */ void LJFF(String str2, String str3, String str4) {
                    C1480990oX8.LIZ(str2, str3, str4);
                }

                @Override // X.InterfaceC2295071Eli
                public final void LIZ(boolean z) {
                    this.LIZ.LJIILL();
                    ALogger.i("ImagePicker", "startCropImageFragment: onPickCanceled");
                }

                @Override // X.InterfaceC2295071Eli
                public final void LIZJ(Throwable th) {
                    this.LIZ.LJIILL();
                    ALogger.e("ImagePicker", "onCropError: ", th);
                }

                @Override // X.InterfaceC2295071Eli
                public final void LIZLLL(File file, C0QAJ c0qaj, int i) {
                    InterfaceC1480980oX7 interfaceC1480980oX7;
                    if (file.exists() && (interfaceC1480980oX7 = this.LIZ.LJI) != null) {
                        interfaceC1480980oX7.onCustomEmojiPicked(file.getAbsolutePath(), i);
                        ALogger.i("ImagePicker", "startCropImageFragment: onPicked");
                    }
                }
            };
            c1481050oXE.getClass();
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(requestPage, "requestPage");
            CustomVipGiftNPCropFragment customVipGiftNPCropFragment = new CustomVipGiftNPCropFragment();
            Bundle bundle = new Bundle();
            bundle.putString("originalUri", str);
            bundle.putFloat("rectRatio", this.LJIIIIZZ / this.LJII);
            bundle.putInt("rectMargin", iLIZIZ);
            bundle.putInt("max_file_size_kb", iIntValue);
            bundle.putString("requestPage", requestPage);
            customVipGiftNPCropFragment.setArguments(bundle);
            customVipGiftNPCropFragment.setMCropCallback(interfaceC2295071Eli);
            customVipGiftNPCropFragment.show(fragmentManager, "CustomVipGiftNPCropFragment");
        }
    }

    public final void LJIIZILJ(int i) {
        String[] strArr;
        this.LJFF = String.valueOf(System.currentTimeMillis());
        this.LJJ = i;
        if (new SettingKey<Boolean>() { // from class: X.080g
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && ServiceManager.getService(IRoomService.class) != null) {
            ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).setIsOnNeedMuteAudioFullPage(true);
        }
        if (!C636120OqV.LIZ.getValue().booleanValue()) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 34) {
                strArr = new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED", "android.permission.READ_MEDIA_IMAGES"};
            } else if (i2 >= 33) {
                strArr = new String[]{"android.permission.READ_MEDIA_IMAGES"};
            } else {
                strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
            }
            C1480860oWv.LJIIL(this.LIZ, this.LIZJ, 40009, LJJII, strArr);
            return;
        }
        Activity activity = this.LIZ;
        Fragment fragment = this.LIZJ;
        TokenCert tokenCert = C1480860oWv.LIZ;
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction("android.intent.action.PICK");
        try {
            if (fragment != null) {
                fragment.startActivityForResult(intent, 40009);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 40009);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.app50", "startGalleryActivityForPhotoWithoutPermission", "java/lang/Exception", ProfileManager.VERSION);
            UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f119483);
        }
    }

    public final void LJIL(String originalUrl) {
        this.LJIIZILJ = System.currentTimeMillis();
        if (this.LIZ instanceof FragmentActivity) {
            ((IRoomService) ServiceManager.getService(IRoomService.class)).setIsOpenCropImagePage(true);
            FragmentActivity fragmentActivity = (FragmentActivity) this.LIZ;
            C1451800nm3 c1451800nm3 = CustomCoverCropFragment.Companion;
            FragmentManager fragmentManager = fragmentActivity.getSupportFragmentManager();
            float f = (this.LJIIIIZZ * 1.0f) / this.LJII;
            int i = this.LJIIIZ;
            int i2 = this.LJIIJ;
            String enterFrom = this.LJIL;
            InterfaceC2295071Eli interfaceC2295071Eli = new InterfaceC2295071Eli() { // from class: X.0oX1
                @Override // X.InterfaceC2295071Eli
                public final void LIZIZ(String filePath, ThemeShowArea themeShowArea, C1481060oXF c1481060oXF) {
                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                }

                @Override // X.InterfaceC2295071Eli
                public final /* synthetic */ void LJ(Drawable drawable, String str) {
                    C1480990oX8.LIZIZ(drawable, str);
                }

                @Override // X.InterfaceC2295071Eli
                public final /* synthetic */ void LJFF(String str, String str2, String str3) {
                    C1480990oX8.LIZ(str, str2, str3);
                }

                @Override // X.InterfaceC2295071Eli
                public final void LIZ(boolean z) {
                    if (z) {
                        C1480900oWz c1480900oWz = this.LIZ;
                        C1480860oWv.LJIIJJI(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40003, C1480900oWz.LJJII, null);
                    } else {
                        this.LIZ.LJIILL();
                    }
                }

                @Override // X.InterfaceC2295071Eli
                public final void LIZJ(Throwable th) {
                    RxBus.LIZJ().LIZ(new ReleaseSensitivePermissionEvent(ReleaseStatus.End));
                    ALogger.e("ImagePicker", "cropFragment callback error", th);
                }

                @Override // X.InterfaceC2295071Eli
                public final void LIZLLL(File file, C0QAJ c0qaj, int i3) {
                    String str;
                    if (this.LIZ.LJIILLIIL != null) {
                        HashMap map = new HashMap();
                        if (this.LIZ.LJIILLIIL.isPreviewScene()) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        map.put("is_live", str);
                        map.put(Scene.SCENE_SERVICE, "cover_cut");
                        map.put("live_type", this.LIZ.LJIILLIIL.getLiveType());
                        map.put("duration", String.valueOf(System.currentTimeMillis() - this.LIZ.LJIIZILJ));
                        C2359291HGy.LIZLLL().sendLog("livesdk_performance_anchor_bhv_monitor", map, new Object[0]);
                    }
                    if (file.exists()) {
                        C1480900oWz c1480900oWz = this.LIZ;
                        String absolutePath = file.getAbsolutePath();
                        C1480900oWz c1480900oWz2 = this.LIZ;
                        int i4 = c1480900oWz2.LJIIIZ;
                        int i5 = c1480900oWz2.LJIIJ;
                        c1480900oWz.getClass();
                        if (!C1480900oWz.LJIIIZ(i4, i5, ViewCompat.MEASURED_STATE_TOO_SMALL, absolutePath)) {
                            C1480900oWz c1480900oWz3 = this.LIZ;
                            C1480860oWv.LJIIJJI(c1480900oWz3.LIZ, c1480900oWz3.LIZJ, 40003, C1480900oWz.LJJII, null);
                        }
                        C1480900oWz c1480900oWz4 = this.LIZ;
                        String absolutePath2 = file.getAbsolutePath();
                        C1480900oWz c1480900oWz5 = this.LIZ;
                        c1480900oWz4.LJIILLIIL(absolutePath2, (String) ((HashMap) c1480900oWz5.LJIIL).remove(c1480900oWz5.LJFF), null, c0qaj);
                        ALogger.i("ImagePicker", "startCropImageFragment:onPicked");
                    }
                }
            };
            c1451800nm3.getClass();
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            C787180UnZ c787180UnZ = C787180UnZ.LIZ;
            if (!c787180UnZ.getValue().booleanValue()) {
                RxBus.LIZJ().LIZ(new ReleaseSensitivePermissionEvent(ReleaseStatus.Start));
            }
            CustomCoverCropFragment customCoverCropFragment = new CustomCoverCropFragment();
            Bundle bundle = new Bundle();
            bundle.putString("originalUrl", originalUrl);
            bundle.putBoolean("isOval", false);
            bundle.putFloat("rectRatio", f);
            bundle.putInt("rectMargin", 85);
            bundle.putInt("minImageWidth", i);
            bundle.putInt("minImageHeight", i2);
            bundle.putString("enterFrom", enterFrom);
            customCoverCropFragment.setArguments(bundle);
            customCoverCropFragment.setMCropCallback(interfaceC2295071Eli);
            customCoverCropFragment.show(fragmentManager, "CropFragment");
            if (c787180UnZ.getValue().booleanValue()) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CustomCoverCropFragment$Companion_gotoCrop");
                RunnableC1441460nVN runnableC1441460nVN = new Runnable() { // from class: X.0nVN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RxBus.LIZJ().LIZ(new ReleaseSensitivePermissionEvent(ReleaseStatus.Start));
                    }
                };
                Long value = C1144704Ta.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                transmitHandler.postDelayed(runnableC1441460nVN, value.longValue());
            }
            C1451800nm3.LIZ(1, enterFrom);
        }
    }

    public final void LJJIII(String originalUrl) {
        this.LJIIZILJ = System.currentTimeMillis();
        if (this.LIZ instanceof FragmentActivity) {
            ((IRoomService) ServiceManager.getService(IRoomService.class)).setIsOpenCropImagePage(true);
            FragmentActivity fragmentActivity = (FragmentActivity) this.LIZ;
            C1481020oXB c1481020oXB = CustomThemeCropFragment.Companion;
            FragmentManager fragmentManager = fragmentActivity.getSupportFragmentManager();
            int i = this.LJIIIZ;
            int i2 = this.LJIIJ;
            String enterFrom = this.LJIL;
            C1480930oX2 c1480930oX2 = new C1480930oX2(this);
            c1481020oXB.getClass();
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            CustomThemeCropFragment customThemeCropFragment = new CustomThemeCropFragment();
            Bundle bundle = new Bundle();
            bundle.putString("originalUrl", originalUrl);
            bundle.putBoolean("isOval", false);
            bundle.putFloat("rectRatio", (this.LJIIIIZZ * 1.0f) / this.LJII);
            bundle.putInt("rectMargin", 85);
            bundle.putInt("minImageWidth", i);
            bundle.putInt("minImageHeight", i2);
            bundle.putString("enterFrom", enterFrom);
            customThemeCropFragment.setArguments(bundle);
            customThemeCropFragment.setMCropCallback(c1480930oX2);
            customThemeCropFragment.show(fragmentManager, CustomThemeCropFragment.TAG);
        }
    }

    public final boolean LJIIJ(Uri uri, String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(BdFileSystem.LJIIIIZZ(C1621630sBy.LJI(), uri).getFileDescriptor());
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
            if (this.LJIIIZ <= options.outWidth && this.LJIIJ <= options.outHeight) {
                if (new File(str).length() > LIVE_PICKED_EMOJI_PHOTO_MAX_SIZE.INSTANCE.getValue().intValue() * 1024) {
                    ToastUtil.centerToast(R.string.__res_0x7f11aa36);
                    return false;
                }
                this.LJIJJ = 1;
                return true;
            }
            ToastUtil.centerToast(R.string.__res_0x7f11aa37);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.ima3", "isImageValidForCustomEmoji", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return true;
        }
    }

    public static boolean LJII(File file, Boolean bool) throws IllegalArgumentException {
        int i = 0;
        if (!file.exists()) {
            return false;
        }
        String strSubstring = file.getName().substring(file.getName().lastIndexOf(".") + 1);
        String[] strArrLJIILLIIL = new String[0];
        String[] strArrLJIIJJI = new String[0];
        Boolean bool2 = Boolean.FALSE;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && iInteractService.getThemeManager(true) != null) {
            strArrLJIILLIIL = iInteractService.getThemeManager(true).LJIILLIIL();
            strArrLJIIJJI = iInteractService.getThemeManager(true).LJIIJJI();
        }
        if (FileUtils.isVideo(file)) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(file.getPath());
            if (Integer.parseInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9)) > 30000) {
                ToastUtil.centerToast(R.string.__res_0x7f1194f7);
                return false;
            }
        }
        if (strArrLJIILLIIL != null && strArrLJIILLIIL.length != 0) {
            int length = strArrLJIILLIIL.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (strArrLJIILLIIL[i2].equals(strSubstring)) {
                    bool2 = Boolean.TRUE;
                    break;
                }
                i2++;
            }
        }
        if (strArrLJIIJJI != null && strArrLJIIJJI.length != 0 && bool.booleanValue()) {
            int length2 = strArrLJIIJJI.length;
            while (true) {
                if (i >= length2) {
                    break;
                }
                if (strArrLJIIJJI[i].equals(strSubstring)) {
                    bool2 = Boolean.TRUE;
                    break;
                }
                i++;
            }
        }
        if (!bool2.booleanValue()) {
            ToastUtil.centerToast(R.string.__res_0x7f1194f2);
        }
        return bool2.booleanValue();
    }

    public final void LJIJJLI(Uri uri, boolean z) {
        Uri uriLJFF;
        this.LJIIZILJ = System.currentTimeMillis();
        if (uri == null) {
            ALogger.e("ImagePicker", "startCropImageActivity:uri null");
            return;
        }
        Intent intent = new Intent("com.android.camera.action.CROP");
        if (!z) {
            try {
                String lastPathSegment = uri.getLastPathSegment();
                if (!StringUtils.isEmpty(lastPathSegment) && lastPathSegment.contains(Constants.COLON_SEPARATOR)) {
                    lastPathSegment = lastPathSegment.split(Constants.COLON_SEPARATOR)[1];
                }
                try {
                    uri = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, Long.parseLong(lastPathSegment));
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ut.ima3", "stcroimac", "java/lang/NumberFormatException", ProfileManager.VERSION);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ut.ima3", "stcroimac", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        intent.addFlags(1);
        intent.addFlags(2);
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", "true");
        intent.putExtra("scale", true);
        intent.putExtra("aspectX", this.LJII);
        intent.putExtra("aspectY", this.LJIIIIZZ);
        intent.putExtra("return-data", false);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("noFaceDetection", true);
        intent.putExtra("scaleUpIfNeeded", true);
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (iHostApp != null && iHostApp.shouldUseScopedStorage()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(MiPushMessage.KEY_TITLE, "avatar_crop.jpeg");
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            uriLJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(this.LIZ.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            this.LJIILL = uriLJFF;
        } else {
            uriLJFF = LJFF();
        }
        if (uriLJFF != null) {
            intent.putExtra("output", uriLJFF);
        }
        try {
            ((IRoomService) ServiceManager.getService(IRoomService.class)).setIsOpenCropImagePage(true);
            Fragment fragment = this.LIZJ;
            if (fragment != null) {
                fragment.startActivityForResult(intent, 40002);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this.LIZ, intent, 40002);
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ut.ima3", "stcroimac", "java/lang/Exception", ProfileManager.VERSION);
            ToastUtil.centerToast(R.string.__res_0x7f11aa38);
        }
    }

    public final void LJIJ(int i, boolean z, boolean z2) {
        ((IRoomService) ServiceManager.getService(IRoomService.class)).savePermissionGrantStatus(PermissionGrantStatus.GRANT_DOING);
        this.LJFF = String.valueOf(System.currentTimeMillis());
        String[] stringArray = this.LIZIZ.getStringArray(R.array.__res_0x7f030068);
        AlertDialog.Builder builder = new AlertDialog.Builder(this.LIZ);
        builder.setItems(stringArray, new ACListenerS0S0121000_30(this, i, z, z2, 1));
        builder.setCancelable(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShowX(builder);
    }

    public final void LJJIFFI(Uri uri, int i, String originalUrl) {
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        DataCenter value;
        this.LJIIZILJ = System.currentTimeMillis();
        if (this.LIZ instanceof FragmentActivity) {
            ((IRoomService) ServiceManager.getService(IRoomService.class)).setIsOpenCropImagePage(true);
            FragmentActivity fragmentActivity = (FragmentActivity) this.LIZ;
            C1481000oX9 c1481000oX9 = CustomEmojiCropFragment.Companion;
            FragmentManager fragmentManager = fragmentActivity.getSupportFragmentManager();
            String originUri = uri.toString();
            int iLIZIZ = (int) C1621630sBy.LIZIZ(16.0f);
            String requestPage = this.LJIJ;
            InterfaceC2295071Eli interfaceC2295071Eli = new InterfaceC2295071Eli() { // from class: X.0oX6
                @Override // X.InterfaceC2295071Eli
                public final void LIZIZ(String filePath, ThemeShowArea themeShowArea, C1481060oXF c1481060oXF) {
                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                }

                @Override // X.InterfaceC2295071Eli
                public final /* synthetic */ void LJ(Drawable drawable, String str) {
                    C1480990oX8.LIZIZ(drawable, str);
                }

                @Override // X.InterfaceC2295071Eli
                public final /* synthetic */ void LJFF(String str, String str2, String str3) {
                    C1480990oX8.LIZ(str, str2, str3);
                }

                @Override // X.InterfaceC2295071Eli
                public final void LIZ(boolean z) {
                    this.LIZ.LJIILL();
                    ALogger.i("ImagePicker", "startCropImageFragment: onPickCanceled");
                }

                @Override // X.InterfaceC2295071Eli
                public final void LIZJ(Throwable th) {
                    this.LIZ.LJIILL();
                    ALogger.e("ImagePicker", "onCropError: ", th);
                }

                @Override // X.InterfaceC2295071Eli
                public final void LIZLLL(File file, C0QAJ c0qaj, int i2) {
                    InterfaceC1480980oX7 interfaceC1480980oX7;
                    if (file.exists() && (interfaceC1480980oX7 = this.LIZ.LJI) != null) {
                        interfaceC1480980oX7.onCustomEmojiPicked(file.getAbsolutePath(), i2);
                        ALogger.i("ImagePicker", "startCropImageFragment: onPicked");
                    }
                }
            };
            c1481000oX9.getClass();
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
            Intrinsics.checkNotNullParameter(originUri, "originUri");
            Intrinsics.checkNotNullParameter(requestPage, "requestPage");
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1()) != null && (value = interfaceC1162704ZyYl1.getValue()) != null) {
                value.lambda$put$1("cmd_video_talkroom_sensitive_permission_release", new ReleaseSensitivePermissionEvent(ReleaseStatus.Start));
            }
            RxBus.LIZJ().LIZ(new ReleaseSensitivePermissionEvent(ReleaseStatus.Start));
            CustomEmojiCropFragment customEmojiCropFragment = new CustomEmojiCropFragment();
            Bundle bundle = new Bundle();
            bundle.putString("originalUrl", originalUrl);
            bundle.putString("originalUri", originUri);
            bundle.putInt("rectRatioType", i);
            bundle.putInt("rectMargin", iLIZIZ);
            bundle.putString("requestPage", requestPage);
            customEmojiCropFragment.setArguments(bundle);
            customEmojiCropFragment.setMCropCallback(interfaceC2295071Eli);
            customEmojiCropFragment.show(fragmentManager, "CustomEmojiCropFragment");
            C2359291HGy.LIZLLL().sendLog("livesdk_livevip_anchor_emoji_edit_page_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", requestPage)), Room.class);
        }
    }

    public final void LJJII(int i, String originalUrl, String str) {
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        DataCenter value;
        this.LJIIZILJ = System.currentTimeMillis();
        if (this.LIZ instanceof FragmentActivity) {
            ((IRoomService) ServiceManager.getService(IRoomService.class)).setIsOpenCropImagePage(true);
            FragmentActivity fragmentActivity = (FragmentActivity) this.LIZ;
            C1481010oXA c1481010oXA = CustomPortraitCropFragment.Companion;
            FragmentManager fragmentManager = fragmentActivity.getSupportFragmentManager();
            int iLIZIZ = (int) C1621630sBy.LIZIZ(16.0f);
            String requestPage = this.LJIJ;
            String coverStatus = this.LJIJI;
            InterfaceC2295071Eli interfaceC2295071Eli = new InterfaceC2295071Eli() { // from class: X.0oX3
                @Override // X.InterfaceC2295071Eli
                public final void LIZIZ(String filePath, ThemeShowArea themeShowArea, C1481060oXF c1481060oXF) {
                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                }

                @Override // X.InterfaceC2295071Eli
                public final void LIZLLL(File file, C0QAJ c0qaj, int i2) {
                    Intrinsics.checkNotNullParameter(file, "file");
                }

                @Override // X.InterfaceC2295071Eli
                public final void LIZ(boolean z) {
                    this.LIZ.LJIILL();
                }

                @Override // X.InterfaceC2295071Eli
                public final void LIZJ(Throwable th) {
                    C1480900oWz c1480900oWz = this.LIZ;
                    String message = th.getMessage();
                    c1480900oWz.getClass();
                    RxBus.LIZJ().LIZ(new ReleaseSensitivePermissionEvent(ReleaseStatus.End));
                    InterfaceC1480980oX7 interfaceC1480980oX7 = c1480900oWz.LJI;
                    if (interfaceC1480980oX7 != null) {
                        interfaceC1480980oX7.onError(message);
                    }
                    ALogger.e("ImagePicker", "onCropError: ", th);
                }

                @Override // X.InterfaceC2295071Eli
                public final void LJ(Drawable drawable, String str2) {
                    InterfaceC1480980oX7 interfaceC1480980oX7 = this.LIZ.LJI;
                    if (interfaceC1480980oX7 != null) {
                        interfaceC1480980oX7.onVipEmojiTemplatePicked(drawable, str2);
                    }
                }

                @Override // X.InterfaceC2295071Eli
                public final void LJFF(String str2, String str3, String str4) {
                    InterfaceC1480980oX7 interfaceC1480980oX7 = this.LIZ.LJI;
                    if (interfaceC1480980oX7 != null) {
                        interfaceC1480980oX7.onCustomPanelPicked(str2, str3, str4);
                    }
                }
            };
            c1481010oXA.getClass();
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
            Intrinsics.checkNotNullParameter(requestPage, "requestPage");
            Intrinsics.checkNotNullParameter(coverStatus, "coverStatus");
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1()) != null && (value = interfaceC1162704ZyYl1.getValue()) != null) {
                value.lambda$put$1("cmd_video_talkroom_sensitive_permission_release", new ReleaseSensitivePermissionEvent(ReleaseStatus.Start));
            }
            RxBus.LIZJ().LIZ(new ReleaseSensitivePermissionEvent(ReleaseStatus.Start));
            CustomPortraitCropFragment customPortraitCropFragment = new CustomPortraitCropFragment();
            Bundle bundle = new Bundle();
            bundle.putString("originalUrl", originalUrl);
            bundle.putInt("rectMargin", iLIZIZ);
            bundle.putString("requestPage", requestPage);
            bundle.putString("coverStatus", coverStatus);
            bundle.putInt("portraitType", i);
            bundle.putString("originalUri", str);
            customPortraitCropFragment.setArguments(bundle);
            customPortraitCropFragment.setMCropCallback(interfaceC2295071Eli);
            customPortraitCropFragment.show(fragmentManager, "CustomPanelCropFragment");
            if (i == 0) {
                C2359291HGy.LIZLLL().sendLog("livesdk_livevip_cover_set_page_upload_edit_show", MapsKt__MapsKt.mapOf(TuplesKt.to("request_page", requestPage), TuplesKt.to("cover_status", coverStatus)), Room.class);
                return;
            }
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_page", requestPage));
            ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(ILiveRoomService.class);
            if (iLiveRoomService == null || !iLiveRoomService.inLivingRoom()) {
                String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
                Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
                mapMutableMapOf.put("anchor_id", currentUserIdStr);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_livevip_sample_emoji_photo_edit_page_show", mapMutableMapOf, Room.class);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:(2:232|52)|(6:234|53|218|54|(2:55|(1:57)(1:220))|58)|228|76) */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01a7, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.li.ut.ima3", "oacres", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0320 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0191 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x019b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x018a A[EXC_TOP_SPLITTER, PHI: r9
      0x018a: PHI (r9v5 java.io.FileOutputStream) = (r9v4 java.io.FileOutputStream), (r9v8 java.io.FileOutputStream), (r9v8 java.io.FileOutputStream) binds: [B:75:0x0188, B:60:0x016a, B:58:0x0165] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0180 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILIIL(int r13, int r14, android.content.Intent r15) {
        /*
            Method dump skipped, instructions count: 1046
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1480900oWz.LJIILIIL(int, int, android.content.Intent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:202:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05dd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x056f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0579 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:315:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILJJIL(int r25, int r26, android.content.Intent r27) {
        /*
            Method dump skipped, instructions count: 1954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1480900oWz.LJIILJJIL(int, int, android.content.Intent):boolean");
    }

    public final void LJIILLIIL(String str, String str2, ThemeShowArea themeShowArea, C0QAJ c0qaj) {
        InterfaceC1480980oX7 interfaceC1480980oX7 = this.LJI;
        if (interfaceC1480980oX7 != null) {
            interfaceC1480980oX7.onPicked(str, str2, themeShowArea, c0qaj, this.LJIJJLI);
        }
    }

    public static boolean LJIIIZ(int i, int i2, int i3, String str) throws Throwable {
        FileInputStream fileInputStream;
        BitmapFactory.Options options;
        int i4;
        int i5;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(str);
                } catch (FileNotFoundException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                }
                throw th;
            }
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ut.ima3", "isimsival", "java/io/IOException", ProfileManager.VERSION);
        }
        try {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
            i4 = options.outWidth;
        } catch (FileNotFoundException e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.ima3", "isimsival", "java/io/FileNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            ALogger.e("ImagePicker", String.format(Locale.US, "Cover Size Check failed cause: Exception:", e));
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            LJJIFFI = 0;
            return true;
        } catch (Throwable th2) {
            th = th2;
            try {
                fileInputStream.close();
                throw th;
            } catch (IOException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.a.li.ut.ima3", "isimsival", "java/io/IOException", ProfileManager.VERSION);
                throw th;
            }
        }
        if (i <= i4 && i2 <= (i5 = options.outHeight)) {
            if (i4 * i5 > i3) {
                ToastUtil.centerToast(R.string.__res_0x7f11aa3a);
                ALogger.w("ImagePicker", String.format(Locale.US, "Cover Size Check failed cause: too large: MAX_IMAGE_SIZE = %d ,out = %d", Integer.valueOf(i3), Integer.valueOf(options.outWidth * options.outHeight)));
                try {
                    fileInputStream.close();
                    return false;
                } catch (IOException e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.a.li.ut.ima3", "isimsival", "java/io/IOException", ProfileManager.VERSION);
                    return false;
                }
            }
            fileInputStream.close();
            LJJIFFI = 0;
            return true;
        }
        LJJIFFI++;
        ToastUtil.centerToast(R.string.__res_0x7f11aa3b);
        ALogger.w("ImagePicker", String.format(Locale.US, "Cover Size Check failed cause: too small --- minWidth = %d,minHeight = %d,outWidth = %d,outHeight = %d,cropSizeSmallFailCount = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight), Integer.valueOf(LJJIFFI)));
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIIL(jSONObject, "minWidth", i);
        BaseMonitor.LJIIL(jSONObject, "minHeight", i2);
        BaseMonitor.LJIIL(jSONObject, "outWidth", options.outWidth);
        BaseMonitor.LJIIL(jSONObject, "outHeight", options.outHeight);
        C936910aNa.LJIIIIZZ("ttlive_upload_cover_small_toast", 0, jSONObject);
        try {
            fileInputStream.close();
            return false;
        } catch (IOException e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.li.ut.ima3", "isimsival", "java/io/IOException", ProfileManager.VERSION);
            return false;
        }
    }

    public C1480900oWz(Activity activity, Fragment fragment, String str, int i, int i2, int i3, int i4, InterfaceC1480980oX7 interfaceC1480980oX7, IEntranceContext iEntranceContext, String str2) {
        this.LIZ = activity;
        this.LIZJ = fragment;
        this.LJI = interfaceC1480980oX7;
        this.LJII = i;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = i3;
        this.LJIIJ = i4;
        this.LJIILLIIL = iEntranceContext;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".data");
        this.LJ = StringBuilderCache.release(sb);
        if (activity == null && fragment != null) {
            this.LIZ = fragment.getActivity();
        }
        this.LIZLLL = C1480860oWv.LJII(this.LIZ, "head").getAbsolutePath();
        this.LIZIZ = this.LIZ.getResources();
        if (str2 == null) {
            this.LJIIJJI = "";
        } else {
            this.LJIIJJI = str2;
        }
    }
}
