package X;

import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0DVG, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DVG {
    public static final ConcurrentHashMap<String, ImageRequest> LIZ = new ConcurrentHashMap<>();
    public static final boolean LIZIZ;

    static {
        boolean z;
        if (ECShopABSettings.LIZIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
