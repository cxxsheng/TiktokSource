package X;

import Y.ACListenerS16S0200000_2;
import Y.ASListenerS11S0200000_37;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.locallife.dito.baseview.RoundLinearLayout;
import com.bytedance.locallife.model.poi.resp.PoiDcdProductItem;
import com.bytedance.locallife.model.poi.resp.PoiProduct;
import com.bytedance.locallife.model.poi.resp.PoiProductInfo;
import com.bytedance.locallife.model.poi.resp.PoiSpu;
import com.bytedance.locallife.poi.poidetail.container.component.view.dcd.ScrollToOpenLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0zey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908690zey extends RoundLinearLayout implements InterfaceC1220610hlA {
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public int g;
    public PoiDcdProductItem h;
    public PoiBundle i;

    private final ImageView getMArrow() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mArrow>(...)");
        return (ImageView) value;
    }

    private final RecyclerView getMProductList() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mProductList>(...)");
        return (RecyclerView) value;
    }

    private final DuxTextView getMTitle() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mTitle>(...)");
        return (DuxTextView) value;
    }

    private final ScrollToOpenLayout getScrollToOpen() {
        return (ScrollToOpenLayout) this.e.getValue();
    }

    private final DuxTextView getTextView3() {
        return (DuxTextView) this.f.getValue();
    }

    @Override // X.InterfaceC1220610hlA
    public final void LJII() {
        if (this.h != null) {
            LIZIZ("slide_left");
        }
    }

    private final int getSize() {
        PoiProductInfo poiProductInfo;
        List<PoiProduct> list;
        PoiDcdProductItem poiDcdProductItem = this.h;
        if (poiDcdProductItem != null && (poiProductInfo = poiDcdProductItem.productInfo) != null && (list = poiProductInfo.products) != null) {
            return list.size();
        }
        return 0;
    }

    @Override // com.bytedance.locallife.dito.baseview.RoundLinearLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.poi.con.com3.v.dcd.PoiExpDcdProductWidget", "com_bytedance_locallife_poi_poidetail_container_component_view_dcd_PoiExpDcdProductWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1908690zey(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2d30, this);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060226));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 208));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 207));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 206));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 209));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 210));
    }

    public final void LIZIZ(String str) {
        PoiDcdProductItem poiDcdProductItem;
        PoiProductInfo poiProductInfo;
        String str2;
        String spSource;
        String str3;
        PoiProductInfo poiProductInfo2;
        PoiBundle poiBundle = this.i;
        if (poiBundle != null && (poiDcdProductItem = this.h) != null && (poiProductInfo = poiDcdProductItem.productInfo) != null && !poiProductInfo.isMoreUrlEmpty()) {
            String str4 = null;
            if (poiBundle.isFromLive) {
                C1909230zfq c1909230zfq = new C1909230zfq();
                c1909230zfq.LJ("page_type", "half_screen");
                c1909230zfq.LJ("anchor_id", poiBundle.anchorId);
                c1909230zfq.LJ("room_id", poiBundle.roomId);
                PoiDcdProductItem poiDcdProductItem2 = this.h;
                if (poiDcdProductItem2 == null || (poiProductInfo2 = poiDcdProductItem2.productInfo) == null || (str3 = poiProductInfo2.supplierId) == null) {
                    str3 = "";
                }
                c1909230zfq.LJ("supplier_id", str3);
                c1909230zfq.LJ("enter_from", "live");
                c1909230zfq.LJ("enter_method", str);
                c1909230zfq.LJ("poi_id", poiBundle.poiId);
                c1909230zfq.LJ("content_type", "home_stay");
                PoiBundle poiBundle2 = this.i;
                if (poiBundle2 != null) {
                    str4 = poiBundle2.awemeid;
                }
                c1909230zfq.LJ("video_id", str4);
                C1908660zev.LIZIZ(poiBundle, "project_click_more", c1909230zfq);
            } else {
                C1909230zfq c1909230zfq2 = new C1909230zfq();
                c1909230zfq2.LJ("enter_from", "poi_page");
                c1909230zfq2.LJ("enter_method", str);
                PoiDcdProductItem poiDcdProductItem3 = this.h;
                if (poiDcdProductItem3 != null) {
                    str2 = poiDcdProductItem3.poiId;
                } else {
                    str2 = null;
                }
                c1909230zfq2.LJ("poi_id", str2);
                PoiDcdProductItem poiDcdProductItem4 = this.h;
                if (poiDcdProductItem4 != null) {
                    spSource = poiDcdProductItem4.getSpSource();
                } else {
                    spSource = null;
                }
                c1909230zfq2.LJ("content_type", spSource);
                PoiBundle poiBundle3 = this.i;
                if (poiBundle3 != null) {
                    str4 = poiBundle3.awemeid;
                }
                c1909230zfq2.LJ("video_id", str4);
                C1908660zev.LIZIZ(poiBundle, "project_click_more", c1909230zfq2);
            }
            C1504110p8Q.LIZ(getContext(), poiProductInfo.getMoreUrl());
        }
    }

    public final void LIZ(PoiDcdProductItem poiDcdProductItem, final PoiBundle poiBundle) {
        if (this.h != null) {
            return;
        }
        this.i = poiBundle;
        this.h = poiDcdProductItem;
        final PoiProductInfo poiProductInfo = poiDcdProductItem.productInfo;
        if (poiProductInfo != null) {
            getMTitle().setText(poiProductInfo.title);
            if (!CollectionUtils.isEmpty(poiProductInfo.products)) {
                boolean z = !poiProductInfo.isMoreUrlEmpty();
                int size = poiProductInfo.getSize();
                if (z && size >= 5) {
                    getScrollToOpen().setOnScrollToEndListener(this);
                    getTextView3().setText(getContext().getString(R.string.__res_0x7f112fea));
                } else {
                    getScrollToOpen().setOnScrollToEndListener(null);
                    getTextView3().setText(getContext().getString(R.string.__res_0x7f11631a));
                }
                RecyclerView.Adapter<C980603lh> adapter = new RecyclerView.Adapter<C980603lh>(poiProductInfo, poiBundle) { // from class: X.0zex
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
                        View itemView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2d31, parent, false);
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        return new RecyclerView.ViewHolder(itemView) { // from class: X.03lh
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(itemView);
                                Intrinsics.checkNotNullParameter(itemView, "view");
                            }
                        };
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                        final PoiProduct poiProduct;
                        final String str;
                        String str2;
                        String str3;
                        String str4;
                        String str5;
                        Integer numValueOf;
                        String str6;
                        String str7;
                        String str8;
                        List<PoiProduct> list;
                        final C980603lh holder = (C980603lh) viewHolder;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        PoiProductInfo poiProductInfo2 = this.a;
                        String str9 = null;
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
                        final PoiBundle poiBundle2 = this.b;
                        holder.getClass();
                        boolean z2 = false;
                        if (poiProduct != null) {
                            PoiImageUrlModel poiImageUrlModel = poiProduct.imageUrl;
                            if (poiImageUrlModel != null) {
                                List<String> urlList = poiImageUrlModel.getUrlList();
                                if (urlList == null || (str8 = urlList.get(0)) == null) {
                                    str8 = "";
                                }
                                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str8);
                                lightenImageRequestBuilderLoad.with(holder.itemView.getContext());
                                lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txn));
                                lightenImageRequestBuilderLoad.display();
                            }
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txq)).setText(poiProduct.name);
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txp)).setText(poiProduct.price);
                            if (!TextUtils.isEmpty(poiProduct.onSale)) {
                                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txo);
                                textView.setVisibility(0);
                                textView.setText(poiProduct.onSale);
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txo).setVisibility(8);
                            }
                            C09FK.LIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txo), 12.0f);
                            C09FK.LIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txq), 12.0f);
                            C09FK.LIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.txp), 15.0f);
                            C09FK.LIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.umd), 10.0f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: X.0zew
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view);
                                    } else {
                                        OperateMonitor.onClick(view, ViewOnClickListenerC1908670zew.class.getName());
                                        LIZ(this, view);
                                    }
                                }

                                public static void LIZ(ViewOnClickListenerC1908670zew viewOnClickListenerC1908670zew, View view) {
                                    String url;
                                    String str10;
                                    String str11;
                                    String str12;
                                    String str13;
                                    PoiSpu poiSpu = poiProduct.detailInfo;
                                    String simpleName = null;
                                    if (poiSpu != null && !TextUtils.isEmpty(poiSpu.getUrl())) {
                                        Context context = holder.itemView.getContext();
                                        PoiSpu poiSpu2 = poiProduct.detailInfo;
                                        if (poiSpu2 != null) {
                                            url = poiSpu2.getUrl();
                                        } else {
                                            url = null;
                                        }
                                        C1504110p8Q.LIZ(context, url);
                                        C1909230zfq c1909230zfq = new C1909230zfq();
                                        c1909230zfq.LJ("enter_from", "poi_page");
                                        PoiBundle poiBundle3 = poiBundle2;
                                        if (poiBundle3 != null) {
                                            str10 = poiBundle3.previousEnterFrom;
                                        } else {
                                            str10 = null;
                                        }
                                        c1909230zfq.LJ("previous_enter_from", str10);
                                        c1909230zfq.LJ("product_id", poiProduct.extId);
                                        PoiBundle poiBundle4 = poiBundle2;
                                        if (poiBundle4 != null) {
                                            str11 = poiBundle4.poiId;
                                        } else {
                                            str11 = null;
                                        }
                                        c1909230zfq.LJ("poi_id", str11);
                                        PoiBundle poiBundle5 = poiBundle2;
                                        if (poiBundle5 != null) {
                                            str12 = poiBundle5.enterId;
                                        } else {
                                            str12 = null;
                                        }
                                        c1909230zfq.LJ("poi_enter_id", str12);
                                        c1909230zfq.LJ("content_type", str);
                                        PoiBundle poiBundle6 = poiBundle2;
                                        if (poiBundle6 != null) {
                                            str13 = poiBundle6.awemeid;
                                        } else {
                                            str13 = null;
                                        }
                                        c1909230zfq.LJ("video_id", str13);
                                        C980603lh c980603lh = holder;
                                        PoiProduct poiProduct2 = poiProduct;
                                        c980603lh.getClass();
                                        int i2 = poiProduct2.houseType;
                                        if (i2 != 1) {
                                            if (i2 == 2) {
                                                c1909230zfq.LIZLLL("house_type", "old");
                                            }
                                        } else {
                                            c1909230zfq.LIZLLL("house_type", "new");
                                        }
                                        C1908660zev.LIZIZ(poiBundle2, "project_click_card", c1909230zfq);
                                    }
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(viewOnClickListenerC1908670zew.toString());
                                            sb.append(',');
                                            if (view != null) {
                                                simpleName = view.getClass().getSimpleName();
                                            }
                                            sb.append(simpleName);
                                            sb.append(',');
                                            sb.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.lo.p.poi.con.com3.v.dcd.PoiExpDcdProductViewHolder$bind$2", "com_bytedance_locallife_poi_poidetail_container_component_view_dcd_PoiExpDcdProductViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                            TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.03lf
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    holder.itemView.getLayoutParams().width = (int) ((UIUtils.getScreenWidth(holder.itemView.getContext()) - UIUtils.dip2Px(holder.itemView.getContext(), 80.0f)) / 2);
                                    holder.itemView.requestLayout();
                                }
                            });
                        }
                        C1909230zfq c1909230zfq = new C1909230zfq();
                        PoiBundle poiBundle3 = this.b;
                        if (poiBundle3 != null) {
                            str2 = poiBundle3.previousEnterFrom;
                        } else {
                            str2 = null;
                        }
                        c1909230zfq.LJ("previous_enter_from", str2);
                        if (poiProduct != null) {
                            str3 = poiProduct.extId;
                        } else {
                            str3 = null;
                        }
                        c1909230zfq.LJ("product_id", str3);
                        PoiBundle poiBundle4 = this.b;
                        if (poiBundle4 != null) {
                            str4 = poiBundle4.poiId;
                        } else {
                            str4 = null;
                        }
                        c1909230zfq.LJ("poi_id", str4);
                        PoiBundle poiBundle5 = this.b;
                        if (poiBundle5 != null) {
                            str5 = poiBundle5.awemeid;
                        } else {
                            str5 = null;
                        }
                        c1909230zfq.LJ("video_id", str5);
                        if (poiProduct != null) {
                            numValueOf = Integer.valueOf(poiProduct.houseType);
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            if (numValueOf.intValue() == 1) {
                                c1909230zfq.LIZLLL("house_type", "new");
                            } else if (numValueOf.intValue() == 2) {
                                c1909230zfq.LIZLLL("house_type", "old");
                            }
                        }
                        PoiBundle poiBundle6 = this.b;
                        if (poiBundle6 != null && poiBundle6.isFromLive) {
                            z2 = true;
                        }
                        if (z2) {
                            c1909230zfq.LJ("page_type", "half_screen");
                            PoiBundle poiBundle7 = this.b;
                            if (poiBundle7 != null) {
                                str6 = poiBundle7.anchorId;
                            } else {
                                str6 = null;
                            }
                            c1909230zfq.LJ("anchor_id", str6);
                            PoiBundle poiBundle8 = this.b;
                            if (poiBundle8 != null) {
                                str7 = poiBundle8.roomId;
                            } else {
                                str7 = null;
                            }
                            c1909230zfq.LJ("room_id", str7);
                            PoiProductInfo poiProductInfo4 = this.a;
                            if (poiProductInfo4 != null) {
                                str9 = poiProductInfo4.supplierId;
                            }
                            c1909230zfq.LJ("supplier_id", str9);
                            c1909230zfq.LJ("enter_from", "live");
                            c1909230zfq.LIZLLL("content_type", "home_stay");
                        } else {
                            c1909230zfq.LJ("enter_from", "poi_page");
                            PoiProductInfo poiProductInfo5 = this.a;
                            if (poiProductInfo5 != null) {
                                str9 = poiProductInfo5.supplierSource;
                            }
                            c1909230zfq.LIZLLL("content_type", str9);
                        }
                        C1908660zev.LIZIZ(this.b, "project_card_show", c1909230zfq);
                    }
                };
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
                linearLayoutManager.setOrientation(0);
                getMProductList().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Si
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
                getMProductList().addOnScrollListener(new ASListenerS11S0200000_37(this, poiBundle, 1));
                getMProductList().setLayoutManager(linearLayoutManager);
                getMProductList().setAdapter(adapter);
            }
            ImageView mArrow = getMArrow();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mArrow, new ACListenerS16S0200000_2(mArrow, this, 246));
            DuxTextView mTitle = getMTitle();
            if (mTitle != null) {
                C09FK.LIZ(mTitle, 15.0f);
            }
        }
    }
}
