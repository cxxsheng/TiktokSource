package X;

import androidx.fragment.app.FragmentManager;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0DGM, reason: invalid class name */
/* loaded from: classes53.dex */
public interface C0DGM {
    void onAppbarStateChanged(String str);

    void onBackToTopClick();

    void onSearchIdReceived(String str);

    void pageShow(FragmentManager fragmentManager);

    void setCreateSearchPanelCallBack(Function0<Unit> function0);

    void setInflowCardDetailView(BaseCardDetailView baseCardDetailView);

    void setInflowHeadImageView(ECDraweeView eCDraweeView);

    void setIsHasShowInflowSearchPage(boolean z);

    void setNestedPanelScroll(int i, boolean z);

    void setOffset(float f);

    void setSearchPanelScroll(int i, boolean z);

    void setSearchPanelView(C281040At9 c281040At9);
}
