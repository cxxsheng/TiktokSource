package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.BigEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.clonex.CloneXPageAdapter;
import com.ss.android.ugc.aweme.emoji.experiment.IMEnableEmojiPanelUp;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS610S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0vGY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1739790vGY extends BaseAdapter<BaseEmoji> implements InterfaceC1740400vHX {
    public static final int D = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 16.0f);
    public static final int E = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 16.0f);
    public final boolean A;
    public RecyclerView B;
    public C2259671DPu C;
    public final Context x;
    public final EmojiChooseParams y;
    public final AbstractC1739910vGk z;

    public int LLLLZLL() {
        return R.layout.__res_0x7f0d0f74;
    }

    public C2259681DPv LLLZ(boolean z) {
        return null;
    }

    public boolean LLLZLZ() {
        return this instanceof CloneXPageAdapter;
    }

    public int LLLLZLLIL() {
        return (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 12.0f);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.mShowFooter) {
            return getBasicItemCount() + 1;
        }
        return getBasicItemCount();
    }

    public void updateData(List<? extends BaseEmoji> showData) {
        Intrinsics.checkNotNullParameter(showData, "showData");
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return ((BaseEmoji) this.mItems.get(i)).LJIIJ;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof BigEmoticonHolder) {
            BigEmoticonHolder bigEmoticonHolder = (BigEmoticonHolder) holder;
            this.z.LJIIIIZZ(bigEmoticonHolder.getAdapterPosition(), bigEmoticonHolder.c, false);
            if (this.A) {
                BigEmoticonHolder bigEmoticonHolder2 = (BigEmoticonHolder) holder;
                LifecycleOwner lifecycleOwnerLIZ = C1740940vIP.LIZ(bigEmoticonHolder2.itemView.getContext());
                if (lifecycleOwnerLIZ != null) {
                    bigEmoticonHolder2.b.LJI.observe(lifecycleOwnerLIZ, (Observer) bigEmoticonHolder2.n.getValue());
                }
            }
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof BigEmoticonHolder) && this.A) {
            BigEmoticonHolder bigEmoticonHolder = (BigEmoticonHolder) holder;
            bigEmoticonHolder.b.LJI.removeObserver((Observer) bigEmoticonHolder.n.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1740400vHX
    public final void LLIIJI(List<? extends BaseEmoji> showData, boolean z) {
        Intrinsics.checkNotNullParameter(showData, "showData");
        if (z) {
            setData(showData);
        } else {
            this.mItems = showData;
        }
    }

    public int LLLLZLLLI(int i, int i2) {
        int itemViewType = getItemViewType(i);
        if (itemViewType != Integer.MIN_VALUE && itemViewType != 6 && itemViewType != 7 && itemViewType != 8) {
            return 1;
        }
        return i2;
    }

    public void LLLZI(BigEmoticonHolder holder, BaseEmoji baseEmoji) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
        RemoteImageView remoteImageViewR2 = holder.r2();
        if (remoteImageViewR2 != null) {
            AbstractC1739910vGk abstractC1739910vGk = this.z;
            abstractC1739910vGk.LJIIJJI(remoteImageViewR2, baseEmoji, abstractC1739910vGk, holder.getAdapterPosition());
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        RecyclerView.ViewHolder viewHolderLLLZLL = LLLZLL(i, viewGroup);
        C1740790vIA.LJ(this.z, new C1739890vGi(viewHolderLLLZLL.hashCode(), (int) (System.currentTimeMillis() - jCurrentTimeMillis)));
        return viewHolderLLLZLL;
    }

    public boolean LLLZIIL(BigEmoticonHolder holder, BaseEmoji baseEmoji) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
        if (baseEmoji.LIZ()) {
            AbstractC1739910vGk abstractC1739910vGk = this.z;
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            return abstractC1739910vGk.LJIIJ(itemView, holder.getAdapterPosition(), baseEmoji);
        }
        return false;
    }

    public void LLLZL(int i, RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof BigEmoticonHolder) {
            AbstractC1739910vGk abstractC1739910vGk = this.z;
            BigEmoticonHolder bigEmoticonHolder = (BigEmoticonHolder) viewHolder;
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            bigEmoticonHolder.h2((BaseEmoji) obj, LLLZLZ(), abstractC1739910vGk);
            bigEmoticonHolder.i2(new ALambdaS507S0200000_34(this, viewHolder, 4), new ALambdaS507S0200000_34(this, viewHolder, 5), new ALambdaS610S0200000_34(this, viewHolder, 1));
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        int iHashCode;
        View view;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LLLZL(i, viewHolder);
        if (C1740790vIA.LIZ()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            AbstractC1739910vGk abstractC1739910vGk = this.z;
            if (viewHolder != null) {
                iHashCode = viewHolder.hashCode();
            } else {
                iHashCode = 0;
            }
            C1740790vIA.LIZLLL(iHashCode, abstractC1739910vGk, (int) (jCurrentTimeMillis2 - jCurrentTimeMillis));
            Runnable runnable = new Runnable() { // from class: X.0vGg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView.LayoutManager layoutManager;
                    int iFindLastVisibleItemPosition;
                    int i2;
                    if (C1740790vIA.LIZ()) {
                        RecyclerView recyclerView = this.B;
                        Integer numValueOf = null;
                        if (recyclerView != null) {
                            layoutManager = recyclerView.getLayoutManager();
                        } else {
                            layoutManager = null;
                        }
                        if ((layoutManager instanceof WrapGridLayoutManager) && (iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition()) == (i2 = i)) {
                            C1739790vGY c1739790vGY = this;
                            AbstractC1739910vGk abstractC1739910vGk2 = c1739790vGY.z;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("lastPosition: ");
                            sb.append(iFindLastVisibleItemPosition);
                            sb.append(", position: ");
                            sb.append(i2);
                            sb.append(", emojiType: ");
                            Lazy lazy = EmojiBusinessMobHelper.LIZ;
                            sb.append(EmojiBusinessMobHelper.LJFF(c1739790vGY.z.LIZIZ(), null, null));
                            IMLog.LIZIZ("EmojiPerformanceMonitor", StringBuilderCache.release(sb));
                            AbstractC1739910vGk abstractC1739910vGk3 = c1739790vGY.z;
                            boolean z = abstractC1739910vGk3.LJ;
                            Emoji emojiLIZLLL = abstractC1739910vGk2.LIZLLL();
                            if (emojiLIZLLL != null) {
                                numValueOf = Integer.valueOf(emojiLIZLLL.getStickerType());
                            }
                            C1740790vIA.LIZIZ(z, abstractC1739910vGk3, i2, numValueOf);
                        }
                    }
                }
            };
            if (viewHolder != null && (view = viewHolder.itemView) != null) {
                TimonTransmit.android_view_View_post(view, runnable);
            }
        }
    }

    public RecyclerView.ViewHolder LLLZLL(int i, ViewGroup viewGroup) throws Throwable {
        int i2;
        GenericDraweeHierarchy hierarchy;
        int i3;
        TextView titleTv;
        if (i == 7) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d0f7e, viewGroup, false);
            Context context = this.x;
            EmojiChooseParams emojiChooseParams = this.y;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1739670vGM(context, emojiChooseParams, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        AbstractC1739910vGk abstractC1739910vGk = this.z;
        View viewLIZ = abstractC1739910vGk.LIZ.LJJI.LIZ(viewGroup, LLLLZLL(), abstractC1739910vGk.LIZJ());
        BigEmoticonHolder bigEmoticonHolder = new BigEmoticonHolder(viewLIZ, this.y, this.z);
        this.z.LIZIZ();
        EmojiChooseParams params = bigEmoticonHolder.a;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.lightDarkMode && TiktokSkinHelper.isNightMode() && (titleTv = bigEmoticonHolder.getTitleTv()) != null) {
            titleTv.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(bigEmoticonHolder.itemView.getContext(), R.color.__res_0x7f060187));
        }
        RemoteImageView remoteImageViewR2 = bigEmoticonHolder.r2();
        if (remoteImageViewR2 != null && (hierarchy = remoteImageViewR2.getHierarchy()) != null) {
            if (params.lightDarkMode && TiktokSkinHelper.isNightMode()) {
                i3 = R.color.__res_0x7f060510;
            } else {
                i3 = R.color.__res_0x7f060d25;
            }
            hierarchy.setPlaceholderImage(i3);
        }
        TextView titleTv2 = bigEmoticonHolder.getTitleTv();
        if (titleTv2 != null) {
            titleTv2.setTypeface(Typeface.DEFAULT_BOLD);
        }
        TextView titleTv3 = bigEmoticonHolder.getTitleTv();
        if (titleTv3 != null) {
            Context context2 = viewLIZ.getContext();
            if (!bigEmoticonHolder.a.lightDarkMode) {
                i2 = R.color.TextReverse2;
            } else {
                i2 = R.color.TextSecondary;
            }
            titleTv3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i2));
        }
        return bigEmoticonHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1739790vGY(android.content.Context r6, com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams r7, X.AbstractC1739910vGk r8) {
        /*
            r5 = this;
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "pageVM"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r5.<init>()
            r5.x = r6
            r5.y = r7
            r5.z = r8
            int r0 = com.ss.android.ugc.aweme.emoji.experiment.IMEmojiPanelStopAnimatedExp.LIZ
            r4 = 0
            r3 = 1
            if (r0 != r3) goto L39
            int r2 = r8.LIZIZ()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.emoji.experiment.IMEmojiPanelStopAnimatedExp.LIZIZ
            java.lang.Object r1 = r0.getValue()
            java.util.Set r1 = (java.util.Set) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L39
        L34:
            r5.A = r3
            r5.mShowFooter = r4
            return
        L39:
            r3 = 0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1739790vGY.<init>(android.content.Context, com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams, X.0vGk):void");
    }

    public C2259671DPu LLLLZIL(C1739850vGe pageViewParams, C2259681DPv c2259681DPv, int i) {
        int iDip2Px;
        Intrinsics.checkNotNullParameter(pageViewParams, "pageViewParams");
        int iIntValue = pageViewParams.LIZ(this.y.isLandscape).getSecond().intValue();
        int i2 = E;
        if (IMEnableEmojiPanelUp.LIZ() && this.y.isIMScene() && !this.y.isLandscape) {
            iDip2Px = 0;
        } else {
            iDip2Px = (int) UIUtils.dip2Px(this.x, 16.0f);
        }
        return new C2259671DPu(i, iIntValue, i2, iDip2Px, LLLLZLLIL(), c2259681DPv);
    }

    public final void LLLZIL(BigEmoticonHolder holder, BaseEmoji baseEmoji, MotionEvent event) {
        View viewFindChildViewUnder;
        Integer numValueOf;
        int iIntValue;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
        Intrinsics.checkNotNullParameter(event, "event");
        if (baseEmoji.LIZ()) {
            AbstractC1739910vGk abstractC1739910vGk = this.z;
            abstractC1739910vGk.LJIIIZ = this;
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            holder.getAdapterPosition();
            if (event.getAction() != 1 && event.getAction() != 3) {
                if (event.getAction() == 2 && abstractC1739910vGk.LJIIIIZZ) {
                    int rawX = (int) event.getRawX();
                    int rawY = (int) event.getRawY();
                    RecyclerView recyclerView = this.B;
                    int[] iArr = new int[2];
                    if (recyclerView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView, iArr);
                    }
                    int i = rawX - iArr[0];
                    int i2 = rawY - iArr[1];
                    if (recyclerView != null && (viewFindChildViewUnder = recyclerView.findChildViewUnder(i, i2)) != null && recyclerView != null && (numValueOf = Integer.valueOf(recyclerView.getChildAdapterPosition(viewFindChildViewUnder))) != null && (iIntValue = numValueOf.intValue()) >= 0) {
                        BaseEmoji baseEmojiLJII = abstractC1739910vGk.LJII(iIntValue, this);
                        if (baseEmojiLJII != null) {
                            Integer num = abstractC1739910vGk.LJII;
                            if (num == null || iIntValue != num.intValue()) {
                                abstractC1739910vGk.LJII = Integer.valueOf(iIntValue);
                                if (viewFindChildViewUnder != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindChildViewUnder, R.id.hl3)) != null) {
                                    abstractC1739910vGk.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iIntValue, baseEmojiLJII);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        abstractC1739910vGk.LIZ.LJIIIIZZ.tryEmit(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                return;
            }
            abstractC1739910vGk.LJIIL(true, this);
        }
    }

    @Override // X.InterfaceC1740400vHX
    public final void LLILZ(RecyclerView rv, boolean z, boolean z2, C1739850vGe pageViewParams) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(pageViewParams, "pageViewParams");
        if (rv.getAdapter() == this && !z2) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = rv.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        final Ref.IntRef intRef = new Ref.IntRef();
        int i = pageViewParams.LIZ;
        intRef.element = i;
        if (i <= 0) {
            intRef.element = 4;
        }
        marginLayoutParams.setMargins(pageViewParams.LIZJ, 0, pageViewParams.LIZLLL, 0);
        WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(this.x, intRef.element, 0);
        rv.setLayoutManager(wrapGridLayoutManager);
        C2259681DPv c2259681DPvLLLZ = LLLZ(z);
        RecyclerView.ItemDecoration itemDecoration = this.C;
        if (itemDecoration != null) {
            rv.removeItemDecoration(itemDecoration);
        }
        C2259671DPu c2259671DPuLLLLZIL = LLLLZIL(pageViewParams, c2259681DPvLLLZ, intRef.element);
        this.C = c2259671DPuLLLLZIL;
        if (c2259671DPuLLLLZIL != null) {
            rv.addItemDecoration(c2259671DPuLLLLZIL);
        }
        rv.setAdapter(this);
        this.B = rv;
        wrapGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0vGZ
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i2) {
                return this.LIZ.LLLLZLLLI(i2, intRef.element);
            }
        });
    }
}
