package X;

import android.app.Application;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.dist.handoff.sdk.HandoffSession;
import ho.n;
import java.util.ArrayList;
import java.util.Base64;
import java.util.function.Supplier;

/* renamed from: X.1DiL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2267501DiL {
    public final Application LIZ;
    public final Supplier<HandoffSession> LIZIZ;
    public C2267541DiP LIZJ;
    public final int LIZLLL;
    public final C2267511DiM LJ = new C2267511DiM(this);

    public final void LIZJ() {
        n.b bVar;
        C2215191BgA.LIZJ("RH", "showRelayData", null);
        if (LIZ(this.LIZIZ.get())) {
            bVar = n.b.BROWSER;
        } else {
            bVar = n.b.APP_INTENT;
        }
        C2267521DiN c2267521DiN = C2267551DiQ.LIZ;
        Bundle bundleLIZIZ = LIZIZ();
        if (c2267521DiN.LIZ()) {
            c2267521DiN.LIZJ.LIZIZ(c2267521DiN.LIZ, bVar, bundleLIZIZ);
        }
    }

    public final Bundle LIZIZ() {
        Uri uriBuild;
        String strEncodeToString;
        Uri uri = null;
        if (LIZ(this.LIZIZ.get())) {
            Bundle bundle = new Bundle();
            HandoffSession handoffSession = this.LIZIZ.get();
            if (handoffSession != null) {
                ArrayList<String> arrayList = new ArrayList<>();
                if ((this.LIZLLL & 2) == 0) {
                    arrayList.add(this.LIZ.getPackageName());
                }
                arrayList.add("com.android.browser");
                bundle.putStringArrayList("relay_browser_package_list", arrayList);
                String strLIZIZ = C1C7Z.LIZIZ(handoffSession.c);
                String strLIZIZ2 = C1C7Z.LIZIZ(handoffSession.b);
                if (TextUtils.isEmpty(strLIZIZ)) {
                    strLIZIZ = strLIZIZ2;
                }
                bundle.putString("relay_browser_url", strLIZIZ);
                bundle.putString("relay_browser_cookie", null);
                bundle.putInt("relay_browser_url_type", 0);
            }
            C2215191BgA.LIZIZ("RH", "getBrowserRelayParam, bundle=%s", bundle);
            return bundle;
        }
        Bundle bundle2 = new Bundle();
        HandoffSession handoffSession2 = this.LIZIZ.get();
        if (handoffSession2 != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            arrayList2.add(this.LIZ.getPackageName());
            bundle2.putStringArrayList("relay_intent_package_list", arrayList2);
            Supplier<Uri> supplier = handoffSession2.c;
            if (supplier != null) {
                uriBuild = supplier.get();
            } else {
                uriBuild = null;
            }
            Supplier<Uri> supplier2 = handoffSession2.b;
            if (supplier2 != null) {
                uri = supplier2.get();
            }
            if (uriBuild == null) {
                uriBuild = uri;
            }
            if (uriBuild != null && handoffSession2.d != null) {
                Uri.Builder builderBuildUpon = uriBuild.buildUpon();
                byte[] bArrOnSaveState = handoffSession2.d.onSaveState();
                if (bArrOnSaveState == null || bArrOnSaveState.length == 0 || bArrOnSaveState.length > 102400) {
                    strEncodeToString = "";
                } else {
                    strEncodeToString = Base64.getEncoder().encodeToString(bArrOnSaveState);
                }
                uriBuild = builderBuildUpon.appendQueryParameter("uri_data_key", strEncodeToString).build();
            }
            bundle2.putParcelable("relay_intent_uri", uriBuild);
            bundle2.putString("relay_intent_description_string", "");
        }
        C2215191BgA.LIZIZ("RH", "getAppRelayParam, bundle=%s", bundle2);
        return bundle2;
    }

    public static boolean LIZ(HandoffSession handoffSession) {
        if (handoffSession == null) {
            return false;
        }
        if (TextUtils.equals("com.android.browser", handoffSession.a.getPackageName())) {
            C2215191BgA.LIZJ("RH", "check support applink, package is browser", null);
            return true;
        }
        boolean z = !TextUtils.isEmpty(C1C7Z.LIZIZ(handoffSession.c));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check support applink, result is");
        sb.append(z);
        C2215191BgA.LIZJ("RH", StringBuilderCache.release(sb), null);
        return z;
    }

    public C2267501DiL(Application application, C2267561DiR c2267561DiR, int i) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        this.LIZLLL = i;
        this.LIZ = application;
        this.LIZIZ = c2267561DiR;
        C2267521DiN c2267521DiN = C2267551DiQ.LIZ;
        c2267521DiN.LIZ = application;
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 30) {
            String str = Build.MANUFACTURER;
            if ("Xiaomi".equals(str) || "blackshark".equals(str)) {
                try {
                    packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(application.getPackageManager(), "com.xiaomi.mirror", 0);
                } catch (PackageManager.NameNotFoundException unused) {
                    packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
                }
                if (Build.VERSION.SDK_INT >= 28 && packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                    C2267521DiN.LIZLLL = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.getLongVersionCode();
                    if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.uid == 1000 && packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.getLongVersionCode() >= 20000) {
                        z = true;
                    }
                }
            }
        }
        c2267521DiN.LIZIZ = z;
        if (c2267521DiN.LIZ()) {
            if (C2267521DiN.LIZLLL < 30000) {
                C2267431DiE c2267431DiE = new C2267431DiE();
                c2267521DiN.LIZJ = c2267431DiE;
                c2267431DiE.LIZ = application.getPackageName();
                C2267481DiJ.LIZ().LIZIZ(application, c2267431DiE.LIZLLL);
                C2267481DiJ c2267481DiJLIZ = C2267481DiJ.LIZ();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("miui.intent.action.MIRROR_STATE_CHANGED");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, c2267481DiJLIZ.LJ, intentFilter, "android.permission.INJECT_EVENTS", null);
                return;
            }
            c2267521DiN.LIZJ = new C2267491DiK();
        }
    }
}
