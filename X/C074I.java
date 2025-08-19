package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livesdk.chatroom.vs_inject_api.model.share.VsLiveShareType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.074I, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C074I implements C070E, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C070E
    public final View getQuickShotWatermark(Context context, String str) {
        return ((IHostShare) ServiceManager.LJIIJ(IHostShare.class)).getQuickShotWatermark(context, str);
    }

    @Override // X.C070E
    public final void LIZ(C1484170ocG liveShareParams, String sourcePage, VsLiveShareType shareType, AnonymousClass0708 anonymousClass0708) {
        LiveShareType liveShareType;
        Intrinsics.checkNotNullParameter(liveShareParams, "liveShareParams");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
        C1873907Fm c1873907Fm = new C1873907Fm(null);
        c1873907Fm.LIZLLL = liveShareParams.LIZLLL;
        c1873907Fm.LIZIZ = liveShareParams.LIZIZ;
        c1873907Fm.LJIIJ = liveShareParams.LJIIJ;
        C1484160ocF c1484160ocFLIZ = c1873907Fm.LIZ();
        switch (C074J.LIZ[shareType.ordinal()]) {
            case 1:
                liveShareType = LiveShareType.SHARE_IM;
                break;
            case 2:
                liveShareType = LiveShareType.SHARE_THIRD;
                break;
            case 3:
                liveShareType = LiveShareType.SHARE_DIALOG;
                break;
            case 4:
                liveShareType = LiveShareType.SHARE_ACTIVITY;
                break;
            case 5:
                liveShareType = LiveShareType.SHARE_VIDEO2FANSGROUP;
                break;
            case 6:
                liveShareType = LiveShareType.SHARE_TEXT2FANSGROUP;
                break;
            case 7:
                liveShareType = LiveShareType.REPORT_DIALOG;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        iLiveShareService.share(c1484160ocFLIZ, sourcePage, liveShareType, anonymousClass0708);
    }
}
