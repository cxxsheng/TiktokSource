package X;

import android.app.Application;
import com.bytedance.ies.bullet.base.InitializeConfig;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q49, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1539900q49 {
    public static final C1539900q49 LIZ = new C1539900q49();

    public final Map<String, String> LIZIZ() {
        return HostServiceUtilsKt.LIZJ().getBulletGlobalProps();
    }

    public final InitializeConfig LIZ(Application ap, String bid) {
        Intrinsics.checkNotNullParameter(ap, "ap");
        Intrinsics.checkNotNullParameter(bid, "bid");
        return HostServiceUtilsKt.LIZJ().getBulletConfig(ap, bid);
    }
}
