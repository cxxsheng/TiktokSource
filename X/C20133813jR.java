package X;

import Y.AConsumerS127S0100000_40;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.experiment.WeakNetAbility;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.BlockType;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.BufferingMonitor;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.LoadMoreMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.networkopt.NetworkDancer;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS165S1100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.13jR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20133813jR implements InterfaceC19892912lg, InterfaceC20134313jW {
    public static boolean LIZIZ;
    public static final C20133813jR LIZ = new C20133813jR();
    public static BlockType LIZJ = BlockType.Unblock;
    public static final QArchLiveData<Boolean> LIZLLL = new QArchLiveData<>();
    public static final List<InterfaceC20132813jH> LJ = new ArrayList();

    @Override // X.InterfaceC19892912lg
    public final QArchLiveData<Boolean> LIZLLL() {
        return LIZLLL;
    }

    @Override // X.InterfaceC19892912lg
    public final void LIZ() {
        int i = BufferingMonitor.LIZLLL;
        Disposable disposable = BufferingMonitor.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC19892912lg
    public final void LJI() {
        Lazy lazy = LoadMoreMonitor.LIZ;
        Intrinsics.checkNotNullParameter(this, "longBlockListener");
        C13WO.LIZ("LoadMoreMonitor onloadMore, start monitor");
        Disposable disposable = LoadMoreMonitor.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        LoadMoreMonitor.LIZIZ = ((Observable) LoadMoreMonitor.LIZ.getValue()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 65), 23));
    }

    @Override // X.InterfaceC19892912lg
    public final boolean LJ() {
        if (LIZIZ) {
            if (!BlockType.AwemeFew.equals(LIZJ) && !BlockType.LoadMore.equals(LIZJ) && !BlockType.ContinuousWeakNetwork.equals(LIZJ) && !BlockType.NextNotReady.equals(LIZJ) && !BlockType.POWER.equals(LIZJ)) {
                ABConfig.LIZ.getClass();
                if (((Boolean) ABConfig.LJIJ.getValue()).booleanValue() || C20133913jS.LIZ()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC19892912lg
    public final void LJIIIIZZ(InterfaceC20134313jW listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC19892912lg
    public final void onRenderFirstFrame(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirst,aid:");
        sb.append(str);
        sb.append(", blockType:");
        sb.append(LIZJ);
        C13WO.LIZ(StringBuilderCache.release(sb));
        if (str != null) {
            C20134213jV.LIZIZ = System.currentTimeMillis();
            C20134213jV.LIZ = 0L;
            C20134513jY.LIZ = 0;
        }
    }

    @Override // X.InterfaceC19892912lg
    public final void reset(String str) {
        LIZJ = BlockType.Unblock;
        LIZIZ = false;
        if (str != null) {
            C20134213jV.LIZJ = str;
            C20134213jV.LIZIZ = System.currentTimeMillis();
            C20134213jV.LIZ = 0L;
            BufferingMonitor.LJI = str;
            BufferingMonitor.LIZIZ = System.currentTimeMillis();
            BufferingMonitor.LIZ = 0L;
            BufferingMonitor.LIZLLL = 0;
            BufferingMonitor.LIZJ = 0L;
            Disposable disposable = BufferingMonitor.LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            C20134513jY.LIZ = 0;
            Lazy lazy = LoadMoreMonitor.LIZ;
        }
    }

    @Override // X.InterfaceC19892912lg
    public final void onPlayPrepare(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intrinsics.checkNotNullParameter(this, "longBlockListener");
        int i = C20134513jY.LIZ;
        if (i == 0) {
            C20134513jY.LIZIZ = System.currentTimeMillis();
        } else {
            ABConfig.LIZ.getClass();
            if (i >= ((Number) ABConfig.LJII.getValue()).intValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PrepareMonitor onPlayPrepare:prepare_count not render:");
                sb.append(C20134513jY.LIZ);
                C13WO.LIZ(StringBuilderCache.release(sb));
                if (System.currentTimeMillis() - C20134513jY.LIZIZ >= ((Number) ABConfig.LJI.getValue()).longValue()) {
                    LJFF(BlockType.PrepareButNotRendered, true);
                }
            }
        }
        C20134513jY.LIZ++;
        Disposable disposable = LoadMoreMonitor.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        C20134213jV.LIZIZ = System.currentTimeMillis();
        C20134213jV.LIZ = 0L;
        int i2 = BufferingMonitor.LIZLLL;
        BufferingMonitor.LIZIZ = System.currentTimeMillis();
        BufferingMonitor.LIZ = 0L;
        BufferingMonitor.LIZLLL = 0;
        BufferingMonitor.LIZJ = 0L;
    }

    @Override // X.InterfaceC20134313jW
    public final void LJFF(BlockType blockType, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(blockType, "blockType");
        if (LIZIZ && BlockType.AwemeFew.equals(LIZJ)) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLongBlock:");
        sb.append(blockType);
        sb.append(", connectionType:");
        sb.append(TTNetInit.getEffectiveConnectionType());
        C13WO.LIZ(StringBuilderCache.release(sb));
        if (z2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("awemeFew Triggered, and not set new blocktype:");
            sb2.append(blockType);
            C13WO.LIZ(StringBuilderCache.release(sb2));
            return;
        }
        if (!z) {
            return;
        }
        LIZJ = blockType;
        LIZIZ = true;
        ABConfig.LIZ.getClass();
        if (((Boolean) ABConfig.LJIJ.getValue()).booleanValue() || BlockType.AwemeFew.equals(blockType) || BlockType.ContinuousWeakNetwork.equals(blockType) || BlockType.LoadMore.equals(blockType) || BlockType.NextNotReady.equals(blockType) || BlockType.POWER.equals(blockType) || C20133913jS.LIZ()) {
            LIZLLL.postValue(Boolean.TRUE);
            if (BlockType.LoadMore.equals(blockType) || BlockType.PrepareButNotRendered.equals(blockType) || BlockType.BlockTimeOutOfRange.equals(blockType) || BlockType.BufferingTimeOut.equals(blockType)) {
                Observable.create(new ObservableOnSubscribe() { // from class: X.0Jim
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<Object> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        try {
                            NetworkDancer networkDancerLIZIZ = NetworkDancer.LIZIZ();
                            if (networkDancerLIZIZ != null) {
                                networkDancerLIZIZ.LIZJ();
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.gol2.mon.MonitorController$onLongBlock$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }).subscribeOn(Schedulers.io()).subscribe();
            }
        }
    }

    @Override // X.InterfaceC19892912lg
    public final void LJII(String str, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int i = BufferingMonitor.LIZLLL;
        Intrinsics.checkNotNullParameter(this, "longBlockListener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BufferingMonitor onBuffering, aid:");
        sb.append(str);
        sb.append(", start:");
        sb.append(z);
        sb.append(", fromStop:");
        sb.append(z2);
        C13WO.LIZ(StringBuilderCache.release(sb));
        if (z && BufferingMonitor.LIZJ == 0) {
            BufferingMonitor.LIZJ = System.currentTimeMillis();
            Disposable disposable = BufferingMonitor.LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            BufferingMonitor.LJFF = ((Observable) BufferingMonitor.LJ.getValue()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS165S1100000_40(str, this, 12), 22));
            return;
        }
        Disposable disposable2 = BufferingMonitor.LJFF;
        if (disposable2 == null) {
            return;
        }
        disposable2.dispose();
    }

    @Override // X.InterfaceC19892912lg
    public final void LIZJ(long j, String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intrinsics.checkNotNullParameter(this, "longBlockListener");
        C20134213jV.LIZ += j;
        long jCurrentTimeMillis = System.currentTimeMillis() - C20134213jV.LIZIZ;
        long j2 = C20134213jV.LIZ;
        float f = j2 / jCurrentTimeMillis;
        ABConfig.LIZ.getClass();
        if (j2 >= ((Number) ABConfig.LJIILIIL.getValue()).longValue() && f >= ((Number) ABConfig.LJIIJJI.getValue()).floatValue()) {
            String str2 = C20134213jV.LIZJ;
            if (str2 != null && str != null && StringsKt__StringsJVMKt.equals$default(str2, str, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onBlocked,but same sourceId, not trigger, blockDuration:");
                sb.append(j);
                sb.append(", totalBlockDuration:");
                sb.append(C20134213jV.LIZ);
                sb.append(", source_id:");
                sb.append(str);
                C13WO.LIZ(StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onBlocked:duration:");
            sb2.append(j);
            sb2.append(", blockRate:");
            DecimalFormat decimalFormat = C20134013jT.LIZIZ;
            decimalFormat.setRoundingMode(RoundingMode.FLOOR);
            sb2.append(decimalFormat.format(Float.valueOf(f)));
            sb2.append(", triggered:");
            sb2.append(true);
            sb2.append(",source_id:\t");
            sb2.append(str);
            sb2.append(",total:");
            sb2.append(jCurrentTimeMillis);
            sb2.append(",,blockDuration:");
            sb2.append(C20134213jV.LIZ);
            C13WO.LIZ(StringBuilderCache.release(sb2));
            LJFF(BlockType.BlockTimeOutOfRange, true);
            if (!WeakNetAbility.LIZ()) {
                return;
            }
            C13Q2 c13q2LIZ = C13Q2.LIZ();
            double d = C13Q2.LIZ().LIZ;
            c13q2LIZ.getClass();
            C13Q2.LIZIZ(d, 4);
        }
    }

    @Override // X.InterfaceC19892912lg
    public final void LIZIZ(int i, int i2, Aweme aweme, Aweme aweme2) {
        boolean z;
        int i3;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        Intrinsics.checkNotNullParameter(this, "longBlockListener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeRemainCntMonitor onFeedChanged, pos:");
        sb.append(i);
        sb.append(", cnt:");
        sb.append(i2);
        sb.append(", aid:");
        sb.append(aid);
        C13WO.LIZ(StringBuilderCache.release(sb));
        ABConfig.LIZ.getClass();
        Lazy lazy = ABConfig.LJJIFFI;
        if (((Number) lazy.getValue()).intValue() >= 0 && (i3 = (i2 - i) - 1) <= ((Number) lazy.getValue()).intValue()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AwemeRemainCntMonitor remain cnt:");
            sb2.append(i3);
            C13WO.LIZ(StringBuilderCache.release(sb2));
            LJFF(BlockType.AwemeFew, true);
            z = true;
        } else {
            z = false;
        }
        if (C13WW.LIZ.equals(aid)) {
            C13WO.LIZ("AwemeRemainCntMonitor watch aweme show, reset watch");
            C13WW.LIZ = "";
            if (!z) {
                LJFF(BlockType.AwemeWatch, true);
            }
        }
        String aid2 = aweme.getAid();
        Lazy lazy2 = ABConfig.LJJIIJ;
        if (((Number) lazy2.getValue()).intValue() >= 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ContinuousWeakNetCntMonitor onFeedChanged, pos:");
            sb3.append(i);
            sb3.append(", cnt:");
            sb3.append(i2);
            sb3.append(", aid:");
            sb3.append(aid2);
            C13WO.LIZ(StringBuilderCache.release(sb3));
            C13WZ.a.getClass();
            if (C20049013Px.LIZLLL() < ((Number) ABConfig.LJJIIJZLJL.getValue()).intValue()) {
                C20134713ja.LIZ++;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("ContinuousWeakNetCntMonitor cnt:");
                sb4.append(C20134713ja.LIZ);
                C13WO.LIZ(StringBuilderCache.release(sb4));
                if (C20134713ja.LIZ >= ((Number) lazy2.getValue()).intValue()) {
                    LJFF(BlockType.ContinuousWeakNetwork, true);
                    C20134713ja.LIZ = 0;
                }
            }
        }
        Iterator it = ((ArrayList) LJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC20132813jH) it.next()).LIZIZ(i, i2, aweme, aweme2);
        }
    }
}
