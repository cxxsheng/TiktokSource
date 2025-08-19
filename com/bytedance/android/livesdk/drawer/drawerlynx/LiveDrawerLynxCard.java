package com.bytedance.android.livesdk.drawer.drawerlynx;

import X.C0B71;
import X.C0B72;
import X.C0E5W;
import X.C0XNL;
import X.C2284211EMe;
import X.C287100B6z;
import X.InterfaceC1214290hay;
import X.InterfaceC1421270myo;
import X.InterfaceC2283991ELi;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.business.container.AnnieXLiveCard;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.drawer.drawerlynx.LiveDrawerLynxCard;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.scroll.AndroidScrollView;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class LiveDrawerLynxCard extends FrameLayout implements InterfaceC1421270myo {
    public Room a;
    public boolean b;
    public final String c;
    public final Bundle d;
    public boolean e;
    public final Lazy f;
    public final Lazy g;
    public ViewPager h;
    public AndroidScrollView i;
    public final C0B72 j;
    public final long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6428m;

    public final Bundle getArguments() {
        return this.d;
    }

    public final Room getRoom() {
        return this.a;
    }

    public final boolean getShouldShowFollow() {
        return this.b;
    }

    public final String getSourceBtmToken() {
        return this.c;
    }

    public final HybridCard getMHybridCard() {
        return (HybridCard) this.g.getValue();
    }

    public final Uri getUri() {
        return (Uri) this.f.getValue();
    }

    public final C0B71 getPayLoad() throws JSONException {
        JsonObject jsonObject;
        String desktopParams;
        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, this.a);
        List<C2284211EMe> newDrawerTabList = null;
        if ((jsonTree instanceof JsonObject) && (jsonObject = (JsonObject) jsonTree) != null) {
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness == null || (desktopParams = iHostBusiness.getDesktopParams()) == null) {
                desktopParams = "others";
            }
            jsonObject.addProperty("launch_method", desktopParams);
        } else {
            jsonObject = null;
        }
        C287100B6z iContext = getIContext();
        IHostFeed iHostFeed = (IHostFeed) ServiceManager.getService(IHostFeed.class);
        if (iHostFeed != null) {
            newDrawerTabList = iHostFeed.getNewDrawerTabList();
        }
        return new C0B71(jsonObject, iContext, newDrawerTabList, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028 A[PHI: r11
      0x0028: PHI (r11v3 java.lang.String) = (r11v0 java.lang.String), (r11v4 java.lang.String) binds: [B:15:0x0026, B:13:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e A[PHI: r11
      0x002e: PHI (r11v2 java.lang.String) = (r11v0 java.lang.String), (r11v3 java.lang.String) binds: [B:15:0x0026, B:17:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003c A[PHI: r13
      0x003c: PHI (r13v4 java.lang.String) = (r13v0 java.lang.String), (r13v5 java.lang.String) binds: [B:24:0x003a, B:22:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0042 A[PHI: r13
      0x0042: PHI (r13v3 java.lang.String) = (r13v0 java.lang.String), (r13v4 java.lang.String) binds: [B:24:0x003a, B:26:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009f A[PHI: r7
      0x009f: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:49:0x009d, B:47:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a3 A[PHI: r7
      0x00a3: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:49:0x009d, B:51:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0122 A[PHI: r13 r14
      0x0122: PHI (r13v1 java.lang.String) = (r13v3 java.lang.String), (r13v4 java.lang.String) binds: [B:28:0x0043, B:26:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0122: PHI (r14v0 java.lang.String) = (r14v2 java.lang.String), (r14v3 java.lang.String) binds: [B:28:0x0043, B:26:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final X.C287100B6z getIContext() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.drawer.drawerlynx.LiveDrawerLynxCard.getIContext():X.0B6z");
    }

    public final void setRoom(Room room) {
        this.a = room;
    }

    public final void setShouldShowFollow(boolean z) {
        this.b = z;
    }

    public final void setSmartClientPreload(boolean z) {
        this.e = z;
    }

    public final void setInterceptor(InterfaceC2283991ELi drawerFeedAction) {
        Intrinsics.checkNotNullParameter(drawerFeedAction, "drawerFeedAction");
        drawerFeedAction.LJII(this.j);
    }

    public final void LIZ(boolean z) {
        if (z) {
            RxBus.LIZJ().LIZ(new LiveEvent(47));
        } else {
            RxBus.LIZJ().LIZ(new LiveEvent(48));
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.dra6.drawerlynx.LiveDrawerLynxCard", "com_bytedance_android_livesdk_drawer_drawerlynx_LiveDrawerLynxCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1421270myo
    public final void setMuteStatus(boolean z, boolean z2) {
        this.l = z;
        this.f6428m = z;
        LIZ(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0B72] */
    public LiveDrawerLynxCard(Context context, Room room, boolean z, String sourceBtmToken, Bundle bundle, boolean z2) {
        AnnieXLiveCard annieXLiveCard;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceBtmToken, "sourceBtmToken");
        this.a = room;
        this.b = z;
        this.c = sourceBtmToken;
        this.d = bundle;
        this.e = z2;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 199));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS531S0200000_6(context, this, 46));
        this.j = new InterfaceC1214290hay() { // from class: X.0B72
            public float LIZ;

            @Override // X.InterfaceC1214290hay
            public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                View hybridView;
                LynxView lynxView;
                View childAt;
                ViewPager viewPager;
                ViewGroup viewGroup;
                ViewPager viewPager2;
                if (motionEvent == null) {
                    return false;
                }
                try {
                    float rawX = motionEvent.getRawX();
                    float rawY = motionEvent.getRawY();
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action == 2) {
                            int i = (int) rawX;
                            int i2 = (int) rawY;
                            if (!LIZ(this.LIZIZ, i, i2)) {
                                return false;
                            }
                            if (rawX < this.LIZ) {
                                return true;
                            }
                            ViewPager viewPager3 = this.LIZIZ.h;
                            if ((viewPager3 == null || viewPager3.getCurrentItem() != 0 || !LIZ(this.LIZIZ.i, i, i2)) && (viewPager2 = this.LIZIZ.h) != null && viewPager2.getCurrentItem() == 0 && LIZ(this.LIZIZ.h, i, i2)) {
                                return false;
                            }
                        }
                    } else {
                        this.LIZ = rawX;
                        HybridCard mHybridCard = this.LIZIZ.getMHybridCard();
                        AndroidScrollView androidScrollView = null;
                        if (mHybridCard != null) {
                            hybridView = mHybridCard.getHybridView();
                        } else {
                            hybridView = null;
                        }
                        if ((hybridView instanceof LynxView) && (lynxView = (LynxView) hybridView) != null) {
                            LiveDrawerLynxCard liveDrawerLynxCard = this.LIZIZ;
                            if (liveDrawerLynxCard.h == null) {
                                View viewFindViewByIdSelector = lynxView.findViewByIdSelector("viewpager");
                                if ((viewFindViewByIdSelector instanceof LinearLayout) && (viewGroup = (ViewGroup) viewFindViewByIdSelector) != null) {
                                    childAt = viewGroup.getChildAt(0);
                                } else {
                                    childAt = null;
                                }
                                if (childAt instanceof ViewPager) {
                                    viewPager = (ViewPager) childAt;
                                } else {
                                    viewPager = null;
                                }
                                liveDrawerLynxCard.h = viewPager;
                            }
                            if (liveDrawerLynxCard.i == null) {
                                View viewFindViewByIdSelector2 = lynxView.findViewByIdSelector("history-content");
                                if (viewFindViewByIdSelector2 instanceof AndroidScrollView) {
                                    androidScrollView = (AndroidScrollView) viewFindViewByIdSelector2;
                                }
                                liveDrawerLynxCard.i = androidScrollView;
                                return true;
                            }
                        }
                    }
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.dra6.drawerlynx.LiveDrawerLynxCard$mTouchInterceptor$1", "ointtoe", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                return true;
            }

            public final boolean LIZ(View view, int i, int i2) {
                if (view == null) {
                    return false;
                }
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                int measuredWidth = view.getMeasuredWidth() + i3;
                int measuredHeight = view.getMeasuredHeight() + i4;
                if (i4 > i2 || i2 > measuredHeight || i < i3 || i > measuredWidth) {
                    return false;
                }
                return true;
            }
        };
        this.k = System.currentTimeMillis();
        HybridCard mHybridCard = getMHybridCard();
        if (mHybridCard != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mHybridCard, new FrameLayout.LayoutParams(-1, -1));
        }
        HybridCard mHybridCard2 = getMHybridCard();
        if (mHybridCard2 != null) {
            addView(mHybridCard2, 0);
        }
        HybridCard mHybridCard3 = getMHybridCard();
        if ((mHybridCard3 instanceof AnnieXLiveCard) && (annieXLiveCard = (AnnieXLiveCard) mHybridCard3) != null) {
            annieXLiveCard.g.registerWeakHolder(InterfaceC1421270myo.class, this);
        }
        if (this.e) {
            setVisibility(8);
            HybridCard mHybridCard4 = getMHybridCard();
            if (mHybridCard4 != null) {
                mHybridCard4.hide();
            }
            if (this.l && !this.f6428m) {
                LIZ(false);
            }
            this.k = 0L;
        }
    }
}
