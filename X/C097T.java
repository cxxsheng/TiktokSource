package X;

import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.097T, reason: invalid class name */
/* loaded from: classes45.dex */
public class C097T extends C097U {
    @Override // X.C097U
    public void j2() {
        this.b.setImageDrawable(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C097T(View v) {
        super(v);
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final void bind(Aweme aweme) {
        long j;
        MixStatisStruct mixStatisStruct;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct2;
        Video video;
        UrlModel cover;
        if (aweme != null && (video = aweme.getVideo()) != null && (cover = video.getCover()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(cover.getUri(), cover.getUrlList()));
            lightenImageRequestBuilderLoad.with(this.b.getContext());
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.intoImageView(this.b);
            lightenImageRequestBuilderLoad.display();
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.n36);
        if (textView != null) {
            textView.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            textView.setVisibility(0);
            long j2 = 0;
            if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && (mixStatisStruct2 = mixInfo.statis) != null) {
                j = mixStatisStruct2.updatedToEpisode;
            } else {
                j = 0;
                if (aweme != null) {
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j2);
                sb.append('/');
                sb.append(j);
                textView.setText(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("合集 ");
                sb2.append(j2);
                sb2.append('/');
                sb2.append(j);
                sb2.append(" 双指左右滑动切换选集");
                textView.setContentDescription(StringBuilderCache.release(sb2));
            }
            MixStruct mixInfo2 = aweme.getMixInfo();
            if (mixInfo2 != null && (mixStatisStruct = mixInfo2.statis) != null) {
                j2 = mixStatisStruct.currentEpisode;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(j2);
            sb3.append('/');
            sb3.append(j);
            textView.setText(StringBuilderCache.release(sb3));
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("合集 ");
            sb22.append(j2);
            sb22.append('/');
            sb22.append(j);
            sb22.append(" 双指左右滑动切换选集");
            textView.setContentDescription(StringBuilderCache.release(sb22));
        }
    }
}
