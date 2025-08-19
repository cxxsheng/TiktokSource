package X;

import Y.ACallableS109S0200000_12;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.freeflowcard.FreeFlowCardPhoto_ViewBinding;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0L6U, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L6U {
    public RemoteImageView LIZ;
    public TextView LIZIZ;
    public TextView LIZJ;
    public final View LIZLLL;

    public final void LIZ(C0L6T c0l6t) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        View view = this.LIZLLL;
        if (view == null) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        } else {
            view.measure(View.MeasureSpec.makeMeasureSpec(UnitUtils.dp2px(375.0d), 1073741824), View.MeasureSpec.makeMeasureSpec(UnitUtils.dp2px(667.0d), 1073741824));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            view.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        }
        Task.callInBackground(new ACallableS109S0200000_12(c0l6t, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 29));
    }

    public C0L6U(Activity activity, String str) {
        View viewInflate = activity.getLayoutInflater().inflate(R.layout.__res_0x7f0d12d0, (ViewGroup) null);
        this.LIZLLL = viewInflate;
        new FreeFlowCardPhoto_ViewBinding(this, viewInflate);
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            this.LIZIZ.setText(curUser.getNickname());
            FrescoHelper.LJIIJJI(curUser.getAvatarThumb(), this.LIZ);
            this.LIZJ.setText(str);
            return;
        }
        throw new IllegalArgumentException("current user is empty");
    }
}
