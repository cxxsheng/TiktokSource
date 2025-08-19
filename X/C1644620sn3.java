package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sn3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644620sn3 implements C07VH, InterfaceC1640640sgd {
    public final InterfaceC1644610sn2 a;
    public final InterfaceC1642330sjM b;
    public final InterfaceC1487320ohL c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1640640sgd
    public final boolean Cs() {
        return this.a.isVsRoom();
    }

    @Override // X.InterfaceC1640640sgd
    public final boolean Hj() {
        return this.a.Yy0();
    }

    @Override // X.InterfaceC1640640sgd
    public final boolean QR0() {
        return this.a.X30();
    }

    @Override // X.InterfaceC1640640sgd
    public final boolean R70() {
        return this.a.pq0();
    }

    @Override // X.InterfaceC1640640sgd
    public final Episode UV0() {
        return this.a.getEpisode();
    }

    public final C17G4 getRoomContext() {
        return this.c.getRoomContext();
    }

    @Override // X.InterfaceC1640640sgd
    public final boolean n9() {
        return this.a.n9();
    }

    @Override // X.InterfaceC1640640sgd
    public final boolean te0() {
        return this.a.x2();
    }

    @Override // X.InterfaceC1640640sgd
    public final boolean wh() {
        return this.a.wh();
    }

    @Override // X.InterfaceC1640640sgd
    public final InterfaceC1645740sor z7() {
        return this.a.z7();
    }

    @Override // X.InterfaceC1640640sgd
    public final boolean AE() {
        return getRoomContext().x0();
    }

    @Override // X.InterfaceC1640640sgd
    public final boolean Fd0() {
        return getRoomContext().isMediaRoom();
    }

    @Override // X.InterfaceC1640640sgd
    public final boolean LLJJIJIIJIL() {
        return getRoomContext().LLJJIJIIJIL();
    }

    @Override // X.InterfaceC1640640sgd
    public final float LLLFF() {
        return getRoomContext().LLLFF();
    }

    @Override // X.InterfaceC1640640sgd
    public final boolean PX0() {
        return getRoomContext().LLFZ();
    }

    @Override // X.InterfaceC1640640sgd
    public final boolean ar0() {
        return getRoomContext().LLFZ();
    }

    @Override // X.InterfaceC1640640sgd
    public final Episode ma0() {
        return this.a.kS(this.b.getDataCenter());
    }

    @Override // X.InterfaceC1640640sgd
    public final boolean r91() {
        return getRoomContext().x2();
    }

    @Override // X.InterfaceC1640640sgd
    public final long getCameraId() {
        return getRoomContext().getCameraId().getValue().longValue();
    }

    @Override // X.InterfaceC1640640sgd
    public final long getEpisodeId() {
        Long id;
        IEpisodeExtraInfo episodeExtra = this.b.k6().getEpisodeExtra();
        if (episodeExtra != null && (id = episodeExtra.getId()) != null) {
            return id.longValue();
        }
        return 0L;
    }

    @Override // X.InterfaceC1640640sgd
    public final IEpisode sO0() {
        return (IEpisode) this.b.getDataCenter().get("data_vs_episode_data", (String) new Episode());
    }

    @Override // X.InterfaceC1640640sgd
    public final boolean ye1() {
        if (!this.a.Yy0() && !this.a.tC()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1640640sgd
    public final boolean tg(DataCenter dataCenter) {
        return this.a.tg(dataCenter);
    }

    public C1644620sn3(InterfaceC1644610sn2 revVsService, InterfaceC1642330sjM roomDataService, InterfaceC1487320ohL revRoomService) {
        Intrinsics.checkNotNullParameter(revVsService, "revVsService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        this.a = revVsService;
        this.b = roomDataService;
        this.c = revRoomService;
    }
}
