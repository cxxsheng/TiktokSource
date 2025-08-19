package X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.ad.container.view.ChooseImageBottomSheet;
import java.io.File;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0wLs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781530wLs extends Fragment implements InterfaceC1544980qCL, SceneInterface {
    public ValueCallback<Uri> c;
    public ValueCallback<Uri[]> d;
    public String e;
    public boolean f;
    public Function1<? super InterfaceC1544980qCL, Unit> g;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ad/container/view/UploadFileFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "UploadFileFragment";
    }

    public final Intent wV() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        Intent intentVV = vV(uV(), new Intent("android.media.action.VIDEO_CAPTURE"), new Intent("android.provider.MediaStore.RECORD_SOUND"));
        intentVV.putExtra("android.intent.extra.INTENT", intent);
        return intentVV;
    }

    public final Intent uV() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(appContextManager.getApplicationContext(), Environment.DIRECTORY_DCIM);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appContextManager.getApplicationContext()), Environment.DIRECTORY_DCIM);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("browser-photos");
        File file = new File(StringBuilderCache.release(sb));
        file.mkdirs();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(file.getAbsolutePath());
        sb2.append(str);
        sb2.append(System.currentTimeMillis());
        sb2.append(".jpg");
        this.e = StringBuilderCache.release(sb2);
        Context context = getContext();
        String str2 = this.e;
        Intrinsics.checkNotNull(str2);
        intent.putExtra("output", zV(context, new File(str2)));
        return intent;
    }

    @Override // X.InterfaceC1544980qCL
    public final void BU(ValueCallback<Uri> valueCallback) {
        this.c = valueCallback;
    }

    @Override // X.InterfaceC1544980qCL
    public final void setCallback(Function1<? super InterfaceC1544980qCL, Unit> function1) {
        this.g = function1;
    }

    public static Intent vV(Intent... intentArr) {
        Intent intent = new Intent("android.intent.action.CHOOSER");
        intent.putExtra("android.intent.extra.INITIAL_INTENTS", intentArr);
        return intent;
    }

    public static Intent xV(String str) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(str);
        return intent;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Function1<? super InterfaceC1544980qCL, Unit> function1 = this.g;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    public final void AV(String str) {
        if (Intrinsics.areEqual(str, "camera")) {
            startActivityForResult(uV(), 2048);
        } else {
            if (Intrinsics.areEqual(str, "filesystem")) {
                startActivityForResult(xV("image/*"), 2048);
                return;
            }
            Intent intentVV = vV(uV());
            intentVV.putExtra("android.intent.extra.INTENT", xV("image/*"));
            startActivityForResult(intentVV, 2048);
        }
    }

    public final Uri zV(Context context, File file) {
        if (context != null && Build.VERSION.SDK_INT >= 24 && context.getApplicationInfo().targetSdkVersion >= 24) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getPackageName());
            sb.append(".fileprovider");
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNull(file);
            return FileProvider.getUriForFile(context, strRelease, file);
        }
        return Uri.fromFile(file);
    }

    @Override // X.InterfaceC1544980qCL
    public final void Wl(String str, String capture) {
        List listEmptyList;
        String str2;
        List listEmptyList2;
        String str3 = str;
        Intrinsics.checkNotNullParameter(capture, "capture");
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        try {
            List<String> listSplit = new Regex(";").split(str3, 0);
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
            if (strArr.length != 0) {
                str4 = strArr[0];
            }
            if (TextUtils.isEmpty(capture)) {
                str2 = "filesystem";
            } else {
                str2 = capture;
            }
            if (Intrinsics.areEqual(capture, "filesystem")) {
                for (String str5 : strArr) {
                    List<String> listSplit2 = new Regex("=").split(str5, 0);
                    if (!listSplit2.isEmpty()) {
                        ListIterator<String> listIterator2 = listSplit2.listIterator(listSplit2.size());
                        while (listIterator2.hasPrevious()) {
                            if (listIterator2.previous().length() != 0) {
                                listEmptyList2 = CollectionsKt___CollectionsKt.take(listSplit2, listIterator2.nextIndex() + 1);
                                break;
                            }
                        }
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    String[] strArr2 = (String[]) listEmptyList2.toArray(new String[0]);
                    if (strArr2.length == 2 && Intrinsics.areEqual("capture", strArr2[0])) {
                        str2 = strArr2[1];
                    }
                }
            }
            this.e = null;
            int iHashCode = str4.hashCode();
            if (iHashCode != -661257167) {
                if (iHashCode != 452781974) {
                    if (iHashCode == 1911932022 && str4.equals("image/*")) {
                        AV(str2);
                        return;
                    }
                } else if (str4.equals("video/*")) {
                    if (Intrinsics.areEqual(str2, "camcorder")) {
                        startActivityForResult(new Intent("android.media.action.VIDEO_CAPTURE"), 2048);
                        return;
                    }
                    Intent intentVV = vV(new Intent("android.media.action.VIDEO_CAPTURE"));
                    intentVV.putExtra("android.intent.extra.INTENT", xV("video/*"));
                    startActivityForResult(intentVV, 2048);
                    return;
                }
            } else if (str4.equals("audio/*")) {
                if (Intrinsics.areEqual(str2, "microphone")) {
                    startActivityForResult(new Intent("android.provider.MediaStore.RECORD_SOUND"), 2048);
                    return;
                }
                Intent intentVV2 = vV(new Intent("android.provider.MediaStore.RECORD_SOUND"));
                intentVV2.putExtra("android.intent.extra.INTENT", xV("audio/*"));
                startActivityForResult(intentVV2, 2048);
                return;
            }
            startActivityForResult(wV(), 2048);
        } catch (ActivityNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.v.upl12", "pic2fi", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
            try {
                this.f = true;
                startActivityForResult(wV(), 2048);
            } catch (ActivityNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ad.con.v.upl12", "pic2fi", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ad.con.v.upl12", "pic2fi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
    }

    @Override // X.InterfaceC1544980qCL
    public final boolean gv(AppCompatActivity appCompatActivity, ValueCallback<Uri[]> valueCallback, String[] strArr) {
        if (appCompatActivity == null) {
            return false;
        }
        this.d = valueCallback;
        new ChooseImageBottomSheet(new ALambdaS508S0200000_35(strArr, this, 24)).show(getChildFragmentManager(), (String) null);
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:15|(1:28)(11:18|(0)|27|61|29|(5:34|(1:36)(1:40)|37|(1:39)(1:41)|(2:44|(2:46|49)))|50|(1:52)|53|(3:55|(1:57)(1:60)|58)|59)|(2:22|(2:24|(1:26)))|27|61|29|(6:32|34|(0)(0)|37|(0)(0)|(2:44|(0)))|50|(0)|53|(0)|59) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a1, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a2, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.ad.con.v.upl12", "com_ss_android_ugc_aweme_ad_container_view_UploadFileFragment_fork_by_sceneContext_onActivityResult", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007f A[Catch: Exception -> 0x00a1, TryCatch #0 {Exception -> 0x00a1, blocks: (B:29:0x005d, B:32:0x006d, B:34:0x0079, B:36:0x007f, B:37:0x0088, B:39:0x008e, B:44:0x009a), top: B:61:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008e A[Catch: Exception -> 0x00a1, TryCatch #0 {Exception -> 0x00a1, blocks: (B:29:0x005d, B:32:0x006d, B:34:0x0079, B:36:0x007f, B:37:0x0088, B:39:0x008e, B:44:0x009a), top: B:61:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bf  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r11, int r12, android.content.Intent r13) {
        /*
            r10 = this;
            java.lang.String r1 = "onActivityResult"
            java.lang.String r0 = "fragment"
            boolean r9 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r10, r1, r0)
            r0 = 2048(0x800, float:2.87E-42)
            if (r11 != r0) goto L1d
            android.webkit.ValueCallback<android.net.Uri> r0 = r10.c
            if (r0 != 0) goto L14
            android.webkit.ValueCallback<android.net.Uri[]> r0 = r10.d
            if (r0 == 0) goto L1d
        L14:
            r7 = 0
            if (r12 != 0) goto L21
            boolean r0 = r10.f
            if (r0 == 0) goto L21
            r10.f = r7
        L1d:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r9)
            return
        L21:
            r0 = -1
            r6 = 0
            if (r13 == 0) goto L5b
            if (r12 != r0) goto L5b
            android.net.Uri r5 = r13.getData()
            if (r5 != 0) goto L59
        L2d:
            if (r13 != 0) goto L59
            if (r12 != r0) goto L59
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r10.e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.<init>(r0)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L59
            android.content.Context r0 = r10.getContext()
            android.net.Uri r5 = r10.zV(r0, r1)
            android.content.Context r2 = r10.getContext()
            if (r2 == 0) goto L59
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.MEDIA_SCANNER_SCAN_FILE"
            r1.<init>(r0, r5)
            r2.sendBroadcast(r1)
        L59:
            r8 = 1
            goto L5d
        L5b:
            r5 = r6
            goto L2d
        L5d:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ad.container.settings.UploadFileFragmentPolarisSettings.LIZ     // Catch: java.lang.Exception -> La1
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> La1
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> La1
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> La1
            if (r0 == 0) goto Laf
            if (r5 == 0) goto Laf
            java.lang.String r1 = "file"
            java.lang.String r0 = r5.getScheme()     // Catch: java.lang.Exception -> La1
            boolean r0 = kotlin.text.StringsKt.equals(r1, r0, r8)     // Catch: java.lang.Exception -> La1
            if (r0 == 0) goto Laf
            java.lang.String r1 = r5.getPath()     // Catch: java.lang.Exception -> La1
            if (r1 == 0) goto L93
            java.io.File r0 = new java.io.File     // Catch: java.lang.Exception -> La1
            r0.<init>(r1)     // Catch: java.lang.Exception -> La1
            java.lang.String r1 = r0.getAbsolutePath()     // Catch: java.lang.Exception -> La1
        L88:
            android.content.Context r0 = r10.getContext()     // Catch: java.lang.Exception -> La1
            if (r0 == 0) goto L95
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Exception -> La1
            goto L96
        L93:
            r1 = r6
            goto L88
        L95:
            r0 = r6
        L96:
            if (r1 == 0) goto Laf
            if (r0 == 0) goto Laf
            boolean r0 = com.bytedance.security.android.polaris.PolarisFile.LJ(r0, r1)     // Catch: java.lang.Exception -> La1
            if (r0 == 0) goto Laf
            goto Lae
        La1:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ad.con.v.upl12"
            java.lang.String r2 = "com_ss_android_ugc_aweme_ad_container_view_UploadFileFragment_fork_by_sceneContext_onActivityResult"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto Laf
        Lae:
            r5 = r6
        Laf:
            android.webkit.ValueCallback<android.net.Uri> r0 = r10.c
            if (r0 == 0) goto Lbb
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.onReceiveValue(r5)
            r10.c = r6
        Lbb:
            android.webkit.ValueCallback<android.net.Uri[]> r1 = r10.d
            if (r1 == 0) goto Lca
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            if (r5 != 0) goto Lce
            r0 = r6
        Lc5:
            r1.onReceiveValue(r0)
            r10.d = r6
        Lca:
            r10.f = r7
            goto L1d
        Lce:
            android.net.Uri[] r0 = new android.net.Uri[r8]
            r0[r7] = r5
            goto Lc5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1781530wLs.onActivityResult(int, int, android.content.Intent):void");
    }
}
