package X;

import android.os.Message;
import android.text.TextUtils;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13e1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class HandlerC20100213e1 extends TransmitHandler {
    public volatile boolean r;
    public volatile C20101113eA s;

    /* renamed from: t, reason: collision with root package name */
    public volatile boolean f4105t;
    public final /* synthetic */ C20100013dz u;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final void LJI(Message message) {
        int i = message.what;
        IPrePrepareEventTimeListener iPrePrepareEventTimeListener = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (this.s != null) {
                        this.s.LJIILL();
                        this.s.LJIILJJIL(false);
                        this.s = null;
                    } else {
                        AnonymousClass0252 anonymousClass0252 = new AnonymousClass0252();
                        QmiHandler.setName2(anonymousClass0252, "PlaySessionManager$AcceleratePlayHandler_com_ss_android_ugc_aweme_player_sdk_v3_PlaySessionManager$AcceleratePlayHandler_fork_by_async_handleMessage");
                        anonymousClass0252.post(new Runnable() { // from class: X.13e9
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C20110113fc.LIZ().LIZ(this.a.u.LJJI);
                            }
                        });
                    }
                    this.f4105t = true;
                    return;
                }
                return;
            }
            if (this.f4105t) {
                Object obj = message.obj;
                if (obj instanceof PrepareData) {
                    LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
                    PrepareData prepareData = (PrepareData) obj;
                    C469520IMp.LIZJ(29, prepareData.LJI, prepareData.LJIJ);
                    return;
                }
                return;
            }
            synchronized (this.u.LJJIII) {
                if (this.r || this.u.LJIJJLI || (this.s != null && this.s.LJIL)) {
                    Object obj2 = message.obj;
                    if (obj2 instanceof PrepareData) {
                        LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache2 = C469520IMp.LIZ;
                        C469520IMp.LIZJ(30, ((PrepareData) obj2).LJI, ((PrepareData) obj2).LJIJ);
                    }
                    return;
                }
                if (this.s == null) {
                    LJII(this.u.LJJII, 2);
                }
                Object obj3 = message.obj;
                if (obj3 instanceof PrepareData) {
                    PrepareData prepareData2 = (PrepareData) obj3;
                    LJIIIIZZ(prepareData2, prepareData2.LIZ);
                }
                return;
            }
        }
        if (this.f4105t) {
            return;
        }
        synchronized (this.u.LJJIII) {
            if (!this.r && !this.u.LJIJJLI && this.s == null) {
                Object obj4 = message.obj;
                if (obj4 instanceof IPrePrepareEventTimeListener) {
                    iPrePrepareEventTimeListener = (IPrePrepareEventTimeListener) obj4;
                }
                LJII(iPrePrepareEventTimeListener, 1);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC20100213e1(C20100013dz c20100013dz, InterfaceC20110413ff interfaceC20110413ff) {
        super(interfaceC20110413ff.LIZIZ());
        this.u = c20100013dz;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.13e8] */
    public final void LJII(IPrePrepareEventTimeListener iPrePrepareEventTimeListener, int i) {
        PlayerConfig.Type type;
        if (iPrePrepareEventTimeListener != null) {
            iPrePrepareEventTimeListener.LJIIIZ(i);
        }
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (playerSettingCenter.getEnablePlayerConfigOpt()) {
            type = PlayerConfig.Type.TT_CONFIG_OPT;
        } else {
            type = this.u.LIZIZ;
        }
        C20100013dz c20100013dz = this.u;
        this.s = new C20101113eA(type, c20100013dz.LJJI, new InterfaceC20091613cd() { // from class: X.13e8
            @Override // X.InterfaceC20091613cd
            public final void LJI(C20072813Zb c20072813Zb, InterfaceC20110413ff interfaceC20110413ff) {
                if (interfaceC20110413ff == null || interfaceC20110413ff.LIZIZ() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                    return;
                }
                C20110113fc.LIZ().LIZ(interfaceC20110413ff);
            }
        }, c20100013dz.LJIIJJI);
        this.s.LJIJJ(iPrePrepareEventTimeListener);
        this.s.LJIIJJI();
        if (playerSettingCenter.getCOLD_BOOT_VIDEO_PRECREATE_DECODER()) {
            this.s.LJ.sendEmptyMessage(20);
        }
        if (iPrePrepareEventTimeListener != null) {
            iPrePrepareEventTimeListener.LJIIIIZZ(i);
        }
    }

    public final void LJIIIIZZ(PrepareData prepareData, InterfaceC20099213dr interfaceC20099213dr) {
        IPrePrepareEventTimeListener iPrePrepareEventTimeListener = this.u.LJJII;
        if (iPrePrepareEventTimeListener != null) {
            iPrePrepareEventTimeListener.LIZJ();
        }
        if (this.s != null && !this.s.LJIIIZ && !this.s.LJIIJ) {
            if (!this.s.LJIL && !TextUtils.equals(prepareData.LJI, this.s.LIZ)) {
                if (prepareData.LJIJI != null) {
                    this.s.LJIL(prepareData.LJIJI);
                }
                prepareData.LJIJ = true;
                this.s.LJIJJLI(interfaceC20099213dr);
                this.s.LJIIL(prepareData);
                this.s.LJIL = true;
                return;
            }
            LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
            C469520IMp.LIZJ(31, prepareData.LJI, prepareData.LJIJ);
        }
    }
}
