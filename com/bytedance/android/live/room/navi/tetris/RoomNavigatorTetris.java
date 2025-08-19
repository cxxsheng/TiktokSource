package com.bytedance.android.live.room.navi.tetris;

import X.AnonymousClass0569;
import X.C067R;
import X.C06EV;
import X.C1528505rs;
import X.C1559205wp;
import X.C1619206Fn;
import X.InterfaceC1631406Kf;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.api.IAudienceRankService;
import com.bytedance.android.live.room.api.rank.IAudienceRankType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.HideShortTouchAreaEvent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class RoomNavigatorTetris extends LiveTetris implements InterfaceC1631406Kf, AnonymousClass0569 {
    public ViewGroup o;
    public ViewGroup p;
    public ViewGroup q;
    public ImageView r;
    public DataCenter s;

    /* renamed from: t, reason: collision with root package name */
    public View f6163t;
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 52));

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AnonymousClass0569
    public final Set<C067R<?>> H2() {
        return SetsKt__SetsJVMKt.setOf(this.u.getValue());
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C1559205wp.class, C06EV.class, HideShortTouchAreaEvent.class});
    }

    public final void LJJJIL(LayerContext layerContext) {
        Class<? extends LiveRecyclableWidget> audienceRankWidget;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            if (C1619206Fn.LJIIIZ((MiddlewareBaseLayerContext) LJJIJIIJI())) {
                audienceRankWidget = ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).getVSRoomRankWidget();
            } else {
                ALogger.i("RoomNavigatorTetris", "LiveRoomAudienceWidget load...");
                audienceRankWidget = ((IAudienceRankService) ServiceManager.LJIIJ(IAudienceRankService.class)).getAudienceRankWidget(IAudienceRankType.LIVE_PORTRAIT_RANK_WIDGET);
            }
            if (audienceRankWidget != null) {
                LJJIL(viewGroup, audienceRankWidget, true, false, null);
            }
        }
    }

    public void onEvent(C1528505rs event) {
        int i;
        ImageView imageView;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1559205wp) {
            int i2 = ((C1559205wp) event).LIZ;
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.setTranslationY(i2);
            }
            View view = this.f6163t;
            if (view != null) {
                view.setTranslationY(i2);
            }
            if (C1619206Fn.LJIIIZ((MiddlewareBaseLayerContext) LJJIJIIJI()) && (viewGroup = this.p) != null) {
                viewGroup.setTranslationY(i2);
                return;
            }
            return;
        }
        if (!(event instanceof C06EV)) {
            return;
        }
        C06EV c06ev = (C06EV) event;
        boolean z = c06ev.LIZ;
        boolean z2 = c06ev.LIZIZ;
        if (z) {
            i = 4;
        } else {
            i = 0;
        }
        ViewGroup viewGroup2 = this.o;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(i);
        }
        ViewGroup viewGroup3 = this.p;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(i);
        }
        ViewGroup viewGroup4 = this.q;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(i);
        }
        View view2 = this.f6163t;
        if (view2 != null) {
            view2.setVisibility(i);
        }
        if (z2 || (imageView = this.r) == null) {
            return;
        }
        imageView.setVisibility(i);
    }
}
