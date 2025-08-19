package com.bytedance.android.ec.common.impl.sku.presenter;

import X.C0B57;
import X.C0D0O;
import X.C344050DUa;
import X.C348120De3;
import X.InterfaceC349230Dfq;
import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.log.SkuLog;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.presenter.ButtonOptimizePresenter;
import com.bytedance.android.ec.common.impl.sku.utils.ActivityCountDownTimer;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.api.LogPbData;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.model.sku.ButtonUIParam;
import com.bytedance.android.ec.model.sku.GradientInfo;
import com.bytedance.android.ec.model.sku.ImageObject;
import com.bytedance.android.ec.model.sku.OrderComponent;
import com.bytedance.android.ec.model.sku.Position;
import com.bytedance.android.ec.model.sku.SkuBottomButtons;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ButtonOptimizePresenter extends QFragmentPresenter {
    public SkuViewModel a;
    public boolean b;
    public boolean c;
    public Long d;
    public boolean e;
    public boolean f;
    public long g;
    public GradientDrawable h;
    public String i;
    public long j;
    public final Lazy k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        Lazy<ActivityCountDownTimer> lazy = ActivityCountDownTimer.LIZJ;
        C344050DUa.LIZ().LIZIZ();
    }

    public final void LLJZ() {
        getQuery().find(R.id.pr__res_0x7f0a68ed).view().setVisibility(0);
        Lazy<ActivityCountDownTimer> lazy = ActivityCountDownTimer.LIZJ;
        C344050DUa.LIZ().LIZIZ();
        C344050DUa.LIZ().LIZ(SystemClock.elapsedRealtime() / 1000, this.g / 1000, new SecKillCountDownTimer.CountDownTimerListener() { // from class: X.0DSx
            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onStart() {
            }

            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onFinish() {
                Long l = this.a.d;
                SkuViewModel skuViewModel = null;
                if (l != null && l.longValue() == 10) {
                    TextView textView = (TextView) this.a.getQuery().find(R.id.pr7).view();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, null);
                    textView.setEnabled(false);
                    textView.setAlpha(0.34f);
                    View view = this.a.getQuery().find(R.id.pr_).view();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
                    view.setAlpha(0.34f);
                    View view2 = this.a.getQuery().find(R.id._2_k_res_0x7f0abe20).view();
                    ButtonOptimizePresenter buttonOptimizePresenter = this.a;
                    TextView textView2 = (TextView) view2;
                    textView2.setVisibility(0);
                    textView2.setText(PluginResourcesKt.string(buttonOptimizePresenter.getQContext().context(), R.string.__res_0x7f11834c));
                    this.a.getQuery().find(R.id._2_l_res_0x7f0abe21).view().setVisibility(8);
                    this.a.getQuery().find(R.id._2_m_res_0x7f0abe22).view().setVisibility(8);
                    return;
                }
                Long l2 = this.a.d;
                if (l2 == null || l2.longValue() != 7) {
                    return;
                }
                View view3 = this.a.getQuery().find(R.id._2_i_res_0x7f0abe1e).view();
                ButtonOptimizePresenter buttonOptimizePresenter2 = this.a;
                TextView textView3 = (TextView) view3;
                SkuViewModel skuViewModel2 = buttonOptimizePresenter2.a;
                if (skuViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel2 = null;
                }
                if (!skuViewModel2.b.getAddShopCart()) {
                    SkuViewModel skuViewModel3 = buttonOptimizePresenter2.a;
                    if (skuViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        skuViewModel = skuViewModel3;
                    }
                    if (!skuViewModel.b.isFromCartOrInsurance()) {
                        textView3.setText(PluginResourcesKt.string(buttonOptimizePresenter2.getQContext().context(), R.string.__res_0x7f11825b));
                    }
                }
                this.a.getQuery().find(R.id.pr__res_0x7f0a68ed).view().setVisibility(8);
            }

            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onTick(long j) {
                UICountDown countDown = UICountDown.Companion.getCountDown(this.a.getQContext().context(), j, false);
                Long l = this.a.d;
                if (l != null && l.longValue() == 10) {
                    if (countDown.getDay() > 0) {
                        TextView textView = (TextView) this.a.getQuery().find(R.id._2_k_res_0x7f0abe20).view();
                        textView.setVisibility(0);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(countDown.getDay());
                        sb.append((char) 22825);
                        textView.setText(StringBuilderCache.release(sb));
                        View view = this.a.getQuery().find(R.id._2_l_res_0x7f0abe21).view();
                        ButtonOptimizePresenter buttonOptimizePresenter = this.a;
                        TextView textView2 = (TextView) view;
                        textView2.setVisibility(0);
                        textView2.setText(PluginResourcesKt.string(buttonOptimizePresenter.getQContext().context(), R.string.__res_0x7f118318, countDown.getHourString(), countDown.getMinuteString(), countDown.getSecondString()));
                        TextView textView3 = (TextView) this.a.getQuery().find(R.id._2_m_res_0x7f0abe22).view();
                        textView3.setVisibility(0);
                        textView3.setText("后结束");
                        return;
                    }
                    View view2 = this.a.getQuery().find(R.id._2_k_res_0x7f0abe20).view();
                    ButtonOptimizePresenter buttonOptimizePresenter2 = this.a;
                    TextView textView4 = (TextView) view2;
                    textView4.setVisibility(0);
                    textView4.setText(PluginResourcesKt.string(buttonOptimizePresenter2.getQContext().context(), R.string.__res_0x7f118318, countDown.getHourString(), countDown.getMinuteString(), countDown.getSecondString()));
                    TextView textView5 = (TextView) this.a.getQuery().find(R.id._2_l_res_0x7f0abe21).view();
                    textView5.setVisibility(0);
                    textView5.setText("后结束");
                    this.a.getQuery().find(R.id._2_m_res_0x7f0abe22).view().setVisibility(8);
                    return;
                }
                Long l2 = this.a.d;
                if (l2 == null || l2.longValue() != 7) {
                    return;
                }
                TextView textView6 = (TextView) this.a.getQuery().find(R.id._2_k_res_0x7f0abe20).view();
                textView6.setVisibility(0);
                textView6.setText("距活动结束");
                View view3 = this.a.getQuery().find(R.id._2_l_res_0x7f0abe21).view();
                ButtonOptimizePresenter buttonOptimizePresenter3 = this.a;
                TextView textView7 = (TextView) view3;
                textView7.setVisibility(0);
                textView7.setText(PluginResourcesKt.string(buttonOptimizePresenter3.getQContext().context(), R.string.__res_0x7f118318, countDown.getHourString(), countDown.getMinuteString(), countDown.getSecondString()));
                this.a.getQuery().find(R.id._2_m_res_0x7f0abe22).view().setVisibility(8);
            }
        });
    }

    public final Pair<String, String>[] LLJJL() {
        Long lValueOf;
        Long discountPrice;
        Long lValueOf2;
        String imprId;
        LogPbData logPb;
        Pair<String, String>[] pairArr = new Pair[5];
        SkuViewModel skuViewModel = this.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuInfoVO value = skuViewModel.a.getValue();
        if (value != null) {
            lValueOf = Long.valueOf(value.getMinPrice());
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("effective_min_price", String.valueOf(lValueOf));
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel3 = null;
        }
        SkuInfoVO value2 = skuViewModel3.a.getValue();
        if (value2 != null) {
            discountPrice = value2.getDiscountPrice();
        } else {
            discountPrice = null;
        }
        pairArr[1] = TuplesKt.to("discount_min_price", String.valueOf(discountPrice));
        SkuViewModel skuViewModel4 = this.a;
        if (skuViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel4 = null;
        }
        SkuInfoVO value3 = skuViewModel4.a.getValue();
        if (value3 != null) {
            lValueOf2 = Long.valueOf(value3.getMarketPrice());
        } else {
            lValueOf2 = null;
        }
        pairArr[2] = TuplesKt.to("regular_price", String.valueOf(lValueOf2));
        SkuViewModel skuViewModel5 = this.a;
        if (skuViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel5 = null;
        }
        SkuInfoVO value4 = skuViewModel5.a.getValue();
        if (value4 != null && (logPb = value4.getLogPb()) != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        pairArr[3] = TuplesKt.to("log_id", imprId);
        SkuViewModel skuViewModel6 = this.a;
        if (skuViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel2 = skuViewModel6;
        }
        pairArr[4] = TuplesKt.to("sku_id", skuViewModel2.A);
        return pairArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLFZ() {
        /*
            Method dump skipped, instructions count: 789
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.presenter.ButtonOptimizePresenter.LLLFZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonOptimizePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS532S0200000_7(this, fragment, 3));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS532S0200000_7(this, fragment, 4));
    }

    public final void LLL(String str) {
        String entranceInfo;
        JSONObject jSONObjectLJFF;
        String strOptString;
        String strOptString2;
        String entranceInfo2;
        JSONObject jSONObjectLJFF2;
        String strOptString3;
        JSONObject jSONObjectLJFF3;
        String strOptString4;
        JSONObject jSONObjectLJFF4;
        SkuViewModel skuViewModel = this.a;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        ECAdLogExtra adLogExtra = skuViewModel.b.getAdLogExtra();
        if (adLogExtra == null || (strOptString = adLogExtra.getCreativeId()) == null) {
            SkuViewModel skuViewModel2 = this.a;
            if (skuViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel2 = null;
            }
            SkuParams skuParams = skuViewModel2.b;
            if (skuParams != null && (entranceInfo = skuParams.getEntranceInfo()) != null && (jSONObjectLJFF = C348120De3.LJFF(entranceInfo)) != null) {
                strOptString = jSONObjectLJFF.optString("creative_id");
            } else {
                return;
            }
        }
        if (strOptString != null) {
            IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
            SkuViewModel skuViewModel3 = this.a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel3 = null;
            }
            ECAdLogExtra adLogExtra2 = skuViewModel3.b.getAdLogExtra();
            if (adLogExtra2 == null || (strOptString2 = adLogExtra2.getLogExtra()) == null) {
                SkuViewModel skuViewModel4 = this.a;
                if (skuViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel4 = null;
                }
                SkuParams skuParams2 = skuViewModel4.b;
                if (skuParams2 != null && (entranceInfo2 = skuParams2.getEntranceInfo()) != null && (jSONObjectLJFF2 = C348120De3.LJFF(entranceInfo2)) != null) {
                    strOptString2 = jSONObjectLJFF2.optString("log_extra");
                } else {
                    strOptString2 = null;
                }
            }
            Pair[] pairArr = new Pair[6];
            SkuViewModel skuViewModel5 = this.a;
            if (skuViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel5 = null;
            }
            String sourcePage = skuViewModel5.b.getSourcePage();
            String str2 = "";
            if (sourcePage == null) {
                sourcePage = "";
            }
            pairArr[0] = TuplesKt.to("enter_from", sourcePage);
            SkuViewModel skuViewModel6 = this.a;
            if (skuViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel6 = null;
            }
            String shopId = skuViewModel6.b.getShopId();
            if (shopId == null) {
                shopId = "";
            }
            pairArr[1] = TuplesKt.to("shop_id", shopId);
            SkuViewModel skuViewModel7 = this.a;
            if (skuViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel7 = null;
            }
            String productId = skuViewModel7.b.getProductId();
            if (productId == null) {
                productId = "";
            }
            pairArr[2] = TuplesKt.to("product_id", productId);
            SkuViewModel skuViewModel8 = this.a;
            if (skuViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel8 = null;
            }
            String roomId = skuViewModel8.b.getRoomId();
            if (roomId == null) {
                roomId = "";
            }
            pairArr[3] = TuplesKt.to("room_id", roomId);
            SkuViewModel skuViewModel9 = this.a;
            if (skuViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel9 = null;
            }
            String entranceInfo3 = skuViewModel9.b.getEntranceInfo();
            if (entranceInfo3 == null || (jSONObjectLJFF4 = C348120De3.LJFF(entranceInfo3)) == null || (strOptString3 = jSONObjectLJFF4.optString("search_id")) == null) {
                strOptString3 = "";
            }
            pairArr[4] = TuplesKt.to("search_id", strOptString3);
            SkuViewModel skuViewModel10 = this.a;
            if (skuViewModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel10 = null;
            }
            String entranceInfo4 = skuViewModel10.b.getEntranceInfo();
            if (entranceInfo4 != null && (jSONObjectLJFF3 = C348120De3.LJFF(entranceInfo4)) != null && (strOptString4 = jSONObjectLJFF3.optString("search_keyword")) != null) {
                str2 = strOptString4;
            }
            pairArr[5] = TuplesKt.to("search_keyword", str2);
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (Intrinsics.areEqual(str, "buy")) {
                mapMutableMapOf.put("position", "spu_faceplate");
                if (iEShoppingHostService != null) {
                    iEShoppingHostService.postAdEvent("product_detail_ad", "click_buy_right_now", "button", strOptString, strOptString2, mapMutableMapOf, null, null);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(str, "cart") || iEShoppingHostService == null) {
                return;
            }
            iEShoppingHostService.postAdEvent("product_detail_ad", "add_to_cart", "button", strOptString, strOptString2, mapMutableMapOf, null, null);
        }
    }

    public final void LLJLLL(List<SkuBottomButtons> list) {
        GradientInfo gradientInfo;
        List<String> urlList;
        String str;
        List<String> urlList2;
        String str2;
        GradientInfo gradientInfo2;
        if (list != null) {
            for (SkuBottomButtons skuBottomButtons : list) {
                if (list.size() == 1) {
                    getQuery().find(R.id.dsj).view().setVisibility(0);
                    ((TextView) getQuery().find(R.id._2_i_res_0x7f0abe1e).view()).setText(skuBottomButtons.getText());
                    getQuery().find(R.id.pr_).view().setEnabled(!skuBottomButtons.isGray());
                    getQuery().find(R.id.pr_).view().setTag(Integer.valueOf(skuBottomButtons.getButtonType()));
                    getQuery().find(R.id.pr7).view().setVisibility(8);
                    SimpleDraweeView simpleDraweeView = (SimpleDraweeView) getQuery().find(R.id.w0a).view();
                    ImageObject icon = skuBottomButtons.getIcon();
                    if (icon != null && (urlList = icon.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null && str.length() > 0) {
                        simpleDraweeView.setVisibility(0);
                        simpleDraweeView.setImageURI(str);
                    } else {
                        simpleDraweeView.setVisibility(8);
                    }
                    ButtonUIParam displayStatus = skuBottomButtons.getDisplayStatus();
                    if (displayStatus != null && (gradientInfo = displayStatus.getGradientInfo()) != null) {
                        this.h = LLLFF(gradientInfo, list.size());
                        getQuery().find(R.id.pr_).view().setBackgroundDrawable(this.h);
                    }
                    if (skuBottomButtons.isGray()) {
                        getQuery().find(R.id.pr_).view().setAlpha(0.34f);
                    } else {
                        getQuery().find(R.id.pr_).view().setAlpha(1.0f);
                    }
                } else if (skuBottomButtons.getButtonType() != 2 && skuBottomButtons.getButtonType() != 5) {
                    if (skuBottomButtons.getButtonType() == 1 || skuBottomButtons.getButtonType() == 3 || skuBottomButtons.getButtonType() == 6 || skuBottomButtons.getButtonType() == 7) {
                        getQuery().find(R.id.dsj).view().setVisibility(0);
                        ((TextView) getQuery().find(R.id._2_i_res_0x7f0abe1e).view()).setText(skuBottomButtons.getText());
                        getQuery().find(R.id.pr_).view().setEnabled(!skuBottomButtons.isGray());
                        if (skuBottomButtons.isGray()) {
                            getQuery().find(R.id.pr_).view().setAlpha(0.34f);
                        } else {
                            getQuery().find(R.id.pr_).view().setAlpha(1.0f);
                        }
                        getQuery().find(R.id.pr_).view().setTag(Integer.valueOf(skuBottomButtons.getButtonType()));
                        ButtonUIParam displayStatus2 = skuBottomButtons.getDisplayStatus();
                        if (displayStatus2 != null && (gradientInfo2 = displayStatus2.getGradientInfo()) != null) {
                            this.h = LLLFF(gradientInfo2, list.size());
                            getQuery().find(R.id.pr_).view().setBackgroundDrawable(this.h);
                        }
                        SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) getQuery().find(R.id.w0a).view();
                        ImageObject icon2 = skuBottomButtons.getIcon();
                        if (icon2 != null && (urlList2 = icon2.getUrlList()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) != null) {
                            if (str2.length() > 0) {
                                simpleDraweeView2.setVisibility(0);
                                simpleDraweeView2.setImageURI(str2);
                            } else {
                                simpleDraweeView2.setVisibility(8);
                            }
                        } else {
                            simpleDraweeView2.setVisibility(8);
                        }
                    }
                } else {
                    getQuery().find(R.id.pr7).view().setVisibility(0);
                    ((TextView) getQuery().find(R.id.pr7).view()).setText(skuBottomButtons.getText());
                    ((TextView) getQuery().find(R.id.pr7).view()).setEnabled(!skuBottomButtons.isGray());
                    if (skuBottomButtons.isGray()) {
                        getQuery().find(R.id.pr7).view().setAlpha(0.34f);
                    } else {
                        getQuery().find(R.id.pr7).view().setAlpha(1.0f);
                    }
                    getQuery().find(R.id.pr7).view().setTag(Integer.valueOf(skuBottomButtons.getButtonType()));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x035d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLI(com.bytedance.android.ec.model.sku.ButtonTipComponent r16) {
        /*
            Method dump skipped, instructions count: 942
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.presenter.ButtonOptimizePresenter.LLLI(com.bytedance.android.ec.model.sku.ButtonTipComponent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02af  */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r14) {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.presenter.ButtonOptimizePresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public final void LLLFFI(String str) {
        String strOptString;
        Object obj;
        SkuViewModel skuViewModel = this.a;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuParams skuParams = skuViewModel.b;
        String entranceInfo = skuParams.getEntranceInfo();
        String str2 = "";
        String str3 = ProfileManager.VERSION;
        if (entranceInfo == null) {
            strOptString = "";
        } else {
            try {
                JSONObject jSONObject = new JSONObject(entranceInfo);
                String strOptString2 = jSONObject.optString("carrier_source", "");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                strOptString = jSONObject.optString("previous_page", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                str2 = strOptString2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.pre.but1", "sencon13e", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        String str4 = skuParams.getEventParams().get("new_source_type");
        if (!skuParams.isFromMatchPurchase()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        if (Intrinsics.areEqual(str4, "product_flow_page") && skuParams.isFromPlayback()) {
            if (Intrinsics.areEqual(str2, "product_ranking_homepage")) {
                SkuViewModel skuViewModel2 = this.a;
                if (skuViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel2 = null;
                }
                SpreadBuilder spreadBuilder = new SpreadBuilder(14);
                SkuViewModel skuViewModel3 = this.a;
                if (skuViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel3 = null;
                }
                spreadBuilder.add(TuplesKt.to("coupon_id", skuViewModel3.b1));
                SkuViewModel skuViewModel4 = this.a;
                if (skuViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel4 = null;
                }
                spreadBuilder.add(TuplesKt.to("combo_id", skuViewModel4.y));
                spreadBuilder.add(TuplesKt.to("new_source_type", str4));
                spreadBuilder.add(TuplesKt.to("product_detail_reply", ProfileManager.VERSION));
                spreadBuilder.add(TuplesKt.to("previous_page", strOptString));
                spreadBuilder.add(TuplesKt.to("is_matching_product", obj));
                SkuViewModel skuViewModel5 = this.a;
                if (skuViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel5 = null;
                }
                spreadBuilder.add(TuplesKt.to("recommend_fxh_method", skuViewModel5.Q));
                SkuViewModel skuViewModel6 = this.a;
                if (skuViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel6 = null;
                }
                spreadBuilder.add(TuplesKt.to("fxh_method_list", ArraysKt___ArraysKt.joinToString$default(CollectionsKt___CollectionsKt.toIntArray(skuViewModel6.f5290O), (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
                SkuViewModel skuViewModel7 = this.a;
                if (skuViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel7 = null;
                }
                spreadBuilder.add(TuplesKt.to("fxh_method", skuViewModel7.S));
                spreadBuilder.add(TuplesKt.to("button_status", str));
                SkuViewModel skuViewModel8 = this.a;
                if (skuViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel8 = null;
                }
                if (!skuViewModel8.o4) {
                    str3 = "0";
                }
                spreadBuilder.add(TuplesKt.to("select_trade_in", str3));
                SkuViewModel skuViewModel9 = this.a;
                if (skuViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel9 = null;
                }
                spreadBuilder.add(TuplesKt.to("trade_benefit_id", skuViewModel9.p4));
                SkuViewModel skuViewModel10 = this.a;
                if (skuViewModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel10 = null;
                }
                spreadBuilder.add(TuplesKt.to("trade_benefit_text", skuViewModel10.q4));
                spreadBuilder.addSpread(LLJJL());
                SkuViewModel.hl1(skuViewModel2, "confirm_product_params", (Pair[]) spreadBuilder.toArray(new Pair[spreadBuilder.size()]), "a1.b5267.c7323.d7439", PageFinder.via(getFragment()), null, 16);
                return;
            }
            SkuViewModel skuViewModel11 = this.a;
            if (skuViewModel11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel11 = null;
            }
            SpreadBuilder spreadBuilder2 = new SpreadBuilder(13);
            SkuViewModel skuViewModel12 = this.a;
            if (skuViewModel12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel12 = null;
            }
            spreadBuilder2.add(TuplesKt.to("coupon_id", skuViewModel12.b1));
            SkuViewModel skuViewModel13 = this.a;
            if (skuViewModel13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel13 = null;
            }
            spreadBuilder2.add(TuplesKt.to("combo_id", skuViewModel13.y));
            spreadBuilder2.add(TuplesKt.to("new_source_type", str4));
            spreadBuilder2.add(TuplesKt.to("product_detail_reply", ProfileManager.VERSION));
            spreadBuilder2.add(TuplesKt.to("is_matching_product", obj));
            spreadBuilder2.addSpread(LLJJL());
            SkuViewModel skuViewModel14 = this.a;
            if (skuViewModel14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel14 = null;
            }
            spreadBuilder2.add(TuplesKt.to("recommend_fxh_method", skuViewModel14.Q));
            SkuViewModel skuViewModel15 = this.a;
            if (skuViewModel15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel15 = null;
            }
            spreadBuilder2.add(TuplesKt.to("fxh_method_list", ArraysKt___ArraysKt.joinToString$default(CollectionsKt___CollectionsKt.toIntArray(skuViewModel15.f5290O), (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
            spreadBuilder2.add(TuplesKt.to("button_status", str));
            SkuViewModel skuViewModel16 = this.a;
            if (skuViewModel16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel16 = null;
            }
            spreadBuilder2.add(TuplesKt.to("fxh_method", skuViewModel16.S));
            SkuViewModel skuViewModel17 = this.a;
            if (skuViewModel17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel17 = null;
            }
            if (!skuViewModel17.o4) {
                str3 = "0";
            }
            spreadBuilder2.add(TuplesKt.to("select_trade_in", str3));
            SkuViewModel skuViewModel18 = this.a;
            if (skuViewModel18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel18 = null;
            }
            spreadBuilder2.add(TuplesKt.to("trade_benefit_id", skuViewModel18.p4));
            SkuViewModel skuViewModel19 = this.a;
            if (skuViewModel19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel19 = null;
            }
            spreadBuilder2.add(TuplesKt.to("trade_benefit_text", skuViewModel19.q4));
            SkuViewModel.hl1(skuViewModel11, "confirm_product_params", (Pair[]) spreadBuilder2.toArray(new Pair[spreadBuilder2.size()]), "a1.b5267.c7323.d7439", PageFinder.via(getFragment()), null, 16);
            return;
        }
        if (Intrinsics.areEqual(str2, "product_ranking_homepage")) {
            SkuViewModel skuViewModel20 = this.a;
            if (skuViewModel20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel20 = null;
            }
            SpreadBuilder spreadBuilder3 = new SpreadBuilder(12);
            SkuViewModel skuViewModel21 = this.a;
            if (skuViewModel21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel21 = null;
            }
            spreadBuilder3.add(TuplesKt.to("coupon_id", skuViewModel21.b1));
            SkuViewModel skuViewModel22 = this.a;
            if (skuViewModel22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel22 = null;
            }
            spreadBuilder3.add(TuplesKt.to("combo_id", skuViewModel22.y));
            spreadBuilder3.add(TuplesKt.to("previous_page", strOptString));
            spreadBuilder3.add(TuplesKt.to("is_matching_product", obj));
            spreadBuilder3.addSpread(LLJJL());
            SkuViewModel skuViewModel23 = this.a;
            if (skuViewModel23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel23 = null;
            }
            spreadBuilder3.add(TuplesKt.to("recommend_fxh_method", skuViewModel23.Q));
            SkuViewModel skuViewModel24 = this.a;
            if (skuViewModel24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel24 = null;
            }
            spreadBuilder3.add(TuplesKt.to("fxh_method_list", ArraysKt___ArraysKt.joinToString$default(CollectionsKt___CollectionsKt.toIntArray(skuViewModel24.f5290O), (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
            spreadBuilder3.add(TuplesKt.to("button_status", str));
            SkuViewModel skuViewModel25 = this.a;
            if (skuViewModel25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel25 = null;
            }
            spreadBuilder3.add(TuplesKt.to("fxh_method", skuViewModel25.S));
            SkuViewModel skuViewModel26 = this.a;
            if (skuViewModel26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel26 = null;
            }
            if (!skuViewModel26.o4) {
                str3 = "0";
            }
            spreadBuilder3.add(TuplesKt.to("select_trade_in", str3));
            SkuViewModel skuViewModel27 = this.a;
            if (skuViewModel27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel27 = null;
            }
            spreadBuilder3.add(TuplesKt.to("trade_benefit_id", skuViewModel27.p4));
            SkuViewModel skuViewModel28 = this.a;
            if (skuViewModel28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel28 = null;
            }
            spreadBuilder3.add(TuplesKt.to("trade_benefit_text", skuViewModel28.q4));
            SkuViewModel.hl1(skuViewModel20, "confirm_product_params", (Pair[]) spreadBuilder3.toArray(new Pair[spreadBuilder3.size()]), "a1.b5267.c7323.d7439", PageFinder.via(getFragment()), null, 16);
            return;
        }
        SkuViewModel skuViewModel29 = this.a;
        if (skuViewModel29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel29 = null;
        }
        SpreadBuilder spreadBuilder4 = new SpreadBuilder(11);
        SkuViewModel skuViewModel30 = this.a;
        if (skuViewModel30 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel30 = null;
        }
        spreadBuilder4.add(TuplesKt.to("coupon_id", skuViewModel30.b1));
        SkuViewModel skuViewModel31 = this.a;
        if (skuViewModel31 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel31 = null;
        }
        spreadBuilder4.add(TuplesKt.to("combo_id", skuViewModel31.y));
        spreadBuilder4.add(TuplesKt.to("is_matching_product", obj));
        spreadBuilder4.addSpread(LLJJL());
        SkuViewModel skuViewModel32 = this.a;
        if (skuViewModel32 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel32 = null;
        }
        spreadBuilder4.add(TuplesKt.to("recommend_fxh_method", skuViewModel32.Q));
        SkuViewModel skuViewModel33 = this.a;
        if (skuViewModel33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel33 = null;
        }
        spreadBuilder4.add(TuplesKt.to("fxh_method_list", ArraysKt___ArraysKt.joinToString$default(CollectionsKt___CollectionsKt.toIntArray(skuViewModel33.f5290O), (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
        spreadBuilder4.add(TuplesKt.to("button_status", str));
        SkuViewModel skuViewModel34 = this.a;
        if (skuViewModel34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel34 = null;
        }
        spreadBuilder4.add(TuplesKt.to("fxh_method", skuViewModel34.S));
        SkuViewModel skuViewModel35 = this.a;
        if (skuViewModel35 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel35 = null;
        }
        if (!skuViewModel35.o4) {
            str3 = "0";
        }
        spreadBuilder4.add(TuplesKt.to("select_trade_in", str3));
        SkuViewModel skuViewModel36 = this.a;
        if (skuViewModel36 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel36 = null;
        }
        spreadBuilder4.add(TuplesKt.to("trade_benefit_id", skuViewModel36.p4));
        SkuViewModel skuViewModel37 = this.a;
        if (skuViewModel37 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel37 = null;
        }
        spreadBuilder4.add(TuplesKt.to("trade_benefit_text", skuViewModel37.q4));
        SkuViewModel.hl1(skuViewModel29, "confirm_product_params", (Pair[]) spreadBuilder4.toArray(new Pair[spreadBuilder4.size()]), "a1.b5267.c7323.d7439", PageFinder.via(getFragment()), null, 16);
    }

    public static GradientDrawable LLLFF(GradientInfo gradientInfo, int i) {
        double y;
        double x;
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (i > 1) {
            gradientDrawable.setCornerRadii(new float[]{DimensUtilKt.getDpFloat(0), DimensUtilKt.getDpFloat(0), DimensUtilKt.getDpFloat(8), DimensUtilKt.getDpFloat(8), DimensUtilKt.getDpFloat(8), DimensUtilKt.getDpFloat(8), DimensUtilKt.getDpFloat(0), DimensUtilKt.getDpFloat(0)});
        } else {
            gradientDrawable.setCornerRadius(DimensUtilKt.getDpFloat(8));
        }
        ArrayList arrayList = new ArrayList();
        List<String> colors = gradientInfo.getColors();
        if (colors != null) {
            for (String str : colors) {
                ECColorUtils.INSTANCE.getClass();
                Integer numLIZIZ = ECColorUtils.LIZIZ(str);
                if (numLIZIZ != null) {
                    arrayList.add(Integer.valueOf(numLIZIZ.intValue()));
                }
            }
        }
        gradientDrawable.setColors(CollectionsKt___CollectionsKt.toIntArray(arrayList));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        Intrinsics.checkNotNullParameter(orientation, "default");
        Position startPosition = gradientInfo.getStartPosition();
        Position endPosition = gradientInfo.getEndPosition();
        if (startPosition != null && endPosition != null) {
            y = endPosition.getY() - startPosition.getY();
            x = endPosition.getX() - startPosition.getX();
        } else {
            y = 0.0d;
            x = 0.0d;
        }
        double degrees = Math.toDegrees(Math.atan2(y, x));
        if (degrees < 0.0d) {
            degrees += 360.0d;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(((int) (degrees % 360)) / 45) * 45;
        if (iRoundToInt != 0) {
            if (iRoundToInt != 45) {
                if (iRoundToInt != 90) {
                    if (iRoundToInt != 135) {
                        if (iRoundToInt != 180) {
                            if (iRoundToInt != 225) {
                                if (iRoundToInt != 270) {
                                    if (iRoundToInt == 315) {
                                        orientation = GradientDrawable.Orientation.TL_BR;
                                    }
                                } else {
                                    orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                }
                            } else {
                                orientation = GradientDrawable.Orientation.TR_BL;
                            }
                        } else {
                            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                        }
                    } else {
                        orientation = GradientDrawable.Orientation.BR_TL;
                    }
                } else {
                    orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                }
            } else {
                orientation = GradientDrawable.Orientation.BL_TR;
            }
        } else {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        }
        gradientDrawable.setOrientation(orientation);
        return gradientDrawable;
    }

    public final void LLJLIL(IChainMonitor iChainMonitor, String str, boolean z) throws JSONException {
        String orderUrl;
        OrderComponent orderComponent;
        SkuViewModel skuViewModel = this.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuInfoVO value = skuViewModel.a.getValue();
        if (value != null && (orderComponent = value.getOrderComponent()) != null) {
            orderUrl = orderComponent.getOrderUrl();
            if (orderUrl != null) {
                SkuViewModel skuViewModel3 = this.a;
                if (skuViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel3 = null;
                }
                if (skuViewModel3.b.isLiveSkuCheck()) {
                    SkuViewModel skuViewModel4 = this.a;
                    if (skuViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        skuViewModel2 = skuViewModel4;
                    }
                    skuViewModel2.H0 = 0;
                }
                LLJLILLLLZIIL(z, orderUrl, iChainMonitor, str);
                return;
            }
        } else {
            orderUrl = null;
        }
        LLJLILLLLZIIL(z, "", iChainMonitor, str);
        Lazy lazy = SkuLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finalOrderUrl is null: ");
        sb.append(orderUrl);
        SkuLog.LIZ("ButtonOptimizePresenter", StringBuilderCache.release(sb));
    }

    public final boolean LLJZIJLIL(final String str, final String str2, String str3, IChainMonitor iChainMonitor) {
        InterfaceC349230Dfq interfaceC349230Dfq;
        IEShoppingService iEShoppingService;
        IECBuyNowService buyNowService;
        IECBuyNowService buyNowService2;
        SkuViewModel skuViewModel = this.a;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        if (skuViewModel.b.isLiveSkuCheck()) {
            final SkuViewModel skuViewModel2 = this.a;
            if (skuViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel2 = null;
            }
            interfaceC349230Dfq = new InterfaceC349230Dfq(str2, skuViewModel2) { // from class: X.0DdS
                public final SkuViewModel LIZ;
                public final IOrderSchema LIZIZ;

                @Override // X.InterfaceC349230Dfq
                public final IOrderSchema getOrderSchema() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC349230Dfq
                public final boolean isNativeBuyNow() {
                    IOrderSchema iOrderSchema = this.LIZIZ;
                    if (iOrderSchema == null || !iOrderSchema.isNativeBuyNow()) {
                        return false;
                    }
                    return true;
                }

                /* JADX WARN: Removed duplicated region for block: B:81:0x01f0  */
                @Override // X.InterfaceC349230Dfq
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 565
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C347750DdS.LIZ():void");
                }

                {
                    IOrderSchema iOrderSchemaConvertToOrderSchema;
                    Intrinsics.checkNotNullParameter(str2, "originUrl");
                    Intrinsics.checkNotNullParameter(skuViewModel2, "viewModel");
                    this.LIZ = skuViewModel2;
                    new EntranceInfoScene("sku", "orderUrl");
                    IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
                    if (iECCommonService != null) {
                        iOrderSchemaConvertToOrderSchema = iECCommonService.convertToOrderSchema(str2, new EntranceInfoScene("sku", "orderUrl"));
                    } else {
                        iOrderSchemaConvertToOrderSchema = null;
                    }
                    this.LIZIZ = iOrderSchemaConvertToOrderSchema;
                }
            };
        } else {
            final SkuViewModel skuViewModel3 = this.a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel3 = null;
            }
            interfaceC349230Dfq = new InterfaceC349230Dfq(str, skuViewModel3) { // from class: X.0DdO
                public final SkuViewModel LIZ;
                public final IOrderSchema LIZIZ;

                @Override // X.InterfaceC349230Dfq
                public final IOrderSchema getOrderSchema() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC349230Dfq
                public final boolean isNativeBuyNow() {
                    IOrderSchema iOrderSchema = this.LIZIZ;
                    if (iOrderSchema == null || !iOrderSchema.isNativeBuyNow()) {
                        return false;
                    }
                    return true;
                }

                /* JADX WARN: Removed duplicated region for block: B:82:0x0247  */
                @Override // X.InterfaceC349230Dfq
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 898
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C347710DdO.LIZ():void");
                }

                {
                    IOrderSchema iOrderSchemaConvertToOrderSchema;
                    Intrinsics.checkNotNullParameter(str, "originUrl");
                    Intrinsics.checkNotNullParameter(skuViewModel3, "viewModel");
                    this.LIZ = skuViewModel3;
                    new EntranceInfoScene("sku", "orderUrl");
                    IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
                    if (iECCommonService != null) {
                        iOrderSchemaConvertToOrderSchema = iECCommonService.convertToOrderSchema(str, new EntranceInfoScene("sku", "orderUrl"));
                    } else {
                        iOrderSchemaConvertToOrderSchema = null;
                    }
                    this.LIZIZ = iOrderSchemaConvertToOrderSchema;
                }
            };
        }
        IOrderSchema orderSchema = interfaceC349230Dfq.getOrderSchema();
        SkuViewModel skuViewModel4 = this.a;
        if (skuViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel4 = null;
        }
        if (skuViewModel4.b.isLiveSkuCheck()) {
            if (orderSchema != null) {
                C0D0O.LJ(orderSchema, getView(), new Pair[0]);
                orderSchema.replaceOrAppendParam("schema_diff_id", str3);
            }
        } else if (orderSchema != null) {
            C0D0O.LJ(orderSchema, getView(), new Pair[0]);
            orderSchema.replaceOrAppendParam("schema_diff_id", str3);
        }
        if (!interfaceC349230Dfq.isNativeBuyNow() || orderSchema == null) {
            return false;
        }
        interfaceC349230Dfq.LIZ();
        if (iChainMonitor != null) {
            IChainMonitor.DefaultImpls.addPoint$default(iChainMonitor, ChainPoint.CREATE_SCHEMA_END, null, 2, null);
            iChainMonitor.checkSchema(orderSchema);
            IEShoppingService iEShoppingService2 = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
            if (iEShoppingService2 != null && (buyNowService2 = iEShoppingService2.getBuyNowService()) != null) {
                buyNowService2.reportEnterSubmitOrders(orderSchema, "a1.b5267.c7323.d7439");
            }
        }
        Activity activityLIZIZ = C0B57.LIZIZ(getView());
        if (activityLIZIZ != null && (iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class)) != null && (buyNowService = iEShoppingService.getBuyNowService()) != null) {
            buyNowService.openBuyNowPage(activityLIZIZ, orderSchema);
            return true;
        }
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:84|(1:86)|87|(18:89|(1:91)|92|261|95|(1:97)|98|(1:100)|101|(1:105)|108|(4:115|(1:117)|118|(2:120|121))|122|(1:124)|125|(4:216|(1:218)|219|(1:(1:225)(1:226)))|131|(19:133|(1:137)|138|(1:140)|141|(8:160|(1:162)|163|(3:165|(1:167)|168)(3:212|(1:214)|215)|169|(1:171)|172|(8:211|(2:184|(1:186))(1:210)|187|(1:191)|192|(9:194|(1:196)|197|(1:199)|200|(1:202)|203|(1:205)|206)|207|(1:209))(11:174|(1:176)|177|(3:179|(1:181)|182)(0)|(0)(0)|187|(2:189|191)|192|(0)|207|(0)))(1:145)|146|(1:148)|149|(3:155|(1:157)|158)|159|269|227|(1:229)|230|(5:234|(1:236)|237|(1:239)(1:242)|240)|241|245|246)(1:271))(1:93)|94|92|261|95|(0)|98|(0)|101|(2:103|105)|108|(6:111|113|115|(0)|118|(0))|122|(0)|125|(5:127|216|(0)|219|(2:221|(0)(0))(0))(0)|131|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x021f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0220, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.e.com.im.sk.pre.but1", "buywitch", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01fe A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:95:0x01e7, B:97:0x01ed, B:98:0x01f1, B:100:0x01fe, B:101:0x0202, B:103:0x020a, B:105:0x0210), top: B:261:0x01e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:271:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0115 A[Catch: Exception -> 0x011b, TRY_LEAVE, TryCatch #2 {Exception -> 0x011b, blocks: (B:55:0x0115, B:52:0x0107, B:54:0x010f), top: B:267:0x0107 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b0 A[Catch: Exception -> 0x04bd, TRY_LEAVE, TryCatch #1 {Exception -> 0x04bd, blocks: (B:80:0x01a1, B:82:0x01a9, B:83:0x01b0), top: B:264:0x01a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ed A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:95:0x01e7, B:97:0x01ed, B:98:0x01f1, B:100:0x01fe, B:101:0x0202, B:103:0x020a, B:105:0x0210), top: B:261:0x01e7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LLJL(final com.bytedance.android.ec.common.impl.sku.presenter.ButtonOptimizePresenter r18, com.bytedance.android.shopping.data.api.IChainMonitor r19, final java.lang.String r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 1328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.presenter.ButtonOptimizePresenter.LLJL(com.bytedance.android.ec.common.impl.sku.presenter.ButtonOptimizePresenter, com.bytedance.android.shopping.data.api.IChainMonitor, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0215  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLILLLLZIIL(boolean r40, java.lang.String r41, com.bytedance.android.shopping.data.api.IChainMonitor r42, java.lang.String r43) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1174
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.presenter.ButtonOptimizePresenter.LLJLILLLLZIIL(boolean, java.lang.String, com.bytedance.android.shopping.data.api.IChainMonitor, java.lang.String):void");
    }
}
