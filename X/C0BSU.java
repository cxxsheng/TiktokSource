package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS176S0000000_6;
import Y.AConsumerS31S0110000_6;
import Y.AConsumerS90S0100000_2;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS298S0100000_6;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.OpenPanelType;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.utils.PaidQueueUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.config.LinkPaymentConfig;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0BSU, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0BSU extends C0BW2<AbstractC293610BWa> {
    public static final /* synthetic */ int M = 0;
    public View A;
    public View B;
    public View C;
    public TextView D;
    public LinearLayout E;
    public ConstraintLayout F;
    public TextView G;
    public View H;
    public View I;
    public boolean K;
    public IRoom f;
    public ViewGroup g;
    public ViewGroup h;
    public Switch j;
    public Switch k;
    public Switch l;

    /* renamed from: m, reason: collision with root package name */
    public Switch f1395m;
    public Switch n;
    public View o;
    public View p;
    public View q;
    public View r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public View f1396t;
    public View u;
    public Switch v;
    public View w;
    public TextView x;
    public View y;
    public View z;

    /* renamed from: J, reason: collision with root package name */
    public final CompositeDisposable f1394J = new CompositeDisposable();
    public final LinkPaymentConfig L = C0Q6W.LJIILIIL();

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceSettingFragmentV2";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractAudienceSettingFragmentV2";
    }

    @Override // X.C0BW2
    public final float vV() {
        return 432.0f;
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return getString(R.string.__res_0x7f119ae7);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f1394J.dispose();
    }

    @Override // X.C0BW2
    public final View wV() {
        AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getContext(), null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoRTLImageView, new RelativeLayout.LayoutParams(C1621630sBy.LIZJ(32.0f), C1621630sBy.LIZJ(32.0f)));
        autoRTLImageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086d89));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS43S0100000_6(this, 123));
        LiveAccessibilityHelper.LIZIZ(autoRTLImageView, C1621630sBy.LJJIII(R.string.__res_0x7f119f3c), true);
        return autoRTLImageView;
    }

    public final void CV() {
        String str = this.L.paymentConfigSchema;
        if (!TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            map.put("paid_count", String.valueOf(C294920BaR.LIZLLL()));
            map.put("limit_time", String.valueOf(C294920BaR.LIZJ()));
            map.put("height", "483");
            String strLIZIZ = C1472005il.LIZIZ(str, map);
            boolean zHandle = ((IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class)).handle(getContext(), strLIZIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setting panel handle=");
            sb.append(zHandle);
            sb.append(" ");
            sb.append(strLIZIZ);
            ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
        }
        this.r.setVisibility(8);
        PluginProperty<Boolean> pluginProperty = C0C07.LJLJL;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1394J.add(RxBus.LIZJ().LIZIZ(C304610Bq4.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6(this, 79)));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        boolean z;
        int i;
        String strLJJIII;
        int i2;
        boolean z2;
        String str;
        int i3;
        int i4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3bbf, viewGroup, false);
        this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.owq);
        this.E = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pnu);
        this.F = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dq4);
        this.G = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2ur_res_0x7f0abb50);
        this.H = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pnv);
        this.j = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a6v);
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a6w);
        this.k = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zp5);
        this.l = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zqk);
        this.f1395m = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zp3);
        this.n = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zrh);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.akl);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zjc);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s6w);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s6z);
        this.s = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s89);
        this.f1396t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s7k);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s8__res_0x7f0a7e65);
        this.v = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a61);
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s7c);
        this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s7f);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s7d);
        this.I = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s7m);
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.history_bill_container);
        this.A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ov7);
        this.B = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a14);
        this.D = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a16);
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a15);
        this.f1395m.setChecked(C0C07.LJLJJLL.LIZ().booleanValue());
        this.k.setChecked(C0C07.LLFF.LIZ().booleanValue());
        this.l.setChecked(C0C07.LLJILJIL.LIZ().booleanValue());
        this.n.setChecked(C0C07.LJLJJI.LIZ().booleanValue());
        if (!C294890BaO.LJII() && !C0BSG.LIZ()) {
            z = false;
        } else {
            z = true;
        }
        if (C294920BaR.LJ()) {
            ConstraintLayout constraintLayout = this.F;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            constraintLayout.setVisibility(i3);
            this.E.setVisibility(8);
            TextView textView = this.G;
            if (C294890BaO.LJIIIIZZ()) {
                i4 = R.string.__res_0x7f11a97f;
            } else {
                i4 = R.string.__res_0x7f11a97e;
            }
            textView.setText(C1621630sBy.LJJIII(i4));
            PluginProperty<Boolean> pluginProperty = C0C07.LJLJLLL;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            if (!C0C07.LJLL.LIZ().booleanValue()) {
                this.I.setVisibility(0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.H, new ACListenerS43S0100000_6(this, 124));
        } else {
            LinearLayout linearLayout = this.E;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            linearLayout.setVisibility(i);
            this.F.setVisibility(8);
            this.q.setVisibility(0);
            if (C294890BaO.LJIIIIZZ()) {
                strLJJIII = C294890BaO.LIZJ();
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119f3d);
            }
            if (!C0C07.LJLJL.LIZ().booleanValue()) {
                this.r.setVisibility(0);
            }
            this.s.setText(strLJJIII);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f1396t, new ACListenerS43S0100000_6(this, 126));
            C0C62 c0c62LJFF = C309360Bxj.LJFF();
            if (c0c62LJFF != null) {
                if (c0c62LJFF.getOpenPanelType().getValue().intValue() == OpenPanelType.PAID_LINK_SETTING_PANEL.getValue() && C294890BaO.LJIIIIZZ()) {
                    CV();
                }
                c0c62LJFF.getOpenPanelType().setValue(Integer.valueOf(OpenPanelType.NONE.getValue()));
            }
            PluginProperty<Boolean> pluginProperty2 = C0C07.LJLLI;
            Boolean bool2 = Boolean.TRUE;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, bool2);
            this.B.setVisibility(0);
            this.D.setText(C294890BaO.LIZIZ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.C, new ACListenerS43S0100000_6(this, 125));
        }
        if (z) {
            C306940Btp.LJIIIZ(String.valueOf(this.f.getAnchorId()), String.valueOf(this.f.getId()));
        }
        PluginProperty<Integer> pluginProperty3 = C0C07.LLILZ;
        Integer numLIZ = pluginProperty3.LIZ();
        if (numLIZ == null || numLIZ.intValue() != 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s0h);
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s0i);
            Switch r1 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zqq);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            if (C0C07.LLIZLLLIL.LIZ().booleanValue()) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i2);
            if (pluginProperty3.LIZ().intValue() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            r1.setChecked(z2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r1, new CompoundButton.OnCheckedChangeListener() { // from class: X.0BSV
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                    C0BSU c0bsu = this.a;
                    View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    Boolean boolValueOf = Boolean.valueOf(z3);
                    PaidQueueUtilKt.LJ(c0bsu.f, boolValueOf.booleanValue(), c0bsu.f1394J);
                    if (view.getVisibility() == 0) {
                        view.setVisibility(8);
                    }
                    C294720Ba7.LJ(boolValueOf.booleanValue());
                }
            });
        }
        C0BV6.e.getClass();
        this.f1394J.add(C0BSZ.LIZ().Zk1().onValueChanged().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6(this, 80)));
        this.j.setClickable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ViewOnClickListenerC1274604s1(new AObjectS298S0100000_6(this, 1), 1000L));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(this.l, new C286310B3y(this));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(this.v, new CompoundButton.OnCheckedChangeListener() { // from class: X.0B1V
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) throws JSONException {
                C0BSU c0bsu = this.a;
                if (z3) {
                    c0bsu.w.setVisibility(0);
                    if (!C0C07.LJLJLJ.LIZ().booleanValue()) {
                        c0bsu.y.setVisibility(0);
                    }
                    String anchorId = c0bsu.f.getAnchorId();
                    String roomId = String.valueOf(c0bsu.f.getId());
                    Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
                    TalkRoomLogUtils.LJLIIL(Integer.valueOf(currentScene), null, linkedHashMap);
                    TalkRoomLogUtils.LJLJLLL(currentScene, linkedHashMap);
                    linkedHashMap.put("anchor_id", anchorId);
                    linkedHashMap.put("room_id", roomId);
                    linkedHashMap.put("shoot_way", "null");
                    MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_rechargeable_open", linkedHashMap, IRoom.class);
                    return;
                }
                c0bsu.getClass();
                HashMap map = new HashMap();
                map.put(Scene.SCENE_SERVICE, 4);
                JSONArray jSONArray = new JSONArray();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", 41);
                    jSONObject.put("value", 0);
                    jSONArray.put(jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("key", 42);
                    jSONObject2.put("value", 0);
                    jSONArray.put(jSONObject2);
                    map.put("incremental_update", jSONArray);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.fra.v2.int44", "upay1mod1set", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                CompositeDisposable compositeDisposable = c0bsu.f1394J;
                Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(c0bsu.f.getId(), map);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                compositeDisposable.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6(c0bsu, 81), new AConsumerS90S0100000_2(c0bsu, 14)));
                String anchorId2 = c0bsu.f.getAnchorId();
                String roomId2 = String.valueOf(c0bsu.f.getId());
                Intrinsics.checkNotNullParameter(anchorId2, "anchorId");
                Intrinsics.checkNotNullParameter(roomId2, "roomId");
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                int currentScene2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
                TalkRoomLogUtils.LJLIIL(Integer.valueOf(currentScene2), null, linkedHashMap2);
                TalkRoomLogUtils.LJLJLLL(currentScene2, linkedHashMap2);
                linkedHashMap2.put("anchor_id", anchorId2);
                linkedHashMap2.put("room_id", roomId2);
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_rechargeable_close", linkedHashMap2, IRoom.class);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(this.k, new C286320B3z(this));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(this.f1395m, new C0B40(this));
        if (C0Q6W.LLIILII().LIZ && C0Q6W.LLIILII().LIZIZ) {
            this.o.setVisibility(0);
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
            if (C0Q6W.LJLJLJ() && interfaceC1591810rPsLJIIJ != null && interfaceC1591810rPsLJIIJ.isAnchor().booleanValue()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.akm);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkMode();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
                TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
                linkedHashMap.put("request_page", "gift");
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_profit_info_show", linkedHashMap, IRoom.class);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS16S0200000_2(this, linkedHashMap, 80));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(this.n, new CompoundButton.OnCheckedChangeListener() { // from class: X.0B1U
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) throws JSONException {
                    int i5;
                    C0BSU c0bsu = this.a;
                    c0bsu.getClass();
                    HashMap map = new HashMap();
                    map.put(Scene.SCENE_SERVICE, 4);
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("key", 13);
                        if (z3) {
                            i5 = 1;
                        } else {
                            i5 = 2;
                        }
                        jSONObject.put("value", i5);
                        jSONArray.put(jSONObject);
                        map.put("incremental_update", jSONArray);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.fra.v2.int44", "lamcvie4", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    CompositeDisposable compositeDisposable = c0bsu.f1394J;
                    Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(c0bsu.f.getId(), map);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    compositeDisposable.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS31S0110000_6(c0bsu, z3, 3), new AConsumerS176S0000000_6(4)));
                }
            });
        } else {
            this.o.setVisibility(8);
        }
        if (C0Q6W.LJLLI() && C0Q6W.LJIILLIIL()) {
            this.p.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, new ACListenerS43S0100000_6(this, NitaOptAB.OPEN_ALL));
        } else {
            this.p.setVisibility(8);
        }
        boolean zIsChecked = this.j.isChecked();
        HashMap mapLIZIZ = C295190Bas.LIZIZ();
        if (zIsChecked) {
            str = ProfileManager.VERSION;
        } else {
            str = "2";
        }
        mapLIZIZ.put("connection_status", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_setup_banner_show", mapLIZIZ, IRoom.class);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
