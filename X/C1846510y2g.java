package X;

import android.view.View;
import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.share.panel.ShareEmojiPanelComponent;
import com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget;
import com.ss.android.ugc.aweme.im.sdk.share.panel.adapter.SharePanelHeadAdapter;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.sdk.widget.ImShareDialog;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImSharePanelCallback;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.ImSharePanelController;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846510y2g extends C1844530xzU {
    public final C1846530y2i LIZIZ;
    public final IImSharePanelCallback LIZJ;
    public final boolean LIZLLL;
    public SharePanelWidget LJ;

    @Override // X.C1844530xzU, X.InterfaceC1093990eSw
    public final void dismissDialog() {
        IImSharePanelCallback iImSharePanelCallback = this.LIZJ;
        if (iImSharePanelCallback != null) {
            iImSharePanelCallback.onDismiss();
        }
    }

    @Override // X.C1844530xzU, X.InterfaceC1093990eSw
    public final View LIZLLL() {
        SharePanelWidget sharePanelWidget = this.LJ;
        if (sharePanelWidget != null) {
            LinearLayout linearLayout = sharePanelWidget.q;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sendContainer");
            } else {
                return linearLayout;
            }
        }
        return null;
    }

    @Override // X.C1844530xzU, X.InterfaceC1093990eSw
    public final View LJIIIIZZ() {
        SharePanelWidget sharePanelWidget = this.LJ;
        if (sharePanelWidget != null) {
            View view = sharePanelWidget.j;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editLayout");
            } else {
                return view;
            }
        }
        return null;
    }

    @Override // X.C1844530xzU, X.InterfaceC1093990eSw
    public final boolean LIZ() {
        ShareEmojiPanelComponent shareEmojiPanelComponent;
        SharePanelWidget sharePanelWidget = this.LJ;
        if (sharePanelWidget != null && sharePanelWidget.b.LIZ() && (shareEmojiPanelComponent = sharePanelWidget.B) != null && shareEmojiPanelComponent.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.C1844530xzU, X.InterfaceC1093990eSw
    public final List<IMContact> LJFF() {
        SharePanelWidget sharePanelWidget = this.LJ;
        SharePanelViewModel sharePanelViewModel = null;
        if (sharePanelWidget == null) {
            return null;
        }
        SharePanelViewModel sharePanelViewModel2 = sharePanelWidget.f;
        if (sharePanelViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            sharePanelViewModel = sharePanelViewModel2;
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) sharePanelViewModel.LIZJ());
    }

    @Override // X.C1844530xzU, X.InterfaceC1093990eSw
    public final boolean LJI() {
        SharePanelWidget sharePanelWidget = this.LJ;
        if (sharePanelWidget == null) {
            return false;
        }
        if (!sharePanelWidget.C && !sharePanelWidget.z.isEmojiPanelShow()) {
            return false;
        }
        return true;
    }

    @Override // X.C1844530xzU, X.InterfaceC1093990eSw
    public final void dismissKeyBoard() {
        SharePanelWidget sharePanelWidget = this.LJ;
        if (sharePanelWidget != null) {
            if (sharePanelWidget.b.LIZ()) {
                ShareEmojiPanelComponent shareEmojiPanelComponent = sharePanelWidget.B;
                if (shareEmojiPanelComponent != null) {
                    shareEmojiPanelComponent.LIZJ(false);
                    return;
                }
                return;
            }
            sharePanelWidget.z.hideKeyboard(false);
        }
    }

    @Override // X.C1844530xzU, X.InterfaceC1093990eSw
    public final void LJ() {
        SharePanelWidget sharePanelWidget = this.LJ;
        if (sharePanelWidget != null) {
            SharePanelViewModel sharePanelViewModel = sharePanelWidget.f;
            SharePanelHeadAdapter sharePanelHeadAdapter = null;
            if (sharePanelViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel = null;
            }
            sharePanelViewModel.LIZJ().clear();
            sharePanelWidget.LJIJ();
            SharePanelHeadAdapter sharePanelHeadAdapter2 = sharePanelWidget.h;
            if (sharePanelHeadAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headAdapter");
            } else {
                sharePanelHeadAdapter = sharePanelHeadAdapter2;
            }
            sharePanelHeadAdapter.notifyDataSetChanged();
            sharePanelWidget.LJIILLIIL();
            sharePanelWidget.LJIJI();
            sharePanelWidget.LJIJJLI();
        }
    }

    @Override // X.C1844530xzU, X.InterfaceC1093990eSw
    public final void LIZJ(boolean z) {
        SharePanelWidget sharePanelWidget = this.LJ;
        if (sharePanelWidget != null && z) {
            if (sharePanelWidget.b.LIZ()) {
                ShareEmojiPanelComponent shareEmojiPanelComponent = sharePanelWidget.B;
                if (shareEmojiPanelComponent != null) {
                    shareEmojiPanelComponent.LIZJ(false);
                    return;
                }
                return;
            }
            sharePanelWidget.z.hideKeyboard(false);
        }
    }

    @Override // X.C1844530xzU, X.InterfaceC1089280eLL
    public final void updateShareConfig(SharePanelConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        SharePanelWidget sharePanelWidget = this.LJ;
        if (sharePanelWidget != null) {
            SharePackage sharePackage = config.getSharePackage();
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            C1846530y2i c1846530y2i = sharePanelWidget.b;
            c1846530y2i.getClass();
            c1846530y2i.LIZIZ = sharePackage;
            RemoteImageView remoteImageView = sharePanelWidget.l;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareCover");
                remoteImageView = null;
            }
            ImShareDialog.setImage(remoteImageView, sharePanelWidget.b.LIZIZ);
        }
        this.LIZJ.updateShareConfig(config);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1846510y2g(C1846530y2i payload, ImSharePanelController callback, boolean z) {
        super(payload);
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ = payload;
        this.LIZJ = callback;
        this.LIZLLL = z;
    }
}
