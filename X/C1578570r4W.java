package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.MiddlewareChatChannelUtilsKt;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelInviteButtonWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS916S0100000_32;

/* renamed from: X.0r4W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578570r4W extends AbsChatChannelInviteButtonWidget {
    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelInviteButtonWidget, com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelInviteButtonWidget
    public final void Ig() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        dataCenter.lambda$put$1("cmd_chat_channel_close_landscape_dialog", Boolean.TRUE);
        MainThreadPostUtils.LIZJ(new Runnable() { // from class: X.04R5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1139804Rd c1139804Rd = new C1139804Rd(1, "source_for_chat_channel_invite_request_landscape");
                c1139804Rd.LJ = 1;
                RxBus.LIZJ().LIZ(c1139804Rd);
            }
        }, 200L);
        C1578730r4m.LIZLLL("icon");
    }

    public final void Jg() {
        InterfaceC1579180r5V interfaceC1579180r5VLIZJ = ChatChannelUtils.LIZJ(getRoomContext());
        boolean z = false;
        if (interfaceC1579180r5VLIZJ != null && interfaceC1579180r5VLIZJ.LJIJI()) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                z = true;
            }
            boolean z2 = !z;
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null) {
                UtilityKotlinExtentionsKt.LJIL(viewGroup2);
            }
            if (z2) {
                C1578730r4m.LJ("icon");
                return;
            }
            return;
        }
        ViewGroup viewGroup3 = this.containerView;
        if (viewGroup3 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(viewGroup3);
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelInviteButtonWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Disposable disposableLIZ;
        Disposable disposableLIZ2;
        super.onLoad(objArr);
        CompositeDisposable compositeDisposable = this.b;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.b = new CompositeDisposable();
        InterfaceC1579180r5V interfaceC1579180r5VLIZJ = ChatChannelUtils.LIZJ(getRoomContext());
        if (interfaceC1579180r5VLIZJ != null) {
            PropertyOwner propertyOwnerLJIJJLI = interfaceC1579180r5VLIZJ.LJIJJLI();
            if (propertyOwnerLJIJJLI != null && (disposableLIZ2 = MiddlewareChatChannelUtilsKt.LIZ(propertyOwnerLJIJJLI, new ALambdaS916S0100000_32(this, 622))) != null) {
                RxUtilKt.LIZIZ(disposableLIZ2, this.b);
            }
            PropertyOwner propertyOwnerLIZ = interfaceC1579180r5VLIZJ.LIZ();
            if (propertyOwnerLIZ != null && (disposableLIZ = MiddlewareChatChannelUtilsKt.LIZ(propertyOwnerLIZ, new ALambdaS916S0100000_32(this, 623))) != null) {
                RxUtilKt.LIZIZ(disposableLIZ, this.b);
            }
        }
        Jg();
    }
}
