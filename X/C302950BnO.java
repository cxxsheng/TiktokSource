package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BnO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302950BnO extends C0C8D {
    public final IRoom a;
    public ChatMatchWidget b;
    public final CompositeDisposable c;

    @Override // X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0C8F
    public final int getScene() {
        return LinkPanelUtilKt.LIZJ();
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        enableSubWidgetManager();
    }

    public final void Ig() {
        ALogger.d("VideoTalkLinkIntegrationWidget", "loadMatchWidget");
        if (this.b == null) {
            this.b = new ChatMatchWidget(false, this);
        }
        WidgetManager widgetManager = this.subWidgetManager;
        if (widgetManager != null) {
            widgetManager.load(this.b);
        }
    }

    public final void Jg() {
        ALogger.d("VideoTalkLinkIntegrationWidget", "unloadMatchWidget");
        WidgetManager widgetManager = this.subWidgetManager;
        if (widgetManager != null) {
            widgetManager.unload(this.b);
        }
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        Jg();
        this.c.dispose();
        if (C302910BnK.LIZ.getValue().booleanValue()) {
            this.widgetCallback = null;
        }
    }

    public C302950BnO(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.a = room;
        this.c = new CompositeDisposable();
    }
}
