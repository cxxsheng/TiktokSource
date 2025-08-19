package Y;

import O.O;
import X.C0YVL;
import X.C1044620dBJ;
import X.C1071060drx;
import X.C1071070dry;
import X.C1077430e2E;
import X.C861070XjS;
import X.InterfaceC1220540hl3;
import android.app.Activity;
import android.text.Layout;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.DetailTailServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.PAGE;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public class ARunnableS158S0200000_24 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS158S0200000_24 aRunnableS158S0200000_24) {
        C1077430e2E c1077430e2E = (C1077430e2E) aRunnableS158S0200000_24.l0;
        View view = (View) aRunnableS158S0200000_24.l1;
        ViewSwitcher viewSwitcher = (ViewSwitcher) c1077430e2E.b.LJIIJ(R.id.d_k).LJJIJIL();
        if (viewSwitcher.getChildCount() != 0 && c1077430e2E.z.getResources().getString(R.string.__res_0x7f111617).contentEquals(((TextView) viewSwitcher.getCurrentView()).getText())) {
            viewSwitcher.showNext();
            viewSwitcher.getCurrentView().clearAnimation();
            viewSwitcher.getNextView().clearAnimation();
        }
        view.clearAnimation();
        view.animate().cancel();
        c1077430e2E.LJJL("spin cancel icon scale anim");
    }

    public static final void run$1(ARunnableS158S0200000_24 aRunnableS158S0200000_24) {
        final C0YVL c0yvl = (C0YVL) aRunnableS158S0200000_24.l0;
        Comment comment = (Comment) aRunnableS158S0200000_24.l1;
        c0yvl.getClass();
        CommentService.LIZ.getClass();
        String strLLJILJILJ = CommentServiceImpl.LLLL().LLJILJILJ(comment, CommentServiceImpl.LLLL().LLLF(c0yvl.a, c0yvl.b.getPaint(), c0yvl.b.getMeasuredWidth()));
        if (!TextUtils.isEmpty(strLLJILJILJ)) {
            String strLJJ = CommentServiceImpl.LLLL().LJJ(c0yvl.a, 5, c0yvl.b, strLLJILJILJ, UIUtils.getScreenWidth(c0yvl.b.getContext()) - UnitUtils.dp2px(48.0d), Layout.getDesiredWidth("...", c0yvl.b.getPaint()), 14.0f);
            MentionTextView mentionTextView = c0yvl.b;
            if (strLJJ == null) {
                strLJJ = strLLJILJILJ;
            }
            mentionTextView.setText(strLJJ);
            CommentServiceImpl.LLLL().LLFII(c0yvl.b, CommentColorMode.MODE_LIGHT_OR_DARK);
        }
        List<TextExtraStruct> listLJJL = CommentServiceImpl.LLLL().LJJL(comment);
        Iterator<TextExtraStruct> it = listLJJL.iterator();
        while (it.hasNext()) {
            if (it.next().getType() != 14) {
                MentionTextView mentionTextView2 = c0yvl.b;
                mentionTextView2.setSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mentionTextView2.getResources(), R.color.__res_0x7f0601f2));
            }
        }
        c0yvl.b.setOnSpanClickListener(new InterfaceC1220540hl3() { // from class: X.0dgw
            @Override // X.InterfaceC1220540hl3
            public final void onClick(View view, TextExtraStruct textExtraStruct) {
                C0YVL c0yvl2 = c0yvl;
                if (textExtraStruct.getType() == 16) {
                    if (textExtraStruct.getLink() != null) {
                        SmartRouter.buildRoute(c0yvl2.b.getContext(), textExtraStruct.getLink()).open();
                        return;
                    }
                    return;
                }
                if (textExtraStruct.getType() == 14) {
                    return;
                }
                AppMonitor appMonitor = AppMonitor.INSTANCE;
                if (appMonitor.getCurrentActivity() != null) {
                    C2249061Cth.LIZLLL();
                    C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                    Activity currentActivity = appMonitor.getCurrentActivity();
                    C1B0H c1b0h = new C1B0H(O.C("aweme://user/profile/", textExtraStruct.getUserId()));
                    c1b0h.LIZIZ("sec_user_id", textExtraStruct.getSecUid());
                    c2249061Cth.LJI(currentActivity, c1b0h.LIZJ());
                }
                MobClickHelper.onEvent(c0yvl2.b.getContext(), "name", "comment_at", textExtraStruct.getUserId(), 0L);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", c0yvl2.c);
                eventMapBuilderNewBuilder.appendParam("to_user_id", textExtraStruct.getUserId());
                eventMapBuilderNewBuilder.appendParam("relation_tag", textExtraStruct.getUserFollowStatus());
                eventMapBuilderNewBuilder.appendParam("group_id", c0yvl2.e);
                eventMapBuilderNewBuilder.appendParam("author_id", c0yvl2.f);
                eventMapBuilderNewBuilder.appendParam("enter_method", "click_comment_name");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.flowfeed.vh.CommentFollowFeedMomentViewHolder", "com.ss.android.ugc.aweme.flowfeed.vh.CommentFollowFeedMomentViewHolder", "lambda$bind$1", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/model/TextExtraStruct;)V", "0");
                Feed0VVManagerUtils.LIZLLL(PAGE.PROFILE);
            }
        });
        if (C1044620dBJ.LJIJJLI(comment)) {
            int length = strLLJILJILJ.length();
            listLJJL.addAll(DetailTailServiceImpl.LIZJ().LIZIZ(new C1071060drx(c0yvl.itemView.getContext(), comment.getEmoji(), comment.getImageList(), C1044620dBJ.LJJJJIZL(comment), C1044620dBJ.LJJI(comment), length - 1, length, "", CommentColorMode.MODE_LIGHT_OR_DARK, (C1071070dry) null, false, (Function0<Unit>) null, (Function0<Boolean>) null)));
        }
        c0yvl.b.LJJIFFI(listLJJL, new C861070XjS(true));
        c0yvl.b.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public ARunnableS158S0200000_24(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
