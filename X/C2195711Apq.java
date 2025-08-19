package X;

import Y.AConsumerS133S0100000_46;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.DspApiHelper;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.util.CheckScene;
import com.ss.android.ugc.aweme.player.plugin.ICheckService;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import io.reactivex.disposables.Disposable;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS121S0400000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Apq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2195711Apq extends C2195731Aps implements ICheckService {
    public static final C18RH i = new C18RH("mCheck failed");
    public Disposable a;
    public Disposable b;
    public C2195741Apt c;
    public volatile boolean d = true;
    public volatile boolean e = true;
    public int f = -1;
    public final C2195701App g = new IMusicQueueListener() { // from class: X.1App
        @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
        public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
        }

        @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
        public final void onPlayModeChanged(PlayMode playMode) {
            Intrinsics.checkNotNullParameter(playMode, "playMode");
        }

        @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
        public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
            MDLunaDataSource mDLunaDataSource;
            IPlayable lunaOriginData;
            InterfaceC2194661Ao9 interfaceC2194661Ao9;
            if ((c2194581Ao1 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null) {
                C2195711Apq c2195711Apq = this.a;
                Disposable disposable = c2195711Apq.a;
                if (disposable != null) {
                    disposable.dispose();
                }
                Disposable disposable2 = c2195711Apq.b;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                c2195711Apq.b = null;
                c2195711Apq.e = true;
                c2195711Apq.c = null;
                c2195711Apq.f = -1;
                InterfaceC2194801AoN interfaceC2194801AoN = (InterfaceC2194801AoN) c2195711Apq.getService(InterfaceC2194801AoN.class);
                if (interfaceC2194801AoN != null && (interfaceC2194661Ao9 = (InterfaceC2194661Ao9) c2195711Apq.getService(InterfaceC2194661Ao9.class)) != null) {
                    c2195711Apq.a = RxExtKt.io2main(DspApiHelper.createIDspApiHelperbyMonsterPlugin(false).LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(new NetMedia(lunaOriginData.getPlayId(), lunaOriginData.getNetMediaType())), CheckScene.PLAY)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS121S0400000_46(interfaceC2194801AoN, lunaOriginData, c2195711Apq, interfaceC2194661Ao9, 3), 112), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(470), 112));
                }
            }
        }
    };
    public final C2195721Apr h = new InterfaceC2199991Awk() { // from class: X.1Apr
        @Override // X.InterfaceC2199991Awk
        public final boolean pause(C18RH c18rh) {
            return false;
        }

        @Override // X.InterfaceC2199991Awk
        public final boolean resume(C18RH c18rh) {
            return false;
        }

        @Override // X.InterfaceC2199991Awk
        public final boolean seek() {
            return false;
        }

        @Override // X.InterfaceC2199991Awk
        public final boolean stop(C18RH c18rh) {
            return false;
        }

        @Override // X.InterfaceC2199991Awk
        public final C2194581Ao1 processPlayable(C2194581Ao1 playable) {
            Intrinsics.checkNotNullParameter(playable, "playable");
            return playable;
        }

        @Override // X.InterfaceC2199991Awk
        public final boolean play(C18RH c18rh) {
            MDLunaDataSource mDLunaDataSource;
            IPlayable lunaOriginData;
            C2195741Apt c2195741Apt;
            C2194581Ao1 current;
            InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) this.a.getService(InterfaceC2194801AoN.class);
            if (interfaceC2194751AoI != null && (current = interfaceC2194751AoI.getCurrent()) != null && !current.getReallyPlayable()) {
                return true;
            }
            C2195711Apq c2195711Apq = this.a;
            C2195741Apt c2195741Apt2 = c2195711Apq.c;
            if (c2195741Apt2 == null) {
                return false;
            }
            InterfaceC2194751AoI interfaceC2194751AoI2 = (InterfaceC2194751AoI) c2195711Apq.getService(InterfaceC2194801AoN.class);
            C2194581Ao1 current2 = null;
            if (interfaceC2194751AoI2 != null) {
                current2 = interfaceC2194751AoI2.getCurrent();
            }
            if (!(current2 instanceof MDLunaDataSource) || (mDLunaDataSource = (MDLunaDataSource) current2) == null || (lunaOriginData = mDLunaDataSource.getLunaOriginData()) == null || !Intrinsics.areEqual(c2195741Apt2.LIZ, lunaOriginData)) {
                return false;
            }
            boolean z = c2195741Apt2.LIZIZ;
            if (!z && (c2195741Apt = this.a.c) != null && !c2195741Apt.LIZJ) {
                c2195741Apt.LIZJ = true;
            }
            return !z;
        }
    };

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onUnRegister() {
        super.onUnRegister();
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        InterfaceC2195501ApV interfaceC2195501ApV = (InterfaceC2195501ApV) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2195501ApV != null) {
            interfaceC2195501ApV.LJJ(this.h);
        }
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.addMusicQueueListener(this.g);
        }
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onRegister(String namespcae) {
        Intrinsics.checkNotNullParameter(namespcae, "namespcae");
        super.onRegister(namespcae);
        InterfaceC2195501ApV interfaceC2195501ApV = (InterfaceC2195501ApV) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2195501ApV != null) {
            interfaceC2195501ApV.LJJJIL(this.h);
        }
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.addMusicQueueListener(this.g);
        }
    }
}
