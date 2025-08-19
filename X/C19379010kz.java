package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.experiment.ImUserRecommendLightInteractionExperiment;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.security.IMSendMessageLinkUtils;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.im.service.service.ILightInteractionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10kz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19379010kz implements InterfaceC19320710ba {
    public static final C19379010kz LIZ = new C19379010kz();

    @Override // X.InterfaceC19320710ba
    public final boolean LIZIZ() {
        if (LJ(2, 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC19320710ba
    public final void LIZLLL(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (StringsKt__StringsKt.isBlank(enterMethod)) {
            enterMethod = "friend_recommend";
        }
        LJFF(enterMethod, "show");
    }

    @Override // X.InterfaceC19320710ba
    public final boolean LIZJ(C19379110l0 interceptParams) {
        View view;
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ;
        View view2;
        View view3;
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ2;
        Intrinsics.checkNotNullParameter(interceptParams, "interceptParams");
        User user = interceptParams.LIZ;
        if (user == null || IMProxy.get().getExperimentService().LIZIZ(user.getSecUid())) {
            return false;
        }
        String str = interceptParams.LIZLLL;
        if (StringsKt__StringsKt.isBlank(str)) {
            str = "friend_recommend";
        }
        int iLJ = LJ(user.getFollowStatus(), interceptParams.LJFF);
        String str2 = "";
        if (iLJ != 1) {
            if (iLJ != 3 || (view2 = interceptParams.LIZIZ) == null || (view3 = interceptParams.LIZJ) == null || (entryLightInteractionConfLJIIIIZZ2 = IMProxy.get().getInteractionService().LJIIIIZZ("friend_recommand", null)) == null) {
                return false;
            }
            if (IMProxy.get().getInteractionService().LJII("add_friend_list", user.getUid())) {
                Context context = view2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                IExternalConversationService conversationService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getConversationService();
                C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                c0lkr.LIZIZ = user.getUid();
                c0lkr.LJI = "find_friends";
                c0lkr.LJII = "click_button";
                conversationService.LJIILL(context, c0lkr.LIZ(), null);
            } else {
                C1735060v8v c1735060v8v = new C1735060v8v();
                c1735060v8v.LJFF(entryLightInteractionConfLJIIIIZZ2);
                String uid = user.getUid();
                if (uid != null) {
                    str2 = uid;
                }
                c1735060v8v.LJIILIIL(str2);
                c1735060v8v.LJI(new C1734970v8m(str, interceptParams.LJ, 4));
                c1735060v8v.LIZIZ(new C1737590vD0(view2, view3));
                c1735060v8v.LJII(new C1382170lxk(true, 2));
                C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
                Lazy lazy = IMSendMessageLinkUtils.LIZ;
                IMSendMessageLinkUtils.LIZ(view2, c1735050v8uLIZ, LinkScene.LIGHT_INTERACT);
                IMProxy.get().getInteractionService().LIZJ(c1735050v8uLIZ);
                IMProxy.get().getInteractionService().LJ("add_friend_list", user.getUid(), true);
                Function0<Unit> function0 = interceptParams.LJIIIIZZ;
                if (function0 != null) {
                    function0.invoke();
                }
                LJFF(str, "click");
            }
            RecommendUserHelper.LJFF(interceptParams.LIZ, interceptParams.LJII, interceptParams.LJI);
            return true;
        }
        View view4 = interceptParams.LIZIZ;
        if (view4 == null || (view = interceptParams.LIZJ) == null || (entryLightInteractionConfLJIIIIZZ = IMProxy.get().getInteractionService().LJIIIIZZ("friend_recommand", null)) == null) {
            return false;
        }
        C1735060v8v c1735060v8v2 = new C1735060v8v();
        c1735060v8v2.LJFF(entryLightInteractionConfLJIIIIZZ);
        String uid2 = user.getUid();
        if (uid2 != null) {
            str2 = uid2;
        }
        c1735060v8v2.LJIILIIL(str2);
        c1735060v8v2.LJI(new C1734970v8m(str, interceptParams.LJ, 4));
        c1735060v8v2.LIZIZ(new C1737590vD0(view4, view));
        c1735060v8v2.LJII(new C1382170lxk(true, 2));
        C1735050v8u c1735050v8uLIZ2 = c1735060v8v2.LIZ();
        Lazy lazy2 = IMSendMessageLinkUtils.LIZ;
        IMSendMessageLinkUtils.LIZ(view4, c1735050v8uLIZ2, LinkScene.LIGHT_INTERACT);
        IMProxy.get().getInteractionService().LIZJ(c1735050v8uLIZ2);
        LJFF(str, "click");
        RecommendUserHelper.LJFF(interceptParams.LIZ, interceptParams.LJII, interceptParams.LJI);
        return true;
    }

    public static void LJFF(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "message");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("event_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("reply_friend_im", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.recuser.core.logic.interaction.GuideLightInteractionAfterFollowRecUserCard", "com.ss.android.ugc.aweme.recuser.core.logic.interaction.GuideLightInteractionAfterFollowRecUserCard", "mobReplyFriendIm", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC19320710ba
    public final int LJ(int i, int i2) {
        User curUser;
        if (i != 2) {
            return 0;
        }
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = IMProxy.get().getInteractionService().LJIIIIZZ("friend_recommand", null);
        if (!ImUserRecommendLightInteractionExperiment.LIZLLL || entryLightInteractionConfLJIIIIZZ == null || (IMProxy.get().getExperimentService().LLIIIILZ() && (curUser = AccountProxyService.userService().getCurUser()) != null && curUser.isBusinessAccount())) {
            return 0;
        }
        if (1 == i2) {
            return 1;
        }
        return 3;
    }

    @Override // X.InterfaceC19320710ba
    public final CharSequence LIZ(CharSequence charSequence, TextView textView, User user, int i) throws Resources.NotFoundException {
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ;
        Intrinsics.checkNotNullParameter(charSequence, "default");
        Intrinsics.checkNotNullParameter(textView, "textView");
        int iLJ = LJ(2, i);
        String uid = null;
        if (iLJ != 1) {
            if (iLJ != 3 || (entryLightInteractionConfLJIIIIZZ = IMProxy.get().getInteractionService().LJIIIIZZ("friend_recommand", null)) == null) {
                return charSequence;
            }
            String string = textView.getContext().getResources().getString(R.string.__res_0x7f117ac6);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ILightInteractionService interactionService = IMProxy.get().getInteractionService();
            if (user != null) {
                uid = user.getUid();
            }
            if (!interactionService.LJII("add_friend_list", uid)) {
                return IMProxy.get().getInteractionService().LJIIIZ(entryLightInteractionConfLJIIIIZZ, textView.getLineHeight()).toString();
            }
            return string;
        }
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ2 = IMProxy.get().getInteractionService().LJIIIIZZ("friend_recommand", null);
        if (entryLightInteractionConfLJIIIIZZ2 == null) {
            return charSequence;
        }
        return IMProxy.get().getInteractionService().LJIIIZ(entryLightInteractionConfLJIIIIZZ2, textView.getLineHeight());
    }
}
