package X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427870GjO implements InterfaceC750720TQd {
    public final /* synthetic */ EditAwemePublishFragment LIZ;

    public C427870GjO(EditAwemePublishFragment editAwemePublishFragment) {
        this.LIZ = editAwemePublishFragment;
    }

    @Override // X.InterfaceC750720TQd
    public final void onGetVideoCoverFailed(int i) {
        CreativeStyleToastFactory.LIZLLL(this.LIZ.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f116632), CreativeStyleToastFactory.ToastScene.PUBLISH);
    }

    @Override // X.InterfaceC750720TQd
    public final void LIZIZ(C427880GjP coverResult) {
        Intrinsics.checkNotNullParameter(coverResult, "coverResult");
        SimpleDraweeView simpleDraweeView = null;
        if (!TextUtils.isEmpty(coverResult.LIZ)) {
            VideoPublishEditModel videoPublishEditModel = this.LIZ.d;
            if (videoPublishEditModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel = null;
            }
            videoPublishEditModel.setVideoCoverPath(coverResult.LIZ);
            SimpleDraweeView simpleDraweeView2 = this.LIZ.h;
            if (simpleDraweeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
            } else {
                simpleDraweeView = simpleDraweeView2;
            }
            AVFrescoHelper.bindImage(simpleDraweeView, Uri.fromFile(new File(coverResult.LIZ)).toString());
            return;
        }
        SimpleDraweeView simpleDraweeView3 = this.LIZ.h;
        if (simpleDraweeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
        } else {
            simpleDraweeView = simpleDraweeView3;
        }
        simpleDraweeView.setImageBitmap(coverResult.LIZIZ);
    }
}
