package X;

import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.LynxAirCardComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.LynxCardComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319150CWg {
    public static final String LIZ(LongContentLabelComponent longContentLabelComponent) {
        Intrinsics.checkNotNullParameter(longContentLabelComponent, "<this>");
        LynxCardComponent lynxCard = longContentLabelComponent.getLynxCard();
        if (lynxCard != null) {
            return lynxCard.getSchema();
        }
        LynxAirCardComponent lynxAirCard = longContentLabelComponent.getLynxAirCard();
        if (lynxAirCard != null) {
            return lynxAirCard.getSchema();
        }
        return null;
    }
}
