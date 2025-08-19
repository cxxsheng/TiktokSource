package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.MDBackgroundPlayControllerService;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.copyright.AuditionCopyRightService;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.MusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.player.MusicPlayerService;
import com.ss.android.ugc.aweme.player.player.ScaleType;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.MusicQueueService;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Anl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2194421Anl extends AbstractC2194381Anh implements IMusicQueueListener {
    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
    }

    @Override // X.AbstractC2194381Anh
    public void LJIJI() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        IMusicPlayerServiceProvider iMusicPlayerServiceProviderLJIIZILJ = MusicPlayerServiceProvider.LJIIZILJ();
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.a;
        MusicPlayerService musicPlayerServiceLJ = iMusicPlayerServiceProviderLJIIZILJ.LJ(applicationContext);
        musicPlayerServiceLJ.LJFF(ScaleType.ASPECT_FILL);
        serviceCenter.LIZIZ(str, InterfaceC2194661Ao9.class, musicPlayerServiceLJ);
        String str2 = this.a;
        MusicQueueService musicQueueServiceLJIIJ = iMusicPlayerServiceProviderLJIIZILJ.LJIIJ();
        musicQueueServiceLJIIJ.addMusicQueueListener(this);
        serviceCenter.LIZIZ(str2, InterfaceC2194801AoN.class, musicQueueServiceLJIIJ);
        serviceCenter.LIZIZ(this.a, InterfaceC2197461Asf.class, iMusicPlayerServiceProviderLJIIZILJ.LJFF());
        serviceCenter.LIZIZ(this.a, InterfaceC2197421Asb.class, new MDBackgroundPlayControllerService());
        serviceCenter.LIZIZ(this.a, InterfaceC2197431Asc.class, new C2194761AoJ());
        serviceCenter.LIZIZ(this.a, InterfaceC2192231AkE.class, iMusicPlayerServiceProviderLJIIZILJ.LJI(MusicLoggerUtil.LJI(this.b), false, null));
        serviceCenter.LIZIZ(this.a, InterfaceC2194211AnQ.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIJJI(MusicLoggerUtil.LJI(this.b), null));
        serviceCenter.LIZIZ(this.a, InterfaceC2192601Akp.class, iMusicPlayerServiceProviderLJIIZILJ.LIZLLL(applicationContext));
        serviceCenter.LIZIZ(this.a, InterfaceC2197411Asa.class, new AuditionCopyRightService());
        serviceCenter.LIZIZ(this.a, InterfaceC2195421ApN.class, iMusicPlayerServiceProviderLJIIZILJ.LIZIZ(false));
    }

    public /* synthetic */ C2194421Anl(int i) {
        this("audition");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2194421Anl(String nameSpace) {
        super(nameSpace);
        Intrinsics.checkNotNullParameter(nameSpace, "nameSpace");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
        DspPlaylist dspPlaylist;
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL;
        if ((interfaceC2195061Aon instanceof DspPlaylist) && (dspPlaylist = (DspPlaylist) interfaceC2195061Aon) != null && (interfaceC2194801AoNLJIILLIIL = LJIILLIIL()) != null) {
            interfaceC2194801AoNLJIILLIIL.LJJIZ(dspPlaylist.LJIIIZ());
        }
    }
}
