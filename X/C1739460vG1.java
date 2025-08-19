package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiSimilarHeadVh;
import com.ss.android.ugc.aweme.emoji.similaremoji.SimilarEmojiStruct;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0vG1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739460vG1 extends BaseAdapter<C1739470vG2> {
    public final Function1<Boolean, Unit> A;
    public EmojiSimilarHeadVh B;
    public String C;
    public boolean D;
    public final EmojiDetailParams x;
    public final Function0<Unit> y;
    public final C0BCF z;

    public final void LLLLZIL() {
        EmojiSimilarHeadVh emojiSimilarHeadVh = this.B;
        if (emojiSimilarHeadVh != null) {
            Object value = emojiSimilarHeadVh.i.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((TextView) value).setText(emojiSimilarHeadVh.itemView.getContext().getString(R.string.__res_0x7f112af7));
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= 0 && i < this.mItems.size()) {
            return ((C1739470vG2) this.mItems.get(i)).LIZ;
        }
        return super.getItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C0BCH c0bch;
        C1739470vG2 c1739470vG2;
        List<SimilarEmojiStruct> list;
        IntRange indices;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C0BCH) && (c1739470vG2 = (c0bch = (C0BCH) holder).c) != null && (list = c1739470vG2.LIZJ) != null && (indices = CollectionsKt__CollectionsKt.getIndices(list)) != null) {
            Iterator<Integer> it = indices.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                int iLIZLLL = (c0bch.b * EmojiColumnsHelper.LIZLLL(0, 0)) + iNextInt;
                int stickerType = 1;
                if (this.x.LIZLLL == 0) {
                    z = true;
                } else {
                    z = false;
                }
                C1739040vFL c1739040vFL = new C1739040vFL();
                String str2 = "chat";
                if (z) {
                    str = "chat";
                } else {
                    str = this.x.LJIILIIL;
                }
                c1739040vFL.LIZ.LIZ = str;
                c1739040vFL.LIZ.LJJIFFI = "similar";
                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                Emoji sticker = list.get(iNextInt).getSticker();
                if (sticker != null) {
                    stickerType = sticker.getStickerType();
                }
                c1739040vFL.LIZ(EmojiBusinessMobHelper.LJJIII(Integer.valueOf(stickerType)));
                if (!z) {
                    str2 = UGCMonitor.EVENT_COMMENT;
                }
                C1739000vFH c1739000vFH = c1739040vFL.LIZ;
                c1739000vFH.LJIILLIIL = str2;
                EmojiDetailParams emojiDetailParams = this.x;
                c1739000vFH.LJIIJ = emojiDetailParams.LJIIJ;
                c1739000vFH.LJIIIIZZ = emojiDetailParams.LJJIJIL;
                c1739000vFH.LJIJ = emojiDetailParams.LJFF;
                c1739000vFH.LJJI = false;
                c1739000vFH.LJJII = this.C;
                int iHashCode = list.get(iNextInt).hashCode();
                BaseEmoji baseEmoji = new BaseEmoji();
                baseEmoji.LIZLLL = list.get(iNextInt).getSticker();
                EmojiBusinessMobHelper.LJIIJ(-1, c1739000vFH, iHashCode, baseEmoji, iLIZLLL, true, false, false, 192);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        int iDip2Px;
        int iIntValue;
        if (viewGroup != null) {
            if (i != 0) {
                if (i != 1) {
                    int i2 = C1362650lSG.a;
                    return C1362640lSF.LIZ(C1740710vI2.LIZJ());
                }
                Integer[] numArr = C0BCH.d;
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C0BCF itemClickListener = this.z;
                Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
                Pair<Integer, Integer> pairLIZ = EmojiColumnsHelper.LIZ.LIZ();
                int iLIZLLL = EmojiColumnsHelper.LIZLLL(0, 0);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
                for (int i3 = 0; i3 < iLIZLLL; i3++) {
                    Integer[] numArr2 = C0BCH.d;
                    if (i3 >= 12) {
                        break;
                    }
                    RemoteImageView remoteImageView = new RemoteImageView(context);
                    remoteImageView.setId(numArr2[i3].intValue());
                    SceneContextHookUtil.setViewInvokePoint(remoteImageView, "com.ss.android.ugc.aweme.emoji.similaremoji.EmojiSimilarEmojiVh$Companion.create()");
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(pairLIZ.getFirst().intValue(), pairLIZ.getFirst().intValue());
                    layoutParams.bottomMargin = pairLIZ.getSecond().intValue();
                    if (i3 == 0) {
                        iDip2Px = (int) UIUtils.dip2Px(context, 16.0f);
                    } else {
                        iDip2Px = 0;
                    }
                    layoutParams.leftMargin = iDip2Px;
                    if (i3 == iLIZLLL - 1) {
                        iIntValue = (int) UIUtils.dip2Px(context, 16.0f);
                    } else {
                        iIntValue = pairLIZ.getSecond().intValue();
                    }
                    layoutParams.rightMargin = iIntValue;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
                    remoteImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    remoteImageView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                    remoteImageView.getHierarchy().setPlaceholderImage(R.color.__res_0x7f060040);
                    linearLayout.addView(remoteImageView);
                }
                return new C0BCH(linearLayout, itemClickListener);
            }
            int i4 = EmojiSimilarHeadVh.k;
            Context context2 = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Function1<Boolean, Unit> descVisibleListener = this.A;
            Intrinsics.checkNotNullParameter(descVisibleListener, "descVisibleListener");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), R.layout.__res_0x7f0d0f69, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new EmojiSimilarHeadVh(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, descVisibleListener);
        }
        int i5 = C1362650lSG.a;
        return C1362640lSF.LIZ(C1740710vI2.LIZJ());
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x02b4, code lost:
    
        r0 = 8;
     */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0514  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r19, int r20) {
        /*
            Method dump skipped, instructions count: 1309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1739460vG1.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1739460vG1(EmojiDetailParams params, Function0<Unit> headClickCallback, C0BCF similarClickListener, Function1<? super Boolean, Unit> descVisibleListener) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(headClickCallback, "headClickCallback");
        Intrinsics.checkNotNullParameter(similarClickListener, "similarClickListener");
        Intrinsics.checkNotNullParameter(descVisibleListener, "descVisibleListener");
        this.x = params;
        this.y = headClickCallback;
        this.z = similarClickListener;
        this.A = descVisibleListener;
        this.C = "";
    }
}
