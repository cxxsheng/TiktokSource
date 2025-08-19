package X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081600e8x implements SheetAction, C0W6B {
    public final Aweme a;
    public final C2244551CmQ<C0G80<BaseResponse>, C0W6B> b;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // X.C0W6B
    public final void onChangeFailed() {
    }

    @Override // X.C0W6B
    public final void onChangeSuccess() {
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return ChannelKey.comment.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        if (LIZ()) {
            return R.string.__res_0x7f111626;
        }
        return R.string.__res_0x7f11167b;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (LIZ()) {
            if (C1083510eC2.LIZ) {
                return R.drawable.__res_0x7f085928;
            }
            return R.drawable.__res_0x7f083356;
        }
        return R.drawable.__res_0x7f083357;
    }

    public final boolean LIZ() {
        if (this.a.getAuthor() != null) {
            User author = this.a.getAuthor();
            Intrinsics.checkNotNull(author);
            if (author.getCommentSetting() == 3) {
                return false;
            }
        }
        if (this.a.getCommentSetting() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    public C1081600e8x(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
        C2244551CmQ<C0G80<BaseResponse>, C0W6B> c2244551CmQProvidePushSettingChangePresenter = C2397761Imx.LIZIZ.providePushSettingChangePresenter();
        c2244551CmQProvidePushSettingChangePresenter.LJJ(this);
        this.b = c2244551CmQProvidePushSettingChangePresenter;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (ShareDependServiceImpl.LJJLIIIJ().LIZLLL(this.a)) {
            DmtToast.makeNegativeToast(context, R.string.__res_0x7f110288).show();
        }
        int i = 0;
        if (LIZ()) {
            this.b.sendRequest("item_comment", 3, this.a.getAid());
        } else {
            if (this.a.getAuthor() != null) {
                User author = this.a.getAuthor();
                Intrinsics.checkNotNull(author);
                if (author.getCommentSetting() == 3) {
                    DmtToast.makeNeutralToast(context, R.string.__res_0x7f1105c7).show();
                    return;
                }
            }
            this.b.sendRequest("item_commend", 0, this.a.getAid());
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        Aweme aweme = this.a;
        if (LIZ()) {
            i = 3;
        }
        iAwemeServiceLJIJI.LIZIZ(i, aweme);
        EventBusWrapper.post(new C1051100dLl(8, this.a.getAid()));
    }
}
