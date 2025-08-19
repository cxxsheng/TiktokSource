package X;

import android.content.Context;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ofa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486230ofa extends BaseBulletService implements InterfaceC1521590pac {
    @Override // X.InterfaceC1521590pac
    public final String LJJJJLI() {
        return C1486200ofX.LIZIZ(new StringBuilder());
    }

    @Override // X.InterfaceC1521590pac
    public final String LJIILIIL(String currentTemplateUrl) {
        Intrinsics.checkNotNullParameter(currentTemplateUrl, "currentTemplateUrl");
        return C1486200ofX.LIZJ(null, currentTemplateUrl, "");
    }

    @Override // X.InterfaceC1521590pac
    public final Map LJJJJJ(Context context, String str, String str2) {
        C2399231IpK c2399231IpKLIZ = AnnieEnv.LIZ(context, str, str2, "host", false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(C1439530nSG.LIZIZ(c2399231IpKLIZ));
        return linkedHashMap;
    }
}
