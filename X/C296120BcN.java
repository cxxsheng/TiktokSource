package X;

import android.content.Context;
import android.graphics.drawable.NinePatchDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IFansClubData;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserBadge;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.IListTag;
import com.bytedance.android.live.liveinteract.plantform.model.IListTagEcomFansClubContent;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296120BcN implements InterfaceC295990BcA<C296110BcM, C17X1> {
    public static final C296120BcN LIZ = new C296120BcN();
    public static final C296110BcM LIZIZ = C296110BcM.LIZ;
    public static WeakReference<C17X1> LIZJ;

    @Override // X.InterfaceC295990BcA
    public final String LIZLLL() {
        return "";
    }

    @Override // X.InterfaceC295990BcA
    public final AbstractC296050BcG LIZIZ() {
        return LIZIZ;
    }

    public final boolean LJFF() {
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

    public final void LJI(C17X1 c17x1) {
        LIZJ = new WeakReference<>(c17x1);
    }

    @Override // X.InterfaceC295990BcA
    public final View LIZ(Context context, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d37f7, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC295990BcA
    public final void LIZJ(View view, Function1<? super View, Unit> function1) {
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
        InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.0BcP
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

    public static C17X1 LJ(IBaseUser user, List list) {
        C17X2 c17x2Vw0;
        C17X1 c17x1;
        IFansClubData data;
        IUserBadge badge;
        Map<Integer, ? extends IImageModel> icons;
        IImageModel iImageModel;
        C17X2 c17x2Vw02;
        Object next;
        IListTagEcomFansClubContent ecomFansClubTag;
        IImageModel ecomFansClubTag2;
        Intrinsics.checkNotNullParameter(user, "user");
        C296130BcO c296130BcOLIZ = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((IListTag) next).getType() == 5) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IListTag iListTag = (IListTag) next;
            if (iListTag != null && (ecomFansClubTag = iListTag.getEcomFansClubTag()) != null && (ecomFansClubTag2 = ecomFansClubTag.getEcomFansClubTag()) != null && ecomFansClubTag2.isValid()) {
                String clubName = ecomFansClubTag.getClubName();
                Intrinsics.checkNotNullExpressionValue(clubName, "getClubName(...)");
                C21086617Wz c21086617Wz = new C21086617Wz(0);
                String clubName2 = ecomFansClubTag.getClubName();
                Intrinsics.checkNotNullExpressionValue(clubName2, "getClubName(...)");
                IImageModel ecomFansClubTag3 = ecomFansClubTag.getEcomFansClubTag();
                Intrinsics.checkNotNullExpressionValue(ecomFansClubTag3, "getEcomFansClubTag(...)");
                return new C17X1(clubName, 0, c21086617Wz, new C296130BcO(ecomFansClubTag3, clubName2), null, false, null);
            }
        }
        if (((Number) C0Q6W.LLIIZ.getValue(null, C0Q6W.LIZ[117])).intValue() == 0) {
            InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
            if (interfaceC1614080rznLIZJ == null || (c17x2Vw02 = interfaceC1614080rznLIZJ.Vw0(user)) == null) {
                return null;
            }
            return c17x2Vw02.LIZ;
        }
        InterfaceC1614080rzn interfaceC1614080rznLIZJ2 = C1635900sYz.LIZJ();
        if (interfaceC1614080rznLIZJ2 == null || (c17x2Vw0 = interfaceC1614080rznLIZJ2.Vw0(user)) == null || (c17x1 = c17x2Vw0.LIZ) == null || (data = user.getFansClub().getData()) == null || (badge = data.getBadge()) == null || (icons = badge.getIcons()) == null || (iImageModel = icons.get(4)) == null) {
            return null;
        }
        iImageModel.setImageType(51);
        C296130BcO c296130BcO = c17x1.LIZLLL;
        if (c296130BcO != null) {
            c296130BcOLIZ = C296130BcO.LIZ(c296130BcO, iImageModel);
        }
        return C17X1.LIZ(c17x1, c296130BcOLIZ);
    }
}
