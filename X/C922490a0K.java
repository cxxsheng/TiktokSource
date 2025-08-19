package X;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.enterroom.EnterKey;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import com.bytedance.livesdk.preview.merge.MergeDataContext;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0a0K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922490a0K extends AbstractC925730a5Y {
    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "PreviewRightAreaWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final boolean isDefaultPreviewClientComponentOpen(MergeDataContext mergeDataContext, IRoom iRoom) {
        return false;
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        IPreviewClientComponentKey.INSTANCE.getClass();
        return IPreviewClientComponentKey.LJIIL;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (C920130ZwW.LIZ) {
            return R.layout.__res_0x7f0d404b;
        }
        return 0;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        Function2<String, HashMap<String, String>, Unit> previewMobAction = getMergeContext().getPreviewMobAction();
        if (previewMobAction != null) {
            previewMobAction.invoke("livesdk_preview_guide_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("module_name", "interact_area")));
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2181));
        }
        View view2 = this.contentView;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.hlu)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2182));
        }
    }

    public final void ui(boolean z) {
        Function2<String, HashMap<String, String>, Unit> previewMobAction = getMergeContext().getPreviewMobAction();
        if (previewMobAction != null) {
            previewMobAction.invoke("livesdk_preview_guide_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("module_name", "interact_area")));
        }
        String name = EnterKey.PreviewComment.INSTANCE.getName();
        Bundle bundle = new Bundle();
        bundle.putBoolean("emoji_display", z);
        AbsMergeWidget.mergeEnterRoomWithAction$default(this, name, bundle, "interact_area", null, null, 24, null);
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        return C920130ZwW.LIZ;
    }
}
