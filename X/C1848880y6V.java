package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ShareScene;
import com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView;
import com.ss.android.ugc.aweme.im.ui.IncentiveShareDialog;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y6V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848880y6V implements InterfaceC1844450xzM {
    public static final C1848880y6V LIZ = new C1848880y6V();

    @Override // X.InterfaceC1844450xzM
    public final long LIZIZ() {
        return C1737530vCu.LIZJ();
    }

    @Override // X.InterfaceC1844450xzM
    public final List<IMContact> LJ() {
        return C1855800yHf.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC1844450xzM
    public final IncentiveChatSelectGroupPanelTitleView LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new IncentiveChatSelectGroupPanelTitleView(context);
    }

    @Override // X.InterfaceC1844450xzM
    public final String LIZ(Aweme aweme) {
        if (C1118880f75.LIZIZ) {
            if (aweme != null) {
                PlatformAbility.LIZIZ.getCommonFeed().LJJIJIL();
                return (String) aweme.getOtherParam("incentive_coin_task_id");
            }
            return null;
        }
        C1105000ekh c1105000ekh = (C1105000ekh) TaskServiceImpl.LJJII().LJI(C1105000ekh.class, false);
        if (c1105000ekh != null && c1105000ekh.LJIIIIZZ) {
            return c1105000ekh.LIZLLL;
        }
        return null;
    }

    @Override // X.InterfaceC1844450xzM
    public final Object LIZLLL(Class cls, String str) {
        return GsonUtil.LJII(cls, str);
    }

    @Override // X.InterfaceC1844450xzM
    public final IncentiveShareDialog LJFF(Context context, int i, C1847420y49 c1847420y49, C1844460xzN c1844460xzN, String str, String str2, String str3, PitayaTaskInfo pitayaTaskInfo) {
        Context currentActivity = context;
        IncentiveShareDialog.Companion.getClass();
        if (i >= ShareScene.PRIVATE.getValue() && i <= ShareScene.GROUP.getValue()) {
            if (currentActivity != null || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
                return new IncentiveShareDialog(currentActivity, i, c1847420y49, c1844460xzN, str, str2, str3, pitayaTaskInfo);
            }
            return null;
        }
        return null;
    }
}
