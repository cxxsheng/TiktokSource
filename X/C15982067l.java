package X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.clearscreen.gesture.ClickPS2ClearScreenGestureBehavior$whiteViewIds$2;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPagerLayout;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* renamed from: X.067l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15982067l implements C06OH {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public final DataCenter LIZ;
    public final C06VO LIZIZ;
    public InterfaceC1532105sS LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public float LJFF;
    public float LJI;
    public final Rect LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public List<? extends View> LJIIL;
    public InterfaceC15983067m LJIILIIL;
    public final HandlerC1565205xn LJIILJJIL;
    public final Lazy LJIILL;

    @Override // X.C06OH
    public final C06OM getConfig() {
        return this.LIZIZ;
    }

    @Override // X.C06OH
    public final boolean LIZLLL(ViewGroup gestureDetectLayout) {
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        return false;
    }

    public static List LJ(View view) {
        ViewGroup viewGroup;
        Sequence<View> sequenceLJII;
        ArrayList arrayList = new ArrayList();
        if (view instanceof PublicScreenAreaPagerLayout) {
            arrayList.add(view);
        }
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && (sequenceLJII = UtilityKotlinExtentionsKt.LJII(viewGroup)) != null) {
            Iterator<View> it = sequenceLJII.iterator();
            while (it.hasNext()) {
                List listLJ = LJ(it.next());
                if (!listLJ.isEmpty()) {
                    arrayList.addAll(listLJ);
                }
            }
        }
        return arrayList;
    }

    @Override // X.C06OH
    public final boolean LIZ(MotionEvent ev, ViewGroup gestureDetectLayout) {
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        Intrinsics.checkNotNullParameter(ev, "ev");
        return false;
    }

    @Override // X.C06OH
    public final boolean LIZIZ(MotionEvent ev, ViewGroup gestureDetectLayout) {
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        Intrinsics.checkNotNullParameter(ev, "ev");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0213  */
    @Override // X.C06OH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(android.view.MotionEvent r20, android.view.ViewGroup r21) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15982067l.LIZJ(android.view.MotionEvent, android.view.ViewGroup):boolean");
    }

    public C15982067l(Context ctx, View gestureDetectLayout, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = dataCenter;
        this.LIZIZ = C06VO.LIZJ;
        this.LIZLLL = ViewConfiguration.get(ctx).getScaledTouchSlop();
        this.LJ = ViewConfiguration.getLongPressTimeout();
        this.LJFF = Float.MIN_VALUE;
        this.LJI = Float.MIN_VALUE;
        this.LJII = new Rect();
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.05xn
            public final WeakReference<C15982067l> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                Intrinsics.checkNotNullParameter(this, "behavior");
                this.r = new WeakReference<>(this);
            }

            public final void LJI(Message msg) {
                MotionEvent motionEvent;
                C15982067l c15982067l;
                InterfaceC1532105sS interfaceC1532105sS;
                C15982067l c15982067l2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                if (i == 1) {
                    WeakReference<C15982067l> weakReference = this.r;
                    if (weakReference != null && (c15982067l2 = weakReference.get()) != null) {
                        c15982067l2.LJIIJ = true;
                    }
                    ALogger.d("ClickPS2ClearScreenGestureBehavior", "触发长按点击了");
                    return;
                }
                if (i != 2) {
                    return;
                }
                Object obj = msg.obj;
                if (!(obj instanceof MotionEvent) || (motionEvent = (MotionEvent) obj) == null) {
                    return;
                }
                ALogger.d("ClickPS2ClearScreenGestureBehavior", "消费公屏的点击事件");
                WeakReference<C15982067l> weakReference2 = this.r;
                if (weakReference2 == null || (c15982067l = weakReference2.get()) == null || (interfaceC1532105sS = c15982067l.LIZJ) == null) {
                    return;
                }
                interfaceC1532105sS.LIZ(motionEvent);
            }
        };
        QmiHandler.setName2(transmitHandler, "ClickPS2ClearScreenGestureBehavior_<init>");
        this.LJIILJJIL = (HandlerC1565205xn) transmitHandler;
        this.LJIILL = LazyKt__LazyJVMKt.lazy((ClickPS2ClearScreenGestureBehavior$whiteViewIds$2) new Function0<List<? extends Integer>>() { // from class: com.bytedance.android.livesdk.clearscreen.gesture.ClickPS2ClearScreenGestureBehavior$whiteViewIds$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends Integer> invoke() {
                return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.id.org));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(int r3, int r4, android.view.View r5, android.view.ViewGroup r6) {
        /*
            r2 = this;
            android.graphics.Rect r0 = r2.LJII
            X.C0QIH.LIZ(r6, r5, r0)
            android.graphics.Rect r0 = r2.LJII     // Catch: java.lang.Throwable -> L1c
            boolean r0 = r0.contains(r3, r4)     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L15
            boolean r0 = r5.isShown()     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L15
            r1 = 1
            goto L16
        L15:
            r1 = 0
        L16:
            android.graphics.Rect r0 = r2.LJII
            r0.setEmpty()
            return r1
        L1c:
            r1 = move-exception
            android.graphics.Rect r0 = r2.LJII
            r0.setEmpty()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15982067l.LJI(int, int, android.view.View, android.view.ViewGroup):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(float r6, float r7, android.view.View r8, android.view.ViewGroup r9) {
        /*
            r5 = this;
            java.lang.String r0 = "gestureDetectLayout"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r8.hasOnClickListeners()
            r4 = 0
            r3 = 1
            if (r0 != 0) goto L3b
            kotlin.Lazy r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LJII
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L44
            kotlin.Lazy r0 = r5.LJIILL
            java.lang.Object r1 = r0.getValue()
            java.util.List r1 = (java.util.List) r1
            int r0 = r8.getId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L44
        L3b:
            int r1 = (int) r6
            int r0 = (int) r7
            boolean r0 = r5.LJI(r1, r0, r8, r9)
            if (r0 == 0) goto L44
            return r3
        L44:
            boolean r0 = r8 instanceof android.view.ViewGroup
            if (r0 != 0) goto L49
            return r4
        L49:
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            int r2 = r8.getChildCount()
            int r2 = r2 - r3
        L50:
            r0 = -1
            if (r0 >= r2) goto L66
            android.view.View r1 = r8.getChildAt(r2)
            java.lang.String r0 = "getChildAt(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r5.LJFF(r6, r7, r1, r9)
            if (r0 == 0) goto L63
            return r3
        L63:
            int r2 = r2 + (-1)
            goto L50
        L66:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15982067l.LJFF(float, float, android.view.View, android.view.ViewGroup):boolean");
    }
}
