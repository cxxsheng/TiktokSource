package X;

import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Dem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348570Dem extends AppCompatTextView {
    public final InterfaceC349270Dfu a;
    public Integer b;
    public Boolean c;
    public C348780Df7 d;
    public boolean e;

    public final void setItemClickListener(InterfaceC2161608Sd clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS18S0200000_4(this, clickListener, 3));
    }

    private final void setGray(Integer num) {
        if (num != null && num.intValue() == 4) {
            setBackgroundResource(R.drawable.__res_0x7f085aa1);
        } else {
            setBackgroundResource(R.drawable.__res_0x7f085aa5);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f061a50));
    }

    private final void setSelect(Integer num) {
        if (num != null && num.intValue() == 4) {
            setBackgroundResource(R.drawable.__res_0x7f085a9f);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f061a21));
            return;
        }
        setBackgroundResource(R.drawable.__res_0x7f085a8d);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        setTextColor(PluginResourcesKt.color(context2, R.color.__res_0x7f060800));
    }

    private final void setUnSelect(Integer num) {
        if (num != null && num.intValue() == 4) {
            setBackgroundResource(R.drawable.__res_0x7f085aa1);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f061a4e));
            return;
        }
        setBackgroundResource(R.drawable.__res_0x7f085aa5);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        setTextColor(PluginResourcesKt.color(context2, R.color.__res_0x7f0608ad));
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.SpecItemView", "com_bytedance_android_ec_common_impl_sku_view_SpecItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C348570Dem(Context context, C348480Ded c348480Ded) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c348480Ded;
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.0DfA
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                String str;
                C348780Df7 checkedItemViewInfo;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                C348780Df7 c348780Df7 = this.a.d;
                if (c348780Df7 != null && c348780Df7.LJ) {
                    info.setCheckable(true);
                    InterfaceC349270Dfu interfaceC349270Dfu = this.a.a;
                    String str2 = null;
                    if (interfaceC349270Dfu != null && (checkedItemViewInfo = interfaceC349270Dfu.getCheckedItemViewInfo()) != null) {
                        str = checkedItemViewInfo.LIZ;
                    } else {
                        str = null;
                    }
                    C348780Df7 c348780Df72 = this.a.d;
                    if (c348780Df72 != null) {
                        str2 = c348780Df72.LIZ;
                    }
                    info.setChecked(Intrinsics.areEqual(str, str2));
                    return;
                }
                info.setCheckable(false);
            }
        });
    }

    public final void LJIJJLI(C348780Df7 viewInfo, String str) {
        String str2;
        C348780Df7 checkedItemViewInfo;
        C348780Df7 checkedItemViewInfo2;
        Intrinsics.checkNotNullParameter(viewInfo, "viewInfo");
        String str3 = null;
        if (Intrinsics.areEqual(str, viewInfo.LIZ)) {
            InterfaceC349270Dfu interfaceC349270Dfu = this.a;
            if (interfaceC349270Dfu != null && (checkedItemViewInfo2 = interfaceC349270Dfu.getCheckedItemViewInfo()) != null) {
                str3 = checkedItemViewInfo2.LIZ;
            }
            if (!Intrinsics.areEqual(str3, str)) {
                this.e = true;
                setSelect(this.b);
                return;
            } else {
                this.e = true;
                return;
            }
        }
        if (!viewInfo.equals(this.d)) {
            C348780Df7 c348780Df7 = new C348780Df7(viewInfo.LIZLLL, viewInfo.LIZJ, viewInfo.LIZ, viewInfo.LIZIZ);
            c348780Df7.LJ = viewInfo.LJ;
            this.d = c348780Df7;
            if (Intrinsics.areEqual(this.c, Boolean.TRUE) && viewInfo.LJ) {
                this.e = false;
                setUnSelect(this.b);
                return;
            } else {
                this.e = false;
                setGray(this.b);
                return;
            }
        }
        InterfaceC349270Dfu interfaceC349270Dfu2 = this.a;
        if (interfaceC349270Dfu2 != null && (checkedItemViewInfo = interfaceC349270Dfu2.getCheckedItemViewInfo()) != null) {
            str2 = checkedItemViewInfo.LIZ;
        } else {
            str2 = null;
        }
        C348780Df7 c348780Df72 = this.d;
        if (c348780Df72 != null) {
            str3 = c348780Df72.LIZ;
        }
        if (Intrinsics.areEqual(str2, str3)) {
            this.e = false;
            if (Intrinsics.areEqual(this.c, Boolean.TRUE) && viewInfo.LJ) {
                setUnSelect(this.b);
                return;
            } else {
                setGray(this.b);
                return;
            }
        }
        this.e = false;
    }

    public final void LJIJJ(int i, C348780Df7 itemInfo, boolean z) {
        Integer num;
        Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
        C348780Df7 c348780Df7 = this.d;
        if (c348780Df7 == null || itemInfo.LJ != c348780Df7.LJ || this.e || !Intrinsics.areEqual(Boolean.valueOf(z), this.c) || (num = this.b) == null || i != num.intValue()) {
            this.b = Integer.valueOf(i);
            this.c = Boolean.valueOf(z);
            this.e = false;
            boolean z2 = itemInfo.LJ;
            if (z && z2) {
                setUnSelect(Integer.valueOf(i));
            } else {
                setGray(Integer.valueOf(i));
            }
        }
        if (!itemInfo.equals(this.d)) {
            setText(itemInfo.LIZIZ);
            ECUrlModel eCUrlModel = itemInfo.LIZLLL;
            if (eCUrlModel != null) {
                ECFrescoHelper.loadBitmapSynchronized(eCUrlModel, 0, 0, new ECFrescoHelper.ConsumerC() { // from class: X.08Z8
                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.ConsumerC
                    public final void accept(Object obj) {
                        final Bitmap bitmap = (Bitmap) obj;
                        final C348570Dem c348570Dem = this.LIZ;
                        TimonTransmit.android_view_View_post(c348570Dem, new Runnable() { // from class: X.08Z7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C348570Dem c348570Dem2 = c348570Dem;
                                c348570Dem2.setCompoundDrawablesWithIntrinsicBounds(new BitmapDrawable(c348570Dem2.getContext().getResources(), bitmap), (Drawable) null, (Drawable) null, (Drawable) null);
                                c348570Dem2.setCompoundDrawablePadding(DimensUtilKt.getDp(4));
                                c348570Dem.requestLayout();
                            }
                        });
                    }
                });
            }
            C348780Df7 c348780Df72 = new C348780Df7(itemInfo.LIZLLL, itemInfo.LIZJ, itemInfo.LIZ, itemInfo.LIZIZ);
            c348780Df72.LJ = itemInfo.LJ;
            this.d = c348780Df72;
        }
        this.e = false;
    }
}
