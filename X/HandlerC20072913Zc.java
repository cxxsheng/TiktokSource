package X;

import Y.ARunnableS171S0200000_40;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import android.view.Surface;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.13Zc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class HandlerC20072913Zc extends TransmitHandler implements InterfaceC788800UqB {
    public static final /* synthetic */ int w = 0;
    public final ISimplifyPlayer r;
    public volatile int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4103t;
    public final InterfaceC20096013dL u;
    public final String v;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        return this.v;
    }

    public final void LJI(Message message) {
        if (this.r != null && !this.f4103t) {
            SimRadar.keyScan(this, "handleMessage", C788790UqA.LIZ(message), this.r);
            int i = message.what;
            if (i != 1) {
                if (i != 254) {
                    if (i != 255) {
                        switch (i) {
                            case 3:
                                this.r.start();
                                break;
                            case 4:
                                Object obj = message.obj;
                                if (obj == null) {
                                    this.r.resume();
                                    break;
                                } else {
                                    this.r.resume((String) obj);
                                    break;
                                }
                            case 5:
                                this.r.pause();
                                break;
                            case 6:
                                this.r.stop();
                                break;
                            case 7:
                                Object obj2 = message.obj;
                                if ((obj2 instanceof Boolean) && ((Boolean) obj2).booleanValue()) {
                                    this.r.LJIJJLI(3);
                                }
                                this.r.release();
                                this.f4103t = true;
                                InterfaceC20096013dL interfaceC20096013dL = this.u;
                                if (interfaceC20096013dL != null) {
                                    C20086513bo c20086513bo = (C20086513bo) interfaceC20096013dL;
                                    String str = c20086513bo.LIZIZ.LIZ;
                                    if (str == null) {
                                        str = "";
                                    }
                                    C20082513bA c20082513bA = new C20082513bA(str);
                                    C20091713ce.LJIJI.LJI.onEvent$playerkit_simapicommon_release(c20082513bA);
                                    C20091813cf.LJIJI.LJI.onEvent$playerkit_simapicommon_release(c20082513bA);
                                    C20091913cg.LJIJI.LJI.onEvent$playerkit_simapicommon_release(c20082513bA);
                                    C20072813Zb c20072813Zb = c20086513bo.LIZIZ;
                                    c20072813Zb.LJI.LIZJ(new C20087113bu(c20072813Zb.LIZ, new ARunnableS171S0200000_40(c20086513bo, c20086513bo.LIZ, 2)));
                                    break;
                                }
                                break;
                            case 8:
                                this.r.LJJ();
                                break;
                            case 9:
                                Pair pair = (Pair) message.obj;
                                if (pair != null) {
                                    this.r.setVolume(((Float) pair.first).floatValue(), ((Float) pair.second).floatValue());
                                    break;
                                }
                                break;
                            default:
                                switch (i) {
                                    case 11:
                                        this.r.seekTo(((Float) message.obj).floatValue());
                                        break;
                                    case 12:
                                        this.r.LJJIJL();
                                        if (PlayerSettingCenter.INSTANCE.getPROGRESS_CLEAR_OLD_MSG_BEFORE_NEW_MSG()) {
                                            QmiHandler.removeMessages2(this, 12);
                                        }
                                        sendEmptyMessageDelayed(12, this.s);
                                        break;
                                    case 13:
                                        Pair pair2 = (Pair) message.obj;
                                        if (pair2 != null) {
                                            this.r.LJJIFFI(((Integer) pair2.first).intValue(), ((Integer) pair2.second).intValue());
                                            break;
                                        }
                                        break;
                                    default:
                                        switch (i) {
                                            case 15:
                                                this.r.setSurface((Surface) message.obj);
                                                this.r.LJIIJ((Surface) message.obj);
                                                break;
                                            case 16:
                                                this.r.init();
                                                break;
                                            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                                Object obj3 = message.obj;
                                                if ((obj3 instanceof Boolean) && ((Boolean) obj3).booleanValue()) {
                                                    this.r.LJIJJLI(4);
                                                }
                                                this.r.LJIIJ(null);
                                                this.r.LJIJI();
                                                if (PlayerSettingCenter.INSTANCE.getPLAYER_CLEAR_SURFACE_WHEN_RESET()) {
                                                    this.r.setSurface(null);
                                                    break;
                                                }
                                                break;
                                            default:
                                                switch (i) {
                                                    case 19:
                                                        this.r.sleep();
                                                        break;
                                                    case 20:
                                                        this.r.LJJIJIIJI();
                                                        break;
                                                    case 21:
                                                        this.r.setSurface((Surface) message.obj);
                                                        break;
                                                    default:
                                                        switch (i) {
                                                            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                                Bundle bundle = (Bundle) message.obj;
                                                                this.r.configCropParams(bundle.getBoolean("crop_param_open", false), bundle);
                                                                break;
                                                            case 24:
                                                                Bundle bundle2 = (Bundle) message.obj;
                                                                this.r.configLayoutParams(bundle2.getInt("texture_layout_param", 0), bundle2);
                                                                break;
                                                            case MotionEventCompat.AXIS_TILT /* 25 */:
                                                                EffectInfo effectInfo = (EffectInfo) message.obj;
                                                                if (effectInfo != null) {
                                                                    this.r.LJIILL(effectInfo);
                                                                    break;
                                                                }
                                                                break;
                                                            case 26:
                                                                this.r.setAudioProcessorListener((InterfaceC20065613Wh) message.obj);
                                                                break;
                                                            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                                                this.r.configGaussianParams((Bundle) message.obj);
                                                                break;
                                                            case 28:
                                                                this.r.LJJIL((PrepareData) message.obj);
                                                                PrepareData prepareData = (PrepareData) message.obj;
                                                                if (prepareData.LJIJ && prepareData.LJLLI) {
                                                                    this.r.LJJIIZ(2, prepareData.LJI);
                                                                    break;
                                                                } else {
                                                                    this.r.LJJIIZ(1, prepareData.LJI);
                                                                    break;
                                                                }
                                                                break;
                                                            case 29:
                                                                this.r.setMidRollSurface((Surface) message.obj);
                                                                this.r.LJJIJLIJ((Surface) message.obj);
                                                                break;
                                                            case 30:
                                                                this.r.setMidRollSurface((Surface) message.obj);
                                                                break;
                                                            case 31:
                                                                this.r.playAdWithInitialStart(((Integer) message.obj).intValue());
                                                                break;
                                                        }
                                                }
                                        }
                                }
                        }
                        return;
                    }
                    this.r.execCommand((PlayerCommand) message.obj);
                    return;
                }
                Pair pair3 = (Pair) message.obj;
                this.r.execCommand((String) pair3.first, (PlayerCommand) pair3.second);
                return;
            }
            this.r.prepare((PrepareData) message.obj);
            PrepareData prepareData2 = (PrepareData) message.obj;
            if (prepareData2.LJIJ && prepareData2.LJLLI) {
                this.r.LJIJJLI(2);
                return;
            } else {
                this.r.LJIJJLI(1);
                return;
            }
        }
        SimRadar.keyScan(this, "handleMessage but do nothing", C788790UqA.LIZ(message), this.r, Boolean.valueOf(this.f4103t));
    }

    @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
    public final boolean sendMessageAtTime(Message message, long j) {
        SimRadar.keyScan(this, "sendMessage", C788790UqA.LIZ(message), ThreadMethodProxy.getLooperThread(getLooper()).getName());
        return super.sendMessageAtTime(message, j);
    }

    public HandlerC20072913Zc(C20086513bo c20086513bo, Looper looper, ISimplifyPlayer iSimplifyPlayer) {
        super(looper);
        int minProgressInterval = PlayerSettingCenter.INSTANCE.getMinProgressInterval();
        this.s = 300 >= minProgressInterval ? 300 : minProgressInterval;
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(C20080213an.LIZJ, C20080213an.LIZLLL), C20080213an.LJ);
        C20080213an.LIZJ++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerHandler#");
        sb.append(C20080213an.LIZ(iCoerceAtLeast));
        this.v = StringBuilderCache.release(sb);
        this.r = iSimplifyPlayer;
        this.u = c20086513bo;
    }
}
