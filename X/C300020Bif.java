package X;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300020Bif extends AbstractC307930BvQ implements OnMessageListener {
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
    }

    @Override // X.AbstractC307930BvQ, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // X.InterfaceC307520Bul
    public final ArrayList<C307490Bui> getIncompatibleSourceList() {
        return new ArrayList<>();
    }

    @Override // X.InterfaceC307520Bul
    public final C307420Bub getPlayModeInfo() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11afcc);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return new C307420Bub(34, strLJJIII);
    }

    @Override // X.InterfaceC307520Bul
    public final boolean isOpen() {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) == null || !interfaceC314510CEkDynamicService.n5("star_wish")) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        ArrayList<Integer> value;
        ArrayList<Integer> value2;
        C0AT0.LIZ("StarWishWidget", "onCreate");
        super.onCreate();
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyLIZIZ = C309360Bxj.LJI(this).LIZIZ();
        if (interfaceC1162704ZyLIZIZ != null && (value = interfaceC1162704ZyLIZIZ.getValue()) != null && value.contains(34)) {
            InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyLIZIZ2 = C309360Bxj.LJI(this).LIZIZ();
            if (interfaceC1162704ZyLIZIZ2 != null && (value2 = interfaceC1162704ZyLIZIZ2.getValue()) != null) {
                value2.remove((Object) 34);
            }
            Application applicationLIZ = C442650HHg.LIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
            C06XU.LIZ(applicationLIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", "link_playmode_panel")), false);
        }
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStartPlayMode(HashMap<String, Object> map) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C06XU.LIZ(context, null, false);
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStopPlayMode(HashMap<String, Object> map) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C06XU.LIZ(context, null, false);
    }
}
