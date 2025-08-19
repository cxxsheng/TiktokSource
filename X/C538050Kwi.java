package X;

import Y.ACListenerS253S0200000_20;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Environment;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Kwi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538050Kwi {
    public static final TokenCert LIZ = TokenCert.Companion.with("bpea-gmcp_save_album");

    public static void LIZ(final Context context, final File file, final String str, final String str2, final Function1 function1) throws Throwable {
        Throwable th = null;
        if (!C197308121n.LIZJ(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            C0WW6 c0ww6 = new C0WW6() { // from class: X.0WmA
                public final String LIZ = "开启存储权限";
                public final String LIZIZ = "你还没有开启存储权限，开启后即可保存图片";
                public final String LIZJ = "继续";
                public final String LIZLLL = "以后再说";

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0, types: [T, android.app.Dialog] */
                @Override // X.C0WW6
                public final void LIZ(Activity activity, final C0WVT c0wvt, String[] strArr) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    ?? LJIIJJI = HostProxy.getHostService().getHostBusiness().LJIIJJI(activity, this.LIZ, this.LIZIZ, this.LIZJ, new ACListenerS253S0200000_20(c0wvt, objectRef, 1), this.LIZLLL, new ACListenerS253S0200000_20(c0wvt, objectRef, 2));
                    objectRef.element = LJIIJJI;
                    if (LJIIJJI != 0) {
                        LJIIJJI.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0Wm9
                            @Override // android.content.DialogInterface.OnCancelListener
                            public final void onCancel(DialogInterface dialogInterface) {
                                C0WVT c0wvt2 = c0wvt;
                                if (c0wvt2 != null) {
                                    c0wvt2.cancel();
                                }
                                C1EWE.LIZIZ(4, "PermissionDialog", "listen click cancel");
                            }
                        });
                    }
                    Dialog dialog = (Dialog) objectRef.element;
                    if (dialog != null) {
                        dialog.setCancelable(true);
                    }
                    Dialog dialog2 = (Dialog) objectRef.element;
                    if (dialog2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog2);
                    }
                }
            };
            if (!(context instanceof Activity)) {
                function1.invoke(null);
            }
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            TokenCert tokenCert = C828650WVw.LIZ;
            C19717611yV c19717611yV = new C19717611yV((Activity) context);
            c19717611yV.LIZJ = c0ww6;
            c19717611yV.LIZ(new InterfaceC2273531Ds4() { // from class: X.0Kwh
                @Override // X.InterfaceC2273531Ds4
                public final void LIZ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    function1.invoke(null);
                }

                @Override // X.InterfaceC2273531Ds4
                public final void LIZJ(String... permissions) throws Throwable {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    TokenCert tokenCert2 = C538050Kwi.LIZ;
                    C538050Kwi.LIZ(context, file, str, str2, function1);
                }
            }, LIZ, "android.permission.WRITE_EXTERNAL_STORAGE");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Environment.DIRECTORY_PICTURES);
        sb.append('/');
        sb.append(str);
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(StringBuilderCache.release(sb));
        if (!externalStoragePublicDirectory.exists()) {
            externalStoragePublicDirectory.mkdirs();
        }
        File file2 = new File(externalStoragePublicDirectory, str2);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                ByteStreamsKt.copyTo$default(fileInputStream, fileOutputStream, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(fileInputStream, null);
                String[] strArr = {file2.getAbsolutePath()};
                String[] strArr2 = {"image/png"};
                MediaScannerConnection.OnScanCompletedListener onScanCompletedListener = new MediaScannerConnection.OnScanCompletedListener() { // from class: X.0Kgb
                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                    public final void onScanCompleted(String str3, Uri uri) {
                        String string;
                        Function1<String, Unit> function12 = function1;
                        if (uri != null) {
                            string = uri.toString();
                        } else {
                            string = null;
                        }
                        function12.invoke(string);
                    }
                };
                if (!HeliosOptimize.shouldSkip(104400, MediaScannerConnection.class)) {
                    Object[] objArr = {context, strArr, strArr2, onScanCompletedListener};
                    if (!HeliosOptimize.shouldSkip(104400, MediaScannerConnection.class, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Context;[Ljava/lang/String;[Ljava/lang/String;Landroid/media/MediaScannerConnection$OnScanCompletedListener;)V");
                        extraInfo.setHashTokenValue(180192138);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(104400, "android/media/MediaScannerConnection", "scanFile", MediaScannerConnection.class, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                }
                MediaScannerConnection.scanFile(context, strArr, strArr2, onScanCompletedListener);
            } finally {
                th = th;
            }
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.a.g.com.ut.ImageSaveUtils", "saveImageToMediaByCacheLegacy", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(fileInputStream, th);
                throw th;
            }
        }
    }
}
