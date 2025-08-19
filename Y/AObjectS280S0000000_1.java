package Y;

import X.C1050920dLT;
import X.C943920aYt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.feed.photo.AdPhotoControlComponent;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.dislike.filter.checker.NotSeeHimFilter;
import com.ss.android.ugc.aweme.dislike.filter.checker.UserBlockFilter;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionHelper;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.mix.refactor.detail.CompilationDetailFragmentV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AObjectS280S0000000_1 implements Observer {
    public final int $t;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
        }
    }

    public AObjectS280S0000000_1(int i) {
        this.$t = i;
    }

    public AObjectS280S0000000_1(CompilationDetailFragmentV2 compilationDetailFragmentV2, int i) {
        this.$t = i;
    }

    public AObjectS280S0000000_1(AdPhotoControlComponent adPhotoControlComponent, int i) {
        this.$t = i;
    }

    public static final void onChanged$5(AObjectS280S0000000_1 aObjectS280S0000000_1, Object obj) {
        Integer num = (Integer) obj;
        Intrinsics.checkNotNull(num);
        num.intValue();
        ((LinkedList) C943920aYt.LIZIZ).clear();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    public static final void onChanged$0(AObjectS280S0000000_1 aObjectS280S0000000_1, Object obj) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public static final void onChanged$3(AObjectS280S0000000_1 aObjectS280S0000000_1, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 1) {
            PageExecutionHelper.INSTANCE.toggle(PageExecutionType.MAIN_TAB_SCROLL);
        }
    }

    public static final void onChanged$4(AObjectS280S0000000_1 aObjectS280S0000000_1, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 1) {
            PageExecutionHelper.INSTANCE.toggle(PageExecutionType.HOME_TAB_SCROLL);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    public static final void onChanged$6(AObjectS280S0000000_1 aObjectS280S0000000_1, Object obj) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public static final void onChanged$1(AObjectS280S0000000_1 aObjectS280S0000000_1, Object obj) {
        Integer numValueOf;
        C1050920dLT c1050920dLT = (C1050920dLT) obj;
        if (c1050920dLT != null && (numValueOf = Integer.valueOf(c1050920dLT.LIZJ)) != null) {
            if (numValueOf.intValue() == 1) {
                UserBlockFilter.LIZJ.LJI(c1050920dLT.LIZ);
                return;
            }
            if (numValueOf.intValue() != 0) {
                return;
            }
            UserBlockFilter userBlockFilter = UserBlockFilter.LIZJ;
            String str = c1050920dLT.LIZ;
            if (str == null) {
                userBlockFilter.getClass();
            } else {
                if (!userBlockFilter.LIZJ()) {
                    return;
                }
                ((ConcurrentHashSet) userBlockFilter.LIZ.getValue()).remove(str);
            }
        }
    }

    public static final void onChanged$2(AObjectS280S0000000_1 aObjectS280S0000000_1, Object obj) {
        String uid;
        Integer numValueOf;
        User user = (User) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("not_see_him onChanged User：");
        Integer numValueOf2 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(' ');
        if (user != null) {
            numValueOf2 = Integer.valueOf(user.userNotSee);
        }
        sb.append(numValueOf2);
        Logger.d("dislikeComponent", StringBuilderCache.release(sb));
        if (user != null && (numValueOf = Integer.valueOf(user.userNotSee)) != null) {
            if (numValueOf.intValue() == 1) {
                NotSeeHimFilter.LIZJ.LJI(user);
                return;
            }
            if (numValueOf.intValue() != 0) {
                return;
            }
            NotSeeHimFilter notSeeHimFilter = NotSeeHimFilter.LIZJ;
            if (user == null) {
                notSeeHimFilter.getClass();
            } else {
                if (!notSeeHimFilter.LIZJ()) {
                    return;
                }
                ((ConcurrentHashSet) notSeeHimFilter.LIZ.getValue()).remove(user);
            }
        }
    }
}
