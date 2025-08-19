package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.PriceTextView;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAdGoodsInfo;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.widget.PriceWithExtraInfoTextView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875290YFg extends AbsSearchViewHolder {
    public static final /* synthetic */ int q = 0;
    public final int h;
    public final Function1<Integer, Unit> i;
    public final Function1<Integer, Unit> j;
    public final SmartImageView k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f2566m;
    public SearchCommodityAdGoodsInfo n;
    public int o;
    public int p;

    static {
        new C875300YFh();
    }

    public final void t2(int i) {
        float f;
        int i2;
        Context context = this.itemView.getContext();
        if (this.h == 1) {
            f = 90.0f;
        } else {
            f = 100.0f;
        }
        int iDip2Px = (int) UIUtils.dip2Px(context, f);
        if (this.h == 1) {
            i2 = 6;
        } else {
            i2 = 4;
        }
        if (i == 3) {
            iDip2Px = (int) (((UIUtils.getScreenWidth(this.itemView.getContext()) - (UIUtils.dip2Px(this.itemView.getContext(), 16.0f) * 2)) - (UIUtils.dip2Px(getContext(), 8.0f) * i2)) / 3);
        }
        this.itemView.getLayoutParams().width = iDip2Px;
        this.k.getLayoutParams().width = iDip2Px;
        this.k.getLayoutParams().height = iDip2Px;
    }

    public final void s2(SearchCommodityAdGoodsInfo commodity, int i) {
        String tag;
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        this.n = commodity;
        this.o = i;
        this.f2566m.setText(commodity.getTitle());
        if (StringUtilsKt.isNonNullOrEmpty(commodity.getTag())) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.w_5_res_0x7f0a9872);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.w_5_res_0x7f0a9872);
            if (textView != null) {
                if (Intrinsics.areEqual(commodity.getTag(), "讲解中")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("· ");
                    sb.append(commodity.getTag());
                    tag = StringBuilderCache.release(sb);
                } else {
                    tag = commodity.getTag();
                }
                textView.setText(tag);
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.w_5_res_0x7f0a9872);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        }
        if (commodity.getCoverUrl() != null) {
            ArrayList arrayList = new ArrayList();
            String coverUrl = commodity.getCoverUrl();
            Intrinsics.checkNotNull(coverUrl);
            arrayList.add(coverUrl);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(Uri.parse(commodity.getCoverUrl()).toString(), arrayList));
            lightenImageRequestBuilderLoad.callerId("SearchAdCommodityBrandGoodItemViewHolder");
            lightenImageRequestBuilderLoad.into(this.k);
            lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0YFj
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onRelease(Uri uri) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onStart(Uri uri, View view) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    C875290YFg c875290YFg = this.LIZIZ;
                    Function1<Integer, Unit> function1 = c875290YFg.j;
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(c875290YFg.o));
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    C875290YFg c875290YFg = this.LIZIZ;
                    c875290YFg.i.invoke(Integer.valueOf(c875290YFg.o));
                }
            });
        }
        Integer price = commodity.getPrice();
        if (price != null) {
            View view = this.l;
            if (view instanceof DmtTextView) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((char) 165);
                sb2.append(price.intValue() / 100);
                ((TextView) view).setText(StringBuilderCache.release(sb2));
                this.l.setVisibility(0);
            } else if (view instanceof PriceWithExtraInfoTextView) {
                ((PriceWithExtraInfoTextView) view).setTextTypeFace(C1189850gxY.LIZ(getContext(), LivePhotoEditExperiments.DEFAULT));
                ((PriceTextView) this.l).setPricePadding(1);
                ((PriceTextView) this.l).LIZJ(C938603ev.LIZ(1), C938603ev.LIZ(1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40000000"));
                ((PriceTextView) this.l).LJ(9.0f, 12.0f, 12.0f, price.intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.ConstTextInverse), true);
                ((PriceTextView) this.l).setNeedVerticalCenter(true);
                this.l.setBackgroundResource(R.drawable.__res_0x7f0853e4);
                this.l.setPadding(DuxUnitExtensionKt.dp2px(4), 0, DuxUnitExtensionKt.dp2px(4), 0);
                ((PriceWithExtraInfoTextView) this.l).LJIIIZ(0, DuxUnitExtensionKt.dp2px(2));
                ((PriceWithExtraInfoTextView) this.l).LJFF((int) DuxUnitExtensionKt.dp2px(0.5f));
                ((PriceWithExtraInfoTextView) this.l).LJIIIIZZ(10.0f, 10.0f);
                this.l.setVisibility(0);
            } else {
                view.setVisibility(8);
            }
        } else {
            this.l.setVisibility(8);
        }
        if (this.h == 2) {
            if (i == 0) {
                C1214150hak.LJI(this.itemView, (int) C938603ev.LIZ(12));
                return;
            } else {
                if (i != this.p - 1) {
                    return;
                }
                C1214150hak.LJII(this.itemView, (int) C938603ev.LIZ(12));
                return;
            }
        }
        if (i != this.p - 1) {
            return;
        }
        C1214150hak.LJII(this.itemView, (int) C938603ev.LIZ(8));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C875290YFg(View itemView, int i, Function2<? super SearchCommodityAdGoodsInfo, ? super Integer, Unit> onClick, Function1<? super Integer, Unit> onShow, Function1<? super Integer, Unit> function1) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        this.h = i;
        this.i = onShow;
        this.j = function1;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ejo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.k = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ejx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ej2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f2566m = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.o = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(this, onClick, 415));
        if (i == 2) {
            C0YN2.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 12, true, true, true, true);
            C0YN2.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w_5_res_0x7f0a9872), 2, true, true, true, true);
        }
    }
}
