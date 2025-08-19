package X;

import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0NNs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597210NNs {
    public static C597200NNr LIZ(C604900NhF dto) throws JSONException {
        Intrinsics.checkNotNullParameter(dto, "dto");
        C604890NhE c604890NhE = StoreV2ProductItemVO.R;
        C597200NNr c597200NNr = new C597200NNr();
        c604890NhE.getClass();
        C604890NhE.LIZJ(dto, c597200NNr);
        Map<String, ? extends Object> mapLJFF = StringExtensionsKt.LJFF(ECHybridGsonUtilKt.toJSONObject(dto));
        Intrinsics.checkNotNullParameter(mapLJFF, "<set-?>");
        c597200NNr.S = mapLJFF;
        return c597200NNr;
    }
}
