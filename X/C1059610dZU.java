package X;

import Y.AConsumerS111S0100000_24;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.api.CommentRealApi;
import com.ss.android.ugc.aweme.experiment.CommentEnableAiCloneSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS38S0001000_24;

/* renamed from: X.0dZU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059610dZU {
    public static volatile boolean LIZ;
    public static boolean LIZIZ;
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static final Set<String> LIZLLL = new LinkedHashSet();

    public static boolean LIZ() {
        int intValue = ABManager.getInstance().getIntValue(true, "comment_ai_clone_opt", 31744, 0);
        if (AccountProxyService.userService().isLogin()) {
            if (intValue != AccountProxyService.userService().getCurUser().getAiCmtExposure() && CommentEnableAiCloneSetting.isOpen() && !LIZ) {
                ((CommentRealApi) CommentApi.LIZ.create(CommentRealApi.class)).commentAiExposure(intValue).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS38S0001000_24(intValue, 11), 10), new AConsumerS111S0100000_24(AFLambdaS382S0000000_24.get$arr$(36), 10));
            }
            LIZ = true;
        } else {
            LIZIZ = true;
        }
        if (intValue == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme != null && aweme.aiCloneSwitch == 1) {
            return true;
        }
        return false;
    }
}
