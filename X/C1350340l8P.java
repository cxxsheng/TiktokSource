package X;

import Y.ACListenerS29S0200000_16;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.ui.DspLargeFontUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l8P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350340l8P extends BaseAdapter<MusicDiversion> {
    public final String x;
    public final Function3<String, Integer, Long, Unit> y;
    public final Function1<DialogTouchArea, Unit> z;

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof C0QTD) {
            C0QTD c0qtd = (C0QTD) viewHolder;
            String footerText = this.x;
            c0qtd.getClass();
            Intrinsics.checkNotNullParameter(footerText, "footerText");
            c0qtd.a.setText(footerText);
            c0qtd.itemView.setContentDescription(footerText);
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2418, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0QTD(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2419, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1350350l8Q(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        List<String> urlList;
        String str;
        if (viewHolder instanceof C1350350l8Q) {
            C1350350l8Q c1350350l8Q = (C1350350l8Q) viewHolder;
            List<T> list = this.mItems;
            Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
            c1350350l8Q.getClass();
            MusicDiversion musicDiversion = (MusicDiversion) list.get(i);
            ImageView imageView = c1350350l8Q.d;
            if ((!list.isEmpty()) && CollectionsKt__CollectionsKt.getLastIndex(list) == i && c1350350l8Q.f.isShowFooter()) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
            UrlModel coverMedium = musicDiversion.getCoverMedium();
            if (coverMedium != null && (urlList = coverMedium.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                c1350350l8Q.a.setImageURI(str);
            }
            String author = musicDiversion.getAuthor();
            if (author == null) {
                author = "";
            }
            c1350350l8Q.b.setText(musicDiversion.getTitle());
            c1350350l8Q.c.setText(author);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1350350l8Q.a, new ACListenerS29S0200000_16(c1350350l8Q.f, musicDiversion, 44));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1350350l8Q.e, new ACListenerS29S0200000_16(c1350350l8Q.f, musicDiversion, 45));
            c1350350l8Q.itemView.setContentDescription("更多收藏歌曲按钮");
            SmartImageView smartImageView = c1350350l8Q.a;
            if (smartImageView != null) {
                Lazy lazy = DspLargeFontUtils.LIZ;
                DspLargeFontUtils.LIZIZ(smartImageView, null);
            }
            ImageView imageView2 = c1350350l8Q.d;
            if (imageView2 != null) {
                Lazy lazy2 = DspLargeFontUtils.LIZ;
                DspLargeFontUtils.LIZIZ(imageView2, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1350340l8P(String footerText, Function3<? super String, ? super Integer, ? super Long, Unit> onItemClickListener, Function1<? super DialogTouchArea, Unit> onListTouchAreaTouchListener) {
        Intrinsics.checkNotNullParameter(footerText, "footerText");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        Intrinsics.checkNotNullParameter(onListTouchAreaTouchListener, "onListTouchAreaTouchListener");
        this.x = footerText;
        this.y = onItemClickListener;
        this.z = onListTouchAreaTouchListener;
    }
}
