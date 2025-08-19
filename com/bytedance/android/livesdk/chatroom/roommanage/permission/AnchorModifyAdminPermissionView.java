package com.bytedance.android.livesdk.chatroom.roommanage.permission;

import X.C04YG;
import X.C05F3;
import X.C07HW;
import X.C07HZ;
import X.C0CCE;
import X.C0XNL;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1783506ru;
import X.C183P;
import X.C1878307He;
import X.C1878407Hf;
import X.C1878607Hh;
import X.C1878807Hj;
import X.C1878907Hk;
import X.C1879307Ho;
import X.C1879407Hp;
import X.C1879807Ht;
import X.C1881607Il;
import X.C1904207Rd;
import X.C849740XEz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1646006Pv;
import X.InterfaceC1702406ep;
import X.InterfaceC1878707Hi;
import X.InterfaceC1879207Hn;
import X.InterfaceC1879707Hs;
import X.InterfaceC312270C5u;
import Y.AConsumerS4S0010000_3;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import com.bytedance.android.livesdk.chatroom.roommanage.admin.LiveRoomAdminManageListPresenter;
import com.bytedance.android.livesdk.chatroom.roommanage.binder.RefineSettingItemBinder;
import com.bytedance.android.livesdk.chatroom.roommanage.permission.LinkApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import me.drakeet.multitype.Items;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class AnchorModifyAdminPermissionView extends FrameLayout implements InterfaceC1879707Hs, InterfaceC1879207Hn {
    public final Room a;
    public final InterfaceC1878707Hi b;
    public final String c;
    public Map<Integer, View> d;
    public final View e;
    public final String f;
    public final View g;
    public final RecyclerView h;
    public C07HW i;
    public final C1878407Hf j;
    public final C849740XEz k;
    public boolean l;

    public C849740XEz getMultiTypeAdapter() {
        return this.k;
    }

    @Override // X.InterfaceC1879707Hs
    public final void unbind() {
        LJ();
    }

    public final void LJ() {
        C1904207Rd c1904207Rd;
        Disposable disposable;
        this.j.dispose();
        List<?> list = getMultiTypeAdapter().a;
        Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
        for (Object obj : list) {
            if ((obj instanceof C1904207Rd) && (c1904207Rd = (C1904207Rd) obj) != null && (disposable = c1904207Rd.o) != null) {
                disposable.dispose();
            }
        }
    }

    public void LJII() {
        C849740XEz multiTypeAdapter = getMultiTypeAdapter();
        multiTypeAdapter.LLLLJI(C1879807Ht.class, new C1878607Hh());
        multiTypeAdapter.LLLLJI(C07HZ.class, new RefineSettingItemBinder());
        multiTypeAdapter.LLLLJI(C1879407Hp.class, new C1879307Ho(false));
        multiTypeAdapter.LLLLJI(C1878807Hj.class, new C1878907Hk());
    }

    @Override // X.InterfaceC1879707Hs
    public final void bind() {
        boolean z;
        InterfaceC1162704Zy<C1783506ru> interfaceC1162704ZyQm1;
        C1783506ru value;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 420)));
        LJII();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyQm1 = roomContextLIZLLL.qm1()) != null && (value = interfaceC1162704ZyQm1.getValue()) != null && value.al1().getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        UtilityKotlinExtentionsKt.LJJIFFI(LIZ(R.id._0ej_res_0x7f0aac1b), z);
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._0ej_res_0x7f0aac1b), new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.roommanage.permission.AnchorModifyAdminPermissionView.bind.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                    String simpleName;
                    InterfaceC1162704Zy<C1881607Il> interfaceC1162704ZyAl1;
                    C1881607Il value2;
                    InterfaceC1162304Zu interfaceC1162304Zu;
                    LiveRoomAdminManageListPresenter liveRoomAdminManageListPresenter;
                    C07HW c07hw = AnchorModifyAdminPermissionView.this.i;
                    if (c07hw != null && (interfaceC1162704ZyAl1 = c07hw.al1()) != null && (value2 = interfaceC1162704ZyAl1.getValue()) != null) {
                        String idStr = value2.LIZ.getIdStr();
                        Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
                        LiveRoomManageAppLogger.LJIIIIZZ(idStr, "cancel", true);
                        C07HW c07hw2 = AnchorModifyAdminPermissionView.this.i;
                        if (c07hw2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c07hw2.g.LIZ(c07hw2, C07HW.h[5])) != null && (liveRoomAdminManageListPresenter = (LiveRoomAdminManageListPresenter) interfaceC1162304Zu.getValue()) != null) {
                            liveRoomAdminManageListPresenter.LIZIZ(value2, new ALambdaS834S0100000_3(AnchorModifyAdminPermissionView.this, 194));
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass2.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.roommanage.per.AnchorModifyAdminPermissionView$bind$2", "com_bytedance_android_livesdk_chatroom_roommanage_permission_AnchorModifyAdminPermissionView$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        this.h.setLayoutManager(new LinearLayoutManager(getContext()));
        this.h.setAdapter(getMultiTypeAdapter());
        if (!z) {
            Items items = new Items();
            final Room room = this.a;
            items.add(new C1904207Rd(room) { // from class: X.07Ht
                public final Room r;
                public final int s;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    Boolean boolLIZ = C0C07.LLJJJIL.LIZ();
                    Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                    super(boolLIZ.booleanValue(), false, false, "管理员连线嘉宾有操作权限", "管理员可邀请连线嘉宾上麦、静音等", null, 120);
                    this.r = room;
                    this.s = 24;
                }

                @Override // X.C1904207Rd
                public final void LIZLLL(C07RT holder, boolean z2) throws JSONException {
                    int i;
                    String str;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    this.n = z2;
                    Room room2 = this.r;
                    if (room2 != null) {
                        long id = room2.getId();
                        Disposable disposable = this.o;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        HashMap map = new HashMap();
                        map.put(Scene.SCENE_SERVICE, 4);
                        JSONArray jSONArray = new JSONArray();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("key", this.s);
                        if (z2) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        jSONObject.put("value", i);
                        jSONArray.put(jSONObject);
                        map.put("incremental_update", jSONArray);
                        Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(id, map);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        this.o = singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS4S0010000_3(z2, 2));
                        if (z2) {
                            str = "open";
                        } else {
                            str = "close";
                        }
                        LiveRoomManageAppLogger.LJFF(str);
                    }
                }
            });
            getMultiTypeAdapter().setItems(items);
            getMultiTypeAdapter().notifyDataSetChanged();
        }
    }

    @Override // X.InterfaceC1879207Hn
    public final void onPageSelected() {
        InterfaceC1162704Zy<C1783506ru> interfaceC1162704ZyQm1;
        C1783506ru value;
        C07HW c07hw;
        InterfaceC1162204Zt<List<LiveRoomPermission>> interfaceC1162204ZtBl1;
        Observable<List<LiveRoomPermission>> observableOnValueChanged;
        Disposable disposableSubscribe = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyQm1 = roomContextLIZLLL.qm1()) != null && (value = interfaceC1162704ZyQm1.getValue()) != null && value.al1().getValue().booleanValue()) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(Reflection.getOrCreateKotlinClass(C07HW.class));
            if (c1627510sLSLJFF instanceof C07HW) {
                c07hw = (C07HW) c1627510sLSLJFF;
            } else {
                c07hw = null;
            }
            this.i = c07hw;
            C1878407Hf c1878407Hf = this.j;
            if (c07hw != null && (interfaceC1162204ZtBl1 = c07hw.bl1()) != null && (observableOnValueChanged = interfaceC1162204ZtBl1.onValueChanged()) != null) {
                disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 421), 216));
            }
            c1878407Hf.LIZ(disposableSubscribe);
            C07HW c07hw2 = this.i;
            if (c07hw2 != null) {
                c07hw2.Zk1();
            }
            LJI();
            Intrinsics.checkNotNullExpressionValue(getMultiTypeAdapter().a, "getItems(...)");
            if (!r1.isEmpty()) {
                TimonTransmit.android_view_View_post(this.h, new Runnable() { // from class: X.07Hg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.h.scrollToPosition(0);
                    }
                });
            }
        }
    }

    public final void LJI() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epHn1;
        C0CCE value;
        Iterator it;
        boolean zLIZ;
        String strLIZIZ;
        long jLIZLLL;
        String strLIZJ;
        InterfaceC1162204Zt<Room> room;
        Room value2;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epIn1;
        InterfaceC312270C5u value3;
        InterfaceC1702406ep<InterfaceC1646006Pv> interfaceC1702406epYn1;
        InterfaceC1646006Pv value4;
        InterfaceC1702406ep<Boolean> enable;
        RoomAuthStatus roomAuthStatus;
        C07HW c07hw = this.i;
        if (c07hw == null) {
            return;
        }
        List<LiveRoomPermission> value5 = c07hw.bl1().getValue();
        Items items = new Items();
        Rect rect = new Rect(16, 16, 16, 6);
        List<LiveRoomPermission> list = LiveRoomPermission.LJJIIJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((LiveRoomPermission) obj).LIZLLL == 0) {
                arrayList.add(obj);
            }
        }
        if ((!arrayList.isEmpty()) && arrayList != null) {
            items.add(new C1879407Hp("通用权限", 13.0f, rect));
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                LiveRoomPermission liveRoomPermission = (LiveRoomPermission) it2.next();
                arrayList2.add(new C07HZ(liveRoomPermission, value5.contains(liveRoomPermission), this.f));
            }
            items.addAll(arrayList2);
        }
        Room room2 = this.a;
        if (room2 != null && !room2.isMediaRoom()) {
            List<LiveRoomPermission> list2 = LiveRoomPermission.LJJIIJ;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list2) {
                if (((LiveRoomPermission) obj2).LIZLLL == 1) {
                    arrayList3.add(obj2);
                }
            }
            List<LiveRoomPermission> list3 = LiveRoomPermission.LJJIIJ;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : list3) {
                if (((LiveRoomPermission) obj3).LIZLLL == 2) {
                    arrayList4.add(obj3);
                }
            }
            Room room3 = this.a;
            if ((room3 == null || (roomAuthStatus = room3.getRoomAuthStatus()) == null || roomAuthStatus.showGamePlugin != 1) && TypeIntrinsics.isMutableList(arrayList3)) {
                arrayList3.remove(LiveRoomPermission.LJIILL);
            }
            C04YG c04yg = RoomContext.R9;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if ((roomContextLIZLLL == null || (interfaceC1702406epYn1 = roomContextLIZLLL.Yn1()) == null || (value4 = interfaceC1702406epYn1.getValue()) == null || (enable = value4.getEnable()) == null || !Intrinsics.areEqual(enable.getValue(), Boolean.TRUE)) && TypeIntrinsics.isMutableList(arrayList3)) {
                arrayList3.remove(LiveRoomPermission.LJJII);
            }
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value2 = room.getValue()) != null && value2.isLiveTypeAudio()) {
                RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL3 != null && (interfaceC1702406epIn1 = roomContextLIZLLL3.in1()) != null && (value3 = interfaceC1702406epIn1.getValue()) != null) {
                    value3.LJJIII();
                }
            } else {
                RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL4 != null && (interfaceC1702406epHn1 = roomContextLIZLLL4.hn1()) != null && (value = interfaceC1702406epHn1.getValue()) != null) {
                    value.LJJIII();
                }
            }
            Map map = (Map) ((InterfaceC1162304Zu) c07hw.e.LIZ(c07hw, C07HW.h[3])).getValue();
            if (map != null && !map.isEmpty() && TypeIntrinsics.isMutableList(arrayList3) && (it = arrayList3.iterator()) != null) {
                while (it.hasNext()) {
                    LiveRoomPermission liveRoomPermission2 = (LiveRoomPermission) it.next();
                    if (map.get(Long.valueOf(liveRoomPermission2.LIZ)) != null) {
                        C1878307He c1878307He = (C1878307He) map.get(Long.valueOf(liveRoomPermission2.LIZ));
                        if (c1878307He != null) {
                            zLIZ = c1878307He.LIZ();
                        } else {
                            zLIZ = false;
                        }
                        liveRoomPermission2.LJ = zLIZ;
                        C1878307He c1878307He2 = (C1878307He) map.get(Long.valueOf(liveRoomPermission2.LIZ));
                        String str = "";
                        if (c1878307He2 == null || (strLIZIZ = c1878307He2.LIZIZ()) == null) {
                            strLIZIZ = "";
                        }
                        liveRoomPermission2.LIZJ = strLIZIZ;
                        C1878307He c1878307He3 = (C1878307He) map.get(Long.valueOf(liveRoomPermission2.LIZ));
                        if (c1878307He3 != null && (strLIZJ = c1878307He3.LIZJ()) != null) {
                            str = strLIZJ;
                        }
                        liveRoomPermission2.LJFF = str;
                        C1878307He c1878307He4 = (C1878307He) map.get(Long.valueOf(liveRoomPermission2.LIZ));
                        if (c1878307He4 != null) {
                            jLIZLLL = c1878307He4.LIZLLL();
                        } else {
                            jLIZLLL = 0;
                        }
                        liveRoomPermission2.LJI = jLIZLLL;
                        if (jLIZLLL == 2) {
                            it.remove();
                        }
                    }
                }
            }
            if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isMultiLinkScene()) {
                if (!arrayList3.isEmpty()) {
                    items.add(new C1878807Hj(16.0f, 3));
                    int iIntValue = c07hw.cl1().getValue().intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("高级权限-通用（每项限");
                    sb.append(iIntValue);
                    sb.append("人）");
                    items.add(new C1879407Hp(StringBuilderCache.release(sb), rect));
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        LiveRoomPermission liveRoomPermission3 = (LiveRoomPermission) it3.next();
                        arrayList5.add(new C07HZ(liveRoomPermission3, value5.contains(liveRoomPermission3), this.f));
                    }
                    items.addAll(arrayList5);
                }
                if (!arrayList4.isEmpty()) {
                    items.add(new C1878807Hj(16.0f, 3));
                    int iIntValue2 = c07hw.cl1().getValue().intValue();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("高级权限-观众连线（每项限");
                    sb2.append(iIntValue2);
                    sb2.append("人）");
                    items.add(new C1879407Hp(StringBuilderCache.release(sb2), rect));
                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                    Iterator it4 = arrayList4.iterator();
                    while (it4.hasNext()) {
                        LiveRoomPermission liveRoomPermission4 = (LiveRoomPermission) it4.next();
                        arrayList6.add(new C07HZ(liveRoomPermission4, LJFF(liveRoomPermission4, value5), this.f));
                    }
                    items.addAll(arrayList6);
                }
            } else {
                if (!arrayList4.isEmpty()) {
                    items.add(new C1878807Hj(16.0f, 3));
                    int iIntValue3 = c07hw.cl1().getValue().intValue();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("高级权限-观众连线（每项限");
                    sb3.append(iIntValue3);
                    sb3.append("人）");
                    items.add(new C1879407Hp(StringBuilderCache.release(sb3), rect));
                    ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                    Iterator it5 = arrayList4.iterator();
                    while (it5.hasNext()) {
                        LiveRoomPermission liveRoomPermission5 = (LiveRoomPermission) it5.next();
                        arrayList7.add(new C07HZ(liveRoomPermission5, LJFF(liveRoomPermission5, value5), this.f));
                    }
                    items.addAll(arrayList7);
                }
                if (!arrayList3.isEmpty()) {
                    items.add(new C1878807Hj(16.0f, 3));
                    int iIntValue4 = c07hw.cl1().getValue().intValue();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("高级权限-通用（每项限");
                    sb4.append(iIntValue4);
                    sb4.append("人）");
                    items.add(new C1879407Hp(StringBuilderCache.release(sb4), rect));
                    ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator it6 = arrayList3.iterator();
                    while (it6.hasNext()) {
                        LiveRoomPermission liveRoomPermission6 = (LiveRoomPermission) it6.next();
                        arrayList8.add(new C07HZ(liveRoomPermission6, value5.contains(liveRoomPermission6), this.f));
                    }
                    items.addAll(arrayList8);
                }
            }
        }
        getMultiTypeAdapter().setItems(items);
        ALogger.d("LiveRoomPermission", "total " + LiveRoomPermission.LJJIIJ.size() + ", owned: " + CollectionsKt___CollectionsKt.joinToString$default(value5, null, null, null, 0, null, AFLambdaS355S0000000_3.get$arr$(222), 31, null));
        getMultiTypeAdapter().notifyDataSetChanged();
    }

    public final View LIZ(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.roommanage.per.AnchorModifyAdminPermissionView", "com_bytedance_android_livesdk_chatroom_roommanage_permission_AnchorModifyAdminPermissionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean LJFF(LiveRoomPermission liveRoomPermission, List list) {
        if (Intrinsics.areEqual(liveRoomPermission, LiveRoomPermission.LJIJJ)) {
            if (!list.contains(liveRoomPermission) && !list.contains(LiveRoomPermission.LJIILLIIL) && !list.contains(LiveRoomPermission.LJIIZILJ) && !list.contains(LiveRoomPermission.LJIJ) && !list.contains(LiveRoomPermission.LJIJI)) {
                return false;
            }
            return true;
        }
        return list.contains(liveRoomPermission);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorModifyAdminPermissionView(Context context, Room room, InterfaceC1878707Hi panelHandle, String source) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panelHandle, "panelHandle");
        Intrinsics.checkNotNullParameter(source, "source");
        this.a = room;
        this.b = panelHandle;
        this.c = source;
        this.d = new LinkedHashMap();
        this.f = "admin_list";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3e6c, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._7__res_0x7f0a05ae);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (Intrinsics.areEqual(source, "from_toolbar")) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08632d));
            TextView textView = (TextView) LIZ(R.id._3f__res_0x7f0abf53);
            if (textView != null) {
                textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061dac));
            }
            TextView textView2 = (TextView) LIZ(R.id._0ej_res_0x7f0aac1b);
            if (textView2 != null) {
                textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0623b6));
            }
            ((ImageView) LIZ(R.id.nqh)).setImageResource(R.drawable.__res_0x7f086a48);
        } else if (Intrinsics.areEqual(source, "from_chat_room")) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0865ba));
            TextView textView3 = (TextView) LIZ(R.id._3f__res_0x7f0abf53);
            if (textView3 != null) {
                textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d51));
            }
            TextView textView4 = (TextView) LIZ(R.id._0ej_res_0x7f0aac1b);
            if (textView4 != null) {
                textView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d63));
            }
            ((ImageView) LIZ(R.id.nqh)).setImageResource(R.drawable.__res_0x7f086d00);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.anp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yvy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.j = new C1878407Hf();
        this.k = new C849740XEz();
    }
}
