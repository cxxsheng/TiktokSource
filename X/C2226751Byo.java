package X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.lynx.BdpGameBulletService;
import defpackage.v2;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Byo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226751Byo extends BulletCardView {
    public String a;
    public boolean b;
    public AtomicBoolean c;
    public IBulletLifeCycle d;
    public View.OnLayoutChangeListener e;
    public boolean f;

    public final boolean getCanTouch() {
        return this.b;
    }

    public final IBulletLifeCycle getLifeCycle() {
        return this.d;
    }

    public final View.OnLayoutChangeListener getListener() {
        return this.e;
    }

    public final String getMpId() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        BdpAppContext appContextByAppId;
        ViewGroup viewGroup;
        FeedDirectPlayCardService feedDirectPlayCardService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mp_id=");
        sb.append(this.a);
        BdpLogger.i("GameBullet_CardView", "onAttachedToWindow", StringBuilderCache.release(sb));
        if (this.c.compareAndSet(true, false) || ((appContextByAppId = AppContextManager.getAppContextByAppId(this.a)) != null && (feedDirectPlayCardService = (FeedDirectPlayCardService) appContextByAppId.getService(FeedDirectPlayCardService.class)) != null && feedDirectPlayCardService.launchFromFeedDirectPlay())) {
            View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.1Byq
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        C2226371ByC.LIZJ(this.a.getMpId(), null, "onLayoutChange", 6);
                    }
                }
            };
            this.e = onLayoutChangeListener;
            addOnLayoutChangeListener(onLayoutChangeListener);
            super.onAttachedToWindow();
            IBulletLifeCycle iBulletLifeCycle = this.d;
            if (iBulletLifeCycle != null) {
                iBulletLifeCycle.onBulletViewCreate();
            }
            IBulletLifeCycle iBulletLifeCycle2 = this.d;
            if (iBulletLifeCycle2 != null) {
                iBulletLifeCycle2.onOpen();
                return;
            }
            return;
        }
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        FeedDirectPlayCardService feedDirectPlayCardService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mp_id=");
        sb.append(this.a);
        BdpLogger.i("GameBullet_CardView", "onDetachedFromWindow", StringBuilderCache.release(sb));
        super.onDetachedFromWindow();
        View.OnLayoutChangeListener onLayoutChangeListener = this.e;
        if (onLayoutChangeListener != null) {
            removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(this.a);
        if (appContextByAppId != null && (feedDirectPlayCardService = (FeedDirectPlayCardService) appContextByAppId.getService(FeedDirectPlayCardService.class)) != null && feedDirectPlayCardService.launchFromFeedDirectPlay()) {
            return;
        }
        IBulletLifeCycle iBulletLifeCycle = this.d;
        if (iBulletLifeCycle != null) {
            iBulletLifeCycle.onClose();
        }
        release();
    }

    public final void setCanTouch(boolean z) {
        this.b = z;
    }

    public final void setLifeCycle(IBulletLifeCycle iBulletLifeCycle) {
        this.d = iBulletLifeCycle;
    }

    public final void setListener(View.OnLayoutChangeListener onLayoutChangeListener) {
        this.e = onLayoutChangeListener;
    }

    public final void setMpId(String str) {
        this.a = str;
    }

    public final void setFirstAttach(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.c = atomicBoolean;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.b) {
            return super.dispatchTouchEvent(ev);
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.mi.ly.v.CardView", "com_bytedance_bdp_app_minigame_lynx_view_CardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2226751Byo(Context context, String str) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = str;
        this.c = new AtomicBoolean(true);
        this.f = true;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws Resources.NotFoundException {
        View viewRealView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadUriSuccess(uri, iKitViewService);
        if (BdpLogger.isLocalTest()) {
            BdpGameBulletService bdpGameBulletService = (BdpGameBulletService) BdpManager.getInst().getService(BdpGameBulletService.class);
            if (iKitViewService != null) {
                viewRealView = iKitViewService.realView();
            } else {
                viewRealView = null;
            }
            bdpGameBulletService.handleBulletCardTagClick(this, viewRealView);
        }
    }
}
