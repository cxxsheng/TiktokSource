package X;

import X.AbstractC19783912Ly;
import X.C0B1C;
import X.C1637570sbg;
import X.C945080aal;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS27S0210000_6;
import Y.AConsumerS94S0100000_6;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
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
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0B1C, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B1C extends C0BSY {
    public static final /* synthetic */ int o = 0;
    public View g;
    public ViewGroup h;
    public IRoom j;
    public int k;
    public boolean n;
    public Map<Integer, View> f = new LinkedHashMap();
    public final CompositeDisposable l = new CompositeDisposable();

    /* renamed from: m, reason: collision with root package name */
    public boolean f1369m = true;

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/linkpanel/fragment/ApplyPermissionSwitchFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ApplyPermissionSwitchFragment";
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return "";
    }

    @Override // X.C0BW2
    public final float vV() {
        return 432.0f;
    }

    public final View CV() {
        View view = this.g;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoot");
        return null;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        this.l.dispose();
    }

    @Override // X.C0BW2
    public final ViewGroup zV() {
        ViewGroup viewGroup = this.h;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            return null;
        }
        return viewGroup;
    }

    public final boolean EV() {
        if (((Boolean) C0Q6W.LLF.getValue(null, C0Q6W.LIZ[99])).booleanValue() && this.k != 3) {
            return true;
        }
        return false;
    }

    public final void FV() {
        if (EV() && C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
            this.f1369m = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.i3k).setAlpha(0.4f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.i3e).setAlpha(0.4f);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.m_s_res_0x7f0a5948)).setVisibility(8);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.m_c_res_0x7f0a5960)).setVisibility(8);
            return;
        }
        this.f1369m = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.i3k).setAlpha(1.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.i3e).setAlpha(1.0f);
        GV();
    }

    public final void GV() {
        if (this.n) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.m_s_res_0x7f0a5948)).setVisibility(0);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.m_c_res_0x7f0a5960)).setVisibility(8);
        } else {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.m_s_res_0x7f0a5948)).setVisibility(8);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.m_c_res_0x7f0a5960)).setVisibility(0);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.f).get(Integer.valueOf(R.id.zqk));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zqk)) != null) {
                this.f.put(Integer.valueOf(R.id.zqk), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.HashMap] */
    public final void HV(boolean z) {
        if (!this.f1369m) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? map = new HashMap();
        objectRef.element = map;
        map.put(Scene.SCENE_SERVICE, Integer.valueOf(this.k));
        int i = this.k;
        if (i != 1) {
            if (i == 3) {
                ((Map) objectRef.element).put("audio_chat_accept_need_verified", Boolean.valueOf(z));
                ((Map) objectRef.element).put("audio_chat_only_accept_follower_apply", Boolean.valueOf(((CompoundButton) _$_findCachedViewById(R.id.zqk)).isChecked()));
            }
        } else {
            ((Map) objectRef.element).put("big_party_accept_need_verified", Boolean.valueOf(z));
            ((Map) objectRef.element).put("big_party_only_accept_follower_apply", Boolean.valueOf(((CompoundButton) _$_findCachedViewById(R.id.zqk)).isChecked()));
        }
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        IRoom iRoom = this.j;
        if (iRoom == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            iRoom = null;
        }
        Single<AbstractC19783912Ly> singleUpdateSetting = linkApi.updateSetting(iRoom.getId(), (Map) objectRef.element);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.l.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS27S0210000_6(objectRef, z, this, 0)));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i = 0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39bc, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ViewGroup viewGroup2 = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3a35, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup3 = (ViewGroup) viewInflate;
        Intrinsics.checkNotNullParameter(viewGroup3, "<set-?>");
        this.h = viewGroup3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.aor), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 179)));
        ViewGroup viewGroup4 = this.h;
        if (viewGroup4 != null) {
            viewGroup2 = viewGroup4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.vz6)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b89));
        int i2 = this.k;
        if (i2 != 1) {
            if (i2 == 3) {
                Switch r1 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zqk);
                Boolean boolLIZ = C0C07.LLFII.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                r1.setChecked(boolLIZ.booleanValue());
                Boolean boolLIZ2 = C0C07.LLFFF.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ2, "getValue(...)");
                this.n = boolLIZ2.booleanValue();
                GV();
            }
        } else {
            Switch r12 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zqk);
            Boolean boolLIZ3 = C0C07.LLJJ.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ3, "getValue(...)");
            r12.setChecked(boolLIZ3.booleanValue());
            Boolean boolLIZ4 = C0C07.LLJJIJIL.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ4, "getValue(...)");
            this.n = boolLIZ4.booleanValue();
            GV();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zqk), new CompoundButton.OnCheckedChangeListener() { // from class: X.0B1A
            /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.HashMap] */
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? map = new HashMap();
                objectRef.element = map;
                map.put(Scene.SCENE_SERVICE, Integer.valueOf(this.a.k));
                int i3 = this.a.k;
                if (i3 != 1) {
                    if (i3 == 3) {
                        ((Map) objectRef.element).put("audio_chat_only_accept_follower_apply", Boolean.valueOf(z));
                        ((Map) objectRef.element).put("audio_chat_accept_need_verified", C0C07.LLFFF.LIZ());
                    }
                } else {
                    ((Map) objectRef.element).put("big_party_only_accept_follower_apply", Boolean.valueOf(z));
                    ((Map) objectRef.element).put("big_party_accept_need_verified", C0C07.LLJJIJIL.LIZ());
                }
                LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
                IRoom iRoom = this.a.j;
                if (iRoom == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                    iRoom = null;
                }
                Single<AbstractC19783912Ly> singleUpdateSetting = linkApi.updateSetting(iRoom.getId(), (Map) objectRef.element);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.a.l.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS27S0210000_6(objectRef, z, this.a, 1)));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.i3k), new ACListenerS40S0100000_2(this, 387));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.i3e), new ACListenerS40S0100000_2(this, 388));
        if (LinkPanelUtilKt.LJJIIJZLJL() || LinkPanelUtilKt.LJJIIJ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.i72);
            if (!EV()) {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
            Switch r13 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zqm);
            Boolean boolLIZ5 = C0C07.LLJJIJIIJIL.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ5, "getValue(...)");
            r13.setChecked(boolLIZ5.booleanValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zqm), new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.android.live.liveinteract.linkpanel.fragment.ApplyPermissionSwitchFragment$initLinkByInviteSwitch$1
                /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.HashMap] */
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws JSONException {
                    int i3;
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    ?? map = new HashMap();
                    objectRef.element = map;
                    map.put(Scene.SCENE_SERVICE, 4);
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", 40);
                    if (z) {
                        i3 = 1;
                    } else {
                        i3 = 2;
                    }
                    jSONObject.put("value", i3);
                    jSONArray.put(jSONObject);
                    ((Map) objectRef.element).put("incremental_update", jSONArray);
                    LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
                    IRoom iRoom = this.a.j;
                    if (iRoom == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("room");
                        iRoom = null;
                    }
                    Single<AbstractC19783912Ly> singleUpdateSetting = linkApi.updateSetting(iRoom.getId(), (Map) objectRef.element);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    this.a.l.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS37S0210000_6(objectRef, (Ref.ObjectRef<HashMap<String, Object>>) z, (boolean) this.a, (C0B1C) 0), 99), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(58), 99)));
                }
            });
        }
        FV();
        return CV();
    }
}
