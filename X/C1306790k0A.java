package X;

import Y.ACListenerS18S0200000_4;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k0A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306790k0A extends AbstractC1306760k07<Aweme> {
    public final Function2<Integer, Integer, Unit> i;
    public int j;
    public C1306220jzF k;

    public C1306790k0A() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1306790k0A(Function2<? super Integer, ? super Integer, Unit> function2) {
        this.i = function2;
        this.j = -1;
    }

    @Override // X.AbstractC1306760k07
    public final int LLLLJI(List<Aweme> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int iLLLLJI = super.LLLLJI(data);
        this.j += iLLLLJI;
        return iLLLLJI;
    }

    @Override // X.AbstractC1306760k07
    public final RecyclerView.ViewHolder LLLLLILLIL(int i, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3621, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1306800k0B c1306800k0B = new C1306800k0B(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1306800k0B.itemView, new ACListenerS18S0200000_4(c1306800k0B, this, 338));
        return c1306800k0B;
    }

    @Override // X.AbstractC1306760k07
    public final void LLLLLIL(int i, RecyclerView.ViewHolder viewHolder) {
        Aweme aweme;
        boolean z;
        Integer height;
        Integer width;
        boolean z2;
        UrlModel cover;
        int iIntValue;
        TeenAlbumStatus status;
        Integer currentEpisode;
        List<String> urlList;
        UrlModel cover2;
        UrlModel cover3;
        UrlModel cover4;
        Integer numValueOf = null;
        if (i >= 0 && i < getBasicItemCount() && (aweme = (Aweme) this.a.get(i)) != null) {
            Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.albumfeed.ui.viewholder.TeenAlbumListPortraitViewHolder");
            C1306800k0B c1306800k0B = (C1306800k0B) viewHolder;
            if (this.j == i) {
                z = true;
            } else {
                z = false;
            }
            c1306800k0B.getClass();
            Video video = aweme.getVideo();
            if (video != null && (cover4 = video.getCover()) != null) {
                height = cover4.getHeight();
            } else {
                height = null;
            }
            int iLJI = C0G0D.LJI(height);
            Video video2 = aweme.getVideo();
            if (video2 != null && (cover3 = video2.getCover()) != null) {
                width = cover3.getWidth();
            } else {
                width = null;
            }
            if (iLJI < C0G0D.LJI(width)) {
                z2 = true;
                c1306800k0B.itemView.getLayoutParams().height = UnitUtils.dp2px(110.0d);
                c1306800k0B.a.getLayoutParams().width = UnitUtils.dp2px(130.0d);
                c1306800k0B.a.getLayoutParams().height = UnitUtils.dp2px(90.0d);
                c1306800k0B.h = c1306800k0B.a.getLayoutParams().width;
                c1306800k0B.i = c1306800k0B.a.getLayoutParams().height;
            } else {
                z2 = false;
                c1306800k0B.itemView.getLayoutParams().height = UnitUtils.dp2px(140.0d);
                c1306800k0B.a.getLayoutParams().height = UnitUtils.dp2px(120.0d);
                c1306800k0B.a.getLayoutParams().width = UnitUtils.dp2px(84.0d);
                c1306800k0B.h = c1306800k0B.a.getLayoutParams().width;
                c1306800k0B.i = c1306800k0B.a.getLayoutParams().height;
            }
            ViewGroup.LayoutParams layoutParams = c1306800k0B.f.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            ViewGroup.LayoutParams layoutParams3 = c1306800k0B.g.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
            ViewGroup.LayoutParams layoutParams5 = c1306800k0B.c.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
            if (z2) {
                layoutParams2.topMargin = UnitUtils.dp2px(12.0d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1306800k0B.f, layoutParams2);
                layoutParams4.bottomMargin = UnitUtils.dp2px(12.0d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1306800k0B.g, layoutParams4);
                layoutParams6.topMargin = UnitUtils.dp2px(37.0d);
            } else {
                layoutParams2.topMargin = UnitUtils.dp2px(16.0d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1306800k0B.f, layoutParams2);
                layoutParams4.bottomMargin = UnitUtils.dp2px(16.0d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1306800k0B.g, layoutParams4);
                layoutParams6.topMargin = UnitUtils.dp2px(41.0d);
            }
            if (C1309370k4K.LJ(aweme)) {
                Video video3 = aweme.getVideo();
                if (video3 != null && (cover2 = video3.getCover()) != null) {
                    urlList = cover2.getUrlList();
                } else {
                    urlList = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
                int i2 = c1306800k0B.h;
                int i3 = c1306800k0B.i;
                lightenImageRequestBuilderLoad.LJIILIIL = i2;
                lightenImageRequestBuilderLoad.LJIILJJIL = i3;
                lightenImageRequestBuilderLoad.into(c1306800k0B.a);
                lightenImageRequestBuilderLoad.callerId("TeenAlbumListItemViewHolder");
                lightenImageRequestBuilderLoad.display();
            } else {
                SmartImageView smartImageView = c1306800k0B.a;
                Video video4 = aweme.getVideo();
                if (video4 != null) {
                    cover = video4.getCover();
                } else {
                    cover = null;
                }
                FrescoHelper.LIZLLL(smartImageView, cover, c1306800k0B.h, c1306800k0B.i, null);
            }
            TextView textView = c1306800k0B.b;
            Resources resourcesLJ = C817760Vvn.LJ();
            Object[] objArr = new Object[1];
            TeenAlbumInfo teenAlbumInfo = aweme.teenAlbumInfo;
            if (teenAlbumInfo != null && (status = teenAlbumInfo.getStatus()) != null && (currentEpisode = status.getCurrentEpisode()) != null) {
                iIntValue = currentEpisode.intValue();
            } else {
                iIntValue = 0;
            }
            objArr[0] = Integer.valueOf(iIntValue);
            UIUtils.setText(textView, resourcesLJ.getString(R.string.__res_0x7f118854, objArr));
            c1306800k0B.c.setText(aweme.getDesc());
            TextView textView2 = c1306800k0B.d;
            C1306820k0D c1306820k0D = C1306820k0D.LIZ;
            Video video5 = aweme.getVideo();
            if (video5 != null) {
                numValueOf = Integer.valueOf(video5.getDuration());
            }
            textView2.setText(c1306820k0D.LIZJ(C0G0D.LJI(numValueOf)));
            if (z) {
                c1306800k0B.itemView.setBackgroundColor(268435455);
                LottieAnimationView lottieAnimationView = c1306800k0B.e;
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setRepeatCount(-1);
                lottieAnimationView.setAnimation("teen_feed_album_panel_playing.json");
                lottieAnimationView.playAnimation();
                return;
            }
            c1306800k0B.itemView.setBackgroundColor(1447971);
            LottieAnimationView lottieAnimationView2 = c1306800k0B.e;
            lottieAnimationView2.setVisibility(8);
            lottieAnimationView2.cancelAnimation();
        }
    }
}
