package X;

import android.util.Range;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedShowMobOptExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.0bi6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC988070bi6 extends AbstractC988250biO implements InterfaceC997190bwo {
    public final C985910bec h;
    public boolean i;
    public boolean j;
    public long k;
    public final C988110biA l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2768m;
    public boolean n;
    public final C988080bi7 o;
    public C986280bfD<C2Model> p;

    @Override // X.InterfaceC997190bwo
    public InterfaceC997150bwk LLJILJILJ() {
        return null;
    }

    public void o2(C988080bi7 group) {
        Intrinsics.checkNotNullParameter(group, "group");
    }

    @Override // X.InterfaceC997190bwo
    public final C985910bec q0() {
        return this.h;
    }

    @Override // X.InterfaceC997190bwo
    public int T() {
        return getLayoutPosition();
    }

    public void release() {
        if (this.n) {
            i2();
        }
    }

    @Override // X.InterfaceC997190bwo
    public NearbyPageType getPageType() {
        return this.h.LIZ.getPageType();
    }

    @Override // X.AbstractC988250biO, X.InterfaceC988140biD
    public void onViewAttachedToWindow() {
        this.o.onViewAttachedToWindow();
        this.h.LJII.add(this);
    }

    public final long j2() {
        if (this.k > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
            if (jCurrentTimeMillis > 0) {
                return jCurrentTimeMillis;
            }
        }
        return 0L;
    }

    public final int k2() {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        return ((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex();
    }

    @Override // X.AbstractC988250biO, X.InterfaceC988140biD
    public final void onViewDetachedFromWindow() {
        this.o.onViewDetachedFromWindow();
        if (this.i) {
            this.i = false;
            this.o.LIZJ(j2(), NearbyC2CardState.SCROLL);
        }
        this.h.LJII.remove(this);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public void i2() {
        if (this.i) {
            this.i = false;
            this.o.LIZJ(j2(), NearbyC2CardState.DETACH);
        }
        this.k = 0L;
        this.o.unbind();
        C1002590c5W.LIZ(getPageType()).unregister(this);
        this.n = false;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public void bind() {
        NearbyC2CardData nearbyC2CardData;
        this.n = true;
        this.f2768m = true;
        C986280bfD<C2Model> c986280bfD = this.p;
        int iIntValue = 0;
        if (c986280bfD != null) {
            c986280bfD.LIZ = false;
        }
        this.i = false;
        C1002590c5W.LIZ(getPageType()).register(this);
        C988080bi7 c988080bi7 = this.o;
        C988120biB c988120biB = new C988120biB();
        C985910bec c985910bec = this.h;
        c988120biB.a = c985910bec.LJFF;
        c988120biB.b = c985910bec.LJI;
        c988120biB.c = getMCurrentData();
        Integer num = this.c;
        if (num != null) {
            iIntValue = num.intValue();
        }
        c988120biB.d = iIntValue;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c988080bi7.LIZIZ(c988120biB, itemView);
        TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0bgR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2DynamicCard nearbyC2DynamicCard;
                String cardId;
                C2Model mCurrentData = this.a.getMCurrentData();
                if (mCurrentData != null && (mCurrentData instanceof NearbyC2CardData)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("card(");
                    NearbyC2CardData nearbyC2CardData2 = (NearbyC2CardData) mCurrentData;
                    Aweme aweme = nearbyC2CardData2.getAweme();
                    if ((aweme == null || (cardId = aweme.getAid()) == null) && ((nearbyC2DynamicCard = nearbyC2CardData2.getNearbyC2DynamicCard()) == null || (cardId = nearbyC2DynamicCard.getCardId()) == null)) {
                        cardId = "empty_id";
                    }
                    sb.append(cardId);
                    sb.append(", ");
                    sb.append(C986890bgC.LIZ(nearbyC2CardData2));
                    sb.append(") - set height(");
                    sb.append(this.a.itemView.getHeight());
                    sb.append(") by post");
                    StringBuilderCache.release(sb);
                    nearbyC2CardData2.setCardHeightAfterDraw(this.a.itemView.getHeight());
                }
            }
        });
        C2Model mCurrentData = getMCurrentData();
        if ((mCurrentData instanceof NearbyC2CardData) && (nearbyC2CardData = (NearbyC2CardData) mCurrentData) != null) {
            nearbyC2CardData.setHasExposed(true);
        }
    }

    public final void l2(boolean z) {
        if (this.i) {
            this.i = false;
            if (z) {
                this.o.LIZJ(j2(), NearbyC2CardState.BACKGROUND);
            } else {
                this.o.LIZJ(j2(), NearbyC2CardState.ON_PAUSE);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardGone(contextState);
        this.o.onCardGone(contextState);
        if (this.i && contextState.LIZIZ != CardContextState.TriggerReason.LIFECYCLE) {
            this.i = false;
            this.o.LIZJ(j2(), NearbyC2CardState.SCROLL);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLynxRenderFinished(C318840CVb event) {
        NearbyC2DynamicCard nearbyC2DynamicCard;
        String cardId;
        Intrinsics.checkNotNullParameter(event, "event");
        C2Model mCurrentData = getMCurrentData();
        if (mCurrentData != null && (mCurrentData instanceof NearbyC2CardData)) {
            NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) mCurrentData;
            if (nearbyC2CardData.getCardHeightAfterDraw() <= 0) {
                NearbyC2DynamicCard nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard();
                String cardId2 = null;
                if (nearbyC2DynamicCard2 != null) {
                    cardId2 = nearbyC2DynamicCard2.getCardId();
                }
                if (Intrinsics.areEqual(cardId2, event.LIZ)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("card(");
                    Aweme aweme = nearbyC2CardData.getAweme();
                    if ((aweme == null || (cardId = aweme.getAid()) == null) && ((nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) == null || (cardId = nearbyC2DynamicCard.getCardId()) == null)) {
                        cardId = "empty_id";
                    }
                    sb.append(cardId);
                    sb.append(", ");
                    sb.append(C986890bgC.LIZ(nearbyC2CardData));
                    sb.append(") - set height(");
                    sb.append(this.itemView.getHeight());
                    sb.append(") by onLynxRenderFinished");
                    StringBuilderCache.release(sb);
                    nearbyC2CardData.setCardHeightAfterDraw(this.itemView.getHeight());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardInvisiblePercent(contextState, f);
        this.o.onCardInvisiblePercent(contextState, f);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        super.onCardDisplay(contextState, cardCallback);
        this.o.onCardDisplay(contextState, cardCallback);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplayRange(CardContextState contextState, Range<Float> range) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(range, "range");
        super.onCardDisplayRange(contextState, range);
        this.o.onCardDisplayRange(contextState, range);
    }

    public final void m2(CardContextState cardContextState, int i) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(cardContextState, "cardContextState");
        if (i > 0 && ((Boolean) NearbyC2FeedShowMobOptExp.LIZ.getValue()).booleanValue()) {
            this.o.onCardVisiblePercent(cardContextState, i / this.itemView.getMeasuredHeight());
        }
        boolean zAreEqual = false;
        if (this.itemView.getMeasuredHeight() * 0.6666667f < i) {
            if (!this.i) {
                C988110biA c988110biA = this.l;
                if (c988110biA != null && (mutableLiveData = c988110biA.a) != null) {
                    zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
                }
                if (zAreEqual) {
                    this.i = true;
                    this.k = System.currentTimeMillis();
                    this.o.LIZ(NearbyC2CardState.SCROLL);
                    return;
                }
                this.j = true;
                return;
            }
            return;
        }
        if (!this.i) {
            return;
        }
        this.i = false;
        this.o.LIZJ(j2(), NearbyC2CardState.SCROLL);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        Integer numValueOf;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardVisiblePercent(contextState, f);
        this.o.onCardVisiblePercent(contextState, f);
        if (!this.i && f > 0.6666667f) {
            C988110biA c988110biA = this.l;
            if (c988110biA != null && (mutableLiveData = c988110biA.a) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                this.i = true;
                this.k = System.currentTimeMillis();
                this.o.LIZ(NearbyC2CardState.SCROLL);
            } else {
                this.j = true;
            }
        }
        if (C984430bcE.LIZLLL) {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("type", String.valueOf(C984430bcE.LIZJ + 1));
            pairArr[1] = TuplesKt.to("load_brush", String.valueOf(C984430bcE.LIZ));
            NearbyPageType nearbyPageType = C984430bcE.LIZIZ;
            if (nearbyPageType != null) {
                numValueOf = Integer.valueOf(nearbyPageType.getServerCode());
            } else {
                numValueOf = null;
            }
            pairArr[2] = TuplesKt.to("page_type", String.valueOf(numValueOf));
            C1002310c54.LIZJ("nearby_c2_feeds_card_consume", MapsKt__MapsKt.mutableMapOf(pairArr));
            C984430bcE.LIZLLL = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC988070bi6(View itemView, C985910bec vhContext, AbsCard mDisplayListener) {
        super(itemView, mDisplayListener);
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.h = vhContext;
        this.l = C988100bi9.LIZ(vhContext.LJFF);
        C988080bi7 c988080bi7 = new C988080bi7();
        o2(c988080bi7);
        this.o = c988080bi7;
    }
}
