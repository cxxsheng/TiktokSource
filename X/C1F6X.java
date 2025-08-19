package X;

import X.C1F6X;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.INitaMonitor;
import com.bytedance.nita.api.INitaView;
import com.bytedance.nita.exception.NitaViewNotFindException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1F6X, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F6X {
    public static final C1F6X LIZIZ = new C1F6X();
    public static final ConcurrentHashMap<String, INitaView> LIZ = new ConcurrentHashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.View LIZIZ(com.bytedance.nita.api.INitaView r9, int r10, android.content.Context r11, kotlin.jvm.functions.Function1 r12) {
        /*
            long r4 = java.lang.System.currentTimeMillis()
            int r0 = X.C2305571F6i.LIZ()
            r0 = r0 & 32
            if (r0 == 0) goto Lba
            r0 = 0
            com.bytedance.nita.INitaConfigService r0 = com.ss.android.ugc.aweme.services.NitaConfigServiceImpl.createINitaConfigServicebyMonsterPlugin(r0)
            if (r0 == 0) goto La2
            java.util.Map r1 = r0.getConfigMap()
            if (r1 == 0) goto La2
        L19:
            java.lang.String r0 = "key_relay_timeout"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 != 0) goto L24
            r1 = 0
        L24:
            java.lang.Integer r1 = (java.lang.Integer) r1
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 == 0) goto L9e
            int r0 = r1.intValue()
            if (r0 >= 0) goto La0
        L30:
            com.bytedance.nita.view.NitaViewFactory r0 = r9.viewFactory()
            boolean r0 = r0 instanceof X.InterfaceC2305581F6j
            if (r0 == 0) goto Lba
            android.os.Looper r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            java.lang.String r0 = "Looper.getMainLooper()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            java.lang.Thread r1 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.getLooperThread(r1)
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lba
            com.bytedance.nita.view.NitaViewFactory r0 = r9.viewFactory()
            java.lang.String r3 = "null cannot be cast to non-null type com.bytedance.nita.view.NitaViewRelayFactory"
            if (r0 == 0) goto Lb4
            X.1F6j r0 = (X.InterfaceC2305581F6j) r0
            android.view.View r2 = r0.LIZ(r10, r2)
            if (r2 != 0) goto L6e
            com.bytedance.nita.view.NitaViewFactory r1 = r9.viewFactory()
            if (r1 == 0) goto La8
            android.view.ViewGroup r0 = r9.parent(r11)
            android.view.View r1 = r1.inflate(r11, r0, r10)
        L6d:
            return r1
        L6e:
            com.bytedance.nita.view.NitaViewFactory r1 = r9.viewFactory()
            if (r1 == 0) goto Lae
            X.1F6j r1 = (X.InterfaceC2305581F6j) r1
            android.view.ViewGroup r0 = r9.parent(r11)
            android.view.View r1 = r1.LIZIZ(r11, r10, r0, r2)
            if (r1 != 0) goto L83
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L83:
            if (r12 == 0) goto L88
            r12.invoke(r1)
        L88:
            com.bytedance.nita.Nita r0 = com.bytedance.nita.Nita.INSTANCE
            r0.getClass()
            com.bytedance.nita.api.INitaMonitor r6 = com.bytedance.nita.Nita.LJIIIZ()
            if (r6 == 0) goto L6d
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r7 - r4
            java.lang.String r12 = "relay"
            r6.logInflateTime(r7, r9, r10, r11, r12)
            return r1
        L9e:
            r0 = 200(0xc8, float:2.8E-43)
        La0:
            r2 = r0
            goto L30
        La2:
            java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
            goto L19
        La8:
            kotlin.TypeCastException r0 = new kotlin.TypeCastException
            r0.<init>(r3)
            throw r0
        Lae:
            kotlin.TypeCastException r0 = new kotlin.TypeCastException
            r0.<init>(r3)
            throw r0
        Lb4:
            kotlin.TypeCastException r0 = new kotlin.TypeCastException
            r0.<init>(r3)
            throw r0
        Lba:
            com.bytedance.nita.view.NitaViewFactory r1 = r9.viewFactory()
            android.view.ViewGroup r0 = r9.parent(r11)
            android.view.View r2 = r1.inflate(r11, r0, r10)
            int r0 = X.C2305571F6i.LIZ()
            r0 = r0 & 16
            if (r0 == 0) goto Le6
            java.util.concurrent.ConcurrentHashMap<com.bytedance.nita.api.NitaSchdulerType, X.1F6S> r1 = X.C934160aJ9.LIZ
            com.bytedance.nita.api.NitaSchdulerType r0 = r9.schdulerType()
            java.lang.Object r1 = r1.get(r0)
            if (r1 != 0) goto Ldd
            kotlin.jvm.internal.Intrinsics.throwNpe()
        Ldd:
            X.1F6S r1 = (X.C1F6S) r1
            java.lang.String r0 = r9.viewTag()
            r1.LIZLLL(r0)
        Le6:
            com.bytedance.nita.Nita r0 = com.bytedance.nita.Nita.INSTANCE
            r0.getClass()
            com.bytedance.nita.api.INitaMonitor r6 = com.bytedance.nita.Nita.LJIIIZ()
            if (r6 == 0) goto Lfb
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r7 - r4
            java.lang.String r12 = "default"
            r6.logInflateTime(r7, r9, r10, r11, r12)
        Lfb:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1F6X.LIZIZ(com.bytedance.nita.api.INitaView, int, android.content.Context, kotlin.jvm.functions.Function1):android.view.View");
    }

    public static void LIZJ(INitaView iNitaView, int i, View view, Context context, boolean z) {
        if (view == null) {
            return;
        }
        if (!(context instanceof Activity)) {
            C1F6W c1f6w = C1F6W.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nitaView currentContext is ApplicationContext,view type is ");
            sb.append(view.getClass().getSimpleName());
            StringBuilderCache.release(sb);
            c1f6w.getClass();
            Nita.INSTANCE.getClass();
            Nita.LJII();
            return;
        }
        if (view.getContext() instanceof C12ZZ) {
            Context context2 = view.getContext();
            if (context2 != null) {
                ((C12ZZ) context2).LIZ = new WeakReference<>(context);
                if (z) {
                    Field field = C2305501F6b.LIZ;
                    Activity activity = (Activity) context;
                    C2305501F6b.LIZLLL(activity, view);
                    if (iNitaView != null) {
                        iNitaView.onAllContextReplaced(view, activity, i);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.nita.context.NitaContext");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, android.view.View] */
    public static Object LIZ(final Context context, final boolean z, final boolean z2, final String str, final int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1F6T c1f6t = C1F6T.z;
        objectRef.element = c1f6t.LJI(context, i, z2, str);
        final INitaView iNitaView = LIZ.get(str);
        if (iNitaView != null) {
            View view = (View) objectRef.element;
            if (view != null) {
                LIZJ(iNitaView, i, view, context, z);
                Nita.INSTANCE.getClass();
                INitaMonitor iNitaMonitorLJIIIZ = Nita.LJIIIZ();
                if (iNitaMonitorLJIIIZ != null) {
                    iNitaMonitorLJIIIZ.logAcquireViewTime(System.currentTimeMillis() - jCurrentTimeMillis, iNitaView, i, false, true, context);
                }
                return objectRef.element;
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = false;
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            booleanRef2.element = false;
            if ((C2305571F6i.LIZ() & 4) != 0) {
                ?? LJI = c1f6t.LJI(context, i, z2, str);
                objectRef.element = LJI;
                if (LJI == 0) {
                    synchronized (iNitaView.acquireLock(i)) {
                        ?? LJI2 = c1f6t.LJI(context, i, z2, str);
                        objectRef.element = LJI2;
                        if (LJI2 == 0) {
                            objectRef.element = LIZIZ(iNitaView, i, context, new Function1<View, Unit>() { // from class: com.bytedance.nita.view.ViewManager$getView$$inlined$synchronized$lambda$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(View view2) {
                                    C1F6X.LIZJ(iNitaView, i, view2, context, z);
                                    return Unit.INSTANCE;
                                }
                            });
                            booleanRef2.element = true;
                            booleanRef.element = false;
                        } else {
                            LIZJ(iNitaView, i, LJI2, context, z);
                            booleanRef2.element = true;
                            booleanRef.element = true;
                        }
                    }
                } else {
                    LIZJ(iNitaView, i, LJI, context, z);
                    booleanRef2.element = false;
                    booleanRef.element = true;
                }
            } else {
                synchronized (iNitaView.acquireLock(i)) {
                    ?? LJI3 = c1f6t.LJI(context, i, z2, str);
                    objectRef.element = LJI3;
                    if (LJI3 == 0) {
                        objectRef.element = LIZIZ(iNitaView, i, context, null);
                        booleanRef2.element = true;
                        booleanRef.element = false;
                    } else {
                        LIZJ(iNitaView, i, LJI3, context, z);
                        booleanRef2.element = true;
                        booleanRef.element = true;
                    }
                }
            }
            Nita.INSTANCE.getClass();
            INitaMonitor iNitaMonitorLJIIIZ2 = Nita.LJIIIZ();
            if (iNitaMonitorLJIIIZ2 != null) {
                iNitaMonitorLJIIIZ2.logAcquireViewTime(System.currentTimeMillis() - jCurrentTimeMillis, iNitaView, i, booleanRef2.element, booleanRef.element, context);
            }
            T t2 = objectRef.element;
            if (t2 == 0) {
                Intrinsics.throwNpe();
            }
            return t2;
        }
        throw new NitaViewNotFindException(str);
    }
}
