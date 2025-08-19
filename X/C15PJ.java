package X;

import Y.AObjectS179S0100000_42;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductSkuStruct;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15PJ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15PJ extends QFragmentPresenter {
    public C20560215Qn a;
    public TextView b;
    public TextView c;
    public Map<String, String> d;
    public List<PromotionProductSkuStruct> e;

    public final void LLJJL() {
        String string;
        TextView textView = this.c;
        if (textView != null) {
            StringBuilder sb = new StringBuilder();
            if (!this.e.isEmpty()) {
                if (this.e.size() == this.d.size()) {
                    sb.append(ResourceHelper.Companion.getString(getQContext().context(), R.string.__res_0x7f1118e3, new Object[0]));
                    List<PromotionProductSkuStruct> list = this.e;
                    if (list != null) {
                        for (PromotionProductSkuStruct promotionProductSkuStruct : list) {
                            if (this.d.containsKey(promotionProductSkuStruct.getSpecKey())) {
                                sb.append(this.d.get(promotionProductSkuStruct.getSpecKey()));
                                sb.append("、");
                            }
                        }
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                } else {
                    for (PromotionProductSkuStruct promotionProductSkuStruct2 : this.e) {
                        if (this.d.containsKey(promotionProductSkuStruct2.getSpecKey())) {
                            sb.append(ResourceHelper.Companion.getString(getQContext().context(), R.string.__res_0x7f1118e3, new Object[0]));
                            sb.append(this.d.get(promotionProductSkuStruct2.getSpecKey()));
                            sb.append(";");
                        } else {
                            sb.append(ResourceHelper.Companion.getString(getQContext().context(), R.string.__res_0x7f1118e9, new Object[0]));
                            sb.append(promotionProductSkuStruct2.getSpecKey());
                            sb.append("；");
                        }
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
            } else {
                string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            textView.setText(string);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15PJ(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = new LinkedHashMap();
        this.e = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        TextView textView;
        this.a = (C20560215Qn) getQContext().vmOfFragment(C20560215Qn.class);
        View view = getQuery().find(R.id.qm__res_0x7f0a6e6c).view();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) view;
        this.b = textView2;
        if (textView2 != null) {
            textView2.setMaxWidth(ScreenUtils.getScreenWidth(getQContext().context()) - C357840Dtj.LIZIZ(68));
        }
        View view2 = getQuery().find(R.id.yic).view();
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.TextView");
        this.c = (TextView) view2;
        C20560215Qn c20560215Qn = this.a;
        C20560215Qn c20560215Qn2 = null;
        if (c20560215Qn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn = null;
        }
        List<PromotionProductSkuStruct> value = c20560215Qn.b.getValue();
        if (value != null) {
            this.e = value;
        }
        C20560215Qn c20560215Qn3 = this.a;
        if (c20560215Qn3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn3 = null;
        }
        Map<String, String> value2 = c20560215Qn3.c.getValue();
        if (value2 != null) {
            this.d = value2;
        }
        C20560215Qn c20560215Qn4 = this.a;
        if (c20560215Qn4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn4 = null;
        }
        String value3 = c20560215Qn4.e.getValue();
        if (value3 != null && (textView = this.b) != null) {
            textView.setText(value3);
        }
        C20560215Qn c20560215Qn5 = this.a;
        if (c20560215Qn5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn5 = null;
        }
        c20560215Qn5.b.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS179S0100000_42(this, 157));
        C20560215Qn c20560215Qn6 = this.a;
        if (c20560215Qn6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c20560215Qn2 = c20560215Qn6;
        }
        c20560215Qn2.d.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS179S0100000_42(this, 158));
        LLJJL();
    }
}
