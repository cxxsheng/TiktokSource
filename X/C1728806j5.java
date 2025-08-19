package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ShowGeneralInfo;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06j5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1728806j5 implements InterfaceC1701806ej, C07VH {
    public final ReplayFragmentScope a;
    public final C1819006xd b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1701806ej
    public final Class<? extends Widget> LIZ() {
        return C1721206hr.class;
    }

    @Override // X.InterfaceC1701806ej
    public final boolean LIZIZ() {
        ShowGeneralInfo showGeneralInfo;
        Episode episode = this.b.a;
        if (episode != null && (showGeneralInfo = episode.showGeneralInfo) != null) {
            return Intrinsics.areEqual(showGeneralInfo.isCommerceReplay(), Boolean.TRUE);
        }
        return false;
    }

    public C1728806j5(ReplayFragmentScope replayFragmentScope, C1819006xd replayEpisodeHelper) {
        Intrinsics.checkNotNullParameter(replayFragmentScope, "replayFragmentScope");
        Intrinsics.checkNotNullParameter(replayEpisodeHelper, "replayEpisodeHelper");
        this.a = replayFragmentScope;
        this.b = replayEpisodeHelper;
    }
}
