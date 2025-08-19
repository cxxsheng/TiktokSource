package X;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.SpanUtil;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NiP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class ViewOnClickListenerC605620NiP extends AbstractC605140Nhd<StoreV2ProductItemVO> implements View.OnClickListener {
    public Disposable h;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC605140Nhd
    public void LLJL(StoreV2ProductItemVO storeV2ProductItemVO) {
        if (storeV2ProductItemVO != null) {
            LLJLILLLLZIIL(storeV2ProductItemVO);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC605620NiP(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final void LLJLILLLLZIIL(StoreV2ProductItemVO item) {
        String str;
        String str2;
        String str3;
        List<String> text;
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7r);
        if (textView == null) {
            return;
        }
        List[] listArr = {item.LIZLLL("ecom_shop_product_shop_sellpoint"), item.LIZIZ()};
        int i = 0;
        while (true) {
            String str4 = null;
            if (i >= 2) {
                break;
            }
            List list = listArr[i];
            if (list != null && !list.isEmpty()) {
                ECRitTag eCRitTag = (ECRitTag) CollectionsKt___CollectionsKt.firstOrNull(list);
                if (eCRitTag != null && (text = eCRitTag.getText()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) text);
                } else {
                    str = null;
                }
                if (C337620D5h.LIZJ(str)) {
                    ECRitTag eCRitTag2 = (ECRitTag) list.get(0);
                    if (eCRitTag2 != null) {
                        SpanUtil spanUtil = SpanUtil.INSTANCE;
                        Map<String, ? extends List<ECRitTag>> map = item.q;
                        List<? extends ECUrlModel> listListOf = CollectionsKt__CollectionsJVMKt.listOf(eCRitTag2.getTextIcon());
                        List<String> text2 = eCRitTag2.getText();
                        if (text2 != null) {
                            str4 = text2.get(0);
                        }
                        Disposable disposableBuildPicturesTextSpanCompact = spanUtil.buildPicturesTextSpanCompact("ecom_shop_product_shop_sellpoint", map, listListOf, str4, 3.0f, 14.0f, textView);
                        if (disposableBuildPicturesTextSpanCompact != null) {
                            this.h = disposableBuildPicturesTextSpanCompact;
                        }
                        Map<String, String> extraColors = eCRitTag2.getExtraColors();
                        if (extraColors != null && (str3 = extraColors.get("recommend_text_color")) != null) {
                            ECColorUtils.INSTANCE.getClass();
                            Integer numLIZIZ = ECColorUtils.LIZIZ(str3);
                            if (numLIZIZ != null) {
                                textView.setTextColor(numLIZIZ.intValue());
                            }
                        }
                        Map<String, String> extraParams = eCRitTag2.getExtraParams();
                        if (extraParams != null && (str2 = extraParams.get("recommend_text_font_size")) != null) {
                            textView.setTextSize(2, C337620D5h.LJIILJJIL(str2, 12));
                        }
                        textView.setVisibility(0);
                        return;
                    }
                }
            }
            i++;
        }
        textView.setVisibility(8);
    }
}
