package X;

import com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayBaseProvider;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0txO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689470txO extends DPlayBaseProvider implements InterfaceC1687590tuM {
    @Override // X.InterfaceC1687590tuM
    public final IResolution[] LIZ() {
        return LJJJLZIJ().getVideoInfoProvider().LIZ();
    }

    @Override // X.InterfaceC1687590tuM
    public final ManualResolution[] LJII() {
        return LJJJLZIJ().getVideoInfoProvider().LJII();
    }

    @Override // X.InterfaceC1687590tuM
    public final long getDuration() {
        return LJJJLZIJ().getVideoInfoProvider().getDuration();
    }

    @Override // X.InterfaceC1687590tuM
    public final int getHeight() {
        return LJJJLZIJ().getVideoInfoProvider().getHeight();
    }

    @Override // X.InterfaceC1687590tuM
    public final int getWidth() {
        return LJJJLZIJ().getVideoInfoProvider().getWidth();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1689470txO(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
    }
}
