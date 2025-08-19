package X;

import Y.ACListenerS3S0201000_4;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.EpisodeData;
import com.ss.android.ugc.aweme.discover.model.LongVideoTag;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hgB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217520hgB extends BaseAdapter<EpisodeData> {
    public List<EpisodeData> A;
    public boolean B;
    public final Context x;
    public final InterfaceC1217560hgF y;
    public final boolean z;

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.z) {
            return super.LLLLIL(view);
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<EpisodeData> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        super.setData(list);
        resetLoadMoreState();
    }

    public final void LLLLZIL(List<EpisodeData> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.z || value.size() < 3) {
            this.A = value;
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(value.subList(0, 2));
            this.A = arrayList;
        }
        setData(this.A);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d30a5, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1217530hgC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        String tagWord;
        String tagWord2;
        String tagBgImg;
        String tagWordColor;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1217530hgC c1217530hgC = (C1217530hgC) holder;
        EpisodeData episodeData = (EpisodeData) this.mItems.get(i);
        c1217530hgC.b.setText(episodeData.getTitle());
        TextView textView = c1217530hgC.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(episodeData.getSeq());
        sb.append(" 期");
        textView.setText(StringBuilderCache.release(sb));
        if (this.z) {
            c1217530hgC.itemView.setBackground(this.x.getResources().getDrawable(R.drawable.__res_0x7f0853dc));
            c1217530hgC.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.x.getResources(), R.color.TextReverse));
            c1217530hgC.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.x.getResources(), R.color.TextReverse3));
            c1217530hgC.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.x.getResources(), R.color.TextReverse2));
            c1217530hgC.b.setTextSize(2, 14.0f);
            c1217530hgC.b.setTypeface(Typeface.defaultFromStyle(1));
        } else {
            c1217530hgC.itemView.setBackground(this.x.getResources().getDrawable(R.drawable.__res_0x7f0853db));
            c1217530hgC.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.x.getResources(), R.color.TextPrimary));
            c1217530hgC.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.x.getResources(), R.color.__res_0x7f060198));
            c1217530hgC.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.x.getResources(), R.color.TextSecondary));
        }
        if (this.B) {
            c1217530hgC.c.setVisibility(0);
        } else {
            c1217530hgC.c.setVisibility(8);
        }
        String episodeTagIconUrl = episodeData.getEpisodeTagIconUrl();
        if (episodeTagIconUrl != null && episodeTagIconUrl.length() != 0) {
            c1217530hgC.d.setVisibility(0);
            String episodeTagIconUrl2 = episodeData.getEpisodeTagIconUrl();
            if (episodeTagIconUrl2 == null) {
                episodeTagIconUrl2 = "";
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(episodeTagIconUrl2);
            lightenImageRequestBuilderLoad.callerId("SearchSeriesEpisodeAdapter");
            lightenImageRequestBuilderLoad.into(c1217530hgC.d);
            lightenImageRequestBuilderLoad.display();
        } else {
            c1217530hgC.d.setVisibility(8);
        }
        Intrinsics.checkNotNull(episodeData);
        LongVideoTag longVideoTagLIZ = C1217540hgD.LIZ(episodeData, this.x);
        String tagWordColor2 = null;
        if (longVideoTagLIZ != null) {
            tagWord = longVideoTagLIZ.getTagWord();
        } else {
            tagWord = null;
        }
        if (!TextUtils.isEmpty(tagWord)) {
            c1217530hgC.e.setVisibility(0);
            c1217530hgC.f.setVisibility(0);
            TextView textView2 = c1217530hgC.e;
            LongVideoTag longVideoTagLIZ2 = C1217540hgD.LIZ(episodeData, this.x);
            if (longVideoTagLIZ2 != null) {
                tagWord2 = longVideoTagLIZ2.getTagWord();
            } else {
                tagWord2 = null;
            }
            textView2.setText(tagWord2);
            RemoteImageView remoteImageView = c1217530hgC.f;
            LongVideoTag longVideoTagLIZ3 = C1217540hgD.LIZ(episodeData, this.x);
            if (longVideoTagLIZ3 != null) {
                tagBgImg = longVideoTagLIZ3.getTagBgImg();
            } else {
                tagBgImg = null;
            }
            FrescoHelper.bindImage(remoteImageView, tagBgImg);
            LongVideoTag longVideoTagLIZ4 = C1217540hgD.LIZ(episodeData, this.x);
            if (longVideoTagLIZ4 != null) {
                tagWordColor = longVideoTagLIZ4.getTagWordColor();
            } else {
                tagWordColor = null;
            }
            if (!TextUtils.isEmpty(tagWordColor)) {
                try {
                    LongVideoTag longVideoTagLIZ5 = C1217540hgD.LIZ(episodeData, this.x);
                    if (longVideoTagLIZ5 != null) {
                        tagWordColor2 = longVideoTagLIZ5.getTagWordColor();
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(tagWordColor2);
                    TextView textView3 = c1217530hgC.e;
                    if (textView3 != null) {
                        textView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ada.sea381", "obibas3vhol", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        } else {
            c1217530hgC.e.setVisibility(8);
            c1217530hgC.f.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1217530hgC.a, new ACListenerS3S0201000_4(i, this, episodeData, 1));
        this.y.Sb(i, episodeData);
    }

    public C1217520hgB(Context context, InterfaceC1217560hgF cardListener, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardListener, "cardListener");
        this.x = context;
        this.y = cardListener;
        this.z = z;
        this.A = new ArrayList();
        this.B = true;
    }
}
