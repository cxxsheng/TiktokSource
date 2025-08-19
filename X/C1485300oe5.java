package X;

import com.bytedance.android.live.profile.api.IProfileService;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oe5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485300oe5 implements C07VH, InterfaceC1485310oe6 {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1485310oe6
    public final Single<C12M5<C0AI0>> uploadAnchorStickerStatus(boolean z, boolean z2) {
        Single<C12M5<C0AI0>> singleUploadAnchorStickerStatus;
        IProfileService iProfileService = (IProfileService) ServiceManager.getService(IProfileService.class);
        if (iProfileService == null || (singleUploadAnchorStickerStatus = iProfileService.uploadAnchorStickerStatus(z, z2)) == null) {
            Single<C12M5<C0AI0>> singleNever = Single.never();
            Intrinsics.checkNotNullExpressionValue(singleNever, "never(...)");
            return singleNever;
        }
        return singleUploadAnchorStickerStatus;
    }

    @Override // X.InterfaceC1485310oe6
    public final Single<C12M5<C0AI0>> queryAnchorStickerStatus(String anchorId, String anchorSecUid, String str) {
        Single<C12M5<C0AI0>> singleQueryAnchorStickerStatus;
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(anchorSecUid, "anchorSecUid");
        IProfileService iProfileService = (IProfileService) ServiceManager.getService(IProfileService.class);
        if (iProfileService == null || (singleQueryAnchorStickerStatus = iProfileService.queryAnchorStickerStatus(anchorId, anchorSecUid, str)) == null) {
            Single<C12M5<C0AI0>> singleNever = Single.never();
            Intrinsics.checkNotNullExpressionValue(singleNever, "never(...)");
            return singleNever;
        }
        return singleQueryAnchorStickerStatus;
    }
}
