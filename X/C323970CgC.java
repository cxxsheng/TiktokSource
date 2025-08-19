package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323970CgC extends LinearLayout {
    public C323970CgC() {
        throw null;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.ele.ov.SpecificationNodesView", "com_bytedance_android_shopping_slice_elements_overlay_SpecificationNodesView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.03wS, android.view.View] */
    public C323970CgC(final Context context, List list, SlcDisplayMetrics slcDisplayMetrics) {
        boolean z;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(slcDisplayMetrics, "slcDisplayMetrics");
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setCornersRadius(SlcDimensExtensionsKt.slcDpFloat(4, slcDisplayMetrics));
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(getResources());
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C318740CUr c318740CUr = (C318740CUr) obj;
            if (i == list.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            C0CV6 c0cv6 = c318740CUr.LIZIZ;
            if (c0cv6 != null && context != null) {
                ?? r3 = new FrameLayout(context) { // from class: X.03wS
                    public SimpleDraweeView a;

                    public final SimpleDraweeView getSkuImgView() {
                        return this.a;
                    }

                    public final void setSkuImgView(SimpleDraweeView simpleDraweeView) {
                        this.a = simpleDraweeView;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0c57, this);
                        this.a = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yh9);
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
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.ele.ov.SkuNodeView", "com_bytedance_android_shopping_slice_elements_overlay_SkuNodeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                SimpleDraweeView skuImgView = r3.getSkuImgView();
                if (skuImgView != null) {
                    skuImgView.setImageURI(c0cv6.LIZ);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(SlcDimensExtensionsKt.slcDp(Integer.valueOf(c0cv6.LIZIZ), slcDisplayMetrics), SlcDimensExtensionsKt.slcDp(Integer.valueOf(c0cv6.LIZJ), slcDisplayMetrics));
                if (!z) {
                    marginLayoutParams.rightMargin = SlcDimensExtensionsKt.slcDp((Number) 8, slcDisplayMetrics);
                }
                SimpleDraweeView skuImgView2 = r3.getSkuImgView();
                if (skuImgView2 != null) {
                    GenericDraweeHierarchy genericDraweeHierarchyBuild = genericDraweeHierarchyBuilder.build();
                    genericDraweeHierarchyBuild.setRoundingParams(roundingParams);
                    skuImgView2.setHierarchy(genericDraweeHierarchyBuild);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, marginLayoutParams);
                addView(r3);
            }
            String str = c318740CUr.LIZ;
            if (str != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
                if (!z) {
                    marginLayoutParams2.rightMargin = SlcDimensExtensionsKt.slcDp((Number) 8, slcDisplayMetrics);
                }
                TextView textView = new TextView(context);
                textView.setBackgroundResource(R.drawable.__res_0x7f080443);
                textView.setSingleLine(true);
                textView.setPadding(SlcDimensExtensionsKt.slcDp((Number) 9, slcDisplayMetrics), SlcDimensExtensionsKt.slcDp((Number) 5, slcDisplayMetrics), SlcDimensExtensionsKt.slcDp((Number) 9, slcDisplayMetrics), SlcDimensExtensionsKt.slcDp((Number) 5, slcDisplayMetrics));
                textView.setTextColor(C333640Cvn.LIZIZ(R.color.__res_0x7f061a18));
                textView.setTextSize(2, 12.0f);
                textView.setText(str);
                textView.setGravity(17);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams2);
                addView(textView);
            }
            i = i2;
        }
    }
}
