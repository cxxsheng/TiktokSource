package X;

import com.ss.android.ugc.aweme.property.VegaAnchorConfig;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Jld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505700Jld implements InterfaceC505590JlS {
    public final C0TF3 LIZ = new C0TF3("RetouchCacheHandle");

    @Override // X.InterfaceC505590JlS
    public final void LJ(JSONObject dataJ) {
        Intrinsics.checkNotNullParameter(dataJ, "dataJ");
    }

    @Override // X.InterfaceC505590JlS
    public final boolean LIZIZ(String str) {
        return Intrinsics.areEqual(str, "retouch");
    }

    @Override // X.InterfaceC505590JlS
    public final boolean LIZJ(CommerceModel commerceModel) {
        String id;
        Anchor anchor;
        if (commerceModel != null && (anchor = commerceModel.getAnchor()) != null) {
            id = anchor.getId();
        } else {
            id = null;
        }
        return Intrinsics.areEqual(id, "awbojmysanphc8b0");
    }

    @Override // X.InterfaceC505590JlS
    public final void LIZ(LinkedHashMap fieldmap, JSONObject dataJson, String str) {
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        Intrinsics.checkNotNullParameter(dataJson, "dataJson");
        if (VegaAnchorConfig.LIZIZ() && str != null && !StringsKt__StringsKt.isBlank(str)) {
            fieldmap.put("open_platform_share_id", str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e A[Catch: all -> 0x008e, TryCatch #3 {all -> 0x008e, blocks: (B:14:0x0062, B:16:0x006e), top: B:51:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5  */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.google.gson.JsonElement] */
    @Override // X.InterfaceC505590JlS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(kotlin.jvm.functions.Function3 r21, java.lang.String r22, int r23, kotlin.jvm.functions.Function2 r24, kotlin.jvm.functions.Function1 r25) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C505700Jld.LIZLLL(kotlin.jvm.functions.Function3, java.lang.String, int, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1):void");
    }
}
