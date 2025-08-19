package Y;

import X.C1229530hzY;
import X.C1667410tNo;
import X.C801730VQi;
import X.C801770VQm;
import X.C801810VQq;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.shared.writer.AccountWriter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.MaxHeightScrollView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter.ClickDescFeedLayerMaskDescPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;

/* loaded from: classes13.dex */
public class ACallableS54S0300000_19 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS54S0300000_19 aCallableS54S0300000_19) {
        C801770VQm c801770VQm = (C801770VQm) aCallableS54S0300000_19.l0;
        User user = (User) aCallableS54S0300000_19.l1;
        User user2 = (User) aCallableS54S0300000_19.l2;
        c801770VQm.getClass();
        C801770VQm.LIZIZ(user, user2);
        AccountWriter.LIZLLL(null);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS54S0300000_19 aCallableS54S0300000_19) {
        String nickname;
        String nickname2;
        C801770VQm c801770VQm = (C801770VQm) aCallableS54S0300000_19.l0;
        User user = (User) aCallableS54S0300000_19.l1;
        User user2 = (User) aCallableS54S0300000_19.l2;
        c801770VQm.getClass();
        C801770VQm.LIZIZ(user, user2);
        C801770VQm c801770VQm2 = (C801770VQm) aCallableS54S0300000_19.l0;
        User user3 = (User) aCallableS54S0300000_19.l1;
        User user4 = (User) aCallableS54S0300000_19.l2;
        c801770VQm2.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("old nickname: ");
        if (user3 != null) {
            nickname = user3.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(", avatar: ");
        sb.append(C801770VQm.LIZ(user3));
        StringBuilderCache.release(sb);
        if (user3 != null) {
            nickname2 = user3.getNickname();
        } else {
            nickname2 = null;
        }
        boolean z = !TextUtils.equals(nickname2, user4.getNickname());
        boolean z2 = !TextUtils.equals(C801770VQm.LIZ(user3), C801770VQm.LIZ(user4));
        if (!z && !z2) {
            Lazy lazy = AccountWriter.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("username changed - ");
            sb2.append(z);
            sb2.append("; avatar changed - ");
            sb2.append(z2);
            AccountWriter.LIZIZ(StringBuilderCache.release(sb2));
        } else {
            C801810VQq c801810VQq = new C801810VQq();
            if (z) {
                c801810VQq.LIZIZ = user4.getNickname();
            }
            if (z2) {
                c801810VQq.LIZJ = C801770VQm.LIZ(user4);
            }
            AccountWriter.LIZLLL(new C801730VQi(0, c801810VQq, null, 5));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f1  */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS54S0300000_19 r13) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS54S0300000_19.call$0(Y.ACallableS54S0300000_19):java.lang.Object");
    }

    public static final Object call$1(ACallableS54S0300000_19 aCallableS54S0300000_19) {
        String aid;
        boolean z;
        float height;
        Object objValueOf;
        QLiveData<String> qLiveData;
        String value;
        String authorUid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        ClickDescFeedLayerMaskDescPresenter clickDescFeedLayerMaskDescPresenter = (ClickDescFeedLayerMaskDescPresenter) aCallableS54S0300000_19.l0;
        MaxHeightScrollView maxHeightScrollView = (MaxHeightScrollView) aCallableS54S0300000_19.l1;
        MentionTextView mentionTextView = (MentionTextView) aCallableS54S0300000_19.l2;
        String eventType = clickDescFeedLayerMaskDescPresenter.LJJIZ().getEventType();
        String str = "";
        if (eventType == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        Aweme aweme = clickDescFeedLayerMaskDescPresenter.LJJIZ().getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = clickDescFeedLayerMaskDescPresenter.LJJIZ().getAweme();
        if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
            str = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        eventMapBuilderNewBuilder.appendParam("title_height", maxHeightScrollView.getHeight());
        if (Integer.valueOf(clickDescFeedLayerMaskDescPresenter.LJJJJLI()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            height = maxHeightScrollView.getHeight() / r1.intValue();
        } else {
            height = 0.0f;
        }
        eventMapBuilderNewBuilder.appendParam("title_height_percent", Float.valueOf(height));
        if (Integer.valueOf(mentionTextView.getHeight()).intValue() > 0) {
            objValueOf = Float.valueOf((float) Math.floor(mentionTextView.getLineCount() * (maxHeightScrollView.getHeight() / r1.intValue())));
        } else {
            objValueOf = 0;
        }
        eventMapBuilderNewBuilder.appendParam("title_row", objValueOf);
        eventMapBuilderNewBuilder.appendParam("all_title_row", mentionTextView.getLineCount());
        C1229530hzY c1229530hzY = (C1229530hzY) clickDescFeedLayerMaskDescPresenter.f9943t.getValue();
        if (c1229530hzY != null && (qLiveData = c1229530hzY.g) != null && (value = qLiveData.getValue()) != null && value.length() > 0) {
            eventMapBuilderNewBuilder.appendParam("enter_method", value);
        }
        eventMapBuilderNewBuilder.appendParam("item_play_time", C1667410tNo.LIZJ(clickDescFeedLayerMaskDescPresenter.LJJIJLIJ()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("title_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter.ClickDescFeedLayerMaskDescPresenter", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter.ClickDescFeedLayerMaskDescPresenter$resetUIByTextViewHeight$1$3$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS54S0300000_19(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj3;
        this.l1 = obj;
        this.l2 = obj2;
    }
}
