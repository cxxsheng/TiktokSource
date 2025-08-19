package X;

import android.webkit.WebResourceResponse;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q0L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537540q0L implements InterfaceC1537190pzm {
    public static final C1537540q0L LIZ = new C1537540q0L();

    @Override // X.InterfaceC1537190pzm
    public final List<String> LJIIZILJ() {
        return ((InterfaceC1537190pzm) Annie.LJIIIZ(InterfaceC1537190pzm.class, "host")).LJIIZILJ();
    }

    @Override // X.InterfaceC1537190pzm
    public final String LJJIJIIJI(String str) {
        return ((InterfaceC1537190pzm) Annie.LJIIIZ(InterfaceC1537190pzm.class, "host")).LJJIJIIJI(str);
    }

    @Override // X.InterfaceC1537190pzm
    public final WebResourceResponse loadResource(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Boolean boolLIZ = AnnieConfigSettingKeys.OFFLINE_SWITCH.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "OFFLINE_SWITCH.value");
        if (boolLIZ.booleanValue()) {
            return ((InterfaceC1537190pzm) Annie.LJIIIZ(InterfaceC1537190pzm.class, "host")).loadResource(url);
        }
        return null;
    }
}
