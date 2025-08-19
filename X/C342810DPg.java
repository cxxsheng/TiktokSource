package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel.MatchPurchaseGroupViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342810DPg extends QFragmentPresenter {
    public MatchPurchaseGroupViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C342810DPg(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0292  */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r17) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C342810DPg.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public final BstItem LLJJL(C342820DPh c342820DPh, String str, boolean z) {
        String str2;
        String str3;
        BstItemBuilder bstItemBuilder = new BstItemBuilder(getView());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c63321.d0824_i");
        sb.append(c342820DPh.o + 1);
        bstItemBuilder.setBtm(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        if (z) {
            str2 = "livesdk_";
        } else {
            str2 = "";
        }
        sb2.append(str2);
        sb2.append(str);
        bstItemBuilder.setEvent(StringBuilderCache.release(sb2));
        bstItemBuilder.setUniqueKey(c342820DPh);
        if (z) {
            str3 = "shopping";
        } else {
            str3 = "live_shopping";
        }
        bstItemBuilder.setRuleKey(str3);
        bstItemBuilder.setReporter(new IBstReporter() { // from class: X.0DPi
            @Override // com.bytedance.android.bst.api.IBstReporter
            public final void report(String eventName, Map<Object, ? extends Object> params) {
                String string;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                C342840DPj c342840DPj = new C342840DPj(eventName);
                MatchPurchaseGroupViewModel matchPurchaseGroupViewModel = this.LIZ.a;
                if (matchPurchaseGroupViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    matchPurchaseGroupViewModel = null;
                }
                c342840DPj.d = matchPurchaseGroupViewModel.b.getCurPageCombinationId();
                for (Map.Entry<Object, ? extends Object> entry : params.entrySet()) {
                    String string2 = entry.getKey().toString();
                    Object value = entry.getValue();
                    if (value != null) {
                        string = value.toString();
                    } else {
                        string = null;
                    }
                    c342840DPj.appendParam(string2, string);
                }
                c342840DPj.post(null, null);
            }
        });
        return bstItemBuilder.build();
    }
}
