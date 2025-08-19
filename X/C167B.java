package X;

import android.text.TextUtils;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.poi.settings.IPoiSetting;
import com.ss.android.ugc.aweme.poi.rate.PoiPopupConfig;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.167B, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C167B {
    public final List<PoiPopupConfig> LIZ;
    public final List<PoiPopupConfig> LIZIZ;
    public final List<String> LIZJ;
    public final Map<String, JsEventSubscriber> LIZLLL;
    public final Map<String, AbstractC979450bUC> LJ;
    public final Map<String, String> LJFF;
    public final C19256610Fd LJI;

    /* JADX WARN: Type inference failed for: r0v8, types: [X.10Fd] */
    public C167B() {
        List<PoiPopupConfig> listLJJIIJ;
        PoiSetting poiSettingLIZ = IPoiSetting.LIZ();
        this.LIZ = (poiSettingLIZ == null || (listLJJIIJ = poiSettingLIZ.LJJIIJ()) == null) ? CollectionsKt__CollectionsKt.emptyList() : listLJJIIJ;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = new JsEventSubscriber() { // from class: X.10Fd
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                XReadableMap params;
                String strOptString;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "poi_detail_popup_register") && (params = jsEvent.getParams()) != null && (strOptString = XCollectionsKt.optString(params, "config_name", "")) != null && !TextUtils.isEmpty(strOptString) && !((ArrayList) this.a.LIZJ).contains(strOptString)) {
                    ((ArrayList) this.a.LIZJ).add(strOptString);
                }
            }
        };
    }

    public final void LIZIZ() {
        EventCenter.unregisterJsEventSubscriber("poi_detail_popup_register", this.LJI);
        C207611165u.LIZJ(this);
        for (PoiPopupConfig poiPopupConfig : this.LIZ) {
            if (CollectionsKt___CollectionsKt.contains(this.LIZJ, poiPopupConfig.LIZ())) {
                ((ArrayList) this.LIZIZ).add(poiPopupConfig);
            }
        }
        LIZ(0);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0UT1 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.isEmpty(event.LIZ)) {
            if (!((ArrayList) this.LIZJ).contains(event.LIZ)) {
                ((ArrayList) this.LIZJ).add(event.LIZ);
            }
        }
    }

    public final void LIZ(final int i) throws JSONException {
        if (i >= 0 && i < ((ArrayList) this.LIZIZ).size()) {
            PoiPopupConfig poiPopupConfig = (PoiPopupConfig) ((ArrayList) this.LIZIZ).get(i);
            if (poiPopupConfig.LIZJ() != null && !TextUtils.isEmpty(poiPopupConfig.LIZJ()) && poiPopupConfig.LIZIZ() != null && !TextUtils.isEmpty(poiPopupConfig.LIZIZ())) {
                String strLIZJ = poiPopupConfig.LIZJ();
                final String str = "";
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                String strLIZIZ = poiPopupConfig.LIZIZ();
                if (strLIZIZ != null) {
                    str = strLIZIZ;
                }
                String type = poiPopupConfig.getType();
                if (Intrinsics.areEqual(type, "lynx")) {
                    JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.167C
                        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                        public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
                            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                            if (Intrinsics.areEqual(jsEvent.getEventName(), str)) {
                                EventCenter.unregisterJsEventSubscriber(str, this);
                                XReadableMap params = jsEvent.getParams();
                                if (params == null || !XCollectionsKt.optBoolean(params, "has_popup", false)) {
                                    this.LIZ(i + 1);
                                }
                            }
                        }
                    };
                    this.LIZLLL.put(str, jsEventSubscriber);
                    EventCenter.registerJsEventSubscriber(str, jsEventSubscriber);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : ((LinkedHashMap) this.LJFF).entrySet()) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                    EventCenter.enqueueEvent(new Event(strLIZJ, jCurrentTimeMillis, new ReadableMapImpl(jSONObject)));
                    return;
                }
                if (Intrinsics.areEqual(type, "native")) {
                    AbstractC979450bUC abstractC979450bUC = new AbstractC979450bUC(str) { // from class: X.167E
                        @Override // X.AbstractC979450bUC
                        public void onEvent(boolean z) throws JSONException {
                            C207611165u.LIZJ(this);
                            if (!z) {
                                this.LIZ(i + 1);
                            }
                        }
                    };
                    this.LJ.put(str, abstractC979450bUC);
                    C207611165u.LIZIZ(abstractC979450bUC);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry2 : ((LinkedHashMap) this.LJFF).entrySet()) {
                        linkedHashMap.put(entry2.getKey(), entry2.getValue());
                    }
                    C207611165u.LIZ(new C434101fk(strLIZJ, linkedHashMap));
                }
            }
        }
    }
}
