package X;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.theme.MultiLinkThemedCompetitionBusinessLayer;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PuW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664090PuW extends MultiLinkThemedCompetitionBusinessLayer {
    @Override // X.AbstractC662910Psc
    public final int LJ() {
        return R.layout.__res_0x7f0d419e;
    }

    @Override // X.AbstractC662910Psc
    public final String LJII() {
        return "MultiLinkAudioCommonThemedCompetitionBusinessLayer";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664090PuW(C664690PvU basicLayer, MicSeatScene scene, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(basicLayer, scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(basicLayer, "basicLayer");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
    }
}
