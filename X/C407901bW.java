package X;

import O.O;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.01bW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C407901bW {
    public static final C407901bW LIZ = new C407901bW();

    @JvmStatic
    public static final String LIZ() {
        String strC;
        boolean z = C01ZB.LIZ;
        if (!C01ZB.LJ && !C01ZB.LIZ) {
            return "";
        }
        Application application = ApplicationHolder.getApplication();
        if (application != null) {
            new StringBuilder();
            strC = O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application).getAbsolutePath(), "/offlineX");
        } else {
            strC = null;
        }
        TrackerAttributionWrapper.LIZJ("ec_store_update_hybrid", "com.ss.android.ugc.aweme.commerce.sdk.gecko.LiveGeckoConfig", "com.ss.android.ugc.aweme.commerce.sdk.gecko.LiveGeckoConfig", "getFilesOfflineXPath", "(Ljava/lang/String;)Ljava/lang/String;", "0", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strC)));
        return strC;
    }
}
