package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.079D, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C079D {
    public static final Set<String> LIZ = LivePluginProperties.LIVE_GAME_TOOLBAR_RED_DOT_LOCAL_SETTING.LIZ();

    @JvmStatic
    public static final boolean LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return LIZ.contains(name);
    }

    @JvmStatic
    public static final void LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Set<String> set = LIZ;
        set.add(name);
        PluginProperty<Set<String>> pluginProperty = LivePluginProperties.LIVE_GAME_TOOLBAR_RED_DOT_LOCAL_SETTING;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, set);
        C1673506aA.LJFF().LIZLLL(ToolbarButton.INTERACT_GAME, new C079E());
    }
}
