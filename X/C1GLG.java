package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.room.api.IMatchShareService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GLG, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GLG implements C07VH, InterfaceC1958407f1 {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1958407f1
    public final void logQuickRecordFinish() {
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            iMatchShareService.logQuickRecordFinish();
        }
    }

    @Override // X.InterfaceC1958407f1
    public final void logQuickRecordShareDialogClick() {
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            iMatchShareService.logQuickRecordShareDialogClick();
        }
    }

    @Override // X.InterfaceC1958407f1
    public final void logQuickShotShareDialogClick() {
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            iMatchShareService.logQuickShotShareDialogClick();
        }
    }

    @Override // X.InterfaceC1958407f1
    public final Boolean allowQuickRecordShare() {
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            return Boolean.valueOf(iMatchShareService.allowQuickRecordShare());
        }
        return null;
    }

    @Override // X.InterfaceC1958407f1
    public final Boolean allowQuickShotShare() {
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            return Boolean.valueOf(iMatchShareService.allowQuickShotShare());
        }
        return null;
    }

    @Override // X.InterfaceC1958407f1
    public final void logQuickRecordBtnClick(long j) {
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            iMatchShareService.logQuickRecordBtnClick(j);
        }
    }

    @Override // X.InterfaceC1958407f1
    public final void logQuickRecordBtnShow(DataCenter dataCenter) {
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            iMatchShareService.logQuickRecordBtnShow(dataCenter);
        }
    }

    @Override // X.InterfaceC1958407f1
    public final void logQuickShotBtnClick(long j) {
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            iMatchShareService.logQuickShotBtnClick(j);
        }
    }

    @Override // X.InterfaceC1958407f1
    public final void logQuickShotBtnShow(DataCenter dataCenter) {
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            iMatchShareService.logQuickShotBtnShow(dataCenter);
        }
    }

    @Override // X.InterfaceC1958407f1
    public final void logQuickShotShareDialogShow(long j) {
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            iMatchShareService.logQuickShotShareDialogShow(j);
        }
    }

    @Override // X.InterfaceC1958407f1
    public final void logQuickRecordAudioOpen(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            iMatchShareService.logQuickRecordAudioOpen(params);
        }
    }

    @Override // X.InterfaceC1958407f1
    public final void logQuickRecordTaskFinish(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            iMatchShareService.logQuickRecordTaskFinish(params);
        }
    }

    @Override // X.InterfaceC1958407f1
    public final void logQuickRecordTaskFinish201(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            iMatchShareService.logQuickRecordTaskFinish201(params);
        }
    }

    @Override // X.InterfaceC1958407f1
    public final void logQuickShotFinish(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            iMatchShareService.logQuickShotFinish(params);
        }
    }

    @Override // X.InterfaceC1958407f1
    public final void logQuickRecordShareDialogShow(long j, long j2) {
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            iMatchShareService.logQuickRecordShareDialogShow(j, j2);
        }
    }

    @Override // X.InterfaceC1958407f1
    public final HashMap<String, String> generateShareLogParams(DataCenter dataCenter, String enterFromMerge) {
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            return iMatchShareService.generateShareLogParams(dataCenter, enterFromMerge);
        }
        return null;
    }

    @Override // X.InterfaceC1958407f1
    public final void launchMatchShare(Context context, boolean z, MatchShareParam shareParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareParam, "shareParam");
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            iMatchShareService.launchMatchShare(context, true, shareParam);
        }
    }

    @Override // X.InterfaceC1958407f1
    public final void showShareDialog(FragmentActivity activity, MatchShareParam shareParam, CollectionItem collectionItem) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareParam, "shareParam");
        Intrinsics.checkNotNullParameter(collectionItem, "collectionItem");
        IMatchShareService iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class);
        if (iMatchShareService != null) {
            iMatchShareService.showShareDialog(activity, shareParam, collectionItem);
        }
    }
}
