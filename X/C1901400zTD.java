package X;

import android.graphics.Bitmap;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.social.relation.Story24BlurStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zTD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901400zTD implements ByteXGenericLifecycleObserver {
    public final float a;
    public final LifecycleOwner b;

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public C1901400zTD(float f, LifecycleOwner lifecycleOwner) {
        this.a = f;
        this.b = lifecycleOwner;
    }

    public final void LIZ(SmartImageView smartImageView, C1901410zTE data) {
        UrlModel cover;
        Intrinsics.checkNotNullParameter(data, "data");
        if (smartImageView == null) {
            return;
        }
        Aweme aweme = data.LIZ;
        if (aweme != null) {
            Video video = aweme.getVideo();
            if (video != null && (cover = video.getCover()) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
                lightenImageRequestBuilderLoad.callerId("relation_post_aweme_holder");
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f0852aa);
                lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f0852aa;
                lightenImageRequestBuilderLoad.transform(new C0L0Q(cover.getUri(), this.a, "RelationPostAwemeLayout"));
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.display();
                return;
            }
        } else {
            Story24BlurStruct story24BlurStruct = data.LIZIZ;
            if (story24BlurStruct != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(story24BlurStruct.getBlurCover()));
                lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad2.LJIJI = R.drawable.__res_0x7f0852aa;
                lightenImageRequestBuilderLoad2.placeholder(R.drawable.__res_0x7f0852aa);
                lightenImageRequestBuilderLoad2.intoImageView(smartImageView);
                lightenImageRequestBuilderLoad2.display();
                return;
            }
        }
        smartImageView.setActualImageResource(R.drawable.__res_0x7f0852aa);
    }
}
