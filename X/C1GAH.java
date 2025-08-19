package X;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.location.model.AVLocationBundle;
import com.ss.android.ugc.aweme.location.model.AVPoiInfo;
import com.ss.android.ugc.aweme.port.in.ILocationService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.utils.CreativeSecurityMonitorUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GAH, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GAH extends AbstractC533090Koi {
    public final ShortVideoContext b;
    public final Context c;
    public final ILocationService d;
    public boolean e;
    public AVLocationBundle f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1GAH(InterfaceC690560Qw7 cameraApiComponent, ShortVideoContext shortVideoContext, AppCompatActivity context) {
        super(cameraApiComponent);
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = shortVideoContext;
        this.c = context;
        ILocationService LOCATION_SERVICE = C2317371Fga.LJI;
        Intrinsics.checkNotNullExpressionValue(LOCATION_SERVICE, "LOCATION_SERVICE");
        this.d = LOCATION_SERVICE;
    }

    public final void LJ(AVPoiInfo aVPoiInfo, int i, int i2) throws JSONException {
        boolean z;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("interface", "POKER");
        jSONObject.put("status", i);
        if (aVPoiInfo != null) {
            JSONObject jSONObject2 = new JSONObject();
            String adCode = aVPoiInfo.getAdCode();
            if (adCode != null && adCode.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                jSONObject2.put("adcode", aVPoiInfo.getCityCode());
            } else {
                jSONObject2.put("adcode", aVPoiInfo.getAdCode());
            }
            jSONObject2.put("district", aVPoiInfo.getDistrict());
            jSONObject2.put("country", aVPoiInfo.getCountry());
            jSONObject2.put("province", aVPoiInfo.getProvince());
            jSONObject2.put("city", aVPoiInfo.getCity());
            jSONObject.put("body", jSONObject2);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LIZJ(i2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public final void LJFF(int i, int i2, AVLocationBundle aVLocationBundle) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("interface", "COFFE");
            jSONObject.put("permission", i2);
            if (aVLocationBundle != null) {
                JSONObject jSONObject2 = new JSONObject();
                String adCode = aVLocationBundle.getAdCode();
                if (adCode == null) {
                    adCode = aVLocationBundle.getDistrictCode();
                }
                jSONObject2.put("adcode", adCode);
                jSONObject2.put("district", aVLocationBundle.getDistrict());
                jSONObject2.put("country", aVLocationBundle.getCountry());
                jSONObject2.put("province", aVLocationBundle.getProvince());
                jSONObject2.put("city", aVLocationBundle.getCity());
                jSONObject.put("body", jSONObject2);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            LIZJ(i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.cha1.loc2.eff26", "cofdfil1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZLLL(AVLocationBundle aVLocationBundle, boolean z, boolean z2, int i) throws JSONException {
        Object objValueOf;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("interface", "GUITAR");
        JSONObject jSONObject2 = new JSONObject();
        int i2 = 0;
        Object objValueOf2 = 0;
        if (aVLocationBundle != null) {
            objValueOf = Double.valueOf(aVLocationBundle.getLongitude());
        } else {
            objValueOf = objValueOf2;
        }
        jSONObject2.put("long_data", objValueOf);
        if (aVLocationBundle != null) {
            objValueOf2 = Double.valueOf(aVLocationBundle.getLatitude());
        }
        jSONObject2.put("lati_data", objValueOf2);
        jSONObject.put("body", jSONObject2);
        if (z2) {
            if (z) {
                if (aVLocationBundle == null) {
                    i2 = 3;
                }
            } else {
                i2 = 1;
            }
        } else {
            i2 = 2;
        }
        jSONObject.put("permission", i2);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LIZJ(i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    @Override // X.InterfaceC8174031d
    public final void LIZ(String interfaceName, final int i, JSONObject requestJsonObject, final Effect effect) throws JSONException {
        double longitude;
        AVLocationBundle aVLocationBundle;
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        Intrinsics.checkNotNullParameter(requestJsonObject, "requestJsonObject");
        int iHashCode = interfaceName.hashCode();
        if (iHashCode != 64298905) {
            if (iHashCode != 76309465) {
                if (iHashCode == 2113426570 && interfaceName.equals("GUITAR")) {
                    if (C2268221DjV.LIZ().getLocationService().checkLocationSystemPermission()) {
                        C418520GMl c418520GMl = C418520GMl.LIZIZ;
                        C1G59.LIZLLL(c418520GMl, "BaseEffectHandler", "fetchJpsInfo::isLocationServiceEnable=true.");
                        if (this.d.checkLocationPermission()) {
                            C1G59.LIZLLL(c418520GMl, "BaseEffectHandler", "fetchJpsInfo::has location permission");
                            C1GAI.LIZJ(this.c, new C1GAL(this, i));
                            return;
                        } else {
                            if (!this.e) {
                                C1G59.LIZLLL(c418520GMl, "BaseEffectHandler", "fetchJpsInfo::fetch locationBundle failed, because of no permission, then request it.");
                                this.e = true;
                                C1GAI.LJI(this.c, new C1A0X() { // from class: X.1GAK
                                    @Override // X.C1A0X
                                    public final void LIZ() throws JSONException {
                                        C1G59.LIZLLL(C418520GMl.LIZIZ, "BaseEffectHandler", "requestLocationPermission::onDeny.");
                                        this.LIZ.LIZLLL(null, false, true, i);
                                        C1GAH c1gah = this.LIZ;
                                        Effect effect2 = effect;
                                        c1gah.getClass();
                                        CreativeMonitorExperiment.LJII("location_permission_result", new ALambdaS44S0210000_16(c1gah, effect2, false, 16));
                                    }

                                    @Override // X.C1A0X
                                    public final void LIZIZ() {
                                        C1G59.LIZLLL(C418520GMl.LIZIZ, "BaseEffectHandler", "requestLocationPermission::onAllow.");
                                        C1GAH c1gah = this.LIZ;
                                        int i2 = i;
                                        c1gah.getClass();
                                        C1GAI.LIZJ(c1gah.c, new C1GAL(c1gah, i2));
                                        C1GAH c1gah2 = this.LIZ;
                                        Effect effect2 = effect;
                                        c1gah2.getClass();
                                        CreativeMonitorExperiment.LJII("location_permission_result", new ALambdaS44S0210000_16(c1gah2, effect2, true, 16));
                                    }
                                });
                                return;
                            }
                            LIZLLL(null, false, true, i);
                            return;
                        }
                    }
                    C1G59.LIZLLL(C418520GMl.LIZIZ, "BaseEffectHandler", "fetchJpsInfo::isLocationServiceEnable=false.");
                    LIZLLL(null, false, false, i);
                    return;
                }
                return;
            }
            if (!interfaceName.equals("POKER")) {
                return;
            }
            JSONObject jSONObjectOptJSONObject = requestJsonObject.optJSONObject("body");
            if (jSONObjectOptJSONObject == null) {
                C1G59.LIZLLL(C418520GMl.LIZIZ, "BaseEffectHandler", "handleEffectMessage::bodyObject is null");
                return;
            }
            double dOptDouble = jSONObjectOptJSONObject.optDouble("lati_data");
            double dOptDouble2 = jSONObjectOptJSONObject.optDouble("long_data");
            AVLocationBundle aVLocationBundle2 = new AVLocationBundle(dOptDouble, dOptDouble2);
            AVLocationBundle aVLocationBundle3 = this.f;
            if (aVLocationBundle3 != null) {
                double latitude = aVLocationBundle3.getLatitude();
                AVLocationBundle aVLocationBundle4 = this.f;
                if (aVLocationBundle4 != null) {
                    longitude = aVLocationBundle4.getLongitude();
                } else {
                    longitude = 0.0d;
                }
                double latitude2 = aVLocationBundle2.getLatitude();
                double longitude2 = aVLocationBundle2.getLongitude();
                if (Math.abs(latitude - latitude2) <= 1.0E-4d && Math.abs(longitude - longitude2) <= 0.001d && (aVLocationBundle = this.f) != null) {
                    AVPoiInfo aVPoiInfo = new AVPoiInfo(aVLocationBundle.getCountry(), aVLocationBundle.getProvince(), aVLocationBundle.getCity(), aVLocationBundle.getCityCode(), aVLocationBundle.getDistrict(), aVLocationBundle.getAdCode());
                    if (!C1A11.LIZ(aVPoiInfo)) {
                        C1G59.LIZLLL(C418520GMl.LIZIZ, "BaseEffectHandler", "fetchGeoInfo::onSuccess");
                        LJ(aVPoiInfo, 0, i);
                        return;
                    }
                }
            }
            if (NetUtils.LIZJ(this.c)) {
                C1A0Q c1a0q = new C1A0Q() { // from class: X.1GAM
                    @Override // X.C1A0Q
                    public final void LIZ(AVPoiInfo locationInfo) throws JSONException {
                        Intrinsics.checkNotNullParameter(locationInfo, "locationInfo");
                        if (!C1A11.LIZ(locationInfo)) {
                            C1G59.LIZLLL(C418520GMl.LIZIZ, "BaseEffectHandler", "fetchGeoInfo::onSuccess");
                            this.LIZ.LJ(locationInfo, 0, i);
                        } else {
                            C1G59.LIZLLL(C418520GMl.LIZIZ, "BaseEffectHandler", "fetchGeoInfo::isInvalid");
                            this.LIZ.LJ(null, 1, i);
                        }
                    }

                    @Override // X.C1A0Q
                    public final void onError(Throwable th) throws JSONException {
                        C418520GMl c418520GMl2 = C418520GMl.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetchGeoInfo::onError, msg=");
                        sb.append(C1G59.LJIIL(th));
                        C1G59.LIZLLL(c418520GMl2, "BaseEffectHandler", StringBuilderCache.release(sb));
                        this.LIZ.LJ(null, 1, i);
                    }
                };
                CreativeSecurityMonitorUtils.LIZ(4, "reverse_location_to_poi");
                if (!C3169014q.LIZ()) {
                    return;
                }
                C2268221DjV.LIZ().getLocationService().reverseLocationToPoiInfo(dOptDouble, dOptDouble2, TokenCert.Companion.with("bpea-poi_tools_effect_reverse_data"), c1a0q);
                return;
            }
            C1G59.LIZLLL(C418520GMl.LIZIZ, "BaseEffectHandler", "fetchGeoInfo::network is unavailable");
            LJ(null, 2, i);
            return;
        }
        if (!interfaceName.equals("COFFE")) {
            return;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        if (C2268221DjV.LIZ().getLocationService().checkLocationPermission()) {
            Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = 3;
            C1GAI.LIZJ(this.c, new C1GAN(intRef2, this, i));
        } else if (!this.e) {
            this.e = true;
            C1GAI.LJI(this.c, new C1A0X() { // from class: X.1GAJ
                @Override // X.C1A0X
                public final void LIZ() {
                    C1GAH c1gah = this.LIZ;
                    Effect effect2 = effect;
                    c1gah.getClass();
                    CreativeMonitorExperiment.LJII("location_permission_result", new ALambdaS44S0210000_16(c1gah, effect2, false, 16));
                    intRef.element = 1;
                    this.LIZ.LJFF(i, 1, null);
                }

                @Override // X.C1A0X
                public final void LIZIZ() {
                    C1G59.LIZLLL(C418520GMl.LIZIZ, "BaseEffectHandler", "requestLocationPermission::onAllow.");
                    C1GAH c1gah = this.LIZ;
                    int i2 = i;
                    c1gah.getClass();
                    Ref.IntRef intRef3 = new Ref.IntRef();
                    intRef3.element = 3;
                    C1GAI.LIZJ(c1gah.c, new C1GAN(intRef3, c1gah, i2));
                    C1GAH c1gah2 = this.LIZ;
                    Effect effect2 = effect;
                    c1gah2.getClass();
                    CreativeMonitorExperiment.LJII("location_permission_result", new ALambdaS44S0210000_16(c1gah2, effect2, true, 16));
                }
            });
        } else {
            LJFF(i, 1, null);
        }
    }
}
