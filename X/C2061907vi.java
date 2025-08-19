package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("sticker_preview_resolution_downgrade")
/* renamed from: X.07vi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2061907vi {

    @Group("默认关闭")
    public static final C2061807vh LIZ = new C2061807vh(Boolean.FALSE, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());

    public static C2061807vh LIZ() {
        return (C2061807vh) SettingsManager.getInstance().getValueSafely("sticker_preview_resolution_downgrade", C2061807vh.class, LIZ);
    }
}
