package X;

import X.C1179530ggu;
import X.C1180380giH;
import X.C673850QOm;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0giH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1180380giH extends AbstractC673860QOn {
    public static boolean d;
    public final ConcurrentHashMap<Integer, LinkedList<View>> b;
    public long c;

    static {
        new C1180390giI();
    }

    public boolean LJIIIIZZ() {
        return false;
    }

    public final void LJFF() {
        this.b.clear();
    }

    @Override // X.InterfaceC1017790cU2
    public final View LIZ(int i) {
        return getView(i, new FrameLayout(this.a), false);
    }

    public final int LJI(int i) {
        int size;
        LinkedList<View> linkedList = this.b.get(Integer.valueOf(i));
        if (linkedList != null) {
            synchronized (linkedList) {
                size = linkedList.size();
            }
            return size;
        }
        return 0;
    }

    @Override // X.InterfaceC1017790cU2
    public final boolean hasView(int i) {
        boolean z;
        LinkedList<View> linkedList = this.b.get(Integer.valueOf(i));
        if (linkedList != null) {
            synchronized (linkedList) {
                z = !linkedList.isEmpty();
            }
            return z;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "请使用createAsyncInflater")
    public C1180380giH(Activity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b = new ConcurrentHashMap<>();
        this.c = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "请使用createAsyncInflater")
    public C1180380giH(Activity activity, long j) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b = new ConcurrentHashMap<>();
        this.c = j;
    }

    @Override // X.AbstractC673860QOn
    public void LIZLLL(final C673850QOm target, long j) {
        Intrinsics.checkNotNullParameter(target, "target");
        final FrameLayout frameLayout = new FrameLayout(this.a);
        final boolean z = false;
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.ainflate.X2CAsyncInflater$asyncInflate$run$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (!this.this$0.a.isFinishing()) {
                    try {
                        C673850QOm c673850QOm = target;
                        C1180380giH c1180380giH = this.this$0;
                        ViewGroup viewGroup = frameLayout;
                        boolean z2 = z;
                        Iterator it = ((ArrayList) c673850QOm.LIZ).iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            Object first = pair.getFirst();
                            int iIntValue = ((Number) pair.getSecond()).intValue();
                            int iIntValue2 = ((Number) first).intValue();
                            LinkedList<View> linkedList = c1180380giH.b.get(Integer.valueOf(iIntValue2));
                            if (linkedList == null) {
                                linkedList = new LinkedList<>();
                                c1180380giH.b.put(Integer.valueOf(iIntValue2), linkedList);
                            }
                            for (int i = 0; i < iIntValue; i++) {
                                View viewLJII = c1180380giH.LJII(c1180380giH.a, iIntValue2, viewGroup, z2);
                                synchronized (linkedList) {
                                    linkedList.offer(viewLJII);
                                }
                            }
                        }
                        if (!this.this$0.LJIIIIZZ()) {
                            C673850QOm target2 = target;
                            C1180380giH c1180380giH2 = this.this$0;
                            ConcurrentHashMap<Integer, LinkedList<View>> viewCaches = c1180380giH2.b;
                            long j2 = c1180380giH2.c;
                            Intrinsics.checkNotNullParameter(target2, "target");
                            Intrinsics.checkNotNullParameter(viewCaches, "viewCaches");
                            C1179530ggu.LIZ.postDelayed(new Runnable(target2, viewCaches) { // from class: X.03iT
                                public CallbackRunnable _d_p;
                                public final WeakReference<C673850QOm> a;
                                public final WeakReference<ConcurrentHashMap<Integer, LinkedList<View>>> b;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C673850QOm c673850QOm2;
                                    WeakReference<C673850QOm> weakReference = this.a;
                                    ConcurrentHashMap<Integer, LinkedList<View>> concurrentHashMap = null;
                                    if (weakReference != null) {
                                        c673850QOm2 = weakReference.get();
                                    } else {
                                        c673850QOm2 = null;
                                    }
                                    WeakReference<ConcurrentHashMap<Integer, LinkedList<View>>> weakReference2 = this.b;
                                    if (weakReference2 != null) {
                                        concurrentHashMap = weakReference2.get();
                                    }
                                    if (c673850QOm2 != null && concurrentHashMap != null) {
                                        Iterator it2 = ((ArrayList) c673850QOm2.LIZ).iterator();
                                        while (it2.hasNext()) {
                                            Pair pair2 = (Pair) it2.next();
                                            Object first2 = pair2.getFirst();
                                            int iIntValue3 = ((Number) pair2.getSecond()).intValue();
                                            int iIntValue4 = ((Number) first2).intValue();
                                            LinkedList<View> linkedList2 = concurrentHashMap.get(Integer.valueOf(iIntValue4));
                                            if (linkedList2 != null) {
                                                if (linkedList2.size() <= iIntValue3) {
                                                    concurrentHashMap.remove(Integer.valueOf(iIntValue4));
                                                } else {
                                                    synchronized (linkedList2) {
                                                        int i2 = 0;
                                                        while (true) {
                                                            if (i2 >= iIntValue3) {
                                                                break;
                                                            } else if (linkedList2.poll() == null) {
                                                                break;
                                                            } else {
                                                                i2++;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                {
                                    Intrinsics.checkNotNullParameter(target2, "target");
                                    Intrinsics.checkNotNullParameter(viewCaches, "viewCaches");
                                    this.a = new WeakReference<>(target2);
                                    this.b = new WeakReference<>(viewCaches);
                                }
                            }, j2);
                        }
                        C1179530ggu.LIZIZ.LIZ(this.this$0.a);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ainflate.X2CAsyncInflater$asyncInflate$run$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        if (j > 0) {
            C1179530ggu.LIZ.postDelayed(new Runnable(function0) { // from class: X.0giJ
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function0, "function");
                    this.a = function0;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            }, j);
        } else {
            C1179530ggu.LIZ.post(new Runnable(function0) { // from class: X.0giJ
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function0, "function");
                    this.a = function0;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }

    public final View getView(int i, ViewGroup rootView, boolean z) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        LinkedList<View> linkedList = this.b.get(Integer.valueOf(i));
        if (linkedList != null) {
            synchronized (linkedList) {
                View viewPoll = linkedList.poll();
                if (viewPoll != null) {
                    return viewPoll;
                }
                this.b.remove(Integer.valueOf(i));
            }
        }
        return LJII(this.a, i, rootView, z);
    }

    public View LJII(Context context, int i, ViewGroup container, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, i, container, z, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }
}
