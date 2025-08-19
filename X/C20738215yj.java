package X;

import X.C20738415yl;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.ShoppingAIGuideAggrFragmentViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.view.RadiusFrameLayout;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideActivityViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15yj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20738215yj extends LinearLayout {
    public static final int g = C047S.LIZ(86);
    public static final int h = UIUtils.getStatusBarHeight(AppContextManager.INSTANCE.getApplicationContext()) + C047S.LIZ(44);
    public final Set<C20738315yk> a;
    public Function2<? super Integer, ? super C20738415yl, Unit> b;
    public View c;
    public RadiusFrameLayout d;
    public ViewGroup e;
    public ShoppingAIGuideAggrFragmentViewModel f;

    public final void LIZIZ() {
        MutableLiveData<Boolean> mutableLiveData;
        ShoppingGuideActivityViewModel shoppingGuideActivityViewModelLIZ = C1641606Od.LIZ(getContext());
        if (shoppingGuideActivityViewModelLIZ != null && (mutableLiveData = shoppingGuideActivityViewModelLIZ.e) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        setVisibility(8);
    }

    public final void LIZJ(C20738315yk c20738315yk) {
        int i;
        if (c20738315yk == null) {
            return;
        }
        for (C20738315yk c20738315yk2 : this.a) {
            boolean zAreEqual = Intrinsics.areEqual(c20738315yk2, c20738315yk);
            SimpleDraweeView simpleDraweeView = c20738315yk2.LIZLLL;
            if (simpleDraweeView != null) {
                if (zAreEqual) {
                    i = 0;
                } else {
                    i = 8;
                }
                simpleDraweeView.setVisibility(i);
            }
            View view = c20738315yk2.LIZ;
            if (view != null) {
                view.setSelected(zAreEqual);
            }
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.aggr.v.SwitchPanelLayout", "com_ss_android_ugc_aweme_commerce_sdk_aiassistant_aggr_view_SwitchPanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20738215yj(Context context) {
        super(context, null, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashSet();
        LinearLayout.inflate(context, R.layout.__res_0x7f0d07ae, this);
        LIZIZ();
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._9j_res_0x7f0a05e2);
        this.d = (RadiusFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._9i_res_0x7f0a05e1);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._9h_res_0x7f0a05e0);
        View view = this.c;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1635));
        }
        RadiusFrameLayout radiusFrameLayout = this.d;
        if (radiusFrameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(radiusFrameLayout, new View.OnClickListener() { // from class: X.04g6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1200704g6.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1200704g6 viewOnClickListenerC1200704g6, View view2) {
                    String simpleName;
                    viewOnClickListenerC1200704g6.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1200704g6.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.aggr.v.SwitchPanelLayout$initView$2", "com_ss_android_ugc_aweme_commerce_sdk_aiassistant_aggr_view_SwitchPanelLayout$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        RadiusFrameLayout radiusFrameLayout2 = this.d;
        if (radiusFrameLayout2 != null) {
            float fLIZ = C047S.LIZ(20);
            float fLIZ2 = C047S.LIZ(20);
            if (fLIZ2 > 0.0f || fLIZ > 0.0f) {
                radiusFrameLayout2.a = new float[]{0.0f, 0.0f, 0.0f, 0.0f, fLIZ, fLIZ, fLIZ2, fLIZ2};
                radiusFrameLayout2.invalidate();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(List<C20738415yl> data, ShoppingAIGuideAggrFragmentViewModel viewModel, Function2<? super Integer, ? super C20738415yl, Unit> function2) {
        InterfaceC20739115ys interfaceC20739115ys;
        View viewLr;
        int iLIZ;
        Object value;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f = viewModel;
        final int i = 0;
        for (Object obj : data) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final C20738415yl config = (C20738415yl) obj;
            if (i > 0) {
                iLIZ = C047S.LIZ(8);
            } else {
                iLIZ = 0;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d07ad, this, false);
            final C20738315yk c20738315yk = new C20738315yk(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.view.SwitchPanelLayout$addItem$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Function2<? super Integer, ? super C20738415yl, Unit> function22 = this.this$0.b;
                    if (function22 != null) {
                        function22.invoke(Integer.valueOf(i), config);
                    }
                    this.this$0.LIZJ(c20738315yk);
                    this.this$0.LIZIZ();
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(config, "config");
            ECSmartImageView eCSmartImageView = c20738315yk.LIZIZ;
            String str = config.LIZ;
            if (eCSmartImageView != null && str != null) {
                eCSmartImageView.setAdjustMode(33);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsJVMKt.listOf(str)));
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.into(eCSmartImageView);
                lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0cW5
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                    }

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
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        ECSmartImageView eCSmartImageView2;
                        if ((view instanceof ECSmartImageView) && (eCSmartImageView2 = (ECSmartImageView) view) != null && imageInfo != null) {
                            eCSmartImageView2.setImageInfo(imageInfo);
                            eCSmartImageView2.requestLayout();
                        }
                    }
                });
            }
            TextView textView = c20738315yk.LIZJ;
            if (textView != null) {
                textView.setText(config.LIZIZ);
            }
            SimpleDraweeView simpleDraweeView = c20738315yk.LIZLLL;
            ShoppingAIGuideAggrFragmentViewModel shoppingAIGuideAggrFragmentViewModel = this.f;
            if (shoppingAIGuideAggrFragmentViewModel != null) {
                value = shoppingAIGuideAggrFragmentViewModel.h.getValue();
            } else {
                value = null;
            }
            if (simpleDraweeView != null && value != null) {
                IECHostFrescoService iECHostFrescoServiceLIZ = C0DOK.LIZ(C1894460zI1.LIZ);
                ECUrlModel eCUrlModel = new ECUrlModel();
                eCUrlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(value));
                iECHostFrescoServiceLIZ.bindImage(simpleDraweeView, eCUrlModel);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(function0, 1634));
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, C047S.LIZ(62), 1.0f);
            layoutParams.leftMargin = iLIZ;
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
            }
            this.a.add(c20738315yk);
            i = i2;
        }
        this.b = function2;
        LIZJ((C20738315yk) CollectionsKt___CollectionsKt.firstOrNull(this.a));
        ShoppingAIGuideAggrFragmentViewModel shoppingAIGuideAggrFragmentViewModel2 = this.f;
        if (shoppingAIGuideAggrFragmentViewModel2 != null && (interfaceC20739115ys = shoppingAIGuideAggrFragmentViewModel2.d) != null && (viewLr = interfaceC20739115ys.lr()) != null) {
            viewLr.setDrawingCacheEnabled(true);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewLr.getDrawingCache(), 0, h, viewLr.getWidth(), g);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            viewLr.setDrawingCacheEnabled(false);
            RadiusFrameLayout radiusFrameLayout = this.d;
            if (radiusFrameLayout != null) {
                radiusFrameLayout.setBackgroundDrawable(new BitmapDrawable(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
            }
        }
    }
}
