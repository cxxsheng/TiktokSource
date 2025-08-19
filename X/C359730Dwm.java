package X;

import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359730Dwm {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(DownLinkDataResponse downLinkDataResponse) {
        DownLinkData yataData;
        Map<String, Object> global;
        if (downLinkDataResponse == null || (yataData = downLinkDataResponse.getYataData()) == null || (global = yataData.getGlobal()) == null) {
            return false;
        }
        return Intrinsics.areEqual(global.get("chunk_index"), (Object) 0);
    }
}
