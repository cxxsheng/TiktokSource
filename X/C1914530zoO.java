package X;

import Y.ACListenerS49S0200000_37;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOptionType;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedHead;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcTag;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.poi.ui.detail.component.PoiUgcHorizontalTag;
import java.util.List;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zoO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914530zoO extends RecyclerView.Adapter<PoiUgcHorizontalTag.UgcHorizontalTagViewHolder> {
    public final RecyclerView a;
    public List<PoiUgcTag> b;
    public int c;
    public InterfaceC1914640zoZ d;
    public PoiBundle e;
    public C2226408h9 f;
    public PoiUgcFeedHead g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<PoiUgcTag> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C1914530zoO(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2951, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        PoiUgcHorizontalTag.UgcHorizontalTagViewHolder ugcHorizontalTagViewHolder = new PoiUgcHorizontalTag.UgcHorizontalTagViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        ugcHorizontalTagViewHolder.c = this.e;
        ugcHorizontalTagViewHolder.d = this.f;
        Drawable drawableShapeDrawable = DrawableDslKt.shapeDrawable(new ALambdaS510S0200000_37(this, parent, 65));
        Intrinsics.checkNotNullParameter(drawableShapeDrawable, "<set-?>");
        ugcHorizontalTagViewHolder.e = drawableShapeDrawable;
        Drawable drawableShapeDrawable2 = DrawableDslKt.shapeDrawable(new ALambdaS510S0200000_37(parent, this, 66));
        Intrinsics.checkNotNullParameter(drawableShapeDrawable2, "<set-?>");
        ugcHorizontalTagViewHolder.f = drawableShapeDrawable2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS49S0200000_37(ugcHorizontalTagViewHolder, this, 6));
        return ugcHorizontalTagViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        PoiUgcTag poiUgcTag;
        boolean z;
        DmtTextView dmtTextView;
        String strLJII;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        C1IWJ c1iwj;
        C1IWJ c1iwj2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        PoiUgcHorizontalTag.UgcHorizontalTagViewHolder holder = (PoiUgcHorizontalTag.UgcHorizontalTagViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<PoiUgcTag> list = this.b;
        if (list != null && (poiUgcTag = list.get(i)) != null) {
            DmtTextView dmtTextView2 = holder.a;
            boolean zLIZIZ = true;
            if (dmtTextView2 != null) {
                Context context = this.a.getContext();
                Object[] objArr = new Object[1];
                String displayText = poiUgcTag.getDisplayText();
                if (displayText == null) {
                    displayText = "";
                }
                objArr[0] = displayText;
                dmtTextView2.setContentDescription(context.getString(R.string.__res_0x7f116b03, objArr));
            }
            int i2 = this.c;
            int optionType = poiUgcTag.getOptionType();
            PoiUgcSearchOptionType poiUgcSearchOptionType = PoiUgcSearchOptionType.SORT_BY;
            if (optionType == poiUgcSearchOptionType.getValue()) {
                DmtTextView dmtTextView3 = holder.a;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(poiUgcTag.getDisplayText());
                }
                holder.b = true;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('(');
                sb.append(C1HGI.LIZ(poiUgcTag.getCount()));
                sb.append(')');
                String strRelease = StringBuilderCache.release(sb);
                SpannableString spannableString = new SpannableString(strRelease);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new RelativeSizeSpan(0.846f), 0, strRelease.length(), 17);
                DmtTextView dmtTextView4 = holder.a;
                if (dmtTextView4 != null) {
                    dmtTextView4.setText(new SpannableStringBuilder(poiUgcTag.getDisplayText()).append((CharSequence) spannableString));
                }
                if (poiUgcTag.getOptionType() != poiUgcSearchOptionType.getValue() && poiUgcTag.getCount() <= 0) {
                    z = false;
                } else {
                    z = true;
                }
                holder.b = z;
            }
            DmtTextView dmtTextView5 = holder.a;
            if (dmtTextView5 != null) {
                if (holder.b) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f06024c);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f060247);
                }
                dmtTextView5.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            }
            DmtTextView dmtTextView6 = holder.a;
            if (dmtTextView6 != null) {
                dmtTextView6.setBackground(holder.f);
            }
            if (i == i2 && holder.b) {
                PoiBundle poiBundle = holder.c;
                if ((poiBundle == null || poiBundle.ugcSceneType != UgcSceneType.SPU_UGC_LIST.getValue() || (zLIZIZ = C1914620zoX.LIZIZ())) && (dmtTextView = holder.a) != null) {
                    dmtTextView.setBackground(holder.e);
                }
                C2226408h9 c2226408h9 = holder.d;
                String strLJII2 = null;
                if (c2226408h9 != null && (c1iwj2 = c2226408h9.LIZJ) != null) {
                    strLJII = c1iwj2.LJII();
                } else {
                    strLJII = null;
                }
                if (!TextUtils.isEmpty(strLJII)) {
                    C2226408h9 c2226408h92 = holder.d;
                    if (c2226408h92 != null && (c1iwj = c2226408h92.LIZJ) != null) {
                        strLJII2 = c1iwj.LJII();
                    }
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = C0W7D.LIZ(strLJII2);
                } else if (zLIZIZ) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f060156);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f060245);
                }
                DmtTextView dmtTextView7 = holder.a;
                if (dmtTextView7 != null) {
                    dmtTextView7.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                }
            }
        }
    }
}
