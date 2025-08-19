package X;

import android.content.Context;
import android.graphics.drawable.NinePatchDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdk.config.LIVE_SEPARATE_SUBSCRIBE_BADGE;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bbq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295790Bbq implements InterfaceC295390BbC<C295460BbJ, C17X1> {
    public static final C295790Bbq LIZ = new C295790Bbq();
    public static final C295460BbJ LIZIZ = C295460BbJ.LIZ;
    public static WeakReference<C17X1> LIZJ;

    @Override // X.InterfaceC295390BbC
    public final AbstractC295400BbD LIZIZ() {
        return LIZIZ;
    }

    public final boolean LJ() {
        WeakReference<C17X1> weakReference = LIZJ;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            weakReference = null;
        }
        C17X1 c17x1 = weakReference.get();
        if (c17x1 != null && c17x1.LIZIZ() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC295390BbC
    public final void LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        WeakReference<C17X1> weakReference = LIZJ;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            weakReference = null;
        }
        final C17X1 c17x1 = weakReference.get();
        if (c17x1 == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_v_res_0x7f0a3983);
        final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1_h_res_0x7f0ab7a5);
        IImageModel iImageModelLIZIZ = c17x1.LIZIZ();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
        InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.0Bbt
            @Override // X.InterfaceC1606730rnw
            public final void onFail() {
            }

            @Override // X.InterfaceC1606730rnw
            public final void LIZ(NinePatchDrawable ninePatchDrawable) {
                Intrinsics.checkNotNullParameter(ninePatchDrawable, "ninePatchDrawable");
                textView.setText(c17x1.LIZ);
            }
        };
        companion.getClass();
        ResizableImageLoader.Companion.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iImageModelLIZIZ, interfaceC1606730rnw, 0.0f);
    }

    public static C17X1 LIZLLL(User user) {
        C17X2 c17x2Vw0;
        C17X1 c17x1;
        ImageModel imageModel;
        C17X2 c17x2Vw02;
        Intrinsics.checkNotNullParameter(user, "user");
        Integer value = LIVE_SEPARATE_SUBSCRIBE_BADGE.INSTANCE.getValue();
        C296130BcO c296130BcOLIZ = null;
        if (value != null && value.intValue() == 0) {
            InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
            if (interfaceC1614080rznLIZJ == null || (c17x2Vw02 = interfaceC1614080rznLIZJ.Vw0(user)) == null) {
                return null;
            }
            return c17x2Vw02.LIZ;
        }
        InterfaceC1614080rzn interfaceC1614080rznLIZJ2 = C1635900sYz.LIZJ();
        if (interfaceC1614080rznLIZJ2 == null || (c17x2Vw0 = interfaceC1614080rznLIZJ2.Vw0(user)) == null || (c17x1 = c17x2Vw0.LIZ) == null || (imageModel = user.getFansClub().getData().badge.icons.get(4)) == null) {
            return null;
        }
        imageModel.setImageType(51);
        C296130BcO c296130BcO = c17x1.LIZLLL;
        if (c296130BcO != null) {
            c296130BcOLIZ = C296130BcO.LIZ(c296130BcO, imageModel);
        }
        return C17X1.LIZ(c17x1, c296130BcOLIZ);
    }

    @Override // X.InterfaceC295390BbC
    public final View LIZ(Context context, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d37fb, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
