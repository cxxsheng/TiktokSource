package com.bytedance.android.live.livepkaudience.dialog;

import X.C05F3;
import X.C0B1R;
import X.C0C07;
import X.C0C58;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C267220ASn;
import X.C295200Bat;
import X.C297250BeC;
import Y.AConsumerS5S0010000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Switch;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.ENABLE_GUEST_LINK_AUTO_SILENCE_SETTING;
import com.bytedance.android.livesdk.config.VideoTalkRoomLinkTypeUtils;
import com.bytedance.android.livesdk.config.link.VideoCameraABUtils;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.uicomponent.FlavorUtils;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class PkWithAudienceAVPermissionDialog extends CommonBottomDialog {
    public static final C0B1R Companion = new Object() { // from class: X.0B1R
    };
    public CompositeDisposable mCompositeDisposable;
    public final Map<String, Boolean> mSettingMap;
    public Room room;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a57;
    }

    public final CompositeDisposable getMCompositeDisposable() {
        return this.mCompositeDisposable;
    }

    public final Room getRoom() {
        return this.room;
    }

    private final void initView() {
        initLinkAutoSilenceSetting();
        initLinkVideoSetting();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        logSettingWhenChange();
        super.dismiss();
    }

    private final void saveSettingStatusWhenEnter() {
        Map<String, Boolean> map = this.mSettingMap;
        PluginProperty<Boolean> pluginProperty = C0C07.LLF;
        map.put(pluginProperty.getName(), pluginProperty.LIZ());
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mCompositeDisposable.dispose();
    }

    private final void initLinkAutoSilenceSetting() {
        if (ENABLE_GUEST_LINK_AUTO_SILENCE_SETTING.INSTANCE.getValue().booleanValue()) {
            openGuestLinkAutoSilence();
            return;
        }
        View viewFindViewById = findViewById(R.id.kax);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    private final void openGuestLinkAutoSilence() {
        View viewFindViewById = findViewById(R.id.kax);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        Switch r2 = (Switch) findViewById(R.id.zo7);
        if (r2 != null) {
            Boolean boolLIZ = C0C07.LLF.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            r2.setChecked(boolLIZ.booleanValue());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) findViewById(R.id.zo7), new CompoundButton.OnCheckedChangeListener() { // from class: X.0B1B
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws JSONException {
                int i;
                HashMap map = new HashMap();
                map.put(Scene.SCENE_SERVICE, 4);
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", 77);
                if (z) {
                    i = 1;
                } else {
                    i = 2;
                }
                jSONObject.put("value", i);
                jSONArray.put(jSONObject);
                map.put("incremental_update", jSONArray);
                Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(this.a.getRoom().getId(), map);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.a.getMCompositeDisposable().add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS5S0010000_6(z, 13)));
            }
        });
    }

    private final void logSettingWhenChange() {
        String str;
        for (Map.Entry<String, Boolean> entry : this.mSettingMap.entrySet()) {
            String key = entry.getKey();
            PluginProperty<Boolean> pluginProperty = C0C07.LLF;
            if (Intrinsics.areEqual(key, pluginProperty.getName()) && !Intrinsics.areEqual(entry.getValue(), pluginProperty.LIZ())) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119bf4);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                if (pluginProperty.LIZ().booleanValue()) {
                    str = "on";
                } else {
                    str = "off";
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C297250BeC.LJIIIIZZ(linkedHashMap);
                C297250BeC.LJIIL(linkedHashMap);
                C297250BeC.LJIIJ(linkedHashMap);
                linkedHashMap.put("play_mode", C295200Bat.LIZ());
                linkedHashMap.put("switch_name", strLJJIII);
                linkedHashMap.put("action_type", str);
                C297250BeC.LJIILIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), linkedHashMap);
                C2359291HGy.LIZLLL().sendLog("livesdk_ktv_anchor_live_manage", linkedHashMap, Room.class);
            } else {
                ALogger.i("PkWithAudienceAVPermissionDialog", "no setting change");
            }
        }
        this.mSettingMap.clear();
    }

    private final void initLinkVideoSetting() {
        boolean z;
        final int iLIZ = C267220ASn.LIZ();
        if (VideoCameraABUtils.isSupportCamera(true, C0C58.LJIIL().LJJIIZ)) {
            findViewById(R.id.c00).setVisibility(0);
            Switch r1 = (Switch) findViewById(R.id.zn4);
            Boolean boolLIZ = LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            r1.setChecked(boolLIZ.booleanValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) findViewById(R.id.zn4), new CompoundButton.OnCheckedChangeListener() { // from class: X.0B1P
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) throws JSONException {
                    String str;
                    HashMap map = new HashMap();
                    map.put("live_type", "video_live");
                    if (z2) {
                        str = "on";
                    } else {
                        str = "off";
                    }
                    map.put("button_type", str);
                    C297250BeC.LJIILIIL(Integer.valueOf(iLIZ), map);
                    int i = 1;
                    C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audience_connection_camera_permit_click", map, Room.class);
                    if (!z2) {
                        ((Switch) this.findViewById(R.id.zn6)).setChecked(false);
                    }
                    HashMap map2 = new HashMap();
                    map2.put(Scene.SCENE_SERVICE, 4);
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", 33);
                    if (!z2) {
                        i = 2;
                    }
                    jSONObject.put("value", i);
                    jSONArray.put(jSONObject);
                    map2.put("incremental_update", jSONArray);
                    Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(this.getRoom().getId(), map2);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    this.getMCompositeDisposable().add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS5S0010000_6(z2, 11)));
                }
            });
            findViewById(R.id.ftu).setVisibility(8);
            FlavorUtils.Companion companion = FlavorUtils.Companion;
            if (!companion.isDylite() && !companion.isDouyin()) {
                z = false;
            } else {
                z = true;
            }
            if (VideoTalkRoomLinkTypeUtils.checkAll(iLIZ, z)) {
                findViewById(R.id.ftu).setVisibility(0);
                findViewById(R.id.zn6).setClickable(false);
                Switch r12 = (Switch) findViewById(R.id.zn6);
                Boolean boolLIZ2 = LiveInfraPluginProperties.LIVE_BIG_PARTY_AUDIENCE_DEFAULT_OPEN_VIDEO.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ2, "getValue(...)");
                r12.setChecked(boolLIZ2.booleanValue());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.zn7), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 475)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) findViewById(R.id.zn6), new CompoundButton.OnCheckedChangeListener() { // from class: X.0B1O
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) throws JSONException {
                        int i;
                        HashMap map = new HashMap();
                        map.put(Scene.SCENE_SERVICE, 4);
                        JSONArray jSONArray = new JSONArray();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("key", 52);
                        if (z2) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        jSONObject.put("value", i);
                        jSONArray.put(jSONObject);
                        map.put("incremental_update", jSONArray);
                        Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(this.getRoom().getId(), map);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        this.getMCompositeDisposable().add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS5S0010000_6(z2, 12)));
                        HashMap map2 = new HashMap();
                        map2.put("button_type", String.valueOf(((CompoundButton) this.findViewById(R.id.zn6)).isChecked()));
                        C297250BeC.LJIIJJI(iLIZ, map2);
                        C297250BeC.LJIIIZ(Integer.valueOf(iLIZ), map2);
                        C297250BeC.LJIILIIL(Integer.valueOf(iLIZ), map2);
                        C2359291HGy.LIZLLL().sendLog("livesdk_guest_auto_video_button_click", map2, Room.class);
                    }
                });
                if (!((CompoundButton) findViewById(R.id.zn4)).isChecked()) {
                    ((Switch) findViewById(R.id.zn6)).setChecked(false);
                }
                HashMap map = new HashMap();
                map.put("button_type", String.valueOf(((CompoundButton) findViewById(R.id.zn6)).isChecked()));
                C297250BeC.LJIIJJI(iLIZ, map);
                C297250BeC.LJIIIZ(Integer.valueOf(iLIZ), map);
                C297250BeC.LJIILIIL(Integer.valueOf(iLIZ), map);
                C2359291HGy.LIZLLL().sendLog("livesdk_guest_auto_video_button_show", map, Room.class);
                return;
            }
            return;
        }
        findViewById(R.id.c00).setVisibility(8);
        findViewById(R.id.ftu).setVisibility(8);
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
        super.onCreate(bundle);
        initView();
        saveSettingStatusWhenEnter();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkWithAudienceAVPermissionDialog(Room room, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(context, "context");
        this.room = room;
        this.mSettingMap = new LinkedHashMap();
        this.mCompositeDisposable = new CompositeDisposable();
    }

    @JvmStatic
    public static final PkWithAudienceAVPermissionDialog newInstance(Room room, Context context) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(context, "context");
        return new PkWithAudienceAVPermissionDialog(room, context);
    }
}
