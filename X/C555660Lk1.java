package X;

import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailCoverScaleUpConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lk1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555660Lk1 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.base.model.UrlModel LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r2) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C551540LdN.LIZ(r2)
            if (r0 == 0) goto L11
            boolean r1 = X.C1671410tUG.LIZLLL(r0)
            r0 = 1
            if (r1 != r0) goto L11
        Ld:
            r1 = 0
            if (r0 == 0) goto L13
            return r1
        L11:
            r0 = 0
            goto Ld
        L13:
            com.ss.android.ugc.aweme.feed.model.Video r0 = X.C551540LdN.LIZIZ(r2)
            if (r0 == 0) goto L1d
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r0.getOriginCover()
        L1d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C555660Lk1.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):com.ss.android.ugc.aweme.base.model.UrlModel");
    }

    public static void LIZIZ(SmartRoute router, DetailCoverScaleUpConfig config) {
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(router, "router");
        Intrinsics.checkNotNullParameter(config, "config");
        View view = config.LIZ;
        if (view != null) {
            int width = view.getWidth();
            int height = config.LIZ.getHeight();
            Aweme aweme = config.LJFF;
            if (aweme != null) {
                C0M2K.LIZJ(router, "fake_cover_aweme", aweme);
            }
            router.withParam("cover_model_url", (Serializable) config.LIZIZ);
            router.withParam("cover_model_url_width", config.LIZJ);
            router.withParam("cover_model_url_height", config.LIZLLL);
            router.withParam("cover_aid", config.LJ);
            router.withParam("scale_transition", true);
            router.withParam("fake_cover_transition", true);
            router.withParam("pre_handle_space", config.LJII);
            router.withParam("fake_cover_place_holder", config.LJIIIIZZ);
            router.withBundleAnimation(ActivityOptionsCompat.LIZJ(config.LIZ, 0, 0, width, height).toBundle());
            if (config.LJI && (urlModel = config.LIZIZ) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                lightenImageRequestBuilderLoad.callerId("enter_detail_feed_scale_up_anim");
                lightenImageRequestBuilderLoad.loadBitmap();
            }
        }
    }
}
