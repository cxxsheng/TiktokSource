package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtension;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555430Lje {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(Aweme aweme) {
        String str;
        if (AwemeExtension.LJ(aweme)) {
            str = "long_press";
        } else {
            str = "click_im_photo_more";
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_method", str));
    }

    public static void LIZIZ(String str, Map map, boolean z) {
        String str2;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, str);
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("panel_type", "share_panel");
        c1849320y7D.LJJIFFI("enter_from", "chat");
        c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) map);
        if (z) {
            str2 = "click_im_photo_more_panel";
        } else {
            str2 = "show_im_photo_more_panel";
        }
        C1866710yZG.LJFF(str2, c1849320y7D.builder());
    }

    public static void LIZJ(String str, Map params, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, str);
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) params);
        if (z) {
            str2 = "photo_album_click";
        } else {
            str2 = "photo_album_show";
        }
        C1866710yZG.LJFF(str2, c1849320y7D.builder());
    }

    public static void LIZLLL(String str, Map map, boolean z) {
        String str2;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, str);
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("panel_type", "manage_panel");
        c1849320y7D.LJJIFFI("enter_method", "click_im_photo_more");
        c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) map);
        if (z) {
            str2 = "click_im_photo_more_panel";
        } else {
            str2 = "show_im_photo_more_panel";
        }
        C1866710yZG.LJFF(str2, c1849320y7D.builder());
    }
}
