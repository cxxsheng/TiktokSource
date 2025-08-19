package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("bdx_monitor_config")
/* renamed from: X.0prh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532180prh {
    public static C1532200prj LIZ;
    public static final List<InterfaceC1532220prl> LIZIZ;

    static {
        SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.0prk
            @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
            public final void onChanged() {
                C1532200prj c1532200prj = C1532180prh.LIZ;
                C1532180prh.LIZ = (C1532200prj) SettingsManager.getInstance().getValueSafely("bdx_monitor_config", C1532200prj.class, null);
            }
        });
        LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1532220prl() { // from class: X.0prg
            @Override // X.InterfaceC1532220prl
            public final boolean LIZ(Uri url, Uri uri) {
                String[] strArrLIZ;
                String str;
                Intrinsics.checkNotNullParameter(url, "url");
                if (uri != null && uri.isHierarchical() && Intrinsics.areEqual(uri.getQueryParameter("enable_report_to_tea"), ProfileManager.VERSION)) {
                    return true;
                }
                String scheme = url.getScheme();
                if (scheme != null) {
                    int iHashCode = scheme.hashCode();
                    if (iHashCode != -1772600516) {
                        if (iHashCode != 3213448) {
                            if (iHashCode == 99617003) {
                                str = "https";
                            }
                        } else {
                            str = "http";
                        }
                        scheme.equals(str);
                    } else if (scheme.equals("lynxview")) {
                        C1532200prj c1532200prj = C1532180prh.LIZ;
                        C1532200prj c1532200prj2 = C1532180prh.LIZ;
                        if (c1532200prj2 != null && (strArrLIZ = c1532200prj2.LIZ()) != null) {
                            return ArraysKt___ArraysKt.contains(strArrLIZ, url.getHost());
                        }
                    }
                }
                return false;
            }
        });
    }
}
