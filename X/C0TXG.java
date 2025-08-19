package X;

import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.services.publish.anchor.VegaAnchorDeleteReason;
import com.ss.android.ugc.aweme.services.video.IVegaCacheManager;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.AnchorDataManager;
import com.ss.android.ugc.aweme.tools.infini.next.GetCapCutMetadataKt;
import com.ss.ugc.aweme.commerce.Anchor;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0TXG, reason: invalid class name */
/* loaded from: classes11.dex */
public abstract class C0TXG {
    public final CreationData LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;
    public final String LIZLLL;
    public final IVegaCacheManager.VegaAnchorInfo LJ;
    public final boolean LJFF;

    public abstract String LIZIZ();

    public abstract String LIZJ();

    public abstract int LIZLLL();

    public abstract String LJ(JSONObject jSONObject);

    public abstract Pair LJI(String str, JSONObject jSONObject, boolean z);

    public final boolean LIZ() {
        String id;
        Anchor anchor = this.LIZ.getCommerceModel().getAnchor();
        if (anchor == null) {
            return false;
        }
        IVegaCacheManager.VegaAnchorInfo vegaAnchorInfo = this.LJ;
        if (vegaAnchorInfo != null) {
            id = vegaAnchorInfo.getId();
        } else {
            id = null;
        }
        if (this.LJ != null && id != null && !StringsKt__StringsKt.isBlank(id)) {
            String id2 = anchor.getId();
            if (id2 == null || StringsKt__StringsKt.isBlank(id2) || !Intrinsics.areEqual(id, anchor.getId()) || anchor.getType() != AnchorBusinessType.OPEN_PLATFORM_ANCHOR.getTYPE() || !Intrinsics.areEqual(this.LIZLLL, LIZJ())) {
                return false;
            }
            return true;
        }
        return Intrinsics.areEqual(anchor.getId(), LIZIZ());
    }

    public final boolean LJIIIIZZ() {
        boolean zAreEqual;
        ShareContext shareContext;
        String str;
        String strLIZJ = LIZJ();
        List<String> list = C0TXK.LIZ.get(strLIZJ);
        if (list == null) {
            return false;
        }
        MainBusinessContext mainBusinessContext = this.LIZ.getMainBusinessContext();
        if (mainBusinessContext != null && (shareContext = mainBusinessContext.getShareContext()) != null && (str = shareContext.mClientKey) != null && !StringsKt__StringsKt.isBlank(str)) {
            zAreEqual = list.contains(str);
        } else {
            zAreEqual = Intrinsics.areEqual(this.LIZLLL, strLIZJ);
        }
        if (!zAreEqual && LIZ()) {
            C2268221DjV.LIZ().LJJIZ();
            AnchorDataManager.LIZ.LIZIZ(this.LIZ);
        }
        return zAreEqual;
    }

    /* JADX WARN: Not initialized variable reg: 0, insn: 0x02bc: INVOKE (r0 I:java.lang.String) = (r0 I:X.0TXG) VIRTUAL call: X.0TXG.LIZJ():java.lang.String A[MD:():java.lang.String (m)] (LINE:524988), block:B:141:0x02ac */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0297 A[Catch: Exception -> 0x02ab, TRY_LEAVE, TryCatch #0 {Exception -> 0x02ab, blocks: (B:3:0x0008, B:5:0x0013, B:7:0x0019, B:8:0x001b, B:15:0x0029, B:19:0x0032, B:50:0x00ae, B:133:0x0291, B:135:0x0297, B:137:0x02a0, B:138:0x02a5, B:54:0x00c6, B:56:0x00ce, B:57:0x00d2, B:59:0x00d8, B:61:0x00de, B:63:0x00eb, B:65:0x00f1, B:67:0x00ff, B:69:0x0111, B:71:0x0117, B:72:0x011b, B:74:0x0127, B:76:0x012b, B:77:0x012f, B:79:0x0135, B:80:0x0140, B:82:0x0144, B:83:0x0148, B:88:0x0151, B:90:0x0157, B:92:0x0165, B:100:0x020e, B:102:0x021a, B:104:0x0226, B:106:0x022e, B:108:0x0237, B:110:0x023d, B:112:0x0241, B:114:0x0247, B:116:0x0250, B:118:0x025a, B:119:0x025c, B:120:0x0260, B:122:0x0264, B:124:0x026d, B:126:0x0275, B:128:0x0284, B:130:0x028a, B:93:0x019d, B:95:0x01a5, B:98:0x01d9, B:99:0x01dd, B:96:0x01b6, B:49:0x00a2), top: B:143:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c6 A[Catch: Exception -> 0x02ab, TryCatch #0 {Exception -> 0x02ab, blocks: (B:3:0x0008, B:5:0x0013, B:7:0x0019, B:8:0x001b, B:15:0x0029, B:19:0x0032, B:50:0x00ae, B:133:0x0291, B:135:0x0297, B:137:0x02a0, B:138:0x02a5, B:54:0x00c6, B:56:0x00ce, B:57:0x00d2, B:59:0x00d8, B:61:0x00de, B:63:0x00eb, B:65:0x00f1, B:67:0x00ff, B:69:0x0111, B:71:0x0117, B:72:0x011b, B:74:0x0127, B:76:0x012b, B:77:0x012f, B:79:0x0135, B:80:0x0140, B:82:0x0144, B:83:0x0148, B:88:0x0151, B:90:0x0157, B:92:0x0165, B:100:0x020e, B:102:0x021a, B:104:0x0226, B:106:0x022e, B:108:0x0237, B:110:0x023d, B:112:0x0241, B:114:0x0247, B:116:0x0250, B:118:0x025a, B:119:0x025c, B:120:0x0260, B:122:0x0264, B:124:0x026d, B:126:0x0275, B:128:0x0284, B:130:0x028a, B:93:0x019d, B:95:0x01a5, B:98:0x01d9, B:99:0x01dd, B:96:0x01b6, B:49:0x00a2), top: B:143:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce A[Catch: Exception -> 0x02ab, TryCatch #0 {Exception -> 0x02ab, blocks: (B:3:0x0008, B:5:0x0013, B:7:0x0019, B:8:0x001b, B:15:0x0029, B:19:0x0032, B:50:0x00ae, B:133:0x0291, B:135:0x0297, B:137:0x02a0, B:138:0x02a5, B:54:0x00c6, B:56:0x00ce, B:57:0x00d2, B:59:0x00d8, B:61:0x00de, B:63:0x00eb, B:65:0x00f1, B:67:0x00ff, B:69:0x0111, B:71:0x0117, B:72:0x011b, B:74:0x0127, B:76:0x012b, B:77:0x012f, B:79:0x0135, B:80:0x0140, B:82:0x0144, B:83:0x0148, B:88:0x0151, B:90:0x0157, B:92:0x0165, B:100:0x020e, B:102:0x021a, B:104:0x0226, B:106:0x022e, B:108:0x0237, B:110:0x023d, B:112:0x0241, B:114:0x0247, B:116:0x0250, B:118:0x025a, B:119:0x025c, B:120:0x0260, B:122:0x0264, B:124:0x026d, B:126:0x0275, B:128:0x0284, B:130:0x028a, B:93:0x019d, B:95:0x01a5, B:98:0x01d9, B:99:0x01dd, B:96:0x01b6, B:49:0x00a2), top: B:143:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d8 A[Catch: Exception -> 0x02ab, TryCatch #0 {Exception -> 0x02ab, blocks: (B:3:0x0008, B:5:0x0013, B:7:0x0019, B:8:0x001b, B:15:0x0029, B:19:0x0032, B:50:0x00ae, B:133:0x0291, B:135:0x0297, B:137:0x02a0, B:138:0x02a5, B:54:0x00c6, B:56:0x00ce, B:57:0x00d2, B:59:0x00d8, B:61:0x00de, B:63:0x00eb, B:65:0x00f1, B:67:0x00ff, B:69:0x0111, B:71:0x0117, B:72:0x011b, B:74:0x0127, B:76:0x012b, B:77:0x012f, B:79:0x0135, B:80:0x0140, B:82:0x0144, B:83:0x0148, B:88:0x0151, B:90:0x0157, B:92:0x0165, B:100:0x020e, B:102:0x021a, B:104:0x0226, B:106:0x022e, B:108:0x0237, B:110:0x023d, B:112:0x0241, B:114:0x0247, B:116:0x0250, B:118:0x025a, B:119:0x025c, B:120:0x0260, B:122:0x0264, B:124:0x026d, B:126:0x0275, B:128:0x0284, B:130:0x028a, B:93:0x019d, B:95:0x01a5, B:98:0x01d9, B:99:0x01dd, B:96:0x01b6, B:49:0x00a2), top: B:143:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00de A[Catch: Exception -> 0x02ab, TryCatch #0 {Exception -> 0x02ab, blocks: (B:3:0x0008, B:5:0x0013, B:7:0x0019, B:8:0x001b, B:15:0x0029, B:19:0x0032, B:50:0x00ae, B:133:0x0291, B:135:0x0297, B:137:0x02a0, B:138:0x02a5, B:54:0x00c6, B:56:0x00ce, B:57:0x00d2, B:59:0x00d8, B:61:0x00de, B:63:0x00eb, B:65:0x00f1, B:67:0x00ff, B:69:0x0111, B:71:0x0117, B:72:0x011b, B:74:0x0127, B:76:0x012b, B:77:0x012f, B:79:0x0135, B:80:0x0140, B:82:0x0144, B:83:0x0148, B:88:0x0151, B:90:0x0157, B:92:0x0165, B:100:0x020e, B:102:0x021a, B:104:0x0226, B:106:0x022e, B:108:0x0237, B:110:0x023d, B:112:0x0241, B:114:0x0247, B:116:0x0250, B:118:0x025a, B:119:0x025c, B:120:0x0260, B:122:0x0264, B:124:0x026d, B:126:0x0275, B:128:0x0284, B:130:0x028a, B:93:0x019d, B:95:0x01a5, B:98:0x01d9, B:99:0x01dd, B:96:0x01b6, B:49:0x00a2), top: B:143:0x0008 }] */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0TXG] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TXG.LJFF():void");
    }

    public final void LJII(int i, VegaAnchorDeleteReason vegaAnchorDeleteReason) {
        boolean z;
        HashMap<String, List<String>> map = C0TXK.LIZ;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        String strLIZIZ = LIZIZ();
        EditReportModel editReportModel = this.LIZ.getEditReportModel();
        if (vegaAnchorDeleteReason == null) {
            vegaAnchorDeleteReason = VegaAnchorDeleteReason.OTHER;
        }
        C0TXK.LIZ(z, strLIZIZ, editReportModel, vegaAnchorDeleteReason);
        GetCapCutMetadataKt.LJFF(this.LIZ, i, Boolean.valueOf(this.LJFF));
    }

    public C0TXG(CreationData creationData, String str, Boolean bool, String metadataProductName, IVegaCacheManager.VegaAnchorInfo vegaAnchorInfo, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(metadataProductName, "metadataProductName");
        this.LIZ = creationData;
        this.LIZIZ = str;
        this.LIZJ = bool;
        this.LIZLLL = metadataProductName;
        this.LJ = vegaAnchorInfo;
        this.LJFF = z;
    }
}
