package X;

import Y.AObjectS147S0100000_7;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SkuLimit;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.accessibility.AccessibilityDelegateCompatImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Deg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class ViewOnClickListenerC348510Deg extends QFragmentPresenter implements View.OnClickListener {
    public SkuViewModel a;

    public final void LLJL() {
        long jIl1;
        int i;
        int i2;
        SkuViewModel skuViewModel = this.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        long jIl12 = skuViewModel.il1();
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel3 = null;
        }
        if (jIl12 < skuViewModel3.ml1()) {
            SkuViewModel skuViewModel4 = this.a;
            if (skuViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel4 = null;
            }
            jIl1 = skuViewModel4.ml1();
        } else {
            SkuViewModel skuViewModel5 = this.a;
            if (skuViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel5 = null;
            }
            long jIl13 = skuViewModel5.il1();
            SkuViewModel skuViewModel6 = this.a;
            if (skuViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel6 = null;
            }
            if (jIl13 > skuViewModel6.sl1()) {
                SkuViewModel skuViewModel7 = this.a;
                if (skuViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel7 = null;
                }
                long jMl1 = skuViewModel7.ml1();
                SkuViewModel skuViewModel8 = this.a;
                if (skuViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel8 = null;
                }
                jIl1 = RangesKt___RangesKt.coerceAtLeast(jMl1, skuViewModel8.sl1());
            } else {
                SkuViewModel skuViewModel9 = this.a;
                if (skuViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel9 = null;
                }
                jIl1 = skuViewModel9.il1();
            }
        }
        getQuery().find(R.id.njw).view().setVisibility(0);
        getQuery().find(R.id.njx).view().setVisibility(0);
        ((TextView) getQuery().find(R.id._2_2_res_0x7f0abe32).view()).setText(String.valueOf(jIl1));
        ImageView imageView = (ImageView) getQuery().find(R.id.njw).view();
        SkuViewModel skuViewModel10 = this.a;
        if (skuViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel10 = null;
        }
        if (jIl1 <= skuViewModel10.ml1()) {
            i = R.drawable.__res_0x7f085b25;
        } else {
            i = R.drawable.__res_0x7f085b22;
        }
        imageView.setImageResource(i);
        ImageView imageView2 = (ImageView) getQuery().find(R.id.njx).view();
        SkuViewModel skuViewModel11 = this.a;
        if (skuViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel11 = null;
        }
        if (jIl1 >= skuViewModel11.sl1()) {
            i2 = R.drawable.__res_0x7f085b26;
        } else {
            i2 = R.drawable.__res_0x7f085b23;
        }
        imageView2.setImageResource(i2);
        SkuViewModel skuViewModel12 = this.a;
        if (skuViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel12 = null;
        }
        if (jIl1 != skuViewModel12.il1()) {
            SkuViewModel skuViewModel13 = this.a;
            if (skuViewModel13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                skuViewModel2 = skuViewModel13;
            }
            skuViewModel2.q.setValue(Long.valueOf(jIl1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC348510Deg(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJL(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC348510Deg.class.getName());
            LLJJL(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (SkuViewModel) getQContext().vmOfFragment(SkuViewModel.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.njx).view(), this);
        View view = getQuery().find(R.id.njx).view();
        if (view != null) {
            AccessibilityDelegateCompatImpl accessibilityDelegateCompatImpl = new AccessibilityDelegateCompatImpl(view, null, null, 6, null);
            accessibilityDelegateCompatImpl.setDescription(PluginResourcesKt.pluginResources(getQContext().context()).getString(R.string.__res_0x7f112894));
            ViewCompat.setAccessibilityDelegate(view, accessibilityDelegateCompatImpl);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.njw).view(), this);
        View view2 = getQuery().find(R.id.njw).view();
        if (view2 != null) {
            AccessibilityDelegateCompatImpl accessibilityDelegateCompatImpl2 = new AccessibilityDelegateCompatImpl(view2, null, null, 6, null);
            accessibilityDelegateCompatImpl2.setDescription(PluginResourcesKt.pluginResources(getQContext().context()).getString(R.string.__res_0x7f11287c));
            ViewCompat.setAccessibilityDelegate(view2, accessibilityDelegateCompatImpl2);
        }
        SkuViewModel skuViewModel = this.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        skuViewModel.q.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 17));
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel3 = null;
        }
        skuViewModel3.r.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 19));
        SkuViewModel skuViewModel4 = this.a;
        if (skuViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel4 = null;
        }
        skuViewModel4.s.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 22));
        SkuViewModel skuViewModel5 = this.a;
        if (skuViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel2 = skuViewModel5;
        }
        skuViewModel2.f5294t.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 26));
    }

    public static void LLJJL(ViewOnClickListenerC348510Deg viewOnClickListenerC348510Deg, View view) {
        String strString;
        String strString2;
        String str;
        Integer numValueOf;
        Integer numValueOf2;
        Integer givenProductStock;
        viewOnClickListenerC348510Deg.getClass();
        String simpleName = null;
        if (view != null) {
            int id = view.getId();
            if (id == R.id.njx) {
                SkuViewModel skuViewModel = viewOnClickListenerC348510Deg.a;
                if (skuViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel = null;
                }
                long jIl1 = skuViewModel.il1();
                SkuViewModel skuViewModel2 = viewOnClickListenerC348510Deg.a;
                if (skuViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel2 = null;
                }
                if (jIl1 < skuViewModel2.sl1()) {
                    SkuViewModel skuViewModel3 = viewOnClickListenerC348510Deg.a;
                    if (skuViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel3 = null;
                    }
                    QLiveData<Long> qLiveData = skuViewModel3.q;
                    SkuViewModel skuViewModel4 = viewOnClickListenerC348510Deg.a;
                    if (skuViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel4 = null;
                    }
                    qLiveData.setValue(Long.valueOf(skuViewModel4.il1() + 1));
                    SkuViewModel skuViewModel5 = viewOnClickListenerC348510Deg.a;
                    if (skuViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel5 = null;
                    }
                    SkuInfoVO value = skuViewModel5.a.getValue();
                    if (value != null && Intrinsics.areEqual(value.getHasGivenProduct(), Boolean.TRUE)) {
                        SkuViewModel skuViewModel6 = viewOnClickListenerC348510Deg.a;
                        if (skuViewModel6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            skuViewModel6 = null;
                        }
                        Long value2 = skuViewModel6.q.getValue();
                        if (value2 != null) {
                            numValueOf = Integer.valueOf((int) value2.longValue());
                        } else {
                            numValueOf = null;
                        }
                        SkuViewModel skuViewModel7 = viewOnClickListenerC348510Deg.a;
                        if (skuViewModel7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            skuViewModel7 = null;
                        }
                        SkuInfoVO value3 = skuViewModel7.a.getValue();
                        if (value3 != null && (givenProductStock = value3.getGivenProductStock()) != null) {
                            numValueOf2 = Integer.valueOf(givenProductStock.intValue() + 1);
                        } else {
                            numValueOf2 = null;
                        }
                        if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                            UIUtils.displayToast(viewOnClickListenerC348510Deg.getQContext().context(), R.string.__res_0x7f118322);
                        }
                    }
                } else {
                    SkuViewModel skuViewModel8 = viewOnClickListenerC348510Deg.a;
                    if (skuViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel8 = null;
                    }
                    SkuLimit value4 = skuViewModel8.r.getValue();
                    if (value4 == null || (strString2 = value4.getToast()) == null) {
                        Context context = viewOnClickListenerC348510Deg.getQContext().context();
                        Object[] objArr = new Object[1];
                        SkuViewModel skuViewModel9 = viewOnClickListenerC348510Deg.a;
                        if (skuViewModel9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            skuViewModel9 = null;
                        }
                        objArr[0] = Long.valueOf(skuViewModel9.sl1());
                        strString2 = PluginResourcesKt.string(context, R.string.__res_0x7f118314, objArr);
                    }
                    SkuViewModel skuViewModel10 = viewOnClickListenerC348510Deg.a;
                    if (skuViewModel10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel10 = null;
                    }
                    if (skuViewModel10.b.isFromAnchorV3()) {
                        str = "product_detail";
                    } else {
                        str = "live_room_sku";
                    }
                    SkuViewModel skuViewModel11 = viewOnClickListenerC348510Deg.a;
                    if (skuViewModel11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel11 = null;
                    }
                    SkuViewModel.hl1(skuViewModel11, "livesdk_toast_show", new Pair[]{TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"), TuplesKt.to("page_name", str)}, null, null, null, 28);
                    UIUtils.displayToast(viewOnClickListenerC348510Deg.getQContext().context(), strString2);
                }
            } else if (id == R.id.njw) {
                SkuViewModel skuViewModel12 = viewOnClickListenerC348510Deg.a;
                if (skuViewModel12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel12 = null;
                }
                long jIl12 = skuViewModel12.il1();
                SkuViewModel skuViewModel13 = viewOnClickListenerC348510Deg.a;
                if (skuViewModel13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel13 = null;
                }
                if (jIl12 > skuViewModel13.ml1()) {
                    SkuViewModel skuViewModel14 = viewOnClickListenerC348510Deg.a;
                    if (skuViewModel14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel14 = null;
                    }
                    QLiveData<Long> qLiveData2 = skuViewModel14.q;
                    SkuViewModel skuViewModel15 = viewOnClickListenerC348510Deg.a;
                    if (skuViewModel15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel15 = null;
                    }
                    qLiveData2.setValue(Long.valueOf(skuViewModel15.il1() - 1));
                } else {
                    SkuViewModel skuViewModel16 = viewOnClickListenerC348510Deg.a;
                    if (skuViewModel16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel16 = null;
                    }
                    SkuLimit value5 = skuViewModel16.s.getValue();
                    if (value5 == null || (strString = value5.getToast()) == null) {
                        Context context2 = viewOnClickListenerC348510Deg.getQContext().context();
                        Object[] objArr2 = new Object[1];
                        SkuViewModel skuViewModel17 = viewOnClickListenerC348510Deg.a;
                        if (skuViewModel17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            skuViewModel17 = null;
                        }
                        objArr2[0] = Long.valueOf(skuViewModel17.ml1());
                        strString = PluginResourcesKt.string(context2, R.string.__res_0x7f118315, objArr2);
                    }
                    UIUtils.displayToast(viewOnClickListenerC348510Deg.getQContext().context(), strString);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC348510Deg.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.pre.CountPresenter", "com_bytedance_android_ec_common_impl_sku_presenter_CountPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
