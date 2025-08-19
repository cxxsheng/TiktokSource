package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.config.LiveRightCardOptType;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.sequences.Sequence;
import t.TimonTransmit;

/* renamed from: X.0sHC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1624870sHC extends MiddlewareRoomRecyclableWidget implements InterfaceC1939807c1 {
    public InterfaceC1721506hu attachedWidget;
    public final HashMap<InterfaceC1721506hu, AbstractC1625090sHY> cards = new HashMap<>();

    public boolean controlCardVisible() {
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InterfaceC1721506hu getAttachedWidget() {
        return this.attachedWidget;
    }

    public final HashMap<InterfaceC1721506hu, AbstractC1625090sHY> getCards() {
        return this.cards;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        InterfaceC1721506hu interfaceC1721506hu = this.attachedWidget;
        if (interfaceC1721506hu == null) {
            return;
        }
        internalDetachWidget(interfaceC1721506hu);
        InterfaceC1721506hu interfaceC1721506hu2 = this.attachedWidget;
        if (interfaceC1721506hu2 != null) {
            interfaceC1721506hu2.onUnload();
        }
        this.attachedWidget = null;
    }

    public final Rect getContainerRect() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            return new Rect(MathKt__MathJVMKt.roundToInt(viewGroup.getX()), MathKt__MathJVMKt.roundToInt(viewGroup.getY()), viewGroup.getWidth(), viewGroup.getHeight());
        }
        return new Rect(0, 0, 0, 0);
    }

    public final void setAttachedWidget(InterfaceC1721506hu interfaceC1721506hu) {
        this.attachedWidget = interfaceC1721506hu;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        InterfaceC1721506hu interfaceC1721506hu = this.attachedWidget;
        if (interfaceC1721506hu != null) {
            interfaceC1721506hu.onLoad();
        }
    }

    @Override // X.InterfaceC1939807c1
    public void detachWidget(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        internalDetachWidget(widget);
    }

    private final List<View> getAllChildren(View view) {
        ViewGroup viewGroup;
        Sequence<View> sequenceLJII;
        ArrayList arrayList = new ArrayList();
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && (sequenceLJII = UtilityKotlinExtentionsKt.LJII(viewGroup)) != null) {
            for (View view2 : sequenceLJII) {
                arrayList.add(view2);
                arrayList.addAll(getAllChildren(view2));
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1939807c1
    public void attachWidget(InterfaceC1721506hu widget) {
        InterfaceC1721506hu interfaceC1721506hu;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (!isAlive()) {
            return;
        }
        InterfaceC1721506hu interfaceC1721506hu2 = this.attachedWidget;
        if (interfaceC1721506hu2 != null) {
            internalDetachWidget(interfaceC1721506hu2);
        }
        this.attachedWidget = widget;
        if (isInitialized() && (interfaceC1721506hu = this.attachedWidget) != null) {
            interfaceC1721506hu.onLoad();
        }
    }

    private final void internalDetachWidget(InterfaceC1721506hu interfaceC1721506hu) {
        InterfaceC1623900sFd interfaceC1623900sFdCardMonitor;
        Object second;
        if (isAlive() && Intrinsics.areEqual(interfaceC1721506hu, this.attachedWidget)) {
            interfaceC1721506hu.onViewWillDetach();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.containerView);
            InterfaceC1721506hu interfaceC1721506hu2 = this.attachedWidget;
            if (interfaceC1721506hu2 != null) {
                interfaceC1721506hu2.onUnload();
            }
            this.attachedWidget = null;
            interfaceC1721506hu.onViewDetached();
            AbstractC1625090sHY abstractC1625090sHY = this.cards.get(interfaceC1721506hu);
            if (abstractC1625090sHY != null) {
                IMsgWindowService iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
                if (iMsgWindowService != null && (interfaceC1623900sFdCardMonitor = iMsgWindowService.cardMonitor()) != null) {
                    CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                    cardAlogParamsBuilder.LIZJ("RightCardPlaceHolder internalDetachWidget");
                    Pair pair = TuplesKt.to("cardId", abstractC1625090sHY.b);
                    if (pair != null && (second = pair.getSecond()) != null) {
                        cardAlogParamsBuilder.LIZ(second, (String) pair.getFirst());
                    }
                    interfaceC1623900sFdCardMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
                }
                abstractC1625090sHY.dismiss();
            }
        }
    }

    @Override // X.InterfaceC1939807c1
    public void requestDismiss(InterfaceC1721506hu widget) {
        InterfaceC1623900sFd interfaceC1623900sFdCardMonitor;
        Object second;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (isAlive() && Intrinsics.areEqual(widget, this.attachedWidget)) {
            Integer value = C0ZMG.LIZ.getValue();
            int value2 = LiveRightCardOptType.ONLINE.getValue();
            if (value == null || value.intValue() != value2) {
                ViewGroup containerView = this.containerView;
                Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
                for (View view : getAllChildren(containerView)) {
                    if (view != null) {
                        view.clearAnimation();
                    }
                }
            }
            widget.onViewWillDetach();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.containerView);
            widget.onViewDetached();
            AbstractC1625090sHY abstractC1625090sHY = this.cards.get(widget);
            if (abstractC1625090sHY != null) {
                IMsgWindowService iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
                if (iMsgWindowService != null && (interfaceC1623900sFdCardMonitor = iMsgWindowService.cardMonitor()) != null) {
                    CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                    cardAlogParamsBuilder.LIZJ("RightCardPlaceHolder requestDismiss");
                    Pair pair = TuplesKt.to("cardId", abstractC1625090sHY.b);
                    if (pair != null && (second = pair.getSecond()) != null) {
                        cardAlogParamsBuilder.LIZ(second, (String) pair.getFirst());
                    }
                    interfaceC1623900sFdCardMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
                }
                abstractC1625090sHY.dismiss();
            }
        }
    }

    @Override // X.InterfaceC1939807c1
    public void requestShow(final InterfaceC1721506hu widget) {
        ViewGroup viewGroup;
        InterfaceC1623900sFd interfaceC1623900sFdCardMonitor;
        Object second;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (isAlive() && Intrinsics.areEqual(widget, this.attachedWidget)) {
            widget.onViewWillAttach(getContainerRect());
            this.attachedWidget = widget;
            this.containerView.addView(widget.getView());
            TimonTransmit.android_view_View_post(this.containerView, new Runnable() { // from class: X.0sHD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    widget.onViewAttached(this.getContainerRect());
                }
            });
            if (!controlCardVisible()) {
                ViewGroup viewGroup3 = this.containerView;
                if ((viewGroup3 == null || viewGroup3.getVisibility() != 0) && (viewGroup2 = this.containerView) != null) {
                    viewGroup2.setVisibility(0);
                }
            } else if (C1624900sHF.LIZ.getValue().booleanValue()) {
                AbstractC1625090sHY abstractC1625090sHY = this.cards.get(widget);
                if (abstractC1625090sHY != null && !abstractC1625090sHY.isShowing() && (viewGroup = this.containerView) != null) {
                    UtilityKotlinExtentionsKt.LJIJI(viewGroup);
                }
            } else {
                ViewGroup viewGroup4 = this.containerView;
                if (viewGroup4 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(viewGroup4);
                }
            }
            AbstractC1625090sHY abstractC1625090sHY2 = this.cards.get(widget);
            if (abstractC1625090sHY2 != null) {
                IMsgWindowService iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
                if (iMsgWindowService != null && (interfaceC1623900sFdCardMonitor = iMsgWindowService.cardMonitor()) != null) {
                    CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                    cardAlogParamsBuilder.LIZJ("RightCardPlaceHolder requestShow");
                    Pair pair = TuplesKt.to("cardId", abstractC1625090sHY2.b);
                    if (pair != null && (second = pair.getSecond()) != null) {
                        cardAlogParamsBuilder.LIZ(second, (String) pair.getFirst());
                    }
                    interfaceC1623900sFdCardMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
                }
                abstractC1625090sHY2.show();
            }
        }
    }
}
