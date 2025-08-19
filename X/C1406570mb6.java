package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedConstraintLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mb6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406570mb6 extends AbstractC1078480e3v {
    public MomentRoundedConstraintLayout n;

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (MomentRoundedConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.rh1);
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        User author;
        UrlModel avatarThumb;
        List<String> urlList;
        String str;
        super.T(c1078470e3u);
        Aweme aweme = this.j;
        if (aweme != null && (author = aweme.getAuthor()) != null && (avatarThumb = author.getAvatarThumb()) != null && (urlList = avatarThumb.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.with(getQContext().context());
            lightenImageRequestBuilderLoad.blur(new BlurOptions(25));
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0mb7
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    Resources resources;
                    C1406570mb6 c1406570mb6 = this.a;
                    if (bitmap == null) {
                        c1406570mb6.getClass();
                        return;
                    }
                    MomentRoundedConstraintLayout momentRoundedConstraintLayout = c1406570mb6.n;
                    if (momentRoundedConstraintLayout == null) {
                        return;
                    }
                    Context context = c1406570mb6.d;
                    if (context != null) {
                        resources = context.getResources();
                    } else {
                        resources = null;
                    }
                    momentRoundedConstraintLayout.setBackground(new BitmapDrawable(resources, bitmap));
                }
            });
        }
    }
}
