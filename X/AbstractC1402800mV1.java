package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.settings.StoryMomentBlurBGSwitch;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mV1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1402800mV1 extends MomentSyncPresenter {
    public SmartImageView n;

    public Uri Z() {
        return null;
    }

    public AbstractC1402800mV1() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.lg4);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        SmartImageView smartImageView;
        Uri uriZ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        if (StoryMomentBlurBGSwitch.LIZ() && (smartImageView = this.n) != null && (uriZ = Z()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uriZ);
            lightenImageRequestBuilderLIZJ.into(smartImageView);
            lightenImageRequestBuilderLIZJ.resize(80, 80);
            lightenImageRequestBuilderLIZJ.blur(new BlurOptions(25));
            lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.RGB_565);
            lightenImageRequestBuilderLIZJ.display();
        }
    }
}
