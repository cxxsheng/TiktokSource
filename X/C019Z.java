package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;

@ABKey("live_preview_mix_live_room_config")
/* renamed from: X.019Z, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019Z {

    @Group(isDefault = true, value = "默认")
    public static final C360201Lh LIZ = new C360201Lh(CollectionsKt__CollectionsJVMKt.listOf("homepage_hot"), Boolean.FALSE, Boolean.FALSE);

    @JvmStatic
    public static final C360201Lh LIZ() {
        return (C360201Lh) ABManager.getInstance().getValueSafely(true, "live_preview_mix_live_room_config", 31744, C360201Lh.class, LIZ);
    }
}
