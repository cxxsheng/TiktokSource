package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import java.lang.ref.WeakReference;
import kotlin.Lazy;

/* renamed from: X.0a9H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928040a9H extends VHWidget {
    public Room o;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewLegacyWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.o = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        if (iPushApiCreateIPushApibyMonsterPlugin != null) {
            iPushApiCreateIPushApibyMonsterPlugin.unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_CO_WATCH_EXIT);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        Fragment fragment;
        super.Wh();
        VHPreviewContext vHPreviewContextEh = Eh();
        if (vHPreviewContextEh != null && (fragment = vHPreviewContextEh.z) != null) {
            C15C2.LIZ = new WeakReference<>(fragment);
            C15C2.LIZIZ(PermissionScene.SCENE_AFTER_CO_WATCH_EXIT);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        Room room = this.o;
        if (room != null) {
            long id = room.getId();
            Lazy lazy = ServiceCache.LIZ;
            ILiveFeedbackService iLiveFeedbackService = (ILiveFeedbackService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(ILiveFeedbackService.class);
            if (iLiveFeedbackService != null) {
                iLiveFeedbackService.saveRecentRoomId(id);
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        boolean z = Eh() instanceof C920120ZwV;
        this.o = room;
    }
}
