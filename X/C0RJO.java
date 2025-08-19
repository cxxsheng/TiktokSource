package X;

import com.ss.android.ugc.aweme.sticker.StickerInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0RJO, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RJO {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"prop_reuse", "prop_collect", "homepage_prop_maker", "favorite_prop", "single_song", "prop_page", "qr_code", "challenge", "prop_plus_icon", "direct_shoot", "outer_rec", "outer_save", "bubble_rec", "prop_search", "prop_recommend", "error_default_prop", "prop_card", "publish_card", "flash_mob_page", "flash_mob_sticker", "flash_mob_shoot_button", "flash_mob_topboard", "flash_mob_topboard_feed", "flash_mob_recom_tag", "inspiration_tab"});

    public static final String LIZ(StickerInfo stickerInfo) {
        if (stickerInfo == null) {
            return "";
        }
        return LIZIZ(stickerInfo.getPropSource(), stickerInfo.getNeedFilter());
    }

    public static final String LIZIZ(String str, boolean z) {
        if (str != null && str.length() != 0) {
            if (!z) {
                return str;
            }
            if (str != null) {
                if (StringsKt__StringsJVMKt.startsWith$default(str, "prop_panel_", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "编辑页_prop_panel_", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "编辑页_prop_panel_面板_", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "拍摄页_prop_panel_面板_", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "拍摄页_prop_panel_slider_bar", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "prop_inspiration_", false, 2, null)) {
                    if (!Intrinsics.areEqual(str, "prop_panel_prop_reuse") && !Intrinsics.areEqual(str, "prop_panel_challenge")) {
                        return str;
                    }
                    if (str == null) {
                        return "other";
                    }
                }
                Iterator<T> it = LIZ.iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                        return str;
                    }
                }
                return "other";
            }
            return "other";
        }
        return "";
    }
}
