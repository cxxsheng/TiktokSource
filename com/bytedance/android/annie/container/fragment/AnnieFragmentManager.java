package com.bytedance.android.annie.container.fragment;

import android.app.Activity;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.container.util.AnnieXContainerManager;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class AnnieFragmentManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS328S0000000_30.get$arr$(4));

    public static LinkedHashMap LIZJ() {
        return (LinkedHashMap) LIZ.getValue();
    }

    @JvmStatic
    public static final WeakReference<HybridFragment> LIZIZ(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        return (WeakReference) LIZJ().get(containerId);
    }

    @JvmStatic
    public static final void LIZLLL(String str, HybridFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (str != null && !StringsKt__StringsKt.isBlank(str) && !LIZJ().containsKey(str)) {
            if (!fragment.isFullScreen()) {
                Set setEntrySet = LIZJ().entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "mFragmentMap.entries");
                Iterator it = setEntrySet.iterator();
                while (it.hasNext()) {
                    HybridFragment hybridFragment = (HybridFragment) ((Reference) ((Map.Entry) it.next()).getValue()).get();
                    if (hybridFragment != null && Intrinsics.areEqual(hybridFragment.getActivity(), fragment.getActivity())) {
                        hybridFragment.realVisibleChange(false);
                    }
                }
            }
            LIZJ().put(str, new WeakReference(fragment));
        }
    }

    public static boolean LIZ(String str, int i, boolean z) {
        HybridFragment hybridFragment;
        if ((i & 2) != 0) {
            z = false;
        }
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        Reference reference = (Reference) LIZJ().get(str);
        if (reference != null && (hybridFragment = (HybridFragment) reference.get()) != null) {
            hybridFragment.closeWithFrom(z);
        } else if (!AnnieX.INSTANCE.closeContainerById(str)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LJ(Activity activity, String containerId, boolean z) {
        Map.Entry entry;
        Reference reference;
        IContainer iContainer;
        String viewType;
        IContainer iContainer2;
        HybridFragment hybridFragment;
        Map.Entry entry2;
        Reference reference2;
        HybridFragment hybridFragment2;
        if (containerId != null && !StringsKt__StringsKt.isBlank(containerId)) {
            Reference reference3 = (Reference) LIZJ().remove(containerId);
            if (reference3 != null && (hybridFragment = (HybridFragment) reference3.get()) != null && !hybridFragment.isFullScreen()) {
                Set it = LIZJ().entrySet();
                Intrinsics.checkNotNullExpressionValue(it, "it");
                if ((!it.isEmpty()) && (entry2 = (Map.Entry) CollectionsKt___CollectionsKt.last(it)) != null && (reference2 = (Reference) entry2.getValue()) != null && (hybridFragment2 = (HybridFragment) reference2.get()) != null && Intrinsics.areEqual(hybridFragment2.getActivity(), hybridFragment.getActivity())) {
                    hybridFragment2.realVisibleChange(true);
                    return;
                }
                return;
            }
            AnnieX.INSTANCE.getClass();
            Intrinsics.checkNotNullParameter(containerId, "containerId");
            Lazy lazy = AnnieXContainerManager.LIZ;
            Reference reference4 = (Reference) AnnieXContainerManager.LIZLLL().remove(containerId);
            if (reference4 != null && (iContainer2 = (IContainer) reference4.get()) != null && z) {
                iContainer2.release();
            }
            if (activity == null) {
                return;
            }
            Set setEntrySet = AnnieX.LJ().entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "AnnieX.getAllContainer().entries");
            ArrayList arrayList = new ArrayList();
            for (Object obj : setEntrySet) {
                IContainer iContainer3 = (IContainer) ((Reference) ((Map.Entry) obj).getValue()).get();
                if (iContainer3 != null) {
                    viewType = iContainer3.getViewType();
                } else {
                    viewType = null;
                }
                if (Intrinsics.areEqual(viewType, "page") || Intrinsics.areEqual(viewType, "popup")) {
                    arrayList.add(obj);
                }
            }
            if (!(!arrayList.isEmpty()) || (entry = (Map.Entry) CollectionsKt___CollectionsKt.last((List) arrayList)) == null || (reference = (Reference) entry.getValue()) == null || (iContainer = (IContainer) reference.get()) == null || !(iContainer.getWeakContext().get() instanceof Activity) || !Intrinsics.areEqual(activity, iContainer.getWeakContext().get())) {
                return;
            }
            iContainer.onVisibleChange(true, Boolean.FALSE);
        }
    }
}
