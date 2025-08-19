package com.bytedance.android.live.openplatform.impl.miniappcommon.explaincard;

import X.C0XNL;
import X.C1752906my;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CardAvatarsLayout extends RelativeLayout {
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min26.exp17.CardAvatarsLayout", "com_bytedance_android_live_openplatform_impl_miniappcommon_explaincard_CardAvatarsLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(List<? extends ImageModel> list) {
        Object next;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<String> urls = ((ImageModel) it.next()).getUrls();
                if (urls != null) {
                    Iterator<T> it2 = urls.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            String str = (String) next;
                            if (str != null && str.length() != 0) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    String str2 = (String) next;
                    if (str2 != null) {
                        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
                        simpleDraweeView.setId(ViewCompat.generateViewId());
                        SceneContextHookUtil.setViewInvokePoint(simpleDraweeView, "com.bytedance.android.live.openplatform.impl.miniappcommon.explaincard.CardAvatarsLayout.generateAvatarView()");
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C1752906my.LIZ(simpleDraweeView.getContext(), 13.0f), (int) C1752906my.LIZ(simpleDraweeView.getContext(), 13.0f));
                        if (getChildCount() != 0) {
                            layoutParams.addRule(1, getChildAt(getChildCount() - 1).getId());
                            layoutParams.leftMargin = (int) C1752906my.LIZ(simpleDraweeView.getContext(), -5.0f);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
                        GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
                        RoundingParams roundingParamsAsCircle = RoundingParams.asCircle();
                        roundingParamsAsCircle.setBorder(-1, C1752906my.LIZ(simpleDraweeView.getContext(), 0.5f));
                        hierarchy.setRoundingParams(roundingParamsAsCircle);
                        simpleDraweeView.setImageURI(str2);
                        addView(simpleDraweeView);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardAvatarsLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
