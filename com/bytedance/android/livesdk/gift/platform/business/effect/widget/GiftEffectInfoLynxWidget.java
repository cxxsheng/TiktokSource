package com.bytedance.android.livesdk.gift.platform.business.effect.widget;

import X.C07VH;
import X.C0QFE;
import X.C1478970oTs;
import X.C1486800ogV;
import X.C1650630swk;
import X.C17AI;
import X.C17MF;
import X.C17MG;
import X.C17MI;
import X.C17NE;
import X.C21210517si;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GiftEffectInfoDraggableView;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GiftEffectInfoFullScreenView;
import com.bytedance.android.livesdk.gift.platform.business.effect.service.IGiftEffectInfoListener;
import com.bytedance.android.livesdk.gift.platform.business.effect.widget.GiftEffectInfoLynxWidget;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class GiftEffectInfoLynxWidget extends LiveRecyclableWidget {
    public C17MI c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 74));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 73));
    public final C17MG d = new IGiftEffectInfoListener() { // from class: X.17MG
        @Override // com.bytedance.android.livesdk.gift.platform.business.effect.service.IGiftEffectInfoListener
        public final void LIZ(int i, String str, String str2) {
            this.LIZ.reset();
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.effect.service.IGiftEffectInfoListener
        public final void LIZIZ(int i, boolean z, float f, String schema, boolean z2, String str, String str2) {
            FrameLayout.LayoutParams layoutParams;
            Intrinsics.checkNotNullParameter(schema, "schema");
            if (i != 0) {
                if (i == 1) {
                    GiftEffectInfoLynxWidget giftEffectInfoLynxWidget = this.LIZ;
                    giftEffectInfoLynxWidget.reset();
                    giftEffectInfoLynxWidget.Jg().setVisibility(8);
                    int iLIZJ = C1621630sBy.LIZJ(f);
                    if (f >= 0.0f) {
                        ViewGroup.LayoutParams layoutParams2 = giftEffectInfoLynxWidget.Ig().getLayoutParams();
                        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                            layoutParams.topMargin = iLIZJ;
                        }
                    }
                    giftEffectInfoLynxWidget.Ig().setTopMarginPx(iLIZJ);
                    giftEffectInfoLynxWidget.Ig().setDraggable(z);
                    giftEffectInfoLynxWidget.Ig().setVisibility(0);
                    giftEffectInfoLynxWidget.Kg(giftEffectInfoLynxWidget.Ig(), schema);
                    return;
                }
                return;
            }
            GiftEffectInfoLynxWidget giftEffectInfoLynxWidget2 = this.LIZ;
            giftEffectInfoLynxWidget2.reset();
            giftEffectInfoLynxWidget2.Jg().setTouchable(z2);
            giftEffectInfoLynxWidget2.Jg().setVisibility(0);
            giftEffectInfoLynxWidget2.Ig().setVisibility(8);
            giftEffectInfoLynxWidget2.Kg(giftEffectInfoLynxWidget2.Jg(), schema);
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3c28;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final GiftEffectInfoDraggableView Ig() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (GiftEffectInfoDraggableView) value;
    }

    public final GiftEffectInfoFullScreenView Jg() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (GiftEffectInfoFullScreenView) value;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C07VH c07vh;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            c07vh = (C07VH) ScopeManager.LJFF(giftScopeLIZIZ, C17MF.class);
        } else {
            c07vh = null;
        }
        C17MF c17mf = (C17MF) c07vh;
        if (c17mf != null) {
            C17MG listener = this.d;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) c17mf.c).remove(listener);
        }
    }

    public final void reset() {
        C17MI c17mi = this.c;
        if (c17mi != null) {
            c17mi.dispose();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(Ig());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(Jg());
            this.c = null;
        }
        GiftEffectInfoDraggableView giftEffectInfoDraggableViewIg = Ig();
        giftEffectInfoDraggableViewIg.getClass();
        C21210517si.LJ(giftEffectInfoDraggableViewIg, new C1478970oTs(0.0f, giftEffectInfoDraggableViewIg.b));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C07VH c07vh;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            c07vh = (C07VH) ScopeManager.LJFF(giftScopeLIZIZ, C17MF.class);
        } else {
            c07vh = null;
        }
        C17MF c17mf = (C17MF) c07vh;
        if (c17mf != null) {
            C17MG listener = this.d;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) c17mf.c).add(listener);
        }
    }

    public final void Kg(ViewGroup viewGroup, String str) {
        C17MI c17miBD;
        ReadOnlyProperty readOnlyProperty = C0QFE.LIZIZ;
        KProperty<?>[] kPropertyArr = C0QFE.LIZ;
        if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[0])).booleanValue()) {
            C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            c17miBD = c17ai.IC0(context, Uri.parse(str), null);
        } else {
            C17AI c17ai2 = (C17AI) C1486800ogV.LIZ(C17AI.class);
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            c17miBD = c17ai2.bD(context2, Uri.parse(str), null);
        }
        this.c = c17miBD;
        if (c17miBD != null) {
            if (((Boolean) C0QFE.LIZJ.getValue(null, kPropertyArr[1])).booleanValue()) {
                try {
                    c17miBD.yB0();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.w.GiftEffectInfoLynxWidget", "tryLoadSoLib", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("GiftEffectInfoLynxWidget", "registerKryptonServices error " + e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (viewGroup != null) {
                viewGroup.addView(c17miBD.Md());
            }
            C17NE<?> c17neM8 = c17miBD.m8();
            if (c17neM8 != null) {
                c17neM8.load();
            }
        }
    }
}
