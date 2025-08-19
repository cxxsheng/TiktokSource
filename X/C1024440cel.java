package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FamiliarLastReadRootModule;
import java.util.List;

/* renamed from: X.0cel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024440cel implements InterfaceC816190VtG {
    public static boolean LIZJ;
    public static C1024430cek LIZLLL;
    public static String LJ;
    public static String LJI;
    public static Aweme LJII;
    public static final C1024440cel LIZ = new C1024440cel();
    public static int LIZIZ = -1;
    public static int LJFF = -1;

    @Override // X.InterfaceC816190VtG
    public final FamiliarLastReadRootModule LIZJ() {
        return new FamiliarLastReadRootModule();
    }

    @Override // X.InterfaceC816190VtG
    public final boolean LIZ() {
        if (true != SettingsManager.getInstance().getBooleanValue("familiar_feed_fold_feed_enable", false)) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(BaseResponse baseResponse) {
        FamiliarFeedList familiarFeedList;
        C1024430cek lastViewData;
        int size;
        int iLIZ;
        if ((baseResponse instanceof FamiliarFeedList) && (familiarFeedList = (FamiliarFeedList) baseResponse) != null && (lastViewData = familiarFeedList.getLastViewData()) != null) {
            FamiliarFeed familiarFeed = new FamiliarFeed();
            familiarFeed.setFeedType(5);
            List<FamiliarFeed> items = familiarFeedList.getItems();
            if (items != null) {
                size = items.size();
            } else {
                size = 0;
            }
            if (familiarFeedList.getItems() != null && (iLIZ = lastViewData.LIZ()) >= 0 && iLIZ < size) {
                familiarFeedList.LJJLIIIJLJLI(lastViewData.LIZ(), familiarFeed);
            }
            LIZLLL = lastViewData;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    @Override // X.InterfaceC816190VtG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            r2 = 0
            if (r6 != 0) goto L4
            return r2
        L4:
            if (r7 != 0) goto L7
            return r2
        L7:
            boolean r0 = X.C1024420cej.LIZ()
            if (r0 == 0) goto Le
            return r2
        Le:
            com.bytedance.ies.abmock.ABManager r4 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r3 = "enable_show_tips_after_read_all_recommend_aweme"
            r1 = 31744(0x7c00, float:4.4483E-41)
            r0 = 1
            boolean r0 = r4.getBooleanValue(r0, r3, r1, r2)
            if (r0 == 0) goto L22
            boolean r0 = com.ss.android.ugc.aweme.familiar.innerview.toptip.update.UnreadTipsManager.LIZ
            if (r0 == 0) goto L22
            return r2
        L22:
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = android.text.TextUtils.equals(r6, r0)
            r3 = 0
            if (r0 == 0) goto L65
            java.lang.String r0 = X.C1024440cel.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L41
            int r1 = X.C1024440cel.LJFF
            int r0 = X.C1024440cel.LIZIZ
            if (r1 != r0) goto L41
            java.lang.String r0 = X.C1024440cel.LJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L65
        L41:
            int r0 = X.C1024440cel.LIZIZ
            if (r0 > 0) goto L56
            if (r0 != 0) goto L65
            X.0cep r0 = com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService.LIZ
            r0.getClass()
            boolean r0 = X.C1024480cep.LIZ()
            if (r0 == 0) goto L65
            boolean r0 = X.C1024440cel.LIZJ
            if (r0 != 0) goto L65
        L56:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1024440cel.LJII
            if (r0 == 0) goto La1
            java.lang.String r0 = r0.getAid()
        L5e:
            boolean r0 = android.text.TextUtils.equals(r7, r0)
            if (r0 == 0) goto L65
            r2 = 1
        L65:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ask pos = "
            r1.append(r0)
            int r0 = X.C1024440cel.LIZIZ
            r1.append(r0)
            java.lang.String r0 = ", ask aid = "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1024440cel.LJII
            if (r0 == 0) goto L80
            java.lang.String r3 = r0.getAid()
        L80:
            r1.append(r3)
            java.lang.String r0 = ", cur aid = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", currentStoryAid = "
            r1.append(r0)
            java.lang.String r0 = X.C1024440cel.LJI
            r1.append(r0)
            java.lang.String r0 = "。 res = "
            r1.append(r0)
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r2
        La1:
            r0 = r3
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1024440cel.LIZIZ(java.lang.String, java.lang.String):boolean");
    }
}
