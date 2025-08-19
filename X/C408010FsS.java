package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("search_goods_detail_show_mob_opt_config")
/* renamed from: X.0FsS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408010FsS {
    public static final C408000FsR LIZ;

    static {
        C408000FsR c408000FsR = new C408000FsR(true, new ArrayList(), CollectionsKt__CollectionsKt.mutableListOf("goods_detail"));
        C408000FsR c408000FsR2 = (C408000FsR) SettingsManager.getInstance().getValueSafely("search_goods_detail_show_mob_opt_config", C408000FsR.class, c408000FsR);
        if (c408000FsR2 != null) {
            c408000FsR = c408000FsR2;
        }
        LIZ = c408000FsR;
    }
}
