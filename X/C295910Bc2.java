package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bc2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295910Bc2 implements InterfaceC295990BcA<C296080BcJ, IBaseUser> {
    public static final C295910Bc2 LIZ = new C295910Bc2();
    public static final C296080BcJ LIZIZ = C296080BcJ.LIZ;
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
        List<? extends IImageModel> badgeImageListV2;
        if (((Number) C0Q6W.LLIIZ.getValue(null, C0Q6W.LIZ[117])).intValue() == 0) {
            return false;
        }
        WeakReference<IBaseUser> weakReference = LIZJ;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            weakReference = null;
        }
        IBaseUser iBaseUser = weakReference.get();
        if (iBaseUser == null || (badgeImageListV2 = iBaseUser.getBadgeImageListV2()) == null) {
            return false;
        }
        for (Object obj : badgeImageListV2) {
            if (((IImageModel) obj).getImageType() == 59) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void LJFF(IBaseUser iBaseUser) {
        LIZJ = new WeakReference<>(iBaseUser);
    }

    @Override // X.InterfaceC295990BcA
    public final View LIZ(Context context, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3801, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC295990BcA
    public final void LIZJ(View view, Function1<? super View, Unit> function1) {
        List<? extends IImageModel> badgeImageListV2;
        Intrinsics.checkNotNullParameter(view, "view");
        final HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nmv);
        WeakReference<IBaseUser> weakReference = LIZJ;
        IImageModel iImageModel = null;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            weakReference = null;
        }
        IBaseUser iBaseUser = weakReference.get();
        if (iBaseUser != null && (badgeImageListV2 = iBaseUser.getBadgeImageListV2()) != null) {
            Iterator<T> it = badgeImageListV2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((IImageModel) next).getImageType() == 59) {
                    iImageModel = next;
                    break;
                }
            }
            iImageModel = iImageModel;
        }
        LiveImageUtils.LJIILIIL(hSImageView, iImageModel, new ImageLoadListener() { // from class: X.0QFM
            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final /* synthetic */ void onFailed(IImageModel iImageModel2, Exception exc) {
                ImageLoadListener.CC.$default$onFailed(this, iImageModel2, exc);
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z) {
                ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final /* synthetic */ void onStarted(IImageModel iImageModel2) {
                ImageLoadListener.CC.$default$onStarted(iImageModel2, this);
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final void onSuccess(IImageModel iImageModel2, int i, int i2, boolean z) {
                hSImageView.setAspectRatio(i / i2);
            }
        });
        hSImageView.setVisibility(0);
    }
}
