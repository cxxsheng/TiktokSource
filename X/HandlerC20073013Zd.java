package X;

import Y.ARunnableS376S0100000_40;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.core.view.MotionEventCompat;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyAsyncPlayer;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.ugc.playerkit.model.PrepareData;

/* renamed from: X.13Zd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class HandlerC20073013Zd extends TransmitHandler {
    public final ISimplifyPlayer r;
    public volatile int s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC20095913dK f4104t;
    public final /* synthetic */ SimplifyAsyncPlayer u;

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
        ISimplifyPlayer iSimplifyPlayer = this.r;
        if (iSimplifyPlayer == null) {
        }
        switch (message.what) {
            case 1:
                iSimplifyPlayer.prepare((PrepareData) message.obj);
                break;
            case 3:
                iSimplifyPlayer.start();
                break;
            case 4:
                Object obj = message.obj;
                if (obj == null) {
                    iSimplifyPlayer.resume();
                    break;
                } else {
                    iSimplifyPlayer.resume((String) obj);
                    break;
                }
            case 5:
                iSimplifyPlayer.pause();
                break;
            case 6:
                iSimplifyPlayer.stop();
                break;
            case 7:
                iSimplifyPlayer.release();
                break;
            case 8:
                iSimplifyPlayer.LJJ();
                break;
            case 9:
                Pair pair = (Pair) message.obj;
                if (pair != null) {
                    iSimplifyPlayer.setVolume(((Float) pair.first).floatValue(), ((Float) pair.second).floatValue());
                    break;
                }
                break;
            case 10:
                QmiHandler.removeMessages2(this, 12);
                QmiHandler.removeCallbacksAndMessages2(this, null);
                InterfaceC20095913dK interfaceC20095913dK = this.f4104t;
                if (interfaceC20095913dK != null) {
                    SimplifyAsyncPlayer simplifyAsyncPlayer = ((C20092013ch) interfaceC20095913dK).LIZ;
                    simplifyAsyncPlayer.f.post(new ARunnableS376S0100000_40(simplifyAsyncPlayer, 9));
                }
                C20110113fc.LIZ().LIZ(this.u.c);
                break;
            case 11:
                iSimplifyPlayer.seekTo(((Float) message.obj).floatValue());
                break;
            case 12:
                iSimplifyPlayer.LJJIJL();
                if (PlayerSettingCenter.INSTANCE.getPROGRESS_CLEAR_OLD_MSG_BEFORE_NEW_MSG()) {
                    QmiHandler.removeMessages2(this, 12);
                }
                sendEmptyMessageDelayed(12, this.s);
                break;
            case 13:
                Pair pair2 = (Pair) message.obj;
                if (pair2 != null) {
                    iSimplifyPlayer.LJJIFFI(((Integer) pair2.first).intValue(), ((Integer) pair2.second).intValue());
                    break;
                }
                break;
            case 16:
                iSimplifyPlayer.init();
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                EffectInfo effectInfo = (EffectInfo) message.obj;
                if (effectInfo != null) {
                    iSimplifyPlayer.LJIILL(effectInfo);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC20073013Zd(SimplifyAsyncPlayer simplifyAsyncPlayer, C20092013ch c20092013ch, Looper looper, ISimplifyPlayer iSimplifyPlayer) {
        super(looper);
        this.u = simplifyAsyncPlayer;
        this.s = 300;
        this.r = iSimplifyPlayer;
        this.f4104t = c20092013ch;
    }
}
