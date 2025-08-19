package com.bytedance.android.anniex.container.util;

import X.C1487010ogq;
import android.content.Context;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.sdk.param.LaunchMode;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnnieXContainerManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(13));

    public static LinkedHashMap LIZLLL() {
        return (LinkedHashMap) LIZ.getValue();
    }

    public static IContainer LIZJ(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Reference reference = (Reference) LIZLLL().get(containerId);
        if (reference != null) {
            return (IContainer) reference.get();
        }
        return null;
    }

    public static void LIZ(IContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
        String bDXTag = container.getBDXTag();
        if (bDXTag != null) {
            LJFF(bDXTag, container.getBDXLaunchMode(), container);
        }
        LIZLLL().put(container.getContainerId(), new WeakReference(container));
    }

    public static boolean LIZIZ(String containerId) {
        IContainer iContainer;
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Reference reference = (Reference) LIZLLL().remove(containerId);
        if (reference != null && (iContainer = (IContainer) reference.get()) != null) {
            iContainer.close();
            iContainer.release();
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ(IContainer container) {
        Map.Entry entry;
        Reference reference;
        Intrinsics.checkNotNullParameter(container, "container");
        Set it = LIZLLL().entrySet();
        Intrinsics.checkNotNullExpressionValue(it, "it");
        Object obj = null;
        if ((!it.isEmpty()) && (entry = (Map.Entry) CollectionsKt___CollectionsKt.last(it)) != null && (reference = (Reference) entry.getValue()) != null) {
            obj = reference.get();
        }
        return Intrinsics.areEqual(obj, container);
    }

    public static void LJFF(String bdxTag, LaunchMode launchMode, IContainer iContainer) {
        String bDXTag;
        Context systemContext;
        Intrinsics.checkNotNullParameter(bdxTag, "bdxTag");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        if (C1487010ogq.LIZ[launchMode.ordinal()] == 1) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : LIZLLL().entrySet()) {
                IContainer iContainer2 = (IContainer) ((Reference) entry.getValue()).get();
                Context systemContext2 = null;
                if (iContainer2 != null) {
                    bDXTag = iContainer2.getBDXTag();
                } else {
                    bDXTag = null;
                }
                if (Intrinsics.areEqual(bDXTag, bdxTag)) {
                    if (IConditionCallKt.enableRemoveSamePageFix()) {
                        IContainer iContainer3 = (IContainer) ((Reference) entry.getValue()).get();
                        if (iContainer3 != null) {
                            systemContext = iContainer3.getSystemContext();
                        } else {
                            systemContext = null;
                        }
                        if (iContainer != null) {
                            systemContext2 = iContainer.getSystemContext();
                        }
                        if (!Intrinsics.areEqual(systemContext, systemContext2)) {
                            arrayList.add(entry.getKey());
                        }
                    } else {
                        arrayList.add(entry.getKey());
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                LIZIZ((String) it.next());
            }
        }
    }
}
