package com.bytedance.android.live.liveinteract.videotalk.dialog;

import X.AbstractC19783912Ly;
import X.C0C07;
import X.C0C5M;
import X.C0C62;
import X.C0CCE;
import X.C1637570sbg;
import X.C309360Bxj;
import X.C313420CAf;
import X.C945080aal;
import X.InterfaceC1702406ep;
import X.InterfaceC309910Byc;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.Switch;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS37S0210000_6;
import kotlin.jvm.internal.ALambdaS77S0110000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class VideoTalkIntegrationPanelDailog extends CommonStandardBottomDialog {
    public DataCenter dataCenter;
    public CompositeDisposable mCompositeDisposable;
    public IRoom room;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d391b;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final CompositeDisposable getMCompositeDisposable() {
        return this.mCompositeDisposable;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.mCompositeDisposable.dispose();
    }

    public final boolean checkVideoTalkIntegrationCloseEnsure() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        int i;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        C0C62 c0c62LJIIIIZZ = C309360Bxj.LJIIIIZZ(Long.valueOf(this.room.getRoomId()), null);
        if (c0c62LJIIIIZZ != null && (interfaceC1702406epLLIIZ = c0c62LJIIIIZZ.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && ((i = c0c5mLJJIII.LIZ) == 8 || i == 12)) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null && (linkUserInfoCenter = interfaceC309910BycLIZ.getLinkUserInfoCenter()) != null && linkUserInfoCenter.LIZJ() > 0) {
                return true;
            }
        }
        return false;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
        this.dataCenter = dataCenter;
    }

    public final void setMCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.mCompositeDisposable = compositeDisposable;
    }

    public final void setRoom(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<set-?>");
        this.room = iRoom;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.HashMap, java.util.Map] */
    public final void updateIntegrationSetting(boolean z) {
        int i;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? map = new HashMap();
        objectRef.element = map;
        map.put(Scene.SCENE_SERVICE, 4);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", 61);
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        jSONObject.put("value", i);
        jSONArray.put(jSONObject);
        ((Map) objectRef.element).put("incremental_update", jSONArray);
        Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(this.room.getId(), (Map) objectRef.element);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.mCompositeDisposable.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS37S0210000_6(objectRef, (Ref.ObjectRef<HashMap<String, Object>>) z, (boolean) this, (VideoTalkIntegrationPanelDailog) 2), 187), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(65), 187)));
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Object obj;
        Object obj2;
        super.onCreate(bundle);
        Switch r1 = (Switch) findViewById(R.id.zpk);
        Boolean boolLIZ = LiveInfraPluginProperties.VIDEO_TALK_ANCHOR_ENABLE_INTEGRATION_LINK.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        r1.setChecked(boolLIZ.booleanValue());
        Switch r12 = (Switch) findViewById(R.id.zqm);
        Boolean boolLIZ2 = C0C07.LLJJIJIIJIL.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ2, "getValue(...)");
        r12.setChecked(boolLIZ2.booleanValue());
        Switch r13 = (Switch) findViewById(R.id.zql);
        Boolean boolLIZ3 = C0C07.LLJJ.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ3, "getValue(...)");
        r13.setChecked(boolLIZ3.booleanValue());
        if (((CompoundButton) findViewById(R.id.zpk)).isChecked()) {
            findViewById(R.id.i72).setVisibility(0);
            findViewById(R.id.i3n).setVisibility(0);
        } else {
            findViewById(R.id.i72).setVisibility(4);
            findViewById(R.id.i3n).setVisibility(4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) findViewById(R.id.zpk), new CompoundButton.OnCheckedChangeListener() { // from class: X.0B1W
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (this.a.checkVideoTalkIntegrationCloseEnsure() && !z) {
                    C0BVD c0bvdLIZ = C0BVD.LIZ();
                    Context context = this.a.getContext();
                    c0bvdLIZ.getClass();
                    LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
                    builder.LIZ.LJIIJJI = false;
                    builder.LJI(R.string.__res_0x7f11b23b);
                    builder.LJFF(R.string.__res_0x7f11b23a);
                    builder.LIZIZ(0, R.string.__res_0x7f11b239, new ACListenerS535S0100000_6(this.a, 37));
                    builder.LIZIZ(1, R.string.__res_0x7f11b238, new ACListenerS535S0100000_6(this.a, 38));
                    builder.LJII();
                    return;
                }
                if (z) {
                    this.a.findViewById(R.id.i72).setVisibility(0);
                    this.a.findViewById(R.id.i3n).setVisibility(0);
                } else {
                    this.a.findViewById(R.id.i72).setVisibility(4);
                    this.a.findViewById(R.id.i3n).setVisibility(4);
                    this.a.getDataCenter().lambda$put$1("data_room_video_talk_log_over_for_over_path", "audience_link_setting");
                    InterfaceC309910Byc.n2.getClass();
                    InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ != null) {
                        interfaceC309910BycLIZ.finishVideoTalk("stop_normally");
                    }
                }
                this.a.updateIntegrationSetting(z);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) findViewById(R.id.zqm), new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkIntegrationPanelDailog.onCreate.2
            /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.HashMap, java.util.Map] */
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws JSONException {
                int i;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? map = new HashMap();
                objectRef.element = map;
                map.put(Scene.SCENE_SERVICE, 4);
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", 40);
                if (z) {
                    i = 1;
                } else {
                    i = 2;
                }
                jSONObject.put("value", i);
                jSONArray.put(jSONObject);
                ((Map) objectRef.element).put("incremental_update", jSONArray);
                Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(VideoTalkIntegrationPanelDailog.this.getRoom().getId(), (Map) objectRef.element);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                VideoTalkIntegrationPanelDailog.this.getMCompositeDisposable().add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS37S0210000_6(objectRef, (Ref.ObjectRef<HashMap<String, Object>>) z, (boolean) VideoTalkIntegrationPanelDailog.this, (VideoTalkIntegrationPanelDailog) 1), 187), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(63), 187)));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) findViewById(R.id.zql), new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkIntegrationPanelDailog.onCreate.3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws JSONException {
                HashMap map = new HashMap();
                int i = 1;
                map.put(Scene.SCENE_SERVICE, 1);
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", 10);
                if (!z) {
                    i = 2;
                }
                jSONObject.put("value", i);
                jSONArray.put(jSONObject);
                map.put("incremental_update", jSONArray);
                map.put("big_party_accept_need_verified", C0C07.LLJJIJIL.LIZ());
                map.put("big_party_only_accept_follower_apply", Boolean.valueOf(z));
                Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(VideoTalkIntegrationPanelDailog.this.getRoom().getId(), map);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                VideoTalkIntegrationPanelDailog.this.getMCompositeDisposable().add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS77S0110000_6(z, VideoTalkIntegrationPanelDailog.this, 17), 187), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(64), 187)));
            }
        });
        boolean zIsChecked = ((CompoundButton) findViewById(R.id.zpk)).isChecked();
        boolean zIsChecked2 = ((CompoundButton) findViewById(R.id.zql)).isChecked();
        boolean zIsChecked3 = ((CompoundButton) findViewById(R.id.zqm)).isChecked();
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LLFF(linkedHashMap);
        String str = ProfileManager.VERSION;
        if (!zIsChecked) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_guest_apply_allowed", obj);
        if (!zIsChecked2) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_fans_only", obj2);
        if (!zIsChecked3) {
            str = "0";
        }
        linkedHashMap.put("is_invite_only", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_link_setting_change_show", linkedHashMap, IRoom.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTalkIntegrationPanelDailog(Context context, IRoom room, DataCenter dataCenter) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.room = room;
        this.dataCenter = dataCenter;
        this.mCompositeDisposable = new CompositeDisposable();
    }
}
