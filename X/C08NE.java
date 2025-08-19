package X;

import android.content.res.Resources;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.cache.ui.customui.CacheProgressBar;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08NE, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08NE extends RecyclerView.ViewHolder {
    public final View a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08NE(View contentView, boolean z) {
        int i;
        int i2;
        int i3;
        super(contentView);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.a = contentView;
        CacheProgressBar cacheProgressBar = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.vs_cache_progress);
        if (cacheProgressBar != null) {
            Resources resources = contentView.getContext().getResources();
            if (z) {
                i3 = R.color.__res_0x7f062373;
            } else {
                i3 = R.color.__res_0x7f06237a;
            }
            cacheProgressBar.setBarBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i3));
        }
        CacheProgressBar cacheProgressBar2 = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.vs_cache_progress);
        if (cacheProgressBar2 != null) {
            Resources resources2 = contentView.getContext().getResources();
            if (z) {
                i2 = R.color.__res_0x7f062374;
            } else {
                i2 = R.color.__res_0x7f06237b;
            }
            cacheProgressBar2.setBarStartColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, i2));
        }
        CacheProgressBar cacheProgressBar3 = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.vs_cache_progress);
        if (cacheProgressBar3 != null) {
            Resources resources3 = contentView.getContext().getResources();
            if (z) {
                i = R.color.__res_0x7f062375;
            } else {
                i = R.color.__res_0x7f06237c;
            }
            cacheProgressBar3.setBarStopColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources3, i));
        }
        CacheProgressBar cacheProgressBar4 = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.vs_cache_progress);
        if (cacheProgressBar4 != null) {
            cacheProgressBar4.setBarRadius(C1621630sBy.LIZIZ(3.0f));
        }
        ((ConstraintHelper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._44l_res_0x7f0ac97c)).setReferencedIds(new int[]{R.id.vs_cache_progress, R.id.vs_cache_progress_detail, R.id.vs_cache_progress_ratio});
        ConstraintHelper constraintHelper = (ConstraintHelper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._436_res_0x7f0ac965);
        if (constraintHelper != null) {
            constraintHelper.setReferencedIds(new int[]{R.id.vs_cache_size, R.id.vs_history, R.id.vs_history_phone});
        }
    }
}
