package X;

import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.revlink.impl.control.LinkRevControlWidget;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.framework.LoadState;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.MiddlewareChatChannelUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS10S0401000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0614, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0614 extends MiddlewareRoomWidget implements InterfaceC1558405wh {
    public AnonymousClass0610 a;
    public boolean b;
    public InterfaceC1936107bQ c;
    public final boolean d = true;
    public AnonymousClass0619 e;
    public AnonymousClass0615 f;
    public AnonymousClass0617 g;
    public Disposable h;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1558405wh
    public final InterfaceC1525205rL DN() {
        LinkRevControlWidget widget;
        AnonymousClass0610 anonymousClass0610 = this.a;
        if (anonymousClass0610 != null) {
            widget = anonymousClass0610.getWidget();
        } else {
            widget = null;
        }
        if (!(widget instanceof InterfaceC1525205rL)) {
            return null;
        }
        return widget;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZIZ(InterfaceC1558405wh.class);
        }
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void Ig() {
        AnonymousClass0610 anonymousClass0610;
        LinkRevControlWidget widget;
        InterfaceC1554905w8 interfaceC1554905w8LIZ;
        if (!this.b && this.c != null && (anonymousClass0610 = this.a) != null && (widget = anonymousClass0610.getWidget()) != null) {
            LayerContext componentContext = getComponentContext();
            if (componentContext != null && (interfaceC1554905w8LIZ = C1572805z1.LIZ(componentContext)) != null) {
                interfaceC1554905w8LIZ.Uf0(R.id.l3h, widget, this.d, false);
            }
            this.b = true;
            AnonymousClass0617 anonymousClass0617 = this.g;
            if (anonymousClass0617 != null) {
                anonymousClass0617.run();
            }
            this.g = null;
            AnonymousClass0615 anonymousClass0615 = this.f;
            if (anonymousClass0615 != null) {
                anonymousClass0615.run();
            }
            this.f = null;
            AnonymousClass0619 anonymousClass0619 = this.e;
            if (anonymousClass0619 != null) {
                anonymousClass0619.run();
            }
            this.e = null;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1702406ep<InterfaceC1936107bQ> interfaceC1702406ep;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1572905z2 interfaceC1572905z2LIZ2;
        InterfaceC1540405tn interfaceC1540405tn;
        LayerContext componentContext;
        InterfaceC1572905z2 interfaceC1572905z2LIZ3;
        InterfaceC1554905w8 interfaceC1554905w8;
        int value;
        InterfaceC1702306eo interfaceC1702306eo;
        C1567205y7 c1567205y7;
        InterfaceC316240CLb liveVideoClientFactory;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
        if (interfaceC1540405tnLIZIZ != null && (liveVideoClientFactory = interfaceC1540405tnLIZIZ.getLiveVideoClientFactory()) != null) {
            HG0(liveVideoClientFactory);
        }
        LayerContext componentContext2 = getComponentContext();
        RoomContext roomContextLIZIZ = null;
        if ((componentContext2 instanceof C1567305y8) && (c1567205y7 = (C1567205y7) componentContext2) != null) {
            roomContextLIZIZ = c1567205y7.LIZIZ();
        }
        if (AnonymousClass0612.LIZ.getValue().booleanValue()) {
            if (roomContextLIZIZ != null && (interfaceC1702306eo = (InterfaceC1702306eo) roomContextLIZIZ.i.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[0])) != null) {
                interfaceC1702306eo.LIZ(new ALambdaS887S0100000_3(this, 498));
            }
        } else if (roomContextLIZIZ != null && (interfaceC1702406ep = roomContextLIZIZ.to1()) != null) {
            interfaceC1702406ep.LIZ(new ALambdaS887S0100000_3(this, 499));
        }
        LayerContext componentContext3 = getComponentContext();
        if (componentContext3 != null && (interfaceC1572905z2LIZ2 = componentContext3.LIZ()) != null && (interfaceC1540405tn = (InterfaceC1540405tn) interfaceC1572905z2LIZ2.getAbility(InterfaceC1540405tn.class)) != null && (componentContext = getComponentContext()) != null && (interfaceC1572905z2LIZ3 = componentContext.LIZ()) != null && (interfaceC1554905w8 = (InterfaceC1554905w8) interfaceC1572905z2LIZ3.getAbility(InterfaceC1554905w8.class)) != null) {
            if (interfaceC1540405tn.isAudiencePortrait()) {
                value = LoadState.P0_BEGIN.getValue();
            } else if (!interfaceC1540405tn.isAudienceLandscape() && interfaceC1540405tn.LP0()) {
                value = LoadState.P0_BEGIN.getValue();
            } else {
                value = LoadState.P3_END.getValue();
            }
            this.h = MiddlewareChatChannelUtilsKt.LIZ(interfaceC1554905w8.getLoadState(), new ALambdaS10S0401000_3(new Ref.BooleanRef(), value, this, interfaceC1540405tn, interfaceC1554905w8, 0));
        }
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0618
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final AnonymousClass0614 anonymousClass0614 = this.a;
                anonymousClass0614.runWithRoomEntered(new C04YE() { // from class: X.0616
                    @Override // X.C04YE, io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        IRoom iRoom = (IRoom) obj;
                        AnonymousClass0614 anonymousClass06142 = anonymousClass0614;
                        if (iRoom == null) {
                            anonymousClass06142.getClass();
                            return;
                        }
                        if (!anonymousClass06142.b) {
                            anonymousClass06142.g = new AnonymousClass0617(anonymousClass06142, iRoom);
                            return;
                        }
                        AnonymousClass0610 anonymousClass0610 = anonymousClass06142.a;
                        if (anonymousClass0610 == null) {
                            return;
                        }
                        anonymousClass0610.LLL(iRoom);
                    }
                });
            }
        });
        LayerContext componentContext4 = getComponentContext();
        if (componentContext4 != null && (interfaceC1572905z2LIZ = componentContext4.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZ(InterfaceC1558405wh.class, this);
        }
    }

    @Override // X.InterfaceC1558405wh
    public final void notifySeiForMonitor(String sei) {
        AnonymousClass0610 anonymousClass0610;
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (this.b && (anonymousClass0610 = this.a) != null) {
            anonymousClass0610.notifySeiForMonitor(sei);
        }
    }

    @Override // X.InterfaceC1558405wh
    public final void onSei(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (!this.b) {
            this.e = new AnonymousClass0619(this, sei);
            return;
        }
        AnonymousClass0610 anonymousClass0610 = this.a;
        if (anonymousClass0610 != null) {
            anonymousClass0610.onSei(sei);
        }
    }

    @Override // X.InterfaceC1558405wh
    public final void HG0(InterfaceC316240CLb videoClientFactory) {
        LiveMode liveMode;
        Intrinsics.checkNotNullParameter(videoClientFactory, "videoClientFactory");
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
        if (interfaceC1540405tnLIZIZ != null) {
            liveMode = interfaceC1540405tnLIZIZ.getLiveMode();
        } else {
            liveMode = null;
        }
        if (liveMode != LiveMode.SCREEN_RECORD) {
            return;
        }
        if (!this.b) {
            this.f = new AnonymousClass0615(this, videoClientFactory);
            return;
        }
        AnonymousClass0610 anonymousClass0610 = this.a;
        if (anonymousClass0610 != null) {
            anonymousClass0610.LLLF(new C20993716yq(videoClientFactory));
        }
    }

    @Override // X.InterfaceC1558405wh
    public void onRoomRootViewTouchEvent(View v, MotionEvent event) {
        AnonymousClass0610 anonymousClass0610;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.b && (anonymousClass0610 = this.a) != null) {
            anonymousClass0610.onRoomRootViewTouchEvent(v, event);
        }
    }
}
