package com.bytedance.android.live.room.discovery.drawer.behavior;

import X.C0BE4;
import X.C1637570sbg;
import X.C1E2R;
import X.C1E2Z;
import X.C945080aal;
import X.InterfaceC281350Ate;
import X.InterfaceC972710bJK;
import Y.AConsumerS110S0100000_23;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.discovery.drawer.processor.MARQUEE_TRIGGER_STYLE;
import com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveGlobalFrequencyHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class LIveMoreEntranceClientModeBehavior implements C1E2Z {
    public final InterfaceC972710bJK LIZ;
    public Disposable LIZIZ;

    @Override // X.C1E2Z
    public final void LIZ() {
        Disposable disposable;
        C1E2R.LIZ("LIveMoreEntranceClientModeBehavior unBehaviorLoad");
        if (this.LIZ.LIZ().LIZ() && (disposable = this.LIZIZ) != null) {
            disposable.dispose();
        }
    }

    @Override // X.C1E2Z
    public final void LIZIZ() {
        InterfaceC281350Ate liveSmartClientManager;
        if (this.LIZ.LIZ().LIZ()) {
            C1E2R.LIZ("LIveMoreEntranceClientModeBehavior onBehaviorLoad");
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            Disposable disposableSubscribe = null;
            if (iHostBusiness != null) {
                liveSmartClientManager = iHostBusiness.getLiveSmartClientManager();
            } else {
                liveSmartClientManager = null;
            }
            if (liveSmartClientManager != null) {
                ((C0BE4) liveSmartClientManager).LIZ("live_feed_drawer_live_tab_landing");
                BehaviorSubject<JSONObject> behaviorSubjectLIZIZ = ((C0BE4) liveSmartClientManager).LIZIZ("live_feed_drawer_live_tab_landing");
                if (behaviorSubjectLIZIZ != null) {
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    Observable<R> observableCompose = behaviorSubjectLIZIZ.compose(new C945080aal());
                    if (observableCompose != 0) {
                        disposableSubscribe = observableCompose.subscribe(new AConsumerS110S0100000_23((Function1) new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.live.room.discovery.drawer.behavior.LIveMoreEntranceClientModeBehavior$onBehaviorLoad$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                                boolean zOptBoolean;
                                int iOptInt;
                                String strJoinToString$default;
                                JSONObject jSONObject2 = jSONObject;
                                String strOptString = null;
                                if (jSONObject2 != null) {
                                    strOptString = jSONObject2.optString("room_id");
                                }
                                if (jSONObject2 != null) {
                                    zOptBoolean = jSONObject2.optBoolean("has_interaction");
                                    iOptInt = jSONObject2.optInt("decision_is_topic");
                                } else {
                                    zOptBoolean = false;
                                    iOptInt = 0;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("LIveMoreEntranceClientModeBehavior pitayaResult:");
                                sb.append(jSONObject2);
                                sb.append(", current:");
                                sb.append(this.this$0.LIZ.LIZ().LJI);
                                C1E2R.LIZ(StringBuilderCache.release(sb));
                                if (Intrinsics.areEqual(String.valueOf(this.this$0.LIZ.LIZ().LJI), strOptString)) {
                                    InterfaceC972710bJK interfaceC972710bJK = this.this$0.LIZ;
                                    MARQUEE_TRIGGER_STYLE marquee_trigger_style = MARQUEE_TRIGGER_STYLE.CLIENT_AI_TRIGGER_STYLE;
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("has_interaction", Boolean.valueOf(zOptBoolean));
                                    Map map = (Map) MoreLiveGlobalFrequencyHelper.LIZ.getValue();
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    for (Map.Entry entry : map.entrySet()) {
                                        long jLongValue = ((Number) entry.getValue()).longValue();
                                        if (jLongValue > 0 && System.currentTimeMillis() - jLongValue < ((Number) MoreLiveGlobalFrequencyHelper.LIZIZ.getValue()).longValue()) {
                                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    List list = CollectionsKt___CollectionsKt.toList(linkedHashMap2.keySet());
                                    if (!(!list.isEmpty()) || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) == null) {
                                        strJoinToString$default = "";
                                    }
                                    linkedHashMap.put("frequency_control_entrance_list", strJoinToString$default);
                                    linkedHashMap.put("display_opportunity", Integer.valueOf(iOptInt));
                                    interfaceC972710bJK.LIZIZ(marquee_trigger_style, linkedHashMap);
                                }
                                return Unit.INSTANCE;
                            }
                        }, 2));
                    }
                }
            }
            this.LIZIZ = disposableSubscribe;
        }
    }

    public LIveMoreEntranceClientModeBehavior(InterfaceC972710bJK chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZ = chain;
    }
}
