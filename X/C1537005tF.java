package X;

import Y.AConsumerS91S0100000_3;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05tF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1537005tF extends MiddlewareRoomWidget {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        this.a.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1633706Lc.LIZJ(this);
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1528205rp.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 305));
    }

    public final void onEvent(C1528205rp c1528205rp) {
        Room room;
        String str;
        String str2;
        String str3;
        FragmentManager fragmentManagerOx;
        String str4;
        Map<String, String> map;
        String str5;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && c1528205rp != null && c1528205rp.LIZ == room.getRoomId()) {
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            String str6 = "";
            if (filter == null || !(filter instanceof C274770Aj2)) {
                str = "";
                str2 = "";
                str3 = "";
            } else {
                AbstractC1816306xC abstractC1816306xC = (AbstractC1816306xC) filter;
                if (!abstractC1816306xC.LIZ.containsKey("enter_from_merge") || (str2 = abstractC1816306xC.LIZ.get("enter_from_merge")) == null) {
                    str2 = "";
                }
                if (!abstractC1816306xC.LIZ.containsKey("enter_method") || (str3 = abstractC1816306xC.LIZ.get("enter_method")) == null) {
                    str3 = "";
                }
                if (!abstractC1816306xC.LIZ.containsKey("action_type") || (str = abstractC1816306xC.LIZ.get("action_type")) == null) {
                    str = "";
                }
            }
            ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
            if (filter2 != null && (map = filter2.getMap()) != null && (str5 = map.get("request_id")) != null) {
                str6 = str5;
            }
            InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
            if (interfaceC1540405tnLIZIZ != null && (fragmentManagerOx = interfaceC1540405tnLIZIZ.ox()) != null && room.getOwner() != null) {
                String idStr = room.getOwner().getIdStr();
                Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
                long roomId = room.getRoomId();
                if (room.getOwner().isFollowing()) {
                    str4 = ProfileManager.VERSION;
                } else {
                    str4 = "0";
                }
                C1794806tj c1794806tj = new C1794806tj(idStr, roomId, str2, str3, str4, str6);
                c1794806tj.LJI = str;
                c1794806tj.LJII = c1528205rp.LIZIZ;
                C1793806tZ c1793806tZ = new C1793806tZ(c1794806tj);
                ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ = C1794006tb.LIZIZ();
                if (iLiveRecommendToFriendsServiceLIZIZ != null) {
                    iLiveRecommendToFriendsServiceLIZIZ.showPromptDialog(fragmentManagerOx, c1794806tj, c1793806tZ);
                }
            }
        }
    }
}
