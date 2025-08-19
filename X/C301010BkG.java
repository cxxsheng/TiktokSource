package X;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformMgAudienceServiceImpl;
import com.bytedance.android.live.openplatform.impl.minigameaudience.applog.RoomWatchDurationContextService;
import com.bytedance.android.live.openplatform.impl.minigameaudience.publishevent.AudiencePublishEventService;
import com.bytedance.android.live.openplatform.impl.minigameaudience.toolbar.CandyToolbarContextService;
import com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BkG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301010BkG extends LiveWidget {
    public C1469100oDx a;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1469100oDx c1469100oDx = this.a;
        if (c1469100oDx != null) {
            c1469100oDx.LIZ(Lifecycle.Event.ON_DESTROY);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0oDx] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        if (this.context == null) {
            return;
        }
        final Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        final DataCenter dataCenter = this.dataCenter;
        final ViewGroup viewGroup = this.containerView;
        this.a = new MiniGameContext(context, viewGroup, dataCenter) { // from class: X.0oDx
            public InterfaceC1469140oE1 l;

            /* renamed from: m, reason: collision with root package name */
            public final boolean f3384m;

            @Override // com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
            public final boolean LIZLLL() {
                return false;
            }

            @Override // com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
            public final boolean LJ() {
                return this.f3384m;
            }

            @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext, com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
            public final void LJI() {
                super.LJI();
                InterfaceC1469140oE1 interfaceC1469140oE1 = this.l;
                if (interfaceC1469140oE1 != null) {
                    interfaceC1469140oE1.LIZIZ(null);
                }
            }

            @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext, com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
            public final void LJFF() {
                long jLongValue;
                InterfaceC1162204Zt<Long> interfaceC1162204ZtG2;
                super.LJFF();
                OpenPlatformMgAudienceServiceImpl.Companion.getClass();
                C1469280oEF c1469280oEF = (C1469280oEF) OpenPlatformMgAudienceServiceImpl.diComponent;
                c1469280oEF.getClass();
                InterfaceC1469140oE1 interfaceC1469140oE1 = c1469280oEF.LIZ.LJFF.get();
                this.l = interfaceC1469140oE1;
                if (interfaceC1469140oE1 != null) {
                    interfaceC1469140oE1.LIZIZ(this);
                }
                CandyToolbarContextService candyToolbarContextService = (CandyToolbarContextService) LIZIZ(CandyToolbarContextService.class);
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.c, 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1162204ZtG2 = roomContextLIZLLL.G2()) != null) {
                    jLongValue = interfaceC1162204ZtG2.getValue().longValue();
                } else {
                    jLongValue = -1;
                }
                candyToolbarContextService.LJI(jLongValue);
                ((AudiencePublishEventService) LIZIZ(AudiencePublishEventService.class)).LJI();
            }

            @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext
            public final void LJIIIZ(InterfaceC1459970nzE instance) {
                Intrinsics.checkNotNullParameter(instance, "instance");
                super.LJIIIZ(instance);
                ((C1467830oBu) LIZIZ(C1467830oBu.class)).LJIIIIZZ("on_live_little_window_close", new AbstractC1468040oCF(this) { // from class: X.0oDw
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniGameContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        RoomWatchDurationContextService roomWatchDurationContextService = (RoomWatchDurationContextService) this.LIZ.LIZIZ(RoomWatchDurationContextService.class);
                        roomWatchDurationContextService.e = true;
                        roomWatchDurationContextService.LJII();
                        return null;
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, viewGroup, dataCenter);
                Intrinsics.checkNotNullParameter(context, "context");
                this.f3384m = true;
            }
        };
        C1469100oDx c1469100oDx = this.a;
        if (c1469100oDx != null) {
            c1469100oDx.LIZ(Lifecycle.Event.ON_CREATE);
        }
    }
}
