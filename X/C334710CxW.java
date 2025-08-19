package X;

import android.net.Uri;
import android.os.Build;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CxW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334710CxW {
    public static final Map<String, String> LIZJ = ECSettingKeys.getPDP_NAV_BAR_COLOR_SCHEMA_MAP();
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public Integer LIZ;
    public final RunnableC334720CxX LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        if (ECSettingKeys.getPDP_BOTTOM_BAR_SAFE_AREA() && C335350CyY.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        LIZLLL = z;
        if (Build.VERSION.SDK_INT < 26 || !ECSettingKeys.getPDP_NAV_BAR_COLOR() || !C335350CyY.LIZ()) {
            z2 = false;
        }
        LJ = z2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0CxX] */
    public C334710CxW(C334010CwO fragmentWatcher) {
        Intrinsics.checkNotNullParameter(fragmentWatcher, "fragmentWatcher");
        this.LIZIZ = new Runnable() { // from class: X.0CxX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ = null;
            }
        };
        if (LJ) {
            ((ArrayList) fragmentWatcher.LIZ).add(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0CxV
                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentStarted(FragmentManager fm, Fragment fragment) {
                    Intrinsics.checkNotNullParameter(fm, "fm");
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    Integer num = this.a.LIZ;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        Map<String, String> map = C334710CxW.LIZJ;
                        C334690CxU.LIZ(iIntValue, fragment);
                    }
                    this.a.LIZ = null;
                }
            });
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0054 -> B:21:0x0055). Please report as a decompilation issue!!! */
    public final String LIZ(String schema) {
        Integer numLIZIZ;
        Uri uri;
        String queryParameter;
        Uri uri2;
        String path;
        String str;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (!LJ) {
            return schema;
        }
        try {
            uri = Uri.parse(schema);
            queryParameter = uri.getQueryParameter("ec_nav_color");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.h.PdpBottomNavBarHelper", "pacol", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (queryParameter != null) {
            ECColorUtils.INSTANCE.getClass();
            numLIZIZ = ECColorUtils.LIZIZ(queryParameter);
        } else {
            String queryParameter2 = uri.getQueryParameter("url");
            if (queryParameter2 != null && (uri2 = Uri.parse(queryParameter2)) != null && (path = uri2.getPath()) != null && (str = LIZJ.get(path)) != null) {
                ECColorUtils.INSTANCE.getClass();
                numLIZIZ = ECColorUtils.LIZIZ(str);
            } else {
                numLIZIZ = null;
            }
        }
        if (numLIZIZ != null) {
            this.LIZ = numLIZIZ;
            Lazy lazy = UIUtils.LIZ;
            QmiHandler.removeCallbacks2(UIUtils.LIZIZ(), this.LIZIZ);
            UIUtils.LIZIZ().postDelayed(this.LIZIZ, 2000L);
        }
        try {
            Uri uri3 = Uri.parse(schema);
            if ((Intrinsics.areEqual(uri3.getHost(), "webcast_lynxview") || Intrinsics.areEqual(uri3.getHost(), "webcast_webview")) && Intrinsics.areEqual(uri3.getQueryParameter("type"), "popup")) {
                Uri.Builder builderBuildUpon = uri3.buildUpon();
                builderBuildUpon.clearQuery();
                for (String str2 : uri3.getQueryParameterNames()) {
                    if (!Intrinsics.areEqual(str2, "radius") && !Intrinsics.areEqual(str2, "radius_top_left") && !Intrinsics.areEqual(str2, "radius_top_right")) {
                        builderBuildUpon.appendQueryParameter(str2, uri3.getQueryParameter(str2));
                    }
                }
                builderBuildUpon.appendQueryParameter("radius", "0").appendQueryParameter("radius_top_left", String.valueOf(20)).appendQueryParameter("radius_top_right", String.valueOf(20)).appendQueryParameter("radius_enable_each", ProfileManager.VERSION).build();
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            return schema;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc1.h.PdpBottomNavBarHelper", "fixRadius", "java/lang/Exception", ProfileManager.VERSION);
            return schema;
        }
    }
}
