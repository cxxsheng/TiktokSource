package com.bytedance.android.live.livelink.multilink.media;

import X.AbstractC316090CKm;
import X.C0C58;
import X.C0CLC;
import X.C0CLF;
import X.C0CLH;
import X.C0CLL;
import X.C0CLO;
import X.C0CLQ;
import X.C0CLT;
import X.C0Q6Y;
import X.C0Q6Z;
import X.C316180CKv;
import X.C316270CLe;
import X.C316440CLv;
import X.C639550Ow2;
import X.C641020OyP;
import X.C641890Ozo;
import X.C668970Q5s;
import X.InterfaceC316240CLb;
import X.InterfaceC316260CLd;
import X.InterfaceC316280CLf;
import X.InterfaceC316340CLl;
import X.InterfaceC316350CLm;
import X.InterfaceC639450Ovs;
import X.InterfaceC912590ZkM;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.livelink.api.multilink.monitor.LinkMonitor;
import com.bytedance.android.live.livelink.multilink.pipeline.LinkPipelineManager$mRtcInfoListener$1;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.utils.TEBundle;
import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LinkMediaManager extends AbstractC316090CKm implements ILinkMediaManager {
    public final boolean LIZIZ;
    public volatile InterfaceC316240CLb LIZJ;
    public volatile Client LIZLLL;
    public final C316440CLv LJ;
    public Disposable LJFF;
    public Disposable LJI;
    public final CopyOnWriteArraySet<InterfaceC316280CLf> LJII;
    public final CopyOnWriteArraySet<InterfaceC316350CLm> LJIIIIZZ;
    public final CopyOnWriteArraySet<InterfaceC316260CLd> LJIIIZ;
    public final ConcurrentHashMap<String, C0CLT> LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public volatile long LJIILJJIL;
    public long LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final Client LJLLLLLL() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final Map<String, C0CLT> LJZI() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final InterfaceC316240CLb LLILIL() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLIFFJFJJ() {
        Client client = this.LIZLLL;
        if (client != null) {
            client.LIZLLL();
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final C0CLQ LLIIIILZ() {
        return LJJIJIIJI();
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final C316270CLe LLILZLL() {
        return LJJIJ();
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void disableRemoteOrientation() {
        Client client = this.LIZLLL;
        if (client != null) {
            client.disableRemoteOrientation();
        }
    }

    public final C316270CLe LJJIJ() {
        return (C316270CLe) this.LJIIJJI.getValue();
    }

    public final C0CLQ LJJIJIIJI() {
        return (C0CLQ) this.LJIIL.getValue();
    }

    public final LinkMediaManager$mRtcListener$2$1 LJJIJIIJIL() {
        return (LinkMediaManager$mRtcListener$2$1) this.LJIJI.getValue();
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LJFF() {
        LinkMonitor.LIZ("LinkMediaM", "startPushData", null, null, null, true, 60);
        Client client = this.LIZLLL;
        if (client != null) {
            client.LJFF();
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final Config.MixStreamType LLFII() {
        C641020OyP config;
        Config.MixStreamType mixStreamType;
        Client client = this.LIZLLL;
        if (client == null || (config = client.getConfig()) == null || (mixStreamType = config.LJJIJIIJI) == null) {
            return Config.MixStreamType.NONE;
        }
        return mixStreamType;
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final int LLIIII() {
        LiveCore liveCore;
        LiveCore.Builder builder;
        InterfaceC316240CLb interfaceC316240CLb = this.LIZJ;
        if (interfaceC316240CLb != null && (liveCore = interfaceC316240CLb.getLiveCore()) != null && (builder = liveCore.getBuilder()) != null) {
            return builder.getVideoCaptureDevice();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLFFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[source] ");
        sb.append("handleKickOutMsg switchToSilence");
        sb.append(" isVisible ");
        sb.append(false);
        sb.append(" rtcClient ");
        sb.append(this.LIZLLL);
        LinkMonitor.LIZ("LinkMediaM", "setUserExRoomVisibility", StringBuilderCache.release(sb), null, null, true, 56);
        Client client = this.LIZLLL;
        if (client != null) {
            client.LLJJ(false);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLIL() {
        if (this.LIZJ == null) {
            return;
        }
        LinkMonitor.LIZ("LinkMediaM", "stopLiveClient", null, null, null, false, 124);
        LJJIJL();
        LJJIJIL();
        this.LIZJ = null;
        Iterator<InterfaceC316260CLd> it = this.LJIIIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().q0();
        }
        C316270CLe c316270CLeLJJIJ = LJJIJ();
        c316270CLeLJJIJ.LIZIZ = false;
        c316270CLeLJJIJ.LIZ = false;
    }

    public final void LJJIJL() {
        LiveCore liveCore;
        InterfaceC639450Ovs liveStream;
        if (this.LIZIZ) {
            if (C0Q6Z.LIZLLL()) {
                Iterator<InterfaceC316260CLd> it = this.LJIIIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().o0();
                }
                InterfaceC316240CLb interfaceC316240CLb = this.LIZJ;
                if (interfaceC316240CLb != null && (liveStream = interfaceC316240CLb.getLiveStream()) != null) {
                    liveStream.LJLJL();
                }
                LinkMonitor.LIZ("LinkMediaM", "resetAnchorLiveStream", "anchor reset live client params with livestream", null, null, false, 120);
                return;
            }
            InterfaceC316240CLb interfaceC316240CLb2 = this.LIZJ;
            if (interfaceC316240CLb2 != null && (liveCore = interfaceC316240CLb2.getLiveCore()) != null) {
                liveCore.resetSdkParams();
            }
            LinkMonitor.LIZ("LinkMediaM", "resetAnchorLiveStream", "anchor reset live client params with livecore", null, null, false, 120);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void startVideoCapture() {
        InterfaceC639450Ovs liveStream;
        LinkMonitor.LIZ("LinkMediaM", "startVideoCapture", null, null, null, true, 60);
        InterfaceC316240CLb interfaceC316240CLb = this.LIZJ;
        if (interfaceC316240CLb != null && (liveStream = interfaceC316240CLb.getLiveStream()) != null) {
            if (!HeliosOptimize.shouldSkip(9200009, liveStream)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(9200009, liveStream, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                    extraInfo.setHashTokenValue(1479868740);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200009, "com/bytedance/android/live/pushstream/ILiveStream", "startVideoCapture", liveStream, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            liveStream.startVideoCapture();
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void stopVideoCapture() {
        InterfaceC639450Ovs liveStream;
        LinkMonitor.LIZ("LinkMediaM", "stopVideoCapture", null, null, null, true, 60);
        InterfaceC316240CLb interfaceC316240CLb = this.LIZJ;
        if (interfaceC316240CLb != null && (liveStream = interfaceC316240CLb.getLiveStream()) != null) {
            if (!HeliosOptimize.shouldSkip(9200010, liveStream)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(9200010, liveStream, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                    extraInfo.setHashTokenValue(-2047355676);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200010, "com/bytedance/android/live/pushstream/ILiveStream", "stopVideoCapture", liveStream, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            liveStream.stopVideoCapture();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL() {
        /*
            r12 = this;
            boolean r0 = r12.LIZIZ
            if (r0 != 0) goto Le7
            java.util.concurrent.CopyOnWriteArraySet<X.0CLd> r0 = r12.LJIIIZ
            java.util.Iterator r1 = r0.iterator()
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        Lf:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r1.next()
            X.0CLd r0 = (X.InterfaceC316260CLd) r0
            r0.o0()
            goto Lf
        L1f:
            X.0CLb r0 = r12.LIZJ
            r2 = 1495914996(0x5929d9f4, float:2.98805707E15)
            r1 = 0
            if (r0 == 0) goto L62
            X.0Ovs r7 = r0.getLiveStream()
            if (r7 == 0) goto L62
            r3 = 9200010(0x8c618a, float:1.289196E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto Lec
            java.lang.Object[] r8 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto Lec
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r10.<init>(r1, r0)
            r10.setHashTokenValue(r2)
            r10.psm = r1
            r4 = 9200010(0x8c618a, float:1.289196E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "stopVideoCapture"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Lec
        L62:
            X.0CLb r0 = r12.LIZJ
            if (r0 == 0) goto La6
            X.0Ovs r8 = r0.getLiveStream()
            if (r8 == 0) goto La6
            r4 = 9200013(0x8c618d, float:1.2891964E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            java.lang.String r3 = "media manager release"
            if (r0 != 0) goto Le8
            r0 = 1
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r1] = r3
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto Le8
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)V"
            r11.<init>(r1, r0)
            r11.setHashTokenValue(r2)
            r11.psm = r1
            r5 = 9200013(0x8c618d, float:1.2891964E-38)
            java.lang.String r6 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r7 = "stopAudioCapture"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Le8
        La6:
            X.0CLb r0 = r12.LIZJ
            if (r0 == 0) goto Lbb
            X.0Ovs r1 = r0.getLiveStream()
            if (r1 == 0) goto Lbb
            kotlin.Lazy r0 = r12.LJIIZILJ
            java.lang.Object r0 = r0.getValue()
            com.ss.avframework.livestreamv2.ILiveStream$ILiveStreamInfoListener r0 = (com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener) r0
            r1.c0(r0)
        Lbb:
            X.0CLb r0 = r12.LIZJ
            if (r0 == 0) goto Ld0
            X.0Ovs r1 = r0.getLiveStream()
            if (r1 == 0) goto Ld0
            kotlin.Lazy r0 = r12.LJIJ
            java.lang.Object r0 = r0.getValue()
            com.ss.avframework.livestreamv2.ILiveStream$ILiveStreamErrorListener r0 = (com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamErrorListener) r0
            r1.T(r0)
        Ld0:
            X.0CLb r0 = r12.LIZJ
            if (r0 == 0) goto Ldd
            X.0Ovs r0 = r0.getLiveStream()
            if (r0 == 0) goto Ldd
            r0.release()
        Ldd:
            X.0CLb r0 = r12.LIZJ
            if (r0 == 0) goto Le4
            r0.release()
        Le4:
            r0 = 0
            r12.LIZJ = r0
        Le7:
            return
        Le8:
            r8.LJJJJLI(r3)
            goto La6
        Lec:
            r7.stopVideoCapture()
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livelink.multilink.media.LinkMediaManager.LJJIJIL():void");
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final boolean LJZ() {
        InterfaceC639450Ovs liveStream;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        InterfaceC639450Ovs liveStream2;
        Boolean boolValueOf3;
        LiveCore liveCore;
        LiveCore liveCore2;
        InterfaceC639450Ovs liveStream3;
        LiveCore liveCore3;
        InterfaceC639450Ovs liveStream4;
        if (new SSettingKey<Boolean>() { // from class: X.0CLj
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            InterfaceC316240CLb interfaceC316240CLb = this.LIZJ;
            Boolean boolValueOf4 = null;
            if (interfaceC316240CLb != null && (liveStream4 = interfaceC316240CLb.getLiveStream()) != null) {
                boolValueOf = Boolean.valueOf(liveStream4.audioMute());
            } else {
                boolValueOf = null;
            }
            InterfaceC316240CLb interfaceC316240CLb2 = this.LIZJ;
            if (interfaceC316240CLb2 != null && (liveCore3 = interfaceC316240CLb2.getLiveCore()) != null) {
                boolValueOf2 = Boolean.valueOf(liveCore3.audioMute());
            } else {
                boolValueOf2 = null;
            }
            if (!Intrinsics.areEqual(boolValueOf, boolValueOf2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("audio mute status not equal, liveStream=");
                InterfaceC316240CLb interfaceC316240CLb3 = this.LIZJ;
                if (interfaceC316240CLb3 != null && (liveStream3 = interfaceC316240CLb3.getLiveStream()) != null) {
                    boolValueOf3 = Boolean.valueOf(liveStream3.audioMute());
                } else {
                    boolValueOf3 = null;
                }
                sb.append(boolValueOf3);
                sb.append(", liveCore=");
                InterfaceC316240CLb interfaceC316240CLb4 = this.LIZJ;
                if (interfaceC316240CLb4 != null && (liveCore2 = interfaceC316240CLb4.getLiveCore()) != null) {
                    boolValueOf4 = Boolean.valueOf(liveCore2.audioMute());
                }
                sb.append(boolValueOf4);
                LinkMonitor.LIZ("LinkMediaM", StringBuilderCache.release(sb), null, null, LinkMonitor.LogLevel.ERROR, false, 76);
                InterfaceC316240CLb interfaceC316240CLb5 = this.LIZJ;
                if (interfaceC316240CLb5 == null || (liveCore = interfaceC316240CLb5.getLiveCore()) == null) {
                    return false;
                }
                return liveCore.audioMute();
            }
            InterfaceC316240CLb interfaceC316240CLb6 = this.LIZJ;
            if (interfaceC316240CLb6 == null || (liveStream2 = interfaceC316240CLb6.getLiveStream()) == null) {
                return false;
            }
            return liveStream2.audioMute();
        }
        InterfaceC316240CLb interfaceC316240CLb7 = this.LIZJ;
        if (interfaceC316240CLb7 == null || (liveStream = interfaceC316240CLb7.getLiveStream()) == null) {
            return false;
        }
        return liveStream.audioMute();
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLD() throws JSONException {
        LinkMonitor.LIZ("LinkMediaM", "stopRtcEngine", null, null, null, false, 124);
        if (LJJIJIIJI().LIZLLL) {
            LinkMonitor.LIZ("LinkMediaM", "rtc engine is stopping skip!", null, null, null, false, 124);
            return;
        }
        InteractLinkFullLinkMonitor.LJJL();
        this.LJIILL = SystemClock.elapsedRealtime();
        LJJIJIIJI().LIZLLL = true;
        Client client = this.LIZLLL;
        if (client != null) {
            client.stop();
        }
        Client client2 = this.LIZLLL;
        if (client2 != null) {
            client2.dispose();
        }
        C0CLQ c0clqLJJIJIIJI = LJJIJIIJI();
        c0clqLJJIJIIJI.LIZIZ = false;
        c0clqLJJIJIIJI.LIZ = false;
        this.LJIIJ.clear();
        Client client3 = this.LJ.LIZ;
        if (client3 != null) {
            client3.LJLIIIL();
        }
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJFF;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        if (LJJIJIIJI().LJ) {
            if (this.LIZLLL != null) {
                Disposable disposableSubscribe = Observable.timer(C668970Q5s.LJJLIIIIJ(), TimeUnit.SECONDS).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 452), 221));
                RxUtilKt.LIZIZ(disposableSubscribe, this.LIZ);
                this.LJI = disposableSubscribe;
            }
        } else {
            LinkMonitor.LIZ("LinkMediaM", "rtc engine is not on , reset state", null, null, null, false, 124);
            LJJIJIIJI().LIZ("rtc engine is not on , reset state");
            InteractLinkFullLinkMonitor.LJJLIIIIJ(SystemClock.elapsedRealtime() - this.LJIILL);
        }
        this.LIZLLL = null;
        LLIL();
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LIZJ(boolean z) {
        Client client = this.LIZLLL;
        if (client != null) {
            client.LIZJ(z);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final C0CLT LLIIJLIL(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        return this.LJIIJ.get(interactId);
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLJILJIL(Map<String, C0CLT> remoteViewMap) {
        Intrinsics.checkNotNullParameter(remoteViewMap, "remoteViewMap");
        this.LJIIJ.putAll(remoteViewMap);
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LJIIJ(Config.InteractMode interactMode) {
        Intrinsics.checkNotNullParameter(interactMode, "interactMode");
        LinkMonitor.LIZ("LinkMediaM", "switchInteractMode", String.valueOf(interactMode), null, null, false, 88);
        Client client = this.LIZLLL;
        if (client != null) {
            client.LJIIJ(interactMode);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LJIIJJI(String str) {
        Client client;
        LinkMonitor.LIZ("LinkMediaM", "updateAudioScene", String.valueOf(str), null, null, false, 120);
        if (str != null && (client = this.LIZLLL) != null) {
            client.LJIIJJI(str);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LJIIIIZZ(String str) throws JSONException {
        LinkMonitor.LIZ("LinkMediaM", "updateRtcExtInfo", String.valueOf(str), null, null, false, 120);
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            InteractLinkFullLinkMonitor.LJJLJLI(str);
            Client client = this.LIZLLL;
            if (client != null) {
                client.LJIIIIZZ(str);
            }
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLFZ(C0CLF c0clf) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMediaInfoListener ");
        sb.append(c0clf);
        LinkMonitor.LIZ("LinkMediaM", StringBuilderCache.release(sb), null, null, null, false, 92);
        if (c0clf == null) {
            return;
        }
        this.LJIIIZ.add(c0clf);
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLIIIZ(C0CLL c0cll) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeLiveStreamInfoListener ");
        sb.append(c0cll);
        LinkMonitor.LIZ("LinkMediaM", StringBuilderCache.release(sb), null, null, null, false, 92);
        if (c0cll == null) {
            return;
        }
        this.LJIIIIZZ.remove(c0cll);
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLIILZL(C0CLF c0clf) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeMediaInfoListener ");
        sb.append(c0clf);
        LinkMonitor.LIZ("LinkMediaM", StringBuilderCache.release(sb), null, null, null, false, 92);
        if (c0clf == null) {
            return;
        }
        this.LJIIIZ.remove(c0clf);
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLIIZ(C0CLL c0cll) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addLiveStreamInfoListener ");
        sb.append(c0cll);
        LinkMonitor.LIZ("LinkMediaM", StringBuilderCache.release(sb), null, null, null, false, 92);
        if (c0cll == null) {
            return;
        }
        this.LJIIIIZZ.add(c0cll);
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLILLJJLI(TEBundle tEBundle) {
        LiveCore liveCore;
        LinkMonitor.LIZ("LinkMediaM", "updateLiveSdkParams", String.valueOf(tEBundle), null, null, false, 120);
        InterfaceC316240CLb interfaceC316240CLb = this.LIZJ;
        if (interfaceC316240CLb != null && (liveCore = interfaceC316240CLb.getLiveCore()) != null) {
            liveCore.updateSdkParams(tEBundle);
            LinkMonitor.LIZ("LinkMediaM", "updated live sdk params", null, null, null, false, 124);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLILLL(LinkPipelineManager$mRtcInfoListener$1 linkPipelineManager$mRtcInfoListener$1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addRtcInfoListener ");
        sb.append(linkPipelineManager$mRtcInfoListener$1);
        LinkMonitor.LIZ("LinkMediaM", StringBuilderCache.release(sb), null, null, null, false, 92);
        if (linkPipelineManager$mRtcInfoListener$1 == null) {
            return;
        }
        this.LJII.add(linkPipelineManager$mRtcInfoListener$1);
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLILZ(String str) {
        Client client;
        LinkMonitor.LIZ("LinkMediaM", "changeAnchorParams", String.valueOf(str), null, null, false, 120);
        if (str != null && !StringsKt__StringsKt.isBlank(str) && (client = this.LIZLLL) != null) {
            client.sendSdkControlMsg(str);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLIZ(String str) {
        Client client;
        LinkMonitor.LIZ("LinkMediaM", "updateRtcSdkParams", String.valueOf(str), null, null, false, 120);
        if (str != null && !StringsKt__StringsKt.isBlank(str) && (client = this.LIZLLL) != null) {
            client.updateSdkParams(str);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLIZLLLIL(LinkPipelineManager$mRtcInfoListener$1 linkPipelineManager$mRtcInfoListener$1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeRtcInfoListener ");
        sb.append(linkPipelineManager$mRtcInfoListener$1);
        LinkMonitor.LIZ("LinkMediaM", StringBuilderCache.release(sb), null, null, null, false, 92);
        if (linkPipelineManager$mRtcInfoListener$1 == null) {
            return;
        }
        this.LJII.remove(linkPipelineManager$mRtcInfoListener$1);
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LJJJJL(String reason) {
        InterfaceC639450Ovs liveStream;
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startAudioCapture reason ");
        sb.append(reason);
        LinkMonitor.LIZ("LinkMediaM", StringBuilderCache.release(sb), null, null, null, true, 60);
        InterfaceC316240CLb interfaceC316240CLb = this.LIZJ;
        if (interfaceC316240CLb != null && (liveStream = interfaceC316240CLb.getLiveStream()) != null) {
            if (!HeliosOptimize.shouldSkip(9200012, liveStream)) {
                Object[] objArr = {reason};
                if (!HeliosOptimize.shouldSkip(9200012, liveStream, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                    extraInfo.setHashTokenValue(-1388338157);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", liveStream, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            liveStream.LJJJJL(reason);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LJJJJLI(String reason) {
        InterfaceC639450Ovs liveStream;
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopAudioCapture reason ");
        sb.append(reason);
        LinkMonitor.LIZ("LinkMediaM", StringBuilderCache.release(sb), null, null, null, true, 60);
        InterfaceC316240CLb interfaceC316240CLb = this.LIZJ;
        if (interfaceC316240CLb != null && (liveStream = interfaceC316240CLb.getLiveStream()) != null) {
            if (!HeliosOptimize.shouldSkip(9200013, liveStream)) {
                Object[] objArr = {reason};
                if (!HeliosOptimize.shouldSkip(9200013, liveStream, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                    extraInfo.setHashTokenValue(-620595277);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", liveStream, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            liveStream.LJJJJLI(reason);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LJLZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!StringsKt__StringsKt.isBlank(reason)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" by ");
            sb.append(reason);
            LinkMonitor.LIZ("LinkMediaM", "muteAudio", StringBuilderCache.release(sb), null, null, true, 56);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("by ");
            sb2.append(Log.getStackTraceString(new Throwable()));
            LinkMonitor.LIZ("LinkMediaM", "muteAudio", StringBuilderCache.release(sb2), null, null, true, 56);
        }
        InterfaceC316240CLb interfaceC316240CLb = this.LIZJ;
        if (interfaceC316240CLb != null) {
            interfaceC316240CLb.LJZL(true, reason);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LL(String reason) {
        String str;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!StringsKt__StringsKt.isBlank(reason)) {
            str = reason;
        } else {
            str = null;
        }
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("by ");
            sb.append(str);
            LinkMonitor.LIZ("LinkMediaM", "unMuteAudio", StringBuilderCache.release(sb), null, null, true, 56);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("by ");
            sb2.append(Log.getStackTraceString(new Throwable()));
            LinkMonitor.LIZ("LinkMediaM", "unMuteAudio", StringBuilderCache.release(sb2), null, null, true, 56);
        }
        InterfaceC316240CLb interfaceC316240CLb = this.LIZJ;
        if (interfaceC316240CLb != null) {
            interfaceC316240CLb.LJZL(false, reason);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLIIL(String str) {
        InterfaceC316240CLb interfaceC316240CLb;
        LiveCore liveCore;
        InterfaceC912590ZkM featureManager;
        LinkMonitor.LIZ("LinkMediaM", "updateLiveSdkParams", String.valueOf(str), null, null, false, 120);
        if (str != null && !StringsKt__StringsKt.isBlank(str) && (interfaceC316240CLb = this.LIZJ) != null && (liveCore = interfaceC316240CLb.getLiveCore()) != null) {
            try {
                ((LiveSdkParamsAdjuster) this.LJIILIIL.getValue()).LIZ(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv92.mul3.med.lin6", "updateLiveSdkParams", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error msg ");
                sb.append(e.getMessage());
                LinkMonitor.LIZ("LinkMediaM", "SdkParamsAdjustError", StringBuilderCache.release(sb), e, LinkMonitor.LogLevel.ERROR, false, 96);
            }
            liveCore.updateSdkParams(str, null);
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                featureManager.LJIILL("is_strategy_support_scene", Boolean.FALSE, FeatureType.MONITOR);
            }
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void switchVideoCapture(int i) {
        InterfaceC639450Ovs liveStream;
        LinkMonitor.LIZ("LinkMediaM", "switchVideoCapture", String.valueOf(i), null, null, true, 56);
        InterfaceC316240CLb interfaceC316240CLb = this.LIZJ;
        if (interfaceC316240CLb != null && (liveStream = interfaceC316240CLb.getLiveStream()) != null) {
            if (!HeliosOptimize.shouldSkip(9200011, liveStream)) {
                Object[] objArr = {Integer.valueOf(i)};
                if (!HeliosOptimize.shouldSkip(9200011, liveStream, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
                    extraInfo.setHashTokenValue(2019095503);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", liveStream, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            liveStream.switchVideoCapture(i);
        }
    }

    @Override // X.AbstractC316090CKm, X.InterfaceC316480CLz
    public final void LJ(C0CLC c0clc) {
        Pair<Boolean, String> pairLJIIJ;
        super.LJ(c0clc);
        LinkMonitor.LIZ("LinkMediaM", "detach", null, null, null, false, 92);
        if (c0clc != null && (pairLJIIJ = c0clc.LJIIJ()) != null && pairLJIIJ.getFirst().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detach intercepted by ");
            sb.append(c0clc.LJIIJ().getSecond());
            LinkMonitor.LIZ("LinkMediaM", "DetachIntercepted", StringBuilderCache.release(sb), null, null, false, 120);
            return;
        }
        LiveSdkParamsAdjuster liveSdkParamsAdjuster = (LiveSdkParamsAdjuster) this.LJIILIIL.getValue();
        liveSdkParamsAdjuster.LIZJ = 0;
        liveSdkParamsAdjuster.LIZLLL = 0;
        liveSdkParamsAdjuster.LJ = 0;
        liveSdkParamsAdjuster.LJFF = 0;
        liveSdkParamsAdjuster.LJI = 0;
        liveSdkParamsAdjuster.LJII = 0;
        C0CLQ c0clqLJJIJIIJI = LJJIJIIJI();
        c0clqLJJIJIIJI.getClass();
        c0clqLJJIJIIJI.LIZIZ = false;
        c0clqLJJIJIIJI.LIZ = false;
        c0clqLJJIJIIJI.LIZ("detach");
        C316270CLe c316270CLeLJJIJ = LJJIJ();
        c316270CLeLJJIJ.LIZIZ = false;
        c316270CLeLJJIJ.LIZ = false;
        this.LJII.clear();
        this.LJIIIIZZ.clear();
        this.LJIIJ.clear();
        Client client = this.LIZLLL;
        if (client != null) {
            client.LLJZ(null);
        }
        Client client2 = this.LIZLLL;
        if (client2 != null) {
            client2.stop();
        }
        Client client3 = this.LIZLLL;
        if (client3 != null) {
            client3.dispose();
        }
        InterfaceC316340CLl interfaceC316340CLl = (InterfaceC316340CLl) this.LJIILLIIL.getValue();
        if (interfaceC316340CLl != null) {
            interfaceC316340CLl.release();
        }
        LJJIJL();
        LJJIJIL();
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLF(String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[source] ");
        sb.append(source);
        sb.append(" isVisible ");
        sb.append(z);
        sb.append(" rtcClient ");
        sb.append(this.LIZLLL);
        LinkMonitor.LIZ("LinkMediaM", "setUserVisibility", StringBuilderCache.release(sb), null, null, true, 56);
        Client client = this.LIZLLL;
        if (client != null) {
            client.setUserVisibility(z);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLFF(int i, int i2) {
        InterfaceC639450Ovs liveStream;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" width: ");
        sb.append(i);
        sb.append(", height ");
        sb.append(i2);
        LinkMonitor.LIZ("LinkMediaM", "changeVideoResolution", StringBuilderCache.release(sb), null, null, false, 120);
        InterfaceC316240CLb interfaceC316240CLb = this.LIZJ;
        if (interfaceC316240CLb != null && (liveStream = interfaceC316240CLb.getLiveStream()) != null) {
            liveStream.LLFF(i, i2);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLI(Client rtcClient, String source) {
        Intrinsics.checkNotNullParameter(rtcClient, "rtcClient");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZLLL = rtcClient;
        Client client = this.LIZLLL;
        if (client != null) {
            client.LLJZ(LJJIJIIJIL());
        }
        C0CLQ c0clqLJJIJIIJI = LJJIJIIJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRtcClient ");
        sb.append(source);
        sb.append(' ');
        c0clqLJJIJIIJI.LIZIZ(StringBuilderCache.release(sb), true);
        LJJIJIIJI().LIZ = true;
        LJJIJIIJI().LIZIZ = false;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("source ");
        sb2.append(source);
        LinkMonitor.LIZ("LinkMediaM", "setRtcClient", StringBuilderCache.release(sb2), null, null, false, 120);
        Iterator<InterfaceC316260CLd> it = this.LJIIIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().g1(rtcClient, source);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLIIIJ(ILinkMediaManager.StreamType type, String reason) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(type);
        sb.append(", reason=");
        sb.append(reason);
        sb.append(", rtcClient=");
        sb.append(this.LIZLLL);
        LinkMonitor.LIZ("LinkMediaM", "unPublishStream", StringBuilderCache.release(sb), null, null, true, 56);
        int i = C0CLO.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Client client = this.LIZLLL;
                    if (client != null) {
                        client.LJLJLJ(true, reason);
                    }
                    Client client2 = this.LIZLLL;
                    if (client2 != null) {
                        client2.LJII(true);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            Client client3 = this.LIZLLL;
            if (client3 == null) {
                return;
            }
            client3.LJII(true);
            return;
        }
        Client client4 = this.LIZLLL;
        if (client4 == null) {
            return;
        }
        client4.LJLJLJ(true, reason);
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLIIIL(ILinkMediaManager.StreamType type, String reason) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(type);
        sb.append(", reason=");
        sb.append(reason);
        sb.append(", rtcClient=");
        sb.append(this.LIZLLL);
        LinkMonitor.LIZ("LinkMediaM", "publishStream", StringBuilderCache.release(sb), null, null, true, 56);
        int i = C0CLO.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Client client = this.LIZLLL;
                    if (client != null) {
                        client.LJII(false);
                    }
                    Client client2 = this.LIZLLL;
                    if (client2 != null) {
                        client2.LJLJLJ(false, reason);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            Client client3 = this.LIZLLL;
            if (client3 == null) {
                return;
            }
            client3.LJII(false);
            return;
        }
        Client client4 = this.LIZLLL;
        if (client4 == null) {
            return;
        }
        client4.LJLJLJ(false, reason);
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLIIJI(C641890Ozo streamInfo, int i) {
        Intrinsics.checkNotNullParameter(streamInfo, "streamInfo");
        Client client = this.LIZLLL;
        if (client != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("streamInfo");
            sb.append(streamInfo);
            sb.append(" mode");
            sb.append(i);
            LinkMonitor.LIZ("LinkMediaM", "setRemoteVideoSuperResolution", StringBuilderCache.release(sb), null, null, false, 120);
            switch (i) {
                case 0:
                    client.LLLIIL(streamInfo, VideoSuperResolutionMode.OFF);
                    break;
                case 1:
                    client.LLLIIL(streamInfo, VideoSuperResolutionMode.SCALE_AUTO);
                    break;
                case 2:
                    client.LLLIIL(streamInfo, VideoSuperResolutionMode.SCALE_15X);
                    break;
                case 3:
                    client.LLLIIL(streamInfo, VideoSuperResolutionMode.SCALE_20X);
                    break;
                case 4:
                    client.LLLIIL(streamInfo, VideoSuperResolutionMode.SCALE_11X);
                    break;
                case 5:
                    client.LLLIIL(streamInfo, VideoSuperResolutionMode.SCALE_12X);
                    break;
                case 6:
                    client.LLLIIL(streamInfo, VideoSuperResolutionMode.SCALE_13X);
                    break;
                case 7:
                    client.LLLIIL(streamInfo, VideoSuperResolutionMode.SCALE_14X);
                    break;
            }
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLILII(ILinkMediaManager.StreamType type, String reason) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.LIZLLL == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(type.ordinal());
        sb.append(" reason ");
        sb.append(reason);
        LinkMonitor.LIZ("LinkMediaM", "unSubscribeAllRemoteStreams", StringBuilderCache.release(sb), null, null, true, 56);
        int i = C0CLO.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Client client = this.LIZLLL;
                    if (client != null) {
                        client.LJLZ(true);
                    }
                    Client client2 = this.LIZLLL;
                    if (client2 != null) {
                        client2.LLILLJJLI(true, reason);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            Client client3 = this.LIZLLL;
            if (client3 == null) {
                return;
            }
            client3.LJLZ(true);
            return;
        }
        Client client4 = this.LIZLLL;
        if (client4 == null) {
            return;
        }
        client4.LLILLJJLI(true, reason);
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLJI(ILinkMediaManager.StreamType type, String reason) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.LIZLLL == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(type.ordinal());
        sb.append(" reason ");
        sb.append(reason);
        LinkMonitor.LIZ("LinkMediaM", "subscribeAllRemoteStreams", StringBuilderCache.release(sb), null, null, true, 56);
        int i = C0CLO.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Client client = this.LIZLLL;
                    if (client != null) {
                        client.LJLZ(false);
                    }
                    Client client2 = this.LIZLLL;
                    if (client2 != null) {
                        client2.LLILLJJLI(false, reason);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            Client client3 = this.LIZLLL;
            if (client3 == null) {
                return;
            }
            client3.LJLZ(false);
            return;
        }
        Client client4 = this.LIZLLL;
        if (client4 == null) {
            return;
        }
        client4.LLILLJJLI(false, reason);
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLJIJIL(InterfaceC316240CLb client, String source) {
        InterfaceC639450Ovs liveStream;
        InterfaceC639450Ovs liveStream2;
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZJ = client;
        LJJIJ().LIZ = true;
        LJJIJ().LIZIZ = false;
        if (!this.LIZIZ) {
            InterfaceC316240CLb interfaceC316240CLb = this.LIZJ;
            if (interfaceC316240CLb != null && (liveStream2 = interfaceC316240CLb.getLiveStream()) != null) {
                liveStream2.J((ILiveStream.ILiveStreamInfoListener) this.LJIIZILJ.getValue());
            }
            InterfaceC316240CLb interfaceC316240CLb2 = this.LIZJ;
            if (interfaceC316240CLb2 != null && (liveStream = interfaceC316240CLb2.getLiveStream()) != null) {
                liveStream.u((ILiveStream.ILiveStreamErrorListener) this.LJIJ.getValue());
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source ");
        sb.append(source);
        LinkMonitor.LIZ("LinkMediaM", "setLiveClient", StringBuilderCache.release(sb), null, null, false, 120);
        Iterator<InterfaceC316260CLd> it = this.LJIIIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().mg(client, source);
        }
    }

    public LinkMediaManager(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = z;
        this.LJ = new C316440CLv();
        this.LJII = new CopyOnWriteArraySet<>();
        this.LJIIIIZZ = new CopyOnWriteArraySet<>();
        this.LJIIIZ = new CopyOnWriteArraySet<>();
        this.LJIIJ = new ConcurrentHashMap<>();
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(169));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(170));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 138));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 142));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 140));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 139));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 141));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae A[Catch: all -> 0x00ef, TryCatch #1 {all -> 0x00ef, blocks: (B:9:0x0036, B:11:0x0040, B:12:0x0048, B:14:0x004c, B:16:0x0056, B:18:0x005a, B:20:0x0060, B:21:0x006b, B:23:0x006f, B:25:0x0075, B:26:0x0080, B:28:0x00ae, B:29:0x00be), top: B:39:0x0036 }] */
    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLII(X.C0CAF r20, X.C316170CKu r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livelink.multilink.media.LinkMediaManager.LLII(X.0CAF, X.0CKu):void");
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLILLIZIL(C641020OyP config, C316180CKv c316180CKv) throws JSONException {
        String str;
        Client clientLJLJJL;
        Intrinsics.checkNotNullParameter(config, "config");
        Client client = this.LIZLLL;
        InterfaceC639450Ovs liveStream = null;
        if (client != null && LJJIJIIJI().LIZ) {
            LinkMonitor.LIZ("LinkMediaM", "rtc client already init!", null, null, null, false, 124);
            c316180CKv.q1(0L, client);
            return;
        }
        if (this.LIZJ == null) {
            C316270CLe c316270CLeLJJIJ = LJJIJ();
            c316270CLeLJJIJ.LIZIZ = false;
            c316270CLeLJJIJ.LIZ = false;
            LinkMonitor.LIZ("LinkMediaM", "live client is null when init rtc client", null, null, null, false, 124);
            c316180CKv.p3(0L, new Exception("live client is null"));
            return;
        }
        if (config.LIZIZ != null && (str = config.LIZLLL) != null && !StringsKt__StringsKt.isBlank(str)) {
            LJJIJIIJI().LIZIZ = true;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                if (((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).isBoe()) {
                    config.LJJIL = Config.Env.ENV_BOE;
                }
                if (((Boolean) C0Q6Y.LJIILL.getValue(null, C0Q6Y.LIZ[14])).booleanValue()) {
                    config.LJJIL = Config.Env.ENV_TEST;
                }
                config.LJI = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getChannel();
                config.LJII = String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).appId());
                config.LJIIIIZZ = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getVersionCode();
                config.LJIIIZ = String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getUpdateVersionCode());
                config.LJJLIIIJ = C639550Ow2.LIZ();
                Boolean value = new SettingKey<Boolean>() { // from class: X.0CLi
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                config.LJLI = value.booleanValue();
                InterfaceC316240CLb interfaceC316240CLb = this.LIZJ;
                if (interfaceC316240CLb != null) {
                    clientLJLJJL = interfaceC316240CLb.LJLJJL(config);
                } else {
                    clientLJLJJL = null;
                }
                this.LIZLLL = clientLJLJJL;
                Client client2 = this.LIZLLL;
                if (client2 != null) {
                    LJJIJIIJI().LIZ = true;
                    InterfaceC316340CLl interfaceC316340CLl = (InterfaceC316340CLl) this.LJIILLIIL.getValue();
                    if (interfaceC316340CLl != null) {
                        InterfaceC316240CLb interfaceC316240CLb2 = this.LIZJ;
                        if (interfaceC316240CLb2 != null) {
                            liveStream = interfaceC316240CLb2.getLiveStream();
                        }
                        interfaceC316340CLl.LIZ(liveStream);
                    }
                    Client client3 = this.LIZLLL;
                    if (client3 != null) {
                        client3.LLJZ(LJJIJIIJIL());
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("duration ");
                    sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    LinkMonitor.LIZ("LinkMediaM", "rtc client init success", StringBuilderCache.release(sb), null, null, false, 88);
                    c316180CKv.q1(SystemClock.elapsedRealtime() - jElapsedRealtime, client2);
                }
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        LinkMonitor.LIZ("LinkMediaM", "rtc init failed config is invalid", null, null, null, false, 124);
        c316180CKv.p3(0L, new Exception("config is invalid"));
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLILL(ILinkMediaManager.StreamType type, String str, String reason) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.LIZLLL == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(type.ordinal());
        sb.append(" interactId ");
        sb.append(str);
        LinkMonitor.LIZ("LinkMediaM", "unSubscribeRemoteStream", StringBuilderCache.release(sb), null, null, true, 56);
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            int i = C0CLO.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        Client client = this.LIZLLL;
                        if (client != null) {
                            client.LJIIIZ(str, true, reason);
                        }
                        Client client2 = this.LIZLLL;
                        if (client2 != null) {
                            client2.LJJLIIIJJI(str, true);
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Client client3 = this.LIZLLL;
                if (client3 == null) {
                    return;
                }
                client3.LJJLIIIJJI(str, true);
                return;
            }
            Client client4 = this.LIZLLL;
            if (client4 == null) {
                return;
            }
            client4.LJIIIZ(str, true, reason);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLJ(ILinkMediaManager.StreamType type, String str, String reason) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.LIZLLL == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(type.ordinal());
        sb.append(" interactId ");
        sb.append(str);
        sb.append(" reason ");
        sb.append(reason);
        LinkMonitor.LIZ("LinkMediaM", "subscribeRemoteStream", StringBuilderCache.release(sb), null, null, true, 24);
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            int i = C0CLO.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        Client client = this.LIZLLL;
                        if (client != null) {
                            client.LJIIIZ(str, false, reason);
                        }
                        Client client2 = this.LIZLLL;
                        if (client2 != null) {
                            client2.LJJLIIIJJI(str, false);
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Client client3 = this.LIZLLL;
                if (client3 == null) {
                    return;
                }
                client3.LJJLIIIJJI(str, false);
                return;
            }
            Client client4 = this.LIZLLL;
            if (client4 == null) {
                return;
            }
            client4.LJIIIZ(str, false, reason);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLIILII(boolean z, int i, ArrayList<String> highPriorityRemoteUsers, String source) throws JSONException {
        Intrinsics.checkNotNullParameter(highPriorityRemoteUsers, "highPriorityRemoteUsers");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            Client client = this.LIZLLL;
            if (client != null) {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("enable", z);
                jSONObject2.put("select_count", i);
                jSONObject2.put("high_priority_remote_users", new JSONArray((Collection) highPriorityRemoteUsers));
                jSONObject.put("rtc.downlink_audio_selection_config", jSONObject2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enable ");
                sb.append(z);
                sb.append(" selectCount ");
                sb.append(i);
                sb.append(" source ");
                sb.append(source);
                LinkMonitor.LIZ("LinkMediaM", "setAudioSelect", StringBuilderCache.release(sb), null, null, false, 120);
                client.LLLILZ(jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv92.mul3.med.lin6", "setAudioSelect", "org/json/JSONException", ProfileManager.VERSION);
            LinkMonitor.LIZ("LinkMediaM", "setAudioSelect json exception error ", e.getMessage(), null, null, false, 120);
        }
    }

    @Override // com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager
    public final void LLILZIL(boolean z, boolean z2, boolean z3, boolean z4, String source, C0CLH c0clh) {
        String str;
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needPushStream ");
        sb.append(z);
        sb.append(" isUserVisible ");
        sb.append(z2);
        sb.append(" needSubscribeRemoteAudio ");
        sb.append(z3);
        sb.append(" needSubscribeRemoteVideo ");
        sb.append(z4);
        sb.append("[source] ");
        sb.append(source);
        LinkMonitor.LIZ("LinkMediaM", "startRtcEngine", StringBuilderCache.release(sb), null, null, false, 120);
        Client client = this.LIZLLL;
        if (client != null) {
            if (LJJIJIIJI().LJ) {
                LinkMonitor.LIZ("LinkMediaM", "rtc engine is on skip!", null, null, null, false, 124);
                return;
            }
            if (LJJIJIIJI().LIZJ) {
                LinkMonitor.LIZ("LinkMediaM", "rtc engine is starting skip", null, null, null, false, 124);
                return;
            }
            C641020OyP config = client.getConfig();
            if (config != null && (str = config.LIZLLL) != null && StringsKt__StringsKt.isBlank(str)) {
                LinkMonitor.LIZ("LinkMediaM", "rtc ext info is null or blank", null, null, LinkMonitor.LogLevel.ERROR, false, 108);
                LJJIJIIJIL().LJJZ(client, -1, -12303L, new Exception("rtc ext info is null or blank"));
                return;
            }
            LJJIJIIJI().LIZJ = true;
            LJJIJIIJI().LIZIZ("startRtcEngine", false);
            c0clh.A2();
            this.LJIIJ.clear();
            this.LJIILJJIL = SystemClock.elapsedRealtime();
            InteractLinkFullLinkMonitor.LJJJJZI();
            try {
                client.getConfig().LJJJJZ = C0C58.LJIIL().LJJ;
                if (!z3) {
                    LLILII(ILinkMediaManager.StreamType.AUDIO, source);
                }
                if (!z4) {
                    LLILII(ILinkMediaManager.StreamType.VIDEO, source);
                }
                if (!z) {
                    client.getConfig().LJJJJIZL = z2;
                    client.getConfig().LJJJJJ = z3;
                    client.getConfig().LJJJJJL = z4;
                    client.LJJLIIIJILLIZJL();
                } else {
                    client.start();
                }
                Disposable disposable = this.LJI;
                if (disposable != null) {
                    disposable.dispose();
                }
                Disposable disposable2 = this.LJFF;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                Disposable disposableSubscribe = Observable.timer(C668970Q5s.LJJLIIIIJ(), TimeUnit.SECONDS).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 451), 221));
                RxUtilKt.LIZIZ(disposableSubscribe, this.LIZ);
                this.LJFF = disposableSubscribe;
                this.LJ.LIZ = client;
                try {
                    client.LJJLIIJ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.api.ut.lin32", "otuoeng", "java/lang/Exception", ProfileManager.VERSION);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.liv92.mul3.med.lin6", "strteng", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start rtc crash ");
                sb2.append(th);
                sb2.append(" stackTrace=");
                sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
                LinkMonitor.LIZ("LinkMediaM", StringBuilderCache.release(sb2), null, null, LinkMonitor.LogLevel.ERROR, false, 108);
                Disposable disposable3 = this.LJFF;
                if (disposable3 != null) {
                    disposable3.dispose();
                }
                LJJIJIIJI().LIZJ = false;
                LJJIJIIJIL().LJJZ(this.LIZLLL, -1, -12304L, new Exception(th));
            }
        }
    }
}
