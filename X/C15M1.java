package X;

import Y.ACListenerS554S0100000_30;
import Y.ACListenerS63S0101000_12;
import android.app.Activity;
import android.content.Intent;
import android.util.SparseArray;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.RequestLocationPermissionHelper;
import com.ss.android.ugc.aweme.poi.bean.GuideViewType;
import com.ss.android.ugc.aweme.poi.bean.InAppDialogStyle;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15M1, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15M1 implements C15MI, ActivityResultListener {
    public static final C15M1 a = new C15M1();
    public static final SparseArray<C15M9> b = new SparseArray<>();

    @Override // X.C15MI
    public final C20726815wt LIZIZ() {
        return C20726815wt.LIZIZ;
    }

    @Override // X.C15MI
    public final void LJ() {
        C19843212df.LIZ();
    }

    @Override // X.C15MI
    public final boolean LIZJ() {
        return SimpleLocationHelper.Companion.isLocationServiceEnabled();
    }

    @Override // X.C15MI
    public final boolean LIZLLL() {
        return SimpleLocationHelper.Companion.isLocationPermissionsGranted();
    }

    @Override // X.C15MI
    public final boolean isLocationEnabled() {
        return SimpleLocationHelper.Companion.isLocationEnabled();
    }

    @Override // X.C15MI
    public final boolean LJFF() {
        try {
            return SimpleLocationHelper.Companion.isLocationEnabledAllowCache();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.hos.loc2.lif57", "isloc1ena2allca", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.C15MI
    public final Map<String, Object> LJIIJ(Map<String, ? extends Object> map) {
        return C20546015Lb.LIZ(map);
    }

    @Override // X.C15MI
    public final C1908300zeL LJI(TokenCert cert) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        return LJIILLIIL(SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCacheAllowCheckPermissionFromCache(cert));
    }

    @Override // X.C15MI
    public final C1908300zeL LJIIIIZZ(TokenCert cert) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        return LJIILLIIL(SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(cert));
    }

    public final InAppDialogStyle LJIIZILJ(Number number) {
        if (Intrinsics.areEqual((Object) number, (Object) 2)) {
            return InAppDialogStyle.BOTTOM_BAR;
        }
        if (Intrinsics.areEqual((Object) number, (Object) 1)) {
            return InAppDialogStyle.BOTTOM;
        }
        return InAppDialogStyle.MIDDLE;
    }

    public static C1908300zeL LJIILLIIL(LocationResult locationResult) {
        double latitude;
        String city;
        C1908300zeL c1908300zeL = new C1908300zeL();
        double longitude = 0.0d;
        if (locationResult != null) {
            latitude = locationResult.getLatitude();
        } else {
            latitude = 0.0d;
        }
        c1908300zeL.LIZ = latitude;
        if (locationResult != null) {
            longitude = locationResult.getLongitude();
        }
        c1908300zeL.LIZIZ = longitude;
        if (locationResult != null) {
            city = locationResult.getCity();
        } else {
            city = null;
        }
        c1908300zeL.LIZJ = city;
        if (locationResult != null) {
            locationResult.getCityCode();
            locationResult.getDistrictCode();
            locationResult.getProvinceCode();
        }
        return c1908300zeL;
    }

    @Override // X.C15MI
    public final void LJIIJJI(TokenCert cert, final C15MW c15mw) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(cert, new LocationCallback() { // from class: X.15MU
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                C15MW c15mw2 = c15mw;
                if (c15mw2 != null) {
                    C15M1.a.getClass();
                    c15mw2.LIZ(C15M1.LJIILLIIL(locationResult));
                }
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                Intrinsics.checkNotNullParameter(locationException, "locationException");
                C15MW c15mw2 = c15mw;
                if (c15mw2 != null) {
                    C15M1.a.getClass();
                    C15MV c15mv = new C15MV();
                    locationException.getCode();
                    c15mv.LIZ = locationException.getCauses();
                    locationException.getDetailMessage();
                    c15mw2.LIZIZ(c15mv);
                }
            }
        });
    }

    @Override // X.C15MI
    public final void LJIILL(TokenCert cert, final C20548615Mb c20548615Mb) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(cert, new LocationCallback() { // from class: X.15MT
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                C15MW c15mw = c20548615Mb;
                if (c15mw != null) {
                    C15M1.a.getClass();
                    c15mw.LIZ(C15M1.LJIILLIIL(locationResult));
                }
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                Intrinsics.checkNotNullParameter(locationException, "locationException");
                C15MW c15mw = c20548615Mb;
                if (c15mw != null) {
                    C15M1.a.getClass();
                    C15MV c15mv = new C15MV();
                    locationException.getCode();
                    c15mv.LIZ = locationException.getCauses();
                    locationException.getDetailMessage();
                    c15mw.LIZIZ(c15mv);
                }
            }
        });
    }

    @Override // X.C15MI
    public final void LJII(FragmentActivity currentActivity, Function0 function0, Function0 function02) {
        Intrinsics.checkNotNullParameter(currentActivity, "currentActivity");
        new C20546515Lg(function0, function02).LIZIZ(currentActivity);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        SparseArray<C15M9> sparseArray = b;
        C15M9 c15m9 = sparseArray.get(i);
        sparseArray.remove(i);
        if (c15m9 != null) {
            c15m9.LIZ();
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C15MI
    public final void LJIILJJIL(Activity activity, Function0 responseError, C20548515Ma c20548515Ma) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(responseError, "responseError");
        int iHashCode = activity.hashCode() + 1911;
        b.put(iHashCode, c20548515Ma);
        String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
        if (ActivityCompat.shouldShowRequestPermissionRationale(activity, strArr[0]) && ActivityCompat.shouldShowRequestPermissionRationale(activity, strArr[1])) {
            responseError.invoke();
            return;
        }
        if (activity instanceof IActivityResult) {
            ((IActivityResult) activity).setActivityResultListener(this);
        } else if (activity instanceof C14RO) {
            Object baseContext = activity.getBaseContext();
            if (baseContext instanceof IActivityResult) {
                ((IActivityResult) baseContext).setActivityResultListener(this);
            }
        }
        C15MR.LIZIZ(activity, new ACListenerS63S0101000_12(activity, iHashCode, 1), new ACListenerS554S0100000_30(responseError, 88));
    }

    @Override // X.C15MI
    public final void LJIIIZ(Activity activity, TokenCert cert, final Function0<Unit> onPermissionGranted, final Function0<Unit> onPermissionDenied) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(onPermissionGranted, "onPermissionGranted");
        Intrinsics.checkNotNullParameter(onPermissionDenied, "onPermissionDenied");
        SimpleLocationHelper.Companion.getINSTANCE().requestLocationPermissionWithCertification(activity, cert, new C0L2B() { // from class: X.14QY
            @Override // X.C0L2B
            public final void onPermissionDenied() {
                onPermissionDenied.invoke();
            }

            @Override // X.C0L2B
            public final void onPermissionGranted() {
                onPermissionGranted.invoke();
            }
        });
    }

    @Override // X.C15MI
    public final void LJIIL(Activity context, String enterFrom, final InterfaceC20546415Lf interfaceC20546415Lf, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        TokenCert tokenCert = C19843212df.LIZ;
        C15LU c15lu = new C15LU() { // from class: X.15Le
            @Override // X.C15LU
            public final void onPermissionGranted() {
                InterfaceC20546415Lf interfaceC20546415Lf2 = interfaceC20546415Lf;
                if (interfaceC20546415Lf2 != null) {
                    interfaceC20546415Lf2.onPermissionGranted();
                }
            }

            @Override // X.C15LU
            public void onPermissionEvent(int i, String str2) {
                C20546815Lj.onPermissionEvent(this, i, str2);
            }

            @Override // X.C15LU
            public final void LIZ(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                InterfaceC20546415Lf interfaceC20546415Lf2 = interfaceC20546415Lf;
                if (interfaceC20546415Lf2 != null) {
                    interfaceC20546415Lf2.onPermissionDenied();
                }
            }
        };
        boolean zIsLocationPermissionsGranted = SimpleLocationHelper.Companion.isLocationPermissionsGranted();
        C15LT c15lt = new C15LT();
        c15lt.LJII = true;
        C15LZ c15lz = new C15LZ(null, null, null, null);
        c15lz.LJ = true;
        C20545915La c20545915La = new C20545915La(true, zIsLocationPermissionsGranted, c15lt, c15lz);
        if (str != null) {
            c20545915La.LJI = str;
        }
        c20545915La.LJFF = GuideViewType.BOTTOM_BAR;
        c20545915La.LJ = true;
        iPoiServiceLLJJJJLIIL.LJJJJL(context, tokenCert, enterFrom, c15lu, c20545915La, Boolean.FALSE);
    }

    @Override // X.C15MI
    public final void LIZ(Activity activity, TokenCert cert, String enterFrom, final C20776816Bv c20776816Bv, C15M3 config, String str) {
        C20305614Qp c20305614Qp;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Integer num;
        Integer num2;
        Number number;
        String str8;
        String str9;
        String str10;
        String str11;
        Number number2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(config, "config");
        C15M2 c15m2 = config.LIZJ;
        if (c15m2 != null) {
            c20305614Qp = c15m2.LJ;
        } else {
            c20305614Qp = null;
        }
        Lazy<RequestLocationPermissionHelper> lazy = RequestLocationPermissionHelper.LIZJ;
        RequestLocationPermissionHelper requestLocationPermissionHelperLIZ = C1488460ojB.LIZ();
        C15LU c15lu = new C15LU() { // from class: X.15M4
            @Override // X.C15LU
            public final void onPermissionGranted() {
                C15M7 c15m7 = c20776816Bv;
                if (c15m7 != null) {
                    c15m7.onPermissionGranted();
                }
            }

            @Override // X.C15LU
            public void onPermissionEvent(int i, String str12) {
                C20546815Lj.onPermissionEvent(this, i, str12);
            }

            @Override // X.C15LU
            public final void LIZ(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                C15M7 c15m7 = c20776816Bv;
                if (c15m7 != null) {
                    c15m7.LIZ(i, errorMsg);
                }
            }
        };
        boolean z = config.LIZ;
        boolean z2 = config.LIZIZ;
        C15M2 c15m22 = config.LIZJ;
        if (c15m22 != null) {
            str2 = c15m22.LIZ;
            str3 = c15m22.LIZIZ;
            str4 = c15m22.LIZJ;
            str5 = c15m22.LIZLLL;
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
        }
        if (c20305614Qp != null) {
            str6 = c20305614Qp.LIZ;
            str7 = c20305614Qp.LIZIZ;
            num = c20305614Qp.LIZJ;
            num2 = c20305614Qp.LIZLLL;
        } else {
            str6 = null;
            str7 = null;
            num = null;
            num2 = null;
        }
        String str12 = str3;
        String str13 = str4;
        String str14 = str2;
        C15LT c15lt = new C15LT(str14, str12, str13, str5, new C20305714Qq(str6, str7, num, num2), 32);
        C15M1 c15m1 = a;
        if (c15m22 != null) {
            number = c15m22.LJFF;
        } else {
            number = null;
        }
        c15lt.LJI = c15m1.LJIIZILJ(number);
        C15M6 c15m6 = config.LIZLLL;
        if (c15m6 != null) {
            str8 = c15m6.LIZ;
            str9 = c15m6.LIZIZ;
            str10 = c15m6.LIZJ;
            str11 = c15m6.LIZLLL;
        } else {
            str8 = null;
            str9 = null;
            str10 = null;
            str11 = null;
        }
        C15LZ c15lz = new C15LZ(str8, str9, str10, str11);
        if (c15m6 != null) {
            number2 = c15m6.LJ;
        } else {
            number2 = null;
        }
        c15lz.LJFF = c15m1.LJIIZILJ(number2);
        C20545915La c20545915La = new C20545915La(z, z2, c15lt, c15lz);
        c20545915La.LJI = str;
        c20545915La.LJIIIZ = config.LJ;
        c20545915La.LJIIJ = config.LJFF;
        requestLocationPermissionHelperLIZ.LJII(activity, cert, c20545915La, c15lu, enterFrom, str);
    }

    @Override // X.C15MI
    public final void LJIILIIL(Activity activity, TokenCert cert, String enterFrom, final C20776916Bw c20776916Bw, C15M3 c15m3, String str, Boolean bool) {
        C20305614Qp c20305614Qp;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Integer num;
        Integer num2;
        Number number;
        String str8;
        String str9;
        String str10;
        String str11;
        Number number2;
        C20545915La c20545915La;
        C15M2 c15m2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (c15m3 != null && (c15m2 = c15m3.LIZJ) != null) {
            c20305614Qp = c15m2.LJ;
        } else {
            c20305614Qp = null;
        }
        Lazy<RequestLocationPermissionHelper> lazy = RequestLocationPermissionHelper.LIZJ;
        RequestLocationPermissionHelper requestLocationPermissionHelperLIZ = C1488460ojB.LIZ();
        C15LU c15lu = new C15LU() { // from class: X.15M5
            @Override // X.C15LU
            public final void onPermissionGranted() {
                C15M7 c15m7 = c20776916Bw;
                if (c15m7 != null) {
                    c15m7.onPermissionGranted();
                }
            }

            @Override // X.C15LU
            public final void LIZ(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                C15M7 c15m7 = c20776916Bw;
                if (c15m7 != null) {
                    c15m7.LIZ(i, errorMsg);
                }
            }

            @Override // X.C15LU
            public void onPermissionEvent(int i, String eventDesc) {
                Intrinsics.checkNotNullParameter(eventDesc, "eventDesc");
                C15M7 c15m7 = c20776916Bw;
                if (c15m7 != null) {
                    c15m7.onPermissionEvent(i, eventDesc);
                }
            }
        };
        if (c15m3 == null) {
            c20545915La = null;
        } else {
            boolean z = c15m3.LIZ;
            boolean z2 = c15m3.LIZIZ;
            C15M2 c15m22 = c15m3.LIZJ;
            if (c15m22 != null) {
                str2 = c15m22.LIZ;
                str3 = c15m22.LIZIZ;
                str4 = c15m22.LIZJ;
                str5 = c15m22.LIZLLL;
            } else {
                str2 = null;
                str3 = null;
                str4 = null;
                str5 = null;
            }
            if (c20305614Qp != null) {
                str6 = c20305614Qp.LIZ;
                str7 = c20305614Qp.LIZIZ;
                num = c20305614Qp.LIZJ;
                num2 = c20305614Qp.LIZLLL;
            } else {
                str6 = null;
                str7 = null;
                num = null;
                num2 = null;
            }
            C15LT c15lt = new C15LT(str2, str3, str4, str5, new C20305714Qq(str6, str7, num, num2), 32);
            C15M1 c15m1 = a;
            if (c15m22 != null) {
                number = c15m22.LJFF;
            } else {
                number = null;
            }
            c15lt.LJI = c15m1.LJIIZILJ(number);
            C15M6 c15m6 = c15m3.LIZLLL;
            if (c15m6 != null) {
                str8 = c15m6.LIZ;
                str9 = c15m6.LIZIZ;
                str10 = c15m6.LIZJ;
                str11 = c15m6.LIZLLL;
            } else {
                str8 = null;
                str9 = null;
                str10 = null;
                str11 = null;
            }
            C15LZ c15lz = new C15LZ(str8, str9, str10, str11);
            if (c15m6 != null) {
                number2 = c15m6.LJ;
            } else {
                number2 = null;
            }
            c15lz.LJFF = c15m1.LJIIZILJ(number2);
            c20545915La = new C20545915La(z, z2, c15lt, c15lz);
            c20545915La.LJI = str;
            c20545915La.LJIIIZ = c15m3.LJ;
            c20545915La.LJIIJ = c15m3.LJFF;
        }
        requestLocationPermissionHelperLIZ.LJIIIZ(activity, cert, enterFrom, c15lu, c20545915La, bool);
    }
}
