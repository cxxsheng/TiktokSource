package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.search.absettings.SearchPoiAuthPopupBlacklistSettings;
import com.ss.android.ugc.aweme.search.location.SearchLifeLocationRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS295S0300000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Yfg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C884210Yfg {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity fragmentActivity, final Fragment fragment, final String enterFrom, final String str, final String tabType, C0Z19 c0z19, InterfaceC883870Yf8 interfaceC883870Yf8, InterfaceC884220Yfh interfaceC884220Yfh, InterfaceC883840Yf5 interfaceC883840Yf5, boolean z, InterfaceC884440Yg3 interfaceC884440Yg3, TokenCert tokenCert, int i) {
        boolean z2;
        final boolean z3 = z;
        final InterfaceC883840Yf5 interfaceC883840Yf52 = interfaceC883840Yf5;
        final InterfaceC884440Yg3 interfaceC884440Yg32 = interfaceC884440Yg3;
        final InterfaceC884220Yfh interfaceC884220Yfh2 = interfaceC884220Yfh;
        TokenCert tokenCert2 = null;
        if ((i & 128) != 0) {
            interfaceC884220Yfh2 = null;
        }
        if ((i & 256) != 0) {
            interfaceC883840Yf52 = null;
        }
        if ((i & 512) != 0) {
            z3 = false;
        }
        if ((i & 1024) != 0) {
            interfaceC884440Yg32 = null;
        }
        if ((i & 2048) == 0) {
            tokenCert2 = tokenCert;
        }
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        SearchPoiAuthPopupBlacklistSettings searchPoiAuthPopupBlacklistSettings = SearchPoiAuthPopupBlacklistSettings.LIZ;
        SearchPoiAuthPopupBlacklistSettings.LIZ.getClass();
        if (!((List) SearchPoiAuthPopupBlacklistSettings.LIZJ.getValue()).contains(enterFrom)) {
            boolean z4 = SearchLifeLocationRequest.LIZ;
            final ALambdaS295S0300000_21 aLambdaS295S0300000_21 = new ALambdaS295S0300000_21(fragment, c0z19, interfaceC883870Yf8, 8);
            final FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                if (interfaceC884220Yfh2 != null) {
                    if (interfaceC884220Yfh2.LIZIZ()) {
                        z2 = true;
                    } else {
                        return;
                    }
                } else {
                    z2 = false;
                }
                SearchLifeLocationRequest.LJ(activity, fragment, enterFrom, str, tabType, new C15LU() { // from class: X.0Yg1
                    @Override // X.C15LU
                    public final void onPermissionGranted() {
                        View view;
                        boolean z5 = SearchLifeLocationRequest.LIZ;
                        if (SearchLifeLocationRequest.LIZIZ) {
                            aLambdaS295S0300000_21.invoke();
                        } else {
                            Fragment fragment2 = fragment;
                            if (fragment2 != null && (view = fragment2.getView()) != null) {
                                final Function0<Unit> function0 = aLambdaS295S0300000_21;
                                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Jc6
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        function0.invoke();
                                    }
                                });
                            }
                        }
                        SearchLifeLocationRequest.LIZ(interfaceC884220Yfh2, SearchLifeLocationRequest.ComponentType.WINDOW);
                        InterfaceC884440Yg3 interfaceC884440Yg33 = interfaceC884440Yg32;
                        if (interfaceC884440Yg33 != null) {
                            interfaceC884440Yg33.onPermissionGranted();
                        }
                    }

                    @Override // X.C15LU
                    public void onPermissionEvent(int i2, String eventDesc) {
                        InterfaceC884440Yg3 interfaceC884440Yg33;
                        Intrinsics.checkNotNullParameter(eventDesc, "eventDesc");
                        if (i2 == 1 && (interfaceC884440Yg33 = interfaceC884440Yg32) != null) {
                            interfaceC884440Yg33.LIZIZ();
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:51:0x0176 A[PHI: r4
                      0x0176: PHI (r4v2 java.lang.String) = 
                      (r4v1 java.lang.String)
                      (r4v1 java.lang.String)
                      (r4v5 java.lang.String)
                      (r4v5 java.lang.String)
                      (r4v5 java.lang.String)
                     binds: [B:38:0x0153, B:40:0x0159, B:46:0x0168, B:48:0x016e, B:50:0x0174] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:60:0x01b6  */
                    /* JADX WARN: Removed duplicated region for block: B:63:0x01ca  */
                    /* JADX WARN: Removed duplicated region for block: B:69:0x01e9  */
                    /* JADX WARN: Type inference failed for: r0v59, types: [X.0Yg4] */
                    @Override // X.C15LU
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(int r21, java.lang.String r22) {
                        /*
                            Method dump skipped, instructions count: 519
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C884420Yg1.LIZ(int, java.lang.String):void");
                    }
                }, z2, false, tokenCert2, interfaceC884440Yg32, 128);
            }
        }
    }
}
