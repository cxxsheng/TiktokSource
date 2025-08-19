package X;

import android.app.Activity;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20682915po implements InterfaceC1087550eIY {
    public final /* synthetic */ C20682815pn LIZ;

    @Override // X.InterfaceC1087550eIY
    public final void LIZJ(boolean z) {
    }

    public C20682915po(C20682815pn c20682815pn) {
        this.LIZ = c20682815pn;
    }

    @Override // X.InterfaceC1087550eIY
    @Deprecated(message = "建议使用 onShareSuccessWithUser")
    public final void LIZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // X.InterfaceC1087550eIY
    public final boolean onPreShare(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return true;
    }

    @Override // X.InterfaceC1087550eIY
    public final void onShareCancel(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CoinShareManagerServiceImpl.LJJIJLIJ().LJIIIZ();
    }

    @Override // X.InterfaceC1087550eIY
    public final void onShareFailed(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CoinShareManagerServiceImpl.LJJIJLIJ().LJIIL();
    }

    @Override // X.InterfaceC1087550eIY
    public final void LIZIZ(SharePackage sharePackage, List<? extends Object> list) {
        C1087630eIg.LIZJ(this, sharePackage, list);
    }

    @Override // X.InterfaceC1087550eIY
    public final void onChannelShare(String str, SharePackage sharePackage) {
        C1087630eIg.LIZ(str, sharePackage);
    }

    @Override // X.InterfaceC1087550eIY
    public final void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
        C1087630eIg.LIZIZ(sharePackage, function1);
    }

    @Override // X.InterfaceC1087550eIY
    public final void onShareSuccessWithUser(SharePackage sharePackage, List<? extends Object> contractList) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        C1087630eIg.LIZLLL(this, sharePackage, contractList);
        if (Intrinsics.areEqual(this.LIZ.LJI, "general_search") || Intrinsics.areEqual(this.LIZ.LJI, "trending_detail_page")) {
            Activity activity = this.LIZ.LIZ;
            DuxToast.showText(activity, activity.getString(R.string.__res_0x7f114964));
        }
    }
}
