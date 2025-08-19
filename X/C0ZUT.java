package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZUT, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZUT extends LivePlayerWidget {
    public C06OY v2;

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final boolean subscribeDirect() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        Zh();
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        super.Wh();
        this.v2 = (C06OY) Nh(C06OY.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        InterfaceC902130ZKm interfaceC902130ZKmSharedDataManager;
        C06OY c06oy = this.v2;
        if (c06oy != null && (interfaceC1162204ZtZk1 = c06oy.Zk1()) != null) {
            Boolean boolValueOf = Boolean.valueOf(interfaceC1162204ZtZk1.getValue().booleanValue());
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                super.Yh();
                ILivePlayerClient iLivePlayerClient = this.u;
                if (iLivePlayerClient != null && (interfaceC902130ZKmSharedDataManager = iLivePlayerClient.sharedDataManager()) != null) {
                    interfaceC902130ZKmSharedDataManager.LIZ("must_check_layout_valid", Boolean.TRUE);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        ILivePlayerClient iLivePlayerClient;
        InterfaceC902130ZKm interfaceC902130ZKmSharedDataManager;
        super.gi();
        C927400a8F c927400a8F = C927410a8G.LIZ;
        C927400a8F c927400a8F2 = C927410a8G.LIZ;
        if (c927400a8F2 != null && c927400a8F2.LIZIZ() && Intrinsics.areEqual(Eh().v1, "click") && (iLivePlayerClient = this.u) != null && (interfaceC902130ZKmSharedDataManager = iLivePlayerClient.sharedDataManager()) != null) {
            interfaceC902130ZKmSharedDataManager.LIZ("disable_frame_view", Boolean.TRUE);
        }
        ui("onViewHolderSelect");
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final boolean mj() {
        int iHashCode;
        long id;
        C920120ZwV c920120ZwV;
        Aweme aweme;
        Room roomLIZ;
        C920120ZwV c920120ZwV2;
        InterfaceC927440a8J interfaceC927440a8J;
        Room room;
        VHPreviewContext vHPreviewContextEh = Eh();
        String string = null;
        if (!(vHPreviewContextEh instanceof C920120ZwV)) {
            vHPreviewContextEh = null;
        }
        boolean z = false;
        if (vHPreviewContextEh != null) {
            iHashCode = vHPreviewContextEh.hashCode();
        } else {
            iHashCode = 0;
        }
        VHPreviewContext vHPreviewContextEh2 = Eh();
        if ((vHPreviewContextEh2 instanceof C920120ZwV) && vHPreviewContextEh2 != null && (room = vHPreviewContextEh2.G) != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        String strLIZLLL = C922340a05.LIZLLL(iHashCode, id);
        VHPreviewContext vHPreviewContextEh3 = Eh();
        if ((vHPreviewContextEh3 instanceof C920120ZwV) && (c920120ZwV2 = (C920120ZwV) vHPreviewContextEh3) != null && (interfaceC927440a8J = c920120ZwV2.C2) != null && interfaceC927440a8J.LJJJJLI(strLIZLLL)) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInPreviewMixMode = ");
        sb.append(z);
        sb.append(", ");
        VHPreviewContext vHPreviewContextEh4 = Eh();
        if ((vHPreviewContextEh4 instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh4) != null && (aweme = c920120ZwV.x2) != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
            string = Long.valueOf(roomLIZ.getRoomId()).toString();
        }
        sb.append(string);
        C1EWD.LIZJ(4, "DetailPreviewLivePlayerWidget", StringBuilderCache.release(sb));
        return z;
    }
}
