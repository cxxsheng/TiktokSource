package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS9S1300000_42;
import Y.ASListenerS14S0200000_42;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.poi.bean.PoiDcdProductItem;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiProduct;
import com.ss.android.ugc.aweme.poi.model.PoiProductInfo;
import com.ss.android.ugc.aweme.poi.model.PoiSpu;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.15z8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20740715z8 extends RoundedLinearLayout implements InterfaceC1220630hlC {
    public Map<Integer, View> b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public int f;
    public PoiDcdProductItem g;
    public PoiBundle h;

    private final ImageView getMArrow() {
        return (ImageView) this.e.getValue();
    }

    private final RecyclerView getMProductList() {
        return (RecyclerView) this.d.getValue();
    }

    private final DmtTextView getMTitle() {
        return (DmtTextView) this.c.getValue();
    }

    @Override // X.InterfaceC1220630hlC
    public final void LJII() {
        if (this.g != null) {
            LJ("slide_left");
        }
    }

    private final int getSize() {
        PoiProductInfo poiProductInfo;
        List<PoiProduct> list;
        PoiDcdProductItem poiDcdProductItem = this.g;
        if (poiDcdProductItem != null && (poiProductInfo = poiDcdProductItem.productInfo) != null && (list = poiProductInfo.products) != null) {
            return list.size();
        }
        return 0;
    }

    public final View LIZJ(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.views.RoundedLinearLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.PoiExpDcdProductWidget", "com_ss_android_ugc_aweme_poi_ui_detail_component_PoiExpDcdProductWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20740715z8(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2926, this);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060226));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 495));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 494));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 493));
    }

    public final void LJ(String str) {
        PoiDcdProductItem poiDcdProductItem;
        PoiProductInfo poiProductInfo;
        String str2;
        String spSource;
        String str3;
        String str4;
        String str5;
        PoiProductInfo poiProductInfo2;
        PoiBundle poiBundle = this.h;
        if (poiBundle != null && (poiDcdProductItem = this.g) != null && (poiProductInfo = poiDcdProductItem.productInfo) != null && !poiProductInfo.isMoreUrlEmpty()) {
            String str6 = "live";
            Integer schemaType = null;
            if (poiBundle.isFromLive) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("page_type", "half_screen");
                eventMapBuilderNewBuilder.appendParam("anchor_id", poiBundle.anchorId);
                eventMapBuilderNewBuilder.appendParam("room_id", poiBundle.roomId);
                PoiDcdProductItem poiDcdProductItem2 = this.g;
                if (poiDcdProductItem2 == null || (poiProductInfo2 = poiDcdProductItem2.productInfo) == null || (str4 = poiProductInfo2.supplierId) == null) {
                    str4 = "";
                }
                eventMapBuilderNewBuilder.appendParam("supplier_id", str4);
                eventMapBuilderNewBuilder.appendParam("enter_from", "live");
                eventMapBuilderNewBuilder.appendParam("enter_method", str);
                eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle.poiId);
                eventMapBuilderNewBuilder.appendParam("content_type", "home_stay");
                PoiBundle poiBundle2 = this.h;
                if (poiBundle2 != null) {
                    str5 = poiBundle2.awemeid;
                } else {
                    str5 = null;
                }
                eventMapBuilderNewBuilder.appendParam("video_id", str5);
                C207613165w.LIZLLL(poiBundle, "project_click_more", eventMapBuilderNewBuilder);
            } else {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", "poi_page");
                eventMapBuilderNewBuilder2.appendParam("enter_method", str);
                PoiDcdProductItem poiDcdProductItem3 = this.g;
                if (poiDcdProductItem3 != null) {
                    str2 = poiDcdProductItem3.poiId;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder2.appendParam("poi_id", str2);
                PoiDcdProductItem poiDcdProductItem4 = this.g;
                if (poiDcdProductItem4 != null) {
                    spSource = poiDcdProductItem4.getSpSource();
                } else {
                    spSource = null;
                }
                eventMapBuilderNewBuilder2.appendParam("content_type", spSource);
                PoiBundle poiBundle3 = this.h;
                if (poiBundle3 != null) {
                    str3 = poiBundle3.awemeid;
                } else {
                    str3 = null;
                }
                eventMapBuilderNewBuilder2.appendParam("video_id", str3);
                C207613165w.LIZLLL(poiBundle, "project_click_more", eventMapBuilderNewBuilder2);
            }
            if (!poiBundle.isFromLive) {
                str6 = "poi_page";
            }
            Context context = getContext();
            PoiSpu poiSpu = poiProductInfo.moreStruct;
            if (poiSpu != null) {
                schemaType = poiSpu.getSchemaType();
            }
            C207614165x.LIZIZ(context, schemaType, poiProductInfo.getMoreUrl(), str6, "click_more");
        }
    }

    public final void LIZLLL(PoiDcdProductItem poiDcdProductItem, final PoiBundle poiBundle) {
        if (this.g != null) {
            return;
        }
        this.h = poiBundle;
        this.g = poiDcdProductItem;
        final PoiProductInfo poiProductInfo = poiDcdProductItem.productInfo;
        if (poiProductInfo != null) {
            getMTitle().setText(poiProductInfo.title);
            if (!CollectionUtils.isEmpty(poiProductInfo.products)) {
                boolean z = !poiProductInfo.isMoreUrlEmpty();
                int size = poiProductInfo.getSize();
                if (z && size >= 5) {
                    ((ScrollToOpenLayout) LIZJ(R.id.wy__res_0x7f0a9619)).setOnScrollToEndListener(this);
                    ((TextView) LIZJ(R.id._0ae_res_0x7f0aab74)).setText(getContext().getString(R.string.__res_0x7f112fea));
                } else {
                    ((ScrollToOpenLayout) LIZJ(R.id.wy__res_0x7f0a9619)).setOnScrollToEndListener(null);
                    ((TextView) LIZJ(R.id._0ae_res_0x7f0aab74)).setText(getContext().getString(R.string.__res_0x7f11631a));
                }
                RecyclerView.Adapter<C982003lv> adapter = new RecyclerView.Adapter<C982003lv>(poiProductInfo, poiBundle) { // from class: X.15z3
                    public final PoiProductInfo a;
                    public final PoiBundle b;

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final int getItemCount() {
                        List<PoiProduct> list;
                        PoiProductInfo poiProductInfo2 = this.a;
                        if (poiProductInfo2 != null && (list = poiProductInfo2.products) != null) {
                            return list.size();
                        }
                        return 0;
                    }

                    {
                        this.a = poiProductInfo;
                        this.b = poiBundle;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2927, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.03lv
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                            }
                        };
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                        PoiProduct poiProduct;
                        String str;
                        String str2;
                        String str3;
                        String str4;
                        String str5;
                        Integer numValueOf;
                        String str6;
                        String str7;
                        List<PoiProduct> list;
                        final C982003lv holder = (C982003lv) viewHolder;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        PoiProductInfo poiProductInfo2 = this.a;
                        String str8 = null;
                        if (poiProductInfo2 != null && (list = poiProductInfo2.products) != null) {
                            poiProduct = list.get(i);
                        } else {
                            poiProduct = null;
                        }
                        PoiProductInfo poiProductInfo3 = this.a;
                        if (poiProductInfo3 != null) {
                            str = poiProductInfo3.supplierSource;
                        } else {
                            str = null;
                        }
                        PoiBundle poiBundle2 = this.b;
                        holder.getClass();
                        boolean z2 = false;
                        if (poiProduct != null) {
                            if (poiProduct.imageUrl != null) {
                                FrescoHelper.LJIIJJI(poiProduct.imageUrl, (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txn));
                            }
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txq)).setText(poiProduct.name);
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txp)).setText(poiProduct.price);
                            if (!TextUtils.isEmpty(poiProduct.onSale)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txo).setVisibility(0);
                                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txo)).setText(poiProduct.onSale);
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txo).setVisibility(8);
                            }
                            C1111404Gf.LIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txo), 12.0f);
                            C1111404Gf.LIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txq), 12.0f);
                            C1111404Gf.LIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txp), 15.0f);
                            C1111404Gf.LIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.umd), 10.0f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS9S1300000_42(poiProduct, holder, poiBundle2, str, 2));
                            TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.03lt
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    holder.itemView.getLayoutParams().width = (int) ((UIUtils.getScreenWidth(holder.itemView.getContext()) - UIUtils.dip2Px(holder.itemView.getContext(), 80.0f)) / 2);
                                    holder.itemView.requestLayout();
                                }
                            });
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        PoiBundle poiBundle3 = this.b;
                        if (poiBundle3 != null) {
                            str2 = poiBundle3.previousEnterFrom;
                        } else {
                            str2 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("previous_enter_from", str2);
                        if (poiProduct != null) {
                            str3 = poiProduct.extId;
                        } else {
                            str3 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("product_id", str3);
                        PoiBundle poiBundle4 = this.b;
                        if (poiBundle4 != null) {
                            str4 = poiBundle4.poiId;
                        } else {
                            str4 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("poi_id", str4);
                        PoiBundle poiBundle5 = this.b;
                        if (poiBundle5 != null) {
                            str5 = poiBundle5.awemeid;
                        } else {
                            str5 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("video_id", str5);
                        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                        if (poiProduct != null) {
                            numValueOf = Integer.valueOf(poiProduct.houseType);
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            if (numValueOf.intValue() == 1) {
                                eventMapBuilderNewBuilder.appendParam("house_type", "new");
                            } else if (numValueOf.intValue() == 2) {
                                eventMapBuilderNewBuilder.appendParam("house_type", "old");
                            }
                        }
                        PoiBundle poiBundle6 = this.b;
                        if (poiBundle6 != null && poiBundle6.isFromLive) {
                            z2 = true;
                        }
                        if (z2) {
                            eventMapBuilderNewBuilder.appendParam("page_type", "half_screen");
                            PoiBundle poiBundle7 = this.b;
                            if (poiBundle7 != null) {
                                str6 = poiBundle7.anchorId;
                            } else {
                                str6 = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("anchor_id", str6);
                            PoiBundle poiBundle8 = this.b;
                            if (poiBundle8 != null) {
                                str7 = poiBundle8.roomId;
                            } else {
                                str7 = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("room_id", str7);
                            PoiProductInfo poiProductInfo4 = this.a;
                            if (poiProductInfo4 != null) {
                                str8 = poiProductInfo4.supplierId;
                            }
                            eventMapBuilderNewBuilder.appendParam("supplier_id", str8);
                            eventMapBuilderNewBuilder.appendParam("enter_from", "live");
                            eventMapBuilderNewBuilder.appendParam("content_type", "home_stay");
                        } else {
                            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
                            PoiProductInfo poiProductInfo5 = this.a;
                            if (poiProductInfo5 != null) {
                                str8 = poiProductInfo5.supplierSource;
                            }
                            eventMapBuilderNewBuilder.appendParam("content_type", str8);
                        }
                        C207613165w.LIZLLL(this.b, "project_card_show", eventMapBuilderNewBuilder);
                    }
                };
                WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getContext());
                wrapLinearLayoutManager.setOrientation(0);
                getMProductList().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05So
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(outRect, view, parent, state);
                        if (parent.getChildLayoutPosition(view) > 0) {
                            outRect.left = (int) UIUtils.dip2Px(parent.getContext(), 8.0f);
                        }
                    }
                });
                getMProductList().addOnScrollListener(new ASListenerS14S0200000_42(this, poiBundle, 12));
                getMProductList().setLayoutManager(wrapLinearLayoutManager);
                getMProductList().setAdapter(adapter);
            }
            ImageView mArrow = getMArrow();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mArrow, new ACListenerS16S0200000_2(mArrow, this, 888));
            DmtTextView mTitle = getMTitle();
            if (mTitle != null) {
                C1111404Gf.LIZ(mTitle, 15.0f);
            }
        }
    }
}
