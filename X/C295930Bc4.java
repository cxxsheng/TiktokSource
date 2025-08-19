package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bc4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295930Bc4 implements InterfaceC295990BcA<C296030BcE, IBaseUser> {
    public static final C295930Bc4 LIZ = new C295930Bc4();
    public static final C296030BcE LIZIZ = C296030BcE.LIZ;
    public static WeakReference<IBaseUser> LIZJ;

    @Override // X.InterfaceC295990BcA
    public final /* synthetic */ String LIZLLL() {
        return "";
    }

    @Override // X.InterfaceC295990BcA
    public final AbstractC296050BcG LIZIZ() {
        return LIZIZ;
    }

    public final boolean LJ() {
        IBaseUseHonor userHonor;
        WeakReference<IBaseUser> weakReference = LIZJ;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            weakReference = null;
        }
        IBaseUser iBaseUser = weakReference.get();
        if (iBaseUser == null || (userHonor = iBaseUser.getUserHonor()) == null || userHonor.getNewImIconWithLevel() == null) {
            return false;
        }
        return true;
    }

    public final void LJFF(IBaseUser iBaseUser) {
        LIZJ = new WeakReference<>(iBaseUser);
    }

    @Override // X.InterfaceC295990BcA
    public final View LIZ(Context context, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d37f9, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC295990BcA
    public final void LIZJ(View view, Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(view, "view");
        WeakReference<IBaseUser> weakReference = LIZJ;
        IImageModel newImIconWithLevel = null;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            weakReference = null;
        }
        IBaseUser iBaseUser = weakReference.get();
        if (iBaseUser == null) {
            return;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m5l);
        imageView.setVisibility(0);
        IBaseUseHonor userHonor = iBaseUser.getUserHonor();
        if (userHonor != null && (newImIconWithLevel = userHonor.getNewImIconWithLevel()) != null) {
            int width = newImIconWithLevel.getWidth();
            int height = newImIconWithLevel.getHeight();
            if (width > 0 && height > 0) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.width = (int) UtilityKotlinExtentionsKt.LJIIIZ(width);
                layoutParams.height = (int) UtilityKotlinExtentionsKt.LJIIIZ(height);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            }
        }
        ImageUtil.LJ(imageView, newImIconWithLevel, 0);
    }
}
