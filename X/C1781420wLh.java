package X;

import Y.ACListenerS8S1400000_35;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import java.io.File;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0wLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781420wLh extends Fragment implements SceneInterface {
    public static final /* synthetic */ int h = 0;
    public Context c;
    public InterfaceC1781480wLn d;
    public Function1<? super Uri[], Unit> e;
    public String f;
    public boolean g;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/annie/business/web/FixedUploadFileFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FixedUploadFileFragment";
    }

    public final void vV(Uri[] uriArr) {
        Function1<? super Uri[], Unit> function1 = this.e;
        if (function1 != null) {
            function1.invoke(uriArr);
            this.e = null;
        }
        this.f = null;
        this.g = false;
    }

    public final void zV(Intent intent) {
        try {
            startActivityForResult(intent, 2048);
        } catch (ActivityNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.bu.web.fix12", "stacsaf1", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                C1422730n1A.LIZIZ(activity, R.string.__res_0x7f113a51);
            }
            this.g = true;
            vV(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (i == 1024) {
            if (grantResults.length != 0 && grantResults[0] == 0) {
                InterfaceC1781480wLn interfaceC1781480wLn = this.d;
                if (interfaceC1781480wLn != null) {
                    interfaceC1781480wLn.onPermissionGranted();
                    return;
                }
                return;
            }
            InterfaceC1781480wLn interfaceC1781480wLn2 = this.d;
            if (interfaceC1781480wLn2 == null) {
                return;
            }
            interfaceC1781480wLn2.onPermissionDenied();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r22, int r23, android.content.Intent r24) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1781420wLh.onActivityResult(int, int, android.content.Intent):void");
    }

    public final Intent uV(boolean z, boolean z2, boolean z3, boolean z4) {
        String str;
        boolean z5;
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        ArrayList arrayList = new ArrayList();
        if (z) {
            str = "image/*";
            arrayList.add("image/*");
        } else {
            str = "";
        }
        String str2 = "*/*";
        boolean z6 = true;
        if (z2) {
            if (str.length() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                str = "*/*";
            } else {
                str = "video/*";
            }
            arrayList.add("video/*");
        }
        if (z3) {
            if (str.length() != 0) {
                z6 = false;
            }
            if (z6) {
                str2 = "audio/*";
            }
            arrayList.add("audio/*");
            str = str2;
        }
        intent.setType(str);
        intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) arrayList.toArray(new String[0]));
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", z4);
        return intent;
    }

    public final boolean wV(Function1<? super Uri[], Unit> chooseFileCallback, String[] strArr, boolean z, boolean z2) {
        Uri uriFromFile;
        Intrinsics.checkNotNullParameter(chooseFileCallback, "chooseFileCallback");
        this.e = chooseFileCallback;
        if (strArr != null) {
            Context context = null;
            if (z) {
                for (String str : strArr) {
                    if (StringsKt__StringsJVMKt.startsWith$default(str, "image", false, 2, null)) {
                        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                        Context context2 = this.c;
                        if (context2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                            context2 = null;
                        }
                        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context2, Environment.DIRECTORY_DCIM);
                        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
                            Context context3 = this.c;
                            if (context3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                                context3 = null;
                            }
                            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context3), Environment.DIRECTORY_DCIM);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath());
                        String str2 = File.separator;
                        sb.append(str2);
                        sb.append("browser-photos");
                        File file = new File(StringBuilderCache.release(sb));
                        file.mkdirs();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(file.getAbsolutePath());
                        sb2.append(str2);
                        sb2.append(System.currentTimeMillis());
                        sb2.append(".jpg");
                        String strRelease = StringBuilderCache.release(sb2);
                        this.f = strRelease;
                        Context context4 = this.c;
                        if (context4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        } else {
                            context = context4;
                        }
                        File file2 = new File(strRelease);
                        if (context != null && Build.VERSION.SDK_INT >= 24 && context.getApplicationInfo().targetSdkVersion >= 24) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(context.getPackageName());
                            sb3.append(".fileprovider");
                            uriFromFile = FileProvider.getUriForFile(context, StringBuilderCache.release(sb3), file2);
                            Intrinsics.checkNotNullExpressionValue(uriFromFile, "{\n                FilePr…er\", file);\n            }");
                        } else {
                            uriFromFile = Uri.fromFile(file2);
                            Intrinsics.checkNotNullExpressionValue(uriFromFile, "{\n                Uri.fr…File(file);\n            }");
                        }
                        intent.putExtra("output", uriFromFile);
                        xV("android.permission.CAMERA", R.string.__res_0x7f113a57, intent, R.string.__res_0x7f113a53, uV(true, false, false, z2));
                        return true;
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default(str, UGCMonitor.TYPE_VIDEO, false, 2, null)) {
                        xV("android.permission.CAMERA", R.string.__res_0x7f113a58, new Intent("android.media.action.VIDEO_CAPTURE"), R.string.__res_0x7f113a54, uV(false, true, false, z2));
                        return true;
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default(str, "audio", false, 2, null)) {
                        xV("android.permission.RECORD_AUDIO", R.string.__res_0x7f113a56, new Intent("android.provider.MediaStore.RECORD_SOUND"), R.string.__res_0x7f113a52, uV(false, false, true, z2));
                        return true;
                    }
                }
            } else {
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                for (String str3 : strArr) {
                    if (StringsKt__StringsJVMKt.startsWith$default(str3, "image", false, 2, null)) {
                        z3 = true;
                    } else if (StringsKt__StringsJVMKt.startsWith$default(str3, UGCMonitor.TYPE_VIDEO, false, 2, null)) {
                        z4 = true;
                    } else if (StringsKt__StringsJVMKt.startsWith$default(str3, "audio", false, 2, null)) {
                        z5 = true;
                    }
                }
                if (z3 || z4 || z5) {
                    zV(uV(z3, z4, z5, z2));
                    return true;
                }
            }
        }
        zV(uV(true, true, true, z2));
        return true;
    }

    public final void xV(String str, int i, Intent intent, int i2, Intent intent2) {
        final FragmentActivity activity = getActivity();
        if (activity != null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle(R.string.__res_0x7f113a59);
            builder.setMessage(R.string.__res_0x7f113a55);
            ACListenerS8S1400000_35 aCListenerS8S1400000_35 = new ACListenerS8S1400000_35(this, intent2, activity, str, intent, 0);
            builder.setPositiveButton(i, aCListenerS8S1400000_35);
            builder.setNegativeButton(i2, aCListenerS8S1400000_35);
            builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0wLl
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    C1422730n1A.LIZIZ(activity, R.string.__res_0x7f113a50);
                    this.vV(null);
                }
            });
            if (GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(builder) != null) {
                return;
            }
        }
        vV(null);
    }
}
