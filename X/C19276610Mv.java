package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.bubble.RecentDeleteTips;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Mv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19276610Mv {
    public final C10TZ LIZ;
    public DuxPopover LIZIZ;

    public C19276610Mv(C10TZ pandaZoo) {
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.LIZ = pandaZoo;
        AccountProxyService.get().userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.10Mx
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "RecentDelete";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                boolean z = RecentDeleteTips.LIZ;
                RecentDeleteTips.LIZ = false;
            }
        });
    }

    public final void LIZ(View anchorView) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        FragmentActivity fragmentActivityLJFF = this.LIZ.LJFF();
        if (fragmentActivityLJFF == null) {
            return;
        }
        final String userId = AccountProxyService.userService().getCurUserId();
        if (RecentDeleteTips.LIZ) {
            Intrinsics.checkNotNull(userId);
            Intrinsics.checkNotNullParameter(userId, "userId");
            Object value = RecentDeleteTips.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (!((Keva) value).getBoolean(userId, false)) {
                DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLJFF);
                builder.setBubbleText("删除的作品 7 天内可以在这里恢复");
                builder.setBgColor(-13026492);
                builder.setTextSize(14.0f);
                builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.10Mw
                    @Override // X.InterfaceC1036180cxh
                    public final void bubbleShow() {
                        this.LIZ.LIZ.q.LIZIZ = true;
                        boolean z = RecentDeleteTips.LIZ;
                        String userId2 = userId;
                        Intrinsics.checkNotNull(userId2);
                        Intrinsics.checkNotNullParameter(userId2, "userId");
                        Object value2 = RecentDeleteTips.LIZIZ.getValue();
                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                        ((Keva) value2).storeBoolean(userId2, true);
                        RecentDeleteTips.LIZ = false;
                    }
                };
                builder.getClass();
                builder.LJIJJLI = interfaceC1036180cxh;
                builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.10Mu
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                    public final void bubbleDismiss() {
                        this.LIZ.LIZ.q.LIZIZ = false;
                    }
                });
                DuxPopover duxPopoverBuild = builder.build();
                this.LIZIZ = duxPopoverBuild;
                if (duxPopoverBuild != null) {
                    duxPopoverBuild.show(anchorView, 80, false, duxPopoverBuild.getMeasuredWidth() / 2, -DuxUnitExtensionKt.dp2px(7), (int) DuxUnitExtensionKt.dp2px(4.5f));
                }
            }
        }
    }
}
