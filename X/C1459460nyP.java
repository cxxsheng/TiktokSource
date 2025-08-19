package X;

import O.O;
import android.app.Activity;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingDialog$jumpToGallery$1;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459460nyP {
    public final Activity LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final InterfaceC1471410oHg LIZLLL;
    public final int LJ;
    public final int LJFF;
    public Uri LJI;

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append("_");
        sb.append((String) null);
        return StringBuilderCache.release(sb);
    }

    public final Uri LIZJ() throws IOException {
        String strLIZIZ = LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        new StringBuilder();
        File file = new File(O.C(this.LIZIZ, "/", strLIZIZ));
        if (!file.exists()) {
            try {
                File file2 = new File(this.LIZIZ);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.ba.ut.ima3", "guribna", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return Uri.fromFile(file);
    }

    public final Uri LIZ() throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZJ);
        sb2.append("_");
        sb2.append((String) null);
        sb.append(StringBuilderCache.release(sb2));
        sb.append(".jpeg");
        File file = new File(this.LIZIZ + "/" + StringBuilderCache.release(sb));
        if (!file.exists()) {
            try {
                File file2 = new File(this.LIZIZ);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.ba.ut.ima3", "gcamtem1uri", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        Activity context = this.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 24 && context.getApplicationInfo().targetSdkVersion >= 24) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(context.getPackageName());
            sb3.append(".fileprovider");
            Uri uriForFile = FileProvider.getUriForFile(context, StringBuilderCache.release(sb3), file);
            Intrinsics.checkNotNull(uriForFile);
            return uriForFile;
        }
        Uri uriFromFile = Uri.fromFile(file);
        Intrinsics.checkNotNull(uriFromFile);
        return uriFromFile;
    }

    public final void LIZLLL(Uri uri, boolean z) {
        Uri uriLIZJ;
        System.currentTimeMillis();
        if (uri == null) {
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.ba.ut.ima3", "stcroimac", "java/lang/NumberFormatException", ProfileManager.VERSION);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.o.im.ba.ut.ima3", "stcroimac", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", "true");
        intent.putExtra("scale", true);
        intent.putExtra("aspectX", this.LJ);
        intent.putExtra("aspectY", this.LJFF);
        intent.putExtra("return-data", false);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("noFaceDetection", true);
        intent.putExtra("scaleUpIfNeeded", true);
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (iHostApp != null && iHostApp.shouldUseScopedStorage()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(MiPushMessage.KEY_TITLE, "avatar_crop.jpeg");
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            uriLIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(this.LIZ.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            this.LJI = uriLIZJ;
        } else {
            uriLIZJ = LIZJ();
        }
        if (uriLIZJ != null) {
            intent.putExtra("output", uriLIZJ);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this.LIZ, intent, 40002);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.o.im.ba.ut.ima3", "stcroimac", "java/lang/Exception", ProfileManager.VERSION);
            ToastUtil.centerToast(R.string.__res_0x7f11a86b);
        }
    }

    public C1459460nyP(Activity activity, int i, int i2, ExplainCardSettingDialog$jumpToGallery$1 explainCardSettingDialog$jumpToGallery$1) {
        this.LIZ = activity;
        this.LIZLLL = explainCardSettingDialog$jumpToGallery$1;
        this.LJ = i;
        this.LJFF = i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("miniapp_panel_cover");
        sb.append(".data");
        this.LIZJ = StringBuilderCache.release(sb);
        this.LIZIZ = C0HL9.LIZ(activity).getAbsolutePath();
        activity.getResources();
    }
}
