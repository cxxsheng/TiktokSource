package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.interactors.LikeClickInteractor;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.view.HadesGuideItemView;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.view.HadesItemView;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.view.ImAutoLayerTabLayout;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1707240uQ3 extends ImAutoLayerTabLayout {
    public InterfaceC1707260uQ5 f;
    public final Map<String, InterfaceC1707270uQ6> g;

    public void LIZIZ() {
    }

    public boolean getUseCache() {
        return false;
    }

    public final Map<String, InterfaceC1707270uQ6> getItemViewsMap() {
        return this.g;
    }

    public final InterfaceC1707260uQ5 getItemOperator() {
        InterfaceC1707260uQ5 interfaceC1707260uQ5 = this.f;
        if (interfaceC1707260uQ5 != null) {
            return interfaceC1707260uQ5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itemOperator");
        return null;
    }

    public final void setItemOperator(InterfaceC1707260uQ5 interfaceC1707260uQ5) {
        Intrinsics.checkNotNullParameter(interfaceC1707260uQ5, "<set-?>");
        this.f = interfaceC1707260uQ5;
    }

    public final void setLikeAndReadInteractor(InterfaceC1449805fB likeAndReadInterator) {
        Intrinsics.checkNotNullParameter(likeAndReadInterator, "likeAndReadInterator");
        getItemOperator().LIZIZ(likeAndReadInterator);
    }

    public final void setLikeClickInteractor(LikeClickInteractor likeClickInteractor) {
        Intrinsics.checkNotNullParameter(likeClickInteractor, "likeClickInteractor");
        getItemOperator().LIZJ(likeClickInteractor);
    }

    public final void setLikePanelShowExpandInteractor(InterfaceC1702280uI3 likePanelShowExpandInteractor) {
        Intrinsics.checkNotNullParameter(likePanelShowExpandInteractor, "likePanelShowExpandInteractor");
        getItemOperator().LIZLLL(likePanelShowExpandInteractor);
    }

    @Override // com.ss.android.ugc.aweme.im.business.readedpage.hades.view.ImAutoLayerTabLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.readedpage.had.v.ImHadesGroupView", "com_ss_android_ugc_aweme_im_business_readedpage_hades_view_ImHadesGroupView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1707240uQ3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public InterfaceC1707270uQ6 LIZ(String key, List<C1707120uPr> items) {
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(items, "items");
        if (Intrinsics.areEqual(key, "im_fast_guide")) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = new HadesGuideItemView(context);
        } else {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getItemOperator().LJFF(), this, false);
            if (!(callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof HadesItemView)) {
                throw new Exception("xml itemView must be HadesItemView.");
            }
        }
        InterfaceC1707270uQ6 interfaceC1707270uQ6 = (InterfaceC1707270uQ6) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        interfaceC1707270uQ6.LJ(getItemOperator());
        interfaceC1707270uQ6.LIZIZ(false);
        return interfaceC1707270uQ6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1707240uQ3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = new LinkedHashMap();
    }
}
