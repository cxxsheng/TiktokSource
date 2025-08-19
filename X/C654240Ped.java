package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.linkbase.api.LoadDurationItemId;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdkapi.depend.message.wrds.MultiPreviewSyncDataType;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0Ped, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654240Ped implements C0C3R, C0PB9 {
    public final ViewGroup a;
    public final ViewGroup b;
    public final Context c;
    public final KtvContext d;
    public DataCenter e;
    public final Function0<Integer> f;
    public HybridCard g;
    public HybridCard h;
    public Disposable i;
    public Disposable j;
    public final Map<String, Map<String, List<Object>>> k;
    public final C654260Pef l;

    /* renamed from: m, reason: collision with root package name */
    public final C654270Peg f1965m;

    @Override // X.C0C3R
    public final JsonObject LJLZ(C668090Q2i getStatusData) {
        Intrinsics.checkNotNullParameter(getStatusData, "getStatusData");
        return null;
    }

    public final void LIZJ() {
        this.d.i.LIZIZ(this.l);
        this.d.i.LIZIZ(this.f1965m);
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0Pee
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (this.a.f.invoke().intValue() <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Function2<? super Boolean, ? super Long, Unit> function2 = this.a.l.a;
                    if (function2 != null) {
                        function2.invoke(Boolean.valueOf(z), Long.valueOf(System.currentTimeMillis()));
                    }
                    Function2<? super Boolean, ? super Long, Unit> function22 = this.a.f1965m.a;
                    if (function22 != null) {
                        function22.invoke(Boolean.valueOf(z), Long.valueOf(System.currentTimeMillis()));
                    }
                }
            }, C668970Q5s.LJJIFFI());
        }
    }

    public final void LJ() {
        WRDSManager value;
        Integer numValueOf;
        Set setKeySet;
        Set setKeySet2;
        InterfaceC1702406ep<WRDSManager> interfaceC1702406epGa = C313670CBe.LJ().Ga();
        Integer numValueOf2 = null;
        if (interfaceC1702406epGa != null) {
            value = interfaceC1702406epGa.getValue();
        } else {
            value = null;
        }
        Map<String, Map<String, List<Object>>> map = this.k;
        HybridCard hybridCard = this.g;
        if (hybridCard != null) {
            numValueOf = Integer.valueOf(hybridCard.hashCode());
        } else {
            numValueOf = null;
        }
        Map map2 = (Map) ((LinkedHashMap) map).get(String.valueOf(numValueOf));
        if (map2 != null && (setKeySet2 = map2.keySet()) != null) {
            Iterator it = setKeySet2.iterator();
            while (it.hasNext()) {
                List list = (List) map2.get(it.next());
                if (list != null) {
                    for (Object obj : list) {
                        if ((obj instanceof OnRoomDataSyncListener) && value != null) {
                            value.removeRoomDataSyncListener((OnRoomDataSyncListener) obj);
                        }
                    }
                }
            }
        }
        Map<String, Map<String, List<Object>>> map3 = this.k;
        HybridCard hybridCard2 = this.h;
        if (hybridCard2 != null) {
            numValueOf2 = Integer.valueOf(hybridCard2.hashCode());
        }
        Map map4 = (Map) ((LinkedHashMap) map3).get(String.valueOf(numValueOf2));
        if (map4 != null && (setKeySet = map4.keySet()) != null) {
            Iterator it2 = setKeySet.iterator();
            while (it2.hasNext()) {
                List list2 = (List) map4.get(it2.next());
                if (list2 != null) {
                    for (Object obj2 : list2) {
                        if ((obj2 instanceof OnRoomDataSyncListener) && value != null) {
                            value.removeRoomDataSyncListener((OnRoomDataSyncListener) obj2);
                        }
                    }
                }
            }
        }
    }

    public static Disposable LIZIZ(final HybridCard hybridCard) {
        if (hybridCard == null) {
            EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
            return emptyDisposable;
        }
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC654300Pej.class);
        if (objLJFF != null) {
            return ((InterfaceC654300Pej) objLJFF).LIZ(new InterfaceC21135817gf() { // from class: X.0Peh
                @Override // X.InterfaceC21135817gf
                public final void sendJsEvent(String eventName, Object data) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(data, "data");
                    hybridCard.sendJsEvent(eventName, data);
                }

                @Override // X.InterfaceC21135817gf
                public final void LIZ(String eventName, final C21135317ga method) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(method, "method");
                    hybridCard.registerMethod(eventName, new BaseStatefulMethod.Provider() { // from class: X.0Pei
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return method;
                        }
                    });
                }
            });
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.live.kmp.aiolink.service.IAioLinkRegisterService");
    }

    public final void LIZLLL(MessageHub messageHub) {
        Integer numValueOf;
        List list;
        List list2;
        Map<String, Map<String, List<Object>>> map = this.k;
        HybridCard hybridCard = this.g;
        Integer numValueOf2 = null;
        if (hybridCard != null) {
            numValueOf = Integer.valueOf(hybridCard.hashCode());
        } else {
            numValueOf = null;
        }
        Map map2 = (Map) ((LinkedHashMap) map).get(String.valueOf(numValueOf));
        if (map2 != null && (list2 = (List) map2.get(MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA.getSyncKey())) != null) {
            for (Object obj : list2) {
                if (obj instanceof OnWRDSDataUpdateListener) {
                    messageHub.removeWRDSListener(MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA, (OnWRDSDataUpdateListener) obj);
                }
            }
        }
        Map<String, Map<String, List<Object>>> map3 = this.k;
        HybridCard hybridCard2 = this.h;
        if (hybridCard2 != null) {
            numValueOf2 = Integer.valueOf(hybridCard2.hashCode());
        }
        Map map4 = (Map) ((LinkedHashMap) map3).get(String.valueOf(numValueOf2));
        if (map4 != null && (list = (List) map4.get(MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA.getSyncKey())) != null) {
            for (Object obj2 : list) {
                if (obj2 instanceof OnWRDSDataUpdateListener) {
                    messageHub.removeWRDSListener(MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA, (OnWRDSDataUpdateListener) obj2);
                }
            }
        }
    }

    public final void LJFF(String songName, String ksongId) {
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(ksongId, "ksongId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventName", "event_party_ktv_music_info_update");
        jSONObject.put("song_name", songName);
        jSONObject.put("ksong_id", ksongId);
        HybridCard hybridCard = this.g;
        if (hybridCard != null) {
            hybridCard.sendJsEvent("event_party_ktv_music_info_update", jSONObject);
        }
    }

    public final void LJI(boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSingStatus lynx isSing: ");
        sb.append(z);
        sb.append(" ; isLead: ");
        sb.append(z2);
        C0AZG.LIZ("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventName", "event_party_ktv_sing_state_update");
        jSONObject.put("is_sing", z);
        jSONObject.put("is_lead", z2);
        HybridCard hybridCard = this.g;
        if (hybridCard != null) {
            hybridCard.sendJsEvent("event_party_ktv_sing_state_update", jSONObject);
        }
    }

    @Override // X.C0PB9
    public final void LIZ(List<C0PB8> midiUser, JSONObject jSONObject, Float f) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(midiUser, "midiUser");
        if (jSONObject != null) {
            try {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("midiUsers");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.ly.rea14", "umid2d", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        } else {
            jSONArrayOptJSONArray = null;
        }
        if (jSONArrayOptJSONArray != null) {
            if (((Boolean) KtvSettingHelper.LLIIJI.getValue()).booleanValue() && f != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("userId", C307660Buz.LIZJ());
                jSONObject2.put("midi", f);
                jSONArrayOptJSONArray.put(jSONObject2);
            }
            jSONObject.put("eventName", "event_party_ktv_midi_update");
            HybridCard hybridCard = this.g;
            if (hybridCard != null) {
                hybridCard.sendJsEvent("event_party_ktv_midi_update", jSONObject);
                return;
            }
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("eventName", "event_party_ktv_midi_update");
        JSONArray jSONArray = new JSONArray();
        for (C0PB8 c0pb8 : midiUser) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("userId", c0pb8.LIZIZ());
            jSONObject4.put("midi", Float.valueOf(c0pb8.LIZ()));
            jSONArray.put(jSONObject4);
        }
        jSONObject3.put("midiUsers", jSONArray);
        HybridCard hybridCard2 = this.g;
        if (hybridCard2 != null) {
            hybridCard2.sendJsEvent("event_party_ktv_midi_update", jSONObject3);
        }
    }

    @Override // X.C0C3R
    public final void LLIIIL(C668030Q2c updateStatus, C0C3W updateCallback, boolean z) {
        Function2<? super Boolean, ? super Long, Unit> function2;
        Intrinsics.checkNotNullParameter(updateStatus, "updateStatus");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        JsonObject jsonObject = updateStatus.LIZLLL;
        JsonElement jsonElement = null;
        if (jsonObject == null) {
            ALogger.e("RealTimeChorusMicHybridCardManager", "update status but updateExtraInfo is empty");
            updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", null);
            return;
        }
        String str = updateStatus.LIZJ;
        if (str.length() != 0 && Intrinsics.areEqual(str, "party_ktv")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update status type=");
            sb.append(updateStatus.LIZIZ);
            sb.append(" updateExtraInfo=");
            sb.append(jsonObject);
            ALogger.i("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb));
            int i = C658600Plf.LIZ[updateStatus.LIZIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    JsonObject jsonObject2 = updateStatus.LIZLLL;
                    if (jsonObject2 != null) {
                        jsonElement = jsonObject2.get("user_id");
                    }
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(String.valueOf(jsonElement), "\"", "", false, 4, (Object) null);
                    if (strReplace$default != null && strReplace$default.length() != 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("OPEN_EMOJI_PANEL ");
                        sb2.append(updateStatus.LIZLLL);
                        sb2.append(' ');
                        sb2.append(strReplace$default);
                        ALogger.i("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb2));
                        DataCenter dataCenter = this.e;
                        if (dataCenter != null) {
                            dataCenter.lambda$put$1("data_dynamic_show_emoji_panel", strReplace$default);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                ALogger.i("RealTimeChorusMicHybridCardManager", "ITEM_LOAD_DURATION " + updateStatus.LIZLLL);
                C0Q4C c0q4c = (C0Q4C) new GsonBuilder().create().fromJson((JsonElement) updateStatus.LIZLLL, C0Q4C.class);
                if (c0q4c == null) {
                    return;
                }
                if (Intrinsics.areEqual(c0q4c.LIZ(), LoadDurationItemId.CHORUS_EMPTY_SEAT_LIST.getValue())) {
                    Function2<? super Boolean, ? super Long, Unit> function22 = this.l.a;
                    if (function22 == null) {
                        return;
                    }
                    function22.invoke(Boolean.FALSE, Long.valueOf(KtExtFunsKt.parseLong(c0q4c.LIZJ())));
                    return;
                }
                if (!Intrinsics.areEqual(c0q4c.LIZ(), LoadDurationItemId.CHORUS_GUEST_SEAT_LIST.getValue()) || (function2 = this.f1965m.a) == null) {
                    return;
                }
                function2.invoke(Boolean.FALSE, Long.valueOf(KtExtFunsKt.parseLong(c0q4c.LIZJ())));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.ly.rea14", "dyhlodu", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("RealTimeChorusMicHybridCardManager", "dynamicHandleLoadDuration gson failed!", e);
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("update status but fromBizId is empty or not party ktv, fromBizId=");
        sb3.append(str);
        ALogger.e("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb3));
    }

    public C654240Ped(ViewGroup viewGroup, ViewGroup viewGroup2, Context mContext, KtvContext ktvContext, DataCenter dataCenter, Function0<Integer> getChorusSingerCountAction) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(getChorusSingerCountAction, "getChorusSingerCountAction");
        this.a = viewGroup;
        this.b = viewGroup2;
        this.c = mContext;
        this.d = ktvContext;
        this.e = dataCenter;
        this.f = getChorusSingerCountAction;
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.i = emptyDisposable;
        this.j = emptyDisposable;
        this.k = new LinkedHashMap();
        this.l = new C654260Pef();
        this.f1965m = new C654270Peg();
    }
}
