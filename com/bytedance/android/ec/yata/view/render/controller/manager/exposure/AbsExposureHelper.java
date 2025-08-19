package com.bytedance.android.ec.yata.view.render.controller.manager.exposure;

import X.C1829990xc2;
import X.C1830000xc3;
import X.C363660E7l;
import X.InterfaceC1830030xc6;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.init.YataSDK;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS75S2100000_35;

/* loaded from: classes31.dex */
public abstract class AbsExposureHelper {
    public boolean LIZ;
    public int LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public Boolean LJI;
    public final List<String> LJII = new ArrayList();
    public final String LJIIIIZZ;
    public final YaTaInstance LJIIIZ;
    public final View LJIIJ;
    public final InterfaceC1830030xc6 LJIIJJI;

    public abstract Map<String, View> LIZIZ(String str, Function1<? super C363660E7l, Unit> function1);

    public final void LIZJ(Function0<String> function0) {
        YaTaLog.INSTANCE.d("AbsExposureHelper", new ALambdaS560S0200000_35(this, function0, 12));
    }

    public final void LIZ(YataStoreData yataStoreData, final String str) {
        if (!this.LIZ) {
            LIZJ(new ALambdaS105S1000000_7(str, 44));
            return;
        }
        final Map<String, View> mapLIZIZ = LIZIZ(str, new ALambdaS509S0200000_36(this, yataStoreData, 0));
        YataSDK.INSTANCE.getClass();
        if (YataSDK.LIZIZ()) {
            final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LJII);
            LIZJ(new Function0<String>() { // from class: com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper$checkExposure$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("当前可见View=");
                    sb.append(mapLIZIZ.keySet());
                    sb.append("\n之前可见View=");
                    sb.append(mutableList);
                    return StringBuilderCache.release(sb);
                }
            });
        }
        for (Map.Entry<String, View> entry : mapLIZIZ.entrySet()) {
            String key = entry.getKey();
            View value = entry.getValue();
            if (!((ArrayList) this.LJII).contains(key)) {
                LIZJ(new ALambdaS75S2100000_35(key, this, str, 1));
                this.LJIIJJI.LIZJ(value, key);
            }
        }
        Iterator it = ((ArrayList) this.LJII).iterator();
        while (it.hasNext()) {
            final String str2 = (String) it.next();
            if (!mapLIZIZ.containsKey(str2)) {
                LIZJ(new Function0<String>() { // from class: com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper$checkExposure$$inlined$forEach$lambda$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("actionName=");
                        sb.append(str);
                        sb.append(" 节点");
                        sb.append(str2);
                        sb.append("被隐藏");
                        return StringBuilderCache.release(sb);
                    }
                });
                this.LJIIJJI.LIZIZ(str2);
            }
        }
        ((ArrayList) this.LJII).clear();
        ((ArrayList) this.LJII).addAll(mapLIZIZ.keySet());
    }

    public AbsExposureHelper(String str, YaTaInstance yaTaInstance, C1830000xc3 c1830000xc3, View view, C1829990xc2 c1829990xc2) {
        this.LJIIIIZZ = str;
        this.LJIIIZ = yaTaInstance;
        this.LJIIJ = view;
        this.LJIIJJI = c1829990xc2;
        if (c1830000xc3.LIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(view.getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper.1
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    AbsExposureHelper.this.LIZJ(AFLambdaS334S0000000_36.get$arr$(5));
                    AbsExposureHelper.this.LIZ(null, "addOnScrollChangedListener");
                }
            });
        }
        if (c1830000xc3.LIZIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper.2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    AbsExposureHelper.this.LIZJ(AFLambdaS334S0000000_36.get$arr$(6));
                    AbsExposureHelper.this.LIZ(null, "addOnGlobalLayoutListener-Layout");
                }
            });
        } else if (c1830000xc3.LIZJ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper.3
                /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onGlobalLayout() {
                    /*
                        r4 = this;
                        com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper r1 = com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper.this
                        r0 = 7
                        kotlin.jvm.internal.AFLambdaS334S0000000_36 r0 = kotlin.jvm.internal.AFLambdaS334S0000000_36.get$arr$(r0)
                        kotlin.jvm.internal.AFLambdaS334S0000000_36 r0 = (kotlin.jvm.internal.AFLambdaS334S0000000_36) r0
                        r1.LIZJ(r0)
                        com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper r0 = com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper.this
                        android.view.View r0 = r0.LJIIJ
                        boolean r3 = r0.isShown()
                        com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper r0 = com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper.this
                        java.lang.Boolean r1 = r0.LJI
                        java.lang.Boolean r0 = java.lang.Boolean.TRUE
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        r0 = r0 ^ 1
                        if (r0 == 0) goto L35
                        if (r3 == 0) goto L37
                        com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper r2 = com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper.this
                        r1 = 0
                        java.lang.String r0 = "addOnGlobalLayoutListener-IsShown"
                        r2.LIZ(r1, r0)
                    L2c:
                        com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper r1 = com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper.this
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
                        r1.LJI = r0
                        return
                    L35:
                        if (r3 != 0) goto L2c
                    L37:
                        com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper r0 = com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper.this
                        java.util.List<java.lang.String> r0 = r0.LJII
                        java.util.ArrayList r0 = (java.util.ArrayList) r0
                        r0.clear()
                        goto L2c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper.AnonymousClass3.onGlobalLayout():void");
                }
            });
        }
        if (c1830000xc3.LIZLLL) {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper.4
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view2) {
                    AbsExposureHelper.this.LIZJ(AFLambdaS334S0000000_36.get$arr$(8));
                    AbsExposureHelper.this.LIZ(null, "onViewAttachedToWindow");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view2) {
                    AbsExposureHelper.this.LIZJ(AFLambdaS334S0000000_36.get$arr$(9));
                    ((ArrayList) AbsExposureHelper.this.LJII).clear();
                }
            });
        }
    }
}
