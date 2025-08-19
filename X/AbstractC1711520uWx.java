package X;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.EnterpriseMessageCardType;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1711520uWx extends AbstractC1707290uQ8 {
    public long b;
    public long c;
    public boolean d;
    public BulletContainerView e;
    public final C1727910uxO f;

    public abstract int getLayoutRes();

    public final IBulletLifeCycle.Base getBulletLoadLifecycle() {
        return this.f;
    }

    public final BulletContainerView getBulletView() {
        return this.e;
    }

    @Override // X.AbstractC1707290uQ8
    public final void D1() throws Throwable {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getLayoutRes(), this, true);
        this.e = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.csx);
        this.d = true;
        this.b = System.currentTimeMillis();
    }

    public final void setBulletView(BulletContainerView bulletContainerView) {
        this.e = bulletContainerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0uxO] */
    public AbstractC1711520uWx(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new IBulletLifeCycle.Base() { // from class: X.0uxO
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                this.a.H1(true);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri, e);
                this.a.H1(false);
            }
        };
    }

    public final void H1(boolean z) {
        String cardName;
        if (this.d) {
            this.c = System.currentTimeMillis();
            EnterpriseMessageCardType messageCardType = getMessageCardType();
            if (messageCardType != null) {
                cardName = messageCardType.getCardName();
            } else {
                cardName = null;
            }
            C951910alm.LIZ(Integer.valueOf(z ? 1 : 0), Long.valueOf(this.c - this.b), "lynx", cardName);
            this.d = false;
        }
    }

    @Override // X.AbstractC1707290uQ8, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.ly.ba.EnterpriseLynxCardBaseView", "com_ss_android_ugc_aweme_enterprise_messagecard_view_lynx_base_EnterpriseLynxCardBaseView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
