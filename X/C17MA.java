package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GiftEffectInfoDraggableView;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GiftEffectInfoFullScreenView;
import com.bytedance.android.livesdk.gift.platform.business.effect.service.IGiftEffectInfoListener;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17MA, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C17MA extends LiveRecyclableWidget {
    public final IGiftEffectInfoListener.ViewIdentifier a = IGiftEffectInfoListener.ViewIdentifier.Operation;
    public final Map<String, C17MI> b = new LinkedHashMap();
    public final Map<String, GiftEffectInfoFullScreenView> c = new LinkedHashMap();
    public final Map<String, GiftEffectInfoDraggableView> d = new LinkedHashMap();
    public final C17MB e = new IGiftEffectInfoListener() { // from class: X.17MB
        @Override // com.bytedance.android.livesdk.gift.platform.business.effect.service.IGiftEffectInfoListener
        public final void LIZ(int i, String str, String str2) {
            if (str2 == null) {
                str2 = IGiftEffectInfoListener.ViewIdentifier.Operation.getValue();
            }
            if (!Intrinsics.areEqual(str2, this.LIZ.Ig().getValue())) {
                return;
            }
            C17MA c17ma = this.LIZ;
            if (str == null) {
                str = "default";
            }
            if (i != 0) {
                if (i != 1) {
                    c17ma.getClass();
                    return;
                } else {
                    if (((LinkedHashMap) c17ma.d).get(str) == null) {
                        return;
                    }
                    c17ma.Kg(str);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c17ma.containerView, c17ma.d.remove(str));
                    return;
                }
            }
            if (((LinkedHashMap) c17ma.c).get(str) == null) {
                return;
            }
            c17ma.Kg(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c17ma.containerView, c17ma.c.remove(str));
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.effect.service.IGiftEffectInfoListener
        public final void LIZIZ(int i, boolean z, float f, String schema, boolean z2, String str, String str2) {
            Intrinsics.checkNotNullParameter(schema, "schema");
            if (str2 == null) {
                str2 = IGiftEffectInfoListener.ViewIdentifier.Operation.getValue();
            }
            if (!Intrinsics.areEqual(str2, this.LIZ.Ig().getValue())) {
                return;
            }
            if (i != 0) {
                if (i == 1) {
                    C17MA c17ma = this.LIZ;
                    if (str == null) {
                        str = "default";
                    }
                    if (((LinkedHashMap) c17ma.d).get(str) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c17ma.containerView, (View) ((LinkedHashMap) c17ma.d).get(str));
                    }
                    Context context = c17ma.containerView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    GiftEffectInfoDraggableView giftEffectInfoDraggableView = new GiftEffectInfoDraggableView(context, null, 6);
                    ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                    int iLIZJ = C1621630sBy.LIZJ(f);
                    if (f >= 0.0f) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iLIZJ;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(giftEffectInfoDraggableView, layoutParams);
                    giftEffectInfoDraggableView.setDraggable(z);
                    giftEffectInfoDraggableView.setTopMarginPx(iLIZJ);
                    c17ma.d.put(str, giftEffectInfoDraggableView);
                    c17ma.containerView.addView(giftEffectInfoDraggableView);
                    c17ma.Jg(giftEffectInfoDraggableView, schema, str);
                    return;
                }
                return;
            }
            C17MA c17ma2 = this.LIZ;
            if (str == null) {
                str = "default";
            }
            if (((LinkedHashMap) c17ma2.c).get(str) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c17ma2.containerView, (View) ((LinkedHashMap) c17ma2.c).get(str));
            }
            Context context2 = c17ma2.containerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            GiftEffectInfoFullScreenView giftEffectInfoFullScreenView = new GiftEffectInfoFullScreenView(context2, null, 6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(giftEffectInfoFullScreenView, new ConstraintLayout.LayoutParams(-1, -1));
            giftEffectInfoFullScreenView.setTouchable(z2);
            c17ma2.c.put(str, giftEffectInfoFullScreenView);
            c17ma2.containerView.addView(giftEffectInfoFullScreenView);
            c17ma2.Jg(giftEffectInfoFullScreenView, schema, str);
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3c28;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public IGiftEffectInfoListener.ViewIdentifier Ig() {
        return this.a;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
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
            C17MB listener = this.e;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) c17mf.c).remove(listener);
        }
        Iterator it = ((LinkedHashMap) this.b).entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC1641950sik interfaceC1641950sik = (InterfaceC1641950sik) ((Map.Entry) it.next()).getValue();
            if (interfaceC1641950sik != null) {
                interfaceC1641950sik.dispose();
            }
        }
        ((LinkedHashMap) this.b).clear();
        ((LinkedHashMap) this.c).clear();
        ((LinkedHashMap) this.d).clear();
    }

    public final void Kg(String str) {
        InterfaceC1641950sik interfaceC1641950sik = (InterfaceC1641950sik) ((LinkedHashMap) this.b).get(str);
        if (interfaceC1641950sik != null) {
            interfaceC1641950sik.dispose();
        }
        this.b.remove(str);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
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
            C17MB listener = this.e;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) c17mf.c).add(listener);
        }
    }

    public final void Jg(ViewGroup viewGroup, String str, String str2) {
        C17MI c17miBD;
        if (((LinkedHashMap) this.b).get(str2) != null) {
            Kg(str2);
        }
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
        if (c17miBD != null) {
            if (((Boolean) C0QFE.LIZJ.getValue(null, kPropertyArr[1])).booleanValue()) {
                try {
                    c17miBD.yB0();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.w.BaseGiftEffectLynxWidget", "tryLoadSoLib", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("BaseGiftEffectLynxWidget", "registerKryptonServices error " + e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            viewGroup.addView(c17miBD.Md());
            C17NE<?> c17neM8 = c17miBD.m8();
            if (c17neM8 != null) {
                c17neM8.load();
            }
            this.b.put(str2, c17miBD);
        }
    }
}
