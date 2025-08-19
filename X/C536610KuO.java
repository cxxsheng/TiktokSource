package X;

import Y.ACListenerS540S0100000_12;
import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusiclistCoverCropActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS116S0101000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS64S0201000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0KuO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536610KuO {
    public final Activity LIZ;
    public final Fragment LIZIZ;
    public final int LIZJ;
    public String LIZLLL;
    public final String LJ;
    public String LJFF;
    public String LJI;
    public final int LJII;
    public final int LJIIIIZZ;

    public final Activity LIZ() {
        Fragment fragment = this.LIZIZ;
        if (fragment != null) {
            Intrinsics.checkNotNull(fragment);
            return fragment.getActivity();
        }
        return this.LIZ;
    }

    public final void LJ() {
        String string;
        try {
            AlbumSelectState albumSelectState = AlbumSelectState.ONLY_MULTI_PHOTO;
            this.LJI = UUID.randomUUID().toString();
            if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
                Creation creation = CreationDslKt.creation(new ALambdaS116S0101000_12(this, 10003, 4));
                Activity activityLIZ = LIZ();
                if (activityLIZ != null) {
                    AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                    asyncServiceAsyncSpi.withDialog(activityLIZ);
                    asyncServiceAsyncSpi.execute(new ALambdaS485S0200000_12(this, creation, 84));
                    return;
                }
                return;
            }
            C681840Qi3 c681840Qi3 = new C681840Qi3(15);
            c681840Qi3.LIZIZ = this.LJI;
            c681840Qi3.LIZJ = "album_upload";
            c681840Qi3.LJJIIJ(albumSelectState);
            int i = this.LJII;
            int i2 = this.LJIIIIZZ;
            Activity activityLIZ2 = LIZ();
            if (activityLIZ2 != null) {
                string = activityLIZ2.getString(R.string.__res_0x7f116727);
            } else {
                string = null;
            }
            c681840Qi3.LJIJJ(i, i2, string);
            c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_TICK);
            c681840Qi3.LJFF(0, this.LIZJ);
            c681840Qi3.LJIIL("最多选择一张图片");
            Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
            bundleLIZLLL.putBoolean("key_photo_select_show_gif", false);
            Activity activityLIZ3 = LIZ();
            if (activityLIZ3 != null) {
                AsyncService<IExternalService> asyncServiceAsyncSpi2 = IExternalService.Companion.asyncSpi(null);
                asyncServiceAsyncSpi2.withDialog(activityLIZ3);
                asyncServiceAsyncSpi2.execute(new ALambdaS64S0201000_12(this, bundleLIZLLL, 10003, 8));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.edi.cov3", "stgalac", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            C531730KmW.LIZ(this.LIZ, this.LIZIZ, 10003);
        }
    }

    public C536610KuO(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = null;
        this.LIZJ = 1;
        this.LIZLLL = "";
        this.LJ = "musiclistCover.png";
        this.LJFF = "";
        this.LJII = 250;
        this.LJIIIIZZ = 250;
    }

    public final String LIZIZ(Uri uri) {
        if (uri == null) {
            return null;
        }
        String strConvertUriToPath = BdFileUtils.convertUriToPath(this.LIZ, uri);
        if (StringUtils.isEmpty(strConvertUriToPath)) {
            UIUtils.displayToastWithIcon(this.LIZ, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
            return null;
        }
        if (!new File(strConvertUriToPath).exists()) {
            UIUtils.displayToastWithIcon(this.LIZ, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
            return null;
        }
        return strConvertUriToPath;
    }

    public final Uri LIZJ(String str) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            try {
                File file2 = new File(this.LIZLLL);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.edi.cov3", "gtem1fiuri", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return Uri.fromFile(file);
    }

    public final void LJFF(final int i) {
        Activity context = this.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if ((!TargetSdkAdaptKt.needAdaptToTarget34() || ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) && ((!TargetSdkAdaptKt.needAdaptToTarget33() || ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_IMAGES") != 0) && ContextCompat.checkSelfPermission(context, "android.permission.READ_EXTERNAL_STORAGE") != 0)) {
            try {
                String[] strArrLIZ = C536620KuP.LIZ();
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(this.LIZ, TokenCert.Companion.with("bpea-cover_change_need_album"));
                ezPermissionRequestBuilderWith.permissions((String[]) Arrays.copyOf(strArrLIZ, strArrLIZ.length));
                ezPermissionRequestBuilderWith.request(new PermissionResultListener(i) { // from class: X.0KY5
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                        if (grantedList.size() > 0) {
                            C536610KuO c536610KuO = this.a;
                            c536610KuO.getClass();
                            c536610KuO.LJ();
                        } else {
                            if (ActivityCompat.shouldShowRequestPermissionRationale(this.a.LIZ, deniedList.get(0))) {
                                return;
                            }
                            C536610KuO c536610KuO2 = this.a;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C0X1W.LIZLLL(c536610KuO2.LIZ, R.string.__res_0x7f118646, R.string.__res_0x7f110cca, null, R.string.__res_0x7f11363b, new ACListenerS540S0100000_12(c536610KuO2, 3)));
                        }
                    }
                });
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla6.edi.cov3", "stgalac", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return;
            }
        }
        LJ();
    }

    public final void LIZLLL(Uri uri, boolean z, int i, String str, PageContext pageContext) {
        Context context;
        Uri uriWithAppendedId = uri;
        if (uriWithAppendedId == null) {
            return;
        }
        if (z) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.edi.cov3", "stcroimac", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        Fragment fragment = this.LIZIZ;
        if (fragment != null) {
            Intrinsics.checkNotNull(fragment);
            context = fragment.getContext();
        } else {
            context = this.LIZ;
        }
        if (context == null) {
            return;
        }
        String originalUrl = BdFileUtils.convertUriToPath(this.LIZ, uriWithAppendedId);
        int iDip2Px = (int) UIUtils.dip2Px(context, 30.0f);
        Fragment fragment2 = this.LIZIZ;
        if (fragment2 == null) {
            Activity activity = this.LIZ;
            Intrinsics.checkNotNull(originalUrl);
            int i2 = this.LJII;
            int i3 = this.LJIIIIZZ;
            String musicListId = this.LJFF;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
            Intrinsics.checkNotNullParameter(musicListId, "musicListId");
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//musiclist/crop");
            smartRouteBuildRoute.withParam("original_url", originalUrl);
            smartRouteBuildRoute.withParam("rect_ratio", 1.0f);
            smartRouteBuildRoute.withParam("rect_margin", iDip2Px);
            smartRouteBuildRoute.withParam("extra_min_width", i2);
            smartRouteBuildRoute.withParam("extra_min_height", i3);
            smartRouteBuildRoute.withParam("extra_is_from_camera", z);
            smartRouteBuildRoute.withParam("enter_from", str);
            smartRouteBuildRoute.withParam("extra_request_code", i);
            smartRouteBuildRoute.withParam("extra_playlist_code", musicListId);
            smartRouteBuildRoute.withParam("EXTRA_KEY_PAGE_CONTEXT", pageContext);
            smartRouteBuildRoute.open(10000);
            return;
        }
        Intrinsics.checkNotNull(fragment2);
        Intrinsics.checkNotNull(originalUrl);
        int i4 = this.LJII;
        int i5 = this.LJIIIIZZ;
        String musicListId2 = this.LJFF;
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        Intrinsics.checkNotNullParameter(musicListId2, "musicListId");
        Intent intent = new Intent(fragment2.getContext(), (Class<?>) MusiclistCoverCropActivity.class);
        intent.putExtra("original_url", originalUrl);
        intent.putExtra("rect_ratio", 1.0f);
        intent.putExtra("rect_margin", iDip2Px);
        intent.putExtra("extra_min_width", i4);
        intent.putExtra("extra_min_height", i5);
        intent.putExtra("extra_is_from_camera", z);
        intent.putExtra("enter_from", str);
        intent.putExtra("extra_request_code", i);
        intent.putExtra("extra_playlist_code", musicListId2);
        intent.putExtra("EXTRA_KEY_PAGE_CONTEXT", pageContext);
        fragment2.startActivityForResult(intent, 10000);
    }
}
