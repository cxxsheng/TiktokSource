package X;

import Y.AObjectS162S0100000_24;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchActivity;
import com.ss.android.ugc.aweme.search.visualsearch.adapter.VisualSearchHistoryCardNormalViewHolder;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.ui.SearchGridView;
import com.ss.android.ugc.aweme.search.visualsearch.vm.HistoryState;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchHistoryViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ctW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033590ctW extends RecyclerView.Adapter<AbstractC1033600ctX> {
    public final RecyclerView a;
    public final List<List<ScanHistory>> b;
    public VisualSearchHistoryViewModel c;
    public Context d;
    public String e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.b.get(i).size() == 0) {
            return 0;
        }
        return 1;
    }

    public C1033590ctW(RecyclerView recyclerView, List<List<ScanHistory>> data) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = recyclerView;
        this.b = data;
        ((ArrayList) data).add(new ArrayList());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        this.d = context;
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d30cb, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new VisualSearchHistoryCardNormalViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d30cc, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new AbstractC1033600ctX(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0ctY
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "view");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MutableLiveData<C0UYS> mutableLiveData;
        AbstractC1033600ctX holder = (AbstractC1033600ctX) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof VisualSearchHistoryCardNormalViewHolder) {
            VisualSearchHistoryCardNormalViewHolder visualSearchHistoryCardNormalViewHolder = (VisualSearchHistoryCardNormalViewHolder) holder;
            final List<ScanHistory> data = this.b.get(i);
            visualSearchHistoryCardNormalViewHolder.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            visualSearchHistoryCardNormalViewHolder.b = data;
            ScanHistory scanHistory = (ScanHistory) CollectionsKt___CollectionsKt.firstOrNull((List) data);
            if (scanHistory != null) {
                ((TextView) visualSearchHistoryCardNormalViewHolder.c.getValue()).setText(C437340Gyf.LIZ(Long.valueOf(scanHistory.getTimestamp())));
            }
            GridView gridView = (GridView) visualSearchHistoryCardNormalViewHolder.d.getValue();
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) data);
            SearchGridView searchGridView = (SearchGridView) visualSearchHistoryCardNormalViewHolder.d.getValue();
            Intrinsics.checkNotNullExpressionValue(searchGridView, "<get-contentContainer>(...)");
            gridView.setAdapter((ListAdapter) new C1033580ctV(mutableList, searchGridView));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener((AdapterView) visualSearchHistoryCardNormalViewHolder.d.getValue(), new C823730WCy(new AdapterView.OnItemClickListener() { // from class: X.0gy7
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                    FragmentActivity fragmentActivity;
                    HistoryState value;
                    VisualSearchActivity visualSearchActivity;
                    NextLiveData<VisualSearchParams> nextLiveDataAl1;
                    VisualSearchParams value2;
                    NextLiveData<HistoryState> nextLiveDataZk1;
                    Context context = view.getContext();
                    VisualSearchParams visualSearchParamsCopy = null;
                    if (context instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) context;
                    } else {
                        fragmentActivity = null;
                    }
                    VisualSearchHistoryViewModel visualSearchHistoryViewModelLIZ = C1035560cwh.LIZ(fragmentActivity);
                    if (visualSearchHistoryViewModelLIZ != null && (nextLiveDataZk1 = visualSearchHistoryViewModelLIZ.Zk1()) != null) {
                        value = nextLiveDataZk1.getValue();
                    } else {
                        value = null;
                    }
                    if (value == HistoryState.DELETE) {
                        return;
                    }
                    Activity topActivity = ActivityStack.getTopActivity();
                    if ((topActivity instanceof VisualSearchActivity) && (visualSearchActivity = (VisualSearchActivity) topActivity) != null) {
                        ScanHistory scanHistory2 = data.get(i2);
                        Intrinsics.checkNotNullParameter(scanHistory2, "scanHistory");
                        visualSearchActivity.d = true;
                        VisualSearchViewModel visualSearchViewModel = visualSearchActivity.a;
                        if (visualSearchViewModel != null && (nextLiveDataAl1 = visualSearchViewModel.al1()) != null && (value2 = nextLiveDataAl1.getValue()) != null) {
                            visualSearchParamsCopy = value2.copy(value2.enterFrom, value2.enterFromSecond, value2.enterFromThird, "history_pic", value2.qrcodeEnterMethod, value2.groupId, value2.authorId, "result", value2.supportPublish, value2.pageRatio, scanHistory2, value2.tosUri, 1, 1, value2.isPhotoShoot, value2.searchVTag, value2.openSearchPage, value2.itemPlayTime, Long.valueOf(System.currentTimeMillis()), value2.picId, value2.picGuideId, value2.federationInfo, value2.noPageRatio2, value2.guideType, value2.logMap, value2.logExtra, value2.scanType, value2.scanBalanceStatus, value2.mmobjectTag, value2.multiQueryWord, value2.multiQueryOriginalUrl, value2.multiQueryThumbnailUrl, value2.scanTabName, value2.entranceTagName, value2.pauseTagName, value2.srcImageUri, value2.isPicInflow, value2.secondJumpSchema, value2.searchIdForSync, value2.outerBtm, value2.isSuggestMode, value2.vSearchWordsExtra, value2.searchKeyword);
                        }
                        visualSearchActivity.c = visualSearchParamsCopy;
                        visualSearchActivity.d4(visualSearchParamsCopy);
                        Fragment fragmentFindFragmentByTag = visualSearchActivity.getSupportFragmentManager().findFragmentByTag("visual_search_history_fragment_tag");
                        if (fragmentFindFragmentByTag != null) {
                            if (!AvOutsideServiceImpl.LIZ().abTestService().abScanQuestionEnable()) {
                                fragmentFindFragmentByTag.setUserVisibleHint(false);
                                FragmentTransaction fragmentTransactionBeginTransaction = visualSearchActivity.getSupportFragmentManager().beginTransaction();
                                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                            }
                            visualSearchActivity.Y3();
                        }
                    }
                }
            }));
            Context context = this.d;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            VisualSearchHistoryViewModel visualSearchHistoryViewModelLIZ = C1035560cwh.LIZ((FragmentActivity) context);
            this.c = visualSearchHistoryViewModelLIZ;
            if (visualSearchHistoryViewModelLIZ != null && (mutableLiveData = visualSearchHistoryViewModelLIZ.b) != null) {
                Context context2 = this.d;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                mutableLiveData.observe((ComponentActivity) context2, new AObjectS162S0100000_24(this, 129));
            }
        }
    }
}
