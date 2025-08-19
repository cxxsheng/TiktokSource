package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import org.json.JSONObject;

/* renamed from: X.0gse, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1186810gse {
    String fetchLabelName();

    int getBoardExtraHeight();

    View getContainerView();

    Integer getFilterOffsetPanY(View view);

    InterfaceC1186710gsU getLayoutFormatSwitch();

    InterfaceC1188230guw getMob();

    InterfaceC1188120gul getTabFilterAbility();

    boolean hasRemoveCard();

    boolean needStickFilter(float f);

    boolean onRefreshLoading();

    void refresh(String str, SearchRequestTrigger searchRequestTrigger);

    void scrollToFilterViewHolder(float f);

    void scrollToSortsViewHolder(float f);

    void scrollWithOffset(float f);

    void search(boolean z, boolean z2, SearchResultParam searchResultParam, boolean z3);

    void searchWithCustomizeSortParam(String str, SearchResultParam searchResultParam);

    void sendGlobalEvent(String str, JSONObject jSONObject);

    void setFilterInfoToast(String str);

    void setScrollable(boolean z);
}
