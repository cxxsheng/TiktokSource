package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.property.AICreationAddEnable;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS283S0300000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424240GdX extends RecyclerView.ViewHolder {
    public final InspireCategory a;
    public final C424250GdY b;
    public final Function0<AiProfileModelResponse> c;
    public final Function1<AiProfileModelResponse, Unit> d;
    public final ViewGroup e;
    public final View f;
    public final View g;
    public final SmartImageView h;
    public final boolean i;

    public final void h2(C0GRI c0gri, AiProfileModelResponse aiProfileModelResponse) {
        UrlStruct coverImpl;
        List<String> urlListImpl;
        UrlStruct coverImpl2;
        if (c0gri != null && aiProfileModelResponse.getModel() != null) {
            AiPortraitModelStruct model = aiProfileModelResponse.getModel();
            List<String> urlListImpl2 = null;
            if (model != null && (coverImpl = model.getCoverImpl()) != null && (urlListImpl = coverImpl.getUrlListImpl()) != null && !urlListImpl.isEmpty()) {
                ViewGroup viewGroup = this.e;
                viewGroup.setVisibility(0);
                AiPortraitModelStruct model2 = aiProfileModelResponse.getModel();
                if (model2 != null && (coverImpl2 = model2.getCoverImpl()) != null) {
                    urlListImpl2 = coverImpl2.getUrlListImpl();
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlListImpl2));
                lightenImageRequestBuilderLoad.with(viewGroup.getContext());
                lightenImageRequestBuilderLoad.callerId("InspireRVAdapter");
                lightenImageRequestBuilderLoad.into(this.h);
                lightenImageRequestBuilderLoad.display();
                this.g.setVisibility(0);
                C1373670lk2.LJ(this.g, 300, new ALambdaS283S0300000_9(c0gri, aiProfileModelResponse, this, 29));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C424240GdX(View itemView, InspireCategory category, C424250GdY adapterConfig, Function0<AiProfileModelResponse> dataProvider, Function1<? super AiProfileModelResponse, Unit> dataSetter) {
        boolean z;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(adapterConfig, "adapterConfig");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(dataSetter, "dataSetter");
        this.a = category;
        this.b = adapterConfig;
        this.c = dataProvider;
        this.d = dataSetter;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.adb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.oam);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n___res_0x7f0a5f7c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mj5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable() && AICreationAddEnable.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
    }
}
