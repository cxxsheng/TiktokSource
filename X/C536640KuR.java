package X;

import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.teen.profile.editprofile.crop.TeenCropActivity;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS116S0101000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS64S0201000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0KuR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536640KuR {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final Activity LIZ;
    public final Fragment LIZIZ;
    public final WeakHandler LIZJ;
    public final InterfaceC536720KuZ LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final Resources LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final int LJIIIZ;
    public String LJIIJ;

    public final Activity LIZ() {
        FragmentActivity activity;
        Fragment fragment = this.LIZIZ;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            return activity;
        }
        return this.LIZ;
    }

    public final void LIZJ() {
        final C532990KoY c532990KoY = new C532990KoY(this.LIZ);
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(this.LIZ, TokenCert.Companion.with("bpea-teen_mine_change_avatar_request_camera"));
        ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0KoW
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> list, List<String> list2) {
                C0L19 c0l19;
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(list2, "<unused var>");
                C532990KoY c532990KoY2 = c532990KoY;
                if (c532990KoY2 != null) {
                    TransmitHandler transmitHandler = c532990KoY2.LIZIZ;
                    if (transmitHandler != null) {
                        QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                    }
                    if (c532990KoY2.LIZJ && (c0l19 = c532990KoY2.LIZ) != null) {
                        c0l19.LIZJ();
                    }
                    c532990KoY2.LIZJ = false;
                }
                if (z) {
                    C536640KuR c536640KuR = this;
                    Activity activity = c536640KuR.LIZ;
                    Fragment fragment = c536640KuR.LIZIZ;
                    String str = c536640KuR.LJII;
                    Intrinsics.checkNotNull(str);
                    String str2 = this.LJIIIIZZ;
                    if (!Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
                        UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f085e52, R.string.__res_0x7f116708);
                        return;
                    }
                    Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                    File file = new File(str);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(file, str2);
                    intent.addFlags(1);
                    intent.putExtra("output", C0I88.LIZ(activity, file2));
                    try {
                        if (fragment != null) {
                            fragment.startActivityForResult(intent, 10004);
                            return;
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 10004);
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.uti.tee2", "stcamac", "java/lang/Exception", ProfileManager.VERSION);
                        UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f085e52, R.string.__res_0x7f116705);
                        return;
                    }
                }
                Activity activity2 = this.LIZ;
                DmtToast.makeNeutralToast(activity2, activity2.getString(R.string.__res_0x7f1189b6)).show();
            }
        });
    }

    public final void LJ() {
        AlbumSelectState albumSelectState;
        try {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "teen_head_upload");
            this.LJIIJ = UUID.randomUUID().toString();
            if (this.LJIIIZ > 1) {
                albumSelectState = AlbumSelectState.ONLY_MULTI_PHOTO;
            } else {
                albumSelectState = AlbumSelectState.ONLY_SINGLE_PHOTO;
            }
            if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
                Creation creation = CreationDslKt.creation(new ALambdaS116S0101000_12(this, 10003, 24));
                eventMapBuilderNewBuilder.appendParam("type", "tools");
                eventMapBuilderNewBuilder.appendParam("creation_id", this.LJIIJ);
                eventMapBuilderNewBuilder.appendParam("select_state", albumSelectState.name());
                eventMapBuilderNewBuilder.appendParam("choose_num", 1);
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                asyncServiceAsyncSpi.withDialog(LIZ());
                AsyncResult<R> asyncResultExecute = asyncServiceAsyncSpi.execute(new ALambdaS485S0200000_12(this, creation, 328));
                asyncResultExecute.onSuccess(new ALambdaS896S0100000_12(eventMapBuilderNewBuilder, 966));
                asyncResultExecute.onFailure(new ALambdaS896S0100000_12(eventMapBuilderNewBuilder, 967));
                return;
            }
            C681840Qi3 c681840Qi3 = new C681840Qi3(13);
            c681840Qi3.LIZIZ = this.LJIIJ;
            c681840Qi3.LIZLLL = "teen_head_upload";
            c681840Qi3.LIZJ = "album_upload";
            c681840Qi3.LJJIIJ(albumSelectState);
            c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_TICK);
            c681840Qi3.LJFF(0, this.LJIIIZ);
            c681840Qi3.LJIIL(LIZ().getString(R.string.__res_0x7f118980, Integer.valueOf(this.LJIIIZ)));
            c681840Qi3.LJIJJ(this.LJ, this.LJFF, LIZ().getString(R.string.__res_0x7f1189bd));
            Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
            bundleLIZLLL.putBoolean("key_photo_select_show_gif", true);
            eventMapBuilderNewBuilder.appendParam("type", "tools");
            eventMapBuilderNewBuilder.appendParam("creation_id", this.LJIIJ);
            eventMapBuilderNewBuilder.appendParam("select_state", albumSelectState.name());
            eventMapBuilderNewBuilder.appendParam("choose_num", 1);
            AsyncService<IExternalService> asyncServiceAsyncSpi2 = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi2.withDialog(LIZ());
            AsyncResult<R> asyncResultExecute2 = asyncServiceAsyncSpi2.execute(new ALambdaS64S0201000_12(this, bundleLIZLLL, 10003, 13));
            asyncResultExecute2.onSuccess(new ALambdaS896S0100000_12(eventMapBuilderNewBuilder, 968));
            asyncResultExecute2.onFailure(new ALambdaS896S0100000_12(eventMapBuilderNewBuilder, 969));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.uti.tee2", "stgalacrea1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            Activity activity = this.LIZ;
            Fragment fragment = this.LIZIZ;
            if (!Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
                UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f085e52, R.string.__res_0x7f1189bb);
                return;
            }
            Intent intent = new Intent();
            intent.setType("image/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            try {
                if (fragment != null) {
                    fragment.startActivityForResult(intent, 10003);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 10003);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.pr.uti.tee2", "stgalac", "java/lang/Exception", ProfileManager.VERSION);
                UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f085e52, R.string.__res_0x7f1189ba);
            }
        }
    }

    public final Uri LIZIZ(String str) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            try {
                File file2 = new File(this.LJII);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.uti.tee2", "gtem1fiuri", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return Uri.fromFile(file);
    }

    public final void LIZLLL(Uri uri, int i, boolean z) {
        Context context;
        float f;
        float f2;
        Uri uriWithAppendedId = uri;
        if (uriWithAppendedId == null) {
            return;
        }
        boolean z2 = true;
        if (!z) {
            String lastPathSegment = uriWithAppendedId.getLastPathSegment();
            if (!StringUtils.isEmpty(lastPathSegment)) {
                Intrinsics.checkNotNull(lastPathSegment);
                if (StringsKt__StringsKt.contains$default((CharSequence) lastPathSegment, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null)) {
                    lastPathSegment = ((String[]) StringsKt__StringsKt.split$default((CharSequence) lastPathSegment, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null).toArray(new String[0]))[1];
                }
            }
            try {
                Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                Intrinsics.checkNotNull(lastPathSegment);
                uriWithAppendedId = ContentUris.withAppendedId(uri2, Long.parseLong(lastPathSegment));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.uti.tee2", "stcroimac", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        Fragment fragment = this.LIZIZ;
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = this.LIZ;
        }
        if (context == null) {
            return;
        }
        String originalUrl = BdFileUtils.convertUriToPath(this.LIZ, uriWithAppendedId);
        if (i != 10003 && i != 10004) {
            z2 = false;
        }
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5625f;
        }
        if (Math.abs(f - 1.0f) < Float.MIN_NORMAL) {
            f2 = 30.0f;
        } else {
            f2 = 16.0f;
        }
        int iDip2Px = (int) UIUtils.dip2Px(context, f2);
        Fragment fragment2 = this.LIZIZ;
        if (fragment2 == null) {
            Activity activity = this.LIZ;
            Intrinsics.checkNotNull(originalUrl);
            int i2 = this.LJ;
            int i3 = this.LJFF;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
            Intent intent = new Intent(activity, (Class<?>) TeenCropActivity.class);
            intent.putExtra("original_url", originalUrl);
            intent.putExtra("is_oval", z2);
            intent.putExtra("rect_ratio", f);
            intent.putExtra("rect_margin", iDip2Px);
            intent.putExtra("extra_min_width", i2);
            intent.putExtra("extra_min_height", i3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, BuildConfig.VERSION_CODE);
            return;
        }
        Intrinsics.checkNotNull(originalUrl);
        int i4 = this.LJ;
        int i5 = this.LJFF;
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        Intent intent2 = new Intent(fragment2.getContext(), (Class<?>) TeenCropActivity.class);
        intent2.putExtra("original_url", originalUrl);
        intent2.putExtra("is_oval", z2);
        intent2.putExtra("rect_ratio", f);
        intent2.putExtra("rect_margin", iDip2Px);
        intent2.putExtra("extra_min_width", i4);
        intent2.putExtra("extra_min_height", i5);
        fragment2.startActivityForResult(intent2, BuildConfig.VERSION_CODE);
    }

    public C536640KuR(Activity mActivity, Fragment fragment, WeakHandler mHandler, InterfaceC536720KuZ interfaceC536720KuZ) {
        String path;
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(mHandler, "mHandler");
        this.LIZ = mActivity;
        this.LIZIZ = fragment;
        this.LIZJ = mHandler;
        this.LIZLLL = interfaceC536720KuZ;
        this.LJ = 250;
        this.LJFF = 250;
        this.LJIIIZ = 1;
        if (FileHelper.LJIILL() && FileHelper.LJIILLIIL() && !TextUtils.isEmpty("head")) {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(mActivity);
            File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(mActivity) : fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, "head");
            FileHelper.LIZLLL(file);
            path = file.getPath();
        } else {
            path = "";
        }
        this.LJII = path;
        this.LJIIIIZZ = "head.data";
        Resources resources = mActivity.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.LJI = resources;
    }
}
