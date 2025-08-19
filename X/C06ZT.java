package X;

import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.clearscreen.ZoomType;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenLogUtils;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* renamed from: X.06ZT, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06ZT extends C06ZS {
    public static final /* synthetic */ int LJJLIIIJILLIZJL = 0;
    public final int LJJIJLIJ;
    public final int LJJIL;
    public final int LJJIZ;
    public int LJJJ;
    public final float LJJJI;
    public float LJJJIL;
    public float LJJJJ;
    public final int LJJJJI;
    public final int LJJJJIZL;
    public long LJJJJJ;
    public float LJJJJJL;
    public float LJJJJL;
    public float LJJJJLI;
    public float LJJJJLL;
    public final float LJJJJZ;
    public final float LJJJJZI;
    public float LJJJLIIL;
    public float LJJJLL;
    public boolean LJJJLZIJ;
    public boolean LJJJZ;
    public C06ZP LJJL;
    public boolean LJJLI;
    public final C06VV LJJLIIIIJ;
    public MotionEvent LJJLIIIJ;

    @Override // X.C06ZS
    public final void LJIIZILJ() {
        LJIJI();
    }

    @Override // X.C06OH
    public final C06OM getConfig() {
        return this.LJJLIIIIJ;
    }

    @Override // X.C06ZS
    public final void LJIJJ() {
        super.LJIJJ();
        this.LIZLLL = this.LJJJI;
    }

    @Override // X.C06ZS
    public final void LJIJJLI() {
        super.LJIJJLI();
        this.LJJJIL = 1.0f;
        this.LJJJJ = 1.0f;
    }

    @Override // X.C06ZS
    public final void LJIJI() {
        this.LJJJ = 0;
        LJJIII();
        GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.06ZQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.lambda$put$1("live_zoom_and_lock_notify", Boolean.FALSE);
                if (C06ZR.LIZ.getValue().booleanValue() && !this.a.LJJJZ) {
                    ClearScreenHelper.LJIILIIL(false);
                    this.a.LJJLI = false;
                }
                this.a.LJJJZ = false;
            }
        });
        super.LJIJI();
    }

    @Override // X.C06ZS
    public final void LJIILL() {
        boolean z;
        String str;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        InterfaceC1162204Zt<Integer> cleanMode;
        HashMap map = new HashMap();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (cleanMode = roomContextLIZLLL.getCleanMode()) != null && cleanMode.getValue().intValue() == ClearScreenConst$InteractType.INTERACT_SHOW.getId()) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "0";
        if (z) {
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

    public final void LJJIII() {
        Sequence<View> sequenceLJII;
        WeakReference<View> weakReference = this.LJIIJ;
        View view = null;
        if (weakReference != null) {
            view = weakReference.get();
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup != null && viewGroup.getChildCount() > 1 && (sequenceLJII = UtilityKotlinExtentionsKt.LJII(viewGroup)) != null) {
            for (View view2 : sequenceLJII) {
                if (view2 instanceof IRenderView) {
                    this.LJJJJJL = view2.getLeft();
                    this.LJJJJL = view2.getTop();
                    this.LJJJJLI = view2.getRight();
                    float bottom = view2.getBottom();
                    this.LJJJJLL = bottom;
                    float f = 2;
                    this.LJJJLIIL = this.LJJJJZ / f;
                    float f2 = this.LJJJJL;
                    float f3 = bottom - f2;
                    float f4 = this.LJJJJZI;
                    if (f3 < f4) {
                        this.LJJJLZIJ = true;
                        this.LJJJLL = (bottom + f2) / f;
                    } else {
                        this.LJJJLL = f4 / f;
                    }
                }
            }
        }
    }

    @Override // X.C06ZS, X.C06OH
    public final boolean LIZLLL(ViewGroup gestureDetectLayout) {
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        if (this.LJJJ != 0) {
            LJIJI();
            return true;
        }
        return false;
    }

    @Override // X.C06ZS
    public final void LJJI(float f) {
        this.LJJJIL = f;
        this.LJJJJ = Math.max(this.LJJJJ, f);
        super.LJJI(f);
    }

    @Override // X.C06ZS
    public final void LJIILLIIL(ViewGroup gestureDetectLayout) {
        float translationX;
        View view;
        View view2;
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        WeakReference<View> weakReference = this.LJIIJ;
        float translationY = 0.0f;
        if (weakReference != null && (view2 = weakReference.get()) != null) {
            translationX = view2.getTranslationX();
        } else {
            translationX = 0.0f;
        }
        this.LJJIIZ = translationX;
        WeakReference<View> weakReference2 = this.LJIIJ;
        if (weakReference2 != null && (view = weakReference2.get()) != null) {
            translationY = view.getTranslationY();
        }
        this.LJJIIZI = translationY;
        super.LJIILLIIL(gestureDetectLayout);
    }

    public final boolean LJJIIJZLJL(MotionEvent motionEvent) {
        Integer numValueOf;
        Integer numValueOf2;
        if (!Intrinsics.areEqual(motionEvent, this.LJJLIIIJ)) {
            Long lValueOf = null;
            if (motionEvent != null) {
                numValueOf = Integer.valueOf(motionEvent.getAction());
            } else {
                numValueOf = null;
            }
            MotionEvent motionEvent2 = this.LJJLIIIJ;
            if (motionEvent2 != null) {
                numValueOf2 = Integer.valueOf(motionEvent2.getAction());
            } else {
                numValueOf2 = null;
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2) && motionEvent != null && motionEvent.getAction() == 1) {
                Long lValueOf2 = Long.valueOf(motionEvent.getEventTime());
                MotionEvent motionEvent3 = this.LJJLIIIJ;
                if (motionEvent3 != null) {
                    lValueOf = Long.valueOf(motionEvent3.getEventTime());
                }
                if (!Intrinsics.areEqual(lValueOf2, lValueOf)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override // X.C06ZS
    public final void LJIIIIZZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int pointerCount = event.getPointerCount();
        if (pointerCount == 2) {
            if (this.LJIILLIIL && this.LJIILL && !this.LJJIJIIJI) {
                this.LJIJ = true;
                double dLJJII = C06ZS.LJJII(event);
                double d = dLJJII - this.LJ;
                if (d != 0.0d) {
                    if (!this.LJIIZILJ) {
                        float f = this.LJJJIL;
                        if (f == 1.0f) {
                            this.LIZLLL = this.LJJJI * f;
                        } else {
                            this.LIZLLL = f;
                        }
                    }
                    this.LJIIZILJ = true;
                    float screenWidth = (float) ((1 + (d / ScreenUtils.getScreenWidth())) * this.LIZLLL);
                    float f2 = this.LIZIZ;
                    if (screenWidth > f2) {
                        this.LJ = dLJJII;
                        this.LIZLLL = f2;
                        LJJI(f2);
                        return;
                    }
                    float f3 = this.LIZJ;
                    if (screenWidth < f3) {
                        this.LJ = dLJJII;
                        this.LIZLLL = f3;
                        LJJI(f3);
                        return;
                    }
                    LJJI(Math.max(f3, Math.min(f2, screenWidth)));
                    return;
                }
                return;
            }
            return;
        }
        if (pointerCount != 1 || !this.LJIILLIIL || this.LJJIJIIJI) {
            return;
        }
        int i = this.LJJJ;
        if (i == this.LJJIL) {
            super.LJJIFFI((event.getX() - this.LJJIIJ) + this.LJJIIZ, (event.getY() - this.LJJIIJZLJL) + this.LJJIIZI);
            this.LJIJ = true;
            return;
        }
        if (i != this.LJJIZ) {
            return;
        }
        float x = event.getX();
        float y = event.getY();
        float f4 = x - this.LJJIIJ;
        float f5 = y - this.LJJIIJZLJL;
        if (!this.LJIJ && Math.abs(f4) <= this.LJJJJI && Math.abs(f5) <= this.LJJJJI) {
            return;
        }
        super.LJJIFFI(f4 + this.LJJIIZ, f5 + this.LJJIIZI);
        this.LJIJ = true;
    }

    @Override // X.C06ZS
    public final void LJIIIZ(MotionEvent event) {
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
            this.LJJJ = this.LJJIL;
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

    /* JADX WARN: Removed duplicated region for block: B:104:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x018f  */
    @Override // X.C06ZS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C06ZT.LJIIJ(android.view.MotionEvent):void");
    }

    @Override // X.C06ZS
    public final void LJJIFFI(float f, float f2) {
        super.LJJIFFI(f, f2);
    }

    @Override // X.C06ZS
    public final void LJJ(float f, float f2) {
        View view;
        View view2;
        WeakReference<View> weakReference = this.LJIIJJI;
        if (weakReference != null && (view2 = weakReference.get()) != null) {
            view2.setTranslationX(f);
        }
        WeakReference<View> weakReference2 = this.LJIIJJI;
        if (weakReference2 != null && (view = weakReference2.get()) != null) {
            view.setTranslationY(f2);
        }
    }

    public final void LJJIIJ(MotionEvent event, ViewGroup gestureDetectLayout) {
        float translationX;
        View view;
        View view2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        MotionEvent motionEvent = this.LJJLIIIJ;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.LJJLIIIJ = null;
        this.LJJIFFI = new C06ZV(event);
        if (this.LJJJ == this.LJJIZ) {
            LJ(gestureDetectLayout);
            LJIJ(true);
            this.LJJIIJ = event.getX();
            this.LJJIIJZLJL = event.getY();
            WeakReference<View> weakReference = this.LJIIJ;
            float translationY = 0.0f;
            if (weakReference != null && (view2 = weakReference.get()) != null) {
                translationX = view2.getTranslationX();
            } else {
                translationX = 0.0f;
            }
            this.LJJIIZ = translationX;
            WeakReference<View> weakReference2 = this.LJIIJ;
            if (weakReference2 != null && (view = weakReference2.get()) != null) {
                translationY = view.getTranslationY();
            }
            this.LJJIIZI = translationY;
            this.LJIILLIIL = true;
        }
        event.getX();
        event.getY();
        this.LJJJJJ = System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008c A[Catch: IllegalArgumentException -> 0x0094, TryCatch #0 {IllegalArgumentException -> 0x0094, blocks: (B:29:0x0068, B:39:0x007d, B:40:0x0081, B:43:0x0088, B:44:0x008c, B:45:0x0090), top: B:56:0x0068 }] */
    @Override // X.C06ZS, X.C06OH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(android.view.MotionEvent r7, android.view.ViewGroup r8) {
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
            if (r0 != 0) goto Lbf
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r6.LIZ
            boolean r0 = com.bytedance.android.livesdk.chatroom.utils.VrUtils.LJIJ(r0)
            if (r0 != 0) goto Lbf
            goto L68
        L66:
            r0 = 0
            goto L5a
        L68:
            int r0 = r7.getAction()     // Catch: java.lang.IllegalArgumentException -> L94
            r1 = r0 & 255(0xff, float:3.57E-43)
            if (r1 == 0) goto L90
            if (r1 == r2) goto L8c
            if (r1 == r3) goto L88
            r0 = 3
            if (r1 == r0) goto L8c
            r0 = 5
            if (r1 == r0) goto L81
            r0 = 6
            if (r1 != r0) goto Lb5
            r6.LJIIIZ(r7)     // Catch: java.lang.IllegalArgumentException -> L94
            goto Lb5
        L81:
            boolean r0 = r6.LJII(r7, r8)     // Catch: java.lang.IllegalArgumentException -> L94
            if (r0 == 0) goto Lb5
            return r2
        L88:
            r6.LJIIIIZZ(r7)     // Catch: java.lang.IllegalArgumentException -> L94
            goto Lb5
        L8c:
            r6.LJIIJ(r7)     // Catch: java.lang.IllegalArgumentException -> L94
            goto Lb5
        L90:
            r6.LJJIIJ(r7, r8)     // Catch: java.lang.IllegalArgumentException -> L94
            goto Lb5
        L94:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.cle3.ZoomAndLockGestureBehavior"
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
        Lb5:
            boolean r0 = r6.LJIJ
            if (r0 != 0) goto Lbd
            boolean r0 = r6.LJIIZILJ
            if (r0 == 0) goto Lbe
        Lbd:
            r5 = 1
        Lbe:
            return r5
        Lbf:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C06ZT.LIZIZ(android.view.MotionEvent, android.view.ViewGroup):boolean");
    }

    @Override // X.C06ZS
    public final boolean LJII(MotionEvent event, ViewGroup gestureDetectLayout) {
        int i;
        int i2;
        int i3;
        int i4;
        View view;
        View view2;
        View view3;
        View view4;
        int iHashCode;
        float pivotX;
        float pivotY;
        boolean z;
        InterfaceC1162204Zt<Integer> cleanMode;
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
                    if (this.LJJJ == 0) {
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
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                        if (roomContextLIZLLL != null && (cleanMode = roomContextLIZLLL.getCleanMode()) != null && cleanMode.getValue().intValue() == ClearScreenConst$InteractType.INTERACT_SHOW.getId()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.LJJJZ = !z;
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
                    this.LJ = C06ZS.LJJII(event);
                    this.LJIILL = true;
                    this.LJIILLIIL = true;
                    this.LJJJ = this.LJJIJLIJ;
                    LJIILL();
                    this.LIZ.lambda$put$1("live_zoom_and_lock_notify", Boolean.TRUE);
                    if (C06ZR.LIZ.getValue().booleanValue() && !this.LJJJZ) {
                        this.LJJLI = true;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hashcode = ");
                        sb.append(hashCode());
                        sb.append(' ');
                        C06ZP c06zp = this.LJJL;
                        if (c06zp != null) {
                            iHashCode = c06zp.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        sb.append(iHashCode);
                        ALogger.i("GestureBaseBehavior", StringBuilderCache.release(sb));
                        ClearScreenHelper.LJIILIIL(true);
                    }
                    ClearScreenLogUtils.Companion.LIZJ("livesdk_enlarge_under_screen_clear", new HashMap());
                    WeakReference<View> weakReference5 = this.LJIIJ;
                    if (weakReference5 != null && (view4 = weakReference5.get()) != null) {
                        view4.setPivotX(this.LJJJLIIL);
                    }
                    WeakReference<View> weakReference6 = this.LJIIJ;
                    if (weakReference6 != null && (view3 = weakReference6.get()) != null) {
                        view3.setPivotY(this.LJJJLL);
                    }
                    WeakReference<View> weakReference7 = this.LJIIJJI;
                    if (weakReference7 != null && (view2 = weakReference7.get()) != null) {
                        view2.setPivotX(this.LJJJLIIL);
                    }
                    WeakReference<View> weakReference8 = this.LJIIJJI;
                    if (weakReference8 != null && (view = weakReference8.get()) != null) {
                        view.setPivotY(this.LJJJLL);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.06WK, X.06ZP] */
    public C06ZT(LivePlayerView view, DataCenter dataCenter, Context context, ZoomType zoomType) {
        float width;
        InterfaceC1162204Zt<Integer> cleanMode;
        Observable<Integer> observableOnValueChanged;
        InterfaceC1162204Zt<Integer> cleanMode2;
        View view2;
        View view3;
        super(view, dataCenter, context, null, zoomType);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(zoomType, "zoomType");
        this.LJJIJLIJ = 1;
        this.LJJIL = 2;
        this.LJJIZ = 3;
        boolean z = false;
        this.LJJJ = 0;
        this.LJJJI = 1.0f;
        this.LJJJIL = 1.0f;
        this.LJJJJ = 1.0f;
        this.LJJJJI = 24;
        this.LJJJJIZL = 400;
        this.LJJJJI = ViewConfiguration.get(context).getScaledTouchSlop();
        this.LJJJJIZL = ViewConfiguration.getLongPressTimeout();
        WeakReference<View> weakReference = this.LJIIJ;
        float height = 0.0f;
        if (weakReference != null && (view3 = weakReference.get()) != null) {
            width = view3.getWidth();
        } else {
            width = 0.0f;
        }
        this.LJJJJZ = width;
        WeakReference<View> weakReference2 = this.LJIIJ;
        if (weakReference2 != null && (view2 = weakReference2.get()) != null) {
            height = view2.getHeight();
        }
        this.LJJJJZI = height;
        LJJIII();
        HashMap mapLJI = ClearScreenUtils.LJI();
        ClearScreenConst$InteractType clearScreenConst$InteractType = ClearScreenConst$InteractType.ZOOM_MODE_CLEAR;
        if (mapLJI.get(clearScreenConst$InteractType) != null) {
            C06WE.LIZ.LIZ(clearScreenConst$InteractType);
        }
        ?? r1 = new C06WK() { // from class: X.06ZP
            @Override // X.C06WK
            public final boolean LIZ() {
                return true;
            }

            @Override // X.C06WK
            public final long LIZLLL() {
                return 0L;
            }

            @Override // X.C06WK
            public final boolean isGlobal() {
                return true;
            }

            @Override // X.C06WK
            public final ClearScreenConst$AnimType LJFF() {
                return ClearScreenConst$AnimType.None;
            }

            @Override // X.C06WK
            public final ClearScreenConst$InteractType getInteractType() {
                return ClearScreenConst$InteractType.ZOOM_MODE_CLEAR;
            }

            @Override // X.C06WK
            public final void LIZJ() {
                ALogger.i("GestureBaseBehavior", "onEnterClearEnd");
                ClearScreenLogUtils.Companion.LIZLLL(this.LIZ.LIZ, "enlarge", MapsKt__MapsKt.emptyMap());
            }

            @Override // X.C06WK
            public final void LJ() {
                ALogger.i("GestureBaseBehavior", "onExitClearEnd");
                ClearScreenLogUtils.Companion.LJFF(this.LIZ.LIZ, "enlarge", MapsKt__MapsKt.emptyMap());
            }

            @Override // X.C06WK
            public final boolean LIZIZ(C1552205vh param) {
                Intrinsics.checkNotNullParameter(param, "param");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("intercept, clearBySlide=");
                sb.append(this.LIZ.LJJLI);
                ALogger.i("GestureBaseBehavior", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IClearAssistant hashcode = ");
                sb2.append(hashCode());
                ALogger.i("GestureBaseBehavior", StringBuilderCache.release(sb2));
                return this.LIZ.LJJLI;
            }
        };
        this.LJJL = r1;
        C06WE.LIZ.LIZIZ(r1);
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (cleanMode2 = roomContextLIZLLL.getCleanMode()) != null && cleanMode2.getValue().intValue() == ClearScreenConst$InteractType.INTERACT_SHOW.getId()) {
            z = true;
        }
        this.LJJJZ = true ^ z;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (cleanMode = roomContextLIZLLL2.getCleanMode()) != null && (observableOnValueChanged = cleanMode.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 737), 494));
        }
        this.LJJLIIIIJ = C06VV.LIZJ;
    }
}
