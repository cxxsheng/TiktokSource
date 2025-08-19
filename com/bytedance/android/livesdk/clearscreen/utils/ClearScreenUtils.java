package com.bytedance.android.livesdk.clearscreen.utils;

import X.C04YG;
import X.C06EL;
import X.C06EX;
import X.C06WE;
import X.C06WG;
import X.C06WJ;
import X.C06WK;
import X.C06WO;
import X.C1567305y8;
import X.C1576205zZ;
import X.InterfaceC1162204Zt;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.tetris.TetrisElement;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenLogUtils;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.config.LIVE_PINCH_CLEAR_SCREEN_ENABLE;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ClearScreenUtils {
    public static boolean LIZ;
    public static long LJIIJJI;
    public static boolean LJIILIIL;
    public static final HashSet<C06WG> LIZIZ = new HashSet<>();
    public static final HashSet<C06WG> LIZJ = new HashSet<>();
    public static final HashSet<C06WG> LIZLLL = new HashSet<>();
    public static final HashSet<C06WG> LJ = new HashSet<>();
    public static final HashMap<String, C06WG> LJFF = new HashMap<>();
    public static final HashMap<C06WG, String> LJI = new HashMap<>();
    public static final SparseArray<HashSet<String>> LJII = new SparseArray<>();
    public static final SparseArray<HashSet<String>> LJIIIIZZ = new SparseArray<>();
    public static final ArrayList<String> LJIIIZ = new ArrayList<>();
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(70));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(268));
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(267));

    public static long LJFF() {
        return ((Number) LJIIJ.getValue()).longValue();
    }

    public static HashMap LJI() {
        return (HashMap) LJIILJJIL.getValue();
    }

    public static boolean LJII() {
        return ((Boolean) LJIIL.getValue()).booleanValue();
    }

    public static void LJIIL() {
        Iterator<C06WG> it = LIZJ.iterator();
        while (it.hasNext()) {
            C06WG next = it.next();
            ViewPropertyAnimator viewPropertyAnimator = next.LJI;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.setListener(null);
            }
            ViewPropertyAnimator viewPropertyAnimator2 = next.LJI;
            if (viewPropertyAnimator2 != null) {
                viewPropertyAnimator2.cancel();
            }
        }
        LIZJ.clear();
        LJ.clear();
        LIZLLL.clear();
        LIZIZ.clear();
        LJI.clear();
        LJFF.clear();
        if (CleanScreenABUtils.LIZ()) {
            HashMap mapLJI = LJI();
            CollectionsKt__MutableCollectionsKt.removeAll(mapLJI.entrySet(), AFLambdaS355S0000000_3.get$arr$(461));
        } else {
            LJI().clear();
        }
        LIZ = false;
        LJIIIZ.clear();
        if (LJII()) {
            ALogger.i(C06WE.LJIIL, "CleanScreenUtils的reset方法");
        }
        int size = LJIIIIZZ.size();
        for (int i = 0; i < size; i++) {
            SparseArray<HashSet<String>> sparseArray = LJIIIIZZ;
            sparseArray.get(sparseArray.keyAt(i)).clear();
        }
        int size2 = LJII.size();
        for (int i2 = 0; i2 < size2; i2++) {
            SparseArray<HashSet<String>> sparseArray2 = LJII;
            sparseArray2.get(sparseArray2.keyAt(i2)).clear();
        }
    }

    @JvmStatic
    public static final void LJIIZILJ(boolean z) {
        if (!ClearScreenHelper.LJIIIZ(null)) {
            LJIILIIL = false;
        } else {
            LJIILIIL = z;
        }
    }

    public static void LJIIIIZZ(boolean z) {
        int i;
        float f;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        HashSet<C06WG> hashSet = LIZIZ;
        if (hashSet != null) {
            Iterator<C06WG> it = hashSet.iterator();
            while (it.hasNext()) {
                C06WG next = it.next();
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                next.LJ(i);
                ViewPropertyAnimator viewPropertyAnimatorLIZIZ = next.LIZIZ();
                if (viewPropertyAnimatorLIZIZ != null) {
                    if (z) {
                        f = 0.0f;
                    } else {
                        f = 1.0f;
                    }
                    ViewPropertyAnimator viewPropertyAnimatorAlpha = viewPropertyAnimatorLIZIZ.alpha(f);
                    if (viewPropertyAnimatorAlpha != null && (listener = viewPropertyAnimatorAlpha.setListener(null)) != null && (duration = listener.setDuration(LJFF())) != null && (interpolator = duration.setInterpolator(new C1576205zZ())) != null) {
                        interpolator.start();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILL(float r5) {
        /*
            java.util.HashSet<X.06WG> r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils.LIZJ
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r0.iterator()
        Lb:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.06WG r0 = (X.C06WG) r0
            com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType r1 = r0.LJ
            com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType r0 = com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType.TRANS
            if (r1 != r0) goto Lb
            r4.add(r2)
            goto Lb
        L22:
            java.util.Iterator r3 = r4.iterator()
        L26:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r2 = r3.next()
            X.06WG r2 = (X.C06WG) r2
            java.util.ArrayList<java.lang.String> r1 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils.LJIIIZ
            int r0 = r1.size()
            if (r0 == 0) goto L3d
            r2.LIZLLL(r1)
        L3d:
            boolean r0 = r2.LJFF
            if (r0 == 0) goto L5f
            android.view.View r0 = r2.LIZLLL
            if (r0 == 0) goto L6a
            int r0 = r0.getLeft()
        L49:
            float r1 = (float) r0
            float r1 = r1 + r5
            boolean r0 = r2.LJFF
            if (r0 == 0) goto L57
            android.view.View r0 = r2.LIZLLL
            if (r0 == 0) goto L26
            r0.setX(r1)
            goto L26
        L57:
            X.06EX r0 = r2.LIZJ
            if (r0 == 0) goto L26
            r0.setX(r1)
            goto L26
        L5f:
            X.06EX r0 = r2.LIZJ
            if (r0 == 0) goto L6a
            android.view.View r0 = r0.LIZ
            int r0 = r0.getLeft()
            goto L49
        L6a:
            r0 = 0
            goto L49
        L6c:
            java.util.ArrayList<java.lang.String> r1 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils.LJIIIZ
            int r0 = r1.size()
            if (r0 == 0) goto L7a
            com.bytedance.android.livesdk.clearscreen.utils.ClearScreenLogUtils.Companion.LJI(r1)
            r1.clear()
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils.LJIILL(float):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.05vh] */
    public static Pair LIZIZ(boolean z) {
        for (C06WK c06wk : LJI().values()) {
            if (c06wk != 0 && c06wk.LIZIZ(new Object() { // from class: X.05vh
            })) {
                if (z) {
                    C06WE.LJ(c06wk.getInteractType());
                    if (LJII()) {
                        String str = C06WE.LJIIL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("被拦截，进入清屏，当前状态变为 ");
                        sb.append(c06wk.getInteractType());
                        ALogger.d(str, StringBuilderCache.release(sb));
                    }
                } else {
                    C06WE.LJ(ClearScreenConst$InteractType.INTERACT_SHOW);
                    if (LJII()) {
                        ALogger.d(C06WE.LJIIL, "被拦截，退出清屏，当前状态变为 NON_CLEAR");
                    }
                }
                return new Pair(Boolean.FALSE, c06wk.getInteractType());
            }
        }
        if (LJII()) {
            ALogger.d(C06WE.LJIIL, "没被拦截");
        }
        return new Pair(Boolean.TRUE, ClearScreenConst$InteractType.INTERACT_SHOW);
    }

    public static void LJIIJ(int i, ElementType element) {
        Intrinsics.checkNotNullParameter(element, "element");
        LIZ(i, element, LJIIIIZZ);
    }

    public static void LJIIJJI(int i, ElementType element) {
        Intrinsics.checkNotNullParameter(element, "element");
        LIZ(i, element, LJII);
    }

    public static boolean LIZJ(C06WG view, SparseArray map) {
        HashSet hashSet;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(map, "map");
        String str = LJI.get(view);
        if (str != null && str.length() != 0 && (hashSet = (HashSet) map.get(CleanScreenABUtils.getEnterClearMode())) != null) {
            Iterator it = hashSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                if (Intrinsics.areEqual(str, it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0052 A[PHI: r1
      0x0052: PHI (r1v5 com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext) = 
      (r1v4 com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext)
      (r1v8 com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext)
     binds: [B:24:0x0042, B:31:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIILLIIL(java.util.HashSet r3, X.C06WG r4) {
        /*
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r1 = r4.LJIIIZ
            r2 = 0
            if (r1 != 0) goto L11
            com.bytedance.android.live.core.tetris.layer.core.element.Element<?> r0 = r4.LIZIZ
            if (r0 == 0) goto L83
            com.bytedance.android.live.core.tetris.layer.LayerContext r1 = r0.a
        Lb:
            boolean r0 = r1 instanceof com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext
            if (r0 == 0) goto L81
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r1 = (com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext) r1
        L11:
            boolean r0 = r3.contains(r4)
            r3 = 0
            if (r0 == 0) goto L5d
            boolean r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils.LJIILIIL
            if (r0 == 0) goto L5d
            if (r1 == 0) goto L5d
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r0 = X.C1619206Fn.LJIIJJI(r1)
            if (r0 == 0) goto L5d
            X.04Zt r0 = r0.getCleanMode()
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType r0 = com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType.SCROLL_CLEAR
            int r0 = r0.getId()
            if (r1 == r0) goto L5d
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r4.LJIIIIZZ
            if (r0 != 0) goto L7f
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r1 = r4.LJIIIZ
            if (r1 != 0) goto L52
            com.bytedance.android.live.core.tetris.layer.core.element.Element<?> r0 = r4.LIZIZ
            if (r0 == 0) goto L7d
            com.bytedance.android.live.core.tetris.layer.LayerContext r1 = r0.a
        L4a:
            boolean r0 = r1 instanceof com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext
            if (r0 == 0) goto L56
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r1 = (com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext) r1
            if (r1 == 0) goto L56
        L52:
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r1.getDataCenter()
        L56:
            boolean r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LJIIIZ(r2)
            if (r0 == 0) goto L5d
            r3 = 1
        L5d:
            java.lang.String r2 = X.C06WE.LJIIL
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "shouldClearWhenScan "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = "， view:"
            r1.append(r0)
            java.lang.String r0 = r4.LJII
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.d(r2, r0)
            return r3
        L7d:
            r1 = r2
            goto L4a
        L7f:
            r2 = r0
            goto L56
        L81:
            r1 = r2
            goto L11
        L83:
            r1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils.LJIILLIIL(java.util.HashSet, X.06WG):boolean");
    }

    public static void LJIIIZ(String description, View view, C1567305y8 c1567305y8) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(view, "view");
        C06WG c06wg = new C06WG(view, ClearScreenConst$AnimType.ALPHA, description, c1567305y8);
        LJFF.put(description, c06wg);
        LJI.put(c06wg, description);
    }

    public static void LIZ(int i, ElementType element, SparseArray map) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(map, "map");
        if (map.get(i) == null) {
            map.put(i, new HashSet());
        }
        HashSet hashSet = (HashSet) map.get(i);
        if (hashSet != null) {
            hashSet.add(element.LIZ);
        }
    }

    public static boolean LJ(int i, ElementType elementType, SparseArray map) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Intrinsics.checkNotNullParameter(map, "map");
        if (map.get(i) == null) {
            return false;
        }
        Object obj = map.get(i);
        Intrinsics.checkNotNull(obj);
        if (!((HashSet) obj).contains(elementType.LIZ)) {
            return false;
        }
        return true;
    }

    public static void LJIILJJIL(ElementType elementType, View view, C1567305y8 c1567305y8) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Intrinsics.checkNotNullParameter(view, "view");
        C06WG c06wg = new C06WG(view, ClearScreenConst$AnimType.ALPHA, elementType.LIZ, c1567305y8);
        LJFF.put(elementType.LIZ, c06wg);
        LJI.put(c06wg, elementType.LIZ);
        if (LJ(CleanScreenABUtils.getEnterClearMode(), elementType, LJIIIIZZ)) {
            LIZIZ.add(c06wg);
        }
        if (LJIILLIIL(LIZIZ, c06wg)) {
            c06wg.LJ(0);
        }
    }

    public static void LJIILIIL(Element element, ClearScreenConst$AnimType animType, boolean z, Function1 otherAddView) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKn1;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(animType, "animType");
        Intrinsics.checkNotNullParameter(otherAddView, "otherAddView");
        C06WG c06wg = new C06WG(element, animType);
        c06wg.LIZ = z;
        LJFF.put(element.e.LIZ, c06wg);
        LJI.put(c06wg, element.e.LIZ);
        int enterClearMode = CleanScreenABUtils.getEnterClearMode();
        ElementType elementType = element.e;
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        if (!LJ(enterClearMode, elementType, LJII)) {
            LIZJ.add(c06wg);
            if (LJII()) {
                String str = C06WE.LJIIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("当前添加元素为 ");
                sb.append(c06wg.LJII);
                ALogger.d(str, StringBuilderCache.release(sb));
            }
            otherAddView.invoke(element);
            Room value = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                value = room.getValue();
            }
            if (VrUtils.LJIJJ(value) && VrUtils.LJJI() && roomContextLIZLLL != null && (interfaceC1162204ZtKn1 = roomContextLIZLLL.kn1()) != null && interfaceC1162204ZtKn1.getValue().booleanValue()) {
                c06wg.LJ(8);
            } else {
                c06wg.LJ(0);
            }
        }
        if (LJIILLIIL(LIZJ, c06wg)) {
            c06wg.LJ(8);
        }
    }

    public static void LIZLLL(C06WG c06wg, final float f, final boolean z, boolean z2, ClearScreenConst$AnimType animType, long j) {
        Iterable iterableListOf;
        float f2;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator interpolator2;
        ViewPropertyAnimator listener2;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRm1;
        Element<?> element;
        C06WO c06wo;
        Intrinsics.checkNotNullParameter(animType, "animType");
        if (c06wg == null || (iterableListOf = CollectionsKt__CollectionsJVMKt.listOf(c06wg)) == null) {
            iterableListOf = LIZJ;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterableListOf) {
            C06WG c06wg2 = (C06WG) obj;
            if (z2 || c06wg2.LJ == animType) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            final C06WG c06wg3 = (C06WG) it.next();
            if (!c06wg3.LIZ || (element = c06wg3.LIZIZ) == null || (c06wo = (C06WO) element.LJFF(C06WO.class)) == null || c06wo.Ka()) {
                ViewPropertyAnimator viewPropertyAnimatorLIZIZ = c06wg3.LIZIZ();
                if (viewPropertyAnimatorLIZIZ != null) {
                    viewPropertyAnimatorLIZIZ.cancel();
                }
                int i = C06WJ.LIZ[animType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            if (z) {
                                c06wg3.LJ(8);
                            } else {
                                c06wg3.LJ(0);
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        if (!z) {
                            c06wg3.LJ(0);
                            if (LIVE_PINCH_CLEAR_SCREEN_ENABLE.INSTANCE.getValue().booleanValue() && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (interfaceC1162204ZtRm1 = roomContextLIZLLL.rm1()) != null && interfaceC1162204ZtRm1.getValue().booleanValue()) {
                                final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils$disappearNormal$2$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        float f3;
                                        ViewPropertyAnimator interpolator3;
                                        ViewPropertyAnimator viewPropertyAnimatorLIZIZ2 = c06wg3.LIZIZ();
                                        if (viewPropertyAnimatorLIZIZ2 != null) {
                                            if (z) {
                                                f3 = f;
                                            } else {
                                                f3 = 0.0f;
                                            }
                                            ViewPropertyAnimator viewPropertyAnimatorTranslationX = viewPropertyAnimatorLIZIZ2.translationX(f3);
                                            if (viewPropertyAnimatorTranslationX != null && (interpolator3 = viewPropertyAnimatorTranslationX.setInterpolator(new C1576205zZ())) != null) {
                                                interpolator3.start();
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                };
                                if (c06wg3.LJFF) {
                                    View view = c06wg3.LIZLLL;
                                    if (view != null) {
                                        TimonTransmit.android_view_View_postDelayed(view, new Runnable(function0) { // from class: X.06WM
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
                                    }
                                } else {
                                    C06EX c06ex = c06wg3.LIZJ;
                                    if (c06ex != null) {
                                        TimonTransmit.android_view_View_postDelayed(c06ex.LIZ, new C06EL(function0), j);
                                    }
                                }
                            }
                        }
                        final float portraitWidth = 1 - (f / ScreenUtils.getPortraitWidth());
                        ViewPropertyAnimator viewPropertyAnimatorLIZIZ2 = c06wg3.LIZIZ();
                        if (viewPropertyAnimatorLIZIZ2 != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorLIZIZ2.alpha(portraitWidth)) != null && (duration2 = viewPropertyAnimatorAlpha.setDuration(j)) != null && (interpolator2 = duration2.setInterpolator(new C1576205zZ())) != null && (listener2 = interpolator2.setListener(new AnimatorListenerAdapter() { // from class: X.06WI
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                if (!Intrinsics.areEqual(c06wg3.LIZ(), portraitWidth)) {
                                    C06WG c06wg4 = c06wg3;
                                    float f3 = portraitWidth;
                                    if (c06wg4.LJFF) {
                                        View view2 = c06wg4.LIZLLL;
                                        if (view2 != null) {
                                            view2.setAlpha(f3);
                                        }
                                    } else {
                                        C06EX c06ex2 = c06wg4.LIZJ;
                                        if (c06ex2 != null) {
                                            c06ex2.setAlpha(f3);
                                        }
                                    }
                                }
                                if (z) {
                                    c06wg3.LJ(8);
                                } else {
                                    if (c06wg3.LIZJ()) {
                                        return;
                                    }
                                    c06wg3.LJ(0);
                                }
                            }
                        })) != null) {
                            listener2.start();
                        }
                    }
                } else {
                    if (!z) {
                        if (LJIIIZ.size() != 0) {
                            HashSet<C06WG> hashSet = LIZJ;
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<C06WG> it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                C06WG next = it2.next();
                                if (next.LJ == ClearScreenConst$AnimType.TRANS) {
                                    arrayList2.add(next);
                                }
                            }
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                ((C06WG) it3.next()).LIZLLL(LJIIIZ);
                            }
                        }
                        ArrayList<String> arrayList3 = LJIIIZ;
                        if (arrayList3.size() != 0) {
                            ClearScreenLogUtils.Companion.LJI(arrayList3);
                            arrayList3.clear();
                        }
                    }
                    ViewPropertyAnimator viewPropertyAnimatorLIZIZ3 = c06wg3.LIZIZ();
                    if (viewPropertyAnimatorLIZIZ3 != null) {
                        if (z) {
                            f2 = f;
                        } else {
                            f2 = 0.0f;
                        }
                        ViewPropertyAnimator viewPropertyAnimatorTranslationX = viewPropertyAnimatorLIZIZ3.translationX(f2);
                        if (viewPropertyAnimatorTranslationX != null && (duration = viewPropertyAnimatorTranslationX.setDuration(j)) != null && (interpolator = duration.setInterpolator(new C1576205zZ())) != null && (listener = interpolator.setListener(new AnimatorListenerAdapter() { // from class: X.06WH
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                InterfaceC1162204Zt<Room> room;
                                String strBc;
                                String strBc2;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                if (z) {
                                    C06WG c06wg4 = c06wg3;
                                    ArrayList<String> clearGoneList = ClearScreenUtils.LJIIIZ;
                                    c06wg4.getClass();
                                    Intrinsics.checkNotNullParameter(clearGoneList, "clearGoneList");
                                    if (LiveInfraSettingKeys.LIVE_CLEAR_SCREEN_WIDGET_GONE_OPTIMIZE.getValue().booleanValue() && LiveInfraSettingKeys.LIVE_CLEAR_SCREEN_WIDGET_GONE_OPTIMIZE_SWITCHER.getValue().booleanValue() && !c06wg4.LJFF) {
                                        Element<?> element2 = c06wg4.LIZIZ;
                                        if (element2 instanceof WidgetElement) {
                                            Intrinsics.checkNotNull(element2, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement");
                                            InterfaceC1593270rSE interfaceC1593270rSE = (InterfaceC1593270rSE) element2.LJFF(InterfaceC1593270rSE.class);
                                            if (interfaceC1593270rSE != null && (strBc2 = interfaceC1593270rSE.Bc()) != null) {
                                                clearGoneList.add(strBc2);
                                                return;
                                            }
                                            return;
                                        }
                                        Element<?> element3 = c06wg4.LIZIZ;
                                        if (!(element3 instanceof TetrisElement)) {
                                            return;
                                        }
                                        Intrinsics.checkNotNull(element3, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.element.tetris.TetrisElement");
                                        List<Element<?>> list = ((TetrisElement) element3).q;
                                        ArrayList arrayList4 = new ArrayList();
                                        Iterator it4 = ((ArrayList) list).iterator();
                                        while (it4.hasNext()) {
                                            Object next2 = it4.next();
                                            if (next2 instanceof WidgetElement) {
                                                arrayList4.add(next2);
                                            }
                                        }
                                        Iterator it5 = arrayList4.iterator();
                                        while (it5.hasNext()) {
                                            Element element4 = (Element) it5.next();
                                            Intrinsics.checkNotNull(element4, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement");
                                            InterfaceC1593270rSE interfaceC1593270rSE2 = (InterfaceC1593270rSE) element4.LJFF(InterfaceC1593270rSE.class);
                                            if (interfaceC1593270rSE2 != null && (strBc = interfaceC1593270rSE2.Bc()) != null) {
                                                clearGoneList.add(strBc);
                                            }
                                        }
                                        return;
                                    }
                                    return;
                                }
                                Room value = null;
                                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null) {
                                    value = room.getValue();
                                }
                                if (VrUtils.LJIJJ(value) && !c06wg3.LIZJ() && VrUtils.LJJI()) {
                                    c06wg3.LJ(0);
                                    return;
                                }
                                if (z || c06wg3.LIZJ()) {
                                    return;
                                }
                                Object value2 = ClearScreenHelper.LJI.getValue();
                                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                if (!((Boolean) value2).booleanValue()) {
                                    return;
                                }
                                c06wg3.LJ(0);
                            }
                        })) != null) {
                            listener.start();
                        }
                    }
                }
                if (LJII()) {
                    String str = C06WE.LJIIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("当前要操作的元素内容 ");
                    sb.append(c06wg3.LJII);
                    sb.append(", enableCustom: ");
                    sb.append(z2);
                    sb.append(", animType: ");
                    sb.append(animType.getId());
                    sb.append(", isClear: ");
                    sb.append(z);
                    ALogger.i(str, StringBuilderCache.release(sb));
                }
            }
        }
    }
}
