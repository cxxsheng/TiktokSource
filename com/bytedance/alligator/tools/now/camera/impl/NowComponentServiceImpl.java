package com.bytedance.alligator.tools.now.camera.impl;

import X.C0LBC;
import X.C1233010i5A;
import X.C1301350jrO;
import X.C1383880m0V;
import X.C1403500mW9;
import X.C1404370mXY;
import X.C1404390mXa;
import X.C1770870w4g;
import X.C1771470w5e;
import X.C1771650w5w;
import X.C1771790w6A;
import X.C1771950w6Q;
import X.C1771960w6R;
import X.C1771980w6T;
import X.C1771990w6U;
import X.C1772360w75;
import X.C1773020w89;
import X.C1773090w8G;
import X.C1773950w9e;
import X.C1795780wir;
import X.C706770RhA;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.NowCameraFragment;
import com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator;
import com.bytedance.alligator.tools.now.camera.api.IMomentAlbumLauncher;
import com.bytedance.alligator.tools.now.camera.api.INewMomentMobModel;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.bytedance.alligator.tools.now.camera.api.MomentAlbumLauncherConfig;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils;
import com.bytedance.alligator.tools.now.camera.utils.CloseUtils;
import com.bytedance.alligator.tools.now.camera.utils.NowCameraPageLeakCheck;
import com.bytedance.alligator.tools.now.camera.utils.SystemPermissionUtils;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.MomentAlbumLauncher;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentExchangeExitViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import java.text.SimpleDateFormat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS442S0000000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NowComponentServiceImpl implements INowCameraComponentService {
    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final void LIZ() {
        MomentPublishManager momentPublishManager = MomentPublishManager.LIZ;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final void LJ() {
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final boolean LIZIZ() {
        return SystemPermissionUtils.LIZLLL();
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final C1773950w9e LJIIIZ() {
        return new C1773950w9e();
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final NowCameraRatio LJIIJJI() {
        Keva keva = C1770870w4g.LIZ;
        return C1770870w4g.LIZIZ;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final CameraLayoutCalculator getCameraLayoutCalculator() {
        return new C1383880m0V();
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final INewMomentMobModel newMomentMobModel() {
        C1795780wir.LIZ().getMobService().LIZ();
        return C1771990w6U.LIZIZ;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final boolean newMomentSaveLocalWhenPublish() {
        return C1772360w75.LIZ.getBoolean("save_local_when_publish", true);
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final boolean newMomentSaveLocalWithFrame() {
        return C1772360w75.LIZ.getBoolean("save_local_with_frame", false);
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final IMomentAlbumLauncher createMomentAlbumLauncher() {
        final MomentAlbumLauncher momentAlbumLauncherCreateMomentAlbumLauncher = C1795780wir.LIZ().LIZJ().createMomentAlbumLauncher();
        return new IMomentAlbumLauncher() { // from class: X.0LBE
            @Override // com.bytedance.alligator.tools.now.camera.api.IMomentAlbumLauncher
            public final void openAlbum(FragmentActivity activity, MomentAlbumLauncherConfig config) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(config, "config");
                C1772020w6X.LIZIZ(config.getEnterFrom(), config.getEnterMethod());
                String shootWay = config.getShootWay();
                String enterFrom = config.getEnterFrom();
                C1795780wir.LIZ().getMobService().Le();
                C1772020w6X.LIZ(shootWay, enterFrom, "now", "fast_direct_now");
                momentAlbumLauncherCreateMomentAlbumLauncher.openAlbum(activity, config);
            }
        };
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final void refreshCameraRatio() {
        Keva keva = C1770870w4g.LIZ;
        C1770870w4g.LIZIZ = NowCameraRatio.Companion.of(C1770870w4g.LIZ.getInt("now_camera_last_ratio", NowCameraRatio.One2One.getCode()));
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final C1771650w5w LJIILIIL(FragmentActivity fragmentActivity) {
        return C1771470w5e.LIZ(fragmentActivity);
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final NowPublishViewModel LJI(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        NowPublishViewModel.B.getClass();
        return C1771980w6T.LIZ(activity);
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final NowCameraStageViewModel LJIIIIZZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C1771790w6A.LIZ(activity);
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final C1404370mXY LJIIJ(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C1404390mXa.LIZ(activity);
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final void LJIIL(boolean z) {
        NowCameraPageLeakCheck.LJ = z;
        C1795780wir.LIZ().LIZIZ().LJ(z);
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final void LJIILJJIL(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        C1773090w8G.LIZ(imageView);
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final String getMomentVideoDir(String str) {
        return C1795780wir.LIZ().LIZ().LIZ(str);
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final void showNewMomentSettingsDialog(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CloseUtils.LIZ(context, true);
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final C1301350jrO LJII(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1301350jrO) ViewModelProviders.of(activity).get(C1301350jrO.class);
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final IMomentExchangeExitViewModel getMomentExchangeExitViewModel(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1233010i5A) ViewModelProviders.of(activity).get(C1233010i5A.class);
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final void LIZJ(AppCompatActivity activity) {
        int iLJIIIZ;
        int iLIZJ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1383880m0V c1383880m0V = new C1383880m0V();
        CameraLayoutCalculator cameraLayoutCalculator = C1773020w89.LIZ;
        C1773020w89.LIZ = c1383880m0V;
        Integer num = C1773020w89.LIZIZ;
        if (num != null) {
            iLJIIIZ = num.intValue();
        } else {
            iLJIIIZ = C706770RhA.LJIIIZ(activity);
        }
        Integer num2 = C1773020w89.LIZJ;
        if (num2 != null) {
            iLIZJ = num2.intValue();
        } else {
            iLIZJ = C706770RhA.LIZJ(activity) - C706770RhA.LJFF(activity);
        }
        C1773020w89.LJII(activity, iLJIIIZ, iLIZJ, true);
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final String saveBitmapToLocal(Bitmap bitmap, String str) {
        return C0LBC.LIZLLL(bitmap, 0, false, str, 46);
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final NowCameraFragment LIZLLL(Function1 listener, Function1 function1, C1403500mW9 c1403500mW9) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        NowCameraFragment nowCameraFragment = new NowCameraFragment();
        nowCameraFragment.e = listener;
        nowCameraFragment.f = c1403500mW9;
        function1.invoke(nowCameraFragment.c);
        return nowCameraFragment;
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final void LJFF(long j, String contentType, String contentSource, String downloadType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(contentSource, "contentSource");
        Intrinsics.checkNotNullParameter(downloadType, "downloadType");
        String str = C1771950w6Q.LIZ;
        C1771950w6Q.LJIIIZ = new C1771960w6R(j, contentType, contentSource, downloadType);
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final void saveDualBgImageForLocal(final Context context, Uri uri, final String str, final Long l) {
        Intrinsics.checkNotNullParameter(context, "context");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(uri);
        lightenImageRequestBuilderLoad.with(context);
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0w6S
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                INowCameraComponentService.DefaultImpls.saveLocalMomentToAlbumAsync$default(this.a, context, str, C0LBC.LIZLLL(bitmap, 0, false, null, 62), l, false, null, 48, null);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                Unit unit;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveDualBgImageForLocal onFailed: ");
                if (th != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                sb.append(unit);
                C1771850w6G.LIZJ("Polaroid", StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService
    public final void saveLocalMomentToAlbumAsync(Context context, String str, String str2, Long l, boolean z, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (function1 != null) {
            SimpleDateFormat simpleDateFormat = CloseSaveLocalUtils.LIZ;
            CloseSaveLocalUtils.LJ(context, str2, false, str, z, l, new ALambdaS966S0100000_29(function1, (Function1<? super Boolean, Unit>) 1));
        } else {
            SimpleDateFormat simpleDateFormat2 = CloseSaveLocalUtils.LIZ;
            CloseSaveLocalUtils.LJI(context, str2, false, str, z, l, AFLambdaS442S0000000_29.get$arr$(0), 12);
        }
    }
}
