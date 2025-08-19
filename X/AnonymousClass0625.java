package X;

import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.message.IControlMessageBridge;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0625, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0625 extends MiddlewareRoomWidget implements OnMessageListener, Observer<KVData>, InterfaceC1541305tw {
    public LiveMode a;
    public InterfaceC639450Ovs b;
    public InterfaceC1540405tn c;
    public C15861062u d;
    public Disposable e;
    public IMessageManager f;
    public final String g = "AnchorZoomWidget";

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IMessageManager iMessageManager;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.e;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.e = null;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (iMessageManager = (IMessageManager) dataCenter2.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
        C1572805z1.LJIILL(getComponentContext(), InterfaceC1541305tw.class);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        LiveMode liveMode;
        InterfaceC639450Ovs liveStream;
        IMiddlewareBroadcastService iMiddlewareBroadcastService;
        C062K c062k;
        Float fValueOf;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        C062Z c062z;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
        this.c = interfaceC1540405tnLIZIZ;
        IMessageManager iMessageManager = null;
        if (interfaceC1540405tnLIZIZ != null) {
            liveMode = interfaceC1540405tnLIZIZ.getLiveMode();
        } else {
            liveMode = null;
        }
        this.a = liveMode;
        InterfaceC1540405tn interfaceC1540405tn = this.c;
        if (interfaceC1540405tn != null) {
            liveStream = interfaceC1540405tn.getLiveStream();
        } else {
            liveStream = null;
        }
        this.b = liveStream;
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILJJIL(componentContext, InterfaceC1541305tw.class, this);
        }
        LiveMode liveMode2 = this.a;
        if ((liveMode2 == LiveMode.VIDEO || liveMode2 == LiveMode.MEDIA) && this.b != null) {
            boolean z = true;
            if (C068X.LJ()) {
                ALogger.i(this.g, "is front camera");
            } else {
                C1774606qT.LIZIZ().getClass();
                if (C1774606qT.LIZJ() || ((iMiddlewareBroadcastService = (IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)) != null && iMiddlewareBroadcastService.isPlayingGame())) {
                    ALogger.i(this.g, "cant show zoomguid,other dialog show");
                } else if (LivePluginProperties.BROADCAST_HAS_SHOW_START_ZOOM_GUIDE.LIZ().booleanValue()) {
                    ALogger.i(this.g, "has show zoom guid");
                } else {
                    this.e = ((InterfaceC1419010mvA) Single.timer(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 486), 299));
                }
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            InterfaceC639450Ovs interfaceC639450Ovs = this.b;
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            this.d = new C15861062u(context, interfaceC639450Ovs, dataCenter);
            InterfaceC1554905w8 interfaceC1554905w8LIZ = C1572805z1.LIZ(getComponentContext());
            if (interfaceC1554905w8LIZ != null) {
                interfaceC1554905w8LIZ.nB(C15909064q.LJZL);
            }
            if (C068T.LJIIIZ != 1.0f) {
                z = false;
            }
            if (!z) {
                DataCenter dataCenter2 = this.dataCenter;
                if (dataCenter2 != null) {
                    c062k = (C062K) dataCenter2.get("cmd_anchor_broadcast_start_zoom", (String) new C062K(1.0f));
                    if (c062k != null) {
                        C068X.LJFF(c062k, C068T.LJIIIZ);
                        float f = c062k.LIZJ;
                        InterfaceC639450Ovs interfaceC639450Ovs2 = this.b;
                        if (interfaceC639450Ovs2 != null) {
                            interfaceC639450Ovs2.startZoom(f);
                        }
                    }
                } else {
                    c062k = null;
                }
                String str = this.g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadZoom,value:");
                if (c062k != null) {
                    fValueOf = Float.valueOf(c062k.LIZJ);
                } else {
                    fValueOf = null;
                }
                sb.append(fValueOf);
                ALogger.i(str, StringBuilderCache.release(sb));
                if (c062k != null) {
                    float f2 = c062k.LIZJ;
                    LayerContext componentContext2 = getComponentContext();
                    if (componentContext2 != null && (interfaceC1572905z2LIZ = componentContext2.LIZ()) != null && (c062z = (C062Z) interfaceC1572905z2LIZ.getAbility(C062Z.class)) != null) {
                        c062z.UU0(f2);
                    }
                }
                DataCenter dataCenter3 = this.dataCenter;
                if (dataCenter3 != null) {
                    dataCenter3.lambda$put$1("cmd_anchor_broadcast_start_zoom", c062k);
                }
                C068T.LJIIIZ = 1.0f;
            }
            DataCenter dataCenter4 = this.dataCenter;
            if (dataCenter4 != null) {
                dataCenter4.observe("cmd_anchor_broadcast_start_zoom", this);
            }
            DataCenter dataCenter5 = this.dataCenter;
            if (dataCenter5 != null) {
                dataCenter5.observe("cmd_anchor_broadcast_revese_camera", this);
            }
        }
        if (this.f == null) {
            DataCenter dataCenter6 = this.dataCenter;
            if (dataCenter6 != null) {
                iMessageManager = (IMessageManager) dataCenter6.get("data_message_manager", (String) null);
            }
            this.f = iMessageManager;
        }
        IMessageManager iMessageManager2 = this.f;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.CONTROL.getWsMethod(), this);
        }
    }

    @Override // X.InterfaceC1541305tw
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C15861062u c15861062u = this.d;
        if (c15861062u != null) {
            c15861062u.onTouchEvent(event);
            C15861062u c15861062u2 = this.d;
            if (c15861062u2 != null && c15861062u2.isInProgress()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        DataCenter dataCenter;
        Float fValueOf;
        if ((iMessage instanceof IControlMessageBridge) && 2 == ((IControlMessageBridge) iMessage).getAction()) {
            LiveMode liveMode = this.a;
            if ((liveMode == LiveMode.VIDEO || liveMode == LiveMode.MEDIA) && this.b != null && (dataCenter = this.dataCenter) != null) {
                C062K c062k = (C062K) dataCenter.get("cmd_anchor_broadcast_start_zoom", (String) new C062K(1.0f));
                if (c062k != null) {
                    fValueOf = Float.valueOf(c062k.LIZJ);
                } else {
                    fValueOf = null;
                }
                if (!Intrinsics.areEqual(fValueOf, 1.0f)) {
                    if (fValueOf != null) {
                        float fFloatValue = fValueOf.floatValue();
                        InterfaceC639450Ovs interfaceC639450Ovs = this.b;
                        if (interfaceC639450Ovs != null) {
                            interfaceC639450Ovs.startZoom(fFloatValue);
                        }
                    }
                    String str = this.g;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("recoverZoom,value:");
                    sb.append(fValueOf);
                    ALogger.i(str, StringBuilderCache.release(sb));
                }
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C062K c062k;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        C062Z c062z;
        C062K c062k2;
        InterfaceC1572905z2 interfaceC1572905z2LIZ2;
        C062Z c062z2;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -1504465517) {
                if (iHashCode == 1112322285 && key.equals("cmd_anchor_broadcast_revese_camera")) {
                    LayerContext componentContext = getComponentContext();
                    if (componentContext != null && (interfaceC1572905z2LIZ2 = componentContext.LIZ()) != null && (c062z2 = (C062Z) interfaceC1572905z2LIZ2.getAbility(C062Z.class)) != null) {
                        c062z2.Jb();
                    }
                    DataCenter dataCenter = this.dataCenter;
                    if (dataCenter != null && (c062k2 = (C062K) dataCenter.get("cmd_anchor_broadcast_start_zoom", (String) new C062K(1.0f))) != null) {
                        c062k2.LIZIZ = 1.0f;
                        c062k2.LIZ = 1.0f;
                        c062k2.LIZJ = 1.0f;
                        return;
                    }
                    return;
                }
                return;
            }
            if (!key.equals("cmd_anchor_broadcast_start_zoom") || this.b == null || (c062k = (C062K) kVData.getData()) == null) {
                return;
            }
            InterfaceC639450Ovs interfaceC639450Ovs = this.b;
            if (interfaceC639450Ovs != null) {
                interfaceC639450Ovs.startZoom(c062k.LIZJ);
            }
            String str = this.g;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update zoom,value:");
            sb.append(c062k.LIZJ);
            ALogger.i(str, StringBuilderCache.release(sb));
            LayerContext componentContext2 = getComponentContext();
            if (componentContext2 == null || (interfaceC1572905z2LIZ = componentContext2.LIZ()) == null || (c062z = (C062Z) interfaceC1572905z2LIZ.getAbility(C062Z.class)) == null) {
                return;
            }
            c062z.wZ(c062k.LIZJ);
        }
    }
}
