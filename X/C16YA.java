package X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.poi.anchor.PoiAnchorType;
import com.ss.android.ugc.aweme.poi.anchor.common.AnchorRepository;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.ExtensionState;
import com.ss.android.ugc.aweme.services.publish.PoiTaskPublishModel;
import com.ss.android.ugc.aweme.utils.AnchorUpdater;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.poi.POIModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16YA, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16YA extends ViewModel {
    public final C16XH a;
    public C16XC b;
    public final C16YE c;
    public final C16YD d;
    public ExtensionDataRepo e;
    public boolean f;
    public int g;

    public final void Zk1() {
        ExtensionDataRepo extensionDataRepo = this.e;
        if (extensionDataRepo == null) {
            return;
        }
        try {
            extensionDataRepo.getRecordLinkAction().invoke();
            extensionDataRepo.getResetLinkAction().invoke();
            extensionDataRepo.getResetPoiAction().invoke();
            extensionDataRepo.getResetAnchor().invoke();
            extensionDataRepo.getResetGoodsAction().invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ta.pu.poi15", "cleotext5", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "Poi-Anchor-Monitor update extension failed");
        }
        extensionDataRepo.getUpdatePoiModel().invoke(null, 6);
        MutableLiveData<Boolean> linkState = extensionDataRepo.getLinkState();
        Boolean bool = Boolean.TRUE;
        linkState.postValue(bool);
        extensionDataRepo.getGoodsState().postValue(bool);
        extensionDataRepo.getLocationState().postValue(bool);
        extensionDataRepo.getAnchorState().postValue(bool);
        extensionDataRepo.getEcAnchorState().postValue(bool);
    }

    public C16YA(AnchorRepository repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.a = repo;
        this.c = new C16YE(this);
        this.d = new C16YD(this);
        this.g = -1;
    }

    public final void Yk1(AVPublishExtensionComponent aVPublishExtensionComponent) {
        C16YB value = this.d.getValue();
        Context componentContext = null;
        this.d.postValue(null);
        if (value == null || this.e == null) {
            return;
        }
        if (value.LJIIIIZZ.optJSONObject("poi_info") != null || value.LIZ() != null) {
            Zk1();
        }
        PoiVideoSetting.LIZ.getClass();
        if (!Intrinsics.areEqual(PoiVideoSetting.LIZJ(), Boolean.TRUE)) {
            BcmParams bcmParams = new BcmParams();
            try {
                bcmParams.put("life_alliance_task_id", "");
                bcmParams.put("life_alliance_task_order_id", "");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ta.pu.poi15", "cleattta", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            BcmSDK bcmSDK = BcmSDK.LIZIZ;
            if (aVPublishExtensionComponent != null) {
                componentContext = aVPublishExtensionComponent.getComponentContext();
            }
            PageFinder pageFinderVia = PageFinder.via(componentContext);
            bcmSDK.getClass();
            BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
        }
        C1489610ol2.LIZ("business", "");
    }

    public final void dl1(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = 1;
        if (Intrinsics.areEqual("life_task_binding_button_show", event)) {
            if (this.f) {
                return;
            } else {
                this.f = true;
            }
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("position", this.g);
        if (this.d.getValue() == null) {
            i = 0;
        }
        eventMapBuilder.appendParam("has_task", i);
        Intrinsics.checkNotNull(eventMapBuilder);
        al1(eventMapBuilder, this.d.getValue());
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(event, mapBuilder);
    }

    public final void bl1(C16YB c16yb) throws JSONException {
        JSONObject jSONObjectLIZ;
        Object objFirstOrNull;
        List<String> urlList;
        ExtensionDataRepo extensionDataRepo = this.e;
        if (extensionDataRepo == null || (jSONObjectLIZ = c16yb.LIZ()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("anchor_id", c16yb.LIZIZ);
        UrlModel urlModel = c16yb.LIZJ;
        if (urlModel == null || (urlList = urlModel.getUrlList()) == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList)) == null) {
            objFirstOrNull = "";
        }
        jSONObject.put("anchor_icon", objFirstOrNull);
        jSONObject.put("anchor_title", c16yb.LJ);
        jSONObject.put("anchor_tag", c16yb.LIZLLL);
        jSONObject.put(MiPushMessage.KEY_CONTENT, jSONObjectLIZ);
        jSONObject.put("type", c16yb.LJFF);
        jSONObject.put("source_type", 6);
        String str = c16yb.LIZIZ;
        int i = c16yb.LJFF;
        String str2 = c16yb.LJ;
        String str3 = c16yb.LIZLLL;
        UrlModel urlModel2 = c16yb.LIZJ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        final AnchorTransData anchorTransData = new AnchorTransData("user_click", i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str2, str3, 6, str, urlModel2, null);
        anchorTransData.setAddFromPoiTaskExtension(true);
        final AnchorUpdater updateAnchor = extensionDataRepo.getUpdateAnchor();
        updateAnchor.getClass();
        Intrinsics.checkNotNullExpressionValue(AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.16YG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                updateAnchor.setValue(anchorTransData);
            }
        }), "scheduleDirect(...)");
        try {
            extensionDataRepo.getRecordLinkAction().invoke();
            extensionDataRepo.getResetLinkAction().invoke();
            extensionDataRepo.getResetPoiAction().invoke();
            extensionDataRepo.getResetAnchor().invoke();
            extensionDataRepo.getResetGoodsAction().invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ta.pu.poi15", "hpoigoo", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "Poi-Anchor-Monitor update extension failed");
        }
        extensionDataRepo.getUpdatePoiModel().invoke(null, 6);
        MutableLiveData<Boolean> linkState = extensionDataRepo.getLinkState();
        Boolean bool = Boolean.FALSE;
        linkState.postValue(bool);
        extensionDataRepo.getGoodsState().postValue(bool);
        extensionDataRepo.getLocationState().postValue(bool);
        extensionDataRepo.getAnchorState().postValue(bool);
        extensionDataRepo.getEcAnchorState().postValue(bool);
    }

    public final void cl1(C16YB c16yb) {
        ExtensionDataRepo extensionDataRepo = this.e;
        if (extensionDataRepo == null) {
            return;
        }
        POIModel pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
        JSONObject jSONObjectOptJSONObject = c16yb.LJIIIIZZ.optJSONObject("poi_info");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        pOIModel.setSelectPoiId(jSONObjectOptJSONObject.optString("poi_id", ""));
        pOIModel.setSelectPoiName(jSONObjectOptJSONObject.optString("poi_name", ""));
        pOIModel.setPoiLongitude(Double.valueOf(jSONObjectOptJSONObject.optDouble("poi_longitude", 0.0d)));
        pOIModel.setPoiLatitude(Double.valueOf(jSONObjectOptJSONObject.optDouble("poi_latitude", 0.0d)));
        pOIModel.setPoiCpsInfo(jSONObjectOptJSONObject.optString("poi_cps_info"));
        pOIModel.setPoiTabId(PoiAnchorType.Store.getValue());
        if (jSONObjectOptJSONObject.has("poi_list_info")) {
            pOIModel.setPoiListInfo(jSONObjectOptJSONObject.optString("poi_list_info"));
        }
        if (jSONObjectOptJSONObject.has("poi_backend_type")) {
            pOIModel.setPoiBackendType(jSONObjectOptJSONObject.optString("poi_backend_type"));
        }
        if (jSONObjectOptJSONObject.has("poi_address")) {
            pOIModel.setPoiAddress(jSONObjectOptJSONObject.optString("poi_address"));
        }
        if (jSONObjectOptJSONObject.has("tab_id")) {
            pOIModel.setPoiTabId(jSONObjectOptJSONObject.optLong("tab_id", -1L));
        }
        if (jSONObjectOptJSONObject.has("activity_id")) {
            pOIModel.setActivityId(Long.valueOf(jSONObjectOptJSONObject.optLong("activity_id", -1L)));
        }
        if (jSONObjectOptJSONObject.has("poi_rate_id")) {
            pOIModel.setPoiRatingId(jSONObjectOptJSONObject.optString("poi_rate_id"));
        }
        if (jSONObjectOptJSONObject.has("poi_content_extra")) {
            pOIModel.setPoiContentExtra(jSONObjectOptJSONObject.optString("poi_content_extra"));
        }
        try {
            extensionDataRepo.getRecordLinkAction().invoke();
            extensionDataRepo.getResetLinkAction().invoke();
            extensionDataRepo.getResetPoiAction().invoke();
            extensionDataRepo.getResetAnchor().invoke();
            extensionDataRepo.getResetGoodsAction().invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ta.pu.poi15", "hpoita", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("PoiTaskModel", "update extension failed", e);
            EnsureManager.ensureNotReachHere(e, "Poi-Anchor-Monitor update extension failed");
        }
        extensionDataRepo.getUpdatePoiModel().invoke(pOIModel, 6);
        MutableLiveData<Boolean> linkState = extensionDataRepo.getLinkState();
        Boolean bool = Boolean.FALSE;
        linkState.postValue(bool);
        extensionDataRepo.getGoodsState().postValue(bool);
        extensionDataRepo.getLocationState().postValue(bool);
        extensionDataRepo.getAnchorState().postValue(bool);
        extensionDataRepo.getEcAnchorState().postValue(bool);
    }

    public static void al1(EventMapBuilder eventMapBuilder, C16YB c16yb) {
        if (c16yb == null) {
            return;
        }
        try {
            JSONObject jSONObject = c16yb.LJII;
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                eventMapBuilder.appendParam(next, jSONObject.opt(next));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ta.pu.poi15", "fil1lep", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void el1(C16YA c16ya, Boolean bool, Boolean bool2, int i) {
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            bool2 = null;
        }
        ExtensionDataRepo extensionDataRepo = c16ya.e;
        if (extensionDataRepo != null) {
            ExtensionState value = extensionDataRepo.getPoiTaskState().getValue();
            if (value == null) {
                ExtensionState empty = ExtensionState.Companion.getEmpty();
                value = empty.copy(PoiTaskPublishModel.class, empty.isAvailable, empty.isSelected, empty.isEnable);
            }
            extensionDataRepo.getPoiTaskState().postValue(C16YF.LIZ(value, bool2, bool, null));
        }
    }
}
