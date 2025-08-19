package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.livesdk.config.LiveDescriptorLoadConfig;
import com.bytedance.android.livesdk.config.LoadStrategyConfig;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Collection;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05uO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1544105uO {
    public final InterfaceC1570705yg LIZ;
    public final InterfaceC1544705uU LIZIZ;

    public final void LIZ(Runnable doAfterGroupLoaded) {
        Intrinsics.checkNotNullParameter(doAfterGroupLoaded, "doAfterGroupLoaded");
        this.LIZIZ.LIZIZ(doAfterGroupLoaded);
    }

    public final void LIZIZ(Runnable doAfterGroupLoaded) {
        Intrinsics.checkNotNullParameter(doAfterGroupLoaded, "doAfterGroupLoaded");
        this.LIZIZ.LIZJ(doAfterGroupLoaded);
    }

    public final void LIZJ(Runnable doAfterGroupLoaded) {
        Intrinsics.checkNotNullParameter(doAfterGroupLoaded, "doAfterGroupLoaded");
        this.LIZIZ.LIZLLL(doAfterGroupLoaded);
    }

    public final void LIZLLL(Runnable doAfterGroupLoaded) {
        Intrinsics.checkNotNullParameter(doAfterGroupLoaded, "doAfterGroupLoaded");
        this.LIZIZ.LIZ(doAfterGroupLoaded);
    }

    public C1544105uO(LoadStrategyConfig loadStrategyConfig, final InterfaceC1561705xE componentManager, final C068E priorityOperator) {
        String loadStrategy;
        InterfaceC1544705uU c1571705yq;
        Intrinsics.checkNotNullParameter(priorityOperator, "priorityOperator");
        Intrinsics.checkNotNullParameter(componentManager, "componentManager");
        this.LIZ = priorityOperator;
        if (loadStrategyConfig != null) {
            loadStrategy = loadStrategyConfig.getLoadStrategy();
        } else {
            loadStrategy = null;
        }
        LiveDescriptorLoadConfig.Companion companion = LiveDescriptorLoadConfig.Companion;
        if (Intrinsics.areEqual(loadStrategy, companion.getLOAD_STRATEGY_IN_ORDER())) {
            c1571705yq = new C1571705yq(loadStrategyConfig, componentManager, priorityOperator);
        } else if (!Intrinsics.areEqual(loadStrategy, companion.getLOAD_STRATEGY_TOGETHER()) && Intrinsics.areEqual(loadStrategy, companion.getLOAD_STRATEGY_TRIGGER())) {
            c1571705yq = new InterfaceC1544705uU(componentManager, priorityOperator) { // from class: X.05yp
                public final InterfaceC1561705xE LIZ;
                public final InterfaceC1570705yg LIZIZ;
                public final Lazy LIZJ;
                public boolean LIZLLL;

                @Override // X.InterfaceC1544705uU
                public final void onDestroy() {
                    if (this.LIZLLL) {
                        return;
                    }
                    C1571905ys.LIZIZ("onDestroy");
                    this.LIZLLL = true;
                    QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZJ.getValue(), null);
                    this.LIZIZ.release();
                }

                @Override // X.InterfaceC1544705uU
                public final void LIZ(Runnable runnable) {
                    C1571905ys.LIZIZ("loadP2Group");
                    LJ(this.LIZIZ.LIZIZ(), runnable);
                }

                @Override // X.InterfaceC1544705uU
                public final void LIZIZ(Runnable runnable) {
                    C1571905ys.LIZIZ("loadOtherGroup");
                    LJ(this.LIZIZ.LIZJ(), runnable);
                }

                @Override // X.InterfaceC1544705uU
                public final void LIZJ(Runnable runnable) {
                    C1571905ys.LIZIZ("loadP0Group");
                    LJ(this.LIZIZ.LIZLLL(), runnable);
                }

                @Override // X.InterfaceC1544705uU
                public final void LIZLLL(Runnable runnable) {
                    C1571905ys.LIZIZ("loadP1Group");
                    LJ(this.LIZIZ.LIZ(), runnable);
                }

                {
                    Intrinsics.checkNotNullParameter(componentManager, "componentManager");
                    Intrinsics.checkNotNullParameter(priorityOperator, "priorityOperator");
                    this.LIZ = componentManager;
                    this.LIZIZ = priorityOperator;
                    this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Handler>() { // from class: com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorLoadTogetherStrategy$sHandler$2
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Handler invoke() {
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "DescriptorLoadTogetherStrategy$sHandler$2_invoke");
                            return transmitHandler;
                        }
                    });
                }

                public final void LJ(TreeMap<Double, DescriptorContainer> treeMap, Runnable runnable) {
                    if (this.LIZLLL) {
                        return;
                    }
                    LayerDescriptorList layerDescriptorList = new LayerDescriptorList();
                    LayerDescriptorList layerDescriptorList2 = new LayerDescriptorList();
                    Collection<DescriptorContainer> collectionValues = treeMap.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    for (DescriptorContainer descriptorContainer : collectionValues) {
                        LayerDescriptorList fontDescriptorList = descriptorContainer.getFontDescriptorList();
                        if (fontDescriptorList != null) {
                            layerDescriptorList.addAll(fontDescriptorList);
                        }
                        LayerDescriptorList otherDescriptorList = descriptorContainer.getOtherDescriptorList();
                        if (otherDescriptorList != null) {
                            layerDescriptorList2.addAll(otherDescriptorList);
                        }
                    }
                    this.LIZ.rj(C15821061g.LIZJ, layerDescriptorList);
                    this.LIZ.rj(C15821061g.LJ, layerDescriptorList2);
                    runnable.run();
                }
            };
        } else {
            c1571705yq = new InterfaceC1544705uU(componentManager, priorityOperator) { // from class: X.05yp
                public final InterfaceC1561705xE LIZ;
                public final InterfaceC1570705yg LIZIZ;
                public final Lazy LIZJ;
                public boolean LIZLLL;

                @Override // X.InterfaceC1544705uU
                public final void onDestroy() {
                    if (this.LIZLLL) {
                        return;
                    }
                    C1571905ys.LIZIZ("onDestroy");
                    this.LIZLLL = true;
                    QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZJ.getValue(), null);
                    this.LIZIZ.release();
                }

                @Override // X.InterfaceC1544705uU
                public final void LIZ(Runnable runnable) {
                    C1571905ys.LIZIZ("loadP2Group");
                    LJ(this.LIZIZ.LIZIZ(), runnable);
                }

                @Override // X.InterfaceC1544705uU
                public final void LIZIZ(Runnable runnable) {
                    C1571905ys.LIZIZ("loadOtherGroup");
                    LJ(this.LIZIZ.LIZJ(), runnable);
                }

                @Override // X.InterfaceC1544705uU
                public final void LIZJ(Runnable runnable) {
                    C1571905ys.LIZIZ("loadP0Group");
                    LJ(this.LIZIZ.LIZLLL(), runnable);
                }

                @Override // X.InterfaceC1544705uU
                public final void LIZLLL(Runnable runnable) {
                    C1571905ys.LIZIZ("loadP1Group");
                    LJ(this.LIZIZ.LIZ(), runnable);
                }

                {
                    Intrinsics.checkNotNullParameter(componentManager, "componentManager");
                    Intrinsics.checkNotNullParameter(priorityOperator, "priorityOperator");
                    this.LIZ = componentManager;
                    this.LIZIZ = priorityOperator;
                    this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Handler>() { // from class: com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorLoadTogetherStrategy$sHandler$2
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Handler invoke() {
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "DescriptorLoadTogetherStrategy$sHandler$2_invoke");
                            return transmitHandler;
                        }
                    });
                }

                public final void LJ(TreeMap<Double, DescriptorContainer> treeMap, Runnable runnable) {
                    if (this.LIZLLL) {
                        return;
                    }
                    LayerDescriptorList layerDescriptorList = new LayerDescriptorList();
                    LayerDescriptorList layerDescriptorList2 = new LayerDescriptorList();
                    Collection<DescriptorContainer> collectionValues = treeMap.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    for (DescriptorContainer descriptorContainer : collectionValues) {
                        LayerDescriptorList fontDescriptorList = descriptorContainer.getFontDescriptorList();
                        if (fontDescriptorList != null) {
                            layerDescriptorList.addAll(fontDescriptorList);
                        }
                        LayerDescriptorList otherDescriptorList = descriptorContainer.getOtherDescriptorList();
                        if (otherDescriptorList != null) {
                            layerDescriptorList2.addAll(otherDescriptorList);
                        }
                    }
                    this.LIZ.rj(C15821061g.LIZJ, layerDescriptorList);
                    this.LIZ.rj(C15821061g.LJ, layerDescriptorList2);
                    runnable.run();
                }
            };
        }
        this.LIZIZ = c1571705yq;
    }
}
