package X;

import Y.ACListenerS540S0100000_12;
import Y.AObjectS303S0100000_12;
import Y.AObjectS43S0201000_12;
import Y.AObjectS46S0201000_12;
import Y.AObjectS494S0100000_12;
import Y.AObjectS82S0101000_12;
import Y.AObjectS84S0101000_12;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.ChooseType;
import com.ss.android.ugc.aweme.profile.ui.CropActivity;
import com.ss.android.ugc.aweme.profile.ui.DmtStatusViewDialog;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditActivity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.ttuploader.BDUploaderManager;
import com.ss.android.ugc.aweme.utils.ZoomAnimationUtils;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bduploader.UploadEventManager;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.0Kzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540020Kzt implements InterfaceC539640KzH {
    public final Activity LIZJ;
    public final Resources LIZLLL;
    public final Fragment LJ;
    public final String LJFF;
    public final String LJI;
    public final WeakHandler LJII;
    public final C0L02 LJIIIIZZ;
    public DmtStatusViewDialog LJIIIZ;
    public String LJIIJJI;
    public int LJIIJ = 1;
    public int LIZ = 0;
    public int LIZIZ = 0;

    public static int LIZLLL(int i) {
        switch (i) {
            case 1:
                return 10006;
            case 2:
            case 9:
            case 15:
                return 10007;
            case 3:
                return 10008;
            case 4:
            case 12:
            case 14:
            default:
                return 10003;
            case 5:
                return 10010;
            case 6:
                return 10013;
            case 7:
                return 10014;
            case 8:
                return 10016;
            case 10:
            case 13:
                return 10017;
            case 11:
                return 10020;
            case 16:
                return 10021;
        }
    }

    @Override // X.InterfaceC539640KzH
    public final void LJIJI() {
    }

    @Override // X.InterfaceC539640KzH
    public final String LJIJJ() {
        return this.LJFF;
    }

    public final Activity LIZ() {
        Fragment fragment = this.LJ;
        if (fragment != null) {
            return fragment.getActivity();
        }
        return this.LIZJ;
    }

    @Override // X.InterfaceC539640KzH
    public final void dismissProgressDialog() {
        DmtStatusViewDialog dmtStatusViewDialog = this.LJIIIZ;
        if (dmtStatusViewDialog != null && dmtStatusViewDialog.isShowing()) {
            this.LJIIIZ.dismiss();
        }
    }

    @Override // X.InterfaceC539640KzH
    public final String LJIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJFF);
        sb.append("/");
        sb.append(this.LJI);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC539640KzH
    public final void LJJIJ() {
        if (this.LJIIIZ == null) {
            DmtStatusViewDialog dmtStatusViewDialog = new DmtStatusViewDialog(this.LIZJ);
            this.LJIIIZ = dmtStatusViewDialog;
            dmtStatusViewDialog.setCancelable(false);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.LJIIIZ);
    }

    public static void LJFF() {
        JSONArray jSONArrayPopAllEvents = UploadEventManager.instance.popAllEvents();
        if (jSONArrayPopAllEvents != null) {
            for (int i = 0; i < jSONArrayPopAllEvents.length(); i++) {
                try {
                    CrashlyticsWrapper.log(4, UploadEventManager.instance.name(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONArrayProtectorUtils.getJSONObject(jSONArrayPopAllEvents, i)));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.hea2", "pusttupiml", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    CrashlyticsWrapper.catchException(e);
                }
            }
        }
    }

    @Override // X.InterfaceC539640KzH
    public final void LJIILLIIL() throws Resources.NotFoundException {
        String[] stringArray = this.LIZLLL.getStringArray(R.array.__res_0x7f030039);
        AlertDialog.Builder builder = new AlertDialog.Builder(this.LIZJ);
        builder.setItems(stringArray, new ACListenerS540S0100000_12(this, 29));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.create());
    }

    @Override // X.InterfaceC539640KzH
    public final void LJIJJLI(int i) {
        this.LJIIJ = i;
    }

    @Override // X.InterfaceC539640KzH
    public final void LJIL(final String str) {
        C0L02 c0l02 = this.LJIIIIZZ;
        if (c0l02 != null) {
            c0l02.onUploadAvatar();
        }
        BDUploaderManager.LIZIZ.LIZIZ(str, 2, false, new InterfaceC21441818ov() { // from class: X.0KvP
            @Override // X.InterfaceC21441718ou
            public final void LIZ() {
            }

            @Override // X.InterfaceC21441718ou
            public final void onFailed(String str2) {
                Message messageObtainMessage = this.LIZIZ.LJII.obtainMessage(111);
                messageObtainMessage.obj = new Exception(str2);
                this.LIZIZ.LJII.sendMessage(messageObtainMessage);
                C540020Kzt.LJFF();
            }

            @Override // X.InterfaceC21441818ov
            public final void onSuccess(String str2) {
                Message messageObtainMessage = this.LIZIZ.LJII.obtainMessage(111);
                AvatarUri avatarUri = new AvatarUri();
                avatarUri.setUri(str2);
                avatarUri.setLocalUrlList(new ArrayList(Collections.singletonList(str)));
                messageObtainMessage.obj = avatarUri;
                this.LIZIZ.LJII.sendMessage(messageObtainMessage);
                C540020Kzt.LJFF();
            }
        });
    }

    public static File LIZIZ(Context context) {
        if (context != null && FileHelper.LJIILL() && FileHelper.LJIILLIIL() && !TextUtils.isEmpty("head")) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "head");
            FileHelper.LIZLLL(file);
            return file;
        }
        return null;
    }

    public final Uri LIZJ(String str) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            try {
                File file2 = new File(this.LJFF);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.hea2", "gtem1fiuri", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return Uri.fromFile(file);
    }

    @Override // X.InterfaceC539640KzH
    public final void LJIIJ(int i) {
        try {
            if (C10RI.LJIILIIL(LIZ())) {
                return;
            }
            MobClickCombiner.onEvent(LIZ(), "live_image_popup", "album");
            LJIIIIZZ(LIZLLL(i), i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.uti.hea2", "stgalac", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // X.InterfaceC539640KzH
    public final void LJIIJJI(final int i) {
        final C540050Kzw c540050Kzw = new C540050Kzw(this.LIZJ);
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(LIZ(), TokenCert.with("bpea-profile_head_upload_camera"));
        ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0Kzu
            /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onResult(boolean r12, java.util.List r13, java.util.List r14) {
                /*
                    r11 = this;
                    X.0Kzt r1 = r11.a
                    X.0Kzw r3 = r2
                    int r4 = r3
                    if (r3 == 0) goto L21
                    r1.getClass()
                    com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = r3.LIZIZ
                    if (r2 == 0) goto L13
                    r0 = 0
                    com.bytedance.qmi.handler.base.QmiHandler.removeCallbacksAndMessages2(r2, r0)
                L13:
                    boolean r0 = r3.LIZJ
                    if (r0 == 0) goto L1e
                    X.0L19 r0 = r3.LIZ
                    if (r0 == 0) goto L1e
                    r0.LIZJ()
                L1e:
                    r0 = 0
                    r3.LIZJ = r0
                L21:
                    if (r12 == 0) goto L68
                    android.app.Activity r3 = r1.LIZ()
                    java.lang.String r2 = "live_image_popup"
                    java.lang.String r0 = "take_photo"
                    com.ss.android.common.lib.MobClickCombiner.onEvent(r3, r2, r0)
                    X.1DcP r0 = X.C2263821DcP.LIZIZ
                    kotlin.jvm.functions.Function5 r5 = r0.LJIILJJIL()
                    android.app.Activity r6 = r1.LIZ()
                    androidx.fragment.app.Fragment r7 = r1.LJ
                    if (r4 == 0) goto L65
                    r0 = 3
                    if (r4 == r0) goto L62
                    r0 = 5
                    if (r4 == r0) goto L5f
                    r0 = 13
                    if (r4 == r0) goto L5c
                    r0 = 10
                    if (r4 == r0) goto L5c
                    r0 = 11
                    if (r4 != r0) goto L65
                    r0 = 10019(0x2723, float:1.404E-41)
                L50:
                    java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
                    java.lang.String r9 = r1.LJFF
                    java.lang.String r10 = r1.LJI
                    r5.invoke(r6, r7, r8, r9, r10)
                    return
                L5c:
                    r0 = 10018(0x2722, float:1.4038E-41)
                    goto L50
                L5f:
                    r0 = 10011(0x271b, float:1.4028E-41)
                    goto L50
                L62:
                    r0 = 10009(0x2719, float:1.4026E-41)
                    goto L50
                L65:
                    r0 = 10004(0x2714, float:1.4019E-41)
                    goto L50
                L68:
                    android.app.Activity r2 = r1.LIZ()
                    android.app.Activity r1 = r1.LIZJ
                    r0 = 2131846850(0x7f1166c2, float:1.932716E38)
                    java.lang.String r0 = r1.getString(r0)
                    com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r2, r0)
                    r0.show()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C540030Kzu.onResult(boolean, java.util.List, java.util.List):void");
            }
        });
    }

    @Override // X.InterfaceC539640KzH
    public final void LJIILL(int i) {
        String str;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            str = "android.permission.READ_MEDIA_IMAGES";
        } else {
            str = "android.permission.READ_EXTERNAL_STORAGE";
        }
        if (ContextCompat.checkSelfPermission(LIZ(), str) == 0 || (i2 >= 34 && ContextCompat.checkSelfPermission(LIZ(), "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0)) {
            LJIIIIZZ(LIZLLL(i), i);
        }
    }

    @Override // X.InterfaceC539640KzH
    public final void onClickUploadAvatarImage(int i) throws Resources.NotFoundException {
        short[] sArr = {0, 1, 4};
        String[] stringArray = this.LIZLLL.getStringArray(R.array.__res_0x7f030036);
        String[] strArr = new String[3];
        int i2 = 0;
        do {
            strArr[i2] = stringArray[sArr[i2]];
            i2++;
        } while (i2 < 3);
        if (i != 12 && i != 14) {
            LJI(null, i, strArr);
            return;
        }
        C540060Kzx c540060Kzx = new C540060Kzx(this.LIZJ);
        c540060Kzx.LIZ(new C08VJ(strArr[1], new AObjectS46S0201000_12(i, this, 1)));
        String str = strArr[2];
        AObjectS494S0100000_12 aObjectS494S0100000_12 = new AObjectS494S0100000_12(this, 7);
        c540060Kzx.LIZLLL = str;
        c540060Kzx.LJ = aObjectS494S0100000_12;
        c540060Kzx.LJFF = new AObjectS494S0100000_12(this, 8);
        if (i == 13 || i == 14) {
            c540060Kzx.LIZIZ = R.style.__res_0x7f120a47;
        }
        c540060Kzx.LIZIZ();
    }

    @Override // X.InterfaceC539640KzH
    public final void LJIILJJIL(final String str, final List<C2376871HuM> list) {
        C0L02 c0l02 = this.LJIIIIZZ;
        if (c0l02 != null) {
            c0l02.onUploadAvatar();
        }
        if (list == null) {
            BDUploaderManager.LIZIZ.LIZIZ(str, 2, false, new C540080Kzz(this));
        } else {
            Worker.postMain(new Runnable() { // from class: X.0KlS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final int length;
                    File file;
                    try {
                        file = new File(str);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.HeadUploadHelper$6", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                    }
                    if (!file.exists() || file.length() <= 4194304) {
                        length = 4194304;
                    } else {
                        CrashlyticsWrapper.log("upload file size: " + file.length());
                        length = (((int) (file.length() / 1024)) + 1) * 1024;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(Api.LIZJ);
                    sb.append("?uid=");
                    sb.append(AccountProxyService.userService().getCurUserId());
                    final String strRelease = StringBuilderCache.release(sb);
                    WeakHandler weakHandler = this.c.LJII;
                    final String str2 = str;
                    final List list2 = list;
                    C1008460cEz.LIZIZ().LIZ(weakHandler, new Callable() { // from class: X.0KlT
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return Api.LJFF(strRelease, length, str2, AvatarUri.class, "data", list2);
                        }
                    }, 111);
                }
            }, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029 A[Catch: Exception -> 0x00ef, TryCatch #0 {Exception -> 0x00ef, blocks: (B:9:0x0019, B:11:0x0029, B:13:0x002d, B:14:0x002f, B:21:0x0047, B:33:0x00a3, B:37:0x00af, B:38:0x00bb, B:36:0x00a9, B:30:0x0079, B:31:0x008d, B:15:0x003a, B:17:0x003e, B:6:0x0013, B:8:0x0017), top: B:43:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[Catch: Exception -> 0x00ef, TryCatch #0 {Exception -> 0x00ef, blocks: (B:9:0x0019, B:11:0x0029, B:13:0x002d, B:14:0x002f, B:21:0x0047, B:33:0x00a3, B:37:0x00af, B:38:0x00bb, B:36:0x00a9, B:30:0x0079, B:31:0x008d, B:15:0x003a, B:17:0x003e, B:6:0x0013, B:8:0x0017), top: B:43:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d A[Catch: Exception -> 0x00ef, TryCatch #0 {Exception -> 0x00ef, blocks: (B:9:0x0019, B:11:0x0029, B:13:0x002d, B:14:0x002f, B:21:0x0047, B:33:0x00a3, B:37:0x00af, B:38:0x00bb, B:36:0x00a9, B:30:0x0079, B:31:0x008d, B:15:0x003a, B:17:0x003e, B:6:0x0013, B:8:0x0017), top: B:43:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9 A[Catch: Exception -> 0x00ef, TryCatch #0 {Exception -> 0x00ef, blocks: (B:9:0x0019, B:11:0x0029, B:13:0x002d, B:14:0x002f, B:21:0x0047, B:33:0x00a3, B:37:0x00af, B:38:0x00bb, B:36:0x00a9, B:30:0x0079, B:31:0x008d, B:15:0x003a, B:17:0x003e, B:6:0x0013, B:8:0x0017), top: B:43:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(int r13, int r14) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C540020Kzt.LJIIIIZZ(int, int):void");
    }

    @Override // X.InterfaceC539640KzH
    public final void LJIJ(Bundle bundle, int i, short... sArr) throws Resources.NotFoundException {
        String[] stringArray = this.LIZLLL.getStringArray(R.array.__res_0x7f030036);
        String[] strArr = new String[sArr.length];
        for (int i2 = 0; i2 < sArr.length; i2++) {
            strArr[i2] = stringArray[sArr[i2]];
        }
        LJI(bundle, i, strArr);
    }

    public final void LJI(Bundle bundle, int i, String[] strArr) {
        C540060Kzx c540060Kzx = new C540060Kzx(this.LIZJ);
        c540060Kzx.LIZ(new C08VJ(strArr[0], new AObjectS46S0201000_12(i, bundle, this, 2)));
        c540060Kzx.LIZ(new C08VJ(strArr[1], new AObjectS46S0201000_12(i, bundle, this, 0)));
        String str = strArr[2];
        AObjectS494S0100000_12 aObjectS494S0100000_12 = new AObjectS494S0100000_12(this, 3);
        c540060Kzx.LIZLLL = str;
        c540060Kzx.LJ = aObjectS494S0100000_12;
        c540060Kzx.LJFF = new AObjectS494S0100000_12(this, 4);
        if (i == 13 || i == 14) {
            c540060Kzx.LIZIZ = R.style.__res_0x7f120a47;
        }
        c540060Kzx.LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0235  */
    @Override // X.InterfaceC539640KzH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onActivityResult(int r19, int r20, android.content.Intent r21) {
        /*
            Method dump skipped, instructions count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C540020Kzt.onActivityResult(int, int, android.content.Intent):boolean");
    }

    public C540020Kzt(Activity activity, Fragment fragment, WeakHandler weakHandler, C0L02 c0l02) {
        this.LIZJ = activity;
        this.LJ = fragment;
        this.LJII = weakHandler;
        this.LJIIIIZZ = c0l02;
        File fileLIZIZ = LIZIZ(activity);
        if (fileLIZIZ != null) {
            this.LJFF = fileLIZIZ.getPath();
        } else {
            this.LJFF = "";
        }
        this.LJI = "head.data";
        this.LIZLLL = activity.getResources();
    }

    public final void LJ(EventMapBuilder eventMapBuilder, Bundle bundle, int i, C1281390jLC c1281390jLC) {
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.plugin.tools_plugin"}, c1281390jLC);
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
        asyncServiceAsyncSpi.withDialog(LIZ());
        asyncServiceAsyncSpi.setSnapshot(c1281390jLC);
        asyncServiceAsyncSpi.loadingRoute("/plugin/tools/shoot");
        AsyncResult<R> asyncResultExecute = asyncServiceAsyncSpi.execute(new AObjectS43S0201000_12(i, bundle, this, 4));
        asyncResultExecute.onSuccess(new AObjectS303S0100000_12(eventMapBuilder, 22));
        asyncResultExecute.onFailure(new AObjectS303S0100000_12(eventMapBuilder, 23));
    }

    public final void LJII(boolean z, int i, Uri uri, String str) {
        Context context;
        boolean z2;
        float f;
        float f2;
        int i2;
        if (uri == null) {
            return;
        }
        Fragment fragment = this.LJ;
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = this.LIZJ;
        }
        if (context == null) {
            return;
        }
        String originalUrl = BdFileUtils.convertUriToPath(this.LIZJ, uri);
        if (TextUtils.isEmpty(originalUrl)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startCropImageActivity fail, fileName is null, URI path : ");
            sb.append(uri.getPath());
            sb.append(" URI schema：");
            sb.append(uri.getScheme());
            CrashlyticsWrapper.log(6, "HeadUploadHelper", StringBuilderCache.release(sb));
            UIUtils.displayToastWithIcon(this.LIZJ, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
            return;
        }
        boolean z3 = false;
        if (i != 10003 && i != 10017 && i != 10018 && i != 10021 && i != 10004 && i != 10019 && i != 10020) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && i != 10009 && i != 10008 && i != 10010 && i != 10011) {
            f = 0.5625f;
        } else {
            f = 1.0f;
        }
        if (i != 10019 && i != 10020) {
            z3 = true;
        }
        if (Math.abs(f - 1.0f) < Float.MIN_NORMAL) {
            f2 = 30.0f;
        } else {
            f2 = 16.0f;
        }
        int iDip2Px = (int) UIUtils.dip2Px(context, f2);
        if (i == 10006) {
            i2 = 10015;
        } else {
            i2 = BuildConfig.VERSION_CODE;
        }
        Fragment fragment2 = this.LJ;
        if (fragment2 == null) {
            Mutex mutex = CropActivity.f11885J;
            Activity activity = this.LIZJ;
            String string = uri.toString();
            int i3 = this.LIZ;
            int i4 = this.LIZIZ;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//profile/crop");
            smartRouteBuildRoute.withParam("original_url", originalUrl);
            smartRouteBuildRoute.withParam("is_oval", z2);
            smartRouteBuildRoute.withParam("rect_ratio", f);
            smartRouteBuildRoute.withParam("rect_margin", iDip2Px);
            smartRouteBuildRoute.withParam("extra_min_width", i3);
            smartRouteBuildRoute.withParam("extra_min_height", i4);
            smartRouteBuildRoute.withParam("extra_is_from_camera", z);
            smartRouteBuildRoute.withParam("extra_disallow_avatar_story", z3);
            smartRouteBuildRoute.withParam("enter_from", str);
            smartRouteBuildRoute.withParam("extra_request_code", i);
            smartRouteBuildRoute.withParam("original_uri", string);
            smartRouteBuildRoute.open(i2);
            return;
        }
        Mutex mutex2 = CropActivity.f11885J;
        String string2 = uri.toString();
        int i5 = this.LIZ;
        int i6 = this.LIZIZ;
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        Intent intent = new Intent(fragment2.getContext(), (Class<?>) CropActivity.class);
        intent.putExtra("original_url", originalUrl);
        intent.putExtra("is_oval", z2);
        intent.putExtra("rect_ratio", f);
        intent.putExtra("rect_margin", iDip2Px);
        intent.putExtra("extra_min_width", i5);
        intent.putExtra("extra_min_height", i6);
        intent.putExtra("extra_is_from_camera", z);
        intent.putExtra("extra_disallow_avatar_story", z3);
        intent.putExtra("enter_from", str);
        intent.putExtra("extra_request_code", i);
        intent.putExtra("original_uri", string2);
        fragment2.startActivityForResult(intent, i2);
    }

    @Override // X.InterfaceC539640KzH
    public final void LJIIZILJ(int i, final FragmentActivity fragmentActivity, final View view, final User user, final String str, ChooseType chooseType) throws Resources.NotFoundException {
        if (fragmentActivity == null) {
            return;
        }
        short[] sArr = {0, 1, 3, 4};
        String[] stringArray = this.LIZLLL.getStringArray(R.array.__res_0x7f030036);
        String[] strArr = new String[4];
        int i2 = 0;
        do {
            strArr[i2] = stringArray[sArr[i2]];
            i2++;
        } while (i2 < 4);
        DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
        if (chooseType == ChooseType.ONLY_ALBUM) {
            LJIIJ(i);
            return;
        }
        if (chooseType == ChooseType.ONLY_CAMERA) {
            LJIIJJI(i);
            return;
        }
        duxActionSheetBuilder.addAction(strArr[0], null, new AObjectS82S0101000_12(this, i, 1));
        duxActionSheetBuilder.addAction(strArr[1], null, new AObjectS82S0101000_12(this, i, 0));
        if (!user.avatarUpdateReminder() && view != null) {
            duxActionSheetBuilder.addAction(strArr[2], null, new Function2() { // from class: X.0L04
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    String[] strArrLJIIIIZZ;
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    View view2 = view;
                    String str2 = str;
                    User user2 = user;
                    C0VSS c0vss = new C0VSS();
                    c0vss.LIZ.putParcelable("extra_zoom_info", ZoomAnimationUtils.LIZ(view2));
                    c0vss.LIZ.putBoolean("enable_edit_img", false);
                    c0vss.LIZ.putBoolean("from_edit_profile", fragmentActivity2 instanceof ProfileEditActivity);
                    if (TextUtils.isEmpty(str2)) {
                        strArrLJIIIIZZ = C10W6.LJIIIIZZ(C10W6.LJ(user2));
                    } else {
                        strArrLJIIIIZZ = new String[]{str2};
                    }
                    c0vss.LIZ.putStringArray("uri", strArrLJIIIIZZ);
                    c0vss.LIZ.putBoolean("enable_download_img", true);
                    c0vss.LIZ.putSerializable("share_info", user2);
                    HeaderDetailActivity.o4(fragmentActivity2, c0vss.LIZ);
                    return null;
                }
            });
        }
        duxActionSheetBuilder.build().show(fragmentActivity.getSupportFragmentManager(), "HeadUploadHelper");
    }

    @Override // X.InterfaceC539640KzH
    public final void LJIILIIL(final int i, final Activity activity, final View view, final User user, final String str, ChooseType chooseType) throws Resources.NotFoundException {
        short[] sArr = {0, 1, 3, 4};
        String[] stringArray = this.LIZLLL.getStringArray(R.array.__res_0x7f030036);
        String[] strArr = new String[4];
        int i2 = 0;
        do {
            strArr[i2] = stringArray[sArr[i2]];
            i2++;
        } while (i2 < 4);
        if (!(activity instanceof ProfileEditActivity)) {
            C540060Kzx c540060Kzx = new C540060Kzx(this.LIZJ);
            c540060Kzx.LIZ(new C08VJ(strArr[0], new AObjectS84S0101000_12(this, i, 0)));
            c540060Kzx.LIZ(new C08VJ(strArr[1], new AObjectS84S0101000_12(this, i, 1)));
            c540060Kzx.LIZ(new C08VJ(strArr[2], new Function0() { // from class: X.0L05
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    String[] strArrLJIIIIZZ;
                    View view2 = view;
                    Activity activity2 = activity;
                    String str2 = str;
                    User user2 = user;
                    if (view2 != null) {
                        C0VSS c0vss = new C0VSS();
                        c0vss.LIZ.putParcelable("extra_zoom_info", ZoomAnimationUtils.LIZ(view2));
                        c0vss.LIZ.putBoolean("enable_edit_img", false);
                        if (TextUtils.isEmpty(str2)) {
                            strArrLJIIIIZZ = C10W6.LJIIIIZZ(C10W6.LJ(user2));
                        } else {
                            strArrLJIIIIZZ = new String[]{str2};
                        }
                        c0vss.LIZ.putStringArray("uri", strArrLJIIIIZZ);
                        c0vss.LIZ.putBoolean("enable_download_img", true);
                        c0vss.LIZ.putSerializable("share_info", user2);
                        HeaderDetailActivity.o4(activity2, c0vss.LIZ);
                    }
                    return Unit.INSTANCE;
                }
            }));
            String str2 = strArr[3];
            AObjectS494S0100000_12 aObjectS494S0100000_12 = new AObjectS494S0100000_12(this, 5);
            c540060Kzx.LIZLLL = str2;
            c540060Kzx.LJ = aObjectS494S0100000_12;
            c540060Kzx.LJFF = new AObjectS494S0100000_12(this, 6);
            c540060Kzx.LIZIZ();
            return;
        }
        if (chooseType == ChooseType.ONLY_ALBUM) {
            LJIIJ(i);
        } else {
            if (chooseType == ChooseType.ONLY_CAMERA) {
                LJIIJJI(i);
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(this.LIZJ);
            builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: X.0L03
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    String[] strArrLJIIIIZZ;
                    if (TextUtils.isEmpty(this.f.LJFF)) {
                        DmtToast.makeNegativeToast(this.f.LIZJ, R.string.__res_0x7f1177ce).show();
                        CrashlyticsWrapper.logException(new Exception("SD card 不可用"));
                        return;
                    }
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                MobClickCombiner.onEvent(this.f.LIZJ, "live_image_popup", "cancel");
                                return;
                            }
                            if (view == null) {
                                return;
                            }
                            Activity activity2 = activity;
                            C0VSS c0vss = new C0VSS();
                            c0vss.LIZ.putParcelable("extra_zoom_info", ZoomAnimationUtils.LIZ(view));
                            c0vss.LIZ.putBoolean("enable_edit_img", false);
                            if (TextUtils.isEmpty(str)) {
                                strArrLJIIIIZZ = C10W6.LJIIIIZZ(C10W6.LJ(user));
                            } else {
                                strArrLJIIIIZZ = new String[]{str};
                            }
                            c0vss.LIZ.putStringArray("uri", strArrLJIIIIZZ);
                            c0vss.LIZ.putBoolean("enable_download_img", true);
                            c0vss.LIZ.putSerializable("share_info", user);
                            HeaderDetailActivity.o4(activity2, c0vss.LIZ);
                            return;
                        }
                        this.f.LJIIJ(i);
                        return;
                    }
                    this.f.LJIIJJI(i);
                }
            });
            builder.show();
        }
    }
}
