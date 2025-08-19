package X;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MT1, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MT1 extends C1702090uHk {
    public static ViewOnAttachStateChangeListenerC579670Mhe LJI(C0MT1 c0mt1, View itemView) {
        LinearLayout linearLayout;
        ImageView imageView;
        DmtTextView dmtTextView;
        CircleProgressView circleProgressView;
        c0mt1.getClass();
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4r3_res_0x7f0ac77f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewStub) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = ((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).inflate();
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.prd);
        } else {
            linearLayout = null;
        }
        c0mt1.LIZJ = linearLayout;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.y05);
        } else {
            imageView = null;
        }
        c0mt1.LIZIZ = imageView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.y1k);
        } else {
            dmtTextView = null;
        }
        c0mt1.LIZLLL = dmtTextView;
        LinearLayout linearLayout2 = c0mt1.LIZJ;
        if (linearLayout2 != null) {
            circleProgressView = (CircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.nh__res_0x7f0a5ac6);
        } else {
            circleProgressView = null;
        }
        return new ViewOnAttachStateChangeListenerC579670Mhe(null, c0mt1.LIZIZ, c0mt1.LIZLLL, circleProgressView);
    }

    public final void LJFF(Message currentMessage, Context context) {
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Intrinsics.checkNotNullParameter(context, "context");
        if (currentMessage.getMsgStatus() == 3) {
            ImageView imageView = this.LIZIZ;
            boolean z = false;
            if (imageView != null && this.LIZLLL != null) {
                imageView.setImageResource(R.drawable.im_ic_warning);
                imageView.setTag(50331648, 6);
                imageView.setTag(67108864, currentMessage);
                imageView.setVisibility(0);
                imageView.setContentDescription(imageView.getResources().getString(R.string.__res_0x7f1112e0));
                DmtTextView dmtTextView = this.LIZLLL;
                if (dmtTextView != null) {
                    dmtTextView.setVisibility(0);
                    dmtTextView.setText(dmtTextView.getResources().getString(R.string.__res_0x7f1112e0));
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StorySendStatusManager send fail ,viewstub:");
            if (this.LIZJ == null) {
                z = true;
            }
            sb.append(z);
            IMLog.e("StorySendStatusManager", StringBuilderCache.release(sb));
            return;
        }
        ImageView imageView2 = this.LIZIZ;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        DmtTextView dmtTextView2 = this.LIZLLL;
        if (dmtTextView2 == null) {
            return;
        }
        dmtTextView2.setVisibility(8);
    }
}
