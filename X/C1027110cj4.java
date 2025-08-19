package X;

import android.content.Context;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.anchorv3.ECAwemeItemInfo;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.ECProductDetailPageShowStyle;
import com.bytedance.android.shopping.api.anchorv3.ECProductInfo;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.service.models.AdLogExtra;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cj4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027110cj4 {
    public static final /* synthetic */ int LIZ = 0;

    public static IECAnchorV3Service LIZ() {
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            return iEShoppingService.getAnchorV3Service();
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(46:(2:96|(6:98|(1:100)(1:(0)(2:123|(2:106|(2:108|(2:110|(1:112)(1:126))(0))(0))(0)))|101|(0)(1:105)|106|(0)(0))(0))(0)|113|(1:115)(1:120)|(1:135)(1:119)|(2:260|136)|(1:138)(1:141)|(42:143|(1:145)|146|(1:148)(39:154|(1:156)|254|157|(1:159)(1:161)|160|(2:163|165)(1:164)|166|(2:177|178)(3:168|(2:(2:173|176)|177)(2:174|(1:176)(0))|178)|181|(1:183)|184|(1:186)(1:245)|187|(1:189)|190|(1:192)|193|(1:244)(1:197)|198|(1:200)(1:243)|201|(1:203)(1:242)|204|(1:208)|209|(1:241)(1:213)|214|(1:216)(1:240)|217|(1:219)(1:239)|220|(1:222)(1:238)|223|(1:237)(2:225|(1:227)(2:234|(1:236)(0)))|228|(1:230)(1:233)|231|232)|149|254|157|(0)(0)|160|(0)(0)|166|(0)(0)|181|(0)|184|(0)(0)|187|(0)|190|(0)|193|(2:195|244)(0)|198|(0)(0)|201|(0)(0)|204|(2:206|208)|209|(2:211|241)(0)|214|(0)(0)|217|(0)(0)|220|(0)(0)|223|(0)(0)|228|(0)(0)|231|232)(1:150)|151|(3:146|(0)(0)|149)(0)|254|157|(0)(0)|160|(0)(0)|166|(0)(0)|181|(0)|184|(0)(0)|187|(0)|190|(0)|193|(0)(0)|198|(0)(0)|201|(0)(0)|204|(0)|209|(0)(0)|214|(0)(0)|217|(0)(0)|220|(0)(0)|223|(0)(0)|228|(0)(0)|231|232) */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0368, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0369, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, "c.s.a.u.aw.com2.sd.anc.anc4", "isdir1sub3ord", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r0 = kotlin.ResultKt.createFailure(r7);
        kotlin.Result.m1866constructorimpl(r0);
        r6 = r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0286 A[PHI: r53
      0x0286: PHI (r53v1 java.lang.String) = (r53v0 java.lang.String), (r53v7 java.lang.String) binds: [B:97:0x01ed, B:99:0x01f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x028a A[PHI: r53 r54
      0x028a: PHI (r53v2 java.lang.String) = (r53v1 java.lang.String), (r53v6 java.lang.String), (r53v6 java.lang.String) binds: [B:121:0x0286, B:102:0x01fb, B:104:0x0203] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r54v1 java.lang.String) = (r54v0 java.lang.String), (r54v5 java.lang.String), (r54v5 java.lang.String) binds: [B:121:0x0286, B:102:0x01fb, B:104:0x0203] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x028e A[PHI: r2 r6 r53 r54
      0x028e: PHI (r2v27 com.bytedance.android.ec.model.ECUrlModel) = 
      (r2v26 com.bytedance.android.ec.model.ECUrlModel)
      (r2v58 com.bytedance.android.ec.model.ECUrlModel)
      (r2v59 com.bytedance.android.ec.model.ECUrlModel)
      (r2v60 com.bytedance.android.ec.model.ECUrlModel)
     binds: [B:124:0x028b, B:107:0x0251, B:109:0x0259, B:111:0x025f] A[DONT_GENERATE, DONT_INLINE]
      0x028e: PHI (r6v1 long) = (r6v45 long), (r6v46 long), (r6v47 long), (r6v48 long) binds: [B:124:0x028b, B:107:0x0251, B:109:0x0259, B:111:0x025f] A[DONT_GENERATE, DONT_INLINE]
      0x028e: PHI (r53v3 java.lang.String) = (r53v2 java.lang.String), (r53v5 java.lang.String), (r53v5 java.lang.String), (r53v5 java.lang.String) binds: [B:124:0x028b, B:107:0x0251, B:109:0x0259, B:111:0x025f] A[DONT_GENERATE, DONT_INLINE]
      0x028e: PHI (r54v2 java.lang.String) = (r54v1 java.lang.String), (r54v4 java.lang.String), (r54v4 java.lang.String), (r54v4 java.lang.String) binds: [B:124:0x028b, B:107:0x0251, B:109:0x0259, B:111:0x025f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02fd A[PHI: r6 r65 r66 r67 r70
      0x02fd: PHI (r6v7 long) = (r6v39 long), (r6v40 long) binds: [B:152:0x02fa, B:147:0x02e3] A[DONT_GENERATE, DONT_INLINE]
      0x02fd: PHI (r65v2 java.lang.String) = (r65v1 java.lang.String), (r65v5 java.lang.String) binds: [B:152:0x02fa, B:147:0x02e3] A[DONT_GENERATE, DONT_INLINE]
      0x02fd: PHI (r66v2 java.lang.Integer) = (r66v1 java.lang.Integer), (r66v5 java.lang.Integer) binds: [B:152:0x02fa, B:147:0x02e3] A[DONT_GENERATE, DONT_INLINE]
      0x02fd: PHI (r67v2 java.lang.Long) = (r67v1 java.lang.Long), (r67v5 java.lang.Long) binds: [B:152:0x02fa, B:147:0x02e3] A[DONT_GENERATE, DONT_INLINE]
      0x02fd: PHI (r70v1 java.lang.Long) = (r70v0 java.lang.Long), (r70v4 java.lang.Long) binds: [B:152:0x02fa, B:147:0x02e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x030d A[Catch: all -> 0x0368, TryCatch #4 {all -> 0x0368, blocks: (B:157:0x0305, B:159:0x030d, B:160:0x0318, B:165:0x0335, B:166:0x033b, B:168:0x0347, B:171:0x0350, B:178:0x0360, B:174:0x0356), top: B:254:0x0305 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0347 A[Catch: all -> 0x0368, TryCatch #4 {all -> 0x0368, blocks: (B:157:0x0305, B:159:0x030d, B:160:0x0318, B:165:0x0335, B:166:0x033b, B:168:0x0347, B:171:0x0350, B:178:0x0360, B:174:0x0356), top: B:254:0x0305 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:268:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ca A[PHI: r5
      0x01ca: PHI (r5v6 X.0cj9) = (r5v5 X.0cj9), (r5v8 X.0cj9), (r5v8 X.0cj9) binds: [B:82:0x01c9, B:72:0x01a2, B:74:0x01ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ef A[PHI: r53
      0x01ef: PHI (r53v7 java.lang.String) = (r53v0 java.lang.String), (r53v8 java.lang.String) binds: [B:97:0x01ed, B:95:0x01e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v11, types: [X.0cgz] */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Exception, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.content.Context r113, com.ss.android.ugc.aweme.feed.model.Aweme r114, com.ss.android.ugc.aweme.commerce.model.SimplePromotion r115, boolean r116, java.lang.String r117, java.lang.String r118, java.lang.String r119, java.lang.String r120, long r121, java.lang.String r123, boolean r124, boolean r125, X.C1025820cgz r126, long r127, long r129, java.lang.String r131, java.lang.String r132, final com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener r133, com.bytedance.android.shopping.api.IVideoPlayController r134, boolean r135, java.lang.Boolean r136, java.lang.String r137) {
        /*
            Method dump skipped, instructions count: 1326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1027110cj4.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.commerce.model.SimplePromotion, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, java.lang.String, boolean, boolean, X.0cgz, long, long, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener, com.bytedance.android.shopping.api.IVideoPlayController, boolean, java.lang.Boolean, java.lang.String):void");
    }

    public static void LIZLLL(Context context, String str, String str2, String str3, String str4, String str5, String str6, Long l, String str7, String str8, String str9, String str10, AdLogExtra adLogExtra, String str11, String str12, boolean z, String str13, String str14, boolean z2, String str15, String str16, String str17, int i) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        long jLongValue;
        String str18 = str6;
        String str19 = str5;
        String str20 = str;
        boolean z3 = z2;
        String str21 = str13;
        boolean z4 = z;
        String str22 = str12;
        String str23 = str10;
        String str24 = str9;
        String str25 = str16;
        String str26 = str8;
        String str27 = str11;
        String str28 = str15;
        String str29 = str3;
        String str30 = str7;
        String str31 = null;
        if ((i & 128) != 0) {
            l = null;
        }
        if ((i & 256) != 0) {
            str30 = null;
        }
        if ((i & 512) != 0) {
            str26 = null;
        }
        if ((i & 1024) != 0) {
            str24 = null;
        }
        if ((i & 2048) != 0) {
            str23 = null;
        }
        if ((i & 4096) != 0) {
            adLogExtra = null;
        }
        if ((i & 8192) != 0) {
            str27 = null;
        }
        if ((i & 16384) != 0) {
            str22 = null;
        }
        if ((32768 & i) != 0) {
            z4 = false;
        }
        if ((65536 & i) != 0) {
            str21 = null;
        }
        if ((131072 & i) != 0) {
            str14 = null;
        }
        if ((262144 & i) != 0) {
            z3 = true;
        }
        if ((524288 & i) != 0) {
            str28 = null;
        }
        if ((1048576 & i) != 0) {
            str25 = null;
        }
        if ((i & 2097152) == 0) {
            str31 = str17;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            jSONObject = new JSONObject(str30);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.anc4", "stfolsc", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        ECBoltParam eCBoltParam = new ECBoltParam(str26, str24);
        if (str14 == null || (jSONObject2 = C1027390cjW.LJ(str14)) == null) {
            jSONObject2 = new JSONObject();
        }
        String str32 = "";
        if (str22 == null) {
            str22 = "";
        }
        jSONObject2.put("cps_track", str22);
        IECAnchorV3Service iECAnchorV3ServiceLIZ = LIZ();
        if (iECAnchorV3ServiceLIZ != null) {
            if (str20 == null) {
                str20 = "";
            }
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            ECProductInfo eCProductInfo = new ECProductInfo(str20, str2, null, null, 0L, null, str21, null, jLongValue, 1, null, 0, 0L, null, null, null, null, jSONObject.optString("channel_id"), Integer.valueOf(jSONObject.optInt("channel_type")), Boolean.FALSE, null, null, Boolean.FALSE);
            if (str28 == null) {
                str28 = "";
            }
            if (str29 == null) {
                str29 = "";
            }
            if (str4 != null) {
                str32 = str4;
            }
            ECAwemeItemInfo eCAwemeItemInfo = new ECAwemeItemInfo(str28, str29, str32, null, false, null, false, 0, null, null, null, "", false, false, null, 0, 0, null, null, false);
            ECAdLogExtra eCAdLogExtraLIZ = C612560Ntb.LIZ(adLogExtra);
            ECProductDetailPageShowStyle eCProductDetailPageShowStyle = new ECProductDetailPageShowStyle(z3, false, 0, true);
            if (str19 == null) {
                str19 = "open_url";
            }
            if (str18 == null) {
                str18 = "click_open_url";
            }
            iECAnchorV3ServiceLIZ.startAnchorV3(context, eCProductInfo, eCAwemeItemInfo, jSONObject, eCAdLogExtraLIZ, eCBoltParam, str23, str25, null, eCProductDetailPageShowStyle, null, new ECLogExtraData(str19, str18, null, str27, null, null, null, null, null, null, null, null, null, null, null, null, null, null), jSONObject2, null, z4, null, null, null, str31, Boolean.FALSE);
        }
    }
}
