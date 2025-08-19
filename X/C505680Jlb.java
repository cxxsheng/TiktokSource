package X;

import com.ss.android.ugc.aweme.property.JYToolAnchorLocalUploadEnabled;
import com.ss.android.ugc.aweme.property.VegaAnchorConfig;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Jlb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505680Jlb implements InterfaceC505590JlS {
    public final C0TF3 LIZ = new C0TF3("VideCutCacheHandle");

    @Override // X.InterfaceC505590JlS
    public final boolean LIZIZ(String str) {
        return Intrinsics.areEqual(str, "lv");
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
        return Intrinsics.areEqual(id, "aw7c4z4ej0o3efzd");
    }

    @Override // X.InterfaceC505590JlS
    public final void LJ(JSONObject dataJ) {
        Intrinsics.checkNotNullParameter(dataJ, "dataJ");
        dataJ.remove("source_templateId");
        dataJ.remove("source_capabilityName");
        dataJ.remove("capability_effect_id");
    }

    @Override // X.InterfaceC505590JlS
    public final void LIZ(LinkedHashMap fieldmap, JSONObject dataJson, String str) {
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        Intrinsics.checkNotNullParameter(dataJson, "dataJson");
        if (!JYToolAnchorLocalUploadEnabled.LIZ() && !VegaAnchorConfig.LIZIZ()) {
            return;
        }
        if (VegaAnchorConfig.LIZIZ() && str != null && !StringsKt__StringsKt.isBlank(str)) {
            fieldmap.put("open_platform_share_id", str);
        }
        if (!JYToolAnchorLocalUploadEnabled.LIZ() || !C0TQV.LIZIZ(dataJson)) {
            return;
        }
        if (str == null) {
            str = "1782476900844555";
        }
        fieldmap.put("open_platform_key", "aw7c4z4ej0o3efzd");
        fieldmap.put("open_platform_share_id", str);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|(4:100|3|(1:19)(6:9|(4:12|(3:103|14|106)(1:105)|104|10)|102|15|(2:18|16)|107)|20)|(14:22|96|23|86|24|88|25|90|26|94|27|(5:29|(1:31)|98|36|(2:38|(4:40|(1:42)(1:43)|92|44)(0))(0))|62|(2:78|79)(4:80|(1:82)(1:85)|83|84))(1:34)|35|98|36|(0)(0)|62|(5:64|66|72|78|79)(4:66|72|78|79)|80|(0)(0)|83|84|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ed, code lost:
    
        r10 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ca A[Catch: all -> 0x00ed, TryCatch #6 {all -> 0x00ed, blocks: (B:36:0x00c4, B:38:0x00ca, B:40:0x00db), top: B:98:0x00c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b3  */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // X.InterfaceC505590JlS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(kotlin.jvm.functions.Function3 r21, java.lang.String r22, int r23, kotlin.jvm.functions.Function2 r24, kotlin.jvm.functions.Function1 r25) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C505680Jlb.LIZLLL(kotlin.jvm.functions.Function3, java.lang.String, int, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1):void");
    }
}
