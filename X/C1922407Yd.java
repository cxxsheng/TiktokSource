package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_ENABLE_ANNIEX_INTERACTIVE_CONTAINER;
import com.bytedance.android.livesdk.interactivity.interactive.EpisodeInteractiveContext;
import com.bytedance.android.livesdk.interactivity.interactive.episode.EpisodeInteractiveAnnieXWidget;
import com.bytedance.android.livesdk.interactivity.interactive.episode.EpisodeInteractiveWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Yd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1922407Yd implements C06H3, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C06H3
    public final Class<? extends Widget> LIZ() {
        if (Intrinsics.areEqual(LiveConfigSettingKeysCollection$LIVE_ENABLE_ANNIEX_INTERACTIVE_CONTAINER.INSTANCE.getValue(), Boolean.TRUE)) {
            return EpisodeInteractiveAnnieXWidget.class;
        }
        return EpisodeInteractiveWidget.class;
    }

    @Override // X.C06H3
    public final Class<? extends Widget> LIZIZ() {
        if (Intrinsics.areEqual(LiveConfigSettingKeysCollection$LIVE_ENABLE_ANNIEX_INTERACTIVE_CONTAINER.INSTANCE.getValue(), Boolean.TRUE)) {
            return C1636530sa0.class;
        }
        return C1636540sa1.class;
    }

    @Override // X.C06H3
    public final EpisodeInteractiveContext LIZJ() {
        EpisodeInteractiveContext episodeInteractiveContext = new EpisodeInteractiveContext();
        ((InterfaceC1702506eq) episodeInteractiveContext.b.LIZ(episodeInteractiveContext, EpisodeInteractiveContext.j[0])).LIZLLL(new InterfaceC1478290oSm<String, String>() { // from class: X.07Ye
            public final Map<String, String> LIZ = new HashMap();

            @Override // X.InterfaceC1478290oSm
            public final void clear() {
                ((HashMap) this.LIZ).clear();
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.lang.String] */
            @Override // X.InterfaceC1478290oSm
            public final String get(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return ((HashMap) this.LIZ).get(key);
            }

            @Override // X.InterfaceC1478290oSm
            public final void put(String key, String str) {
                Intrinsics.checkNotNullParameter(key, "key");
                ((HashMap) this.LIZ).put(key, str);
            }
        });
        return episodeInteractiveContext;
    }

    @Override // X.C06H3
    public final void LIZLLL(DataCenter dataCenter, boolean z) {
        EpisodeInteractiveContext episodeInteractiveContext;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ViewModel viewModelLIZ = null;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI != null) {
            viewModelLIZ = c07jvLJIJI.LIZ();
        }
        if ((viewModelLIZ instanceof EpisodeInteractiveContext) && (episodeInteractiveContext = (EpisodeInteractiveContext) viewModelLIZ) != null) {
            episodeInteractiveContext.bl1().setValue(Boolean.valueOf(z));
        }
    }
}
