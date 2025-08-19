package X;

import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;

/* renamed from: X.1Fsv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325021Fsv {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC2325031Fsw LIZ(ShoppingGuideViewModel shoppingGuideViewModel) {
        if (shoppingGuideViewModel != null) {
            return shoppingGuideViewModel.i;
        }
        return null;
    }

    public static String LIZLLL(ShoppingGuideViewModel shoppingGuideViewModel) {
        String strLIZ;
        InterfaceC2325031Fsw interfaceC2325031FswLIZ = LIZ(shoppingGuideViewModel);
        if (interfaceC2325031FswLIZ == null || (strLIZ = interfaceC2325031FswLIZ.LIZ()) == null) {
            return "";
        }
        return strLIZ;
    }

    public static String LIZIZ(ShoppingGuideViewModel shoppingGuideViewModel) {
        C2325001Fst c2325001FstLIZIZ;
        InterfaceC2325031Fsw interfaceC2325031FswLIZ = LIZ(shoppingGuideViewModel);
        if (interfaceC2325031FswLIZ != null && (c2325001FstLIZIZ = interfaceC2325031FswLIZ.LIZIZ()) != null) {
            return c2325001FstLIZIZ.LIZLLL;
        }
        return null;
    }

    public static String LIZJ(ShoppingGuideViewModel shoppingGuideViewModel) {
        C2325001Fst c2325001FstLIZIZ;
        InterfaceC2325031Fsw interfaceC2325031FswLIZ = LIZ(shoppingGuideViewModel);
        if (interfaceC2325031FswLIZ != null && (c2325001FstLIZIZ = interfaceC2325031FswLIZ.LIZIZ()) != null) {
            return c2325001FstLIZIZ.LIZ;
        }
        return null;
    }

    public static String LJ(ShoppingGuideViewModel shoppingGuideViewModel) {
        C2325001Fst c2325001FstLIZIZ;
        String str;
        InterfaceC2325031Fsw interfaceC2325031FswLIZ = LIZ(shoppingGuideViewModel);
        if (interfaceC2325031FswLIZ == null || (c2325001FstLIZIZ = interfaceC2325031FswLIZ.LIZIZ()) == null || (str = c2325001FstLIZIZ.LJFF) == null) {
            return "search_order_center_guide_bot";
        }
        return str;
    }

    public static String LJFF(ShoppingGuideViewModel shoppingGuideViewModel) {
        C2325001Fst c2325001FstLIZIZ;
        InterfaceC2325031Fsw interfaceC2325031FswLIZ = LIZ(shoppingGuideViewModel);
        if (interfaceC2325031FswLIZ != null && (c2325001FstLIZIZ = interfaceC2325031FswLIZ.LIZIZ()) != null) {
            return c2325001FstLIZIZ.LIZJ;
        }
        return null;
    }
}
