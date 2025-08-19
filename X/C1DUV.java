package X;

import android.view.View;
import com.ss.android.ugc.aweme.tools.infini.music.soundeffect.SoundEffectListFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DUV, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DUV {
    public final Map<SoundEffectListFragment.PanelState, View> LIZ = new LinkedHashMap();
    public SoundEffectListFragment.PanelState LIZIZ = SoundEffectListFragment.PanelState.Default;

    public final View LIZIZ(SoundEffectListFragment.PanelState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        SoundEffectListFragment.PanelState panelState = this.LIZIZ;
        if (panelState == state) {
            return (View) ((LinkedHashMap) this.LIZ).get(state);
        }
        View view = (View) ((LinkedHashMap) this.LIZ).get(panelState);
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = (View) ((LinkedHashMap) this.LIZ).get(state);
        if (view2 != null) {
            view2.setVisibility(0);
        }
        this.LIZIZ = state;
        return (View) ((LinkedHashMap) this.LIZ).get(state);
    }

    public final void LIZ(SoundEffectListFragment.PanelState state, View view) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.put(state, view);
    }
}
