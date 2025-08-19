package com.bytedance.alligator.tools.now.camera.api;

import X.C1301350jrO;
import X.C1403500mW9;
import X.C1404370mXY;
import X.C1771650w5w;
import X.C1773950w9e;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.alligator.tools.now.camera.NowCameraFragment;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentExchangeExitViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public interface INowCameraComponentService {
    void LIZ();

    boolean LIZIZ();

    void LIZJ(AppCompatActivity appCompatActivity);

    NowCameraFragment LIZLLL(Function1 function1, Function1 function12, C1403500mW9 c1403500mW9);

    void LJ();

    void LJFF(long j, String str, String str2, String str3);

    NowPublishViewModel LJI(AppCompatActivity appCompatActivity);

    C1301350jrO LJII(AppCompatActivity appCompatActivity);

    NowCameraStageViewModel LJIIIIZZ(FragmentActivity fragmentActivity);

    C1773950w9e LJIIIZ();

    C1404370mXY LJIIJ(AppCompatActivity appCompatActivity);

    NowCameraRatio LJIIJJI();

    void LJIIL(boolean z);

    C1771650w5w LJIILIIL(FragmentActivity fragmentActivity);

    void LJIILJJIL(ImageView imageView);

    IMomentAlbumLauncher createMomentAlbumLauncher();

    CameraLayoutCalculator getCameraLayoutCalculator();

    IMomentExchangeExitViewModel getMomentExchangeExitViewModel(FragmentActivity fragmentActivity);

    String getMomentVideoDir(String str);

    INewMomentMobModel newMomentMobModel();

    boolean newMomentSaveLocalWhenPublish();

    boolean newMomentSaveLocalWithFrame();

    void refreshCameraRatio();

    String saveBitmapToLocal(Bitmap bitmap, String str);

    void saveDualBgImageForLocal(Context context, Uri uri, String str, Long l);

    void saveLocalMomentToAlbumAsync(Context context, String str, String str2, Long l, boolean z, Function1<? super Boolean, Unit> function1);

    void showNewMomentSettingsDialog(FragmentActivity fragmentActivity);

    public static final class DefaultImpls {
        public static /* synthetic */ void saveLocalMomentToAlbumAsync$default(INowCameraComponentService iNowCameraComponentService, Context context, String str, String str2, Long l, boolean z, Function1 function1, int i, Object obj) {
            boolean z2 = z;
            Long l2 = l;
            String str3 = str;
            if (obj == null) {
                Function1 function12 = null;
                if ((i & 2) != 0) {
                    str3 = null;
                }
                if ((i & 8) != 0) {
                    l2 = null;
                }
                if ((i & 16) != 0) {
                    z2 = true;
                }
                if ((i & 32) == 0) {
                    function12 = function1;
                }
                iNowCameraComponentService.saveLocalMomentToAlbumAsync(context, str3, str2, l2, z2, function12);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveLocalMomentToAlbumAsync");
        }
    }
}
