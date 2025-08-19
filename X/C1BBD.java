package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.ugc.aweme.CommonReasonInfo;
import com.ss.ugc.aweme.FallCardStruct;
import com.ss.ugc.aweme.ReasonIconStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BBD, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BBD extends AbstractC2204171B8i {
    public View a;

    public boolean LIZIZ() {
        return getCardConfig().LJ.LIZ;
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) throws Throwable {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        if (LIZIZ() && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cw__res_0x7f0a1739)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getPageContext().getContext()), R.layout.__res_0x7f0d1124, viewGroup, true);
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        if (C2204521B9r.LIZLLL(this) && LIZIZ()) {
            LIZ(aweme);
            return;
        }
        View view = this.a;
        TextView textView = null;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cyt);
        }
        FallCardStruct fallCardStruct = aweme.fallCardStruct;
        if (fallCardStruct != null && (str = fallCardStruct.recommendReason) != null && str.length() != 0) {
            if (textView == null) {
                return;
            }
            textView.setText(str);
            textView.setVisibility(0);
            return;
        }
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public void LIZ(Aweme aweme) {
        TextView textView;
        AppCompatImageView appCompatImageView;
        String str;
        boolean z;
        Integer numValueOf;
        List<String> liteUrls;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        View viewFindViewById = findViewById(R.id.cx__res_0x7f0a1761);
        if (viewFindViewById == null || (textView = (TextView) findViewById(R.id.cx__res_0x7f0a1762)) == null || (appCompatImageView = (AppCompatImageView) findViewById(R.id.cx_)) == null) {
            return;
        }
        FallCardStruct fallCardStruct = aweme.fallCardStruct;
        CommonReasonInfo commonReasonInfo = null;
        if (fallCardStruct != null) {
            str = fallCardStruct.recommendReason;
        } else {
            str = null;
        }
        List<CommonReasonInfo> listLJIIIIZZ = C1BCM.LJIIIIZZ(aweme);
        if (listLJIIIIZZ != null) {
            commonReasonInfo = (CommonReasonInfo) CollectionsKt___CollectionsKt.first((List) listLJIIIIZZ);
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (commonReasonInfo == null) {
                viewFindViewById.setVisibility(8);
                return;
            }
        } else if (commonReasonInfo == null) {
            if (!Intrinsics.areEqual(str, "猜你想看") && !Intrinsics.areEqual(str, "猜你喜欢") && (numValueOf = Integer.valueOf(R.drawable.__res_0x7f081eaa)) != null) {
                viewFindViewById.setVisibility(0);
                textView.setText(str);
                appCompatImageView.setImageResource(numValueOf.intValue());
                return;
            }
            viewFindViewById.setVisibility(8);
            return;
        }
        viewFindViewById.setVisibility(0);
        textView.setText(commonReasonInfo.getReasonText());
        appCompatImageView.setImageResource(R.drawable.__res_0x7f081ea5);
        if (TiktokSkinHelper.isNightMode()) {
            ReasonIconStruct reasonIcon = commonReasonInfo.getReasonIcon();
            if (reasonIcon != null) {
                liteUrls = reasonIcon.getBlackUrls();
            } else {
                return;
            }
        } else {
            ReasonIconStruct reasonIcon2 = commonReasonInfo.getReasonIcon();
            if (reasonIcon2 != null) {
                liteUrls = reasonIcon2.getLiteUrls();
            } else {
                return;
            }
        }
        if (liteUrls != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(liteUrls));
            int width = appCompatImageView.getWidth();
            int height = appCompatImageView.getHeight();
            if (width > 0 && height > 0) {
                lightenImageRequestBuilderLoad.resize(width, height);
            }
            lightenImageRequestBuilderLoad.intoImageView(appCompatImageView);
            lightenImageRequestBuilderLoad.display();
        }
    }
}
