package com.bytedance.als.dsl;

import X.AbstractC1386510m4k;
import X.AbstractC2274651Dts;
import X.C0S0P;
import X.C1984707jG;
import X.C1IBP;
import X.C1IBQ;
import X.C2269431DlS;
import X.C2269451DlU;
import X.C2269461DlV;
import X.C2274201Dt9;
import X.C2274291DtI;
import X.C697650RIa;
import X.C717470RyQ;
import X.FragmentC2273221DrZ;
import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.als.exceptions.FindALSFrameworkException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class AlsDSLKt {
    public static final ObjectContainer LJII(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        return LIZJ(fragmentActivity).LJFF();
    }

    public static final synchronized AbstractC1386510m4k LIZLLL(AbstractC2274651Dts scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return LJ(scene);
    }

    public static final synchronized AbstractC1386510m4k LJFF(AbstractC2274651Dts scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return LJI(scene);
    }

    public static final synchronized AbstractC1386510m4k LJI(AbstractC2274651Dts scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return ((AlsVMContainer) C2269451DlU.LIZ.LIZ(scene, AlsVMContainer.class)).b;
    }

    public static final synchronized ObjectContainer LJIIIIZZ(AbstractC2274651Dts abstractC2274651Dts) {
        ObjectContainer objectContainerLJFF;
        Intrinsics.checkNotNullParameter(abstractC2274651Dts, "<this>");
        AbstractC1386510m4k abstractC1386510m4kLJFF = LJFF(abstractC2274651Dts);
        if (abstractC1386510m4kLJFF != null) {
            objectContainerLJFF = abstractC1386510m4kLJFF.LJFF();
        } else {
            objectContainerLJFF = null;
        }
        return objectContainerLJFF;
    }

    public static final AbstractC1386510m4k LIZJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activity);
        sb.append(" findAlsContainer");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        AlsVMContainer alsVMContainer = (AlsVMContainer) C2269461DlV.LIZ(activity, AlsVMContainer.class);
        alsVMContainer.al1(activity);
        AbstractC1386510m4k abstractC1386510m4k = alsVMContainer.b;
        if (abstractC1386510m4k != null) {
            return abstractC1386510m4k;
        }
        throw new RuntimeException("AlsLogicContainer not found");
    }

    public static final void LJIIIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        Fragment fragmentFindFragmentByTag = fragmentActivity.getFragmentManager().findFragmentByTag("ALS.ActivityLifecycleFragment");
        if (!(fragmentFindFragmentByTag instanceof FragmentC2273221DrZ) || fragmentFindFragmentByTag == null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(fragmentActivity.getFragmentManager().beginTransaction(), new FragmentC2273221DrZ(), "ALS.ActivityLifecycleFragment").commit();
            fragmentActivity.getFragmentManager().executePendingTransactions();
        }
    }

    public static final synchronized AbstractC1386510m4k LJ(AbstractC2274651Dts scene) {
        final boolean z;
        AbstractC1386510m4k abstractC1386510m4k;
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene);
        sb.append(" findAlsContainer");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        AlsVMContainer alsVMContainer = (AlsVMContainer) C2269451DlU.LIZ.LIZ(scene, AlsVMContainer.class);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(scene);
        sb2.append(" Scene findAlsContainer find AlsVMContainer ");
        sb2.append(alsVMContainer);
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
        if (alsVMContainer.b != null) {
            z = true;
        } else {
            z = false;
        }
        if (C2274201Dt9.LIZ) {
            alsVMContainer.Zk1(scene);
        }
        abstractC1386510m4k = alsVMContainer.b;
        if (abstractC1386510m4k != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(scene);
            sb3.append(" return AlsLogicContainer ");
            sb3.append(abstractC1386510m4k);
            C2269431DlS.LIZ(StringBuilderCache.release(sb3));
        } else {
            C1984707jG.LIZ(new Function0<Unit>() { // from class: com.bytedance.als.dsl.AlsDSLKt$findAlsContainer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    if (z) {
                        throw new FindALSFrameworkException("AlsLogicContainer not found because it was cleaned");
                    }
                    throw new FindALSFrameworkException("AlsLogicContainer not found");
                }
            });
            if (z) {
                throw new FindALSFrameworkException("AlsLogicContainer not found because it was cleaned");
            }
            throw new FindALSFrameworkException("AlsLogicContainer not found");
        }
        return abstractC1386510m4k;
    }

    public static void LIZIZ(AbstractC2274651Dts abstractC2274651Dts, Function1 init) {
        Intrinsics.checkNotNullParameter(abstractC2274651Dts, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(abstractC2274651Dts);
        sb.append(" GroupScene attach{} start");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        AlsComponentBuilder alsComponentBuilder = new AlsComponentBuilder(LJIIJ(null, abstractC2274651Dts, null));
        init.invoke(alsComponentBuilder);
        alsComponentBuilder.LIZ.LJII();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(abstractC2274651Dts);
        sb2.append(" GroupScene attach{} end");
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
    }

    public static final void LIZ(FragmentActivity fragmentActivity, Function1 init) {
        FragmentC2273221DrZ fragmentC2273221DrZ;
        AbstractC1386510m4k c1ibq;
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fragmentActivity);
        sb.append(" FragmentActivity attach{} start");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(fragmentActivity);
        sb2.append(" findAlsContainer");
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
        AlsVMContainer alsVMContainer = (AlsVMContainer) C2269461DlV.LIZ(fragmentActivity, AlsVMContainer.class);
        alsVMContainer.al1(fragmentActivity);
        if (alsVMContainer.b == null) {
            C0S0P c0s0pLIZ = C697650RIa.LIZ(fragmentActivity);
            ObjectContainer objectContainerZk1 = C2274291DtI.LIZJ(fragmentActivity, null).Zk1();
            if (objectContainerZk1 == null) {
                C1984707jG.LIZ(AFLambdaS347S0000000_49.get$arr$(5));
            }
            FragmentManager fragmentManager = fragmentActivity.getFragmentManager();
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ALS.ActivityLifecycleFragment");
            if (!(fragmentFindFragmentByTag instanceof FragmentC2273221DrZ) || (fragmentC2273221DrZ = (FragmentC2273221DrZ) fragmentFindFragmentByTag) == null) {
                fragmentC2273221DrZ = new FragmentC2273221DrZ();
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(fragmentManager.beginTransaction(), fragmentC2273221DrZ, "ALS.ActivityLifecycleFragment").commitAllowingStateLoss();
                fragmentManager.executePendingTransactions();
            }
            LifecycleRegistry lifecycleRegistry = fragmentC2273221DrZ.a;
            String simpleName = Reflection.getOrCreateKotlinClass(fragmentActivity.getClass()).getSimpleName();
            String str = "";
            if (alsVMContainer.a.LIZIZ) {
                if (simpleName != null) {
                    str = simpleName;
                }
                c1ibq = new C1IBP(str, lifecycleRegistry, c0s0pLIZ, objectContainerZk1, alsVMContainer.a, null);
            } else {
                if (simpleName != null) {
                    str = simpleName;
                }
                c1ibq = new C1IBQ(str, lifecycleRegistry, c0s0pLIZ, objectContainerZk1, alsVMContainer.a, null);
            }
            alsVMContainer.b = c1ibq;
        }
        AbstractC1386510m4k abstractC1386510m4k = alsVMContainer.b;
        Intrinsics.checkNotNull(abstractC1386510m4k);
        AlsComponentBuilder alsComponentBuilder = new AlsComponentBuilder(abstractC1386510m4k);
        init.invoke(alsComponentBuilder);
        alsComponentBuilder.LIZ.LJII();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(fragmentActivity);
        sb3.append(" FragmentActivity attach{} start");
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
    }

    public static final synchronized AbstractC1386510m4k LJIIJ(String str, AbstractC2274651Dts scene, StackTraceElement[] stackTraceElementArr) {
        AbstractC1386510m4k abstractC1386510m4k;
        ObjectContainer objectContainerZk1;
        AbstractC1386510m4k c1ibq;
        String simpleName = str;
        synchronized (AlsDSLKt.class) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(scene);
            sb.append(" requireAlsContainer");
            C2269431DlS.LIZ(StringBuilderCache.release(sb));
            AlsVMContainer alsVMContainer = (AlsVMContainer) C2269451DlU.LIZ.LIZ(scene, AlsVMContainer.class);
            if (C2274201Dt9.LIZ) {
                alsVMContainer.Zk1(scene);
            }
            if (alsVMContainer.b == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(scene);
                sb2.append(" create new AlsContainer");
                C2269431DlS.LIZ(StringBuilderCache.release(sb2));
                Activity activityRequireActivity = scene.requireActivity();
                Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                C0S0P c0s0pLIZ = C697650RIa.LIZ((FragmentActivity) activityRequireActivity);
                C717470RyQ c717470RyQ = alsVMContainer.c;
                if (c717470RyQ != null) {
                    objectContainerZk1 = c717470RyQ.Zk1();
                } else {
                    objectContainerZk1 = null;
                }
                if (objectContainerZk1 == null) {
                    C1984707jG.LIZ(AFLambdaS347S0000000_49.get$arr$(6));
                }
                if (simpleName == null || StringsKt__StringsKt.isBlank(simpleName)) {
                    simpleName = Reflection.getOrCreateKotlinClass(scene.getClass()).getSimpleName();
                }
                if (alsVMContainer.a.LIZIZ) {
                    if (simpleName == null) {
                        simpleName = "";
                    }
                    Lifecycle lifecycle = scene.getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle, "scene.lifecycle");
                    c1ibq = new C1IBP(simpleName, lifecycle, c0s0pLIZ, objectContainerZk1, alsVMContainer.a, stackTraceElementArr);
                } else {
                    if (simpleName == null) {
                        simpleName = "";
                    }
                    Lifecycle lifecycle2 = scene.getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle2, "scene.lifecycle");
                    c1ibq = new C1IBQ(simpleName, lifecycle2, c0s0pLIZ, objectContainerZk1, alsVMContainer.a, stackTraceElementArr);
                }
                alsVMContainer.b = c1ibq;
                if (C2274201Dt9.LIZ) {
                    alsVMContainer.bl1(scene);
                }
            }
            abstractC1386510m4k = alsVMContainer.b;
            Intrinsics.checkNotNull(abstractC1386510m4k);
        }
        return abstractC1386510m4k;
    }
}
