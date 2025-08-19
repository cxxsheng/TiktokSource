package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05h5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1461605h5 extends LinearLayout {
    public final int a;
    public final int b;
    public final SimpleDraweeView c;
    public final List<C0N54> d;

    public final List<C0N54> getProductContentList() {
        return this.d;
    }

    public final SimpleDraweeView getTitleSdView() {
        return this.c;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.cardview.leg8.pits31.Common31ChannelCardLayout", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_cardview_legou_pits31_Common31ChannelCardLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1461605h5(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ECDensityUtil.INSTANCE.getClass();
        this.a = ECDensityUtil.LIZJ(48, context, true);
        this.b = ECDensityUtil.LIZJ(62, context, true);
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        this.c = simpleDraweeView;
        this.d = new ArrayList();
        setClipChildren(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
        C0DYF.LIZ(context, null, this);
        setPaddingRelative(ECDensityUtil.LIZJ(8, context, true), ECDensityUtil.LIZJ(0, context, true), ECDensityUtil.LIZJ(8, context, true), ECDensityUtil.LIZJ(8, context, true));
        setOrientation(1);
        simpleDraweeView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(simpleDraweeView, "com.bytedance.android.shopping.mall.homepage.card.headercard.channel.cardview.legou.pits31.Common31ChannelCardLayout.<init>()");
        addView(simpleDraweeView, -1, ECDensityUtil.LIZJ(24, context, true));
    }

    public final void LIZ(List itemViewList) {
        Intrinsics.checkNotNullParameter(itemViewList, "itemViewList");
        int size = itemViewList.size();
        double d = (161.75d - (size * 48)) / (size - 1);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        int i = 0;
        for (Object obj : itemViewList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0N54 c0n54 = (C0N54) obj;
            View view = c0n54.view();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.a, this.b);
            layoutParams.gravity = 16;
            if (i != 0) {
                ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
                Double dValueOf = Double.valueOf(d);
                Context context = linearLayout.getContext();
                eCDensityUtil.getClass();
                layoutParams.setMarginStart(ECDensityUtil.LIZJ(dValueOf, context, true));
            }
            linearLayout.addView(view, layoutParams);
            ((ArrayList) this.d).add(c0n54);
            i = i2;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        ECDensityUtil eCDensityUtil2 = ECDensityUtil.INSTANCE;
        Context context2 = getContext();
        eCDensityUtil2.getClass();
        layoutParams2.setMargins(0, ECDensityUtil.LIZJ(6, context2, true), 0, 0);
        addView(linearLayout, layoutParams2);
    }
}
