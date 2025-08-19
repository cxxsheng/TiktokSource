package X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.auction.AnchorV3AuctionOfferRecordsFragment;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.PriceElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.PriceElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.offerrecord.AnchorV4OfferRecordItemVO;
import com.bytedance.android.shopping.anchorv4.voavhs.offerrecord.AnchorV4OfferRecordsBusinessMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.offerrecord.AnchorV4OfferRecordsDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.offerrecord.AnchorV4OfferRecordsMeta;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cdu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322550Cdu extends C0D60<C0CWI> implements InterfaceC327120ClH, InterfaceC319430CXi {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final Context d;
    public final AnchorV4VM e;

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
    }

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return 0;
    }

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
    }

    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.03wc, android.view.View] */
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) {
        Boolean boolValueOf;
        TextElement dateTime;
        PriceElement price;
        C0CWI item = (C0CWI) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.offerrecord.AnchorV4OfferRecordsView");
        C322500Cdp c322500Cdp = (C322500Cdp) view;
        AnchorV4OfferRecordsDisplay anchorV4OfferRecordsDisplay = item.b;
        CommonMeta commonMetaBl1 = this.e.bl1();
        final AttributeSet attributeSet = null;
        if (commonMetaBl1 != null) {
            boolValueOf = Boolean.valueOf(commonMetaBl1.getEnablePDPOptimize());
        } else {
            boolValueOf = null;
        }
        boolean zLJIIIIZZ = C337620D5h.LJIIIIZZ(boolValueOf);
        c322500Cdp.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c322500Cdp);
        if (zLJIIIIZZ) {
            c322500Cdp.a.LJFF(new Radius(12, 12, 12, 12));
        }
        int i = -2;
        if (anchorV4OfferRecordsDisplay != null) {
            LongContentLabelComponent title = anchorV4OfferRecordsDisplay.getTitle();
            if (title != null) {
                Context context = c322500Cdp.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                LongContentLabelComponentView longContentLabelComponentView = new LongContentLabelComponentView(context, null, null);
                longContentLabelComponentView.bind(title);
                c322500Cdp.addView(longContentLabelComponentView, new LinearLayout.LayoutParams(-1, -2));
            }
            List<AnchorV4OfferRecordItemVO> records = anchorV4OfferRecordsDisplay.getRecords();
            if (records != null) {
                final int i2 = 0;
                int i3 = 0;
                for (Object obj2 : records) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    AnchorV4OfferRecordItemVO anchorV4OfferRecordItemVO = (AnchorV4OfferRecordItemVO) obj2;
                    final Context context2 = c322500Cdp.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    ?? r8 = new ConstraintLayout(context2, attributeSet, i2) { // from class: X.03wc
                        public Map<Integer, View> a;

                        public final View D1(int i5) {
                            if (this.a == null) {
                                this.a = new LinkedHashMap();
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i5));
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i5);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    this.a.put(Integer.valueOf(i5), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                } else {
                                    return null;
                                }
                            }
                            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        }

                        @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                            Boolean boolValueOf2 = Boolean.valueOf(super.onTouchEvent(motionEvent));
                            if (boolValueOf2 != null) {
                                boolean zBooleanValue = boolValueOf2.booleanValue();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        v2.LIZJ(zBooleanValue, motionEvent, this);
                                        return zBooleanValue;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.off27.AnchorV4OfferRecordItemView", "com_bytedance_android_shopping_anchorv4_voavhs_offerrecord_AnchorV4OfferRecordItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context2, attributeSet, i2);
                            Intrinsics.checkNotNullParameter(context2, "context");
                            this.a = new LinkedHashMap();
                            View.inflate(context2, R.layout.__res_0x7f0d3405, this);
                        }
                    };
                    LongContentLabelComponentView longContentLabelComponentView2 = (LongContentLabelComponentView) r8.D1(R.id.sgx);
                    LongContentLabelComponent author = attributeSet;
                    if (anchorV4OfferRecordItemVO != null) {
                        author = anchorV4OfferRecordItemVO.getAuthor();
                    }
                    longContentLabelComponentView2.bind(author);
                    TextElementView textElementView = (TextElementView) r8.D1(R.id.sgy);
                    if (anchorV4OfferRecordItemVO != null) {
                        dateTime = anchorV4OfferRecordItemVO.getDateTime();
                    } else {
                        dateTime = null;
                    }
                    textElementView.LJIJJ(dateTime);
                    PriceElementView priceElementView = (PriceElementView) r8.D1(R.id.sgz);
                    if (anchorV4OfferRecordItemVO != null) {
                        price = anchorV4OfferRecordItemVO.getPrice();
                    } else {
                        price = null;
                    }
                    priceElementView.LJIJJ(price);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, i);
                    if (zLJIIIIZZ) {
                        layoutParams.topMargin = C357840Dtj.LIZIZ(8);
                    } else if (i3 == 0) {
                        layoutParams.topMargin = C357840Dtj.LIZIZ(12);
                    } else {
                        layoutParams.topMargin = C357840Dtj.LIZIZ(16);
                    }
                    c322500Cdp.addView((View) r8, layoutParams);
                    if (i3 < anchorV4OfferRecordsDisplay.getRecords().size() - 1 && zLJIIIIZZ) {
                        ImageView imageView = new ImageView(c322500Cdp.getContext());
                        imageView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F6F7FB"));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, C357840Dtj.LIZIZ(Double.valueOf(0.5d)));
                        layoutParams2.topMargin = C357840Dtj.LIZIZ(16);
                        c322500Cdp.addView(imageView, layoutParams2);
                    }
                    i3 = i4;
                    attributeSet = null;
                    i = -2;
                }
            }
        }
        VisibleLogManager.LIZ(this.c, this, item);
        View view2 = this.itemView;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        ExtensionsKt.LJ((ViewGroup) view2, this);
    }

    @Override // X.InterfaceC319430CXi
    public final void h0(View view, Action action, Object obj) {
        FragmentActivity fragmentActivity;
        String auctionId;
        AnchorV4OfferRecordsBusinessMeta businessMeta;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(action.getId(), "id_offer_records_click")) {
            Context context = this.d;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                C322560Cdv c322560Cdv = AnchorV3AuctionOfferRecordsFragment.Companion;
                AnchorV4OfferRecordsMeta anchorV4OfferRecordsMeta = ((C0CWI) getItem()).c;
                if (anchorV4OfferRecordsMeta == null || (businessMeta = anchorV4OfferRecordsMeta.getBusinessMeta()) == null || (auctionId = businessMeta.getAuctionId()) == null) {
                    auctionId = "";
                }
                AnchorV3AuctionOfferRecordsFragment.OfferRecordsParams offerRecordsParams = new AnchorV3AuctionOfferRecordsFragment.OfferRecordsParams(auctionId, 0);
                c322560Cdv.getClass();
                AnchorV3AuctionOfferRecordsFragment anchorV3AuctionOfferRecordsFragment = new AnchorV3AuctionOfferRecordsFragment();
                Bundle bundle = new Bundle();
                bundle.putParcelable("key_params", offerRecordsParams);
                anchorV3AuctionOfferRecordsFragment.setArguments(bundle);
                anchorV3AuctionOfferRecordsFragment.show(fragmentActivity.getSupportFragmentManager(), "OfferRecordsDialog");
            }
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM = this.e;
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
            if (anchorV4TrackerImplLIZIZ != null) {
                anchorV4TrackerImplLIZIZ.LIZ("auction_pay_record_click", true, "", false, null);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C322550Cdu(ViewGroup viewGroup, VisibleLogManager logManager, FragmentActivity context, AnchorV4VM viewModel) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Context context2 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        super(new C322500Cdp(context2), true);
        this.b = viewGroup;
        this.c = logManager;
        this.d = context;
        this.e = viewModel;
    }
}
