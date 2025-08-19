package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.livesdk.config.LoadStrategyConfig;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05yq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1571705yq implements InterfaceC1544705uU {
    public final InterfaceC1561705xE LIZ;
    public final InterfaceC1570705yg LIZIZ;
    public final LoadStrategyConfig LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Lazy LJII;
    public boolean LJIIIIZZ;

    @Override // X.InterfaceC1544705uU
    public final void onDestroy() {
        if (this.LJIIIIZZ) {
            return;
        }
        C1571905ys.LIZ("onDestroy");
        this.LJIIIIZZ = true;
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJII.getValue(), null);
        this.LIZIZ.release();
    }

    @Override // X.InterfaceC1544705uU
    public final void LIZ(Runnable runnable) {
        C1571905ys.LIZ("loadP2Group");
        LJFF(runnable, this.LJFF);
    }

    @Override // X.InterfaceC1544705uU
    public final void LIZIZ(Runnable runnable) {
        C1571905ys.LIZ("loadOtherGroup");
        LJFF(runnable, this.LJI);
    }

    @Override // X.InterfaceC1544705uU
    public final void LIZJ(Runnable runnable) {
        C1571905ys.LIZ("loadP0Group");
        LJFF(runnable, this.LIZLLL);
    }

    @Override // X.InterfaceC1544705uU
    public final void LIZLLL(Runnable runnable) {
        C1571905ys.LIZ("loadP1Group");
        LJFF(runnable, this.LJ);
    }

    public final void LJFF(Runnable runnable, String str) {
        TreeMap<Double, DescriptorContainer> treeMapLIZJ;
        LoadStrategyConfig loadStrategyConfig;
        if (this.LJIIIIZZ) {
            return;
        }
        Map<Double, Long> otherInnerDelayTime = null;
        if (Intrinsics.areEqual(str, this.LIZLLL)) {
            treeMapLIZJ = this.LIZIZ.LIZLLL();
        } else if (Intrinsics.areEqual(str, this.LJ)) {
            treeMapLIZJ = this.LIZIZ.LIZ();
        } else if (Intrinsics.areEqual(str, this.LJFF)) {
            treeMapLIZJ = this.LIZIZ.LIZIZ();
        } else if (Intrinsics.areEqual(str, this.LJI)) {
            treeMapLIZJ = this.LIZIZ.LIZJ();
        } else {
            treeMapLIZJ = null;
        }
        if (Intrinsics.areEqual(str, this.LIZLLL)) {
            LoadStrategyConfig loadStrategyConfig2 = this.LIZJ;
            if (loadStrategyConfig2 != null) {
                otherInnerDelayTime = loadStrategyConfig2.getP0InnerDelayTime();
            }
        } else if (Intrinsics.areEqual(str, this.LJ)) {
            LoadStrategyConfig loadStrategyConfig3 = this.LIZJ;
            if (loadStrategyConfig3 != null) {
                otherInnerDelayTime = loadStrategyConfig3.getP1InnerDelayTime();
            }
        } else if (Intrinsics.areEqual(str, this.LJFF)) {
            LoadStrategyConfig loadStrategyConfig4 = this.LIZJ;
            if (loadStrategyConfig4 != null) {
                otherInnerDelayTime = loadStrategyConfig4.getP2InnerDelayTime();
            }
        } else if (Intrinsics.areEqual(str, this.LJI) && (loadStrategyConfig = this.LIZJ) != null) {
            otherInnerDelayTime = loadStrategyConfig.getOtherInnerDelayTime();
        }
        if (treeMapLIZJ != null) {
            LJ(str, treeMapLIZJ.entrySet().iterator(), otherInnerDelayTime, runnable);
        }
    }

    public C1571705yq(LoadStrategyConfig loadStrategyConfig, InterfaceC1561705xE componentManager, C068E priorityOperator) {
        Intrinsics.checkNotNullParameter(componentManager, "componentManager");
        Intrinsics.checkNotNullParameter(priorityOperator, "priorityOperator");
        this.LIZ = componentManager;
        this.LIZIZ = priorityOperator;
        this.LIZJ = loadStrategyConfig;
        this.LIZLLL = "p0";
        this.LJ = "p1";
        this.LJFF = "p2";
        this.LJI = "other";
        this.LJII = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Handler>() { // from class: com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorLoadInOrderStrategy$sHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "DescriptorLoadInOrderStrategy$sHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJ(final String groupKey, final Iterator<? extends Map.Entry<Double, DescriptorContainer>> it, final Map<Double, Long> map, final Runnable runnable) {
        long jLongValue;
        Long l;
        if (this.LJIIIIZZ) {
            return;
        }
        if (it.hasNext()) {
            Map.Entry<Double, DescriptorContainer> next = it.next();
            double dDoubleValue = next.getKey().doubleValue();
            if (map != null && (l = map.get(Double.valueOf(dDoubleValue))) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            final DescriptorContainer value = next.getValue();
            if (Intrinsics.areEqual(groupKey, this.LIZLLL) && jLongValue == 0) {
                if (!this.LJIIIIZZ) {
                    LayerDescriptorList fontDescriptorList = value.getFontDescriptorList();
                    if (fontDescriptorList != null) {
                        this.LIZ.rj(C15821061g.LIZJ, fontDescriptorList);
                    }
                    LayerDescriptorList otherDescriptorList = value.getOtherDescriptorList();
                    if (otherDescriptorList != null) {
                        this.LIZ.rj(C15821061g.LJ, otherDescriptorList);
                    }
                    Intrinsics.checkNotNullParameter(groupKey, "groupKey");
                    LJ(groupKey, it, map, runnable);
                    return;
                }
                return;
            }
            ((Handler) this.LJII.getValue()).postDelayed(new Runnable() { // from class: X.05yr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!this.a.LJIIIIZZ) {
                        LayerDescriptorList fontDescriptorList2 = value.getFontDescriptorList();
                        if (fontDescriptorList2 != null) {
                            this.a.LIZ.rj(C15821061g.LIZJ, fontDescriptorList2);
                        }
                        LayerDescriptorList otherDescriptorList2 = value.getOtherDescriptorList();
                        if (otherDescriptorList2 != null) {
                            this.a.LIZ.rj(C15821061g.LJ, otherDescriptorList2);
                        }
                        String groupKey2 = groupKey;
                        Intrinsics.checkNotNullParameter(groupKey2, "groupKey");
                        this.a.LJ(groupKey, it, map, runnable);
                    }
                }
            }, jLongValue);
            return;
        }
        if (Intrinsics.areEqual(groupKey, this.LIZLLL)) {
            if (this.LJIIIIZZ || runnable == null) {
                return;
            }
            runnable.run();
            return;
        }
        ((Handler) this.LJII.getValue()).post(new Runnable() { // from class: X.05yt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable2;
                if (!this.a.LJIIIIZZ && (runnable2 = runnable) != null) {
                    runnable2.run();
                }
            }
        });
    }
}
