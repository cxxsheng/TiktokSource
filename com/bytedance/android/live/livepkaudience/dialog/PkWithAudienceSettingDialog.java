package com.bytedance.android.live.livepkaudience.dialog;

import X.C04YG;
import X.C05F3;
import X.C0C07;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C267220ASn;
import X.C285570B1c;
import X.C297250BeC;
import X.InterfaceC1702306eo;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.utils.HostEnv;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_APPLY_PERMISSION_DIALOG;
import com.bytedance.android.livesdk.config.LIVE_SWITCH_GUEST_SEND_GIFT;
import com.bytedance.android.livesdk.config.SEND_GIFT_TO_LINKER_SETTING;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PkWithAudienceSettingDialog extends CommonBottomDialog {
    public static final C285570B1c Companion = new Object() { // from class: X.0B1c
    };
    public static final String TAG = "PkWithAudienceSettingDialog";
    public final FragmentActivity activity;
    public final Animation animationBgIn;
    public final Animation animationBgOut;
    public final Animation animationIn;
    public final Animation animationOut;
    public boolean isVertical;
    public CompositeDisposable mCompositeDisposable;
    public final DataCenter mDataCenter;
    public boolean mIsAnchor;
    public final Map<String, Boolean> mSettingMap;
    public int position;
    public Room room;
    public RoomContext roomContext;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39c2;
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final Animation getAnimationBgIn() {
        return this.animationBgIn;
    }

    public final Animation getAnimationBgOut() {
        return this.animationBgOut;
    }

    public final Animation getAnimationIn() {
        return this.animationIn;
    }

    public final Animation getAnimationOut() {
        return this.animationOut;
    }

    public final CompositeDisposable getMCompositeDisposable() {
        return this.mCompositeDisposable;
    }

    public final DataCenter getMDataCenter() {
        return this.mDataCenter;
    }

    public final boolean getMIsAnchor() {
        return this.mIsAnchor;
    }

    public final int getPosition() {
        return this.position;
    }

    public final Room getRoom() {
        return this.room;
    }

    public final RoomContext getRoomContext() {
        return this.roomContext;
    }

    public final boolean isVertical() {
        return this.isVertical;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog
    public void onBackPressed() {
        goOut();
    }

    private final void logSettingWhenChange() {
        this.mSettingMap.clear();
    }

    private final void saveSettingStatusWhenEnter() {
        Map<String, Boolean> map = this.mSettingMap;
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJI;
        map.put(pluginProperty.getName(), pluginProperty.LIZ());
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mCompositeDisposable.dispose();
    }

    private final void goIn() {
        this.animationIn.setDuration(250L);
        Animation animation = this.animationIn;
        if (animation != null) {
            findViewById(R.id.xwv).startAnimation(animation);
        }
        Animation animation2 = this.animationBgIn;
        if (animation2 != null) {
            findViewById(R.id.ssz).startAnimation(animation2);
        }
        this.animationBgIn.setFillAfter(true);
        saveSettingStatusWhenEnter();
    }

    private final void initAdminOperation() {
        View viewFindViewById = findViewById(R.id.tf0);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        View viewFindViewById2 = findViewById(R.id.tf0);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 478)));
        }
    }

    public final void goOut() {
        this.animationOut.setDuration(250L);
        Animation animation = this.animationOut;
        if (animation != null) {
            findViewById(R.id.xwv).startAnimation(animation);
        }
        this.animationOut.setAnimationListener(new Animation.AnimationListener() { // from class: X.0B1a
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation2) {
                this.a.dismiss();
            }
        });
        Animation animation2 = this.animationBgOut;
        if (animation2 != null) {
            findViewById(R.id.ssz).startAnimation(animation2);
        }
        logSettingWhenChange();
    }

    public final void setMIsAnchor(boolean z) {
        this.mIsAnchor = z;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setRoomContext(RoomContext roomContext) {
        this.roomContext = roomContext;
    }

    public final void setVertical(boolean z) {
        this.isVertical = z;
    }

    public final void setMCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.mCompositeDisposable = compositeDisposable;
    }

    public final void setRoom(Room room) {
        Intrinsics.checkNotNullParameter(room, "<set-?>");
        this.room = room;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        RoomContext roomContext;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        String strLJJIII;
        super.onCreate(bundle);
        goIn();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ssz), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 479)));
        if (LIVE_ENABLE_APPLY_PERMISSION_DIALOG.INSTANCE.getValue().booleanValue()) {
            findViewById(R.id.i4a).setVisibility(0);
            TextView textView = (TextView) findViewById(R.id._2if_res_0x7f0ab95f);
            if (C0C07.LLJJIJIL.LIZ().booleanValue()) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b84);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b85);
            }
            textView.setText(strLJJIII);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.i4a), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 480)));
        } else {
            findViewById(R.id.i4a).setVisibility(8);
        }
        this.roomContext = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        Switch r4 = (Switch) findViewById(R.id.tf1);
        if (r4 != null) {
            Boolean boolLIZ = C0C07.LLJJJ.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            r4.setChecked(boolLIZ.booleanValue());
        }
        View viewFindViewById = findViewById(R.id.tf5);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 481)));
        }
        SEND_GIFT_TO_LINKER_SETTING send_gift_to_linker_setting = SEND_GIFT_TO_LINKER_SETTING.INSTANCE;
        if (send_gift_to_linker_setting.getValue().LIZ && send_gift_to_linker_setting.getValue().LIZJ) {
            View viewFindViewById2 = findViewById(R.id.te7);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
            if (LIVE_SWITCH_GUEST_SEND_GIFT.INSTANCE.getValue().booleanValue() && ((HostEnv.LIZIZ() || HostEnv.LIZJ()) && (roomContext = this.roomContext) != null && (interfaceC1702306eoIsAnchor = roomContext.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue())) {
                ((ImageView) findViewById(R.id.te8)).setVisibility(0);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C297250BeC.LJIIJ(linkedHashMap);
                C297250BeC.LJIIL(linkedHashMap);
                linkedHashMap.put("request_page", "gift");
                linkedHashMap.put("pk_id", String.valueOf(((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolder().LJJJJLL()));
                linkedHashMap.put("is_in_pk", ProfileManager.VERSION);
                C297250BeC.LJIILIIL(Integer.valueOf(C267220ASn.LIZ()), linkedHashMap);
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audience_connection_profit_info_show", linkedHashMap, Room.class);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.te8), C05F3.LIZ(500L, new ALambdaS475S0200000_2((Map) linkedHashMap, (Map<String, String>) this, (PkWithAudienceSettingDialog) 6)));
            }
            View viewFindViewById3 = findViewById(R.id.tf1);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setClickable(false);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.tf2), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 482)));
        } else {
            View viewFindViewById4 = findViewById(R.id.te7);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(8);
            }
        }
        initAdminOperation();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkWithAudienceSettingDialog(Room room, Context context, FragmentActivity fragmentActivity, boolean z, boolean z2, int i, DataCenter dataCenter) {
        super(context);
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(context, "context");
        this.room = room;
        this.activity = fragmentActivity;
        this.mIsAnchor = z;
        this.isVertical = z2;
        this.position = i;
        this.mDataCenter = dataCenter;
        this.mCompositeDisposable = new CompositeDisposable();
        this.animationBgIn = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f01036a);
        this.animationBgOut = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f01036b);
        this.animationIn = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f01036c);
        this.animationOut = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f01036d);
        this.mSettingMap = new LinkedHashMap();
    }
}
