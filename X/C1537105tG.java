package X;

import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.model.LoadMoreConfig;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* renamed from: X.05tG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1537105tG extends MiddlewareRoomWidget implements Observer<KVData> {
    public InterfaceC1540405tn a;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Fragment Ig() {
        InterfaceC1540405tn interfaceC1540405tnLIZIZ;
        Fragment fragment;
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(componentContext)) != null && (fragment = interfaceC1540405tnLIZIZ.getFragment()) != null) {
            return fragment.getParentFragment();
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.a = null;
    }

    public final void Jg() {
        InterfaceC275220Ajl interfaceC275220Ajl;
        InterfaceC282640Avj interfaceC282640AvjParentPage;
        ActivityResultCaller activityResultCallerIg = Ig();
        if ((activityResultCallerIg instanceof InterfaceC275220Ajl) && (interfaceC275220Ajl = (InterfaceC275220Ajl) activityResultCallerIg) != null && (interfaceC282640AvjParentPage = interfaceC275220Ajl.parentPage()) != null && interfaceC282640AvjParentPage.getRealAction().getCurrentPosition() == 0) {
            interfaceC282640AvjParentPage.getRealAction().h7();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC275220Ajl interfaceC275220Ajl;
        InterfaceC282640Avj interfaceC282640AvjParentPage;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        ActivityResultCaller activityResultCallerIg = Ig();
        if ((activityResultCallerIg instanceof InterfaceC275220Ajl) && (interfaceC275220Ajl = (InterfaceC275220Ajl) activityResultCallerIg) != null && (interfaceC282640AvjParentPage = interfaceC275220Ajl.parentPage()) != null) {
            this.dataCenter.lambda$put$1("data_room_action", interfaceC282640AvjParentPage.getRealAction().f7());
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observeForever("cmd_p0_widget_loaded", this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observeForever("cmd_p1_widget_loaded", this);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observeForever("cmd_p2_widget_loaded", this);
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.observeForever("cmd_widget_loaded", this);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Room room;
        String idStr;
        Room room2;
        String idStr2;
        Room room3;
        String idStr3;
        Room room4;
        String idStr4;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0() && kVData != null && (key = kVData.getKey()) != null) {
            String str = "";
            switch (key.hashCode()) {
                case -1836833765:
                    if (key.equals("cmd_widget_loaded") && C1536305t8.LIZ(kVData)) {
                        LoadMoreConfig loadMoreConfig = LoadMoreConfig.INSTANCE;
                        if (loadMoreConfig.isLoadMoreInhibitionDelayAllWidget()) {
                            loadMoreConfig.log("CMD_WIDGET_LOADED");
                            Jg();
                        }
                        DataCenter dataCenter = this.dataCenter;
                        if (dataCenter != null && (room4 = DataCenterExtensionsKt.room(dataCenter)) != null && (idStr4 = room4.getIdStr()) != null) {
                            str = idStr4;
                        }
                        Kg(str, "all");
                        break;
                    }
                    break;
                case -1575056762:
                    if (key.equals("cmd_p0_widget_loaded")) {
                        LoadMoreConfig loadMoreConfig2 = LoadMoreConfig.INSTANCE;
                        if (loadMoreConfig2.isLoadMoreInhibitionDelayP1Widget()) {
                            loadMoreConfig2.log("CMD_P1_WIDGET_LOADED");
                            Jg();
                        }
                        DataCenter dataCenter2 = this.dataCenter;
                        if (dataCenter2 != null && (room3 = DataCenterExtensionsKt.room(dataCenter2)) != null && (idStr3 = room3.getIdStr()) != null) {
                            str = idStr3;
                        }
                        Kg(str, "p0");
                        break;
                    }
                    break;
                case -67504953:
                    if (key.equals("cmd_p1_widget_loaded")) {
                        LoadMoreConfig loadMoreConfig3 = LoadMoreConfig.INSTANCE;
                        if (loadMoreConfig3.isLoadMoreInhibitionDelayP1Widget()) {
                            loadMoreConfig3.log("CMD_P1_WIDGET_LOADED");
                            Jg();
                        }
                        DataCenter dataCenter3 = this.dataCenter;
                        if (dataCenter3 != null && (room2 = DataCenterExtensionsKt.room(dataCenter3)) != null && (idStr2 = room2.getIdStr()) != null) {
                            str = idStr2;
                        }
                        Kg(str, "p1");
                        break;
                    }
                    break;
                case 1440046856:
                    if (key.equals("cmd_p2_widget_loaded")) {
                        LoadMoreConfig loadMoreConfig4 = LoadMoreConfig.INSTANCE;
                        if (loadMoreConfig4.isLoadMoreInhibitionDelayP2Widget()) {
                            loadMoreConfig4.log("CMD_P2_WIDGET_LOADED");
                            Jg();
                        }
                        DataCenter dataCenter4 = this.dataCenter;
                        if (dataCenter4 != null && (room = DataCenterExtensionsKt.room(dataCenter4)) != null && (idStr = room.getIdStr()) != null) {
                            str = idStr;
                        }
                        Kg(str, "p2");
                        break;
                    }
                    break;
            }
        }
    }

    public final void Kg(String str, String str2) {
        InterfaceC275220Ajl interfaceC275220Ajl;
        InterfaceC282640Avj interfaceC282640AvjParentPage;
        C04K2 c04k2G7;
        ActivityResultCaller activityResultCallerIg = Ig();
        if ((activityResultCallerIg instanceof InterfaceC275220Ajl) && (interfaceC275220Ajl = (InterfaceC275220Ajl) activityResultCallerIg) != null && (interfaceC282640AvjParentPage = interfaceC275220Ajl.parentPage()) != null && (c04k2G7 = interfaceC282640AvjParentPage.getRealAction().g7()) != null) {
            c04k2G7.LJIIJ(str, str2);
        }
    }
}
