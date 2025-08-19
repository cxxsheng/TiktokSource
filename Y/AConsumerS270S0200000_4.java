package Y;

import X.C1690370tyq;
import X.C567460M7h;
import X.InterfaceC1658660t9h;
import android.app.Activity;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.verifypage.ResendMessageViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.viewholder.TeenRecommendAuthorHolder;
import io.reactivex.functions.Consumer;

/* loaded from: classes45.dex */
public class AConsumerS270S0200000_4 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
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
        }
    }

    public static final void accept$0(AConsumerS270S0200000_4 aConsumerS270S0200000_4, Object obj) {
        ResendMessageViewModel resendMessageViewModel;
        Activity activity = (Activity) aConsumerS270S0200000_4.l0;
        Message message = (Message) aConsumerS270S0200000_4.l1;
        String str = (String) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verify result:");
        sb.append(str);
        CrashlyticsWrapper.log(4, "CheckCodeManager", StringBuilderCache.release(sb));
        if (str.equals("success") && (resendMessageViewModel = (ResendMessageViewModel) C567460M7h.LIZ(activity, ResendMessageViewModel.class)) != null) {
            ((LiveData) resendMessageViewModel.a.getValue()).postValue(message);
        }
    }

    public static final void accept$1(AConsumerS270S0200000_4 aConsumerS270S0200000_4, Object obj) {
        C1690370tyq c1690370tyq = (C1690370tyq) aConsumerS270S0200000_4.l0;
        Aweme aweme = (Aweme) aConsumerS270S0200000_4.l1;
        c1690370tyq.LIZ.stopLineProgressBarAnimation();
        DmtToast.makeNeutralToast(c1690370tyq.LIZJ(), R.string.__res_0x7f11540b).show();
        InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" loadStory  awemeId: ");
        sb.append(aweme.getAid());
        interfaceC1658660t9hLJIJJLI.log("BaseListFragmentPanel", StringBuilderCache.release(sb));
    }

    public static final void accept$2(AConsumerS270S0200000_4 aConsumerS270S0200000_4, Object obj) {
        if (((BaseResponse) obj).status_code == 0) {
            User user = (User) aConsumerS270S0200000_4.l0;
            user.setMinorSubscribeStatus(Math.abs(1 - user.getMinorSubscribeStatus()));
            if (ModelExtKt.LJIIIZ((User) aConsumerS270S0200000_4.l0)) {
                User user2 = (User) aConsumerS270S0200000_4.l0;
                user2.setMinorSubscribedCount(user2.getMinorSubscribedCount() + 1);
            } else {
                ((User) aConsumerS270S0200000_4.l0).setMinorSubscribedCount(r1.getMinorSubscribedCount() - 1);
            }
            ((TeenRecommendAuthorHolder) aConsumerS270S0200000_4.l1).i2();
            return;
        }
        DmtToast.makeNeutralToast(((TeenRecommendAuthorHolder) aConsumerS270S0200000_4.l1).itemView.getContext(), R.string.__res_0x7f11853d).show();
    }

    public AConsumerS270S0200000_4(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
