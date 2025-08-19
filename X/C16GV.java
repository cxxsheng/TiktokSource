package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.photodraweeview.IIndicatorView;
import com.bytedance.photodraweeview.OnDismissListener;
import com.bytedance.photodraweeview.OnPageSelectedListener;
import com.bytedance.photodraweeview.PhotoViewerDialog;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.poi.common.preview.MobEvent;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoPreviewData;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoPreviewModel;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiPreviewPhotoModel;
import com.ss.android.ugc.aweme.poi.preview.uilayer.LynxUILayer;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16GV, reason: invalid class name */
/* loaded from: classes38.dex */
public class C16GV extends FrameLayout implements IIndicatorView, JsEventSubscriber, OnDismissListener {
    public PhotoPreviewModel a;
    public PhotoViewerDialog b;
    public boolean c;
    public LynxUILayer d;
    public LynxUILayer e;
    public int f;
    public int g;
    public String h;
    public final Map<String, String> i;
    public final Map<String, Object> j;

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Bg(TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    public void LIZLLL(PhotoPreviewModel model, C20787816Gb data, PoiPreviewDialog poiPreviewDialog) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionChanged(int i, float f) {
    }

    public final Map<String, Object> getLynxCommonData() {
        return this.j;
    }

    public final PhotoPreviewModel getModel() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.photodraweeview.OnDismissListener
    public final void LIZ() {
        EventCenter.unregisterJsEventSubscriber("photo_preview_close", this);
        EventCenter.unregisterJsEventSubscriber("photo_preview_page_collapse_to_index", this);
        LynxUILayer lynxUILayer = this.d;
        if (lynxUILayer != null) {
            ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
            Cube.LJIIL(lynxUILayer.LIZLLL());
        }
        LynxUILayer lynxUILayer2 = this.e;
        if (lynxUILayer2 != null) {
            ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet2 = Cube.LIZ;
            Cube.LJIIL(lynxUILayer2.LIZLLL());
        }
        this.b = null;
        MobEvent mobEvent = MobEvent.MOB_EVENT_CLOSE;
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action_type", this.h));
        mapMutableMapOf.putAll(this.i);
        LJ(mobEvent, mapMutableMapOf);
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageSelected(this, i);
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageUnselected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageUnselected(this, i);
    }

    public final void setModel(PhotoPreviewModel photoPreviewModel) {
        this.a = photoPreviewModel;
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public void Ey(TransitionPagerAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public void onTransitionBegin(int i) {
        if (i != 0 && i != 2 && i != 3) {
            return;
        }
        setVisibility(8);
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public void onTransitionEnd(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        setVisibility(0);
    }

    @Subscribe
    public final void onEvent(C164U event) throws JSONException {
        String traceSessionId;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ;
        PhotoPreviewModel photoPreviewModel = this.a;
        if (photoPreviewModel != null) {
            traceSessionId = photoPreviewModel.getTraceSessionId();
        } else {
            traceSessionId = null;
        }
        if (TextUtils.equals(str, traceSessionId)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            String str2 = event.LIZIZ;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("trace_session_id", str2);
            EventCenter.enqueueEvent(new Event("photo_bounce_view_show", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.ind1.pho23", "com_ss_android_ugc_aweme_poi_photodraweeview_indicator_PhotoPreviewDecorateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Map<String, Object> map;
        XReadableMap params;
        int i;
        PhotoViewerDialog photoViewerDialog;
        RecyclerView pager;
        RecyclerView.LayoutManager layoutManager;
        String strOptString;
        String traceSessionId;
        String traceSessionId2;
        String strOptString2;
        XReadableMap xReadableMapOptMap;
        Map<String, Object> map2;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveJsEvent ");
        sb.append(jsEvent.getEventName());
        sb.append(", params = ");
        XReadableMap params2 = jsEvent.getParams();
        if (params2 != null) {
            map = params2.toMap();
        } else {
            map = null;
        }
        sb.append(map);
        StringBuilderCache.release(sb);
        String eventName = jsEvent.getEventName();
        if (Intrinsics.areEqual(eventName, "photo_preview_close")) {
            XReadableMap params3 = jsEvent.getParams();
            if (params3 != null && (strOptString = XCollectionsKt.optString(params3, "session_id", "")) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("container id = ");
                sb2.append(strOptString);
                sb2.append(", trace session id = ");
                PhotoPreviewModel photoPreviewModel = this.a;
                if (photoPreviewModel != null) {
                    traceSessionId = photoPreviewModel.getTraceSessionId();
                } else {
                    traceSessionId = null;
                }
                sb2.append(traceSessionId);
                StringBuilderCache.release(sb2);
                PhotoPreviewModel photoPreviewModel2 = this.a;
                if (photoPreviewModel2 != null) {
                    traceSessionId2 = photoPreviewModel2.getTraceSessionId();
                } else {
                    traceSessionId2 = null;
                }
                if (!Intrinsics.areEqual(strOptString, traceSessionId2)) {
                    return;
                }
                XReadableMap params4 = jsEvent.getParams();
                if (params4 == null || (strOptString2 = XCollectionsKt.optString(params4, "action_type", "")) == null) {
                    strOptString2 = "click_other";
                }
                this.h = strOptString2;
                XReadableMap params5 = jsEvent.getParams();
                if (params5 != null && (xReadableMapOptMap = XCollectionsKt.optMap(params5, "mob_params", null)) != null && (map2 = xReadableMapOptMap.toMap()) != null) {
                    for (Map.Entry<String, Object> entry : map2.entrySet()) {
                        Object value = entry.getValue();
                        if ((value instanceof String) && value != null) {
                            this.i.put(entry.getKey(), value);
                        }
                    }
                }
                PhotoViewerDialog photoViewerDialog2 = this.b;
                if (photoViewerDialog2 != null) {
                    photoViewerDialog2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(eventName, "photo_preview_page_collapse_to_index") && (params = jsEvent.getParams()) != null && (i = params.getInt("photo_index")) >= 0 && (photoViewerDialog = this.b) != null && (pager = photoViewerDialog.getPager()) != null && (layoutManager = pager.getLayoutManager()) != null) {
            layoutManager.scrollToPosition(i);
        }
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public void Gp(int i, TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    public final void LIZJ(PhotoPreviewModel model, PoiPreviewDialog poiPreviewDialog) {
        int size;
        List<PoiPreviewPhotoModel> photos;
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
        poiPreviewDialog.setOnDismissListener(this);
        this.b = poiPreviewDialog;
        PhotoPreviewModel photoPreviewModel = this.a;
        if (photoPreviewModel != null && photoPreviewModel.getScene() != null && this.d == null) {
            LynxUILayer lynxUILayer = new LynxUILayer();
            View viewLIZJ = lynxUILayer.LIZJ(this);
            if (viewLIZJ != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.setMargins(0, 0, 0, 0);
                addView(viewLIZJ, layoutParams);
            }
            this.d = lynxUILayer;
        }
        PhotoPreviewModel photoPreviewModel2 = this.a;
        if (photoPreviewModel2 != null && photoPreviewModel2.getScene() != null && this.e == null) {
            LynxUILayer lynxUILayer2 = new LynxUILayer();
            View viewLIZJ2 = lynxUILayer2.LIZJ(this);
            if (viewLIZJ2 != null) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams2.gravity = 80;
                addView(viewLIZJ2, layoutParams2);
                if (!this.c) {
                    viewLIZJ2.setVisibility(8);
                }
            }
            this.e = lynxUILayer2;
        }
        EventCenter.registerJsEventSubscriber("photo_preview_close", this);
        EventCenter.registerJsEventSubscriber("photo_preview_page_collapse_to_index", this);
        this.g = model.getDefaultIndex();
        PhotoPreviewData data = model.getData();
        if (data != null && (photos = data.getPhotos()) != null) {
            size = photos.size();
        } else {
            size = 0;
        }
        int i = this.g;
        if (i >= 0 && i < size) {
            return;
        }
        this.g = 0;
    }

    public final void LJ(MobEvent mobEvent, Map<String, String> map) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        JsonObject trakerData;
        PhotoPreviewData data;
        List<PoiPreviewPhotoModel> photos;
        PoiPreviewPhotoModel poiPreviewPhotoModel;
        JsonObject logParams;
        JsonElement jsonElement;
        try {
            PhotoPreviewModel photoPreviewModel = this.a;
            if (photoPreviewModel != null && (logParams = photoPreviewModel.getLogParams()) != null && (jsonElement = logParams.get(mobEvent.getEvent())) != null) {
                objCreateFailure = jsonElement.getAsJsonObject();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pho1.ind1.pho23", "m", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JsonObject jsonObject = (JsonObject) objCreateFailure;
        if (jsonObject == null) {
            return;
        }
        try {
            objCreateFailure2 = jsonObject.get("event_name").getAsString();
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.pho1.ind1.pho23", "m", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = null;
        }
        String str = (String) objCreateFailure2;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            try {
                objCreateFailure3 = jsonObject.getAsJsonObject("mob_params");
                Result.m1866constructorimpl(objCreateFailure3);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.p.pho1.ind1.pho23", "m", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure3 = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure3);
            }
            if (Result.m1872isFailureimpl(objCreateFailure3)) {
                objCreateFailure3 = null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C15X5.LIZ.getClass();
            C15X5.LIZ((JsonObject) objCreateFailure3, linkedHashMap, null);
            PhotoPreviewModel photoPreviewModel2 = this.a;
            if (photoPreviewModel2 != null && (data = photoPreviewModel2.getData()) != null && (photos = data.getPhotos()) != null && (poiPreviewPhotoModel = (PoiPreviewPhotoModel) CollectionsKt___CollectionsKt.getOrNull(photos, this.g)) != null) {
                trakerData = poiPreviewPhotoModel.getTrakerData();
            } else {
                trakerData = null;
            }
            C15X5.LIZ(trakerData, linkedHashMap, null);
            linkedHashMap.putAll(map);
            C1002310c54.LIZJ(str, linkedHashMap);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0232  */
    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPageSelected(int r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16GV.onPageSelected(int, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16GV(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
        this.h = "click_other";
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
    }
}
