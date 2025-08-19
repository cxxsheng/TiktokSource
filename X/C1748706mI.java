package X;

import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.06mI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1748706mI implements C07VH, InterfaceC1430650nDw {
    public final Set<Integer> a = new LinkedHashSet();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1430650nDw
    public final void markEnterSceneFromJsb(int i) {
        this.a.add(Integer.valueOf(i));
    }

    @Override // X.C0C7D
    public final void markPopupShown(int i) {
        PluginProperty<HashSet<Integer>> pluginProperty = LivePluginProperties.LIVE_NEW_ANCHOR_TASK_POPUP_SCENES;
        pluginProperty.LIZ().add(Integer.valueOf(i));
        C289910BHu.LJ(pluginProperty, pluginProperty.LIZ());
        this.a.remove(Integer.valueOf(i));
    }

    @Override // X.InterfaceC1430650nDw
    public final boolean shouldShowGuidePromptBubble(int i) {
        boolean zContains = LivePluginProperties.LIVE_NEW_ANCHOR_TASK_POPUP_SCENES.LIZ().contains(17);
        boolean zContains2 = this.a.contains(17);
        if (!zContains && zContains2) {
            return true;
        }
        return false;
    }
}
