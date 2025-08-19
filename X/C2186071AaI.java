package X;

import android.net.Uri;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.logic.model.api.response.ProfileNaviStuffDataModel;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1AaI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186071AaI extends RecyclerView.ViewHolder {
    public final SmartImageView a;
    public final View b;
    public final SmartImageView c;
    public final ImageView d;
    public final Animation e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2186071AaI(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ry__res_0x7f0a7692);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ry_);
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rzf);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m9j);
        this.e = AnimationUtils.loadAnimation(itemView.getContext(), R.anim.__res_0x7f010494);
    }

    public final void h2(boolean z) {
        if (z) {
            this.d.setVisibility(0);
            TimonTransmit.android_view_View_post(this.d, new Runnable() { // from class: X.1AaJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d.clearAnimation();
                    C2186071AaI c2186071AaI = this.a;
                    c2186071AaI.d.startAnimation(c2186071AaI.e);
                }
            });
            return;
        }
        this.d.setVisibility(4);
        ImageView imageView = this.d;
        if (imageView == null) {
            return;
        }
        TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.1AaK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.d.clearAnimation();
            }
        });
    }

    public final void i2(String currentStuffKey, String limitedIconUrl, String lockedIconUrl, ProfileNaviViewModel naviViewModel) {
        Intrinsics.checkNotNullParameter(currentStuffKey, "currentStuffKey");
        Intrinsics.checkNotNullParameter(limitedIconUrl, "limitedIconUrl");
        Intrinsics.checkNotNullParameter(lockedIconUrl, "lockedIconUrl");
        Intrinsics.checkNotNullParameter(naviViewModel, "naviViewModel");
        this.c.setTag("lock_flag");
        Collection<HashSet<ProfileNaviStuffDataModel>> collectionValues = naviViewModel.a.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            HashSet hashSet = (HashSet) it.next();
            Intrinsics.checkNotNull(hashSet);
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(currentStuffKey, ((ProfileNaviStuffDataModel) it2.next()).getName())) {
                    this.c.setTag("limited_flag");
                    lockedIconUrl = limitedIconUrl;
                }
            }
        }
        this.c.setVisibility(0);
        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(lockedIconUrl));
        lightenImageRequestBuilderLIZJ.with(this.c.getContext());
        lightenImageRequestBuilderLIZJ.into(this.c);
        lightenImageRequestBuilderLIZJ.display();
    }
}
