package X;

import Y.AObjectS143S0100000_3;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.06um, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1801306um extends LiveWidget {
    public boolean b;
    public Room c;
    public User d;
    public final CompositeDisposable a = new CompositeDisposable();
    public final AObjectS143S0100000_3 e = new AObjectS143S0100000_3(this, 91);

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a246";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        this.dataCenter.removeObserver(this.e);
        this.a.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1633706Lc.LIZJ(this);
        DataCenter dataCenter = this.dataCenter;
        Boolean bool = Boolean.FALSE;
        this.b = ((Boolean) dataCenter.get("data_is_anchor", (String) bool)).booleanValue();
        this.c = (Room) this.dataCenter.get("data_room");
        this.d = (User) this.dataCenter.get("data_user_in_room");
        this.dataCenter.observe("cmd_wanna_share_live", this.e);
        if (LiveFlavorUtils.isDouyin) {
            ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
            InterfaceC1801606up ecpService = iLiveDouPlusService.getEcpService();
            long id = this.c.getId();
            String secUid = this.c.author().getSecUid();
            RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo = this.c.sceneTypeInfo;
            String str = "tool_panel";
            if (roomSpecificSceneTypeInfo != null && roomSpecificSceneTypeInfo.getIsLastedGoodsRoom() && ecpService != null) {
                Uri.Builder builderBuildUpon = Uri.parse(ecpService.LIZ().getSecond()).buildUpon();
                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("sec_anchor_id", secUid).appendQueryParameter("room_id", String.valueOf(id));
                if (!this.b) {
                    str = "share_panel";
                }
                builderAppendQueryParameter.appendQueryParameter("entrance_type", str);
                if (this.b) {
                    builderBuildUpon.appendQueryParameter("utm_term", "dou-live-more-zhubo");
                }
                DouPlusUtil.LJIIJ(new DouPlusEntry(true, builderBuildUpon.toString()), this.c, this.dataCenter);
                C1867007Cv.LJ(this.dataCenter, this.b);
                C1803506v8.LIZIZ(this.dataCenter);
                return;
            }
            if (!this.b) {
                str = "share_panel";
            }
            iLiveDouPlusService.showDouPlusLiveEntry(secUid, id, str, new InterfaceC1698806eF() { // from class: X.06un
                @Override // X.InterfaceC1698806eF
                public final void onChanged(Object obj) {
                    ToolbarButton toolbarButton;
                    String str2;
                    C1801306um c1801306um = this.a;
                    DouPlusUtil.LJIIJ((DouPlusEntry) obj, c1801306um.c, c1801306um.dataCenter);
                    boolean z = c1801306um.b;
                    final DataCenter dataCenter2 = c1801306um.dataCenter;
                    ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                    if (iLiveDouPlusService2 != null && dataCenter2 != null && iLiveDouPlusService2.getEcpService() != null) {
                        if (z) {
                            C078V c078vLJFF = C1673506aA.LJFF();
                            toolbarButton = ToolbarButton.DOU_PLUS_PROMOTE;
                            c078vLJFF.LJ(toolbarButton.extended());
                        } else {
                            C078V c078vLJFF2 = C1673506aA.LJFF();
                            toolbarButton = ToolbarButton.DOU_PLUS_PROMOTE_AUDIENCE;
                            c078vLJFF2.LJ(toolbarButton.extended());
                        }
                        C078V c078vLJFF3 = C1673506aA.LJFF();
                        toolbarButton.originalToolbarButton(toolbarButton);
                        c078vLJFF3.LIZ(toolbarButton.extended());
                        final Room room = (Room) dataCenter2.get("data_room");
                        if (room != null && room.author() != null) {
                            String secUid2 = room.author().getSecUid();
                            long id2 = room.getId();
                            if (z) {
                                str2 = "tool_panel";
                            } else {
                                str2 = "share_panel";
                            }
                            iLiveDouPlusService2.showDouPlusLiveEntry(secUid2, id2, str2, new InterfaceC1698806eF() { // from class: X.06uo
                                @Override // X.InterfaceC1698806eF
                                public final void onChanged(Object obj2) {
                                    Room room2 = room;
                                    DataCenter dataCenter3 = dataCenter2;
                                    DouPlusEntry douPlusEntry = (DouPlusEntry) obj2;
                                    douPlusEntry.isEcpEntryMode = false;
                                    DouPlusUtil.LJIIJ(douPlusEntry, room2, dataCenter3);
                                }
                            });
                        }
                    }
                }
            });
            this.dataCenter.lambda$put$1("data_ren_qi_bao_button_dismiss", bool);
        }
    }
}
