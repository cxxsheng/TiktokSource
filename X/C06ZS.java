package X;

import Y.AConsumerS91S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.clearscreen.ZoomType;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenLogUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.06ZS, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C06ZS implements C06OH {
    public static final /* synthetic */ int LJJIJL = 0;
    public final DataCenter LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public float LIZLLL;
    public double LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public final WeakReference<View> LJIIJ;
    public WeakReference<View> LJIIJJI;
    public final WeakReference<Context> LJIIL;
    public final ZoomType LJIILIIL;
    public WeakReference<LiveVerticalViewPager> LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public float LJIJI;
    public float LJIJJ;
    public float LJIJJLI;
    public float LJIL;
    public float LJJ;
    public float LJJI;
    public C06ZV LJJIFFI;
    public C06ZV LJJII;
    public C06ZV LJJIII;
    public float LJJIIJ;
    public float LJJIIJZLJL;
    public float LJJIIZ;
    public float LJJIIZI;
    public final CompositeDisposable LJJIJ;
    public boolean LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public final Lazy LJJIJIL;

    public void LJIIZILJ() {
    }

    public void LJIJI() {
        LJIJJ();
        LJIJJLI();
    }

    public final boolean LJI() {
        return ((Boolean) this.LJJIJIL.getValue()).booleanValue();
    }

    public void LJIJJ() {
        this.LJFF = 0.0f;
        this.LJII = 0.0f;
        this.LJI = 0.0f;
        this.LJIIIIZZ = 0.0f;
        this.LJIILL = false;
        this.LJIILLIIL = false;
        this.LJIIZILJ = false;
        this.LJIJ = false;
        this.LJ = 0.0d;
    }

    public static boolean LJIILIIL() {
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if (!C270180Abd.LIZ(linkMode, 2) && !C270180Abd.LIZ(linkMode, 8) && !C270180Abd.LIZ(linkMode, 32)) {
            return false;
        }
        return true;
    }

    public final boolean LJIIL() {
        IRoom iRoom;
        Map<String, Long> linkMap;
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null && (iRoom = (IRoom) dataCenter.get("data_room", (String) null)) != null && (linkMap = iRoom.getLinkMap()) != null && linkMap.get("7") != null) {
            return true;
        }
        return false;
    }

    public void LJIILL() {
        String str;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        HashMap map = new HashMap();
        Lazy lazy = ClearScreenHelper.LIZ;
        String str2 = "0";
        if (!ClearScreenHelper.LJIIIIZZ(this.LIZ)) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_under_screen_clear", str);
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
            str2 = currentUserIdStr;
        }
        map.put("user_id", str2);
        ClearScreenLogUtils.Companion.LIZJ("livesdk_pitch_enlarge", map);
    }

    public static boolean LJIILJJIL() {
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Map<String, Long> map;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        if (C1662406Wd.LIZ.getValue().booleanValue()) {
            InterfaceC1663606Wp pkService = ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).getPkService();
            if (pkService != null && pkService.LJFF() != 0) {
                return true;
            }
            return false;
        }
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if ((roomContextLIZLLL2 != null && (room2 = roomContextLIZLLL2.getRoom()) != null && (value2 = room2.getValue()) != null && value2.getLinkMicInfo() != null) || ((roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (map = value.linkMap) != null && map.containsKey(ProfileManager.VERSION))) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJJI() {
        DataCenter dataCenter;
        DataCenter dataCenter2;
        DataCenter dataCenter3;
        IRoom iRoom;
        DataCenter dataCenter4;
        DataCenter dataCenter5;
        DataCenter dataCenter6;
        IRoom iRoom2;
        if (LJI()) {
            return false;
        }
        if (!LJIILIIL() && !LJIIL() && !LJIILJJIL()) {
            if (!C1577005zh.LIZ.getValue().booleanValue() || (dataCenter4 = this.LIZ) == null || !DataCenterExtensionsKt.isPortrait(dataCenter4, true) || (((dataCenter5 = this.LIZ) != null && (iRoom2 = (IRoom) dataCenter5.get("data_room", (String) null)) != null && iRoom2.isLiveTypeAudio()) || ((dataCenter6 = this.LIZ) != null && Intrinsics.areEqual(dataCenter6.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE)))) {
                return false;
            }
            return true;
        }
        if (!C1662906Wi.LIZ.getValue().booleanValue() || !C1577005zh.LIZ.getValue().booleanValue() || (dataCenter = this.LIZ) == null || !DataCenterExtensionsKt.isPortrait(dataCenter, true) || (((dataCenter2 = this.LIZ) != null && (iRoom = (IRoom) dataCenter2.get("data_room", (String) null)) != null && iRoom.isLiveTypeAudio()) || ((dataCenter3 = this.LIZ) != null && Intrinsics.areEqual(dataCenter3.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE)))) {
            return false;
        }
        return true;
    }

    public void LJIJJLI() {
        View view;
        View view2;
        WeakReference<View> weakReference;
        View view3;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        View view4;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator listener2;
        this.LJJIIJ = 0.0f;
        this.LJJIIJZLJL = 0.0f;
        this.LJJIIZ = 0.0f;
        this.LJJIIZI = 0.0f;
        WeakReference<View> weakReference2 = this.LJIIJ;
        if (weakReference2 != null && (view4 = weakReference2.get()) != null && (viewPropertyAnimatorAnimate2 = view4.animate()) != null && (viewPropertyAnimatorTranslationX2 = viewPropertyAnimatorAnimate2.translationX(0.0f)) != null && (viewPropertyAnimatorTranslationY2 = viewPropertyAnimatorTranslationX2.translationY(0.0f)) != null && (duration2 = viewPropertyAnimatorTranslationY2.setDuration(200L)) != null && (listener2 = duration2.setListener(new AnimatorListenerAdapter() { // from class: X.06Wu
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDn1;
                Intrinsics.checkNotNullParameter(animation, "animation");
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1162204ZtDn1 = roomContextLIZLLL.Dn1()) != null) {
                    interfaceC1162204ZtDn1.setValue(Boolean.FALSE);
                }
                RxBus.LIZJ().LIZ(new C1663406Wn(false, this.a.LJIILIIL));
                this.a.LJIJ(false);
            }
        })) != null) {
            listener2.start();
        }
        C1662906Wi c1662906Wi = C1662906Wi.LIZ;
        if (c1662906Wi.getValue().booleanValue() && (weakReference = this.LJIIJJI) != null && (view3 = weakReference.get()) != null && (viewPropertyAnimatorAnimate = view3.animate()) != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAnimate.translationX(0.0f)) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorTranslationX.translationY(0.0f)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(200L)) != null && (listener = duration.setListener(new AnimatorListenerAdapter() { // from class: X.06Wv
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDn1;
                Intrinsics.checkNotNullParameter(animation, "animation");
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1162204ZtDn1 = roomContextLIZLLL.Dn1()) != null) {
                    interfaceC1162204ZtDn1.setValue(Boolean.FALSE);
                }
                RxBus.LIZJ().LIZ(new C1663406Wn(false, this.a.LJIILIIL));
                this.a.LJIJ(false);
            }
        })) != null) {
            listener.start();
        }
        LJJI(1.0f);
        float f = this.LJIJI;
        float f2 = this.LJIJJ;
        WeakReference<View> weakReference3 = this.LJIIJ;
        if (weakReference3 != null && (view2 = weakReference3.get()) != null) {
            view2.setPivotX(f);
        }
        WeakReference<View> weakReference4 = this.LJIIJ;
        if (weakReference4 != null && (view = weakReference4.get()) != null) {
            view.setPivotY(f2);
        }
        if (c1662906Wi.getValue().booleanValue()) {
            LJIL(this.LJJ, this.LJJI);
        }
        this.LJIJI = 0.0f;
        this.LJIJJ = 0.0f;
        this.LJJ = 0.0f;
        this.LJJI = 0.0f;
    }

    @Override // X.C06OH
    public boolean LIZLLL(ViewGroup gestureDetectLayout) {
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        return false;
    }

    public final void LJIJ(boolean z) {
        LiveVerticalViewPager liveVerticalViewPager;
        WeakReference<LiveVerticalViewPager> weakReference = this.LJIILJJIL;
        if (weakReference != null && (liveVerticalViewPager = weakReference.get()) != null) {
            liveVerticalViewPager.requestDisallowInterceptTouchEvent(z);
        }
    }

    public final void LJ(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        WeakReference<LiveVerticalViewPager> weakReference = this.LJIILJJIL;
        if (weakReference == null || weakReference.get() == null) {
            ViewGroup viewGroupLJFF = LJFF(viewGroup);
            if (viewGroupLJFF instanceof LiveVerticalViewPager) {
                this.LJIILJJIL = new WeakReference<>(viewGroupLJFF);
            }
        }
    }

    public final ViewGroup LJFF(View viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (viewGroup instanceof LiveVerticalViewPager) {
            return (ViewGroup) viewGroup;
        }
        Object parent = viewGroup.getParent();
        if (parent instanceof View) {
            return LJFF((View) parent);
        }
        return null;
    }

    public static double LJJII(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getPointerCount() == 2) {
            float x = event.getX(0) - event.getX(1);
            float y = event.getY(0) - event.getY(1);
            return Math.sqrt((x * x) + (y * y));
        }
        return 0.0d;
    }

    public void LJIIJ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJJIJIIJI = false;
        if (!this.LJIIZILJ && !this.LJIJ) {
            if (this.LJIILLIIL && C06ZY.LIZ.getValue().booleanValue()) {
                LJIJI();
            }
        } else {
            LJIJI();
        }
        this.LJJIJIIJIL = false;
    }

    public void LJIILLIIL(ViewGroup gestureDetectLayout) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDn1;
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        LJ(gestureDetectLayout);
        LJIJ(true);
        Lazy lazy = ClearScreenHelper.LIZ;
        if (ClearScreenHelper.LJIIIIZZ(this.LIZ)) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1162204ZtDn1 = roomContextLIZLLL.Dn1()) != null) {
                interfaceC1162204ZtDn1.setValue(Boolean.TRUE);
            }
            RxBus.LIZJ().LIZ(new C1663406Wn(true, this.LJIILIIL));
        }
    }

    public void LJIIIIZZ(MotionEvent event) {
        int i;
        int i2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(event, "event");
        int pointerCount = event.getPointerCount();
        if (pointerCount == 2) {
            if (this.LJIILLIIL && this.LJIILL && !this.LJJIJIIJI) {
                C06ZV c06zv = this.LJJIFFI;
                if (c06zv != null) {
                    i = c06zv.LIZIZ;
                } else {
                    i = 0;
                }
                float x = event.getX(i);
                C06ZV c06zv2 = this.LJJIFFI;
                if (c06zv2 != null) {
                    i2 = c06zv2.LIZIZ;
                } else {
                    i2 = 0;
                }
                float y = event.getY(i2);
                C06ZV c06zv3 = this.LJJII;
                if (c06zv3 != null) {
                    i3 = c06zv3.LIZIZ;
                } else {
                    i3 = 1;
                }
                float x2 = event.getX(i3);
                C06ZV c06zv4 = this.LJJII;
                if (c06zv4 != null) {
                    i4 = c06zv4.LIZIZ;
                } else {
                    i4 = 1;
                }
                float y2 = event.getY(i4);
                float f = 2;
                float f2 = ((x - this.LJFF) / f) + ((x2 - this.LJI) / f);
                float f3 = ((y - this.LJII) / f) + ((y2 - this.LJIIIIZZ) / f);
                LJJIFFI(f2, f3);
                LJJ(f2, f3);
                this.LJIJ = true;
                double dLJJII = LJJII(event) - this.LJ;
                if (dLJJII != 0.0d) {
                    this.LJIIZILJ = true;
                    LJJI(Math.max(this.LIZJ, Math.min(this.LIZIZ, (float) ((1 + (dLJJII / ScreenUtils.getScreenWidth())) * this.LIZLLL))));
                    return;
                }
                return;
            }
            return;
        }
        if (pointerCount != 1 || !this.LJIILLIIL || this.LJJIJIIJI) {
            return;
        }
        LJJIFFI((event.getX() - this.LJJIIJ) + this.LJJIIZ, (event.getY() - this.LJJIIJZLJL) + this.LJJIIZI);
        this.LJIJ = true;
    }

    public void LJIIIZ(MotionEvent event) {
        int i;
        float translationX;
        View view;
        View view2;
        View view3;
        View view4;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getPointerCount() == 2 && !this.LJJIJIIJI) {
            int i2 = 0;
            this.LJIILL = false;
            C06ZV c06zv = this.LJJIFFI;
            if (c06zv != null && c06zv.LIZ == event.getPointerId(event.getActionIndex())) {
                this.LJJIII = this.LJJII;
            } else {
                this.LJJIII = this.LJJIFFI;
            }
            C06ZV c06zv2 = this.LJJIII;
            if (c06zv2 != null) {
                i = c06zv2.LIZ;
            } else {
                i = 0;
            }
            this.LJJIIJ = event.getX(event.findPointerIndex(i));
            C06ZV c06zv3 = this.LJJIII;
            if (c06zv3 != null) {
                i2 = c06zv3.LIZ;
            }
            this.LJJIIJZLJL = event.getY(event.findPointerIndex(i2));
            WeakReference<View> weakReference = this.LJIIJ;
            float translationY = 0.0f;
            if (weakReference != null && (view4 = weakReference.get()) != null) {
                translationX = view4.getTranslationX();
            } else {
                translationX = 0.0f;
            }
            this.LJJIIZ = translationX;
            WeakReference<View> weakReference2 = this.LJIIJ;
            if (weakReference2 != null && (view3 = weakReference2.get()) != null) {
                translationY = view3.getTranslationY();
            }
            this.LJJIIZI = translationY;
            if (C1662906Wi.LIZ.getValue().booleanValue()) {
                WeakReference<View> weakReference3 = this.LJIIJJI;
                if (weakReference3 != null && (view2 = weakReference3.get()) != null) {
                    view2.getTranslationX();
                }
                WeakReference<View> weakReference4 = this.LJIIJJI;
                if (weakReference4 != null && (view = weakReference4.get()) != null) {
                    view.getTranslationY();
                }
            }
        }
    }

    public void LJJI(final float f) {
        boolean z;
        float fFloatValue;
        View view;
        View view2;
        View view3;
        View view4;
        View view5;
        WeakReference<View> weakReference = this.LJIIJ;
        if (weakReference != null && (view5 = weakReference.get()) != null) {
            view5.setScaleX(f);
        }
        WeakReference<View> weakReference2 = this.LJIIJ;
        if (weakReference2 != null && (view4 = weakReference2.get()) != null) {
            view4.setScaleY(f);
        }
        if (C1662906Wi.LIZ.getValue().booleanValue()) {
            WeakReference<View> weakReference3 = this.LJIIJJI;
            if (weakReference3 != null && (view3 = weakReference3.get()) != null) {
                view3.setScaleX(f);
            }
            WeakReference<View> weakReference4 = this.LJIIJJI;
            if (weakReference4 != null && (view2 = weakReference4.get()) != null) {
                view2.setScaleY(f);
            }
        }
        Lazy lazy = ClearScreenHelper.LIZ;
        if (!ClearScreenHelper.LJIIIIZZ(this.LIZ) && LJIIJJI() && new SSettingKey<Boolean>() { // from class: X.06ZW
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            try {
                WeakReference<Context> weakReference5 = this.LJIIL;
                if (weakReference5 != null) {
                    Intrinsics.checkNotNull(weakReference5);
                    Context context = weakReference5.get();
                    if (context != null && (context instanceof Activity)) {
                        if (this.LJIIIZ != 0.0f) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            ((ILiveBrightnessService) ServiceManager.LJIIJ(ILiveBrightnessService.class)).adjustWindowBright((Activity) context, f / 3);
                        } else {
                            C06ZX c06zx = new SSettingKey<Boolean>() { // from class: X.06ZX
                                {
                                    Boolean bool = Boolean.TRUE;
                                }
                            };
                            if (c06zx.getValue().booleanValue()) {
                                ((ILiveBrightnessService) ServiceManager.LJIIJ(ILiveBrightnessService.class)).resetSystemBright((Activity) context);
                            }
                            Float fAdjustWindowBright = ((ILiveBrightnessService) ServiceManager.LJIIJ(ILiveBrightnessService.class)).adjustWindowBright((Activity) context, f / 3);
                            if (fAdjustWindowBright != null) {
                                fFloatValue = fAdjustWindowBright.floatValue();
                            } else {
                                fFloatValue = 0.0f;
                            }
                            this.LJIIIZ = fFloatValue;
                            if (c06zx.getValue().booleanValue() && this.LJIIIZ == -1.0f) {
                                return;
                            }
                        }
                        if (f == 1.0f) {
                            ((ILiveBrightnessService) ServiceManager.LJIIJ(ILiveBrightnessService.class)).setBright((Activity) context, this.LJIIIZ);
                            WeakReference<View> weakReference6 = this.LJIIJ;
                            if (weakReference6 != null && (view = weakReference6.get()) != null) {
                                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.06ZO
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        DataCenter dataCenter = this.a.LIZ;
                                        if (dataCenter != null) {
                                            dataCenter.lambda$put$1("data_video_scale_value", Float.valueOf(f));
                                        }
                                    }
                                });
                            }
                            this.LJIIIZ = 0.0f;
                            if (new SSettingKey<Boolean>() { // from class: X.06ZX
                                {
                                    Boolean bool = Boolean.TRUE;
                                }
                            }.getValue().booleanValue()) {
                                ((ILiveBrightnessService) ServiceManager.LJIIJ(ILiveBrightnessService.class)).resetSystemBright((Activity) context);
                                return;
                            }
                            return;
                        }
                        DataCenter dataCenter = this.LIZ;
                        if (dataCenter != null) {
                            dataCenter.lambda$put$1("data_video_scale_value", Float.valueOf(f));
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.cle3.GestureBaseBehavior", "sesca1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.C06OH
    public final boolean LIZJ(MotionEvent motionEvent, ViewGroup viewGroup) {
        C1542005u3.LIZ(viewGroup, motionEvent);
        return false;
    }

    @Override // X.C06OH
    public boolean LIZ(MotionEvent ev, ViewGroup gestureDetectLayout) {
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        Intrinsics.checkNotNullParameter(ev, "ev");
        return false;
    }

    public final void LJIL(float f, float f2) {
        View view;
        View view2;
        WeakReference<View> weakReference = this.LJIIJJI;
        if (weakReference != null && (view2 = weakReference.get()) != null) {
            view2.setPivotX(f);
        }
        WeakReference<View> weakReference2 = this.LJIIJJI;
        if (weakReference2 != null && (view = weakReference2.get()) != null) {
            view.setPivotY(f2);
        }
    }

    public void LJJIFFI(float f, float f2) {
        View view;
        View view2;
        WeakReference<View> weakReference = this.LJIIJ;
        if (weakReference != null && (view2 = weakReference.get()) != null) {
            view2.setTranslationX(f);
        }
        WeakReference<View> weakReference2 = this.LJIIJ;
        if (weakReference2 != null && (view = weakReference2.get()) != null) {
            view.setTranslationY(f2);
        }
    }

    public void LJJ(float f, float f2) {
        View view;
        View view2;
        if (C1662906Wi.LIZ.getValue().booleanValue()) {
            WeakReference<View> weakReference = this.LJIIJJI;
            if (weakReference != null && (view2 = weakReference.get()) != null) {
                view2.setTranslationX(f);
            }
            WeakReference<View> weakReference2 = this.LJIIJJI;
            if (weakReference2 != null && (view = weakReference2.get()) != null) {
                view.setTranslationY(f2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008c A[Catch: IllegalArgumentException -> 0x0098, TryCatch #0 {IllegalArgumentException -> 0x0098, blocks: (B:29:0x0068, B:39:0x007d, B:40:0x0081, B:43:0x0088, B:44:0x008c, B:45:0x0090), top: B:56:0x0068 }] */
    @Override // X.C06OH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LIZIZ(android.view.MotionEvent r7, android.view.ViewGroup r8) {
        /*
            r6 = this;
            java.lang.String r0 = "gestureDetectLayout"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.Lazy r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LIZ
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r6.LIZ
            boolean r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LJIIIIZZ(r0)
            r5 = 0
            if (r0 != 0) goto L1c
            boolean r0 = r6.LJIIJJI()
            if (r0 != 0) goto L1c
            return r5
        L1c:
            boolean r0 = r6.LJI()
            if (r0 == 0) goto L23
            return r5
        L23:
            X.06ZZ r0 = X.C06ZZ.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = 2
            if (r0 == 0) goto L3c
            int r0 = r7.getPointerCount()
            if (r0 <= r3) goto L3c
            r6.LJIJI()
            return r5
        L3c:
            X.04YG r4 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r6.LIZ
            r0 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r4, r2, r0, r3)
            if (r0 == 0) goto L66
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            if (r0 == 0) goto L66
            boolean r0 = r0.isVrRoom()
        L5a:
            r2 = 1
            if (r0 != 0) goto Lc3
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r6.LIZ
            boolean r0 = com.bytedance.android.livesdk.chatroom.utils.VrUtils.LJIJ(r0)
            if (r0 != 0) goto Lc3
            goto L68
        L66:
            r0 = 0
            goto L5a
        L68:
            int r0 = r7.getAction()     // Catch: java.lang.IllegalArgumentException -> L98
            r1 = r0 & 255(0xff, float:3.57E-43)
            if (r1 == 0) goto L90
            if (r1 == r2) goto L8c
            if (r1 == r3) goto L88
            r0 = 3
            if (r1 == r0) goto L8c
            r0 = 5
            if (r1 == r0) goto L81
            r0 = 6
            if (r1 != r0) goto Lb9
            r6.LJIIIZ(r7)     // Catch: java.lang.IllegalArgumentException -> L98
            goto Lb9
        L81:
            boolean r0 = r6.LJII(r7, r8)     // Catch: java.lang.IllegalArgumentException -> L98
            if (r0 == 0) goto Lb9
            return r2
        L88:
            r6.LJIIIIZZ(r7)     // Catch: java.lang.IllegalArgumentException -> L98
            goto Lb9
        L8c:
            r6.LJIIJ(r7)     // Catch: java.lang.IllegalArgumentException -> L98
            goto Lb9
        L90:
            X.06ZV r0 = new X.06ZV     // Catch: java.lang.IllegalArgumentException -> L98
            r0.<init>(r7)     // Catch: java.lang.IllegalArgumentException -> L98
            r6.LJJIFFI = r0     // Catch: java.lang.IllegalArgumentException -> L98
            goto Lb9
        L98:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.cle3.GestureBaseBehavior"
            java.lang.String r2 = "otoe"
            java.lang.String r1 = "java/lang/IllegalArgumentException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "IllegalArgumentException error: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "GestureBaseBehavior"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
        Lb9:
            boolean r0 = r6.LJIJ
            if (r0 != 0) goto Lc1
            boolean r0 = r6.LJIIZILJ
            if (r0 == 0) goto Lc2
        Lc1:
            r5 = 1
        Lc2:
            return r5
        Lc3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C06ZS.LIZIZ(android.view.MotionEvent, android.view.ViewGroup):boolean");
    }

    public boolean LJII(MotionEvent event, ViewGroup gestureDetectLayout) {
        float pivotX;
        float pivotY;
        int i;
        int i2;
        int i3;
        int i4;
        View view;
        View view2;
        View view3;
        View view4;
        float pivotX2;
        View view5;
        View view6;
        View view7;
        View view8;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        int pointerCount = event.getPointerCount();
        if (pointerCount == 2) {
            if (!this.LJJIJIIJI) {
                if (!this.LJIIZILJ && !this.LJIJ) {
                    this.LJJII = new C06ZV(event);
                    LJIILLIIL(gestureDetectLayout);
                    WeakReference<View> weakReference = this.LJIIJ;
                    float pivotY2 = 0.0f;
                    if (weakReference != null && (view8 = weakReference.get()) != null) {
                        pivotX = view8.getPivotX();
                    } else {
                        pivotX = 0.0f;
                    }
                    this.LJIJI = pivotX;
                    WeakReference<View> weakReference2 = this.LJIIJ;
                    if (weakReference2 != null && (view7 = weakReference2.get()) != null) {
                        pivotY = view7.getPivotY();
                    } else {
                        pivotY = 0.0f;
                    }
                    this.LJIJJ = pivotY;
                    if (C1662906Wi.LIZ.getValue().booleanValue()) {
                        WeakReference<View> weakReference3 = this.LJIIJJI;
                        if (weakReference3 != null && (view6 = weakReference3.get()) != null) {
                            pivotX2 = view6.getPivotX();
                        } else {
                            pivotX2 = 0.0f;
                        }
                        this.LJJ = pivotX2;
                        WeakReference<View> weakReference4 = this.LJIIJJI;
                        if (weakReference4 != null && (view5 = weakReference4.get()) != null) {
                            pivotY2 = view5.getPivotY();
                        }
                        this.LJJI = pivotY2;
                    }
                    C06ZV c06zv = this.LJJIFFI;
                    if (c06zv != null) {
                        i = c06zv.LIZIZ;
                    } else {
                        i = 0;
                    }
                    this.LJFF = event.getX(i);
                    C06ZV c06zv2 = this.LJJIFFI;
                    if (c06zv2 != null) {
                        i2 = c06zv2.LIZIZ;
                    } else {
                        i2 = 0;
                    }
                    this.LJII = event.getY(i2);
                    C06ZV c06zv3 = this.LJJII;
                    if (c06zv3 != null) {
                        i3 = c06zv3.LIZIZ;
                    } else {
                        i3 = 1;
                    }
                    this.LJI = event.getX(i3);
                    C06ZV c06zv4 = this.LJJII;
                    if (c06zv4 != null) {
                        i4 = c06zv4.LIZIZ;
                    } else {
                        i4 = 1;
                    }
                    this.LJIIIIZZ = event.getY(i4);
                    this.LJ = LJJII(event);
                    this.LJIILL = true;
                    this.LJIILLIIL = true;
                    ClearScreenLogUtils.Companion.LIZJ("livesdk_enlarge_under_screen_clear", new HashMap());
                    LJIILL();
                    float f = 2;
                    this.LJIJJLI = (this.LJFF + this.LJI) / f;
                    this.LJIL = (this.LJII + this.LJIIIIZZ) / f;
                    WeakReference<View> weakReference5 = this.LJIIJ;
                    if (weakReference5 != null && (view4 = weakReference5.get()) != null) {
                        view4.setPivotX(this.LJIJJLI);
                    }
                    WeakReference<View> weakReference6 = this.LJIIJ;
                    if (weakReference6 != null && (view3 = weakReference6.get()) != null) {
                        view3.setPivotY(this.LJIL);
                    }
                    WeakReference<View> weakReference7 = this.LJIIJJI;
                    if (weakReference7 != null && (view2 = weakReference7.get()) != null) {
                        view2.setPivotX(this.LJIJJLI);
                    }
                    WeakReference<View> weakReference8 = this.LJIIJJI;
                    if (weakReference8 != null && (view = weakReference8.get()) != null) {
                        view.setPivotY(this.LJIL);
                    }
                } else {
                    LJIJI();
                    return true;
                }
            }
        } else if (pointerCount >= 3) {
            this.LJJIJIIJI = true;
            if (this.LJIIZILJ || this.LJIJ) {
                LJIJI();
                return false;
            }
        }
        return false;
    }

    public C06ZS(LivePlayerView view, DataCenter dataCenter, Context context, View view2, ZoomType zoomType) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtYm1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(zoomType, "zoomType");
        this.LIZ = dataCenter;
        this.LIZIZ = 4.0f;
        this.LIZJ = 1.0f;
        this.LIZLLL = 1.1f;
        this.LJIILIIL = ZoomType.NORMAL;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJJIJ = compositeDisposable;
        this.LJIIJ = new WeakReference<>(view);
        if (view2 != null) {
            this.LJIIJJI = new WeakReference<>(view2);
        }
        this.LJIIL = new WeakReference<>(context);
        this.LJIILIIL = zoomType;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtYm1 = roomContextLIZLLL.ym1()) != null && (observableOnValueChanged = interfaceC1162204ZtYm1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 736), 493))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
        this.LJJIJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 327));
    }
}
