package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideState;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.11ER, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11ER {
    public static Long LIZIZ(Fragment fragment) {
        PandaMyRoot pandaMyRoot;
        MyProfileGuideWidget myProfileGuideWidget;
        MyProfileGuideState myProfileGuideStateLJ;
        C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(fragment);
        if (c19290810ShLIZIZ == null || (pandaMyRoot = (PandaMyRoot) c19290810ShLIZIZ.LIZIZ(PandaMyRoot.class)) == null || (myProfileGuideWidget = pandaMyRoot.x) == null || (myProfileGuideStateLJ = myProfileGuideWidget.LJ()) == null) {
            return null;
        }
        return Long.valueOf(myProfileGuideStateLJ.getPushTime());
    }

    public static C11ET LIZ(Fragment fragment) {
        PandaMyRoot pandaMyRoot;
        MyProfileGuideWidget myProfileGuideWidget;
        MyProfileGuideState myProfileGuideStateLJ;
        List<C19500911Bc> profileTip;
        Object next;
        C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(fragment);
        if (c19290810ShLIZIZ == null || (pandaMyRoot = (PandaMyRoot) c19290810ShLIZIZ.LIZIZ(PandaMyRoot.class)) == null || (myProfileGuideWidget = pandaMyRoot.x) == null || (myProfileGuideStateLJ = myProfileGuideWidget.LJ()) == null || (profileTip = myProfileGuideStateLJ.getProfileTip()) == null) {
            return null;
        }
        Iterator<T> it = profileTip.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C19500911Bc c19500911Bc = (C19500911Bc) next;
                if (c19500911Bc != null && c19500911Bc.LIZJ() == 200) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C19500911Bc c19500911Bc2 = (C19500911Bc) next;
        if (c19500911Bc2 == null) {
            return null;
        }
        return c19500911Bc2.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(int r13, androidx.fragment.app.Fragment r14) {
        /*
            X.11ET r7 = LIZ(r14)
            if (r7 != 0) goto L7
            return
        L7:
            r6 = 0
            if (r14 == 0) goto La2
            X.0Up6 r1 = X.C788130Up6.LIZ
            java.lang.Class<X.10Yv> r0 = X.InterfaceC19307810Yv.class
            r1.getClass()
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = X.C788130Up6.LJFF(r0, r14)
            X.10Yv r0 = (X.InterfaceC19307810Yv) r0
            if (r0 == 0) goto La2
            X.1DZD r0 = r0.py()
            if (r0 == 0) goto La2
            com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter r0 = r0.getAwemeAdapter()
            if (r0 == 0) goto La2
            int r0 = r0.getItemCount()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L2d:
            int r0 = X.C0G0D.LJI(r0)
            r5 = 0
            r4 = 1
            if (r0 > 0) goto La0
            r8 = 1
        L36:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            java.util.List r0 = X.C192373107s.LIZIZ(r0)
            if (r0 == 0) goto L73
            java.util.Iterator r3 = r0.iterator()
        L48:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L9e
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = (com.ss.android.ugc.aweme.profile.model.CardEntry) r0
            int r1 = r0.type
            r0 = 11
            if (r1 != r0) goto L48
        L5b:
            com.ss.android.ugc.aweme.profile.model.CardEntry r2 = (com.ss.android.ugc.aweme.profile.model.CardEntry) r2
            if (r2 == 0) goto L73
            java.lang.String r0 = r2.cardData
            if (r0 == 0) goto L73
            org.json.JSONObject r1 = com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt.LJJIIJZLJL(r0)
            if (r1 == 0) goto L73
            java.lang.String r0 = "expand_rich_content"
            int r0 = r1.optInt(r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        L73:
            int r0 = X.C0G0D.LJI(r6)
            if (r0 != r4) goto L7a
            r5 = 1
        L7a:
            X.11EU r0 = X.C11EU.LIZ
            if (r5 == 0) goto L9b
            com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabPublishGuideComponent$PublishGuidePosition r9 = com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabPublishGuideComponent.PublishGuidePosition.UP_INSPIRATION
        L80:
            r0.getClass()
            java.lang.String r0 = "position"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.Integer r11 = X.C11EU.LJ(r7)
            Y.ACallableS0S0311000_38 r6 = new Y.ACallableS0S0311000_38
            r12 = 1
            r10 = r13
            r6.<init>(r7, r8, r9, r10, r11, r12)
            java.util.concurrent.ExecutorService r0 = com.ss.android.ugc.aweme.common.MobClickHelper.getExecutorService()
            bolts.Task.call(r6, r0)
            return
        L9b:
            com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabPublishGuideComponent$PublishGuidePosition r9 = com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabPublishGuideComponent.PublishGuidePosition.UP
            goto L80
        L9e:
            r2 = r6
            goto L5b
        La0:
            r8 = 0
            goto L36
        La2:
            r0 = r6
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11ER.LIZJ(int, androidx.fragment.app.Fragment):void");
    }
}
