package com.bytedance.android.ec.common.impl.sku.presenter;

import X.C028Z;
import X.C344050DUa;
import X.C348120De3;
import X.C348740Df3;
import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.log.SkuLog;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.presenter.ButtonPresenter;
import com.bytedance.android.ec.common.impl.sku.utils.ActivityCountDownTimer;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.api.LogPbData;
import com.bytedance.android.ec.model.response.ECCheckPayNotificationVO;
import com.bytedance.android.ec.model.sku.OrderComponent;
import com.bytedance.android.ec.model.sku.SkuBottomButtons;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ButtonPresenter extends QFragmentPresenter {
    public SkuViewModel a;
    public boolean b;
    public C348740Df3 c;
    public boolean d;
    public boolean e;
    public Long f;
    public boolean g;
    public boolean h;
    public long i;
    public final Lazy j;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Df3] */
    public final TickListener LLJLLL() {
        if (this.c == null) {
            this.c = new TickListener() { // from class: X.0Df3
                @Override // com.bytedance.android.shopping.api.common.TickListener
                public final boolean onTick(long j) {
                    SkuViewModel skuViewModel = this.a.a;
                    SkuViewModel skuViewModel2 = null;
                    if (skuViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel = null;
                    }
                    ECCheckPayNotificationVO value = skuViewModel.E4.getValue();
                    if (value != null) {
                        ButtonPresenter buttonPresenter = this.a;
                        if (buttonPresenter.getQuery().find(R.id._2_4_res_0x7f0abe34).view().getVisibility() == 0) {
                            SkuViewModel skuViewModel3 = buttonPresenter.a;
                            if (skuViewModel3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                skuViewModel3 = null;
                            }
                            String str = skuViewModel3.C4;
                            SkuViewModel skuViewModel4 = buttonPresenter.a;
                            if (skuViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                skuViewModel4 = null;
                            }
                            if (!Intrinsics.areEqual(str, skuViewModel4.A)) {
                                buttonPresenter.LLLFZ(false);
                                View view = buttonPresenter.getQuery().find(R.id.pr_).view();
                                view.setBackgroundResource(R.drawable.__res_0x7f085a8f);
                                view.setClickable(true);
                                SkuViewModel skuViewModel5 = buttonPresenter.a;
                                if (skuViewModel5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                } else {
                                    skuViewModel2 = skuViewModel5;
                                }
                                skuViewModel2.cl1(true);
                            } else {
                                buttonPresenter.LLLFF(value);
                                return true;
                            }
                        }
                    }
                    return true;
                }
            };
        }
        C348740Df3 c348740Df3 = this.c;
        if (c348740Df3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soldFreeTextTickListener");
            return null;
        }
        return c348740Df3;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        Lazy<ActivityCountDownTimer> lazy = ActivityCountDownTimer.LIZJ;
        C344050DUa.LIZ().LIZIZ();
        SkuViewModel skuViewModel = this.a;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        ISkuLiveService iSkuLiveService = skuViewModel.c;
        if (iSkuLiveService != null) {
            iSkuLiveService.unRegisterTickListener(LLJLLL());
        }
    }

    public final void LLJZIJLIL() {
        int iColor;
        ((TextView) getQuery().find(R.id._2_i_res_0x7f0abe1e).view()).setTextSize(14.0f);
        TextView textView = (TextView) getQuery().find(R.id._2_j_res_0x7f0abe1f).view();
        textView.setVisibility(0);
        if (this.g) {
            iColor = PluginResourcesKt.color(getQContext().context(), R.color.__res_0x7f061a5c);
        } else {
            iColor = PluginResourcesKt.color(getQContext().context(), R.color.__res_0x7f061a59);
        }
        textView.setTextColor(iColor);
        Lazy<ActivityCountDownTimer> lazy = ActivityCountDownTimer.LIZJ;
        C344050DUa.LIZ().LIZIZ();
        C344050DUa.LIZ().LIZ(SystemClock.elapsedRealtime() / 1000, this.i / 1000, new SecKillCountDownTimer.CountDownTimerListener() { // from class: X.0DSy
            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onStart() {
            }

            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onFinish() {
                Long l = this.a.f;
                SkuViewModel skuViewModel = null;
                if (l != null && l.longValue() == 10) {
                    TextView textView2 = (TextView) this.a.getQuery().find(R.id.pr7).view();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, null);
                    textView2.setEnabled(false);
                    View view = this.a.getQuery().find(R.id.pr_).view();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
                    view.setBackgroundResource(R.drawable.__res_0x7f085a6b);
                    ((TextView) this.a.getQuery().find(R.id._2_j_res_0x7f0abe1f).view()).setText(PluginResourcesKt.string(this.a.getQContext().context(), R.string.__res_0x7f11834c));
                    return;
                }
                Long l2 = this.a.f;
                if (l2 == null || l2.longValue() != 7) {
                    return;
                }
                View view2 = this.a.getQuery().find(R.id._2_i_res_0x7f0abe1e).view();
                ButtonPresenter buttonPresenter = this.a;
                TextView textView3 = (TextView) view2;
                SkuViewModel skuViewModel2 = buttonPresenter.a;
                if (skuViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel2 = null;
                }
                if (!skuViewModel2.b.getAddShopCart()) {
                    SkuViewModel skuViewModel3 = buttonPresenter.a;
                    if (skuViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        skuViewModel = skuViewModel3;
                    }
                    if (!skuViewModel.b.isFromCartOrInsurance()) {
                        textView3.setText(PluginResourcesKt.string(buttonPresenter.getQContext().context(), R.string.__res_0x7f11825b));
                    }
                }
                textView3.setTextSize(17.0f);
                this.a.getQuery().find(R.id._2_j_res_0x7f0abe1f).view().setVisibility(8);
            }

            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onTick(long j) {
                String strString;
                UICountDown countDown = UICountDown.Companion.getCountDown(this.a.getQContext().context(), j, false);
                Long l = this.a.f;
                if (l != null && l.longValue() == 10) {
                    TextView textView2 = (TextView) this.a.getQuery().find(R.id._2_j_res_0x7f0abe1f).view();
                    if (countDown.getDay() > 0) {
                        strString = PluginResourcesKt.string(this.a.getQContext().context(), R.string.__res_0x7f1182e3, Integer.valueOf(countDown.getDay()), countDown.getHourString(), countDown.getMinuteString(), countDown.getSecondString());
                    } else {
                        strString = PluginResourcesKt.string(this.a.getQContext().context(), R.string.__res_0x7f1182e2, countDown.getHourString(), countDown.getMinuteString(), countDown.getSecondString());
                    }
                    textView2.setText(strString);
                    return;
                }
                Long l2 = this.a.f;
                if (l2 == null || l2.longValue() != 7) {
                    return;
                }
                ((TextView) this.a.getQuery().find(R.id._2_j_res_0x7f0abe1f).view()).setText(PluginResourcesKt.string(this.a.getQContext().context(), R.string.__res_0x7f11830d, countDown.getHourString(), countDown.getMinuteString(), countDown.getSecondString()));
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

    /* JADX WARN: Removed duplicated region for block: B:108:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLFFI() {
        /*
            Method dump skipped, instructions count: 1301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.presenter.ButtonPresenter.LLLFFI():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS532S0200000_7(this, fragment, 5));
    }

    public final void LLLFZ(boolean z) {
        if (z) {
            getQuery().find(R.id._2_4_res_0x7f0abe34).view().setVisibility(0);
            getQuery().find(R.id._2_n_res_0x7f0abe23).view().setVisibility(8);
            getQuery().find(R.id.njl).view().setVisibility(8);
            getQuery().find(R.id.yhu).view().setVisibility(8);
            return;
        }
        getQuery().find(R.id._2_4_res_0x7f0abe34).view().setVisibility(8);
        if (!this.d) {
            return;
        }
        getQuery().find(R.id._2_n_res_0x7f0abe23).view().setVisibility(0);
        getQuery().find(R.id.yhu).view().setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLFF(com.bytedance.android.ec.model.response.ECCheckPayNotificationVO r16) {
        /*
            r15 = this;
            long r1 = r16.getNextReleaseTime()
            r4 = 0
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            java.lang.String r7 = "${t}"
            r6 = 2
            r14 = 0
            r12 = 0
            if (r0 <= 0) goto L8c
            long r2 = r16.getLeftNextReleaseTime()
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto Lbe
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r0 = 60000(0xea60, float:8.4078E-41)
            long r4 = (long) r0
            long r0 = r2 / r4
            long r4 = r4 * r0
            long r2 = r2 - r4
            r9 = 9
            int r4 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r4 > 0) goto L2d
            r8.append(r12)
        L2d:
            r8.append(r0)
            java.lang.String r0 = ":"
            r8.append(r0)
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 / r0
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 > 0) goto L40
            r8.append(r12)
        L40:
            r8.append(r2)
            java.lang.String r0 = r16.getMsgTemplate()
            if (r0 == 0) goto Lcd
            java.lang.String r0 = r16.getMsgTemplate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r7, r12, r6, r14)
            if (r0 == 0) goto Lcd
            java.lang.String r9 = r16.getMsgTemplate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            java.lang.String r10 = "${t}"
            java.lang.String r11 = r8.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r0)
            r13 = 4
            java.lang.String r2 = kotlin.text.StringsKt.replace$default(r9, r10, r11, r12, r13, r14)
        L6d:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto Ld2
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r15.getQuery()
            r0 = 2131410484(0x7f0abe34, float:1.8442105E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            android.view.View r0 = r0.view()
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.setText(r2)
            r0 = 1
            r15.LLLFZ(r0)
            return
        L8c:
            long r1 = r16.getCountDownMinute()
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 <= 0) goto Lcd
            java.lang.String r0 = r16.getMsgTemplate()
            if (r0 == 0) goto Lcd
            java.lang.String r0 = r16.getMsgTemplate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r7, r12, r6, r14)
            if (r0 == 0) goto Lcd
            java.lang.String r9 = r16.getMsgTemplate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            java.lang.String r10 = "${t}"
            long r0 = r16.getCountDownMinute()
            java.lang.String r11 = java.lang.String.valueOf(r0)
            r13 = 4
            java.lang.String r2 = kotlin.text.StringsKt.replace$default(r9, r10, r11, r12, r13, r14)
            goto L6d
        Lbe:
            r15.LLLFZ(r12)
            com.bytedance.android.ec.common.impl.sku.SkuViewModel r0 = r15.a
            if (r0 != 0) goto Ld0
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        Lca:
            com.bytedance.android.ec.common.impl.sku.SkuViewModel.dl1(r14)
        Lcd:
            java.lang.String r2 = ""
            goto L6d
        Ld0:
            r14 = r0
            goto Lca
        Ld2:
            r15.LLLFZ(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.presenter.ButtonPresenter.LLLFF(com.bytedance.android.ec.model.response.ECCheckPayNotificationVO):void");
    }

    public final void LLJZ(List<SkuBottomButtons> list) {
        if (list != null) {
            for (SkuBottomButtons skuBottomButtons : list) {
                if (list.size() == 1) {
                    getQuery().find(R.id.pr_).view().setVisibility(0);
                    ((TextView) getQuery().find(R.id._2_i_res_0x7f0abe1e).view()).setText(skuBottomButtons.getText());
                    getQuery().find(R.id.pr_).view().setEnabled(!skuBottomButtons.isGray());
                    getQuery().find(R.id.pr_).view().setTag(Integer.valueOf(skuBottomButtons.getButtonType()));
                    getQuery().find(R.id.pr7).view().setVisibility(8);
                } else if (skuBottomButtons.getButtonType() == 2) {
                    getQuery().find(R.id.pr7).view().setVisibility(0);
                    ((TextView) getQuery().find(R.id.pr7).view()).setText(skuBottomButtons.getText());
                    ((TextView) getQuery().find(R.id.pr7).view()).setEnabled(!skuBottomButtons.isGray());
                    getQuery().find(R.id.pr7).view().setTag(Integer.valueOf(skuBottomButtons.getButtonType()));
                } else if (skuBottomButtons.getButtonType() == 1 || skuBottomButtons.getButtonType() == 3) {
                    getQuery().find(R.id.pr_).view().setVisibility(0);
                    ((TextView) getQuery().find(R.id._2_i_res_0x7f0abe1e).view()).setText(skuBottomButtons.getText());
                    getQuery().find(R.id.pr_).view().setEnabled(!skuBottomButtons.isGray());
                    getQuery().find(R.id.pr_).view().setTag(Integer.valueOf(skuBottomButtons.getButtonType()));
                }
            }
        }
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

    /* JADX WARN: Removed duplicated region for block: B:121:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02ae  */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r14) {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.presenter.ButtonPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public final void LLJLIL(boolean z, IChainMonitor iChainMonitor) throws JSONException {
        String strLIZJ;
        OrderComponent orderComponent;
        SkuViewModel skuViewModel = this.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuInfoVO value = skuViewModel.a.getValue();
        if (value != null && (orderComponent = value.getOrderComponent()) != null) {
            strLIZJ = orderComponent.getOrderUrl();
        } else {
            strLIZJ = null;
        }
        if (strLIZJ != null) {
            SkuViewModel skuViewModel3 = this.a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel3 = null;
            }
            String str = skuViewModel3.y;
            if (str == null) {
                str = "";
            }
            String strLIZJ2 = C028Z.LIZJ(strLIZJ, "combo_id", str);
            SkuViewModel skuViewModel4 = this.a;
            if (skuViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel4 = null;
            }
            strLIZJ = C028Z.LIZJ(strLIZJ2, "combo_num", String.valueOf(skuViewModel4.il1()));
            if (strLIZJ != null) {
                SkuViewModel skuViewModel5 = this.a;
                if (skuViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel5 = null;
                }
                if (skuViewModel5.b.isLiveSkuCheck()) {
                    SkuViewModel skuViewModel6 = this.a;
                    if (skuViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        skuViewModel2 = skuViewModel6;
                    }
                    skuViewModel2.H0 = 0;
                }
                LLJLILLLLZIIL(iChainMonitor, strLIZJ, z);
                return;
            }
        }
        LLJLILLLLZIIL(iChainMonitor, "", z);
        Lazy lazy = SkuLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finalOrderUrl is null: ");
        sb.append(strLIZJ);
        SkuLog.LIZ("ButtonPresenter", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:0|2|(1:4)|5|(18:7|(1:9)|10|231|13|(1:15)|16|(1:18)|19|(1:23)|26|(4:33|(1:35)|36|(2:38|39))|40|(1:42)|43|(4:123|(1:125)|126|(1:(1:132)(1:133)))|49|(27:51|(1:55)|56|(1:58)|59|(1:61)|62|(3:64|(1:66)|67)(3:119|(1:121)|122)|68|(1:118)(4:70|(1:72)|73|(3:75|(1:77)|78)(0))|(2:80|(1:82))|83|(1:87)|88|(9:90|(1:92)|93|(1:95)|96|(1:98)|99|(1:101)|102)|103|(1:105)|106|(3:108|(1:110)|111)|112|(1:114)|115|(3:233|134|138)(1:137)|139|(1:141)(1:168)|142|(2:189|(14:191|(1:193)|194|(1:196)|197|(1:199)|200|(1:202)|203|(1:205)|206|(1:208)|209|210)(14:211|(1:213)|214|(1:216)|217|(1:219)|220|(1:222)|223|(1:225)|226|(1:228)|229|230))(2:146|(14:148|(1:150)|151|(1:153)|154|(1:156)|157|(1:159)|160|(1:162)|163|(1:165)|166|167)(14:169|(1:171)|172|(1:174)|175|(1:177)|178|(1:180)|181|(1:183)|184|(1:186)|187|188)))(1:235))(1:11)|12|10|231|13|(0)|16|(0)|19|(2:21|23)|26|(6:29|31|33|(0)|36|(0))|40|(0)|43|(5:45|123|(0)|126|(2:128|(0)(0))(0))(0)|49|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.b.a.e.com.im.sk.pre.but2", "buywitch", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044 A[Catch: Exception -> 0x0076, TryCatch #0 {Exception -> 0x0076, blocks: (B:13:0x003e, B:15:0x0044, B:16:0x0048, B:18:0x0055, B:19:0x0059, B:21:0x0061, B:23:0x0067), top: B:231:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0055 A[Catch: Exception -> 0x0076, TryCatch #0 {Exception -> 0x0076, blocks: (B:13:0x003e, B:15:0x0044, B:16:0x0048, B:18:0x0055, B:19:0x0059, B:21:0x0061, B:23:0x0067), top: B:231:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:235:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJL(com.bytedance.android.shopping.data.api.IChainMonitor r29, java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 1496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.presenter.ButtonPresenter.LLJL(com.bytedance.android.shopping.data.api.IChainMonitor, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0215  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLILLLLZIIL(com.bytedance.android.shopping.data.api.IChainMonitor r40, java.lang.String r41, boolean r42) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1172
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.presenter.ButtonPresenter.LLJLILLLLZIIL(com.bytedance.android.shopping.data.api.IChainMonitor, java.lang.String, boolean):void");
    }
}
