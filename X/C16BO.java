package X;

import Y.ACListenerS540S0100000_12;
import Y.ACListenerS562S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import androidx.core.app.ActivityCompat;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.bridge.common.method.XGetCurrentGCJLocationMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16BO, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16BO extends C16BW implements LocationCallback, ActivityResultListener, StatefulMethod {
    public CompletionBlock<C16BZ> d;
    public Context e;
    public boolean f;
    public boolean g;
    public String h;
    public int i;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    public final void LIZJ() {
        Context context = this.e;
        if (context instanceof Activity) {
            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
            int i = 1;
            if (!companion.isLocationPermissionsGranted()) {
                this.i = 1;
                companion.getINSTANCE().requestLocationPermissionWithCertification((Activity) context, TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_requestpermission"), new C0L2B() { // from class: X.15MY
                    @Override // X.C0L2B
                    public final void onPermissionDenied() {
                        Activity activity;
                        C16BO c16bo = this.LIZ;
                        Object obj = c16bo.e;
                        if ((obj instanceof Activity) && (activity = (Activity) obj) != null) {
                            String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
                            if (ActivityCompat.shouldShowRequestPermissionRationale(activity, strArr[0]) && ActivityCompat.shouldShowRequestPermissionRationale(activity, strArr[1])) {
                                c16bo.LJ(null, 0, null);
                                return;
                            }
                            if (obj instanceof IActivityResult) {
                                ((IActivityResult) obj).setActivityResultListener(c16bo);
                            } else if (obj instanceof C14RO) {
                                Object baseContext = ((ContextWrapper) obj).getBaseContext();
                                if (baseContext instanceof IActivityResult) {
                                    ((IActivityResult) baseContext).setActivityResultListener(c16bo);
                                }
                            }
                            C15MR.LIZIZ(activity, new ACListenerS540S0100000_12(activity, 27), new ACListenerS562S0100000_42(c16bo, 13));
                        }
                    }

                    @Override // X.C0L2B
                    public final void onPermissionGranted() {
                        C16BO c16bo = this.LIZ;
                        if (c16bo.g) {
                            String str = c16bo.h;
                            if (str != null && str.length() != 0) {
                                C16BO c16bo2 = this.LIZ;
                                TokenCert tokenCertWith = TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_tryToLocate_immediately_with_auth_new");
                                tokenCertWith.auth(str);
                                c16bo2.getClass();
                                SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(tokenCertWith, c16bo2);
                                return;
                            }
                            C16BO c16bo3 = this.LIZ;
                            TokenCert tokenCertWith2 = TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_tryToLocate_immediately");
                            c16bo3.getClass();
                            SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(tokenCertWith2, c16bo3);
                            return;
                        }
                        SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_requestpermission_getcache"), new C15MZ(c16bo));
                    }
                });
                return;
            }
            if (this.g) {
                String str = this.h;
                if (str != null && str.length() != 0 && str != null) {
                    SimpleLocationHelper instance = companion.getINSTANCE();
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_handleAlreadyGranted_forceLocate_with_auth_new");
                    tokenCertWith.auth(str);
                    instance.tryToLocate(tokenCertWith, this);
                    return;
                }
                companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_handleAlreadyGranted_forceLocate"), this);
                return;
            }
            LocationResult locationFromCache = companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_handleAlreadyGranted_getLocationFromCache"));
            if (locationFromCache == null || !locationFromCache.isValid()) {
                i = 0;
            }
            LJ(locationFromCache, i, null);
            return;
        }
        LIZLLL();
    }

    public final void LIZLLL() {
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (companion.isLocationEnabled()) {
            if (this.g) {
                String str = this.h;
                if (str != null && str.length() != 0 && str != null) {
                    SimpleLocationHelper instance = companion.getINSTANCE();
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-getCurrentGCJLocation_xbridge_silent_true_forcelocate_true_with_auth_new");
                    tokenCertWith.auth(str);
                    instance.tryToLocate(tokenCertWith, this);
                    return;
                }
                companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-getCurrentGCJLocation_xbridge_silent_true_forcelocate_true"), this);
                return;
            }
            companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_silent_getcache"), new C15MZ(this));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLocationWithoutDialog...未通过定位前置校验！isLocationPermissionsGranted = ");
        sb.append(companion.isLocationPermissionsGranted());
        sb.append(", isLocationServiceEnabled = ");
        sb.append(companion.isLocationServiceEnabled());
        LJ(null, 0, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.location.LocationCallback
    public final void onLocationError(LocationException locationException) {
        Intrinsics.checkNotNullParameter(locationException, "locationException");
        LJ(null, 0, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    @Override // com.ss.android.ugc.aweme.location.LocationCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLocationSuccess(com.ss.android.ugc.aweme.location.LocationResult r3) {
        /*
            r2 = this;
            if (r3 == 0) goto Le
            boolean r0 = r3.isValid()
            r1 = 1
            if (r0 != r1) goto Le
        L9:
            r0 = 0
            r2.LJ(r3, r1, r0)
            return
        Le:
            r1 = 0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16BO.onLocationSuccess(com.ss.android.ugc.aweme.location.LocationResult):void");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        if (i != 1911) {
            return true;
        }
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (companion.isLocationEnabled()) {
            if (this.g) {
                String str = this.h;
                if (str != null && str.length() != 0 && str != null) {
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_onActivityResult_trylocate_immediately_with_auth_new");
                    tokenCertWith.auth(str);
                    companion.getINSTANCE().tryToLocate(tokenCertWith, this);
                    return true;
                }
                companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_onActivityResult_trylocate_immediately"), this);
                return true;
            }
            companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_activityresult_getcache"), new C15MZ(this));
            return true;
        }
        LJ(null, 0, null);
        return true;
    }

    public final void LJ(LocationResult locationResult, int i, String str) {
        String str2;
        String string;
        String string2;
        String city;
        String string3;
        String city2;
        String string4;
        if (this.f) {
            return;
        }
        String strLIZJ = C1006140cBF.LIZJ();
        if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
            str2 = "";
        } else {
            str2 = "0";
        }
        InterfaceC20774916Bc interfaceC20774916Bc = (InterfaceC20774916Bc) XBridgeKTXKt.createXModel(InterfaceC20774916Bc.class);
        if (locationResult == null || (string = Double.valueOf(locationResult.getLatitude()).toString()) == null) {
            string = str2;
        }
        interfaceC20774916Bc.setLatitude(string);
        if (locationResult == null || (string2 = Double.valueOf(locationResult.getLongitude()).toString()) == null) {
            string2 = str2;
        }
        interfaceC20774916Bc.setLongitude(string2);
        interfaceC20774916Bc.setPopSelect(Integer.valueOf(this.i));
        interfaceC20774916Bc.setCityCode(strLIZJ);
        interfaceC20774916Bc.setCityName(C1006140cBF.LJFF());
        CompletionBlock<C16BZ> completionBlock = null;
        if (locationResult != null) {
            city = locationResult.getCity();
        } else {
            city = null;
        }
        interfaceC20774916Bc.setRealCityName(city);
        C16BZ c16bz = (C16BZ) XBridgeKTXKt.createXModel(C16BZ.class);
        if (locationResult == null || (string3 = Double.valueOf(locationResult.getLatitude()).toString()) == null) {
            string3 = str2;
        }
        c16bz.setLatitude(string3);
        if (locationResult != null && (string4 = Double.valueOf(locationResult.getLongitude()).toString()) != null) {
            str2 = string4;
        }
        c16bz.setLongitude(str2);
        c16bz.setPopSelect(Integer.valueOf(this.i));
        c16bz.setCityCode(strLIZJ);
        c16bz.setCityName(C1006140cBF.LJFF());
        if (locationResult != null) {
            city2 = locationResult.getCity();
        } else {
            city2 = null;
        }
        c16bz.setRealCityName(city2);
        c16bz.setData(interfaceC20774916Bc);
        c16bz.setCode(Integer.valueOf(i));
        if (str == null) {
            str = "";
        }
        c16bz.setDesc(str);
        CompletionBlock<C16BZ> completionBlock2 = this.d;
        if (completionBlock2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bridgeCallback");
        } else {
            completionBlock = completionBlock2;
        }
        completionBlock.onRawSuccess(c16bz);
        this.f = true;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        boolean z;
        ContextProviderFactory contextProviderFactory;
        Context context;
        InterfaceC20775016Bd params = (InterfaceC20775016Bd) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        if (C1491220ond.LIZ()) {
            XGetCurrentGCJLocationMethod xGetCurrentGCJLocationMethod = new XGetCurrentGCJLocationMethod();
            xGetCurrentGCJLocationMethod.setProviderFactory(getContextProviderFactory());
            xGetCurrentGCJLocationMethod.handle(params, callback, type);
            return;
        }
        try {
            XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
            Context context2 = null;
            if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (context = (Context) contextProviderFactory.provideInstance(Context.class)) != null) {
                context2 = context;
            } else {
                XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                if (contextProviderFactory3 != null) {
                    context2 = (Context) contextProviderFactory3.provideInstance(Context.class);
                }
            }
            this.e = context2;
            this.d = callback;
            boolean z2 = true;
            if (params.getSilent().intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            Number forceLocate = params.getForceLocate();
            if (forceLocate == null || forceLocate.intValue() != 1) {
                z2 = false;
            }
            this.g = z2;
            this.h = params.getForceLocateAuth();
            this.f = false;
            if (!z) {
                LIZJ();
            } else {
                LIZLLL();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.xge9", "h", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
        }
    }
}
