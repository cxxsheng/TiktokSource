package X;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.amap.api.location.AMapLocationClient;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.business.BDShakeHelper;
import com.bytedance.bdlocation.callback.BDLocationCallback;
import com.bytedance.bdlocation.callback.BDRestrictedMode;
import com.bytedance.bdlocation.callback.IDYHostInfoProvider;
import com.bytedance.bdlocation.callback.ILocationInfoExtra;
import com.bytedance.bdlocation.callback.IPermissionChecker;
import com.bytedance.bdlocation.callback.ISceneStatusCallback;
import com.bytedance.bdlocation.callback.LocationNotification;
import com.bytedance.bdlocation.client.BDLocationClient;
import com.bytedance.bdlocation.client.BDLocationClientOption;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.init.BDLocationAgent;
import com.bytedance.bdlocation.init.LocationInitConfig;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.log.Printer;
import com.bytedance.bdlocation.network.ICustomNetworkApi;
import com.bytedance.bdlocation.utils.background.BackgroundProvider;
import com.bytedance.bdlocation_impl.shake.ShakeUploadCallback;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingDataManager;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.scene.Scene;
import com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.location.ExceptionFrom;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.location.locate.ColdBootLocateManager;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19zR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21761819zR implements C1A0C {
    public static final Map<InterfaceC20234313ze, LocationNotification> LJIIIZ = new LinkedHashMap();
    public final Application LIZ;
    public final C1A0A LIZIZ;
    public final boolean LIZJ;
    public final InterfaceC21688419nb LIZLLL;
    public LocationResult LJ;
    public final BDLocationClient LJFF;
    public boolean LJI;
    public boolean LJII;
    public final Lazy LJIIIIZZ;

    public static BDLocation LJIIL(Object obj) {
        if (HeliosOptimize.shouldSkip(101327, BDLocationAgent.class)) {
            return BDLocationAgent.getLastKnownLocation(obj);
        }
        Object[] objArr = {obj};
        if (HeliosOptimize.shouldSkip(101327, BDLocationAgent.class, objArr)) {
            return BDLocationAgent.getLastKnownLocation(obj);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/Object;)Lcom/bytedance/bdlocation/BDLocation;");
        extraInfo.setHashTokenValue(-1090472402);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101327, "com/bytedance/bdlocation/init/BDLocationAgent", "getLastKnownLocation", BDLocationAgent.class, objArr, "com.bytedance.bdlocation.BDLocation", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101327, "com/bytedance/bdlocation/init/BDLocationAgent", "getLastKnownLocation", BDLocationAgent.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (BDLocation) resultPreInvoke.getReturnValue();
        }
        BDLocation lastKnownLocation = BDLocationAgent.getLastKnownLocation(obj);
        heliosApiHook.postInvoke(101327, "com/bytedance/bdlocation/init/BDLocationAgent", "getLastKnownLocation", BDLocationAgent.class, objArr, lastKnownLocation, extraInfo, true);
        return lastKnownLocation;
    }

    public static BDLocation LJIILIIL(Object obj, boolean z) {
        if (HeliosOptimize.shouldSkip(101327, BDLocationAgent.class)) {
            return BDLocationAgent.getLastKnownLocation(obj, 0, z);
        }
        Object[] objArr = {obj, 0, Boolean.valueOf(z)};
        if (HeliosOptimize.shouldSkip(101327, BDLocationAgent.class, objArr)) {
            return BDLocationAgent.getLastKnownLocation(obj, 0, z);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/Object;IZ)Lcom/bytedance/bdlocation/BDLocation;");
        extraInfo.setHashTokenValue(-1798774068);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101327, "com/bytedance/bdlocation/init/BDLocationAgent", "getLastKnownLocation", BDLocationAgent.class, objArr, "com.bytedance.bdlocation.BDLocation", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101327, "com/bytedance/bdlocation/init/BDLocationAgent", "getLastKnownLocation", BDLocationAgent.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (BDLocation) resultPreInvoke.getReturnValue();
        }
        BDLocation lastKnownLocation = BDLocationAgent.getLastKnownLocation(obj, 0, z);
        heliosApiHook.postInvoke(101327, "com/bytedance/bdlocation/init/BDLocationAgent", "getLastKnownLocation", BDLocationAgent.class, objArr, lastKnownLocation, extraInfo, true);
        return lastKnownLocation;
    }

    public static BDLocation LJIILJJIL(Object obj) {
        if (HeliosOptimize.shouldSkip(101327, BDLocationAgent.class)) {
            return BDLocationAgent.getLastKnownLocation(obj);
        }
        Object[] objArr = {obj};
        if (HeliosOptimize.shouldSkip(101327, BDLocationAgent.class, objArr)) {
            return BDLocationAgent.getLastKnownLocation(obj);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/Object;)Lcom/bytedance/bdlocation/BDLocation;");
        extraInfo.setHashTokenValue(339927330);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101327, "com/bytedance/bdlocation/init/BDLocationAgent", "getLastKnownLocation", BDLocationAgent.class, objArr, "com.bytedance.bdlocation.BDLocation", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101327, "com/bytedance/bdlocation/init/BDLocationAgent", "getLastKnownLocation", BDLocationAgent.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (BDLocation) resultPreInvoke.getReturnValue();
        }
        BDLocation lastKnownLocation = BDLocationAgent.getLastKnownLocation(obj);
        heliosApiHook.postInvoke(101327, "com/bytedance/bdlocation/init/BDLocationAgent", "getLastKnownLocation", BDLocationAgent.class, objArr, lastKnownLocation, extraInfo, true);
        return lastKnownLocation;
    }

    @Override // X.C1A0C
    public final boolean LIZJ() {
        return this.LJII;
    }

    @Override // X.C1A0C
    public final void stopScanTask() {
        BDShakeHelper.stopScanTask();
    }

    @Override // X.C1A0C
    public final boolean LJI() {
        return BDLocationConfig.shouldRequestLocation();
    }

    @Override // X.C1A0C
    public final void LJII() {
        BDLocationClient bDLocationClient = this.LJFF;
        if (bDLocationClient != null) {
            bDLocationClient.stopLocation();
        }
    }

    public static Map LJIILL() {
        boolean z;
        boolean z2;
        try {
            HashMap map = new HashMap();
            List<C824490WFw> listLJIIZILJ = PermissionKeeperBusinessService.LIZ().LJIIZILJ();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listLJIIZILJ) {
                String str = ((C824490WFw) obj).LIZ;
                Object arrayList = linkedHashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(str, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                int size = ((List) entry.getValue()).size();
                Object key = entry.getKey();
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : iterable) {
                    if (((C824490WFw) obj2).LIZLLL == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    arrayList4.add(((C824490WFw) it.next()).LIZJ);
                }
                arrayList2.add(TuplesKt.to(key, new C1987307jg(arrayList4, size)));
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                Object first = pair.getFirst();
                if (Build.VERSION.SDK_INT >= 31) {
                    if (!((C1987307jg) pair.getSecond()).LIZ.isEmpty()) {
                        z = true;
                    }
                    z = false;
                } else if (((C1987307jg) pair.getSecond()).LIZ.size() == ((C1987307jg) pair.getSecond()).LIZIZ) {
                    z = true;
                } else {
                    z = false;
                }
                map.put(first, Boolean.valueOf(z));
            }
            return map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.loc2.bdl4", "gsceperes", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    @Override // X.C1A0C
    public final void LJFF(boolean z) {
        this.LJI = z;
    }

    @Override // X.C1A0C
    public final void LJIIIZ(Cert cert) {
        BDShakeHelper.startScanTask(cert);
    }

    @Override // X.C1A0C
    public final LocationResult LJIIJJI(Cert cert) {
        try {
            BDLocation bDLocationLJIIL = LJIIL(cert);
            if (bDLocationLJIIL != null) {
                return C16E8.LIZ(bDLocationLJIIL);
            }
            return null;
        } catch (BDLocationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.bdl4", "gloc1fca", "com/bytedance/bdlocation/exception/BDLocationException", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJIIZILJ(boolean z) {
        if (z == ((BackgroundProvider) this.LJIIIIZZ.getValue()).isBackground()) {
            return;
        }
        ((BackgroundProvider) this.LJIIIIZZ.getValue()).onAppBackgroundSwitch(z);
    }

    @Override // X.C1A0C
    public final void LJIIIIZZ(Cert cert, boolean z) {
        BDLocationAgent.getLightLocation(cert, "", z);
    }

    @Override // X.C1A0C
    public final LocationResult LJ(Cert cert, boolean z) {
        try {
            BDLocation bDLocationLJIILIIL = LJIILIIL(cert, z);
            if (bDLocationLJIILIIL != null) {
                return C16E8.LIZ(bDLocationLJIILIIL);
            }
            return null;
        } catch (BDLocationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.bdl4", "gloc1fca", "com/bytedance/bdlocation/exception/BDLocationException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.C1A0C
    public final void LIZLLL(Cert cert, LocationCallback callback) {
        LocationResult locationResultLIZ;
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            BDLocation bDLocationLJIILJJIL = LJIILJJIL(cert);
            if (bDLocationLJIILJJIL != null) {
                locationResultLIZ = C16E8.LIZ(bDLocationLJIILJJIL);
            } else {
                locationResultLIZ = null;
            }
            callback.onLocationSuccess(locationResultLIZ);
        } catch (BDLocationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.bdl4", "gloc1fca", "com/bytedance/bdlocation/exception/BDLocationException", ProfileManager.VERSION);
            callback.onLocationError(new LocationException(e.getCode(), null, e.getDetailMessage(), ExceptionFrom.LOCATION_SDK));
        }
    }

    public final void LJIILLIIL(BDLocation bDLocation, LocationCallback locationCallback) {
        if (bDLocation != null && !bDLocation.isEmpty()) {
            LocationResult locationResultLIZ = C16E8.LIZ(bDLocation);
            this.LJ = locationResultLIZ;
            if (locationCallback != null) {
                locationCallback.onLocationSuccess(locationResultLIZ);
            }
            if (!bDLocation.isCache() && this.LJ != null && this.LIZJ) {
                String str = String.format(this.LIZ.getResources().getText(R.string.__res_0x7f117365).toString(), Arrays.copyOf(new Object[]{String.valueOf(bDLocation.getLatitude()), String.valueOf(bDLocation.getLongitude()), bDLocation.getAddress()}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.LIZ, str, 1));
            }
        }
    }

    @Override // X.C1A0C
    public final void LIZ(Cert cert, String busiName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(busiName, "busiName");
        Intrinsics.checkNotNullParameter(null, "callback");
        BDShakeHelper.startShakeUpload(cert, busiName, jSONObject, new ShakeUploadCallback() { // from class: X.19z1
            @Override // com.bytedance.bdlocation_impl.shake.ShakeUploadCallback
            public final void onSuccess() {
                throw null;
            }

            @Override // com.bytedance.bdlocation_impl.shake.ShakeUploadCallback
            public final void onError(BDLocationException bDLocationException) {
                String code;
                List<Throwable> causes;
                String detailMessage;
                if (bDLocationException != null) {
                    code = bDLocationException.getCode();
                    causes = bDLocationException.getCauses();
                    detailMessage = bDLocationException.getDetailMessage();
                } else {
                    code = null;
                    causes = null;
                    detailMessage = null;
                }
                new LocationException(code, causes, detailMessage, null);
                throw null;
            }
        });
    }

    @Override // X.C1A0C
    public final void LJIIJ(Cert cert, final LocationCallback locationCallback, boolean z) {
        BDLocationClientOption bDLocationClientOption = new BDLocationClientOption();
        bDLocationClientOption.setBpeaCert(cert);
        bDLocationClientOption.setLatestAdminVersion(z);
        BDLocationClient bDLocationClient = this.LJFF;
        if (bDLocationClient != null) {
            bDLocationClient.setClientOption(bDLocationClientOption);
        }
        BDLocationClient bDLocationClient2 = this.LJFF;
        if (bDLocationClient2 != null) {
            bDLocationClient2.startLocation(new BDLocationCallback() { // from class: X.19z0
                @Override // com.bytedance.bdlocation.callback.BDLocationCallback
                public final void onError(BDLocationException bDLocationException) {
                    List<Throwable> causes;
                    String detailMessage;
                    LocationCallback locationCallback2 = locationCallback;
                    if (locationCallback2 != null) {
                        String code = null;
                        if (bDLocationException != null) {
                            code = bDLocationException.getCode();
                            causes = bDLocationException.getCauses();
                            detailMessage = bDLocationException.getDetailMessage();
                        } else {
                            causes = null;
                            detailMessage = null;
                        }
                        locationCallback2.onLocationError(new LocationException(code, causes, detailMessage, null));
                    }
                }

                @Override // com.bytedance.bdlocation.callback.BDLocationCallback
                public final void onLocationChanged(BDLocation bDLocation) {
                    Object[] objArr = {bDLocation};
                    if (!(HeliosOptimize.shouldSkip(101330, this, objArr) | HeliosOptimize.shouldSkip(101330, this))) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/bytedance/bdlocation/BDLocation;)V");
                        extraInfo.setHashTokenValue(592013739);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(101330, "com/ss/android/ugc/aweme/location/BDLocationImpl$contiLocate$1", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                    this.LIZ.LJIILLIIL(bDLocation, locationCallback);
                }
            });
        }
    }

    @Override // X.C1A0C
    public final void LIZIZ(Cert cert, boolean z, final C1251710iZK c1251710iZK, C1014360cOV config) throws JSONException {
        Intrinsics.checkNotNullParameter(config, "config");
        int i = 0;
        if (!config.LIZLLL) {
            Application context = this.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == -1) {
                return;
            }
        }
        BDLocationClient bDLocationClient = this.LJFF;
        if (bDLocationClient == null) {
            return;
        }
        BDLocationClientOption bDLocationClientOption = new BDLocationClientOption();
        bDLocationClientOption.setBpeaCert(cert);
        bDLocationClientOption.setLatestAdminVersion(z);
        if (!this.LJI && config.LIZ) {
            i = 2;
        }
        bDLocationClientOption.setLocationMode(i);
        bDLocationClientOption.setExtra(config.LIZIZ);
        bDLocationClientOption.setHostSwitchThreadDuration(config.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("host switch thread time: ");
        sb.append(config.LIZJ);
        Logger.i("BDLocation", StringBuilderCache.release(sb));
        bDLocationClient.setClientOption(bDLocationClientOption);
        bDLocationClient.getLocation(new BDLocationCallback() { // from class: X.19yz
            @Override // com.bytedance.bdlocation.callback.BDLocationCallback
            public final void onError(BDLocationException bDLocationException) {
                String code;
                List<Throwable> causes;
                Map<String, String> extra;
                String str;
                C21761819zR c21761819zR = this.LIZ;
                LocationCallback locationCallback = c1251710iZK;
                c21761819zR.getClass();
                String detailMessage = null;
                if (bDLocationException != null && StringsKt__StringsJVMKt.equals("AMap", bDLocationException.getSdkName(), false) && (extra = bDLocationException.getExtra()) != null && (str = extra.get("locate_fail_amap_code")) != null) {
                    if (str instanceof Integer) {
                        if (!Intrinsics.areEqual((Object) str, (Object) 12)) {
                            Intrinsics.areEqual((Object) str, (Object) 13);
                        }
                    } else if (!StringsKt__StringsJVMKt.equals("12", str, true)) {
                        StringsKt__StringsJVMKt.equals("13", str, true);
                    }
                }
                if (locationCallback != null) {
                    if (bDLocationException != null) {
                        code = bDLocationException.getCode();
                        causes = bDLocationException.getCauses();
                        detailMessage = bDLocationException.getDetailMessage();
                    } else {
                        code = null;
                        causes = null;
                    }
                    locationCallback.onLocationError(new LocationException(code, causes, detailMessage, null));
                }
            }

            @Override // com.bytedance.bdlocation.callback.BDLocationCallback
            public final void onLocationChanged(BDLocation bDLocation) {
                Object[] objArr = {bDLocation};
                if (!(HeliosOptimize.shouldSkip(101330, this, objArr) | HeliosOptimize.shouldSkip(101330, this))) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/bytedance/bdlocation/BDLocation;)V");
                    extraInfo.setHashTokenValue(-373880810);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(101330, "com/ss/android/ugc/aweme/location/BDLocationImpl$locate$1$2", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                this.LIZ.LJIILLIIL(bDLocation, c1251710iZK);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49, types: [X.0XNr] */
    public C21761819zR(final Application mApplication, C1A0A mSettings, final C1A06 getRestrictMode, SimpleLocationHelper initFinishedCallback, C1A05 dyHostInfoProvider) {
        Intrinsics.checkNotNullParameter(mApplication, "mApplication");
        Intrinsics.checkNotNullParameter(mSettings, "mSettings");
        Intrinsics.checkNotNullParameter(getRestrictMode, "getRestrictMode");
        Intrinsics.checkNotNullParameter(initFinishedCallback, "initFinishedCallback");
        Intrinsics.checkNotNullParameter(dyHostInfoProvider, "dyHostInfoProvider");
        this.LIZ = mApplication;
        this.LIZIZ = mSettings;
        this.LIZJ = false;
        this.LIZLLL = dyHostInfoProvider;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS343S0000000_45.get$arr$(10));
        this.LJIIIIZZ = lazy;
        TTSettingDataManager.INSTANCE.registerTTSettingDataJSONObjectCallback(new TTSettingJSONObjectCallback() { // from class: X.19zd
            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public final void onFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public final void onSuccess(JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_key_BDUGLocationKit")) != null) {
                    BDLocationAgent.updateSettings(mApplication, jSONObjectOptJSONObject);
                }
            }
        });
        LocationInitConfig.Builder builder = new LocationInitConfig.Builder(mApplication);
        builder.setBaseUrl(mSettings.LIZ);
        builder.setRestrictedMode(new BDRestrictedMode() { // from class: X.19zc
            @Override // com.bytedance.bdlocation.callback.BDRestrictedMode
            public final int getRestrictedMode() {
                getRestrictMode.getClass();
                if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode()) {
                    return 2;
                }
                return 1;
            }
        });
        builder.setCustomNetworkApi(new ICustomNetworkApi() { // from class: X.19zx
            @Override // com.bytedance.bdlocation.network.ICustomNetworkApi
            public final SsResponse<String> doPost(String str, String str2, Map<String, String> map, Map<String, String> map2, List<Header> list, boolean z) {
                InterfaceC21765219zz interfaceC21765219zz = this.LIZ.LIZIZ.LIZLLL;
                if (interfaceC21765219zz != null) {
                    return interfaceC21765219zz.LIZIZ(str, str2, map, map2, list);
                }
                return null;
            }

            @Override // com.bytedance.bdlocation.network.ICustomNetworkApi
            public final String doPostJson(String str, String str2, Map<String, String> map, TypedOutput typedOutput, List<Header> list, boolean z) {
                InterfaceC21765219zz interfaceC21765219zz = this.LIZ.LIZIZ.LIZLLL;
                if (interfaceC21765219zz != null) {
                    return interfaceC21765219zz.LIZ(str, str2, map, typedOutput, list);
                }
                return null;
            }
        });
        builder.setALogPrinter(new Printer() { // from class: X.19nW
            @Override // com.bytedance.bdlocation.log.Printer
            public final void d(String str, String str2, Throwable th) {
                ALog.d(str, str2);
            }

            @Override // com.bytedance.bdlocation.log.Printer
            public final void e(String str, String str2, Throwable th) {
                ALog.e(str, str2);
            }

            @Override // com.bytedance.bdlocation.log.Printer
            public final void i(String str, String str2, Throwable th) {
                ALog.i(str, str2);
            }

            @Override // com.bytedance.bdlocation.log.Printer
            public final void v(String str, String str2, Throwable th) {
                ALog.v(str, str2);
            }

            @Override // com.bytedance.bdlocation.log.Printer
            public final void w(String str, String str2, Throwable th) {
                ALog.w(str, str2);
            }
        });
        builder.setBackgroundProvider((BackgroundProvider) lazy.getValue());
        builder.isPrivacyConfirmed(PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy());
        HashMap map = new HashMap();
        TokenCert.Companion companion = TokenCert.Companion;
        map.put("init_cert", companion.with("bpea-init_settings"));
        TokenCert tokenCertWith = companion.with("bpea-bdlocation_cold_boot_upload_location");
        tokenCertWith.auth("wwac");
        map.put("coldstart_cert", tokenCertWith);
        TokenCert tokenCertWith2 = companion.with("bpea-bdlocation_poll_upload_location");
        tokenCertWith2.auth("sktk");
        map.put("poll_cert", tokenCertWith2);
        TokenCert tokenCertWith3 = companion.with("bpea-bdlocation_network_change_upload_location");
        tokenCertWith3.auth("sktk");
        map.put("network_change_cert", tokenCertWith3);
        builder.setBpeaCerts(map);
        builder.setLocal(mSettings.LIZIZ);
        builder.setWorldView("CN");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        builder.setAppId(String.valueOf(appContextManager.getAppId()));
        builder.setDid(TeaAgent.getServerDeviceId());
        builder.setChannel(appContextManager.getChannel());
        builder.setAppVersion(String.valueOf(appContextManager.getVersionCode()));
        builder.setUpdateVersionCode(String.valueOf(appContextManager.getUpdateVersionCode()));
        builder.setPackageName(appContextManager.getApplicationContext().getPackageName());
        builder.setAppBootTime(ColdBootLocateManager.LIZ());
        builder.setPollingUpload(true);
        builder.setILocationInfoExtra(new ILocationInfoExtra() { // from class: X.0WgX
            @Override // com.bytedance.bdlocation.callback.ILocationInfoExtra
            public final JSONObject getSubmitExtra() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    String strLJI = PermissionKeeperBusinessService.LIZ().LJI(null);
                    jSONObject.putOpt("scene_permission_enable", Boolean.valueOf(PermissionKeeperBusinessService.LIZ().isEnable()));
                    jSONObject.putOpt(Scene.SCENE_SERVICE, strLJI);
                    return jSONObject;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.loc2.BDLocationImpl$init$4", "getSubmitExtra", "java/lang/Throwable", ProfileManager.VERSION);
                    return new JSONObject();
                }
            }

            @Override // com.bytedance.bdlocation.callback.ILocationInfoExtra
            public final JSONObject getDeviceInfoExtra() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.putOpt("scene_permission_enable", Boolean.valueOf(PermissionKeeperBusinessService.LIZ().isEnable()));
                    this.LIZ.getClass();
                    Map mapLJIILL = C21761819zR.LJIILL();
                    if (mapLJIILL != null) {
                        for (Map.Entry entry : ((HashMap) mapLJIILL).entrySet()) {
                            jSONObject2.putOpt((String) entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject.putOpt("scenes", jSONObject2);
                    return jSONObject;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.loc2.BDLocationImpl$init$4", "getDeviceInfoExtra", "java/lang/Throwable", ProfileManager.VERSION);
                    return new JSONObject();
                }
            }
        });
        builder.setDYHostInfoProvider(new IDYHostInfoProvider() { // from class: X.19na
            @Override // com.bytedance.bdlocation.callback.IDYHostInfoProvider
            public final boolean isPersonalizedRecommendationEnable() {
                android.util.Pair pair;
                this.LIZ.LIZLLL.getClass();
                try {
                    if (ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn() && !ComplianceBusinessServiceImpl.LIZ().isGuestMode()) {
                        pair = new android.util.Pair(1, null);
                    } else {
                        pair = new android.util.Pair(0, null);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.loc2.loc23", "lambda$generateImpl$1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    pair = new android.util.Pair(-1, th);
                }
                Integer num = (Integer) pair.first;
                if (num != null && num.intValue() == 1) {
                    return true;
                }
                Integer num2 = (Integer) pair.first;
                if (num2 != null && num2.intValue() == 0) {
                    return false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to retrieve the personalized toggle status.");
                sb.append(pair.second);
                Logger.e(StringBuilderCache.release(sb), (Throwable) pair.second);
                return false;
            }
        });
        builder.setPermissionChecker(new IPermissionChecker() { // from class: X.0WgY
            @Override // com.bytedance.bdlocation.callback.IPermissionChecker
            public final int systemCheckSelfPermission(Context context, String permission) {
                IPermissionKeeperBusinessService iPermissionKeeperBusinessServiceLIZ;
                int iLJJIIJZLJL;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(permission, "permission");
                try {
                    iPermissionKeeperBusinessServiceLIZ = PermissionKeeperBusinessService.LIZ();
                    iLJJIIJZLJL = iPermissionKeeperBusinessServiceLIZ.LJJIIJZLJL(permission);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.loc2.BDLocationImpl$init$6", "systemCheckSelfPermission", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                if (iPermissionKeeperBusinessServiceLIZ.isEnable() && iLJJIIJZLJL != -1) {
                    this.LIZ.getClass();
                    Map mapLJIILL = C21761819zR.LJIILL();
                    if (mapLJIILL != null) {
                        Iterator it = ((HashMap) mapLJIILL).entrySet().iterator();
                        while (it.hasNext()) {
                            if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                                return 0;
                            }
                        }
                    }
                    return -1;
                }
                return iLJJIIJZLJL;
            }
        });
        LocationInitConfig locationInitConfigBuild = builder.build();
        if (!BDLocationAgent.isInit()) {
            BDLocationAgent.init(locationInitConfigBuild);
            synchronized (this) {
                this.LJII = true;
                initFinishedCallback.onInitFinished();
            }
        }
        try {
            PermissionKeeperBusinessService.LIZ().LJIJJ(new InterfaceC832970WfE() { // from class: X.0XNr
                @Override // X.InterfaceC832970WfE
                public final void LIZ(String source, String sceneId, String permission) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(sceneId, "sceneId");
                    Intrinsics.checkNotNullParameter(permission, "permission");
                    System.out.println((Object) "BDLocation: onToggleScenePermission invoked.");
                    if (Intrinsics.areEqual("android.permission.ACCESS_FINE_LOCATION", permission)) {
                        try {
                            System.out.println((Object) "BDLocation: onToggleScenePermission: invoke BDLocationSceneStatusCallback.onChanged.");
                            ISceneStatusCallback sceneStatusCallback = BDLocationAgent.getSceneStatusCallback();
                            if (sceneStatusCallback != null) {
                                sceneStatusCallback.onChanged();
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.loc2.BDLocationImpl$init$8", "onToggleScenePermission", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.loc2.bdl4", "in", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        Logger.setEnabled(this.LIZIZ.LIZJ);
        if (C084900Dk.LIZ) {
            boolean zIsUserAgreePrivacyPolicy = PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
            AMapLocationClient.updatePrivacyShow(mApplication, zIsUserAgreePrivacyPolicy, zIsUserAgreePrivacyPolicy);
            AMapLocationClient.updatePrivacyAgree(mApplication, zIsUserAgreePrivacyPolicy);
        }
        this.LJFF = new BDLocationClient(this.LIZ);
    }
}
