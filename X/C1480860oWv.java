package X;

import O.O;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.TTLiveFileProvider;
import com.bytedance.android.livesdk.config.LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;

/* renamed from: X.0oWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480860oWv {
    public static final TokenCert LIZ = TokenCert.with("bpea-apputil_request_permission");

    public static int LIZ(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        Object[] objArr = {"Orientation", 1};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(-405851179);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt("Orientation", 1);
    }

    public static int LIZIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1991520716);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static int LJ(Bitmap bitmap) {
        try {
            if (Build.VERSION.SDK_INT < 24) {
                return 0;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            int iLIZ = LIZ(new ExifInterface(new ByteArrayInputStream(byteArrayOutputStream.toByteArray())));
            if (iLIZ != 3) {
                if (iLIZ != 6) {
                    if (iLIZ != 8) {
                        return 0;
                    }
                    return 270;
                }
                return 90;
            }
            return 180;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.app50", "getBitmapRotation", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public static File LJFF(Context context, boolean z) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        if (!z || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context)) == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
    }

    public static File LJII(Context context, String str) {
        File fileLJFF = LJFF(context, true);
        File file = new File(fileLJFF, str);
        if (!file.exists() && !file.mkdir()) {
            return fileLJFF;
        }
        return file;
    }

    public static void LJIILJJIL(Activity activity, Fragment fragment) {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction("android.intent.action.OPEN_DOCUMENT");
        try {
            if (fragment != null) {
                fragment.startActivityForResult(intent, 40003);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 40003);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.app50", "startGalleryActivityWithoutPermission", "java/lang/Exception", ProfileManager.VERSION);
            UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f119483);
        }
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0053: MOVE (r7 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:33882195), block:B:22:0x0053 */
    public static Uri LIZJ(Context context, String str) throws Throwable {
        Cursor cursor;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        Cursor cursor2 = null;
        try {
            if (StringUtils.isEmpty(str)) {
                return null;
            }
            try {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, "_data= ?", new String[]{str}, null);
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, Long.parseLong(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(0)));
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        return uriWithAppendedId;
                    }
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.app50", "con1patturi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    }
                    return null;
                }
            } catch (Exception e2) {
                e = e2;
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
            } catch (Throwable th) {
                th = th;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            return null;
        } catch (Throwable th2) {
            th = th2;
            cursor2 = cursor;
        }
    }

    public static C1480870oWw LJI(Context context, Uri uri) {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        C1480870oWw c1480870oWw = new C1480870oWw();
        c1480870oWw.LIZ = uri;
        String scheme = uri.getScheme();
        scheme.getClass();
        if (!scheme.equals("file")) {
            if (!scheme.equals(MiPushMessage.KEY_CONTENT)) {
                return c1480870oWw;
            }
            try {
                Uri uri2 = Uri.parse(uri.toString());
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver != null && (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, uri2, null, null, null, null)) != null && cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                    String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LIZIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_display_name"));
                    long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(LIZIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_size"));
                    c1480870oWw.LIZIZ = string;
                    c1480870oWw.LIZJ = Long.valueOf(j);
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                }
                return c1480870oWw;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.app50", "getFileInfo", "java/lang/Exception", ProfileManager.VERSION);
                return new C1480870oWw();
            }
        }
        if (!C1020003s3.LIZIZ(uri.getPath())) {
            File file = new File(uri.getPath());
            if (file.exists()) {
                c1480870oWw.LIZJ = Long.valueOf(file.length());
                c1480870oWw.LIZIZ = file.getName();
            }
        }
        return c1480870oWw;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013a A[Catch: Exception -> 0x013e, TRY_ENTER, TRY_LEAVE, TryCatch #12 {Exception -> 0x013e, blocks: (B:76:0x011f, B:91:0x013a), top: B:144:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(android.content.Context r19, android.net.Uri r20) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1480860oWv.LIZLLL(android.content.Context, android.net.Uri):java.lang.String");
    }

    public static void LJIILIIL(Activity activity, Fragment fragment, C315180CGz c315180CGz) {
        if (c315180CGz != null) {
            c315180CGz.LIZ();
        }
        if (!"mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
            UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f119484);
            return;
        }
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction("android.intent.action.GET_CONTENT");
        try {
            if (fragment != null) {
                fragment.startActivityForResult(intent, 40003);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 40003);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.app50", "startGalleryActivityPreview", "java/lang/Exception", ProfileManager.VERSION);
            UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f119483);
        }
    }

    public static void LJIILL(Activity activity, Fragment fragment, int i, TokenCert tokenCert, C315180CGz c315180CGz) {
        LJIILLIIL(activity, fragment, i, false, false, tokenCert, c315180CGz);
    }

    public static void LJIIL(final Activity activity, final Fragment fragment, final int i, TokenCert tokenCert, String[] strArr) {
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        C21244117y8 c21244117y8 = new C21244117y8(activity);
        c21244117y8.LIZLLL = new RunnableC1480880oWx();
        c21244117y8.LJ = new RunnableC1480880oWx();
        c21244117y8.LIZIZ(new InterfaceC1774330wAG() { // from class: X.0nyJ
            public final /* synthetic */ InterfaceC1459390nyI LIZIZ = null;

            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... strArr2) {
                InterfaceC1459390nyI interfaceC1459390nyI = this.LIZIZ;
                if (interfaceC1459390nyI != null) {
                    interfaceC1459390nyI.LIZ();
                }
                TokenCert tokenCert2 = C1480860oWv.LIZ;
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... strArr2) {
                if (!"mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
                    UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f119484);
                    InterfaceC1459390nyI interfaceC1459390nyI = this.LIZIZ;
                    if (interfaceC1459390nyI != null) {
                        interfaceC1459390nyI.LIZ();
                        return;
                    }
                    return;
                }
                Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                try {
                    Fragment fragment2 = fragment;
                    if (fragment2 != null) {
                        fragment2.startActivityForResult(intent, i);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.AppUtil$2", "onPermissionGrant", "java/lang/Exception", ProfileManager.VERSION);
                    UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f119483);
                }
            }
        }, null, tokenCert, strArr);
    }

    public static void LJIIJJI(final Activity activity, final Fragment fragment, final int i, TokenCert tokenCert, final C315180CGz c315180CGz) {
        String str;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34 && activity.getApplicationInfo().targetSdkVersion >= 34) {
            str = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED";
        } else if (i2 >= 33 && activity.getApplicationInfo().targetSdkVersion >= 33) {
            str = "android.permission.READ_MEDIA_IMAGES";
        } else {
            str = "android.permission.WRITE_EXTERNAL_STORAGE";
        }
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        C21244117y8 c21244117y8 = new C21244117y8(activity);
        c21244117y8.LIZLLL = new RunnableC1480880oWx();
        c21244117y8.LJ = new RunnableC1480880oWx();
        c21244117y8.LIZIZ(new InterfaceC1774330wAG() { // from class: X.0nyK
            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... strArr) {
                TokenCert tokenCert2 = C1480860oWv.LIZ;
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... strArr) {
                InterfaceC1459390nyI interfaceC1459390nyI = c315180CGz;
                if (interfaceC1459390nyI != null) {
                    interfaceC1459390nyI.LIZ();
                }
                if (!"mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
                    UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f119484);
                    return;
                }
                Intent intent = new Intent();
                intent.setType("image/*");
                intent.setAction("android.intent.action.GET_CONTENT");
                try {
                    Fragment fragment2 = fragment;
                    if (fragment2 != null) {
                        fragment2.startActivityForResult(intent, i);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.AppUtil$1", "onPermissionGrant", "java/lang/Exception", ProfileManager.VERSION);
                    UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f119483);
                }
            }
        }, null, tokenCert, str);
    }

    public static void LJIIIIZZ(Activity activity, Fragment fragment, int i, boolean z, boolean z2, InterfaceC1459390nyI interfaceC1459390nyI) {
        String[] strArr;
        if (interfaceC1459390nyI != null) {
            ((C315180CGz) interfaceC1459390nyI).LIZ();
        }
        if (!"mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
            UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f119484);
            return;
        }
        Intent intent = new Intent();
        intent.setType("*/*");
        if (i == 40008) {
            strArr = new String[]{"image/*", "video/*"};
        } else {
            strArr = new String[]{"image/*"};
        }
        intent.putExtra("android.intent.extra.MIME_TYPES", strArr);
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", z);
        intent.putExtra("android.intent.extra.LOCAL_ONLY", z2);
        intent.setAction("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        try {
            if (fragment != null) {
                fragment.startActivityForResult(intent, i);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.app50", "onGalleryPermissionGrant", "java/lang/Exception", ProfileManager.VERSION);
            UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f119483);
        }
    }

    public static void LJIIIZ(final Activity activity, final Fragment fragment, final int i, final String str, final String str2, TokenCert tokenCert, final C315180CGz c315180CGz) {
        if (!"mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
            UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f119484);
            return;
        }
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        C21244117y8 c21244117y8 = new C21244117y8(activity);
        c21244117y8.LIZLLL = new RunnableC1480880oWx();
        c21244117y8.LJ = new RunnableC1480880oWx();
        c21244117y8.LIZIZ(new InterfaceC1774330wAG() { // from class: X.0nyG
            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... strArr) {
                TokenCert tokenCert2 = C1480860oWv.LIZ;
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... strArr) {
                InterfaceC1459390nyI interfaceC1459390nyI = c315180CGz;
                if (interfaceC1459390nyI != null) {
                    interfaceC1459390nyI.LIZ();
                }
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                File file = new File(str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, str2);
                Activity activity2 = activity;
                new StringBuilder();
                Uri uri = TTLiveFileProvider.getUri(activity2, O.C(activity.getPackageName(), ".ttlive_provider"), file2);
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.addFlags(1);
                    intent.addFlags(2);
                }
                intent.putExtra("output", uri);
                try {
                    Fragment fragment2 = fragment;
                    if (fragment2 != null) {
                        fragment2.startActivityForResult(intent, i);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.AppUtil$4", "onPermissionGrant", "java/lang/Exception", ProfileManager.VERSION);
                    UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f119482);
                }
            }
        }, null, tokenCert, "android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static void LJIIJ(final Activity activity, final Fragment fragment, final int i, final String str, final String str2, TokenCert tokenCert, final C315180CGz c315180CGz) {
        if (!"mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
            UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f119484);
            return;
        }
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        C21244117y8 c21244117y8 = new C21244117y8(activity);
        c21244117y8.LIZLLL = new RunnableC1480880oWx();
        c21244117y8.LJ = new RunnableC1480880oWx();
        c21244117y8.LIZIZ(new InterfaceC1774330wAG() { // from class: X.0nyH
            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... strArr) {
                TokenCert tokenCert2 = C1480860oWv.LIZ;
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... strArr) {
                InterfaceC1459390nyI interfaceC1459390nyI = c315180CGz;
                if (interfaceC1459390nyI != null) {
                    interfaceC1459390nyI.LIZ();
                }
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                File file = new File(str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, str2);
                Activity activity2 = activity;
                new StringBuilder();
                Uri uri = TTLiveFileProvider.getUri(activity2, O.C(activity.getPackageName(), ".ttlive_provider"), file2);
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.addFlags(1);
                    intent.addFlags(2);
                }
                intent.putExtra("output", uri);
                try {
                    Fragment fragment2 = fragment;
                    if (fragment2 != null) {
                        fragment2.startActivityForResult(intent, i);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.AppUtil$5", "onPermissionGrant", "java/lang/Exception", ProfileManager.VERSION);
                    UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f119482);
                }
            }
        }, null, tokenCert, "android.permission.CAMERA");
    }

    public static void LJIILLIIL(final Activity activity, final Fragment fragment, final int i, final boolean z, final boolean z2, final TokenCert tokenCert, final C315180CGz c315180CGz) {
        if (LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE.INSTANCE.getValue().booleanValue() && (i == 40006 || i == 40003)) {
            LJIIIIZZ(activity, fragment, i, z, z2, c315180CGz);
            return;
        }
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        C21244117y8 c21244117y8 = new C21244117y8(activity);
        c21244117y8.LIZLLL = new RunnableC1480880oWx();
        c21244117y8.LJ = new RunnableC1480880oWx();
        c21244117y8.LIZIZ(new InterfaceC1774330wAG() { // from class: X.0nyL
            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... strArr) {
                TokenCert tokenCert2 = C1480860oWv.LIZ;
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... strArr) {
                C1480860oWv.LJIIIIZZ(activity, fragment, i, z, z2, c315180CGz);
            }
        }, null, tokenCert, "android.permission.WRITE_EXTERNAL_STORAGE");
    }
}
