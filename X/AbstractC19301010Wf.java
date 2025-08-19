package X;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.10Wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19301010Wf extends RecyclerView.ViewHolder {
    public Activity mActivity;
    public AvatarImageView mAiHead;
    public Button mBlackBtn;
    public View mBlackBtnClick;
    public int mBlockSource;
    public View mLlRoot;
    public int mThemeMode;
    public TextView mTvName;
    public TextView mTvOpusFans;
    public User mUser;
    public Function1<User, Unit> removeListener;

    public abstract void displayBlockStatus();

    public int getBlockBackgroundResId() {
        return R.drawable.__res_0x7f085759;
    }

    public int getUnBlockBackgroundResId() {
        return R.drawable.__res_0x7f084edb;
    }

    public Activity getActivity() {
        return this.mActivity;
    }

    public AvatarImageView getAiHead() {
        return this.mAiHead;
    }

    public Button getBlackBtn() {
        return this.mBlackBtn;
    }

    public View getBlackBtnClick() {
        return this.mBlackBtnClick;
    }

    public int getBlockSource() {
        return this.mBlockSource;
    }

    public View getLlRoot() {
        return this.mLlRoot;
    }

    public Function1<User, Unit> getRemoveListener() {
        return this.removeListener;
    }

    public int getThemeMode() {
        return this.mThemeMode;
    }

    public TextView getTvName() {
        return this.mTvName;
    }

    public TextView getTvOpusFans() {
        return this.mTvOpusFans;
    }

    public User getUser() {
        return this.mUser;
    }

    public void setActivity(Activity activity) {
        this.mActivity = activity;
    }

    public void setAiHead(AvatarImageView avatarImageView) {
        this.mAiHead = avatarImageView;
    }

    public void setBlackBtn(Button button) {
        this.mBlackBtn = button;
    }

    public void setBlackBtnClick(View view) {
        this.mBlackBtnClick = view;
    }

    public void setBlockSource(int i) {
        this.mBlockSource = i;
    }

    public void setLlRoot(View view) {
        this.mLlRoot = view;
    }

    public void setRemoveListener(Function1<User, Unit> function1) {
        this.removeListener = function1;
    }

    public void setThemeMode(int i) {
        this.mThemeMode = i;
    }

    public void setTvName(TextView textView) {
        this.mTvName = textView;
    }

    public void setTvOpusFans(TextView textView) {
        this.mTvOpusFans = textView;
    }

    public void setUser(User user) {
        this.mUser = user;
    }

    public AbstractC19301010Wf(View view, Activity activity) {
        super(view);
        this.mActivity = activity;
        this.mAiHead = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b0j);
        this.mTvName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b0k);
        this.mTvOpusFans = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b0l);
        this.mLlRoot = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b0m);
        this.mBlackBtn = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b0h);
        this.mBlackBtnClick = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b0i);
        C1362860lSb.LIZJ(this.mLlRoot);
        C1362860lSb.LIZJ(this.mBlackBtn);
    }

    public void bind(User user, int i, int i2) {
        if (user == null) {
            return;
        }
        this.mThemeMode = i2;
        this.mBlockSource = i;
        this.mUser = user;
        displayBlockStatus();
        FrescoHelper.LJIIJJI(this.mUser.getAvatarThumb(), this.mAiHead);
        this.mTvName.setText(UserNameUtils.LIZ(this.mUser));
        if (!TextUtils.isEmpty(user.getSignature())) {
            this.mTvOpusFans.setText(user.getSignature());
            this.mTvOpusFans.setVisibility(0);
        } else {
            this.mTvOpusFans.setVisibility(8);
        }
    }
}
