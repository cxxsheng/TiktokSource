package X;

import Y.ACListenerS3S0201000_4;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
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

/* renamed from: X.0hg9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217500hg9 extends BaseAdapter<EpisodeData> {
    public float A;
    public List<EpisodeData> B;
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
        ArrayList arrayList = new ArrayList();
        if (!this.z && value.size() != 5) {
            if (value.size() > 5) {
                arrayList.addAll(value.subList(0, 3));
                EpisodeData episodeData = new EpisodeData();
                episodeData.setSeqStr("...");
                arrayList.add(episodeData);
                arrayList.add(value.get(value.size() - 1));
                this.B = arrayList;
            } else {
                this.B = arrayList;
            }
        } else {
            this.B = value;
        }
        setData(this.B);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d3042, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1217510hgA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String tagWord;
        String tagWord2;
        String tagBgImg;
        String tagWordColor;
        View view;
        String tagWordColor2 = null;
        if (viewHolder != null && (view = viewHolder.itemView) != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                float f = this.A;
                layoutParams.width = (int) f;
                layoutParams.height = (int) f;
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.adapter.SearchEpisodeViewHolder");
        C1217510hgA c1217510hgA = (C1217510hgA) viewHolder;
        EpisodeData episodeData = (EpisodeData) this.mItems.get(i);
        c1217510hgA.b.setText(episodeData.getSeqStr());
        if (this.z) {
            c1217510hgA.itemView.setBackground(this.x.getResources().getDrawable(R.drawable.__res_0x7f0853dc));
            c1217510hgA.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.x.getResources(), R.color.TextReverse));
            c1217510hgA.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.x.getResources(), R.color.TextReverse2));
        } else {
            c1217510hgA.itemView.setBackground(this.x.getResources().getDrawable(R.drawable.__res_0x7f0853db));
            c1217510hgA.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.x.getResources(), R.color.TextPrimary));
            c1217510hgA.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.x.getResources(), R.color.TextSecondary));
        }
        Intrinsics.checkNotNull(episodeData);
        LongVideoTag longVideoTagLIZ = C1217540hgD.LIZ(episodeData, this.x);
        if (longVideoTagLIZ != null) {
            tagWord = longVideoTagLIZ.getTagWord();
        } else {
            tagWord = null;
        }
        if (!TextUtils.isEmpty(tagWord)) {
            c1217510hgA.c.setVisibility(0);
            c1217510hgA.d.setVisibility(0);
            TextView textView = c1217510hgA.c;
            LongVideoTag longVideoTagLIZ2 = C1217540hgD.LIZ(episodeData, this.x);
            if (longVideoTagLIZ2 != null) {
                tagWord2 = longVideoTagLIZ2.getTagWord();
            } else {
                tagWord2 = null;
            }
            textView.setText(tagWord2);
            RemoteImageView remoteImageView = c1217510hgA.d;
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
                    TextView textView2 = c1217510hgA.c;
                    if (textView2 != null) {
                        textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ada.sea404", "obibas3vhol", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        } else {
            c1217510hgA.c.setVisibility(8);
            c1217510hgA.d.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1217510hgA.a, new ACListenerS3S0201000_4(i, this, episodeData, 0));
        this.y.Sb(i, episodeData);
    }

    public C1217500hg9(Context context, InterfaceC1217560hgF cardListener, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardListener, "cardListener");
        this.x = context;
        this.y = cardListener;
        this.z = z;
        this.A = (C14HI.LIZIZ(context, null, null) - UIUtils.dip2Px(context, 96.0f)) / 5;
        this.B = new ArrayList();
    }
}
