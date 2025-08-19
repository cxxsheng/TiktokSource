package X;

import android.content.Context;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.response.anchorv3.GroupAvatarTimeStruct;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0DT8, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DT8 {
    public static final SimpleDraweeView LIZ(Context context, GroupAvatarTimeStruct groupAvatarTimeStruct) {
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        RoundingParams roundingParamsAsCircle = RoundingParams.asCircle();
        roundingParamsAsCircle.setBorderWidth(DimensUtilKt.getDp(1));
        roundingParamsAsCircle.setBorderColor(-1);
        simpleDraweeView.getHierarchy().setRoundingParams(roundingParamsAsCircle);
        GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_CROP;
        hierarchy.setActualImageScaleType(scaleType);
        simpleDraweeView.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f0819d2, scaleType);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, new LinearLayout.LayoutParams(DimensUtilKt.getDp(24), DimensUtilKt.getDp(24)));
        String url = groupAvatarTimeStruct.getUrl();
        if (url == null || url.length() == 0) {
            url = "fail";
        }
        ECFrescoHelper.bindImage(simpleDraweeView, url);
        return simpleDraweeView;
    }
}
