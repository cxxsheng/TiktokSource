package X;

import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10Gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19260510Gq extends BaseAdapter<Aweme> {
    public final Lazy A;
    public final Context x;
    public final InterfaceC1477705jg y;
    public final Lazy z;

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        DmtStatusView dmtStatusView = new DmtStatusView(viewGroup.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new RecyclerView.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1));
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(viewGroup.getContext()));
        return new C1334180kiL(this, dmtStatusView, new TextView(viewGroup.getContext()));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d3316, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C19260610Gr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public C19260510Gq(Context context, C10GQ onAwemeClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onAwemeClickListener, "onAwemeClickListener");
        this.x = context;
        this.y = onAwemeClickListener;
        this.z = FavoritesExternalKt.LIZLLL(new ALambdaS869S0100000_38(this, BuildConfig.VERSION_CODE));
        this.A = FavoritesExternalKt.LIZLLL(AFLambdaS321S0000000_23.get$arr$(483));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Aweme aweme;
        long diggCount;
        UrlModel cover;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C19260610Gr) && (aweme = (Aweme) this.mItems.get(i)) != null) {
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS4S0300000_2(itemView, this, aweme, 70));
            if (Intrinsics.areEqual(aweme.getAid(), "folder_fake_item_aid")) {
                C19260610Gr c19260610Gr = (C19260610Gr) holder;
                SmartImageView smartImageView = c19260610Gr.a;
                if (smartImageView != null) {
                    smartImageView.setImageURI("");
                }
                SmartImageView smartImageView2 = c19260610Gr.a;
                if (smartImageView2 != null) {
                    smartImageView2.setPlaceholderImage((Drawable) this.A.getValue());
                }
                ImageView imageView = c19260610Gr.d;
                if (imageView != null) {
                    imageView.setImageDrawable(DrawableDslKt.tintDrawable(UtilityKotlinExtentionsKt.LIZLLL(R.color.__res_0x7f060187), ContextCompat.getDrawable(this.x, R.drawable.__res_0x7f082e49)));
                }
                TextView textView = c19260610Gr.e;
                if (textView != null) {
                    textView.setText("添加视频");
                }
                C19260710Gs.LIZIZ(c19260610Gr.d, c19260610Gr.e);
                C19260710Gs.LIZ(c19260610Gr.c, c19260610Gr.b);
                return;
            }
            C19260610Gr c19260610Gr2 = (C19260610Gr) holder;
            SmartImageView smartImageView3 = c19260610Gr2.a;
            if (smartImageView3 != null) {
                smartImageView3.setCircleOptions((CircleOptions) this.z.getValue());
            }
            SmartImageView smartImageView4 = c19260610Gr2.a;
            if (smartImageView4 != null) {
                Video video = aweme.getVideo();
                if (video != null) {
                    cover = video.getCover();
                } else {
                    cover = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
                lightenImageRequestBuilderLoad.into(smartImageView4);
                lightenImageRequestBuilderLoad.display();
            }
            if (aweme.getStatistics() == null) {
                diggCount = 0;
            } else {
                AwemeStatistics statistics = aweme.getStatistics();
                Intrinsics.checkNotNull(statistics);
                diggCount = statistics.getDiggCount();
            }
            String strLIZ = C1HGI.LIZ(diggCount);
            TextView textView2 = c19260610Gr2.b;
            if (textView2 != null) {
                textView2.setText(strLIZ);
            }
            C19260710Gs.LIZ(c19260610Gr2.d, c19260610Gr2.e);
            C19260710Gs.LIZIZ(c19260610Gr2.c, c19260610Gr2.b);
        }
    }
}
