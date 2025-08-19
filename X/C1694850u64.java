package X;

import android.os.Bundle;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardStorage;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardStore;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u64, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694850u64 extends AbstractC1676830td0 implements IAccountService.ILoginOrLogoutListener {
    public final InterfaceC1659530tB6 b;
    public final String c;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public String getListenerTag() {
        return "MglFeedCardComponent";
    }

    @Override // X.AbstractC1676830td0
    public void onDestroy() {
        super.onDestroy();
        MglFeedCardStore.LIZJ(null);
    }

    @Override // X.AbstractC1676830td0
    public void onStop() {
        super.onStop();
        ALog.i(this.c, "onStop");
        C2236531CYu.a.onStop();
    }

    @Override // X.AbstractC1676830td0
    public void onDestroyView() {
        super.onDestroyView();
        ALog.i(this.c, "onDestroyView");
        AccountProxyService.get().removeLoginOrLogoutListener(this);
    }

    public C1694850u64(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.b = feedContext;
        InterfaceC1659530tB6 interfaceC1659530tB6 = MglFeedCardStore.LIZ;
        MglFeedCardStore.LIZJ(this.b);
        this.c = "MglFeedCardComponent";
    }

    @Override // X.AbstractC1676830td0
    public void onRecommendRefreshResult(C1023090cca refreshInfo) {
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
        super.onRecommendRefreshResult(refreshInfo);
        ALog.i(this.c, "onRefreshResult");
        Integer num = refreshInfo.LIZIZ;
        if (num != null && num.intValue() == 1) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = MglFeedCardStore.LIZ;
            MglFeedCardStore.LJFF = 1;
            C2236531CYu.a.onFeedRefreshed(refreshInfo.LIZ);
        } else {
            InterfaceC1659530tB6 interfaceC1659530tB62 = MglFeedCardStore.LIZ;
            MglFeedCardStore.LJFF++;
            C2236531CYu.a.onFeedLoadMore(refreshInfo.LIZ);
        }
    }

    @Override // X.AbstractC1676830td0
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ALog.i(this.c, "onViewCreated");
        AccountProxyService.get().addLoginOrLogoutListener(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public void onAccountResult(int i, boolean z, int i2, User user) {
        ALog.i(this.c, "onAccountResult");
        if (!z) {
            ALog.i(this.c, "onAccount result error!!!");
            return;
        }
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account type: ");
        sb.append(i);
        ALog.i(str, StringBuilderCache.release(sb));
        if (i != 2 && i != 3) {
            return;
        }
        MglFeedCardStorage.LIZ.clear();
    }
}
