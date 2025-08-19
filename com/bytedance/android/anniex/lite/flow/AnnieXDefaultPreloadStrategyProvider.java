package com.bytedance.android.anniex.lite.flow;

import X.AbstractC1528160plD;
import X.C1527970pku;
import X.C1527980pkv;
import X.C1528070pl4;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.lite.flow.base.dispatch.IAnnieXPreloadStrategyProvider;
import com.bytedance.android.anniex.lite.flow.web.task.AnnieXWebEnginePreloadTask$work$2;
import com.bytedance.android.anniex.lite.flow.web.task.AnnieXWebModelPreloadTask$work$2;
import com.bytedance.android.anniex.lite.task.AnnieXCacheParamTask$work$2;
import com.bytedance.android.anniex.lite.task.AnnieXLatchTask$work$2;
import com.bytedance.android.anniex.lite.task.AnnieXLynxModelPreloadTask$work$2;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes26.dex */
public final class AnnieXDefaultPreloadStrategyProvider implements IAnnieXPreloadStrategyProvider {
    @Override // com.bytedance.android.anniex.lite.flow.base.dispatch.IAnnieXPreloadStrategyProvider
    public final List<AbstractC1528160plD> LJJLIIIJJI(KitType kitType, final C1527980pkv loadFlowTask) {
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        Intrinsics.checkNotNullParameter(loadFlowTask, "loadFlowTask");
        if (kitType == KitType.LYNX) {
            int i = C1527970pku.LIZ[loadFlowTask.LIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new AbstractC1528160plD(loadFlowTask) { // from class: X.0pl7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(loadFlowTask);
                            Intrinsics.checkNotNullParameter(loadFlowTask, "config");
                        }

                        @Override // X.AbstractC1528160plD
                        public final Unit LIZIZ(CoroutineScope coroutineScope, C1528010pky c1528010pky) {
                            BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnnieXLatchTask$work$2(c1528010pky, this, null), 2, null);
                            return Unit.INSTANCE;
                        }

                        @Override // X.AbstractC1528160plD
                        public final /* bridge */ /* synthetic */ Object LIZ(CoroutineScope coroutineScope, C1528010pky c1528010pky, SuspendLambda suspendLambda) {
                            return LIZIZ(coroutineScope, c1528010pky);
                        }
                    });
                    return arrayList;
                }
                throw new NoWhenBranchMatchedException();
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new AbstractC1528160plD(loadFlowTask) { // from class: X.0pl6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(loadFlowTask);
                    Intrinsics.checkNotNullParameter(loadFlowTask, "config");
                }

                @Override // X.AbstractC1528160plD
                public final Unit LIZIZ(CoroutineScope coroutineScope, C1528010pky c1528010pky) {
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnnieXCacheParamTask$work$2(c1528010pky, this, null), 2, null);
                    return Unit.INSTANCE;
                }

                @Override // X.AbstractC1528160plD
                public final /* bridge */ /* synthetic */ Object LIZ(CoroutineScope coroutineScope, C1528010pky c1528010pky, SuspendLambda suspendLambda) {
                    return LIZIZ(coroutineScope, c1528010pky);
                }
            });
            arrayList2.add(new AbstractC1528160plD(loadFlowTask) { // from class: X.0pl9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(loadFlowTask);
                    Intrinsics.checkNotNullParameter(loadFlowTask, "config");
                }

                @Override // X.AbstractC1528160plD
                public final Unit LIZIZ(CoroutineScope coroutineScope, C1528010pky c1528010pky) {
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnnieXLynxModelPreloadTask$work$2(c1528010pky, this, null), 2, null);
                    return Unit.INSTANCE;
                }

                @Override // X.AbstractC1528160plD
                public final /* bridge */ /* synthetic */ Object LIZ(CoroutineScope coroutineScope, C1528010pky c1528010pky, SuspendLambda suspendLambda) {
                    return LIZIZ(coroutineScope, c1528010pky);
                }
            });
            arrayList2.add(new C1528070pl4(loadFlowTask));
            return arrayList2;
        }
        int i2 = C1527970pku.LIZ[loadFlowTask.LIZ.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                return new ArrayList();
            }
            throw new NoWhenBranchMatchedException();
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new AbstractC1528160plD(loadFlowTask) { // from class: X.0pl8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(loadFlowTask);
                Intrinsics.checkNotNullParameter(loadFlowTask, "config");
            }

            @Override // X.AbstractC1528160plD
            public final Unit LIZIZ(CoroutineScope coroutineScope, C1528010pky c1528010pky) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnnieXWebModelPreloadTask$work$2(c1528010pky, this, null), 2, null);
                return Unit.INSTANCE;
            }

            @Override // X.AbstractC1528160plD
            public final /* bridge */ /* synthetic */ Object LIZ(CoroutineScope coroutineScope, C1528010pky c1528010pky, SuspendLambda suspendLambda) {
                return LIZIZ(coroutineScope, c1528010pky);
            }
        });
        arrayList3.add(new AbstractC1528160plD(loadFlowTask) { // from class: X.0pl5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(loadFlowTask);
                Intrinsics.checkNotNullParameter(loadFlowTask, "config");
            }

            @Override // X.AbstractC1528160plD
            public final Unit LIZIZ(CoroutineScope coroutineScope, C1528010pky c1528010pky) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnnieXWebEnginePreloadTask$work$2(c1528010pky, coroutineScope, this, null), 2, null);
                return Unit.INSTANCE;
            }

            @Override // X.AbstractC1528160plD
            public final /* bridge */ /* synthetic */ Object LIZ(CoroutineScope coroutineScope, C1528010pky c1528010pky, SuspendLambda suspendLambda) {
                return LIZIZ(coroutineScope, c1528010pky);
            }
        });
        return arrayList3;
    }
}
