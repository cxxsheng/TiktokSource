package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.android.shopping.anchorv4.dto.components.SkuBaseInfoComponent;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.MediaScrollBoxComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.MediaBoxElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cfr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323760Cfr extends LinearLayout implements ActionHubAccessor, C0CYF {
    public InterfaceC319430CXi a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public HorizontalScrollView e;
    public SkuBaseInfoComponent f;
    public String g;

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Action associatedAction() {
        return null;
    }

    @Override // X.C0CYF
    public final List<ShowEvent> showEvent() {
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final InterfaceC319430CXi actionHub() {
        return this.a;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Object descriptionVO() {
        return this.f;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final void dispatchPossibleShow() {
        ActionHubAccessor.DefaultImpls.LIZIZ(this);
    }

    public final String getOldSelectRefId() {
        return this.g;
    }

    private final MediaBoxElementView getMainSkuImage() {
        return (MediaBoxElementView) this.b.getValue();
    }

    private final TextElementView getSkuNumContent() {
        return (TextElementView) this.c.getValue();
    }

    private final MediaScrollBoxComponentView getThumbnail() {
        return (MediaScrollBoxComponentView) this.d.getValue();
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final String getOnLimitClickBindKey(Action action) {
        return ActionHubAccessor.DefaultImpls.LIZJ(action);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public void setActionHub(InterfaceC319430CXi hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.a = hub;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C323760Cfr(FragmentActivity context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = null;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7((Context) context, 418));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7((Context) context, 419));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7((Context) context, 420));
        this.g = "";
        setOrientation(0);
        setGravity(19);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.ba.com7.SkuBaseInfoComponentView", "com_bytedance_android_shopping_anchorv4_voavhs_base_components_SkuBaseInfoComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(String refId) {
        boolean z;
        MediaBoxElementView mediaBoxElementView;
        MediaBoxElementView mediaBoxElementView2;
        HorizontalScrollView horizontalScrollView;
        MediaBoxElementView mediaBoxElementView3;
        Intrinsics.checkNotNullParameter(refId, "refId");
        if (refId.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str = "main_pic";
        if (z) {
            refId = "main_pic";
        }
        if (Intrinsics.areEqual(refId, this.g)) {
            return;
        }
        View viewLJIIJ = ExtensionsKt.LJIIJ(this, this.g);
        if ((viewLJIIJ instanceof MediaBoxElementView) && (mediaBoxElementView3 = (MediaBoxElementView) viewLJIIJ) != null) {
            mediaBoxElementView3.LIZJ(false);
        }
        View viewLJIIJ2 = ExtensionsKt.LJIIJ(this, refId);
        if ((viewLJIIJ2 instanceof MediaBoxElementView) && (mediaBoxElementView2 = (MediaBoxElementView) viewLJIIJ2) != null) {
            mediaBoxElementView2.LIZJ(true);
            if (!Intrinsics.areEqual(refId, "main_pic") && (horizontalScrollView = this.e) != null) {
                horizontalScrollView.smoothScrollTo((mediaBoxElementView2.getLeft() + (mediaBoxElementView2.getWidth() / 2)) - (horizontalScrollView.getWidth() / 2), 0);
            }
            str = refId;
        } else {
            View viewLJIIJ3 = ExtensionsKt.LJIIJ(this, "main_pic");
            if ((viewLJIIJ3 instanceof MediaBoxElementView) && (mediaBoxElementView = (MediaBoxElementView) viewLJIIJ3) != null) {
                mediaBoxElementView.LIZJ(true);
            }
        }
        this.g = str;
    }

    public final void LIZ(SkuBaseInfoComponent skuBaseInfo) {
        Intrinsics.checkNotNullParameter(skuBaseInfo, "skuBaseInfo");
        this.f = skuBaseInfo;
        MediaBoxElementView.LIZIZ(getMainSkuImage(), skuBaseInfo.getMainSkuImage(), null, false, 6);
        TextElementView skuNumContent = getSkuNumContent();
        skuNumContent.LJIJJ(skuBaseInfo.getSkuNumContent());
        skuNumContent.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C357840Dtj.LIZIZ(32), C357840Dtj.LIZIZ(32));
        layoutParams.leftMargin = C357840Dtj.LIZIZ(Integer.valueOf(skuBaseInfo.getTextSpace()));
        layoutParams.rightMargin = C357840Dtj.LIZIZ(Integer.valueOf(skuBaseInfo.getTextSpace()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(skuNumContent, layoutParams);
        getThumbnail().LIZ(skuBaseInfo.getThumbnail(), false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        addView(getMainSkuImage());
        addView(getSkuNumContent());
        addView(getThumbnail());
        this.e = getThumbnail().getHorizontalScrollView();
    }
}
