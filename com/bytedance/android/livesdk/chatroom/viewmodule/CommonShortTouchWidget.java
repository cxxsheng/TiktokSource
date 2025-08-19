package com.bytedance.android.livesdk.chatroom.viewmodule;

import X.C05WW;
import X.C079C;
import X.C0AKG;
import X.C1094800eUF;
import X.C1420170mx2;
import X.C1614130rzs;
import X.C1615240s1f;
import X.C1626890sKS;
import X.C1626930sKW;
import X.C1626960sKZ;
import X.C1633706Lc;
import X.C1689206ch;
import X.C265240AKx;
import X.C266370APg;
import X.C274780Aj3;
import X.C313670CBe;
import X.C619000O9n;
import X.C619740OCj;
import X.C923240a1X;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1613830rzO;
import X.InterfaceC1614920s19;
import X.InterfaceC1626910sKU;
import X.InterfaceC1627390sLG;
import X.InterfaceC1627400sLH;
import Y.AConsumerS119S0100000_32;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.HideMode;
import com.bytedance.android.live.base.model.ShortTouchArea;
import com.bytedance.android.live.core.activity.ActivityMonitor;
import com.bytedance.android.live.core.activity.ShortTouchDataSource;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.api.ShortTouchRetrofitApi;
import com.bytedance.android.livesdk.config.AnchorRoomLoadOptConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.ShortTouchAreaMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class CommonShortTouchWidget extends LiveWidget implements OnMessageListener, ICommonShortTouchWidget {
    public InterfaceC1627400sLH a;
    public InterfaceC1627390sLG b;
    public boolean c;
    public final HashMap<Integer, C1626930sKW> d = new HashMap<>();
    public Disposable e;
    public C1614130rzs f;
    public C1615240s1f g;
    public long h;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a113";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        InterfaceC1627400sLH interfaceC1627400sLH = this.a;
        if (interfaceC1627400sLH != null) {
            interfaceC1627400sLH.onPause();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        InterfaceC1627400sLH interfaceC1627400sLH = this.a;
        if (interfaceC1627400sLH != null) {
            interfaceC1627400sLH.onResume();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        C1633706Lc.LIZLLL(this);
        if (((Boolean) this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
            this.dataCenter.lambda$put$1("data_common_short_touch_exist_info", null);
        } else {
            DataCenter dataCenter = this.dataCenter;
            C1094800eUF c1094800eUF = new C1094800eUF();
            ArrayList arrayList = new ArrayList();
            c1094800eUF.LIZ = arrayList;
            Set<Integer> setKeySet = this.d.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            arrayList.addAll(setKeySet);
            dataCenter.lambda$put$1("data_common_short_touch_exist_info", c1094800eUF);
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        for (C1626930sKW c1626930sKW : this.d.values()) {
            Intrinsics.checkNotNullExpressionValue(c1626930sKW, "next(...)");
            c1626930sKW.LJJIIJZLJL();
        }
        this.d.clear();
        this.a = null;
        this.b = null;
        this.g = null;
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01da  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.CommonShortTouchWidget.onCreate():void");
    }

    public final void Jg(ShortTouchArea shortTouchArea) {
        int i = shortTouchArea.LIZIZ;
        int i2 = shortTouchArea.LIZ;
        InterfaceC1627390sLG interfaceC1627390sLG = this.b;
        if (interfaceC1627390sLG != null) {
            ShortTermIndicatorConfig shortTermIndicatorConfig = new ShortTermIndicatorConfig();
            HashMap map = new HashMap();
            shortTermIndicatorConfig.LIZ = map;
            Integer numValueOf = Integer.valueOf(i2);
            C265240AKx c265240AKx = new C265240AKx();
            c265240AKx.LIZ = i2;
            c265240AKx.LIZIZ = i;
            map.put(numValueOf, c265240AKx);
            interfaceC1627390sLG.OL0(shortTermIndicatorConfig);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        long j;
        String str;
        ShortTouchDataSource shortTouchDataSource;
        int i;
        if (iMessage == null) {
            return;
        }
        C1614130rzs c1614130rzs = this.f;
        if (c1614130rzs != null) {
            c1614130rzs.LIZJ("onMessage", null);
        }
        ShortTouchAreaMessage shortTouchAreaMessage = (ShortTouchAreaMessage) iMessage;
        ShortTouchArea shortTouchArea = shortTouchAreaMessage.c;
        if (shortTouchArea != null) {
            j = shortTouchArea.LJ;
        } else {
            j = 0;
        }
        zh(shortTouchArea, j, null);
        if (Kg(shortTouchArea)) {
            Integer num = shortTouchAreaMessage.b;
            if (num != null && num.intValue() == 2) {
                if (shortTouchArea != null) {
                    i = shortTouchArea.LIZ;
                } else {
                    i = 0;
                }
                Lg(i, ShortTouchDataSource.MESSAGE);
            } else if (shortTouchArea != null) {
                Jg(shortTouchArea);
                Ig(shortTouchArea);
            }
        } else {
            C1614130rzs c1614130rzs2 = this.f;
            if (c1614130rzs2 != null) {
                c1614130rzs2.LIZIZ("onMessage,ShortTouchAreaInfo is error", -1);
            }
        }
        Map<String, String> map = shortTouchAreaMessage.messageExtra;
        if (map == null || (str = map.get("source")) == null) {
            str = "";
        }
        int code = ActivityMonitor.ActivityStatusCode.SUCCESS.getCode();
        if (TextUtils.equals(str, ProfileManager.VERSION)) {
            shortTouchDataSource = ShortTouchDataSource.JSB;
        } else {
            shortTouchDataSource = ShortTouchDataSource.MESSAGE;
        }
        Ah(code, "", shortTouchArea, shortTouchDataSource);
    }

    public final void Ig(ShortTouchArea shortTouchArea) throws JSONException {
        C1626930sKW c1626930sKW;
        DataCenter dataCenter;
        if (new SSettingKey<Boolean>() { // from class: X.0Okb
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && shortTouchArea.hideMode == HideMode.HorizontalHide.getValue() && (dataCenter = this.dataCenter) != null && !C079C.LIZJ(dataCenter, true)) {
            return;
        }
        if (this.d.get(Integer.valueOf(shortTouchArea.LIZ)) == null) {
            if (shortTouchArea.LJIIIIZZ == 1) {
                DataCenter dataCenter2 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                c1626930sKW = new C1626960sKZ(shortTouchArea, dataCenter2);
            } else {
                DataCenter dataCenter3 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
                c1626930sKW = new C1626930sKW(shortTouchArea, dataCenter3, 0);
            }
            c1626930sKW.o = new InterfaceC1626910sKU() { // from class: X.0sKT
                @Override // X.InterfaceC1626910sKU
                public final void LIZ(C1626930sKW iconModel) {
                    Intrinsics.checkNotNullParameter(iconModel, "iconModel");
                    this.LIZ.d.put(Integer.valueOf(iconModel.j.LIZ), iconModel);
                    iconModel.o = null;
                }
            };
            InterfaceC1627400sLH interfaceC1627400sLH = this.a;
            if (interfaceC1627400sLH != null) {
                interfaceC1627400sLH.Mn0(c1626930sKW, Integer.valueOf(shortTouchArea.LIZ));
            }
            C1615240s1f c1615240s1f = this.g;
            if (c1615240s1f != null) {
                c1615240s1f.LIZLLL("STI_FRAMEWORK_LOAD");
                if (c1615240s1f.LIZLLL == 1) {
                    c1615240s1f.LJI();
                    return;
                }
                return;
            }
            return;
        }
        C1626930sKW c1626930sKW2 = this.d.get(Integer.valueOf(shortTouchArea.LIZ));
        if (c1626930sKW2 == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "refresh");
        jSONObject.put("data", c1626930sKW2.LJJJIL(shortTouchArea));
        InterfaceC1614920s19 interfaceC1614920s19 = c1626930sKW2.l;
        if (interfaceC1614920s19 != null) {
            interfaceC1614920s19.sendJsEvent("H5_shortTouchMessage", jSONObject);
        }
        c1626930sKW2.LJJIL("refresh short touch info", jSONObject);
    }

    public final boolean Kg(ShortTouchArea shortTouchArea) {
        Object roomAuthStatus;
        int iLJJIJIIJI;
        IRoom value;
        if (shortTouchArea == null) {
            wh("check ShortTouchAreaInfo error", "info is null");
            return false;
        }
        InterfaceC1162204Zt<IRoom> room = C313670CBe.LJ().getRoom();
        RoomAuthStatus roomAuthStatus2 = null;
        if (room != null && (value = room.getValue()) != null) {
            roomAuthStatus = value.getRoomAuthStatus();
        } else {
            roomAuthStatus = null;
        }
        if (roomAuthStatus instanceof RoomAuthStatus) {
            roomAuthStatus2 = (RoomAuthStatus) roomAuthStatus;
        }
        if (roomAuthStatus2 != null && ((shortTouchArea.LJIIJJI == 0 && !roomAuthStatus2.enableShortTouch()) || (shortTouchArea.LJIIJJI != 0 && !roomAuthStatus2.enableEnhancedTouch()))) {
            wh("check ShortTouchAreaInfo error", "filter by room auth");
            return false;
        }
        if (shortTouchArea.LJIIJJI != 0 && LiveInfraSettingKeys.LIVE_DISABLE_ENHANCED_SHORT_TOUCH.getValue().booleanValue()) {
            wh("check ShortTouchAreaInfo error", "filter by setting");
            return false;
        }
        if (ShortTermIndicatorConfig.ElementType.getByTypeId(shortTouchArea.LIZ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsupported type: ");
            sb.append(shortTouchArea.LIZ);
            wh("check ShortTouchAreaInfo error", StringBuilderCache.release(sb));
            return false;
        }
        int i = shortTouchArea.LIZLLL;
        if (i != 1 && i != 0) {
            int i2 = shortTouchArea.LIZJ;
            if (i2 != 0) {
                InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(this.h, this.dataCenter);
                if (interfaceC1613830rzOLIZJ != null) {
                    iLJJIJIIJI = interfaceC1613830rzOLIZJ.LJJIJIIJI();
                } else {
                    iLJJIJIIJI = 0;
                }
                if (i2 > iLJJIJIIJI) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("unsupported minSdkVersion: ");
                    sb2.append(shortTouchArea.LIZJ);
                    wh("check ShortTouchAreaInfo error", StringBuilderCache.release(sb2));
                    return false;
                }
            }
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("unsupported showType: ");
        sb3.append(shortTouchArea.LIZLLL);
        wh("check ShortTouchAreaInfo error", StringBuilderCache.release(sb3));
        return false;
    }

    public final void onEvent(C1420170mx2 c1420170mx2) {
        Integer numValueOf;
        C1626930sKW c1626930sKW;
        C05WW c05ww;
        C619000O9n c619000O9n;
        C1614130rzs c1614130rzs = this.f;
        if (c1614130rzs != null) {
            c1614130rzs.LIZJ("on event", null);
        }
        String jSONString = JsonUtil.toJSONString(c1420170mx2);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        wh("receive short touch event", jSONString);
        if (c1420170mx2 != null && (numValueOf = Integer.valueOf(c1420170mx2.LIZ)) != null) {
            if (numValueOf.intValue() == 0) {
                Lg(c1420170mx2.LIZIZ, ShortTouchDataSource.JSB);
                return;
            }
            if (numValueOf.intValue() == 2) {
                C1626930sKW c1626930sKW2 = this.d.get(Integer.valueOf(c1420170mx2.LIZIZ));
                if (c1626930sKW2 == null) {
                    return;
                }
                c1626930sKW2.LJIL();
                return;
            }
            if (numValueOf.intValue() == 1) {
                C1626930sKW c1626930sKW3 = this.d.get(Integer.valueOf(c1420170mx2.LIZIZ));
                if (c1626930sKW3 == null) {
                    return;
                }
                c1626930sKW3.LJJJ();
                return;
            }
            if (numValueOf.intValue() != 3) {
                return;
            }
            int i = c1420170mx2.LIZIZ;
            ShortTouchArea shortTouchArea = c1420170mx2.LIZJ;
            if (shortTouchArea == null || (c1626930sKW = this.d.get(Integer.valueOf(i))) == null || (c05ww = c1626930sKW.n) == null) {
                return;
            }
            C619740OCj c619740OCj = c1626930sKW.r;
            if (c619740OCj != null && (c619000O9n = c619740OCj.h) != null) {
                c619000O9n.LIZLLL();
            }
            C619740OCj c619740OCj2 = new C619740OCj(c1626930sKW.getContext(), c05ww, shortTouchArea.LJIIIZ, shortTouchArea.LIZ, shortTouchArea.LJ, c1626930sKW.k);
            c1626930sKW.r = c619740OCj2;
            c619740OCj2.LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String th(java.lang.String r17) throws org.json.JSONException {
        /*
            r16 = this;
            r8 = r17
            r0 = r16
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r0.dataCenter
            java.lang.String r0 = "hourly_arrived_live_info"
            r3 = 0
            java.lang.Object r11 = r1.get(r0, r3)
            boolean r0 = r11 instanceof java.lang.String
            if (r0 == 0) goto Lc1
            java.lang.String r11 = (java.lang.String) r11
        L13:
            java.lang.Class<com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness> r0 = com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness r2 = (com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness) r2
            if (r2 == 0) goto Lbe
            android.app.Application r0 = X.C442650HHg.LIZ()
            android.content.Context r1 = r0.getApplicationContext()
            r0 = -1
            java.lang.String r0 = r2.getCurrentUserAddress(r1, r3, r0)
        L2a:
            java.lang.String r10 = ""
            if (r0 == 0) goto Ldd
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r0)
            java.lang.String r0 = "address_list"
            org.json.JSONArray r9 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONArray(r1, r0)
            r7 = 0
            if (r9 == 0) goto Ldd
            int r6 = r9.length()
            r5 = r3
        L41:
            if (r7 >= r6) goto Lc4
            if (r9 == 0) goto Lbb
            org.json.JSONObject r2 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r9, r7)
            if (r2 == 0) goto Lbc
            java.lang.String r0 = "biz_code"
            java.lang.String r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r2, r0)
        L51:
            java.lang.String r0 = "xiaodian.supermarket_pop"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb7
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r12 = "address"
            if (r2 == 0) goto L66
            org.json.JSONObject r3 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r2, r12)
        L66:
            r5.put(r12, r3)
            if (r11 == 0) goto Lb7
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r10)
            if (r0 != 0) goto Lb7
            org.json.JSONObject r15 = new org.json.JSONObject
            r15.<init>(r11)
            java.lang.String r14 = "receive_address_id"
            java.lang.String r4 = r15.optString(r14)
            java.lang.String r3 = "address_type"
            int r2 = r15.optInt(r3)
            java.lang.String r13 = "store_id"
            java.lang.String r1 = r15.optString(r13)
            boolean r0 = r15.has(r13)
            if (r0 == 0) goto L97
            boolean r0 = com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt.isNotNullOrEmpty(r1)
            if (r0 == 0) goto L97
            r5.put(r13, r1)
        L97:
            boolean r0 = r15.has(r14)
            if (r0 == 0) goto Lb7
            boolean r0 = com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt.isNotNullOrEmpty(r4)
            if (r0 == 0) goto Lb7
            org.json.JSONObject r1 = r5.optJSONObject(r12)
            if (r1 == 0) goto Lae
            java.lang.String r0 = "id"
            r1.put(r0, r4)
        Lae:
            org.json.JSONObject r0 = r5.optJSONObject(r12)
            if (r0 == 0) goto Lb7
            r0.put(r3, r2)
        Lb7:
            int r7 = r7 + 1
            r3 = 0
            goto L41
        Lbb:
            r2 = r3
        Lbc:
            r1 = r3
            goto L51
        Lbe:
            r0 = r3
            goto L2a
        Lc1:
            r11 = r3
            goto L13
        Lc4:
            if (r5 == 0) goto Ldd
            java.lang.String r1 = "hourly_arrived_address_info"
            if (r8 == 0) goto Lde
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r10)
            if (r0 != 0) goto Lde
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r8)
            org.json.JSONObject r0 = r0.put(r1, r5)
            java.lang.String r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
        Ldd:
            return r8
        Lde:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            org.json.JSONObject r0 = r0.put(r1, r5)
            java.lang.String r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.CommonShortTouchWidget.th(java.lang.String):java.lang.String");
    }

    public final void vh(ShortTouchArea shortTouchArea, long j) throws JSONException {
        zh(shortTouchArea, j, (C1094800eUF) this.dataCenter.get("data_common_short_touch_exist_info", (String) null));
        if (Kg(shortTouchArea)) {
            Intrinsics.checkNotNull(shortTouchArea);
            Jg(shortTouchArea);
            Ig(shortTouchArea);
        } else {
            C1614130rzs c1614130rzs = this.f;
            if (c1614130rzs != null) {
                c1614130rzs.LIZIZ("/room/short_touch/,ShortTouchAreaInfo is error", -1);
            }
        }
        Ah(ActivityMonitor.ActivityStatusCode.SUCCESS.getCode(), "", shortTouchArea, ShortTouchDataSource.API);
    }

    public final void wh(String str, String str2) {
        Object objCreateFailure;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_name", str);
            jSONObject.put("event_info", str2);
            LiveTraceLogger.inst().LJIIL("ttlive_short_touch", jSONObject);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.com148", "l", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
    }

    public final void Lg(int i, ShortTouchDataSource shortTouchDataSource) {
        ShortTouchArea shortTouchArea;
        String str;
        C1626930sKW c1626930sKW = this.d.get(Integer.valueOf(i));
        if (c1626930sKW != null) {
            c1626930sKW.LJII(2);
        }
        C1626930sKW c1626930sKW2 = this.d.get(Integer.valueOf(i));
        if (c1626930sKW2 != null && (shortTouchArea = c1626930sKW2.j) != null) {
            String strValueOf = String.valueOf(shortTouchArea.LIZ);
            String strValueOf2 = String.valueOf(shortTouchArea.LIZIZ);
            C266370APg c266370APg = shortTouchArea.LJFF;
            if (c266370APg != null) {
                str = c266370APg.LIZ;
            } else {
                str = null;
            }
            Intrinsics.checkNotNullParameter(shortTouchDataSource, "shortTouchDataSource");
            Pair[] pairArr = new Pair[4];
            if (strValueOf == null) {
                strValueOf = "";
            }
            pairArr[0] = TuplesKt.to("icon_type", strValueOf);
            if (strValueOf2 == null) {
                strValueOf2 = "";
            }
            pairArr[1] = TuplesKt.to("icon_order", strValueOf2);
            if (str == null) {
                str = "";
            }
            pairArr[2] = TuplesKt.to("url", str);
            pairArr[3] = TuplesKt.to("short_touch_data_from", shortTouchDataSource.getSource());
            MiddlewareLiveLogger.inst().sendLog("short_touch_icon_destroy", MapsKt__MapsKt.mutableMapOf(pairArr), IRoom.class, C274780Aj3.class);
        }
        this.d.remove(Integer.valueOf(i));
    }

    public final void uh(ShortTouchRetrofitApi shortTouchRetrofitApi, C1626890sKS c1626890sKS) {
        String strTh;
        IRoomModuleService iRoomModuleService;
        boolean zBooleanValue;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyLJJIIZ;
        Boolean value;
        if (shortTouchRetrofitApi == null) {
            return;
        }
        if (!AnchorRoomLoadOptConfig.INSTANCE.isAnchor() && (iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)) != null && iRoomModuleService.getLiveRoomBackendMonitor() != null) {
            String roomId = ((Long) this.dataCenter.get("data_room_id", (String) 0L)).toString();
            InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(this.h, this.dataCenter);
            if (interfaceC1613830rzOLIZJ != null && (interfaceC1162704ZyLJJIIZ = interfaceC1613830rzOLIZJ.LJJIIZ()) != null && (value = interfaceC1162704ZyLJJIIZ.getValue()) != null) {
                zBooleanValue = value.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            if (LiveInfraSettingKeys.LIVE_BACKEND_TASK_CONFIG.getValue().LIZJ()) {
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILJJIL(jSONObject, "stack_trace", C923240a1X.LJIIZILJ());
                BaseMonitor.LJIILJJIL(jSONObject, "room_id", roomId);
                BaseMonitor.LJIILLIIL(jSONObject, "has_init", zBooleanValue);
                LiveTracingMonitor.LIZLLL("ttlive_short_touch_backend_fail", LiveTracingMonitor.EventModule.SHORT_TOUCH, LiveTracingMonitor.EventType.SERVER_API_CALL, null, null, jSONObject);
            }
        }
        if (LiveInfraSettingKeys.LIVE_ADD_ADDRESS_INFO_IN_SHORT_TOUCH_REQUEST_ENABLE.getValue().booleanValue()) {
            try {
                strTh = th(c1626890sKS.LIZIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.com148", "gsho2todfre", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, "short touch obtain address error");
                strTh = c1626890sKS.LIZIZ;
            }
        } else {
            strTh = c1626890sKS.LIZIZ;
        }
        Object obj = this.dataCenter.get("data_room_id", (String) 0L);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        long jLongValue = ((Number) obj).longValue();
        String str = c1626890sKS.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (strTh != null) {
            str2 = strTh;
        }
        this.e = shortTouchRetrofitApi.queryShortTouchInfo(jLongValue, str, str2, c1626890sKS.LIZJ).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32(this, 126), new AConsumerS119S0100000_32(this, NitaOptAB.OPEN_ALL));
    }

    public final void xh(C0AKG c0akg, long j) {
        C1615240s1f c1615240s1f = this.g;
        if (c1615240s1f != null) {
            c1615240s1f.LIZLLL("FETCH_ST_DATA_END");
        }
        if (c0akg == null) {
            C1614130rzs c1614130rzs = this.f;
            if (c1614130rzs != null) {
                c1614130rzs.LIZIZ("query short touch error", 100);
            }
            wh("query short touch error", "invalid response");
            return;
        }
        InterfaceC1162204Zt<Long> interfaceC1162204ZtG2 = C313670CBe.LJ().G2();
        if (interfaceC1162204ZtG2 != null) {
            long jLongValue = interfaceC1162204ZtG2.getValue().longValue();
            if (jLongValue > 0) {
                MiddlewareLiveLogger.inst().sendLog("livesdk_backend_short_touch_monitor", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("user_time_from_enter", String.valueOf(System.currentTimeMillis() - jLongValue))), Room.class, C274780Aj3.class);
            }
        }
        if (CollectionUtils.isEmpty(c0akg.LIZ)) {
            C1614130rzs c1614130rzs2 = this.f;
            if (c1614130rzs2 != null) {
                c1614130rzs2.LIZIZ("返回内容为空,短触不展示", -1);
                return;
            }
            return;
        }
        for (ShortTouchArea shortTouchArea : c0akg.LIZ) {
            Intrinsics.checkNotNullExpressionValue(shortTouchArea, "next(...)");
            ShortTouchArea shortTouchArea2 = shortTouchArea;
            if (shortTouchArea2.LJIIJJI != 0) {
                vh(shortTouchArea2, j);
            }
        }
        for (ShortTouchArea shortTouchArea3 : c0akg.LIZ) {
            Intrinsics.checkNotNullExpressionValue(shortTouchArea3, "next(...)");
            ShortTouchArea shortTouchArea4 = shortTouchArea3;
            if (shortTouchArea4.LJIIJJI == 0) {
                vh(shortTouchArea4, j);
            }
        }
    }

    public static void zh(ShortTouchArea shortTouchArea, long j, C1094800eUF c1094800eUF) {
        C266370APg c266370APg;
        if (shortTouchArea != null) {
            shortTouchArea.LJ = j;
        }
        Integer numValueOf = null;
        if (c1094800eUF != null && c1094800eUF.LIZ != null) {
            List<Integer> list = c1094800eUF.LIZ;
            if (shortTouchArea != null) {
                numValueOf = Integer.valueOf(shortTouchArea.LIZ);
            }
            if (((ArrayList) list).contains(numValueOf) && shortTouchArea != null && (c266370APg = shortTouchArea.LJFF) != null) {
                c266370APg.LJIILIIL = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ah(int r12, java.lang.String r13, com.bytedance.android.live.base.model.ShortTouchArea r14, com.bytedance.android.live.core.activity.ShortTouchDataSource r15) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.CommonShortTouchWidget.Ah(int, java.lang.String, com.bytedance.android.live.base.model.ShortTouchArea, com.bytedance.android.live.core.activity.ShortTouchDataSource):void");
    }
}
