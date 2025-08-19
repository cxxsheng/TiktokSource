package X;

import com.bytedance.android.ec.common.api.domainselect.IDomainSelect;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0D2V, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D2V {
    public static String LIZ() {
        String strSelectedHost;
        IDomainSelect iDomainSelect = (IDomainSelect) ECSdk.INSTANCE.getService(IDomainSelect.class);
        if (iDomainSelect != null && (strSelectedHost = iDomainSelect.selectedHost()) != null && StringsKt__StringsKt.trim((CharSequence) strSelectedHost).toString().length() > 0) {
            return strSelectedHost;
        }
        return "https://aweme.snssdk.com";
    }
}
