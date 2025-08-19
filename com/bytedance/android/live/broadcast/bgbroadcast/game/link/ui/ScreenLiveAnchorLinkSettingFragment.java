package com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui;

import X.C0ARH;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1752906my;
import X.C17K3;
import X.C17KT;
import X.C2359291HGy;
import X.C941030aUE;
import X.C945080aal;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.network.LinkCrossRoomApi;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.network.LinkCrossRoomApiCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS16S0010000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ScreenLiveAnchorLinkSettingFragment extends C17K3<C17KT> {
    public static final /* synthetic */ int l = 0;
    public Room f;
    public Switch g;
    public FrameLayout h;
    public Switch j;
    public final CompositeDisposable k = new CompositeDisposable();

    @Override // X.C17K3, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/bgbroadcast/game/link/ui/ScreenLiveAnchorLinkSettingFragment";
    }

    @Override // X.C17K3, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ScreenLiveAnchorLinkSettingFragment";
    }

    public final Room getRoom() {
        Room room = this.f;
        if (room != null) {
            return room;
        }
        Intrinsics.throwUninitializedPropertyAccessException("room");
        return null;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.k.dispose();
    }

    @Override // X.C17K3
    public final String getTitle() {
        String string;
        Context context = getContext();
        if (context == null || (string = context.getString(R.string.__res_0x7f119165)) == null) {
            return "";
        }
        return string;
    }

    @Override // X.C17K3
    public final float uV() {
        return C1752906my.LIZLLL(C1621630sBy.LJI(), C1752906my.LIZJ(C1621630sBy.LJI()) * 1.2f) - 48;
    }

    @Override // X.C17K3
    public final View vV() {
        AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getContext(), null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoRTLImageView, new RelativeLayout.LayoutParams(C1621630sBy.LIZJ(32.0f), C1621630sBy.LIZJ(32.0f)));
        autoRTLImageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086acd));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS43S0100000_6(this, 28));
        LiveAccessibilityHelper.LIZIZ(autoRTLImageView, C1621630sBy.LJJIII(R.string.__res_0x7f119f3c), true);
        return autoRTLImageView;
    }

    public final void zV() {
        if (!LivePluginProperties.ANCHOR_LINK_IS_TURN_ON.LIZ().booleanValue()) {
            Switch r1 = this.g;
            if (r1 != null) {
                r1.setChecked(false);
            }
            FrameLayout frameLayout = this.h;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            Switch r12 = this.j;
            if (r12 != null) {
                Boolean boolLIZ = LivePluginProperties.ANCHOR_LINK_ACCEPT_NOT_FOLLOWER_INVITE.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                r12.setChecked(boolLIZ.booleanValue());
                return;
            }
            return;
        }
        Switch r13 = this.g;
        if (r13 != null) {
            r13.setChecked(true);
        }
        Switch r14 = this.j;
        if (r14 == null) {
            return;
        }
        Boolean boolLIZ2 = LivePluginProperties.ANCHOR_LINK_ACCEPT_NOT_FOLLOWER_INVITE.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ2, "getValue(...)");
        r14.setChecked(boolLIZ2.booleanValue());
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String secUid;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3be5, viewGroup, false);
        this.g = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.znb);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.znc);
        this.h = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i5x);
        this.j = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zne);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.znf);
        zV();
        LinkCrossRoomApi linkCrossRoomApi = (LinkCrossRoomApi) LiveClient.get().getService(LinkCrossRoomApi.class);
        long id = getRoom().getId();
        User owner = getRoom().getOwner();
        if (owner != null) {
            secUid = owner.getSecUid();
        } else {
            secUid = null;
        }
        Single<C941030aUE<C0ARH>> anchorLinkSetting = linkCrossRoomApi.getAnchorLinkSetting(id, secUid);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.k.add(anchorLinkSetting.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS889S0100000_5(this, 3), 72), new AConsumerS130S0100000_43((Function1) AFLambdaS383S0000000_25.get$arr$(30), 72)));
        Switch r1 = this.g;
        if (r1 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r1, new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveAnchorLinkSettingFragment.onCreateView.4
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    String secUid2;
                    String str;
                    int i;
                    FrameLayout frameLayout = ScreenLiveAnchorLinkSettingFragment.this.h;
                    if (frameLayout != null) {
                        if (z) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        frameLayout.setVisibility(i);
                    }
                    HashMap map = new HashMap();
                    map.put("is_turn_on", Boolean.valueOf(z));
                    LinkCrossRoomApiCompat linkCrossRoomApiCompat = (LinkCrossRoomApiCompat) LiveClient.get().getService(LinkCrossRoomApiCompat.class);
                    long id2 = ScreenLiveAnchorLinkSettingFragment.this.getRoom().getId();
                    User owner2 = ScreenLiveAnchorLinkSettingFragment.this.getRoom().getOwner();
                    if (owner2 != null) {
                        secUid2 = owner2.getSecUid();
                    } else {
                        secUid2 = null;
                    }
                    Single<C941030aUE<Void>> singleUpdateAnchorLinkSetting = linkCrossRoomApiCompat.updateAnchorLinkSetting(id2, secUid2, 0, map);
                    C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                    ScreenLiveAnchorLinkSettingFragment.this.k.add(singleUpdateAnchorLinkSetting.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS16S0010000_5(z, 0), 72), new AConsumerS130S0100000_43((Function1) AFLambdaS386S0000000_28.get$arr$(1), 72)));
                    ScreenLiveAnchorLinkSettingFragment.this.getClass();
                    HashMap map2 = new HashMap();
                    if (z) {
                        str = "yes";
                    } else {
                        str = "no";
                    }
                    map2.put("status", str);
                    C2359291HGy.LIZLLL().sendLog("livesdk_connection_apply_set", map2, Room.class);
                }
            });
        }
        Switch r12 = this.j;
        if (r12 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r12, new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveAnchorLinkSettingFragment.onCreateView.5
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    String secUid2;
                    String str;
                    HashMap map = new HashMap();
                    map.put("accept_not_follower_invite", Boolean.valueOf(z));
                    LinkCrossRoomApiCompat linkCrossRoomApiCompat = (LinkCrossRoomApiCompat) LiveClient.get().getService(LinkCrossRoomApiCompat.class);
                    long id2 = ScreenLiveAnchorLinkSettingFragment.this.getRoom().getId();
                    User owner2 = ScreenLiveAnchorLinkSettingFragment.this.getRoom().getOwner();
                    if (owner2 != null) {
                        secUid2 = owner2.getSecUid();
                    } else {
                        secUid2 = null;
                    }
                    Single<C941030aUE<Void>> singleUpdateAnchorLinkSetting = linkCrossRoomApiCompat.updateAnchorLinkSetting(id2, secUid2, 2, map);
                    C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                    ScreenLiveAnchorLinkSettingFragment.this.k.add(singleUpdateAnchorLinkSetting.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS16S0010000_5(z, 1), 72), new AConsumerS130S0100000_43((Function1) AFLambdaS386S0000000_28.get$arr$(2), 72)));
                    ScreenLiveAnchorLinkSettingFragment.this.getClass();
                    HashMap map2 = new HashMap();
                    if (z) {
                        str = "yes";
                    } else {
                        str = "no";
                    }
                    map2.put("status", str);
                    C2359291HGy.LIZLLL().sendLog("livesdk_unfollow_connection_apply_set", map2, Room.class);
                }
            });
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
