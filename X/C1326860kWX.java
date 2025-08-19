package X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kWX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326860kWX extends AbstractC1326900kWb {
    public static final /* synthetic */ int o = 0;
    public final SmartImageView i;
    public final FrameLayout j;
    public final View k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final C1326720kWJ f3184m;
    public final C868860Xw1 n;

    @Override // X.AbstractC1326900kWb
    public final void onDestroy() {
        this.f3184m.LIZIZ();
    }

    @Override // X.AbstractC1326900kWb
    public final void pausePlay() {
        this.f3184m.LIZJ();
        this.i.setVisibility(0);
    }

    @Override // X.AbstractC1326900kWb
    public final void LIZLLL() {
        Aweme aweme = this.c;
        if (aweme != null) {
            Video video = aweme.getVideo();
            if (video != null) {
                video.setSourceId(aweme.getAid());
            }
            C1326720kWJ.LIZ(this.f3184m, aweme);
        }
    }

    @Override // X.AbstractC1326900kWb
    public final void onViewAttachedToWindow() {
        this.i.setVisibility(0);
        C1326720kWJ c1326720kWJ = this.f3184m;
        C868860Xw1 c868860Xw1 = this.n;
        if (c868860Xw1 == null) {
            c1326720kWJ.getClass();
        } else {
            if (c1326720kWJ.a.contains(c868860Xw1)) {
                return;
            }
            c1326720kWJ.a.add(c868860Xw1);
        }
    }

    @Override // X.AbstractC1326900kWb
    public final void onViewDetachedFromWindow() {
        C1326720kWJ c1326720kWJ = this.f3184m;
        C868860Xw1 c868860Xw1 = this.n;
        if (c868860Xw1 == null) {
            c1326720kWJ.getClass();
        } else {
            if (!c1326720kWJ.a.contains(c868860Xw1)) {
                return;
            }
            c1326720kWJ.a.remove(c868860Xw1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0Xw1] */
    public C1326860kWX(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4he_res_0x7f0ac5d5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.j = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ks_res_0x7f0ab9be);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        C1326720kWJ c1326720kWJ = new C1326720kWJ(frameLayout, new FeedParam());
        c1326720kWJ.c = true;
        this.f3184m = c1326720kWJ;
        this.n = new AbstractC868840Xvz() { // from class: X.0Xw1
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                this.a.i.setVisibility(8);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                this.a.i.setVisibility(8);
            }
        };
    }

    @Override // X.AbstractC1326900kWb
    public final void h2(Aweme aweme, List<? extends Aweme> awemeList, C1326920kWd mViewParam, String taskId, int i) {
        UrlModel cover;
        long diggCount;
        AwemeStatistics statistics;
        Video video;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(mViewParam, "mViewParam");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        super.h2(aweme, awemeList, mViewParam, taskId, i);
        if (aweme != null && (video = aweme.getVideo()) != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
        lightenImageRequestBuilderLoad.callerId("HotSpotHorizontalItemViewHolder");
        lightenImageRequestBuilderLoad.into(this.i);
        lightenImageRequestBuilderLoad.display();
        TextView textView = this.l;
        Aweme aweme2 = this.c;
        if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        textView.setText(C1HGI.LIZIZ(diggCount));
    }
}
