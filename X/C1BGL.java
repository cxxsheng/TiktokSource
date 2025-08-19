package X;

import Y.ARunnableS177S0200000_46;
import Y.ARunnableS382S0100000_46;
import Y.ARunnableS45S1200000_46;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.core.app.ComponentActivity;
import com.bytedance.ies.sight.SightBuilder;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1BGL, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BGL {
    public static final /* synthetic */ int LJIILL = 0;
    public final View LIZ;
    public final List<InterfaceC2206261BGj> LIZIZ;
    public final List<InterfaceC2206271BGk> LIZJ;
    public final List<Runnable> LIZLLL;
    public final C1BGM LJ;
    public final List<InterfaceC2206161BFz> LJFF;
    public final List<AbstractC2206101BFt> LJI;
    public final boolean LJII;
    public boolean LJIIIIZZ;
    public Object LJIIIZ;
    public final String LJIIJ;
    public final InterfaceC2206251BGi LJIIJJI;
    public boolean LJIIL;
    public C1BGP LJIILIIL;
    public C1BGQ LJIILJJIL;

    public final void LJI() {
        this.LJ.LJFF(C1303130juG.LIZ);
    }

    public final void LJII() {
        if (this.LJIIIIZZ) {
            return;
        }
        InterfaceC2206251BGi interfaceC2206251BGi = this.LJIIJJI;
        if (interfaceC2206251BGi != null) {
            interfaceC2206251BGi.log("pause");
        }
        this.LJIIIIZZ = true;
        LJIIIIZZ();
    }

    public final void LJIIIIZZ() {
        Iterator<T> it = this.LJI.iterator();
        while (it.hasNext()) {
            ((AbstractC2206101BFt) it.next()).LJ();
        }
    }

    public final void LJIIJJI() {
        Iterator it = ((ArrayList) this.LJI).iterator();
        while (it.hasNext()) {
            AbstractC2206101BFt abstractC2206101BFt = (AbstractC2206101BFt) it.next();
            abstractC2206101BFt.LIZJ(new ARunnableS45S1200000_46(abstractC2206101BFt, this, "startDetect", 0));
        }
    }

    public final void LJIIIZ() {
        InterfaceC2206251BGi interfaceC2206251BGi = this.LJIIJJI;
        if (interfaceC2206251BGi != null) {
            interfaceC2206251BGi.log("recycle");
        }
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZJ).clear();
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((ArrayList) this.LIZLLL).clear();
        C1BGM c1bgm = this.LJ;
        TimonTransmit.android_view_View_removeCallbacks(c1bgm.LIZJ, c1bgm.LJIILJJIL);
        c1bgm.LJIILJJIL = null;
        TimonTransmit.android_view_View_removeCallbacks(c1bgm.LIZJ, c1bgm.LJIILL);
        c1bgm.LJIILL = null;
        LJIIIIZZ();
        Iterator it2 = ((ArrayList) this.LJI).iterator();
        while (it2.hasNext()) {
            ((AbstractC2206101BFt) it2.next()).LJFF();
        }
        ((ArrayList) this.LJI).clear();
        this.LJ.LJIJJLI = C1303130juG.LIZ;
        this.LJIIL = false;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
    }

    public static void LJIIJ(C1BGL c1bgl) {
        if (c1bgl.LJIIIIZZ) {
            InterfaceC2206251BGi interfaceC2206251BGi = c1bgl.LJIIJJI;
            if (interfaceC2206251BGi != null) {
                interfaceC2206251BGi.log("resume");
            }
            c1bgl.LJIIIIZZ = false;
            c1bgl.LJIIJJI();
            c1bgl.LJ("resume", false, C1303130juG.LIZ);
        }
    }

    public final void LIZ(View mask) {
        Intrinsics.checkNotNullParameter(mask, "mask");
        C1BGM c1bgm = this.LJ;
        c1bgm.getClass();
        if (!((ArrayList) c1bgm.LJIILLIIL).contains(mask)) {
            ((ArrayList) c1bgm.LJIILLIIL).add(mask);
        }
    }

    public final void LIZIZ(InterfaceC2206261BGj listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.LIZIZ).contains(listener)) {
            ((ArrayList) this.LIZIZ).add(listener);
        }
    }

    public final void LIZJ(InterfaceC2206271BGk listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.LIZJ).contains(listener)) {
            ((ArrayList) this.LIZJ).add(listener);
        }
    }

    public final void LJIIL(ComponentActivity componentActivity) {
        Activity activity;
        WeakReference<Activity> weakReference = C1BFM.LIZLLL;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            this.LJIIL = !Intrinsics.areEqual(activity, componentActivity);
            this.LJ.LJIJ = Intrinsics.areEqual(componentActivity, activity);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        ((java.util.ArrayList) r4.LIZIZ).add(new X.C2206191BGc(r4, r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.InterfaceC2206221BGf r5) {
        /*
            r4 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.List<X.1BGj> r0 = r4.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r3 = r0.iterator()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r2 = r3.next()
            r1 = r2
            X.1BGj r1 = (X.InterfaceC2206261BGj) r1
            boolean r0 = r1 instanceof X.C2206191BGc
            if (r0 == 0) goto Ld
            X.1BGc r1 = (X.C2206191BGc) r1
            X.1BGf r0 = r1.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto Ld
            if (r2 != 0) goto L36
        L2a:
            java.util.List<X.1BGj> r1 = r4.LIZIZ
            X.1BGc r0 = new X.1BGc
            r0.<init>(r4, r5)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BGL.LIZLLL(X.1BGf):void");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1BGO] */
    /* JADX WARN: Type inference failed for: r15v2, types: [X.1BGP] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1BGU] */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.1BFI, X.1BGQ] */
    public C1BGL(SightBuilder builder) {
        Activity activity;
        Intrinsics.checkNotNullParameter(builder, "builder");
        View view$sight_release = builder.getView$sight_release();
        this.LIZ = view$sight_release;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.LIZLLL = arrayList;
        this.LJ = new C1BGM(builder, new InterfaceC2206271BGk() { // from class: X.1BGU
            @Override // X.InterfaceC2206271BGk
            public final void LIZ(int i) {
                C1BGL this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Object[] array = ((ArrayList) this$0.LIZJ).toArray(new InterfaceC2206271BGk[0]);
                if (array != null) {
                    for (Object obj : array) {
                        ((InterfaceC2206271BGk) obj).LIZ(i);
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        }, new InterfaceC2206261BGj() { // from class: X.1BGO
            @Override // X.InterfaceC2206261BGj
            public final void LIZ(boolean z) {
                Map<String, Set<Object>> map;
                boolean zAdd;
                Map<String, Set<Object>> map2;
                C1BGL this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Object objValueOf = this$0.LJIIIZ;
                if (objValueOf != null) {
                    View view = this$0.LIZ;
                    String str = this$0.LJIIJ;
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (!(objValueOf instanceof Character) && !(objValueOf instanceof Short) && !(objValueOf instanceof Integer) && !(objValueOf instanceof Long) && !(objValueOf instanceof Float) && !(objValueOf instanceof Double) && !(objValueOf instanceof String)) {
                        objValueOf = Integer.valueOf(objValueOf.hashCode());
                    }
                    if (str != null) {
                        if (z) {
                            map2 = C1703300uJh.LIZ;
                        } else {
                            map2 = C1703300uJh.LIZIZ;
                        }
                        Set<Object> linkedHashSet = map2.get(str);
                        if (linkedHashSet == null) {
                            linkedHashSet = new LinkedHashSet<>();
                            map2.put(str, linkedHashSet);
                        }
                        zAdd = linkedHashSet.add(objValueOf);
                    } else {
                        ViewParent parent = view.getParent();
                        if (!(parent instanceof View)) {
                            parent = null;
                        }
                        if (parent == null) {
                            if (!z) {
                                Object tag = view.getTag(R.id.ybr);
                                if ((tag instanceof String) && tag != null) {
                                    LinkedHashMap linkedHashMap = (LinkedHashMap) C1703300uJh.LIZIZ;
                                    Object linkedHashSet2 = linkedHashMap.get(tag);
                                    if (linkedHashSet2 == null) {
                                        linkedHashSet2 = new LinkedHashSet();
                                        linkedHashMap.put(tag, linkedHashSet2);
                                    }
                                    zAdd = ((Set) linkedHashSet2).add(objValueOf);
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            String strValueOf = String.valueOf(parent.hashCode());
                            view.setTag(R.id.ybr, strValueOf);
                            if (z) {
                                map = C1703300uJh.LIZ;
                            } else {
                                map = C1703300uJh.LIZIZ;
                            }
                            Set<Object> linkedHashSet3 = map.get(strValueOf);
                            if (linkedHashSet3 == null) {
                                linkedHashSet3 = new LinkedHashSet<>();
                                map.put(strValueOf, linkedHashSet3);
                            }
                            zAdd = linkedHashSet3.add(objValueOf);
                        }
                    }
                    if (!zAdd) {
                        return;
                    }
                }
                Object[] array = ((ArrayList) this$0.LIZIZ).toArray(new InterfaceC2206261BGj[0]);
                if (array != null) {
                    for (Object obj : array) {
                        ((InterfaceC2206261BGj) obj).LIZ(z);
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        });
        this.LJFF = builder.LJIILLIIL;
        this.LJI = new ArrayList();
        this.LJII = builder.LJIJ;
        this.LJIIJ = builder.LJIILIIL;
        final InterfaceC2206251BGi interfaceC2206251BGi = builder.LJIILJJIL;
        this.LJIIJJI = interfaceC2206251BGi;
        final ComponentActivity componentActivity = builder.LIZ;
        final boolean z = builder.LIZIZ;
        final boolean z2 = builder.LIZLLL;
        final boolean z3 = builder.LJ;
        InterfaceC2206281BGl interfaceC2206281BGl = builder.LJIIL;
        C1BFL c1bfl = builder.LJIIJJI;
        final long j = builder.LIZJ;
        final long j2 = builder.LJFF;
        long j3 = builder.LJIIJ;
        long j4 = builder.LJIIZILJ;
        if (componentActivity != null) {
            this.LJIILIIL = new Application.ActivityLifecycleCallbacks() { // from class: X.1BGP
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity2, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity2, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    AbstractC1298010jm0 abstractC1298010jm0 = this.LJ.LJIJJLI;
                    if (abstractC1298010jm0 instanceof C1297980jlx) {
                        C1297980jlx c1297980jlx = (C1297980jlx) abstractC1298010jm0;
                        if (Intrinsics.areEqual(c1297980jlx.LIZ.get(), componentActivity)) {
                            c1297980jlx.LIZ.clear();
                        }
                    }
                    if (Intrinsics.areEqual(componentActivity, activity2)) {
                        this.LJIIIZ();
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(final Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    boolean zAreEqual = Intrinsics.areEqual(componentActivity, activity2);
                    InterfaceC2206251BGi interfaceC2206251BGi2 = interfaceC2206251BGi;
                    if (interfaceC2206251BGi2 != null) {
                        interfaceC2206251BGi2.log(Intrinsics.stringPlus("activityActive: ", Boolean.valueOf(zAreEqual)));
                    }
                    final C1BGL c1bgl = this;
                    c1bgl.LJ.LJIJ = zAreEqual;
                    if (c1bgl.LJIIIIZZ) {
                        return;
                    }
                    if (!zAreEqual) {
                        c1bgl.LJIIL = true;
                        if (z && c1bgl.LJIIIZ != null) {
                            C1703300uJh.LIZ(c1bgl.LIZ, c1bgl.LJIIJ);
                            InterfaceC2206251BGi interfaceC2206251BGi3 = interfaceC2206251BGi;
                            if (interfaceC2206251BGi3 != null) {
                                interfaceC2206251BGi3.log("clear deduplication, because of activity's changed state");
                            }
                        }
                        this.LJIIIIZZ();
                        this.LJ.LJFF(new C1297980jlx(new WeakReference(activity2)));
                        return;
                    }
                    if (!c1bgl.LJIIL) {
                        return;
                    }
                    c1bgl.LJIIL = false;
                    if (z2 && !C1BFM.LIZJ) {
                        return;
                    }
                    final long j5 = j;
                    C1BGL.LJFF(j5, new Runnable() { // from class: X.1BGT
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z4;
                            C1BGL this$0 = c1bgl;
                            long j6 = j5;
                            Activity activity3 = activity2;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            Intrinsics.checkNotNullParameter(activity3, "$activity");
                            if (!this$0.LJIIIIZZ) {
                                this$0.LJIIJJI();
                                if (j6 > 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                this$0.LJ("onActivityResumed", z4, new C1297980jlx(new WeakReference(activity3)));
                            }
                        }
                    });
                }
            };
            if (!C1BFM.LJIIIIZZ) {
                componentActivity.getApplication().registerActivityLifecycleCallbacks(this.LJIILIIL);
            }
            LJIIL(componentActivity);
            arrayList.add(new ARunnableS177S0200000_46(componentActivity, this, 4));
        }
        if (z2) {
            List<InterfaceC2206161BFz> list = C1BFM.LIZ;
            if (componentActivity == null) {
                Context context = view$sight_release.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "view.context");
                while (context != null) {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    } else {
                        throw new IllegalStateException("The Context is not an FragmentActivity");
                    }
                }
                throw new IllegalStateException("The Context is not an FragmentActivity");
            }
            activity = componentActivity;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!C1BFM.LJFF) {
                C1BFM.LJFF = true;
                C1BFM.LJ = Integer.valueOf(C1BFM.LIZIZ(activity));
                activity.getApplication().registerActivityLifecycleCallbacks(new C0H7V());
            }
            ?? r6 = new C1BFI() { // from class: X.1BGQ
                @Override // X.C1BFI
                public final void LIZ(boolean z4) {
                    InterfaceC2206251BGi interfaceC2206251BGi2 = interfaceC2206251BGi;
                    final C1BGL this$0 = this;
                    final long j5 = j2;
                    boolean z5 = z3;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    if (interfaceC2206251BGi2 != null) {
                        interfaceC2206251BGi2.log(Intrinsics.stringPlus("appActive: ", Boolean.valueOf(z4)));
                    }
                    this$0.LJ.LJIJI = z4;
                    if (!this$0.LJIIIIZZ) {
                        if (z4) {
                            if (!this$0.LJIIL) {
                                C1BGL.LJFF(j5, new Runnable() { // from class: X.1BGS
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z6;
                                        C1BGL this$02 = this$0;
                                        long j6 = j5;
                                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                                        if (!this$02.LJIIIIZZ) {
                                            this$02.LJIIJJI();
                                            if (j6 > 0) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            Context applicationContext = this$02.LIZ.getContext().getApplicationContext();
                                            if (applicationContext != null) {
                                                this$02.LJ("onAppActive", z6, new C1297990jly((Application) applicationContext));
                                                return;
                                            }
                                            throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
                                        }
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        if (z5 && this$0.LJIIIZ != null) {
                            C1703300uJh.LIZ(this$0.LIZ, this$0.LJIIJ);
                            if (interfaceC2206251BGi2 != null) {
                                interfaceC2206251BGi2.log("clear deduplication, because of application's changed state");
                            }
                        }
                        this$0.LJIIIIZZ();
                        C1BGM c1bgm = this$0.LJ;
                        Context applicationContext = this$0.LIZ.getContext().getApplicationContext();
                        if (applicationContext != null) {
                            c1bgm.LJFF(new C1297990jly((Application) applicationContext));
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
                    }
                }
            };
            this.LJIILJJIL = r6;
            if (!C1BFM.LJIIIIZZ) {
                C1BFM.LIZ(r6);
            }
            this.LJ.LJIJI = C1BFM.LIZJ;
            ((ArrayList) this.LIZLLL).add(new ARunnableS382S0100000_46(this, 19));
        }
        C1BGN c1bgn = new C1BGN(this, interfaceC2206281BGl, interfaceC2206251BGi, componentActivity, j4, c1bfl, j3, z2);
        this.LIZ.addOnAttachStateChangeListener(c1bgn);
        if (this.LIZ.isAttachedToWindow()) {
            c1bgn.onViewAttachedToWindow(this.LIZ);
        }
        ((ArrayList) this.LIZLLL).add(new ARunnableS177S0200000_46(c1bgn, this, 5));
    }

    public static void LJFF(long j, Runnable runnable) {
        if (j <= 0) {
            runnable.run();
        } else {
            C1BFM.LJII.postDelayed(runnable, j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006f A[PHI: r1
      0x006f: PHI (r1v2 java.lang.Object) = (r1v1 java.lang.Object), (r1v4 java.lang.Object), (r1v5 java.lang.Object) binds: [B:10:0x001f, B:18:0x0044, B:15:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.String r8, boolean r9, X.AbstractC1298010jm0 r10) {
        /*
            r7 = this;
            boolean r0 = r7.LJIIIIZZ
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.Object r3 = r7.LJIIIZ
            if (r3 == 0) goto L46
            java.util.List<X.1BGk> r0 = r7.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            r2 = 1
            r0 = r0 ^ 1
            if (r0 != 0) goto L46
            android.view.View r4 = r7.LIZ
            java.lang.String r1 = r7.LJIIJ
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r1 != 0) goto L6f
            android.view.ViewParent r1 = r4.getParent()
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L39
            if (r1 == 0) goto L39
            int r0 = r1.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L6f
        L39:
            r0 = 2131402509(0x7f0a9f0d, float:1.842593E38)
            java.lang.Object r1 = r4.getTag(r0)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L46
            if (r1 != 0) goto L6f
        L46:
            X.1BGM r6 = r7.LJ
            r6.getClass()
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "targetReason"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            Y.ARunnableS45S1200000_46 r0 = r6.LJIILJJIL
            if (r0 != 0) goto L6e
            android.view.View r0 = r6.LIZJ
            boolean r0 = r0.isAttachedToWindow()
            if (r0 == 0) goto L6e
            Y.ARunnableS45S1200000_46 r5 = new Y.ARunnableS45S1200000_46
            r0 = 1
            r5.<init>(r6, r10, r8, r0)
            r6.LJIILJJIL = r5
            if (r9 == 0) goto L94
            r5.run()
        L6e:
            return
        L6f:
            java.util.Map<java.lang.String, java.util.Set<java.lang.Object>> r0 = X.C1703300uJh.LIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            java.util.Set r0 = (java.util.Set) r0
            if (r0 == 0) goto L46
            boolean r0 = r0.contains(r3)
            if (r0 != r2) goto L46
            java.util.Map<java.lang.String, java.util.Set<java.lang.Object>> r0 = X.C1703300uJh.LIZIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            java.util.Set r0 = (java.util.Set) r0
            if (r0 == 0) goto L46
            boolean r0 = r0.contains(r3)
            if (r0 != r2) goto L46
            return
        L94:
            long r3 = r6.LJI
            r1 = 16
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto La2
            android.view.View r0 = r6.LIZJ
            t.TimonTransmit.android_view_View_postOnAnimation(r0, r5)
            return
        La2:
            android.view.View r0 = r6.LIZJ
            t.TimonTransmit.android_view_View_postDelayed(r0, r5, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BGL.LJ(java.lang.String, boolean, X.0jm0):void");
    }
}
