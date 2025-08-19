package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("new_story_feed_interaction_config")
/* renamed from: X.08nl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2267408nl {

    @Group(isDefault = true, value = "默认配置")
    public static final C2267308nk LIZ = new C2267308nk(4, 4, "等 %s 个朋友", "26FFFFFF");

    public static C2267308nk LIZ() {
        return (C2267308nk) ABManager.getInstance().getValueSafely(true, "new_story_feed_interaction_config", 31744, C2267308nk.class, LIZ);
    }
}
