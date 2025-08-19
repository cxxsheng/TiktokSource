package X;

import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.05dX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1439605dX extends LiveRecyclableWidget implements InterfaceC1445070nbC {
    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d437c;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // X.InterfaceC1445070nbC
    public final void G0(String str, boolean z) {
        HSImageView hSImageView;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        if (this.context == null) {
            return;
        }
        View view = this.contentView;
        if ((view instanceof HSImageView) && (hSImageView = (HSImageView) view) != null) {
            if (z) {
                hSImageView.setImageAlpha(255);
                hSImageView.setVisibility(0);
                float screenWidth = UIUtils.getScreenWidth(this.context) / UIUtils.getScreenHeight(this.context);
                if (!TextUtils.isEmpty(str)) {
                    hSImageView.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f0860af);
                    ImageLoader.LJIIJ(hSImageView, str);
                    return;
                }
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null && currentUser.getAvatarMedium() != null) {
                    ImageLoader.LJIIIZ(hSImageView, interfaceC1485280oe3User.getCurrentUser().getAvatarMedium(), new LiveBlurProcessor(5, screenWidth, null));
                    return;
                } else {
                    hSImageView.setVisibility(0);
                    hSImageView.setImageAlpha(0);
                    return;
                }
            }
            hSImageView.setVisibility(0);
            hSImageView.setImageAlpha(0);
        }
    }
}
