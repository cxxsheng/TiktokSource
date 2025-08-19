package X;

import android.net.Uri;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

@ABKey("teen_lottie_share_config")
/* renamed from: X.07qV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2029607qV {

    @Group(isDefault = true)
    public static final C2029507qU LIZ = new C2029507qU(0, null);

    public static C2029507qU LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C2029507qU c2029507qU = LIZ;
        C2029507qU c2029507qU2 = (C2029507qU) aBManager.getValueSafely(true, "teen_lottie_share_config", 31744, C2029507qU.class, c2029507qU);
        if (c2029507qU2 != null) {
            return c2029507qU2;
        }
        return c2029507qU;
    }

    public static String LIZIZ() {
        List<String> pathSegments;
        Uri uri = Uri.parse(LIZ().LIZIZ());
        if (uri != null && (pathSegments = uri.getPathSegments()) != null) {
            return (String) CollectionsKt___CollectionsKt.last((List) pathSegments);
        }
        return null;
    }
}
