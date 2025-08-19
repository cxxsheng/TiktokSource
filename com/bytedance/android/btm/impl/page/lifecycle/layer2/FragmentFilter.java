package com.bytedance.android.btm.impl.page.lifecycle.layer2;

import X.C1F0T;
import X.C2303941F0b;
import X.C438700H2b;
import X.InterfaceC2303931F0a;
import Y.AObserverS276S0100000_50;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.android.btm.api.PageProp;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.api.util.BtmPageUtils;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.HybridContainerFinder;
import com.bytedance.android.btm.impl.page.PageWoods;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFilterReason;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import kotlin.jvm.internal.ALambdaS165S1200000_39;
import kotlin.jvm.internal.ALambdaS174S1200000_50;
import kotlin.jvm.internal.ALambdaS211S1100000_35;
import kotlin.jvm.internal.ALambdaS215S1100000_39;
import kotlin.jvm.internal.ALambdaS3S1320000_39;
import kotlin.jvm.internal.ALambdaS45S2000000_29;
import kotlin.jvm.internal.ALambdaS46S1400000_50;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class FragmentFilter extends BaseFilter<Fragment> {
    public static final String LJIIIIZZ;
    public static final String LJIIIZ;
    public static final String LJIIJ;
    public static final String LJIIJJI;
    public static final String LJIIL;
    public static final String LJIILIIL;
    public static final FragmentFilter LJIILJJIL = new FragmentFilter();
    public static final String LJII = "FragmentFilter_";

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FragmentFilter_");
        sb.append("onCreated");
        LJIIIIZZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("FragmentFilter_");
        sb2.append("observeView");
        LJIIIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("FragmentFilter_");
        sb3.append("buildPageTree");
        LJIIJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("FragmentFilter_");
        sb4.append("onFragmentViewCreated");
        LJIIJJI = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("FragmentFilter_");
        sb5.append("isResumeFiltered");
        LJIIL = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("FragmentFilter_");
        sb6.append("onFragmentActivityCreated");
        LJIILIIL = StringBuilderCache.release(sb6);
    }

    public static void LJIIL(Fragment fragment) {
        String name = fragment.getClass().getName();
        ALogger aLogger = ALogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJII);
        sb.append("onFragmentViewDestroyed");
        aLogger.btmLayer2(StringBuilderCache.release(sb), false, new ALambdaS137S1000000_50(name, 39));
    }

    public static void LJIIJ(Fragment fragment) {
        boolean z;
        Dialog dialog;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (!(fragment instanceof DialogFragment)) {
            return;
        }
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(fragment);
        if (pageInfoStackLJIIIIZZ != null && pageInfoStackLJIIIIZZ.getPageProp() != null) {
            z = true;
        } else {
            z = false;
        }
        String str2 = HybridContainerFinder.LIZ;
        boolean zLIZIZ = HybridContainerFinder.LIZIZ(fragment);
        if ((z || zLIZIZ) && (dialog = ((DialogFragment) fragment).getDialog()) != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            String name = fragment.getClass().getName();
            BtmPageRecorder.LJIILIIL.put(new C438700H2b<>(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView), new C438700H2b<>(fragment));
            ALogger.INSTANCE.btmLayer2(LJIILIIL, false, new ALambdaS137S1000000_50(name, 38));
        }
    }

    public final void LJIIIZ(Fragment fragment) {
        LIZJ(fragment);
        C438700H2b c438700H2b = new C438700H2b(fragment);
        Iterator<Map.Entry<C438700H2b<View>, C438700H2b<DialogFragment>>> it = BtmPageRecorder.LJIILIIL.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<C438700H2b<View>, C438700H2b<DialogFragment>> next = it.next();
            if (Intrinsics.areEqual(next.getValue(), c438700H2b)) {
                BtmPageRecorder.LJIILIIL.remove(next.getKey());
                break;
            }
        }
        if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJJ() != 1) {
            for (Map.Entry<C438700H2b<View>, C438700H2b<Fragment>> entry : BtmPageRecorder.LJIIJJI.entrySet()) {
                if (Intrinsics.areEqual(entry.getValue(), c438700H2b)) {
                    BtmPageRecorder.LJIIJJI.remove(entry.getKey());
                    return;
                }
            }
        }
    }

    public static void LJIIJJI(Fragment fragment, View view) {
        ALogger.INSTANCE.btmLayer2(LJIIJJI, false, new ALambdaS45S2000000_29(fragment.getClass().getName(), view.getClass().getName(), 2));
        String str = BtmPageRecorder.LIZ;
        if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJJ() == 1) {
            Map<View, C438700H2b<Fragment>> syncWeakFragmentViewMap = BtmPageRecorder.LJIIL;
            Intrinsics.checkExpressionValueIsNotNull(syncWeakFragmentViewMap, "syncWeakFragmentViewMap");
            syncWeakFragmentViewMap.put(view, new C438700H2b<>(fragment));
            return;
        }
        BtmPageRecorder.LJIIJJI.put(new C438700H2b<>(view), new C438700H2b<>(fragment));
    }

    @Override // com.bytedance.android.btm.impl.page.lifecycle.layer2.BaseFilter
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public final ResumeFilterReason LIZIZ(Fragment fragment, ResumeFuncOrigin resumeFuncOrigin) {
        String name = fragment.getClass().getName();
        ALogger aLogger = ALogger.INSTANCE;
        String str = LJIIL;
        aLogger.btmLayer2(str, false, new ALambdaS215S1100000_39(name, resumeFuncOrigin, 9));
        ResumeFilterReason resumeFilterReasonLIZIZ = super.LIZIZ(fragment, resumeFuncOrigin);
        if (resumeFilterReasonLIZIZ != null) {
            aLogger.btmLayer2(str, false, new ALambdaS215S1100000_39(name, resumeFilterReasonLIZIZ, 10));
            return resumeFilterReasonLIZIZ;
        }
        String str2 = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(fragment);
        if (pageInfoStackLJIIIIZZ != null) {
            if (fragment.isAdded() && !fragment.isRemoving() && !fragment.isDetached()) {
                if (resumeFuncOrigin.isManual()) {
                    aLogger.btmLayer2(str, false, new ALambdaS165S1200000_39(fragment, name, resumeFuncOrigin, 5));
                    return null;
                }
                if (pageInfoStackLJIIIIZZ.getNativeState() != BtmPageLifecycle.State.RESUMED) {
                    aLogger.btmLayer2(str, false, new ALambdaS165S1200000_39(fragment, name, resumeFuncOrigin, 6));
                    return ResumeFilterReason.NativeStateError;
                }
                if (resumeFuncOrigin == ResumeFuncOrigin.UserVisibleHint) {
                    aLogger.btmLayer2(str, false, new ALambdaS165S1200000_39(fragment, name, resumeFuncOrigin, 7));
                    return null;
                }
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = fragment.getUserVisibleHint();
                for (Fragment parentFragment = fragment.getParentFragment(); parentFragment != null && booleanRef.element; parentFragment = parentFragment.getParentFragment()) {
                    booleanRef.element = parentFragment.getUserVisibleHint();
                }
                if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LIZLLL() != 1 ? !((pageInfoStackLJIIIIZZ.getUserVisibleHint() != null || !booleanRef.element) && !Intrinsics.areEqual(pageInfoStackLJIIIIZZ.getUserVisibleHint(), Boolean.TRUE)) : booleanRef.element) {
                    ALogger.INSTANCE.btmLayer2(LJIIL, false, new ALambdaS165S1200000_39(fragment, name, resumeFuncOrigin, 8));
                    return null;
                }
                ALogger.INSTANCE.btmLayer2(LJIIL, false, new ALambdaS46S1400000_50(booleanRef, pageInfoStackLJIIIIZZ, fragment, name, resumeFuncOrigin, 0));
                return ResumeFilterReason.Invisible;
            }
            aLogger.btmLayer2(str, false, new ALambdaS165S1200000_39(fragment, name, resumeFuncOrigin, 4));
            return ResumeFilterReason.FragmentNotAttach;
        }
        aLogger.btmLayer2(str, false, new ALambdaS105S1000000_7(name, 22));
        return ResumeFilterReason.InfoStackNull;
    }

    public static void LJIIIIZZ(Fragment fragment, Bundle bundle, PageProp pageProp) throws JSONException {
        Serializable serializable;
        boolean z;
        PageProp pageProp2;
        String name = fragment.getClass().getName();
        String str = BtmPageRecorder.LIZ;
        if (BtmPageRecorder.LJIIIIZZ(fragment) != null && bundle == null) {
            ALogger.INSTANCE.btmLayer2(LJIIIIZZ, false, new ALambdaS105S1000000_7(name, 25));
            return;
        }
        ALogger aLogger = ALogger.INSTANCE;
        String str2 = LJIIIIZZ;
        aLogger.btmLayer2(str2, false, new ALambdaS174S1200000_50(name, bundle, pageProp, 10));
        BufferBtm bufferBtmLIZIZ = null;
        if (bundle != null) {
            serializable = bundle.getSerializable("page_info_stack");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof PageInfoStack)) {
            serializable = null;
        }
        PageInfoStack pageInfoStack = (PageInfoStack) serializable;
        if (pageInfoStack != null && (pageProp2 = pageInfoStack.getPageProp()) != null) {
            pageProp = pageProp2;
        } else if (pageProp == null) {
            pageProp = BtmPageUtils.INSTANCE.getPageProp(fragment);
        }
        aLogger.btmLayer2(str2, false, new ALambdaS211S1100000_35(name, pageProp, 3));
        if (pageProp != null) {
            z = true;
        } else {
            z = false;
        }
        String str3 = HybridContainerFinder.LIZ;
        boolean zLIZIZ = HybridContainerFinder.LIZIZ(fragment);
        if (z) {
            boolean z2 = BtmPageLifecycleCallbackV2.LIZ;
            if (pageProp == null) {
                Intrinsics.throwNpe();
            }
            bufferBtmLIZIZ = BtmPageLifecycleCallbackV2.LIZIZ(fragment, pageProp, zLIZIZ, pageInfoStack, bundle);
        } else {
            aLogger.btmLayer2(str2, false, new ALambdaS105S1000000_7(name, 26));
        }
        if (zLIZIZ) {
            BtmPageRecorder.LJIIIZ(fragment);
        }
        if (!z && !zLIZIZ) {
            aLogger.btmLayer2(str2, false, new ALambdaS105S1000000_7(name, 27));
            return;
        }
        String name2 = fragment.getClass().getName();
        String str4 = LJIIIZ;
        aLogger.btmLayer2(str4, false, new ALambdaS137S1000000_50(name2, 37));
        if (fragment.getView() != null) {
            aLogger.btmLayer2(str4, false, new ALambdaS105S1000000_7(name2, 23));
            View view = fragment.getView();
            if (view == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(view, "obj.view!!");
            LJIIJJI(fragment, view);
        } else {
            aLogger.btmLayer2(str4, false, new ALambdaS105S1000000_7(name2, 24));
            fragment.getViewLifecycleOwnerLiveData().observeForever(new AObserverS276S0100000_50(fragment, 0));
        }
        try {
            BaseFilter.LIZ(fragment, LJI(fragment, z, zLIZIZ, bundle), bufferBtmLIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bt.im.pag.lif.layer2.FragmentFilter", "onCreated", "java/lang/Exception", ProfileManager.VERSION);
            IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1498, null, null, null, false, new ALambdaS522S0200000_50(pageProp, e, 3), 30, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, X.1F0T] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, X.1F0T] */
    public static C1F0T LJI(Fragment fragment, boolean z, boolean z2, Bundle bundle) {
        InterfaceC2303931F0a.LJIILLIIL.getClass();
        InterfaceC2303931F0a interfaceC2303931F0aLIZ = C2303941F0b.LIZ(fragment);
        interfaceC2303931F0aLIZ.LJFF(z, z2);
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJIIL() == 1 && bundle != null) {
            String string = bundle.getString("node_id");
            if (string != null) {
                interfaceC2303931F0aLIZ.LJI(string);
            }
            String string2 = bundle.getString("page_node");
            if (string2 != null) {
                interfaceC2303931F0aLIZ.parse(string2);
            }
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? LIZ = PageWoods.LIZ(activity);
            objectRef.element = LIZ;
            if (LIZ == 0) {
                ?? c1f0t = new C1F0T(activity);
                c1f0t.c.LJFF(false, false);
                objectRef.element = c1f0t;
                PageWoods.LIZIZ(c1f0t);
            }
            if (fragment.getParentFragment() == null) {
                C1F0T c1f0t2 = (C1F0T) objectRef.element;
                c1f0t2.LJIIJ(interfaceC2303931F0aLIZ, c1f0t2.c);
            } else {
                for (Fragment parentFragment = fragment.getParentFragment(); parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
                    if (!BtmPageUtils.INSTANCE.isPage(parentFragment)) {
                        String str = HybridContainerFinder.LIZ;
                        if (!HybridContainerFinder.LIZIZ(parentFragment)) {
                        }
                    }
                    for (InterfaceC2303931F0a interfaceC2303931F0a : ((C1F0T) objectRef.element).LJIILJJIL()) {
                        if (interfaceC2303931F0a.LIZ() == parentFragment) {
                            ((C1F0T) objectRef.element).LJIIJ(interfaceC2303931F0aLIZ, interfaceC2303931F0a);
                            if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJFF() == 1) {
                                break;
                            }
                        }
                    }
                }
                C1F0T c1f0t3 = (C1F0T) objectRef.element;
                c1f0t3.LJIIJ(interfaceC2303931F0aLIZ, c1f0t3.c);
            }
            ALogger.INSTANCE.btmLayer2(LJIIJ, false, new ALambdaS3S1320000_39(fragment.getClass().getName(), objectRef, fragment, interfaceC2303931F0aLIZ, z, z2, 1));
            return (C1F0T) objectRef.element;
        }
        return null;
    }
}
