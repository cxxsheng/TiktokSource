package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ckx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028280ckx implements InterfaceC1028290cky {
    public static final C1028280ckx LIZ = new C1028280ckx();

    @Override // X.InterfaceC1028290cky
    public final C1027860ckH LIZ(Aweme aweme, String btm, ViewGroup parent, C1029030cmA c1029030cmA, String str, String str2) {
        String aid;
        String authorUid;
        Integer numValueOf;
        String strLJ;
        String strLJIIIIZZ;
        String requestId;
        String strLJFF;
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId;
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJ = str2;
        Long lLJI = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1027860ckH.LJFF = aid;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1027860ckH.LJI = authorUid;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getFollowStatus());
        } else {
            numValueOf = null;
        }
        c1027860ckH.LJIILLIIL = numValueOf;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((View) parent);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        c1027860ckH.LJLILLLLZI = btmSDK.createReportParams(btm, pageFinderVia);
        if (c1029030cmA != null) {
            strLJ = c1029030cmA.LJ();
        } else {
            strLJ = null;
        }
        c1027860ckH.LJJII = strLJ;
        if (c1029030cmA != null) {
            strLJIIIIZZ = c1029030cmA.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        c1027860ckH.LJLIL = strLJIIIIZZ;
        c1027860ckH.LJJJJIZL = Integer.valueOf(AnchorBusinessType.EC_FOOD_TAKEOUT_ANCHOR.getTYPE());
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        c1027860ckH.LJJLIIIJ = requestId;
        c1027860ckH.LJJIIJ = str;
        if (c1029030cmA != null) {
            strLJFF = c1029030cmA.LJFF();
        } else {
            strLJFF = null;
        }
        c1027860ckH.LJIIJJI = strLJFF;
        if (c1029030cmA != null) {
            lLJI = c1029030cmA.LJI();
        }
        c1027860ckH.LJIIL = lLJI;
        c1027860ckH.LJLIIIL = C618510O7q.LIZ.getCurrentUserId();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            c1027860ckH.LJJIIZI = String.valueOf(creativeId.longValue());
        }
        return c1027860ckH;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0128  */
    @Override // X.InterfaceC1028290cky
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r17, android.content.Context r18, java.lang.String r19, java.lang.String r20, android.view.ViewGroup r21, java.lang.String r22, com.ss.android.ugc.aweme.feed.model.Aweme r23, X.C1029030cmA r24) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1028280ckx.LIZIZ(java.lang.String, android.content.Context, java.lang.String, java.lang.String, android.view.ViewGroup, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, X.0cmA):void");
    }
}
