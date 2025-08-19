package X;

import Y.ACListenerS259S0200000_38;
import Y.ACListenerS560S0100000_38;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19302310Ws extends OptionAction implements InterfaceC19304710Xq {
    public final InterfaceC19298310Ve h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19302310Ws(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        InterfaceC19298310Ve blockUserPresenter = C19512111Fk.LIZIZ.getBlockUserPresenter(2);
        this.h = blockUserPresenter;
        blockUserPresenter.LJJIII(this);
        blockUserPresenter.setEnterFrom(this.c);
    }

    public final void LJ(EventMapBuilder eventMapBuilder) {
        String uid;
        User author;
        InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
        Aweme aweme = this.b;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilder.appendParam("is_friend", ObjectExtKt.toInt(interfaceC19380410lDLIZ.LIZIZ("not_see", uid)));
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        User author;
        String aid;
        DmtDialog dmtDialogCreate;
        Intrinsics.checkNotNullParameter(v, "v");
        Aweme aweme = this.b;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            if (author.getUserNotSee() == 1) {
                PrivacyPermissionService.LIZIZ.LJJJLIIL(1, "长按面板", "点击按钮：不看Ta", author.getUid());
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
                eventMapBuilderNewBuilder.appendParam("enter_method", this.d);
                eventMapBuilderNewBuilder.appendParam("to_user_id", author.getUid());
                LJ(eventMapBuilderNewBuilder);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_unmute", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.longpress.NotSeeHimAction", "com.ss.android.ugc.aweme.privacy.longpress.NotSeeHimAction", "doClick", "(Landroid/view/View;)V", "0");
                this.h.LJ(0, author);
                return;
            }
            PrivacyPermissionService.LIZIZ.LJJJLIIL(0, "长按面板", "点击按钮：不看Ta", author.getUid());
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", this.c);
            eventMapBuilderNewBuilder2.appendParam("enter_method", this.d);
            eventMapBuilderNewBuilder2.appendParam("to_user_id", author.getUid());
            Aweme aweme2 = this.b;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder2.appendParam("group_id", aid);
            eventMapBuilderNewBuilder2.appendParam("is_friend", Boolean.valueOf(C1DCZ.LIZIZ.LIZ().LJI(author, "click_exclude")));
            LJ(eventMapBuilderNewBuilder2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_mute", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.privacy.longpress.NotSeeHimAction", "com.ss.android.ugc.aweme.privacy.longpress.NotSeeHimAction", "doClick", "(Landroid/view/View;)V", "0");
            DmtDialog.Builder builderLIZ = C19512111Fk.LIZIZ.getBlockService().LIZ(v.getContext(), author, new ACListenerS259S0200000_38(author, this, 13), new ACListenerS560S0100000_38(author, 17));
            if (builderLIZ == null || (dmtDialogCreate = builderLIZ.create()) == null) {
                return;
            }
            dmtDialogCreate.showDmtDialog();
        }
    }

    @Override // X.InterfaceC19304710Xq
    public final void onBlockUserFailed(User user, String str) {
        Intrinsics.checkNotNullParameter(user, "user");
        PrivacyPermissionService.LIZIZ.LJJJLIIL(user.getUserNotSee(), "长按面板", "请求失败", user.getUid());
        if (!TextUtils.isEmpty(str)) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
        } else if (user.getUserNotSee() == 0) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f117085).show();
        } else {
            if (user.getUserNotSee() != 1) {
                return;
            }
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f117061).show();
        }
    }

    @Override // X.InterfaceC19304710Xq
    public final void onBlockUserSuccess(User user, int i) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (i != 0) {
            if (i == 1) {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                DmtToast.makePositiveToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getString(R.string.__res_0x7f111a1c, AnonymousClass1164.LIZIZ.LJIJI().LJFF(user))).show();
                PrivacyPermissionService.LIZIZ.LJJJLIIL(1, "长按面板", "请求成功", user.getUid());
                String uid = user.getUid();
                if (uid != null) {
                    EventBusWrapper.post(new C2048807tb(uid));
                    return;
                }
                return;
            }
            return;
        }
        AppContextManager appContextManager2 = AppContextManager.INSTANCE;
        DmtToast.makePositiveToast(appContextManager2.getApplicationContext(), appContextManager2.getApplicationContext().getString(R.string.__res_0x7f1119f0, AnonymousClass1164.LIZIZ.LJIJI().LJFF(user))).show();
        PrivacyPermissionService.LIZIZ.LJJJLIIL(0, "长按面板", "请求成功", user.getUid());
    }
}
