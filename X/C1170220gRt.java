package X;

import com.ss.android.ugc.aweme.discover.absettings.ECSearchEnableFixDefaultLandingTabSettings;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0gRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170220gRt extends AbstractC1170380gS9 {
    public static String LIZJ;
    public final List<TabFeedModel> LIZIZ;

    @Override // X.AbstractC1170380gS9
    public final List<TabFeedModel> LIZJ() {
        C1170340gS5.LIZ.getClass();
        return C1170340gS5.LIZJ;
    }

    @Override // X.AbstractC1170380gS9
    public final List<TabFeedModel> LIZIZ() {
        if (ECSearchEnableFixDefaultLandingTabSettings.LIZ()) {
            return LIZ();
        }
        return this.LIZIZ;
    }

    public C1170220gRt() {
        super("ecommerce");
        this.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new TabFeedModel("goods", "全部", 8));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    @Override // X.AbstractC1170380gS9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.framework.tab.TabFeedModel> LIZ() {
        /*
            r9 = this;
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.ECSearchEnableFixDefaultLandingTabSettings.LIZ()
            if (r0 == 0) goto La8
            java.lang.String r0 = X.C1170220gRt.LIZJ
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto La8
            java.lang.String r1 = X.C1170220gRt.LIZJ
            java.lang.String r8 = "ecom_content"
            java.lang.String r7 = "ecom_live"
            java.lang.String r6 = "goods"
            java.lang.String r5 = "shop"
            java.lang.String r3 = "ecom_on_sale"
            java.lang.String r2 = "ecom_instant"
            if (r1 == 0) goto L25
            int r0 = r1.hashCode()
            switch(r0) {
                case -1413448802: goto L9f;
                case -401894300: goto L96;
                case 3529462: goto L8d;
                case 98539350: goto L89;
                case 1515551823: goto L80;
                case 1875479094: goto L77;
                default: goto L25;
            }
        L25:
            r4 = 8
        L27:
            java.lang.String r1 = X.C1170220gRt.LIZJ
            if (r1 == 0) goto L32
            int r0 = r1.hashCode()
            switch(r0) {
                case -1413448802: goto L6e;
                case -401894300: goto L65;
                case 3529462: goto L5c;
                case 98539350: goto L58;
                case 1515551823: goto L4f;
                case 1875479094: goto L46;
                default: goto L32;
            }
        L32:
            java.lang.String r3 = "全部"
        L34:
            r0 = 1
            com.ss.android.ugc.aweme.framework.tab.TabFeedModel[] r2 = new com.ss.android.ugc.aweme.framework.tab.TabFeedModel[r0]
            com.ss.android.ugc.aweme.framework.tab.TabFeedModel r1 = new com.ss.android.ugc.aweme.framework.tab.TabFeedModel
            java.lang.String r0 = X.C1170220gRt.LIZJ
            r1.<init>(r0, r3, r4)
            r0 = 0
            r2[r0] = r1
            java.util.List r0 = kotlin.collections.CollectionsKt.mutableListOf(r2)
            return r0
        L46:
            boolean r0 = r1.equals(r8)
            if (r0 == 0) goto L32
            java.lang.String r3 = "种草"
            goto L34
        L4f:
            boolean r0 = r1.equals(r7)
            if (r0 == 0) goto L32
            java.lang.String r3 = "直播"
            goto L34
        L58:
            r1.equals(r6)
            goto L32
        L5c:
            boolean r0 = r1.equals(r5)
            if (r0 == 0) goto L32
            java.lang.String r3 = "店铺"
            goto L34
        L65:
            boolean r0 = r1.equals(r3)
            if (r0 == 0) goto L32
            java.lang.String r3 = "特价"
            goto L34
        L6e:
            boolean r0 = r1.equals(r2)
            if (r0 == 0) goto L32
            java.lang.String r3 = "小时达"
            goto L34
        L77:
            boolean r0 = r1.equals(r8)
            if (r0 == 0) goto L25
            r4 = 21
            goto L27
        L80:
            boolean r0 = r1.equals(r7)
            if (r0 == 0) goto L25
            r4 = 17
            goto L27
        L89:
            r1.equals(r6)
            goto L25
        L8d:
            boolean r0 = r1.equals(r5)
            if (r0 == 0) goto L25
            r4 = 13
            goto L27
        L96:
            boolean r0 = r1.equals(r3)
            if (r0 == 0) goto L25
            r4 = 19
            goto L27
        L9f:
            boolean r0 = r1.equals(r2)
            if (r0 == 0) goto L25
            r4 = 23
            goto L27
        La8:
            java.util.List<com.ss.android.ugc.aweme.framework.tab.TabFeedModel> r0 = r9.LIZIZ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1170220gRt.LIZ():java.util.List");
    }
}
