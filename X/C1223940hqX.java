package X;

import Y.AContinuationS674S0100000_26;
import android.content.Intent;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateApi;
import com.ss.android.ugc.aweme.discover.commodity.mob.PhotoSearchPageMobEvent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView;
import com.ss.android.ugc.aweme.qrcode.view.ScanSurfaceView;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223940hqX extends ViewModel {
    public final QLiveData<C1224170hqu> a = new QLiveData<>();
    public final QLiveData<C681250Qh6> b = new QLiveData<>();
    public final QLiveData<C1224150hqs> c = new QLiveData<>();
    public final MutableLiveData<Intent> d = new MutableLiveData<>();

    public final void Zk1() {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().getAlbumPhotoMedia(1, 0, new ALambdaS963S0100000_26(this, 4));
    }

    public static void Yk1(AbstractScanFragment fragment) {
        ScanSurfaceView scanSurfaceViewRJ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        IScanFragmentView parentScanView = fragment.getParentScanView();
        if (parentScanView != null && (scanSurfaceViewRJ = parentScanView.rJ()) != null) {
            scanSurfaceViewRJ.closeCamera();
        }
    }

    public static void al1(String str, boolean z, boolean z2) {
        String str2;
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        if (!z2) {
            str3 = "0";
        }
        PhotoSearchPageMobEvent.LIZIZ(str, str2, str3);
    }

    public final void bl1(String str, String str2, String str3, String str4, String str5) {
        Lazy<IRetrofit> lazy = SearchCommodityAggregateApi.LIZ;
        SearchCommodityAggregateApi.LIZIZ.photoSearchScanPendantTask(str, str2, str, str3, str4, str5).continueWithTask(new AContinuationS674S0100000_26(this, 3), Task.BACKGROUND_EXECUTOR);
    }
}
