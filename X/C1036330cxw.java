package X;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentConfigStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cxw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036330cxw extends C1036320cxv {
    public final void LJI(SmartImageView smartImageView) {
        Integer numValueOf;
        if (this.LIZJ == null) {
            return;
        }
        Drawable drawable = null;
        if (C1041280d5v.LJFF(this.LJI)) {
            if (smartImageView != null) {
                smartImageView.setImageDrawable(ResourcesCompat.getDrawable(this.LIZJ.getResources(), R.drawable.__res_0x7f0808a5, null));
                drawable = smartImageView.getDrawable();
            }
        } else if (C1041280d5v.LJ(this.LJI)) {
            if (smartImageView != null) {
                smartImageView.setImageDrawable(ResourcesCompat.getDrawable(this.LIZJ.getResources(), R.drawable.__res_0x7f0808a6, null));
                drawable = smartImageView.getDrawable();
            }
        } else if (C1041280d5v.LIZLLL(this.LJI)) {
            if (smartImageView != null) {
                smartImageView.setImageDrawable(ResourcesCompat.getDrawable(this.LIZJ.getResources(), R.drawable.__res_0x7f0808a7, null));
                drawable = smartImageView.getDrawable();
            }
        } else if (smartImageView != null) {
            drawable = smartImageView.getDrawable();
        }
        CommentConfigStruct commentConfigStruct = this.LIZIZ;
        if (commentConfigStruct != null && (numValueOf = Integer.valueOf(commentConfigStruct.LIZ())) != null) {
            if (numValueOf.intValue() == 1) {
                C1036320cxv.LJFF(smartImageView, R.color.__res_0x7f06040b, drawable, this.LIZJ);
                return;
            } else if (numValueOf.intValue() == 3) {
                C1036320cxv.LJFF(smartImageView, R.color.__res_0x7f06040c, drawable, this.LIZJ);
                return;
            } else if (numValueOf.intValue() == 4) {
                C1036320cxv.LJFF(smartImageView, R.color.__res_0x7f060277, drawable, this.LIZJ);
                return;
            }
        }
        LIZLLL();
    }

    public final void LJII(final SmartImageView smartImageView, String str) {
        if (smartImageView == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
        lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
        lightenImageRequestBuilderLoad.resize(smartImageView.getWidth(), smartImageView.getHeight());
        lightenImageRequestBuilderLoad.LJJIZ = true;
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0cxx
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable throwable) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.LIZIZ.LJI(smartImageView);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1036330cxw(View view, CommentConfigStruct commentConfigStruct, FragmentActivity fragmentActivity, FragmentActivity activity, VideoCommentPageParam videoCommentPageParam, Aweme aweme) {
        super(view, commentConfigStruct, fragmentActivity, activity, videoCommentPageParam, aweme);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
