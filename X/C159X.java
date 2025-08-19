package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.socialnotice.expriment.HighFansOtherTabOpt;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.159X, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C159X {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public int LJFF;

    public final int hashCode() {
        return (this.LIZIZ.hashCode() * 31) + this.LIZJ;
    }

    public final int LIZIZ() {
        Lazy lazy = NoticeConstantsHelper.LIZ;
        if (NoticeConstantsHelper.LJIIL(this.LIZJ) || (HighFansOtherTabOpt.LIZ() && this.LIZ == 8 && this.LIZJ != NoticeConstantsHelper.LJIIIZ())) {
            this.LJFF = 0;
            return 0;
        }
        int[] iArr = {this.LIZJ};
        Lazy lazy2 = NoticeManager.LIZ;
        int iLJI = NoticeManager.LJI(iArr);
        this.LJFF = iLJI;
        return iLJI;
    }

    public final INoticeMobParams LIZ() {
        String str;
        String str2 = this.LIZLLL;
        if (str2 != null && str2.length() != 0 && 0 == 0) {
            try {
                JSONObject jSONObject = new JSONObject(this.LIZLLL);
                NoticeMobParams.Companion.getClass();
                NoticeMobParams noticeMobParams = new NoticeMobParams();
                noticeMobParams.put(jSONObject);
                return noticeMobParams;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.be.not54", "grem1tra1p", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        NoticeMobParams.Companion.getClass();
        NoticeMobParams noticeMobParams2 = new NoticeMobParams();
        int i = this.LIZJ;
        if (i == NoticeConstantsHelper.LJIIIZ()) {
            str = "all";
        } else if (i == NoticeConstantsHelper.LJIIJ()) {
            str = "recommend";
        } else if (i == NoticeConstantsHelper.LJIIJJI()) {
            str = "zanshang";
        } else if (i == NoticeConstantsHelper.LJFF()) {
            str = "comment_received";
        } else if (i == -101) {
            str = "comment_sent";
        } else if (i == 520) {
            str = "bullet_received";
        } else if (i == -102) {
            str = "bullet_sent";
        } else {
            str = "null";
        }
        noticeMobParams2.setFilterType(str);
        return noticeMobParams2;
    }

    public final void LIZJ(boolean z) {
        String str;
        INoticeMobParams accountType = LIZ().setAccountType(C159D.LIZ(this.LIZ));
        if (z) {
            str = "click";
        } else {
            str = "show";
        }
        accountType.setActionType(str).onEventV3("notification_filter");
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C159X.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.socialnotice.bean.NoticeSubTab");
        C159X c159x = (C159X) obj;
        if (Intrinsics.areEqual(this.LIZIZ, c159x.LIZIZ) && this.LIZJ == c159x.LIZJ) {
            return true;
        }
        return false;
    }

    public C159X(int i, String title, int i2, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = i;
        this.LIZIZ = title;
        this.LIZJ = i2;
        this.LIZLLL = str;
        if (i2 == NoticeConstantsHelper.LJFF()) {
            str2 = "comments_from_others";
        } else if (i2 == -101) {
            str2 = "comments_from_me";
        } else if (i2 == 520) {
            str2 = "bullet_comments";
        } else if (i2 == -102) {
            str2 = "bullet_comments_from_me";
        } else if (i2 == NoticeConstantsHelper.LJIIJ()) {
            str2 = "recommend";
        } else if (i2 == NoticeConstantsHelper.LJIIJJI()) {
            str2 = "zanshang";
        } else {
            str2 = "error";
        }
        this.LJ = str2;
        this.LJFF = LIZIZ();
    }
}
