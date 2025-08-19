package X;

import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330340CqT {
    public static final boolean LIZ(InterfaceC330420Cqb interfaceC330420Cqb, int i, Number number, Number number2) {
        Float wHScale;
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        Intrinsics.checkNotNullParameter(interfaceC330420Cqb, "<this>");
        AnchorV4HeadV2VO anchorV4HeadV2VORS = interfaceC330420Cqb.rS();
        Float fValueOf = null;
        if (anchorV4HeadV2VORS != null && (cells = anchorV4HeadV2VORS.getCells()) != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, i)) != null) {
            wHScale = headerContentModel.getWHScale(false);
        } else {
            wHScale = null;
        }
        if (number != null && number2 != null && number2.floatValue() > 0.0f) {
            fValueOf = Float.valueOf(number.floatValue() / number2.floatValue());
        }
        if (wHScale == null || fValueOf == null || Math.abs(wHScale.floatValue() - fValueOf.floatValue()) >= 0.01f) {
            return false;
        }
        return true;
    }
}
