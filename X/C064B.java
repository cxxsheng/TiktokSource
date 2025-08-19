package X;

import Y.ATListenerS614S0100000_3;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.gesture.EffectGestureDetectorV2;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.focus.IFocusContext;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.064B, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C064B extends AbstractC1621006Gf<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8> {
    @Override // X.InterfaceC1621406Gj
    public final Class<? extends Widget> LJII() {
        return null;
    }

    @Override // X.C06A3
    public final /* synthetic */ void LJIILIIL() {
    }

    @Override // X.InterfaceC1621406Gj
    public final void LJIILJJIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
    }

    @Override // X.AbstractC1621006Gf
    public final C06A3 LJJ() {
        return this;
    }

    @Override // X.AbstractC1621006Gf
    public final InterfaceC15944065z LJJI() {
        return this;
    }

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return true;
    }

    @Override // X.InterfaceC1621406Gj
    public final boolean LJIIIIZZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return false;
    }

    @Override // X.InterfaceC15944065z
    public final ElementType LJIIJJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15909064q.LJLIIIL;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext);
        if (interfaceC1540405tnLIZIZ != null) {
            if (interfaceC1540405tnLIZIZ.LP0()) {
                return new GestureWidget() { // from class: X.061N
                    public EffectGestureDetectorV2 A;
                    public C15865062y B;
                    public C15864062x C;
                    public InterfaceC1540405tn y;
                    public View.OnTouchListener z = new ATListenerS614S0100000_3(this, 8);

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
                    public final void Th() {
                        this.z = null;
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
                    public final void onDestroy() {
                        super.onDestroy();
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
                    public final View.OnTouchListener wh() {
                        return this.z;
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
                    public final boolean Dh() {
                        return !DataCenterExtensionsKt.isBroadcastMedia(this.dataCenter);
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
                    public final void onCreate() {
                        super.onCreate();
                        this.y = C1572805z1.LIZIZ(getComponentContext());
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
                    public final void onWidgetLoaded() {
                        Ch();
                        this.A = new EffectGestureDetectorV2(getContext(), LiveEffectContextFactoryDelegate$Type.DEFAULT);
                        this.B = new C15865062y();
                        this.C = new C15864062x(this.dataCenter);
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
                    public final void Sh(String str) {
                        C061U c061uLIZ;
                        InterfaceC1540405tn interfaceC1540405tn = this.a;
                        if (interfaceC1540405tn != null && (c061uLIZ = C1539905ti.LIZ(interfaceC1540405tn)) != null) {
                            c061uLIZ.reportLiveEndMonitor("back_press_to_finish_live", 0, "");
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:18:0x0028  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean Yh(float r6) {
                        /*
                            r5 = this;
                            X.05tn r0 = r5.y
                            r4 = 0
                            if (r0 == 0) goto L28
                            java.lang.Object r3 = r0.ci0()
                            boolean r0 = r3 instanceof X.C061O
                            if (r0 == 0) goto L28
                            X.061O r3 = (X.C061O) r3
                        Lf:
                            X.05tn r0 = r5.y
                            if (r0 == 0) goto L17
                            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r4 = r0.getLiveMode()
                        L17:
                            r2 = 1
                            r1 = 0
                            if (r4 == 0) goto L2d
                            boolean r0 = r4.isUsingCamera
                            if (r0 != r2) goto L2d
                            if (r3 == 0) goto L2d
                            boolean r0 = X.C1797806uD.LIZ()
                            if (r0 == 0) goto L2a
                            return r1
                        L28:
                            r3 = r4
                            goto Lf
                        L2a:
                            r3.LIZ(r6)
                        L2d:
                            return r2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C061N.Yh(float):boolean");
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
                    public final boolean Ah(MotionEvent event) {
                        AnonymousClass0630 anonymousClass0630;
                        Element<?> elementAd0;
                        Intrinsics.checkNotNullParameter(event, "event");
                        InterfaceC1554905w8 interfaceC1554905w8 = this.c;
                        if (interfaceC1554905w8 != null && (elementAd0 = interfaceC1554905w8.Ad0(MiddlewareBaseLayerContext.MiddlewareElements.LIZ.getAnchorStatusPanel())) != null) {
                            anonymousClass0630 = (AnonymousClass0630) elementAd0.LJFF(AnonymousClass0630.class);
                        } else {
                            anonymousClass0630 = null;
                        }
                        if (anonymousClass0630 != null) {
                            if (this.B != null && C1797806uD.LIZ() && !C1797806uD.LIZIZ()) {
                                C15865062y c15865062y = this.B;
                                if (c15865062y != null) {
                                    c15865062y.LIZ(event, anonymousClass0630);
                                }
                                return true;
                            }
                            if (this.C != null && C1797806uD.LIZ() && C1797806uD.LIZIZ()) {
                                C15864062x c15864062x = this.C;
                                if (c15864062x != null) {
                                    c15864062x.LIZ(event, anonymousClass0630);
                                }
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
                    public final boolean Eh(MotionEvent event) {
                        C061U c061uLIZ;
                        Intrinsics.checkNotNullParameter(event, "event");
                        EffectGestureDetectorV2 effectGestureDetectorV2 = this.A;
                        if (effectGestureDetectorV2 == null || !effectGestureDetectorV2.LIZIZ()) {
                            return false;
                        }
                        InterfaceC1540405tn interfaceC1540405tn = this.a;
                        if (interfaceC1540405tn != null && (c061uLIZ = C1539905ti.LIZ(interfaceC1540405tn)) != null && c061uLIZ.TF() != null) {
                            ViewGroup viewGroupTF = c061uLIZ.TF();
                            Intrinsics.checkNotNullExpressionValue(viewGroupTF, "getPreviewViewContainer(...)");
                            EffectGestureDetectorV2 effectGestureDetectorV22 = this.A;
                            if (effectGestureDetectorV22 != null) {
                                effectGestureDetectorV22.LIZ(viewGroupTF.getWidth(), viewGroupTF.getHeight(), viewGroupTF.getTop(), viewGroupTF.getLeft());
                            }
                        }
                        EffectGestureDetectorV2 effectGestureDetectorV23 = this.A;
                        if (effectGestureDetectorV23 != null) {
                            effectGestureDetectorV23.onTouchEvent(event);
                        }
                        return true;
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
                    public final void th(float f, float f2) {
                        Yh(-f);
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
                    public final boolean Qh(MotionEvent e, boolean z) {
                        IFocusContext value;
                        Intrinsics.checkNotNullParameter(e, "e");
                        RoomContext roomContextZh = zh();
                        if (roomContextZh != null && (value = roomContextZh.go1().getValue()) != null && z) {
                            return value.fe(e);
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget, X.InterfaceC1560405x1
                    public final void lh(boolean z, boolean z2) {
                        InterfaceC1572905z2 interfaceC1572905z2LIZ;
                        InterfaceC1558705wk interfaceC1558705wk;
                        LayerContext componentContext = getComponentContext();
                        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null && (interfaceC1558705wk = (InterfaceC1558705wk) interfaceC1572905z2LIZ.getAbility(InterfaceC1558705wk.class)) != null) {
                            interfaceC1558705wk.lh(z, z2);
                        }
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
                    public final boolean Oh(MotionEvent e1, MotionEvent e2, float f, float f2) {
                        InterfaceC1702406ep<IFocusContext> interfaceC1702406epGo1;
                        IFocusContext value;
                        Intrinsics.checkNotNullParameter(e1, "e1");
                        Intrinsics.checkNotNullParameter(e2, "e2");
                        RoomContext roomContextZh = zh();
                        if (roomContextZh != null && (interfaceC1702406epGo1 = roomContextZh.go1()) != null && (value = interfaceC1702406epGo1.getValue()) != null && Math.abs(f) < Math.abs(f2)) {
                            return value.onScroll(e1, e2, f, f2);
                        }
                        super.Oh(e1, e2, f, f2);
                        return true;
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
                    public final boolean Nh(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                        LiveMode liveMode;
                        if (motionEvent != null && motionEvent2 != null) {
                            InterfaceC1540405tn interfaceC1540405tn = this.y;
                            if (interfaceC1540405tn != null) {
                                liveMode = interfaceC1540405tn.getLiveMode();
                            } else {
                                liveMode = null;
                            }
                            boolean z = true;
                            if (liveMode != null && liveMode.isStreamingBackground) {
                                return false;
                            }
                            float x = motionEvent2.getX() - motionEvent.getX();
                            double y = motionEvent2.getY() - motionEvent.getY();
                            if (Math.abs(x) < Math.abs(y) || Math.abs(f) < 100) {
                                z = false;
                            }
                            if (Math.abs(y) >= 100) {
                                Math.abs(f2);
                            }
                            if (z) {
                                List<String> list = LiveEffectContext.LJII;
                                if (C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLZL(C1431860nFt.LIZ) > 0) {
                                    ToastUtil.centerToast(R.string.__res_0x7f1195db);
                                    return false;
                                }
                                return Yh(x);
                            }
                        }
                        return false;
                    }
                };
            }
            if (interfaceC1540405tnLIZIZ.isAudienceLandscape()) {
                return new C1575805zV();
            }
            if (interfaceC1540405tnLIZIZ.isAudiencePortrait()) {
                return new C1575705zU();
            }
        }
        return new C1575705zU();
    }
}
