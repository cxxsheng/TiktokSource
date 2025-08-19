package X;

import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.live.browser.jsbridge.base.RevenueHybridHiddenResultModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentDataStore;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0mtn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1418160mtn implements C07VH {
    public final GroupScope a;
    public final CompositeDisposable b;

    @Override // X.C07VH
    public final void onStop() {
        this.b.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(((C17AI) C1486800ogV.LIZ(C17AI.class)).qk(new InterfaceC1417900mtN() { // from class: X.0msx
            @Override // X.InterfaceC1417910mtO
            public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager iJSBridgeManager) {
                return C1417660msz.LIZ(iJSBridgeManager);
            }

            @Override // X.InterfaceC1417910mtO
            public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager iJSBridgeManager) {
                return C1417660msz.LIZIZ(iJSBridgeManager);
            }

            @Override // X.InterfaceC1417900mtN
            public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1417900mtN
            public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                final C1418160mtn c1418160mtn = this.a;
                return MapsKt__MapsKt.mapOf(TuplesKt.to("changeGroupLiveContainerStatus", new BaseStatefulMethod.Provider() { // from class: X.0mg7
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1409660mg5<C1409720mgB, Object>(c1418160mtn.a) { // from class: X.0mg6
                            public final GroupScope a;

                            {
                                this.a = groupScope;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                int iIntValue;
                                C1409720mgB params = (C1409720mgB) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                Integer numLIZ = params.LIZ();
                                if (numLIZ != null) {
                                    iIntValue = numLIZ.intValue();
                                } else {
                                    iIntValue = -1;
                                }
                                GroupScope groupScope = this.a;
                                if (groupScope != null) {
                                    ScopeManager.LIZ.getClass();
                                    GroupComponentDataStore groupComponentDataStore = (GroupComponentDataStore) ScopeManager.LJFF(groupScope, GroupComponentDataStore.class);
                                    if (groupComponentDataStore != null) {
                                        groupComponentDataStore.LJIIJ(iIntValue);
                                    }
                                }
                            }
                        };
                    }
                }), TuplesKt.to("revenue.hybridHidden", new BaseStatefulMethod.Provider() { // from class: X.0mt2
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1412150mk6<C1467550oBS, RevenueHybridHiddenResultModel>() { // from class: X.0ogO
                            public static final C0T7Y a = new C0T7Y();
                            public static final ReadOnlyProperty<Object, List<String>> b;

                            static {
                                C0Q60 c0q60 = new C0Q60("live_group_container_jsb_support_devices", CollectionsKt__CollectionsJVMKt.listOf("realme"), TypesJVMKt.getJavaType(Reflection.typeOf(List.class, KTypeProjection.Companion.invariant(Reflection.typeOf(String.class)))), false);
                                b = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, C0T7Y.LIZ[0]);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
                            /* JADX WARN: Removed duplicated region for block: B:23:0x00bb  */
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void invoke(java.lang.Object r11, com.bytedance.ies.web.jsbridge2.CallContext r12) {
                                /*
                                    r10 = this;
                                    X.0oBS r11 = (X.C1467550oBS) r11
                                    java.lang.String r0 = "param"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                                    java.lang.String r0 = "context"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                                    android.view.View r0 = r12.getHybridView()
                                    if (r0 == 0) goto Lc2
                                    android.view.View r4 = r0.getRootView()
                                    if (r4 == 0) goto Lc2
                                    java.lang.String r7 = "toLowerCase(...)"
                                    X.0T7Y r2 = X.C1486730ogO.a
                                    r2.getClass()
                                    kotlin.properties.ReadOnlyProperty<java.lang.Object, java.util.List<java.lang.String>> r1 = X.C1486730ogO.b
                                    kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C0T7Y.LIZ
                                    r6 = 0
                                    r0 = r0[r6]
                                    java.lang.Object r0 = r1.getValue(r2, r0)
                                    java.util.List r0 = (java.util.List) r0
                                    r5 = 0
                                    java.util.Iterator r9 = r0.iterator()     // Catch: java.lang.Throwable -> L77
                                L31:
                                    boolean r0 = r9.hasNext()     // Catch: java.lang.Throwable -> L77
                                    if (r0 == 0) goto L83
                                    java.lang.Object r8 = r9.next()     // Catch: java.lang.Throwable -> L77
                                    r3 = r8
                                    java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L77
                                    java.lang.String r1 = android.os.Build.MODEL     // Catch: java.lang.Throwable -> L77
                                    java.lang.String r0 = "MODEL"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L77
                                    java.lang.String r0 = r1.toLowerCase()     // Catch: java.lang.Throwable -> L77
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)     // Catch: java.lang.Throwable -> L77
                                    r2 = 2
                                    boolean r0 = kotlin.text.StringsKt.contains$default(r0, r3, r6, r2, r5)     // Catch: java.lang.Throwable -> L77
                                    if (r0 != 0) goto L67
                                    java.lang.String r1 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> L77
                                    java.lang.String r0 = "MANUFACTURER"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L77
                                    java.lang.String r0 = r1.toLowerCase()     // Catch: java.lang.Throwable -> L77
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)     // Catch: java.lang.Throwable -> L77
                                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r0, r3, r6, r2, r5)     // Catch: java.lang.Throwable -> L77
                                    if (r0 == 0) goto L31
                                L67:
                                    if (r8 == 0) goto L83
                                    com.bytedance.android.live.browser.jsbridge.base.RevenueHybridHiddenResultModel r1 = new com.bytedance.android.live.browser.jsbridge.base.RevenueHybridHiddenResultModel
                                    r1.<init>()
                                    com.bytedance.android.live.browser.jsbridge.base.RevenueHybridHiddenResultModel$Code r0 = com.bytedance.android.live.browser.jsbridge.base.RevenueHybridHiddenResultModel.Code.Failed
                                    r1.LIZ(r0)
                                    r10.finishWithResult(r1)
                                    return
                                L77:
                                    r5 = move-exception
                                    java.lang.String r3 = "java/lang/Throwable"
                                    java.lang.String r2 = "1"
                                    java.lang.String r1 = "c.b.a.li.gi.gro6.com3.js.hyb26"
                                    java.lang.String r0 = "isnot1supdev"
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
                                L83:
                                    java.lang.Boolean r1 = r11.LIZ()
                                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                    if (r0 == 0) goto Lbb
                                    com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r4)
                                    int r1 = X.C1621630sBy.LJJI()
                                    int r0 = X.C1621630sBy.LJIL()
                                    int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r0)
                                    float r1 = (float) r0
                                    r0 = 1073741824(0x40000000, float:2.0)
                                    float r1 = r1 * r0
                                    r4.setTranslationY(r1)
                                    r0 = 1
                                    io.reactivex.Observable r3 = com.bytedance.android.live.core.utils.rxutils.RxUtilKt.getOnGlobalLayoutObservable(r4, r0)
                                    kotlin.jvm.internal.ALambdaS906S0100000_22 r2 = new kotlin.jvm.internal.ALambdaS906S0100000_22
                                    r0 = 227(0xe3, float:3.18E-43)
                                    r2.<init>(r4, r0)
                                    Y.AConsumerS105S0100000_18 r1 = new Y.AConsumerS105S0100000_18
                                    r0 = 0
                                    r1.<init>(r2, r0)
                                    r3.subscribe(r1)
                                    return
                                Lbb:
                                    r0 = 0
                                    r4.setTranslationY(r0)
                                    com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r4)
                                Lc2:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1486730ogO.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
                            }
                        };
                    }
                }));
            }
        }), this.b);
    }

    public C1418160mtn(GroupScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        this.b = new CompositeDisposable();
    }
}
