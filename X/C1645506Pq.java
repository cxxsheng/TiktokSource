package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.LiveAdTrackUtil;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.06Pq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1645506Pq implements C078W, Observer<KVData> {
    public final Context a;
    public Room b;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final ExtendedToolbarButton LIZ() {
        ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.COMMERCE_MORE.extended();
        Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
        return extendedToolbarButtonExtended;
    }

    public C1645506Pq(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1645506Pq.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 436063305 && key.equals("DATA_AUDIENCE_COMMERCE_MORE_SHOW")) {
            Boolean bool = (Boolean) kVData.getData(Boolean.FALSE);
            if (bool != null && bool.booleanValue()) {
                C1673506aA.LIZJ().LIZ(LIZ());
            } else {
                C1673506aA.LIZJ().LJ(LIZ());
            }
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        dataCenter.removeObserver(this);
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Room room;
        InterfaceC1162204Zt<Map<ExtendedToolbarButton, Function0<View>>> interfaceC1162204ZtZk1;
        Map<ExtendedToolbarButton, Function0<View>> value;
        Function0<View> function0;
        View viewInvoke;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (((Boolean) dataCenter.get("DATA_AUDIENCE_COMMERCE_MORE_SHOW", (String) Boolean.FALSE)).booleanValue()) {
            C1673506aA.LIZJ().LIZ(LIZ());
        } else {
            C1673506aA.LIZJ().LJ(LIZ());
        }
        IRoom room2 = DataCenterExtensionsKt.common(dataCenter).getRoom();
        if (room2 instanceof Room) {
            room = (Room) room2;
        } else {
            room = null;
        }
        this.b = room;
        C1641106Ny.f.getClass();
        C1641106Ny c1641106NyLIZ = C1555905wI.LIZ(dataCenter);
        if (c1641106NyLIZ != null && (interfaceC1162204ZtZk1 = c1641106NyLIZ.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null && (function0 = value.get(LIZ())) != null && (viewInvoke = function0.invoke()) != null) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            viewGroup.addView(viewInvoke);
        }
        dataCenter.observe("DATA_AUDIENCE_COMMERCE_MORE_SHOW", this, true);
    }

    public static void LIZIZ(C1645506Pq c1645506Pq, View view) throws JSONException {
        Room room;
        IHostCommerceServiceLive iHostCommerceServiceLiveLIZJ;
        Room room2;
        String idString;
        String idString2;
        c1645506Pq.getClass();
        String simpleName = null;
        if (LiveFlavorUtils.isDouyin && (room2 = c1645506Pq.b) != null) {
            if (DouPlusUtil.LIZJ(null) && room2.author() != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    IUser iUserAuthor = room2.author();
                    if (iUserAuthor != null) {
                        idString2 = iUserAuthor.getIdString();
                    } else {
                        idString2 = null;
                    }
                    jSONObject.put("anchor_id", idString2);
                    jSONObject.put("room_id", String.valueOf(room2.getId()));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.r.com85.com2.too10", "rwro", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                C18452074l.LJFF(jSONObject);
                ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                Mob.Extra extraObtain = Mob.Extra.obtain();
                extraObtain.putAdExtra(jSONObject);
                extraObtain.putAll(DouPlusUtil.LJ(null));
                iLiveDouPlusService.logEvent(true, "live_ad", "slidecart_click", extraObtain.map());
            }
            if (DouPlusUtil.LIZLLL(null) && room2.author() != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    IUser iUserAuthor2 = room2.author();
                    if (iUserAuthor2 != null) {
                        idString = iUserAuthor2.getIdString();
                    } else {
                        idString = null;
                    }
                    jSONObject2.put("anchor_id", idString);
                    jSONObject2.put("room_id", String.valueOf(room2.getId()));
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.r.com85.com2.too10", "rwro", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                C18452074l.LJFF(jSONObject2);
                ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                Mob.Extra extraObtain2 = Mob.Extra.obtain();
                extraObtain2.putAdExtra(jSONObject2);
                extraObtain2.putAll(DouPlusUtil.LJFF(null));
                iLiveDouPlusService2.logEvent(true, "live_ad", "slidecart_click", extraObtain2.map());
                LiveAdTrackUtil.trackAutoEnterAdClickEvent(null, jSONObject2);
            }
        }
        if ((c1645506Pq.a instanceof FragmentActivity) && (room = c1645506Pq.b) != null && room.getOwner() != null && (iHostCommerceServiceLiveLIZJ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZJ()) != null) {
            Context context = c1645506Pq.a;
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("entry_name", "commerce_in_more_audience");
            iHostCommerceServiceLiveLIZJ.showLivePromotionListFragment(context, jSONObject3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1645506Pq.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.r.com85.com2.too10", "com_bytedance_android_livesdk_room_compatibility_commerce_ToolbarCommerceAudienceInMoreBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
