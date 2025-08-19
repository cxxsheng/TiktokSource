package X;

import android.location.Location;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.model.BdpCircleOptions;
import com.byted.mgl.merge.service.model.BdpLatLng;
import com.byted.mgl.merge.service.model.BdpLocatePointStyle;
import com.byted.mgl.merge.service.model.BdpMap;
import com.byted.mgl.merge.service.model.BdpMarkerOptions;
import com.byted.mgl.merge.service.model.BdpPolylineOptions;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wv5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1803360wv5 extends FrameLayout {
    public final int a;
    public final C1CCA b;
    public final C1803350wv4 c;
    public BdpMap d;
    public View e;
    public Location f;
    public String g;
    public boolean h;

    public BdpMap getMapContext() {
        return this.d;
    }

    public Location getMyLocation() {
        return this.f;
    }

    public BdpAppContext getMiniAppContext() {
        return this.c.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 0) {
            requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void LIZIZ(final JSONArray jSONArray) {
        for (final int i = 0; i < jSONArray.length(); i++) {
            C1803860wvt c1803860wvt = new C1803860wvt(new InterfaceC1793710wfW<BdpMarkerOptions>() { // from class: X.0wv6
                /* JADX WARN: Removed duplicated region for block: B:37:0x0125  */
                @Override // X.InterfaceC1793710wfW
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final com.byted.mgl.merge.service.model.BdpMarkerOptions fun() throws java.lang.NumberFormatException {
                    /*
                        Method dump skipped, instructions count: 316
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1803370wv6.fun():java.lang.Object");
                }
            });
            c1803860wvt.LIZ = ThreadPools.longIO();
            c1803860wvt.LIZ(new AbstractC484300IsD<BdpMarkerOptions>() { // from class: X.0wvC
                @Override // X.InterfaceC1803900wvx
                public final void onError(Throwable th) {
                    AppBrandLogger.e("tmg_Map", th);
                }

                @Override // X.InterfaceC1803900wvx
                public final void onSuccess(Object obj) {
                    BdpMarkerOptions bdpMarkerOptions = (BdpMarkerOptions) obj;
                    if (bdpMarkerOptions != null) {
                        this.LIZ.d.addMarker(bdpMarkerOptions);
                    }
                }
            });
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.map.map3", "com_minigame_merge_miniapp_component_nativeview_map_Map_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if ((jSONObjectOptJSONObject.opt("latitude") instanceof Number) && (jSONObjectOptJSONObject.opt("longitude") instanceof Number)) {
                double dOptDouble = jSONObjectOptJSONObject.optDouble("latitude");
                double dOptDouble2 = jSONObjectOptJSONObject.optDouble("longitude");
                if (C0JRK.LIZ(dOptDouble, dOptDouble2)) {
                    arrayList.add(new BdpLatLng(dOptDouble, dOptDouble2));
                }
            }
        }
        if (arrayList.size() < 1) {
            return;
        }
        this.d.includePoints(arrayList);
    }

    public final void LIZ(JSONArray jSONArray) {
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                try {
                    double d = Double.parseDouble(jSONObject.optString("latitude"));
                    double d2 = Double.parseDouble(jSONObject.optString("longitude"));
                    try {
                        if (C0JRK.LIZ(d, d2)) {
                            try {
                                double dOptDouble = jSONObject.optDouble("radius", 100.0d);
                                int iLJIILL = C496360JRv.LJIILL(C496360JRv.LJIJ(jSONObject.optString("fillColor"), "#3352AFFF"), "#3352AFFF");
                                try {
                                    double dOptDouble2 = jSONObject.optDouble("strokeWidth", 1.0d);
                                    int iLJIILL2 = C496360JRv.LJIILL(C496360JRv.LJIJ(jSONObject.optString("color"), "#9952AFFF"), "#9952AFFF");
                                    try {
                                        BdpMap bdpMap = this.d;
                                        BdpCircleOptions bdpCircleOptions = new BdpCircleOptions();
                                        bdpCircleOptions.center(new BdpLatLng(d, d2));
                                        bdpCircleOptions.radius(dOptDouble);
                                        bdpCircleOptions.fillColor(iLJIILL);
                                        getMiniAppContext().getApplicationContext();
                                        bdpCircleOptions.strokeWidth(C496360JRv.LIZIZ((float) dOptDouble2));
                                        bdpCircleOptions.strokeColor(iLJIILL2);
                                        bdpMap.addCircle(bdpCircleOptions);
                                    } catch (JSONException e) {
                                        e = e;
                                    }
                                } catch (JSONException e2) {
                                    e = e2;
                                    CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.map.map3", "acir1", "org/json/JSONException", ProfileManager.VERSION);
                                    AppBrandLogger.e("tmg_Map", e);
                                }
                            } catch (JSONException e3) {
                                e = e3;
                            }
                        }
                    } catch (JSONException e4) {
                        e = e4;
                    }
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.mi.me.m.com3.na.map.map3", "acir1", "java/lang/Exception", ProfileManager.VERSION);
                    try {
                        AppBrandLogger.e("tmg_Map", e5);
                    } catch (JSONException e6) {
                        e = e6;
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.map.map3", "acir1", "org/json/JSONException", ProfileManager.VERSION);
                        AppBrandLogger.e("tmg_Map", e);
                    }
                }
            } catch (JSONException e7) {
                e = e7;
            }
        }
    }

    public final void LIZJ(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject.has("points")) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("points");
                final ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                    if ((jSONObjectOptJSONObject2.opt("latitude") instanceof Number) && (jSONObjectOptJSONObject2.opt("longitude") instanceof Number)) {
                        double dOptDouble = jSONObjectOptJSONObject2.optDouble("latitude");
                        double dOptDouble2 = jSONObjectOptJSONObject2.optDouble("longitude");
                        if (C0JRK.LIZ(dOptDouble, dOptDouble2)) {
                            arrayList.add(new BdpLatLng(dOptDouble, dOptDouble2));
                        }
                    }
                }
                final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C496360JRv.LJIJ(jSONObjectOptJSONObject.optString("color"), "#000000"));
                double d = 4.0d;
                double dOptDouble3 = jSONObjectOptJSONObject.optDouble("width", 4.0d);
                if (dOptDouble3 < 1.0d) {
                    dOptDouble3 = 1.0d;
                }
                if (jSONObjectOptJSONObject.opt("width") instanceof Number) {
                    d = dOptDouble3;
                }
                getContext();
                final double dLIZIZ = C496360JRv.LIZIZ((float) d);
                final boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("dottedLine", false);
                ThreadPools.ui().execute(new Runnable() { // from class: X.0wvD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BdpMap bdpMap = this.e.d;
                        BdpPolylineOptions.Builder builder = new BdpPolylineOptions.Builder();
                        builder.points(arrayList);
                        builder.color(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                        builder.width(dLIZIZ);
                        builder.dottedLine(zOptBoolean);
                        bdpMap.addPolyline(builder.build());
                    }
                });
            }
        }
    }

    public C1803360wv5(int i, C1CCA c1cca, C1803350wv4 c1803350wv4) {
        super(c1cca.getContext());
        this.h = true;
        this.a = i;
        this.b = c1cca;
        this.c = c1803350wv4;
        new BdpLocatePointStyle();
    }
}
