package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabFragment;
import com.ss.android.ugc.aweme.social.familiarrecommend.exp.ProfileRecommendTipSettings;
import com.ss.android.ugc.aweme.social.familiarrecommend.tip.FamiliarRecommendTipVM;
import com.ss.android.ugc.aweme.social.familiarrecommend.tip.ProfileRecommendTipStatusHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.10wS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19450110wS {
    public static final /* synthetic */ KProperty<Object>[] LJFF;
    public final boolean LIZ;
    public final Fragment LIZIZ;
    public final C1024190ceM LIZJ;
    public final C1024200ceN LIZLLL;
    public boolean LJ;

    public final int LIZIZ() {
        return this.LIZJ.LIZ(this, LJFF[0]);
    }

    public final boolean LIZJ() {
        if (this.LIZ && ProfileRecommendTipStatusHolder.LIZ().LIZ && !this.LJ) {
            return true;
        }
        return false;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C19450110wS.class, "defaultShowTipCount", "getDefaultShowTipCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C19450110wS.class, "lastShowTipTimeStampByCancelRecommend", "getLastShowTipTimeStampByCancelRecommend()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LJFF = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    public final boolean LIZ() {
        if (this.LIZ) {
            ProfileRecommendTipSettings.LIZ.getClass();
            if (((C19450410wV) ProfileRecommendTipSettings.LIZJ.getValue()).LIZJ()) {
                if (!ProfileRecommendTipStatusHolder.LIZ().LIZ || LIZJ()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void LJ() {
        if (this.LIZ) {
            ProfileRecommendTipSettings.LIZ.getClass();
            if (((C19450410wV) ProfileRecommendTipSettings.LIZJ.getValue()).LIZJ() && this.LJ) {
                this.LJ = false;
                FamiliarRecommendTipVM familiarRecommendTipVMLIZ = FamiliarRecommendTipVM.Companion.LIZ(this.LIZIZ);
                if (familiarRecommendTipVMLIZ != null) {
                    C10KQ.LIZ("removeTip");
                    C094Z.LJFF((MutableLiveData) familiarRecommendTipVMLIZ.b.getValue(), null);
                }
            }
        }
    }

    public final void LIZLLL() {
        ProfileRecommendTipStatusHolder.LIZ().LIZ = true;
        this.LJ = true;
        ProfileRecommendTipSettings.LIZ.getClass();
        String strLIZLLL = ((C19450410wV) ProfileRecommendTipSettings.LIZJ.getValue()).LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "你推荐过的作品，仅互关朋友可见";
        }
        FamiliarRecommendTipVM familiarRecommendTipVMLIZ = FamiliarRecommendTipVM.Companion.LIZ(this.LIZIZ);
        if (familiarRecommendTipVMLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notify showTip : ");
            sb.append(strLIZLLL);
            C10KQ.LIZ(StringBuilderCache.release(sb));
            C094Z.LJFF((MutableLiveData) familiarRecommendTipVMLIZ.a.getValue(), strLIZLLL);
        }
    }

    public C19450110wS(FamiliarRecommendTabFragment host, boolean z) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = z;
        this.LIZIZ = host;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarRecommendHeaderTipManager init uid: ");
        sb.append(AccountProxyService.userService().getCurUserId());
        C10KQ.LIZ(StringBuilderCache.release(sb));
        this.LIZJ = new C1024190ceM(8, "key_default_tip_show_count", "familiar_recommend_header_tip_repo", true);
        this.LIZLLL = new C1024200ceN(8, "key_last_cancel_recommend_show_tip_timestamp", "familiar_recommend_header_tip_repo", true);
    }
}
