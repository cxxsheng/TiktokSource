package X;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0lW3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365000lW3 {
    public static void LIZIZ(Aweme aweme) {
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        String aid = "";
        if (aweme == null || aweme.getAnchor() == null) {
            uid = "";
        } else {
            uid = aweme.getAuthor().getUid();
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("enter_method", "slide_left");
        if (aweme != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail_backup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.detail.ui.DetailPageFragmentHelper", "com.ss.android.ugc.aweme.detail.ui.DetailPageFragmentHelper", "trackEnterPersonalDetailBackup", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
    }

    public static void LIZ(String str, C21626919dg c21626919dg) {
        if (TextUtils.equals("page_profile", str) && TextUtils.equals("homepage_hot", c21626919dg.getEventType())) {
            C1974307ha.LIZ(c21626919dg.getEventType(), C16EO.LIZIZ(c21626919dg.e), C16EO.LIZJ(c21626919dg.e));
        }
    }

    public static void LIZJ(ImageView imageView, Integer num) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
        imageView.setBackground(null);
        if (num == null) {
            imageView.setImageDrawable(ContextCompat.getDrawable(imageView.getContext(), R.drawable.__res_0x7f08421d));
        } else {
            imageView.setImageDrawable(ContextCompat.getDrawable(imageView.getContext(), num.intValue()));
        }
        marginLayoutParams.rightMargin = (int) UIUtils.dip2Px(imageView.getContext(), 6.5f);
        if (C1061550dcc.LIZ(imageView)) {
            if (num == null) {
                imageView.setPadding(0, 0, 0, 0);
            }
        } else {
            AhaUtil.Companion companion = AhaUtil.Companion;
            companion.getClass();
            marginLayoutParams.width = C817760Vvn.LIZJ(R.dimen.__res_0x7f070361);
            companion.getClass();
            marginLayoutParams.height = C817760Vvn.LIZJ(R.dimen.__res_0x7f070361);
        }
        if (imageView.getContext() instanceof FragmentActivity) {
            if (C1BTL.LIZIZ.enable(C0M4G.LIZ((FragmentActivity) imageView.getContext()).getEventType())) {
                marginLayoutParams.rightMargin = UnitUtils.dp2px(60.0d);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, marginLayoutParams);
    }
}
