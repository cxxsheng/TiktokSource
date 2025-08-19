package com.bytedance.android.gamecp_business_impl.service.strategy.player;

import X.C20233413zV;
import X.C20233613zX;
import X.C405370FoC;
import X.InterfaceC19710211xJ;
import X.InterfaceC19717711yW;
import X.InterfaceC2264641Ddj;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class AwemeDetailDataExtension extends DetailFeedDataExtension<DetailFeedParam, C20233413zV> {
    public static final C20233613zX Companion = new Object() { // from class: X.13zX
    };
    public CompositeDisposable disposable = new CompositeDisposable();
    public boolean isLoadingMore;
    public InterfaceC2264641Ddj view;

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        return this.isLoadingMore;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        super.onDestroy();
        CompositeDisposable compositeDisposable = this.disposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.disposable = null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        boolean zHasMore;
        InterfaceC19717711yW interfaceC19717711yW;
        C20233413zV injectData = getInjectData();
        if (injectData != null && (interfaceC19717711yW = injectData.LIZIZ) != null) {
            zHasMore = interfaceC19717711yW.hasMore();
        } else {
            zHasMore = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" hasMore =  ");
        sb.append(zHasMore);
        sb.append(' ');
        GameCPLogger.LIZJ("AwemeDetailDataExtension", StringBuilderCache.release(sb));
        return zHasMore;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        List<? extends InterfaceC19710211xJ> list;
        Aweme aweme;
        ArrayList arrayList = new ArrayList();
        C20233413zV injectData = getInjectData();
        if (injectData != null && (list = injectData.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C405370FoC c405370FoC = (C405370FoC) ModelUtilsKt.LIZ(C405370FoC.class, it.next());
                if (c405370FoC != null && (aweme = c405370FoC.LIZ) != null) {
                    arrayList.add(aweme);
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        C20233413zV injectData;
        InterfaceC19717711yW interfaceC19717711yW;
        C20233413zV injectData2 = getInjectData();
        if (injectData2 == null || injectData2.LIZIZ == null || (injectData = getInjectData()) == null || (interfaceC19717711yW = injectData.LIZIZ) == null || !interfaceC19717711yW.hasMore()) {
            return;
        }
        this.isLoadingMore = true;
        InterfaceC2264641Ddj interfaceC2264641Ddj = this.view;
        if (interfaceC2264641Ddj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            interfaceC2264641Ddj = null;
        }
        interfaceC2264641Ddj.showLoadMoreLoading();
        interfaceC19717711yW.LIZLLL(10, new ALambdaS513S0200000_40(this, interfaceC19717711yW, 0));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        this.view = view;
        if (getInjectData() != null) {
            return true;
        }
        return false;
    }
}
