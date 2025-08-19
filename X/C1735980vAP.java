package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players.PlaySourceRacePolicy;
import com.ss.android.ugc.aweme.im.sdk.resource.DEmojiConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vAP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735980vAP implements InterfaceC1725230ut4 {
    public final DEmojiConfig LIZ;

    @Override // X.InterfaceC1725230ut4
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1725230ut4
    public final PlaySourceRacePolicy LIZJ() {
        return PlaySourceRacePolicy.DISCARD;
    }

    @Override // X.InterfaceC1725230ut4
    public final boolean LJ(InterfaceC1725230ut4 playSource) {
        Intrinsics.checkNotNullParameter(playSource, "playSource");
        return false;
    }

    public C1735980vAP(DEmojiConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }
}
