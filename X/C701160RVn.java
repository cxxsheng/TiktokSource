package X;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.EffectSdkInfo;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.aweme.tools.live.sticker.LiveStickerModule$addPixelLoopStickerSafelyProcessor$2;
import kotlin.jvm.internal.ALambdaS1003S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701160RVn extends C0RQ2 implements StickerViewStateListener {
    public final FragmentActivity b;
    public final InterfaceC701250RVw c;
    public final InterfaceC701260RVx d;
    public C701170RVo e;
    public UploadPicData f;

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJI(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJII(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJIILLIIL() {
    }

    @Override // X.C0RQ2
    public final void LJ() {
        C701170RVo c701170RVo = this.e;
        if (c701170RVo != null) {
            c701170RVo.LIZIZ.setVisibility(8);
        }
        C701170RVo c701170RVo2 = this.e;
        if (c701170RVo2 != null) {
            c701170RVo2.LIZLLL.LLLLIL(-1, null);
        }
        this.f = null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0RVv] */
    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LIZIZ(View stickerView) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        ViewStubCompat viewStubCompat = (ViewStubCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.zah);
        if (viewStubCompat != null) {
            this.e = new C701170RVo(viewStubCompat, new InterfaceC701260RVx() { // from class: X.0RVv
                @Override // X.InterfaceC701260RVx
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.InterfaceC701260RVx
                public final void LIZLLL(String key, String path) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(path, "path");
                }

                @Override // X.InterfaceC701260RVx
                public final void LIZJ() {
                    C701160RVn c701160RVn = this.LIZ;
                    if (c701160RVn.d.LIZIZ()) {
                        C1434690nKS.LIZ(c701160RVn.b, C1FDU.LIZ().LIZ(c701160RVn.b, c701160RVn.c.LIZIZ(null), 10001), BuildConfig.VERSION_CODE, new ALambdaS1003S0100000_16(c701160RVn, 15));
                    }
                }

                @Override // X.InterfaceC701260RVx
                public final void LIZ(String key) {
                    String algorithmImgK;
                    Intrinsics.checkNotNullParameter(key, "key");
                    C701160RVn c701160RVn = this.LIZ;
                    InterfaceC701260RVx interfaceC701260RVx = c701160RVn.d;
                    UploadPicData uploadPicData = c701160RVn.f;
                    if (uploadPicData == null || (algorithmImgK = uploadPicData.getAlgorithmImgK()) == null) {
                        algorithmImgK = "";
                    }
                    interfaceC701260RVx.LIZ(algorithmImgK);
                }

                @Override // X.InterfaceC701260RVx
                public final void LJ(String key, String path, boolean z) {
                    String algorithmImgK;
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(path, "path");
                    C701160RVn c701160RVn = this.LIZ;
                    InterfaceC701260RVx interfaceC701260RVx = c701160RVn.d;
                    UploadPicData uploadPicData = c701160RVn.f;
                    if (uploadPicData == null || (algorithmImgK = uploadPicData.getAlgorithmImgK()) == null) {
                        algorithmImgK = "";
                    }
                    interfaceC701260RVx.LJ(algorithmImgK, path, z);
                }
            });
        }
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        EffectSdkInfo effectSdkInfoLIZIZ = C701270RVy.LIZIZ(session.LIZ, false);
        if (!C0RQX.LJJIJIL(session.LIZ, "background_photo_for_live") || effectSdkInfoLIZIZ == null || !effectSdkInfoLIZIZ.LIZ) {
            return false;
        }
        return true;
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        if (!CreativePermissionManager.LJFF(23, this.b)) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1166c4, this.b);
            return;
        }
        if (this.f == null) {
            this.f = new UploadPicData();
        }
        UploadPicData uploadPicData = this.f;
        if (uploadPicData != null) {
            uploadPicData.parseAlgorithm(session.LIZ.getSdkExtra(), null);
        }
        C701170RVo c701170RVo = this.e;
        if (c701170RVo != null) {
            c701170RVo.LIZIZ.setVisibility(0);
        }
    }

    public C701160RVn(AppCompatActivity activity, C695950RBm photoPackager, LiveStickerModule$addPixelLoopStickerSafelyProcessor$2 listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(photoPackager, "photoPackager");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = activity;
        this.c = photoPackager;
        this.d = listener;
    }
}
