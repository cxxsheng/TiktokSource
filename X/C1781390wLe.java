package X;

import Y.ACListenerS8S1400000_35;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0wLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781390wLe extends Fragment implements SceneInterface {
    public static final /* synthetic */ int e = 0;
    public Function1<? super Uri[], Unit> c;
    public String d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/bullet/views/FixedUploadFileFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FixedUploadFileFragment";
    }

    public final void vV(Uri[] uriArr) {
        Function1<? super Uri[], Unit> function1 = this.c;
        if (function1 != null) {
            function1.invoke(uriArr);
            this.c = null;
        }
        this.d = null;
    }

    public final void zV(Intent intent) {
        try {
            startActivityForResult(intent, 2048);
        } catch (ActivityNotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.vie3.fix12", "stacsaf1", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                DuxToast.showText(activity, R.string.__res_0x7f113a51);
            }
            vV(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r11, int r12, android.content.Intent r13) throws java.io.FileNotFoundException {
        /*
            r10 = this;
            java.lang.String r1 = "onActivityResult"
            java.lang.String r0 = "fragment"
            boolean r9 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r10, r1, r0)
            r0 = 2048(0x800, float:2.87E-42)
            if (r11 != r0) goto L4f
            r7 = 1
            r6 = 0
            r8 = -1
            if (r13 == 0) goto L53
            if (r12 != r8) goto L53
            android.content.ClipData r5 = r13.getClipData()
            if (r5 == 0) goto L42
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r3 = r5.getItemCount()
            r2 = 0
        L23:
            if (r2 >= r3) goto L38
            android.content.ClipData$Item r0 = r5.getItemAt(r2)
            android.net.Uri r1 = r0.getUri()
            java.lang.String r0 = "getUri(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r4.add(r1)
            int r2 = r2 + 1
            goto L23
        L38:
            android.net.Uri[] r0 = new android.net.Uri[r6]
            java.lang.Object[] r1 = r4.toArray(r0)
            android.net.Uri[] r1 = (android.net.Uri[]) r1
            if (r1 != 0) goto L4c
        L42:
            android.net.Uri r0 = r13.getData()
            if (r0 == 0) goto L53
            android.net.Uri[] r1 = new android.net.Uri[r7]
            r1[r6] = r0
        L4c:
            r10.vV(r1)
        L4f:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r9)
            return
        L53:
            r1 = 0
            if (r13 != 0) goto L4c
            if (r12 != r8) goto L4c
            java.io.File r2 = new java.io.File
            java.lang.String r0 = r10.d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r2.<init>(r0)
            boolean r0 = r2.exists()
            if (r0 == 0) goto L4c
            android.net.Uri[] r1 = new android.net.Uri[r7]
            android.net.Uri r0 = android.net.Uri.fromFile(r2)
            r1[r6] = r0
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r4 = r0.getApplicationContext()
            java.lang.String r3 = r10.d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.String r2 = r2.getName()
            java.lang.String r0 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r0 = "image"
            X.C532070Kn4.LIZ(r4, r3, r2, r0)
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1781390wLe.onActivityResult(int, int, android.content.Intent):void");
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
        Intrinsics.checkNotNullParameter(chooseFileCallback, "chooseFileCallback");
        this.c = chooseFileCallback;
        if (strArr != null) {
            if (z) {
                for (String str : strArr) {
                    if (StringsKt__StringsJVMKt.startsWith$default(str, "image", false, 2, null)) {
                        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(appContextManager.getApplicationContext(), Environment.DIRECTORY_DCIM);
                        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
                            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appContextManager.getApplicationContext()), Environment.DIRECTORY_DCIM);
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
                        this.d = strRelease;
                        intent.putExtra("output", C0I88.LIZ(getContext(), new File(strRelease)));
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
            ACListenerS8S1400000_35 aCListenerS8S1400000_35 = new ACListenerS8S1400000_35(this, intent2, activity, str, intent, 2);
            builder.setPositiveButton(i, aCListenerS8S1400000_35);
            builder.setNegativeButton(i2, aCListenerS8S1400000_35);
            builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0wLQ
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    DuxToast.showText(activity, R.string.__res_0x7f113a50);
                    this.vV(null);
                }
            });
            if (builder.show() != null) {
                return;
            }
        }
        vV(null);
    }
}
