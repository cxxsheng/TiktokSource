package X;

import android.content.Context;
import android.os.Message;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451960nmJ extends LinearLayout implements WeakHandler.IHandler, Observer<KVData> {

    /* renamed from: m, reason: collision with root package name */
    public static final int f3355m;
    public static int n;
    public static int o;
    public ImageView a;
    public LinearLayout b;
    public LinearLayout c;
    public TextView d;
    public Long e;
    public final WeakHandler f;
    public FragmentActivity g;
    public DataCenter h;
    public final Fragment i;
    public RecyclerView j;
    public C08U8 k;
    public InterfaceC1451940nmH l;

    private int getLayoutId() {
        return R.layout.__res_0x7f0d427c;
    }

    public int getIconHeight() {
        return this.a.getHeight();
    }

    public int getIconWidth() {
        return C1621630sBy.LIZJ(36.0f);
    }

    public final boolean LIZIZ() {
        Fragment fragment;
        FragmentActivity fragmentActivity = this.g;
        if (fragmentActivity != null && !fragmentActivity.isFinishing() && !this.g.isDestroyed() && (fragment = this.i) != null && !fragment.isDetached()) {
            return true;
        }
        return false;
    }

    static {
        int i;
        int i2;
        C078B c078b = C078B.LIZ;
        if (c078b.getValue().booleanValue()) {
            i = 42;
        } else {
            i = 36;
        }
        f3355m = i;
        if (c078b.getValue().booleanValue()) {
            i2 = 3;
        } else {
            i2 = 2;
        }
        n = (i2 * 52) + 74;
        o = 100;
    }

    public final void LIZ() {
        int i;
        C08U8 c08u8 = this.k;
        if (c08u8 == null) {
            ALogger.e("FloatWindow#LiveGameControlView", "computeControlViewWH mMenuListAdapter is null");
            return;
        }
        int size = c08u8.LLLLJI().size();
        int i2 = size / 4;
        if (size % 4 == 0) {
            i = 0;
        } else {
            i = 1;
        }
        int iMin = (Math.min(size, 4) * 52) + 20;
        int i3 = ((i2 + i) * 54) + 16;
        n = iMin + 54;
        o = i3 + 30;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.j.getLayoutParams();
        layoutParams.width = C1621630sBy.LIZJ(iMin);
        layoutParams.height = C1621630sBy.LIZJ(i3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams);
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 10) {
            this.c.setVisibility(8);
        }
    }

    public void setMsgBtnActive(boolean z) {
        C08U8 c08u8 = this.k;
        if (c08u8 != null) {
            c08u8.LLLLLIL(new C08UB(0, z));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        KVData kVData = (KVData) obj;
        if (LIZIZ() && kVData != null && kVData.getData() != null && this.h != null) {
            int i = 8;
            if (!"data_live_anchor_game_promote_float_window_status".equals(kVData.getKey())) {
                if ("data_live_anchor_game_play_together_window_status".equals(kVData.getKey())) {
                    i = 16;
                } else {
                    return;
                }
            }
            LIZJ(i, ((Boolean) kVData.getData()).booleanValue());
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.wi.liv217", "com_bytedance_android_live_broadcast_bgbroadcast_game_window_LiveGameControlView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setControlViewMenuListener(InterfaceC1451940nmH interfaceC1451940nmH) {
        this.l = interfaceC1451940nmH;
        if (LIZIZ()) {
            DataCenter dataCenterCreate = DataCenter.create(ViewModelProviders.of(this.i), this.i);
            this.h = dataCenterCreate;
            if (dataCenterCreate != null) {
                Boolean bool = Boolean.FALSE;
                LIZJ(8, ((Boolean) dataCenterCreate.get("data_live_anchor_game_promote_float_window_status", (String) bool)).booleanValue());
                this.h.observeForever("data_live_anchor_game_promote_float_window_status", this);
                LIZJ(16, ((Boolean) this.h.get("data_live_anchor_game_play_together_window_status", (String) bool)).booleanValue());
                this.h.observeForever("data_live_anchor_game_play_together_window_status", this);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1451960nmJ(Context context, InterfaceC1452000nmN interfaceC1452000nmN) {
        super(context);
        this.e = 0L;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "LiveGameControlView_<init>_mHandler");
        this.f = weakHandler;
        this.k = null;
        this.l = null;
        if (interfaceC1452000nmN instanceof Fragment) {
            this.i = (Fragment) interfaceC1452000nmN;
        }
        if (context instanceof FragmentActivity) {
            this.g = (FragmentActivity) context;
        }
        LinearLayout.inflate(getContext(), getLayoutId(), this);
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ao2);
        this.j = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e0__res_0x7f0a24ae);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s5f);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s5e);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_icon);
        if (((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).isHotsoonR()) {
            this.a.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f086a27));
        }
        this.k = new C08U8(new C1451950nmI(this));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 4);
        this.j.setAdapter(this.k);
        this.j.setLayoutManager(gridLayoutManager);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C08UB(0, true));
        arrayList.add(new C08UB(2, false));
        arrayList.add(new C08UB(32, false));
        if (C078B.LIZ.getValue().booleanValue()) {
            arrayList.add(new C08UB(4, true));
            HashMap map = new HashMap();
            map.put("is_anchor", ProfileManager.VERSION);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_suspend_button_show", map, Room.class, C274780Aj3.class);
        }
        C08U8 c08u8 = this.k;
        c08u8.getClass();
        c08u8.LLLLL(arrayList);
        C1451950nmI c1451950nmI = (C1451950nmI) c08u8.a;
        c1451950nmI.LIZ.LIZ();
        C08U8 c08u82 = c1451950nmI.LIZ.k;
        if (c08u82 != null) {
            int iMin = Math.min(c08u82.LLLLJI().size(), 4);
            GridLayoutManager gridLayoutManager2 = (GridLayoutManager) c1451950nmI.LIZ.j.getLayoutManager();
            if (gridLayoutManager2.getSpanCount() != iMin) {
                gridLayoutManager2.setSpanCount(iMin);
                c1451950nmI.LIZ.k.notifyDataSetChanged();
            }
        }
        InterfaceC1451940nmH interfaceC1451940nmH = c1451950nmI.LIZ.l;
        if (interfaceC1451940nmH != null) {
            interfaceC1451940nmH.LIZJ();
        } else {
            ALogger.i("FloatWindow#LiveGameControlView", "onMenuSizeChanged but listener is null");
        }
        c08u8.notifyDataSetChanged();
    }

    public final void LIZJ(int i, boolean z) throws JSONException {
        boolean z2;
        RoomContext roomContextLIZ;
        if (this.k == null) {
            ALogger.e("FloatWindow#LiveGameControlView", "manageDynamicMenu mMenuListAdapter is null");
            return;
        }
        DataCenter dataCenter = this.h;
        Object obj = GeckoXAdapter.INVALID_BUCKET_ID;
        if (dataCenter != null) {
            obj = dataCenter.get("data_live_anchor_game_promote_status", GeckoXAdapter.INVALID_BUCKET_ID);
        }
        if (z) {
            boolean zLLLLLIL = this.k.LLLLLIL(new C08UB(i, false));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("manageDynamicMenu menuType=");
            sb.append(i);
            sb.append(", extStatusToShow=");
            sb.append(z);
            sb.append(", isInserted=");
            sb.append(zLLLLLIL);
            ALogger.i("FloatWindow#LiveGameControlView", StringBuilderCache.release(sb));
            if (i == 8 && zLLLLLIL) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("anchor_status", obj);
                    RoomContext.R9.getClass();
                    if (C04YG.LIZ(0L, null) != null && (roomContextLIZ = C04YG.LIZ(0L, null)) != null && roomContextLIZ.Yl1() != null) {
                        jSONObject.put("live_type", roomContextLIZ.Yl1().getValue());
                    }
                    jSONObject.put("anchor_id", ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr());
                    jSONObject.put("enter_from", "float_ball");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.wi.liv217", "gext6", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                C0B0G.LIZ(LivePhotoEditExperiments.DEFAULT, jSONObject);
                return;
            }
            return;
        }
        C08U8 c08u8 = this.k;
        Iterator<C08UB> it = c08u8.LLLLJI().iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next().LIZ == i) {
                    break;
                } else {
                    i2++;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("removeMenuItem findIndex=");
        sb2.append(i2);
        sb2.append(", menuTyp=");
        sb2.append(i);
        ALogger.i("LiveGameControlMenuListAdapter", StringBuilderCache.release(sb2));
        if (i2 > 0) {
            c08u8.LLLLJI().remove(i2);
            ((C1451950nmI) c08u8.a).LIZ(i, false);
            c08u8.notifyItemRemoved(i2);
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("manageDynamicMenu menuType=");
        sb3.append(i);
        sb3.append(", extStatusToShow=");
        sb3.append(z);
        sb3.append(", isRemoved=");
        sb3.append(z2);
        ALogger.i("FloatWindow#LiveGameControlView", StringBuilderCache.release(sb3));
        if (i == 8) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GAME_PROMOTE_SHOWN_BEFORE_FLOAT_HIDDEN;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            if (z2) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("anchor_status", obj);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.bg.gam.wi.liv217", "man4dymen1", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                C0B0G.LIZ(506, jSONObject2);
            }
        } else if (i == 16) {
            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_GAME_PLAY_TOGETHER_SHOWN_BEFORE_FLOAT_HIDDEN;
            Boolean bool2 = Boolean.FALSE;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, bool2);
        }
        if (LivePluginProperties.LIVE_GAME_MSG_ENABLED.LIZ().booleanValue()) {
            PluginProperty<Integer> pluginProperty3 = LivePluginProperties.LIVE_GAME_MSG_STATE;
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, 0);
        }
    }
}
