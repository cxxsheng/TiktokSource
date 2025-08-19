package X;

import Y.ACListenerS43S0100000_6;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMMediaEditViewModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.gesture.ScaleGestureLayout;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMMediaEditBaseHolder;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lrr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560520Lrr extends IMMediaEditBaseHolder {
    public static final /* synthetic */ int j = 0;
    public RemoteImageView i;

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMMediaEditBaseHolder, X.C574150MXa
    public final void j2() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS43S0100000_6(this, LivePhotoEditExperiments.DEFAULT));
    }

    @Override // X.C574150MXa
    public final void k2() {
        Object objH2 = h2(R.id.b3);
        Intrinsics.checkNotNullExpressionValue(objH2, "findViewById(...)");
        this.i = (RemoteImageView) objH2;
        this.e = (ScaleGestureLayout) h2(R.id.k8g);
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMMediaEditBaseHolder
    public final void l2(MediaModel mediaModel) {
        if (mediaModel == null) {
            return;
        }
        super.l2(mediaModel);
        MediaHelper.LIZ(MediaHelper.INSTANCE, mediaModel, false, false, new ALambdaS486S0200000_13(this, mediaModel, 84), 4);
        RemoteImageView remoteImageView = this.i;
        RemoteImageView remoteImageView2 = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
            remoteImageView = null;
        }
        RemoteImageView remoteImageView3 = this.i;
        if (remoteImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        } else {
            remoteImageView2 = remoteImageView3;
        }
        remoteImageView.setContentDescription(remoteImageView2.getContext().getString(R.string.__res_0x7f11442f, "图片", Integer.valueOf(getAdapterPosition() + 1), Integer.valueOf(this.a.H)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C560520Lrr(View itemView, IMMediaEditViewModel viewModel) {
        super(itemView, viewModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }
}
