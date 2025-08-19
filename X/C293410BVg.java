package X;

import Y.ACListenerS43S0100000_6;
import Y.AConsumerS176S0000000_6;
import Y.AConsumerS94S0100000_6;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.Switch;
import com.GlobalProxyLancet;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.medialink.network.LinkCrossRoomApi;
import com.bytedance.android.livesdk.interactivity.medialink.network.LinkCrossRoomApiCompat;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* renamed from: X.0BVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C293410BVg extends AbstractC293420BVh implements CompoundButton.OnCheckedChangeListener {
    public static final /* synthetic */ int g = 0;
    public Switch f;

    @Override // X.C0BW9, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/interactivity/medialink/dialog/MediaAnchorInteractSettingFragment";
    }

    @Override // X.C0BW9, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MediaAnchorInteractSettingFragment";
    }

    @Override // X.C0BW9
    public final float vV() {
        return 432.0f;
    }

    @Override // X.C0BW9
    public final String getTitle() {
        return getString(R.string.__res_0x7f11a610);
    }

    @Override // X.C0BW9
    public final View wV() {
        AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getContext(), null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoRTLImageView, new RelativeLayout.LayoutParams(C1621630sBy.LIZJ(32.0f), C1621630sBy.LIZJ(32.0f)));
        autoRTLImageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086acd));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS43S0100000_6(this, 276));
        LiveAccessibilityHelper.LIZIZ(autoRTLImageView, C1621630sBy.LJJIII(R.string.__res_0x7f119f3c), true);
        return autoRTLImageView;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, final boolean z) {
        String secUid;
        if (compoundButton.getId() == R.id.znb) {
            Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
            HashMap map = new HashMap();
            map.put("is_turn_on", Boolean.valueOf(z));
            if (currentRoom != null) {
                LinkCrossRoomApiCompat linkCrossRoomApiCompat = (LinkCrossRoomApiCompat) LiveClient.get().getService(LinkCrossRoomApiCompat.class);
                long id = currentRoom.getId();
                if (currentRoom.getOwner() != null) {
                    secUid = currentRoom.getOwner().getSecUid();
                } else {
                    secUid = "";
                }
                ((InterfaceC1419010mvA) linkCrossRoomApiCompat.updateAnchorLinkSetting(id, secUid, 0, map).as(uV())).LIZJ(new Consumer() { // from class: X.0AZe
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        boolean z2 = z;
                        PluginProperty<Boolean> pluginProperty = LivePluginProperties.ANCHOR_LINK_IS_TURN_ON;
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, boolValueOf);
                    }
                }, new AConsumerS176S0000000_6(14));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3f4b, viewGroup, false);
        Switch r1 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.znb);
        this.f = r1;
        r1.setChecked(LivePluginProperties.MEDIA_ANCHOR_LINK_IS_TURN_ON.LIZ().booleanValue());
        Room value = RoomContext.vo1().getRoom().getValue();
        if (value != null) {
            ((InterfaceC1419010mvA) ((LinkCrossRoomApi) LiveClient.get().getService(LinkCrossRoomApi.class)).getAnchorLinkSetting(value.getId(), value.getOwner().getSecUid()).as(uV())).LIZJ(new AConsumerS94S0100000_6(this, 338), new AConsumerS176S0000000_6(13));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(this.f, this);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
