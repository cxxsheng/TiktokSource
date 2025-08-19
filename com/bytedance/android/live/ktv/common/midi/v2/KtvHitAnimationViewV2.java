package com.bytedance.android.live.ktv.common.midi.v2;

import X.C0XNL;
import X.C1621630sBy;
import X.C668970Q5s;
import X.InterfaceC661320Pq3;
import X.InterfaceC661590PqU;
import X.InterfaceC661870Pqw;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvHitAnimationViewV2 extends RelativeLayout implements InterfaceC661590PqU {
    public InterfaceC661870Pqw a;
    public InterfaceC661870Pqw b;
    public final List<RelativeLayout.LayoutParams> c;
    public final float d;
    public float e;
    public final Random f;
    public long g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5818m;
    public InterfaceC661320Pq3 n;
    public final List<Drawable> o;
    public final List<Drawable> p;
    public final List<Drawable> q;

    private final int getAdvancedMaxImageCache() {
        InterfaceC661320Pq3 interfaceC661320Pq3 = this.n;
        if (interfaceC661320Pq3 != null) {
            return interfaceC661320Pq3.LJLLLL();
        }
        return C668970Q5s.LJIJJLI();
    }

    private final int getMaxImageCache() {
        InterfaceC661320Pq3 interfaceC661320Pq3 = this.n;
        if (interfaceC661320Pq3 != null) {
            return interfaceC661320Pq3.LLFF();
        }
        return 4;
    }

    private final PointF getStartPoint() {
        float f = this.d;
        int i = this.h;
        return new PointF(f - i, (this.e + this.f5818m) - i);
    }

    @Override // X.InterfaceC661590PqU
    public void setAnimGap(int i) {
        this.f5818m = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.mid1.v2.KtvHitAnimationViewV2", "com_bytedance_android_live_ktv_common_midi_v2_KtvHitAnimationViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC661590PqU
    public final void LIZIZ(InterfaceC661320Pq3 strategy) {
        InterfaceC661870Pqw interfaceC661870Pqw;
        InterfaceC661870Pqw interfaceC661870Pqw2;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        InterfaceC661870Pqw interfaceC661870Pqw3 = this.b;
        if (interfaceC661870Pqw3 != null) {
            interfaceC661870Pqw3.clear();
        }
        InterfaceC661870Pqw interfaceC661870Pqw4 = this.a;
        if (interfaceC661870Pqw4 != null) {
            interfaceC661870Pqw4.clear();
        }
        this.n = strategy;
        int iNextInt = this.f.nextInt(this.c.size());
        if (KtvSettingHelper.LJIJJLI()) {
            final RelativeLayout.LayoutParams layoutParams = this.c.get(iNextInt);
            final int maxImageCache = getMaxImageCache();
            interfaceC661870Pqw = new InterfaceC661870Pqw(this, layoutParams, maxImageCache) { // from class: X.0Pqk
                public final List<ImageView> LIZ;

                @Override // X.InterfaceC661870Pqw
                public final boolean LIZ() {
                    Iterator<ImageView> it = this.LIZ.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        if (it.next().getVisibility() != 0) {
                            z = true;
                        }
                    }
                    return z;
                }

                @Override // X.InterfaceC661870Pqw
                public final void clear() {
                    Iterator<ImageView> it = this.LIZ.iterator();
                    while (it.hasNext()) {
                        it.next().setVisibility(4);
                    }
                }

                @Override // X.InterfaceC661870Pqw
                public final void LIZIZ(ImageView imageView) {
                    Intrinsics.checkNotNullParameter(imageView, "imageView");
                    imageView.setVisibility(4);
                }

                @Override // X.InterfaceC661870Pqw
                public final ImageView LIZJ(Context context) {
                    ImageView imageView = null;
                    for (ImageView imageView2 : this.LIZ) {
                        if (imageView2.getVisibility() == 4) {
                            imageView = imageView2;
                        }
                    }
                    return imageView;
                }

                {
                    Intrinsics.checkNotNullParameter(this, "parent");
                    Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
                    this.LIZ = new ArrayList();
                    Context context = this.getContext();
                    for (int i = 0; i < maxImageCache; i++) {
                        ImageView imageView = new ImageView(context);
                        this.addView(imageView, layoutParams);
                        imageView.setVisibility(4);
                        ((ArrayList) this.LIZ).add(imageView);
                    }
                }
            };
        } else {
            final int maxImageCache2 = getMaxImageCache();
            interfaceC661870Pqw = new InterfaceC661870Pqw(maxImageCache2) { // from class: X.0Pqm
                public final int LIZ;
                public final List<ImageView> LIZIZ = new ArrayList();
                public final List<ImageView> LIZJ = new ArrayList();

                @Override // X.InterfaceC661870Pqw
                public final void clear() {
                    ((ArrayList) this.LIZIZ).clear();
                    ((ArrayList) this.LIZJ).clear();
                }

                @Override // X.InterfaceC661870Pqw
                public final boolean LIZ() {
                    if (((ArrayList) this.LIZIZ).size() <= 0 && ((ArrayList) this.LIZJ).size() >= this.LIZ) {
                        return false;
                    }
                    return true;
                }

                {
                    this.LIZ = maxImageCache2;
                }

                @Override // X.InterfaceC661870Pqw
                public final void LIZIZ(ImageView imageView) {
                    Intrinsics.checkNotNullParameter(imageView, "imageView");
                    if (((ArrayList) this.LIZJ).contains(imageView)) {
                        ((ArrayList) this.LIZJ).remove(imageView);
                    }
                    if (!((ArrayList) this.LIZIZ).contains(imageView)) {
                        ((ArrayList) this.LIZIZ).add(imageView);
                    }
                }

                @Override // X.InterfaceC661870Pqw
                public final ImageView LIZJ(Context context) {
                    ImageView imageView;
                    if (((ArrayList) this.LIZJ).size() >= this.LIZ) {
                        return null;
                    }
                    if (((ArrayList) this.LIZIZ).size() > 0) {
                        imageView = (ImageView) ((ArrayList) this.LIZIZ).remove(0);
                    } else {
                        imageView = new ImageView(context);
                    }
                    ((ArrayList) this.LIZJ).add(imageView);
                    return imageView;
                }
            };
        }
        this.a = interfaceC661870Pqw;
        if (KtvSettingHelper.LJIJJLI()) {
            final RelativeLayout.LayoutParams layoutParams2 = this.c.get(iNextInt);
            final int advancedMaxImageCache = getAdvancedMaxImageCache();
            interfaceC661870Pqw2 = new InterfaceC661870Pqw(this, layoutParams2, advancedMaxImageCache) { // from class: X.0Pqk
                public final List<ImageView> LIZ;

                @Override // X.InterfaceC661870Pqw
                public final boolean LIZ() {
                    Iterator<ImageView> it = this.LIZ.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        if (it.next().getVisibility() != 0) {
                            z = true;
                        }
                    }
                    return z;
                }

                @Override // X.InterfaceC661870Pqw
                public final void clear() {
                    Iterator<ImageView> it = this.LIZ.iterator();
                    while (it.hasNext()) {
                        it.next().setVisibility(4);
                    }
                }

                @Override // X.InterfaceC661870Pqw
                public final void LIZIZ(ImageView imageView) {
                    Intrinsics.checkNotNullParameter(imageView, "imageView");
                    imageView.setVisibility(4);
                }

                @Override // X.InterfaceC661870Pqw
                public final ImageView LIZJ(Context context) {
                    ImageView imageView = null;
                    for (ImageView imageView2 : this.LIZ) {
                        if (imageView2.getVisibility() == 4) {
                            imageView = imageView2;
                        }
                    }
                    return imageView;
                }

                {
                    Intrinsics.checkNotNullParameter(this, "parent");
                    Intrinsics.checkNotNullParameter(layoutParams2, "layoutParams");
                    this.LIZ = new ArrayList();
                    Context context = this.getContext();
                    for (int i = 0; i < advancedMaxImageCache; i++) {
                        ImageView imageView = new ImageView(context);
                        this.addView(imageView, layoutParams2);
                        imageView.setVisibility(4);
                        ((ArrayList) this.LIZ).add(imageView);
                    }
                }
            };
        } else {
            final int advancedMaxImageCache2 = getAdvancedMaxImageCache();
            interfaceC661870Pqw2 = new InterfaceC661870Pqw(advancedMaxImageCache2) { // from class: X.0Pqm
                public final int LIZ;
                public final List<ImageView> LIZIZ = new ArrayList();
                public final List<ImageView> LIZJ = new ArrayList();

                @Override // X.InterfaceC661870Pqw
                public final void clear() {
                    ((ArrayList) this.LIZIZ).clear();
                    ((ArrayList) this.LIZJ).clear();
                }

                @Override // X.InterfaceC661870Pqw
                public final boolean LIZ() {
                    if (((ArrayList) this.LIZIZ).size() <= 0 && ((ArrayList) this.LIZJ).size() >= this.LIZ) {
                        return false;
                    }
                    return true;
                }

                {
                    this.LIZ = advancedMaxImageCache2;
                }

                @Override // X.InterfaceC661870Pqw
                public final void LIZIZ(ImageView imageView) {
                    Intrinsics.checkNotNullParameter(imageView, "imageView");
                    if (((ArrayList) this.LIZJ).contains(imageView)) {
                        ((ArrayList) this.LIZJ).remove(imageView);
                    }
                    if (!((ArrayList) this.LIZIZ).contains(imageView)) {
                        ((ArrayList) this.LIZIZ).add(imageView);
                    }
                }

                @Override // X.InterfaceC661870Pqw
                public final ImageView LIZJ(Context context) {
                    ImageView imageView;
                    if (((ArrayList) this.LIZJ).size() >= this.LIZ) {
                        return null;
                    }
                    if (((ArrayList) this.LIZIZ).size() > 0) {
                        imageView = (ImageView) ((ArrayList) this.LIZIZ).remove(0);
                    } else {
                        imageView = new ImageView(context);
                    }
                    ((ArrayList) this.LIZJ).add(imageView);
                    return imageView;
                }
            };
        }
        this.b = interfaceC661870Pqw2;
    }

    public final PointF LIZJ(PointF pointF, PointF pointF2) {
        int iNextInt;
        float f = pointF.x - pointF2.x;
        int i = (int) ((pointF.y - pointF2.y) + 1);
        if (i > 0) {
            iNextInt = this.f.nextInt(i);
        } else {
            iNextInt = 0;
        }
        float f2 = pointF2.x + (f / 2);
        float f3 = this.h;
        return new PointF(f2 - f3, (pointF2.y + iNextInt) - f3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvHitAnimationViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = C1621630sBy.LIZJ(92.0f);
        this.f = new Random();
        this.g = 2000L;
        this.h = C1621630sBy.LIZJ(2.0f);
        this.i = C1621630sBy.LIZJ(70.0f);
        this.j = C1621630sBy.LIZJ(30.0f);
        this.k = C1621630sBy.LIZJ(80.0f);
        this.l = C1621630sBy.LIZJ(40.0f);
        this.f5818m = C1621630sBy.LIZJ(0.0f);
        this.c = CollectionsKt__CollectionsJVMKt.listOf(new RelativeLayout.LayoutParams(C1621630sBy.LIZJ(14.0f), C1621630sBy.LIZJ(14.0f)));
        this.o = CollectionsKt__CollectionsJVMKt.listOf(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de0));
        this.p = CollectionsKt__CollectionsKt.listOf((Object[]) new Drawable[]{C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de0), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de1), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de2), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de3), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de4), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de3), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de4), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de3), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de4)});
        this.q = CollectionsKt__CollectionsKt.listOf((Object[]) new Drawable[]{C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de0), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de1), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de2)});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030 A[PHI: r9
      0x0030: PHI (r9v2 java.util.List<android.graphics.drawable.Drawable>) = 
      (r9v1 java.util.List<android.graphics.drawable.Drawable>)
      (r9v12 java.util.List<android.graphics.drawable.Drawable>)
      (r9v12 java.util.List<android.graphics.drawable.Drawable>)
     binds: [B:134:0x0420, B:13:0x0028, B:15:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v9, types: [T] */
    /* JADX WARN: Type inference failed for: r21v0, types: [android.view.View, android.view.ViewGroup, com.bytedance.android.live.ktv.common.midi.v2.KtvHitAnimationViewV2] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.bytedance.android.live.core.anim.LiveDegradeFpsAnimator] */
    /* JADX WARN: Type inference failed for: r4v11, types: [android.animation.ValueAnimator] */
    @Override // X.InterfaceC661590PqU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(float r22, float r23, java.lang.Integer r24, int r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 1186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ktv.common.midi.v2.KtvHitAnimationViewV2.LIZ(float, float, java.lang.Integer, int, boolean):void");
    }
}
