package Y;

import X.C1007470cDO;
import X.C946700adN;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteCommentAnchorImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorSceneInfo;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ACallableS1S2300000_22 implements Callable {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS1S2300000_22 aCallableS1S2300000_22) {
        Object objCreateFailure;
        Object objCreateFailure2;
        String authorUid;
        String str;
        String aid;
        String str2;
        AwemeRawAd awemeRawAdLIZIZ;
        boolean z;
        String str3;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorAction anchorAction;
        CommonAnchorStruct commonAnchorStruct2;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        AnchorTextInfo anchorTextInfo;
        String str4;
        CommonAnchorStruct commonAnchorStruct3;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3;
        AnchorTextInfo anchorTextInfo2;
        CommonAnchorStruct commonAnchorStruct4;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct4;
        String str5;
        String string;
        String str6 = "";
        HashMap map = new HashMap();
        GamePromoteCommentAnchorImpl gamePromoteCommentAnchorImpl = (GamePromoteCommentAnchorImpl) aCallableS1S2300000_22.l2;
        CommonAnchorStruct commonAnchorStruct5 = (CommonAnchorStruct) aCallableS1S2300000_22.l3;
        String str7 = null;
        try {
            gamePromoteCommentAnchorImpl.getClass();
            AnchorSceneInfo anchorSceneInfoLIZ = C946700adN.LIZ(commonAnchorStruct5);
            if (anchorSceneInfoLIZ != null && (str5 = anchorSceneInfoLIZ.tracerInfo) != null) {
                JSONObject jSONObject = new JSONObject(str5);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt == null || (string = objOpt.toString()) == null) {
                        string = "";
                    }
                    map.put(next, string);
                }
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.GamePromoteCommentAnchorImpl$sendMobEvent$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        GamePromoteCommentAnchorImpl gamePromoteCommentAnchorImpl2 = (GamePromoteCommentAnchorImpl) aCallableS1S2300000_22.l2;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            gamePromoteCommentAnchorImpl2.getClass();
            GamePromoteCommentAnchorImpl.LJIJ("sendMobEvent tracerInfo exception=" + thM1869exceptionOrNullimpl);
        }
        String str8 = aCallableS1S2300000_22.s0;
        Aweme aweme = (Aweme) aCallableS1S2300000_22.l4;
        GamePromoteCommentAnchorImpl gamePromoteCommentAnchorImpl3 = (GamePromoteCommentAnchorImpl) aCallableS1S2300000_22.l2;
        String str9 = aCallableS1S2300000_22.s1;
        try {
            C1007470cDO c1007470cDO = new C1007470cDO();
            c1007470cDO.LJFF("enter_method", "click_comment");
            c1007470cDO.LJFF("enter_from", str8);
            if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                authorUid = "";
            }
            c1007470cDO.LJFF("author_id", authorUid);
            if (aweme == null || (commonAnchorStruct4 = aweme.commonAnchor) == null || (commonAnchorBasicInfoStruct4 = commonAnchorStruct4.basicInfo) == null || (str = commonAnchorBasicInfoStruct4.id) == null) {
                str = "";
            }
            c1007470cDO.LJFF("anchor_id", str);
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            c1007470cDO.LJFF("group_id", aid);
            if (aweme == null || (commonAnchorStruct3 = aweme.commonAnchor) == null || (commonAnchorBasicInfoStruct3 = commonAnchorStruct3.basicInfo) == null || (anchorTextInfo2 = commonAnchorBasicInfoStruct3.desc) == null || (str2 = anchorTextInfo2.content) == null) {
                str2 = "";
            }
            c1007470cDO.LJFF("anchor_title", str2);
            if (aweme != null && (commonAnchorStruct2 = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct2 = commonAnchorStruct2.basicInfo) != null && (anchorTextInfo = commonAnchorBasicInfoStruct2.title) != null && (str4 = anchorTextInfo.content) != null) {
                str6 = str4;
            }
            c1007470cDO.LJFF("anchor_title_tag", str6);
            JSONObject jSONObject2 = new JSONObject();
            if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (anchorAction = commonAnchorBasicInfoStruct.action) != null) {
                str7 = anchorAction.schema;
            }
            jSONObject2.put("value", str7);
            c1007470cDO.LJFF("related_component", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            c1007470cDO.LJFF("show_from", "comment_panel");
            c1007470cDO.LJ(map);
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                if (!awemeRawAdLIZIZ.isHardAd()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zIsDoubleStock = awemeRawAdLIZIZ.isDoubleStock();
                c1007470cDO.LJFF("cid", awemeRawAdLIZIZ.getCreativeIdStr());
                c1007470cDO.LJFF("log_extra", awemeRawAdLIZIZ.getLogExtra());
                String str10 = "0";
                if (!z) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                c1007470cDO.LJFF("is_soft_ad", str3);
                if (zIsDoubleStock) {
                    str10 = ProfileManager.VERSION;
                }
                c1007470cDO.LJFF("is_double_stock", str10);
                c1007470cDO.LIZLLL("is_from_ad", ProfileManager.VERSION);
            }
            Intrinsics.checkNotNull(c1007470cDO);
            gamePromoteCommentAnchorImpl3.LJIIJ(aweme, c1007470cDO);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str9, c1007470cDO.LIZ, "com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteCommentAnchorImpl", "com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteCommentAnchorImpl$sendMobEvent$1", "call-xLWZpok", "()Lkotlin/Result;", "0");
            objCreateFailure2 = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.gam3.se.an.GamePromoteCommentAnchorImpl$sendMobEvent$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        GamePromoteCommentAnchorImpl gamePromoteCommentAnchorImpl4 = (GamePromoteCommentAnchorImpl) aCallableS1S2300000_22.l2;
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl2 != null) {
            gamePromoteCommentAnchorImpl4.getClass();
            GamePromoteCommentAnchorImpl.LJIJ("sendMobEvent mobParamsBuilder exception=" + thM1869exceptionOrNullimpl2);
        }
        return Result.m1865boximpl(objCreateFailure2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0756 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0237 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS1S2300000_22 r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1948
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS1S2300000_22.call$0(Y.ACallableS1S2300000_22):java.lang.Object");
    }

    public ACallableS1S2300000_22(Object obj, Object obj2, Object obj3, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj2;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = obj;
        this.l4 = obj3;
    }
}
