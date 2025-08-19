package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.debugtools.DebugToastUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.IScreenshotCommonModel;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeScreenShotParamsGroup;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15lS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20655915lS implements IScreenshotCommonModel {
    public final SharePackage LIZ;
    public final Activity LIZIZ;
    public final ShareQrCodeParams LIZJ;
    public final Lazy LIZLLL;

    @Override // com.ss.android.ugc.aweme.share.IScreenshotCommonModel
    public final SharePackage getSharePackage() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.IScreenshotCommonModel
    public final ViewGroup getPreview() {
        Parcelable parcelable = this.LIZ.getExtras().getParcelable("origin_pic");
        if (!(parcelable instanceof Bitmap)) {
            parcelable = null;
        }
        Parcelable parcelable2 = this.LIZ.getExtras().getParcelable("dest_pic");
        if (!(parcelable2 instanceof Bitmap)) {
            parcelable2 = null;
        }
        if (parcelable != null && parcelable2 != null) {
            return ShareQrCodeManager.LJI((ShareQrcodeConfig) this.LIZLLL.getValue(), "default");
        }
        Lazy lazy = DebugToastUtils.LIZ;
        DebugToastUtils.LIZ("无法获取到预览图，因Bitmap为空", "screenshot_share_tips");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v24, types: [T, com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeScreenShotParamsGroup] */
    public C20655915lS(FragmentActivity activity, Fragment fragment, SharePackage sharePackage) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = sharePackage;
        this.LIZIZ = activity;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = ShareQrCodeScreenShotParamsGroup.INSTANCE;
        }
        this.LIZJ = (ShareQrCodeParams) callScope.getCallResult().value;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 572));
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage");
        Aweme aweme = ((AwemeSharePackage) sharePackage).a;
        Set<Integer> set = AwemeSharePackage.b;
        AwemeSharePackage awemeSharePackageLJIIIIZZ = AwemeSharePackage.Companion.LJIIIIZZ(aweme, activity, 0, "", "", null);
        C1085290eEu c1085290eEu = new C1085290eEu(activity, aweme, fragment);
        C1082940eB7 c1082940eB7 = new C1082940eB7(aweme, awemeSharePackageLJIIIIZZ, new InterfaceC2238708j8() { // from class: X.085K
            @Override // X.InterfaceC2238708j8
            public final void onInternalEvent(C21629419e5 c21629419e5) {
            }
        }, null);
        if (aweme.getAwemeControl().canShare() && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            z = true;
        } else {
            z = false;
        }
        if (ShareFeedImpl.LJJI().LIZ(awemeSharePackageLJIIIIZZ, c1085290eEu, c1082940eB7, ChannelKey.qrCode.getValue(), new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0)) != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sharePackage.getExtras().putBoolean("is_qr_code_enabled", z && z2);
    }
}
