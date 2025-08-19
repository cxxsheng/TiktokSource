package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Wr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19302210Wr implements InterfaceC19304710Xq {
    public final Activity a;
    public final Aweme b;
    public final String c;
    public final String d;
    public final InterfaceC19298310Ve e;

    public final void LIZ(EventMapBuilder eventMapBuilder) {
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

    public C19302210Wr(Activity mContext, Aweme aweme, String mEnterFrom, String mEnterMethod) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        Intrinsics.checkNotNullParameter(mEnterMethod, "mEnterMethod");
        this.a = mContext;
        this.b = aweme;
        this.c = mEnterFrom;
        this.d = mEnterMethod;
        InterfaceC19298310Ve blockUserPresenter = C19512111Fk.LIZIZ.getBlockUserPresenter(2);
        this.e = blockUserPresenter;
        blockUserPresenter.LJJIII(this);
        blockUserPresenter.setEnterFrom(mEnterFrom);
    }
}
