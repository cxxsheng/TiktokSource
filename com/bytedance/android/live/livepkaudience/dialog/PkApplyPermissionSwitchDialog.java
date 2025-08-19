package com.bytedance.android.live.livepkaudience.dialog;

import X.AbstractC19783912Ly;
import X.C0B19;
import X.C0C07;
import X.C1637570sbg;
import X.C945080aal;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS27S0210000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS37S0210000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class PkApplyPermissionSwitchDialog extends CommonBottomDialog {
    public static final C0B19 Companion = new Object() { // from class: X.0B19
    };
    public boolean canCheckNeedApply;
    public boolean linkmicNeedApply;
    public CompositeDisposable mCompositeDisposable;
    public Room room;
    public int scene;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a60;
    }

    public final boolean getCanCheckNeedApply() {
        return this.canCheckNeedApply;
    }

    public final boolean getLinkmicNeedApply() {
        return this.linkmicNeedApply;
    }

    public final CompositeDisposable getMCompositeDisposable() {
        return this.mCompositeDisposable;
    }

    public final Room getRoom() {
        return this.room;
    }

    public final int getScene() {
        return this.scene;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mCompositeDisposable.dispose();
    }

    private final void initLinkByInviteSwitch() {
        findViewById(R.id.i72).setVisibility(0);
        Switch r2 = (Switch) findViewById(R.id.zqm);
        Boolean boolLIZ = C0C07.LLJJIJIIJIL.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        r2.setChecked(boolLIZ.booleanValue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) findViewById(R.id.zqm), new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.android.live.livepkaudience.dialog.PkApplyPermissionSwitchDialog.initLinkByInviteSwitch.1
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
                Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(PkApplyPermissionSwitchDialog.this.getRoom().getId(), (Map) objectRef.element);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                PkApplyPermissionSwitchDialog.this.getMCompositeDisposable().add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS37S0210000_6(objectRef, (Ref.ObjectRef<HashMap<String, Object>>) z, (boolean) PkApplyPermissionSwitchDialog.this, (PkApplyPermissionSwitchDialog) 3), 225), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(67), 225)));
            }
        });
    }

    public final void toggleNeedApplyState() {
        if (this.linkmicNeedApply) {
            ((ImageView) findViewById(R.id.m_s_res_0x7f0a5948)).setVisibility(0);
            ((ImageView) findViewById(R.id.m_c_res_0x7f0a5960)).setVisibility(8);
        } else {
            ((ImageView) findViewById(R.id.m_s_res_0x7f0a5948)).setVisibility(8);
            ((ImageView) findViewById(R.id.m_c_res_0x7f0a5960)).setVisibility(0);
        }
    }

    private final void initView() {
        if (this.scene == 1) {
            Switch r2 = (Switch) findViewById(R.id.zqk);
            Boolean boolLIZ = C0C07.LLJJ.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            r2.setChecked(boolLIZ.booleanValue());
            Boolean boolLIZ2 = C0C07.LLJJIJIL.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ2, "getValue(...)");
            this.linkmicNeedApply = boolLIZ2.booleanValue();
            toggleNeedApplyState();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) findViewById(R.id.zqk), new CompoundButton.OnCheckedChangeListener() { // from class: X.0B18
            /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.HashMap, java.util.Map] */
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? map = new HashMap();
                objectRef.element = map;
                map.put(Scene.SCENE_SERVICE, Integer.valueOf(this.a.getScene()));
                if (this.a.getScene() == 1) {
                    ((Map) objectRef.element).put("big_party_only_accept_follower_apply", Boolean.valueOf(z));
                    ((Map) objectRef.element).put("big_party_accept_need_verified", C0C07.LLJJIJIL.LIZ());
                }
                Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(this.a.getRoom().getId(), (Map) objectRef.element);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.a.getMCompositeDisposable().add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS27S0210000_6(objectRef, z, this.a, 2)));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.i3k), new ACListenerS40S0100000_2(this, 437));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.i3e), new ACListenerS40S0100000_2(this, 438));
        initLinkByInviteSwitch();
        toggleNeedApplyActionState();
    }

    public final void toggleNeedApplyActionState() {
        if (!C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
            this.canCheckNeedApply = true;
            findViewById(R.id.i3k).setAlpha(1.0f);
            findViewById(R.id.i3e).setAlpha(1.0f);
            toggleNeedApplyState();
            return;
        }
        this.canCheckNeedApply = false;
        findViewById(R.id.i3k).setAlpha(0.4f);
        findViewById(R.id.i3e).setAlpha(0.4f);
        ((ImageView) findViewById(R.id.m_s_res_0x7f0a5948)).setVisibility(8);
        ((ImageView) findViewById(R.id.m_c_res_0x7f0a5960)).setVisibility(8);
    }

    public final void setCanCheckNeedApply(boolean z) {
        this.canCheckNeedApply = z;
    }

    public final void setLinkmicNeedApply(boolean z) {
        this.linkmicNeedApply = z;
    }

    public final void setScene(int i) {
        this.scene = i;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    public final void setMCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.mCompositeDisposable = compositeDisposable;
    }

    public final void setRoom(Room room) {
        Intrinsics.checkNotNullParameter(room, "<set-?>");
        this.room = room;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.HashMap, java.util.Map] */
    public final void updateNeedApplySetting(boolean z) {
        if (!this.canCheckNeedApply) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? map = new HashMap();
        objectRef.element = map;
        map.put(Scene.SCENE_SERVICE, Integer.valueOf(this.scene));
        if (this.scene == 1) {
            ((Map) objectRef.element).put("big_party_accept_need_verified", Boolean.valueOf(z));
            ((Map) objectRef.element).put("big_party_only_accept_follower_apply", Boolean.valueOf(((CompoundButton) findViewById(R.id.zqk)).isChecked()));
        }
        Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(this.room.getId(), (Map) objectRef.element);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.mCompositeDisposable.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS27S0210000_6(objectRef, z, this, 3)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkApplyPermissionSwitchDialog(Room room, int i, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(context, "context");
        this.room = room;
        this.scene = i;
        this.mCompositeDisposable = new CompositeDisposable();
        this.canCheckNeedApply = true;
    }

    @JvmStatic
    public static final PkApplyPermissionSwitchDialog newInstance(Room room, int i, Context context) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(context, "context");
        return new PkApplyPermissionSwitchDialog(room, i, context);
    }
}
