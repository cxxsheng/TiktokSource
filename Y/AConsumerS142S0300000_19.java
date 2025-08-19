package Y;

import X.C787460Uo1;
import X.C861710XkU;
import X.C863830Xnu;
import X.C868400XvH;
import android.content.res.Resources;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.functions.Consumer;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class AConsumerS142S0300000_19 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException, Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS142S0300000_19 aConsumerS142S0300000_19, Object obj) throws Resources.NotFoundException {
        C787460Uo1 c787460Uo1 = (C787460Uo1) obj;
        if (TextUtils.equals(((User) aConsumerS142S0300000_19.l0).getUid(), String.valueOf(c787460Uo1.LIZ))) {
            User user = (User) aConsumerS142S0300000_19.l0;
            user.roomId = c787460Uo1.LIZIZ;
            if (!user.isLive()) {
                ((C863830Xnu) aConsumerS142S0300000_19.l1).d0((SearchCardParams) aConsumerS142S0300000_19.l2);
            }
        }
    }

    public static final void accept$2(AConsumerS142S0300000_19 aConsumerS142S0300000_19, Object obj) {
        C787460Uo1 c787460Uo1 = (C787460Uo1) obj;
        if (TextUtils.equals(((User) aConsumerS142S0300000_19.l0).getUid(), String.valueOf(c787460Uo1.LIZ))) {
            User user = (User) aConsumerS142S0300000_19.l0;
            user.roomId = c787460Uo1.LIZIZ;
            if (!user.isLive()) {
                ((C861710XkU) aConsumerS142S0300000_19.l1).e0((SearchCardParams) aConsumerS142S0300000_19.l2);
            }
        }
    }

    public static final void accept$3(AConsumerS142S0300000_19 aConsumerS142S0300000_19, Object obj) {
        C787460Uo1 c787460Uo1 = (C787460Uo1) obj;
        if (TextUtils.equals(((User) aConsumerS142S0300000_19.l0).getUid(), String.valueOf(c787460Uo1.LIZ))) {
            User user = (User) aConsumerS142S0300000_19.l0;
            user.roomId = c787460Uo1.LIZIZ;
            if (!user.isLive()) {
                ((C868400XvH) aConsumerS142S0300000_19.l1).c0((SearchCardParams) aConsumerS142S0300000_19.l2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void accept$0(Y.AConsumerS142S0300000_19 r8, java.lang.Object r9) throws org.json.JSONException {
        /*
            java.lang.Object r7 = r8.l0
            com.ss.android.ugc.aweme.feed.ui.FeedAvatarView r7 = (com.ss.android.ugc.aweme.feed.ui.FeedAvatarView) r7
            java.lang.Object r2 = r8.l1
            X.0UnI r2 = (X.InterfaceC787010UnI) r2
            java.lang.Object r5 = r8.l2
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = (com.ss.android.ugc.aweme.feed.model.Aweme) r5
            com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse r9 = (com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse) r9
            r7.getClass()
            if (r9 == 0) goto L87
            java.util.List r0 = r9.getData()
            if (r0 == 0) goto L87
            java.util.List r0 = r9.getData()
            java.util.Iterator r1 = r0.iterator()
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L87
            java.lang.Object r6 = r1.next()
            X.0UXu r6 = (X.C778190UXu) r6
            long r3 = r6.LIZ()
            java.lang.String r0 = r7.e
            int r0 = r2.LJ(r5, r0)
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L87
            java.util.List r0 = r6.LIZIZ()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto L87
            java.util.List r0 = r6.LIZIZ()
            java.util.Iterator r1 = r0.iterator()
            boolean r0 = r1.hasNext()
            r8 = 0
            if (r0 == 0) goto Lfa
            java.lang.Object r2 = r1.next()
            com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus r2 = (com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus) r2
            long r0 = r2.LIZLLL()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.getAuthor()
            java.lang.String r0 = r0.getUid()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lfa
            long r1 = r2.LIZJ()
        L76:
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.getAuthor()
            long r3 = r0.roomId
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L88
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.getAuthor()
            r7.LJIL(r0)
        L87:
            return
        L88:
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r0 != 0) goto L99
            android.content.Context r1 = r7.i
            r0 = 2131827344(0x7f111a90, float:1.9287598E38)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
            r0.show()
            return
        L99:
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.getAuthor()
            if (r0 == 0) goto L87
            com.ss.android.ugc.aweme.profile.model.User r8 = r5.getAuthor()
            java.lang.String r0 = r7.e
            java.lang.String r6 = "homepage_hot"
            boolean r0 = android.text.TextUtils.equals(r0, r6)
            r3 = -1
            if (r0 != 0) goto Lc0
            java.lang.String r0 = r7.e
            java.lang.String r6 = "homepage_follow"
            boolean r0 = android.text.TextUtils.equals(r0, r6)
            if (r0 == 0) goto Lf7
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.d
            if (r0 == 0) goto Lc0
            int r3 = r0.getAwemePosition()
        Lc0:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r0 = "order"
            r5.putInt(r0, r3)
            java.lang.String r3 = "user_distribution_source"
            java.lang.String r0 = "friend_delegate"
            r5.putString(r3, r0)
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            r0.LJJLIL()
            X.0aOU r4 = X.C620150ODy.LIZ
            X.0a1P r3 = new X.0a1P
            android.content.Context r0 = r7.i
            r3.<init>(r0, r1)
            X.0a0d r1 = r3.LIZIZ
            r1.LJ = r6
            java.lang.String r0 = "video_head"
            r1.LJFF = r0
            java.lang.String r1 = r8.getRequestId()
            X.0a0d r0 = r3.LIZIZ
            r0.LJI = r1
            r0.LJII = r5
            r4.LIZJ(r3)
            return
        Lf7:
            java.lang.String r6 = r7.e
            goto Lc0
        Lfa:
            r1 = 0
            goto L76
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS142S0300000_19.accept$0(Y.AConsumerS142S0300000_19, java.lang.Object):void");
    }

    public AConsumerS142S0300000_19(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
