package com.bytedance.android.btm.impl.page.lifecycle.layer2;

import X.C1F0T;
import X.C1F0Y;
import X.C2303941F0b;
import X.C2303961F0d;
import X.InterfaceC2303931F0a;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.PageProp;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.api.util.BtmPageUtils;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.PageWoods;
import com.bytedance.android.btm.impl.page.lifecycle.PauseFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFilterReason;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import kotlin.jvm.internal.ALambdaS174S1200000_50;
import kotlin.jvm.internal.ALambdaS211S1100000_35;
import kotlin.jvm.internal.ALambdaS3S1320000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public final class FilterDispatcher {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterDispatcher_");
        sb.append("onCreated");
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("FilterDispatcher_");
        sb2.append("onResumed");
        LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("FilterDispatcher_");
        sb3.append("onPaused");
        LIZJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("FilterDispatcher_");
        sb4.append("onDestroyed");
        LIZLLL = StringBuilderCache.release(sb4);
    }

    public static void LIZJ(Object obj) {
        ALogger.INSTANCE.btmLayer2(LIZLLL, false, new ALambdaS137S1000000_50(obj.getClass().getName(), 34));
        if (obj instanceof Activity) {
            ActivityFilter.LJIIJ.LIZJ(obj);
            return;
        }
        if (obj instanceof Fragment) {
            FragmentFilter.LJIILJJIL.LJIIIZ((Fragment) obj);
        } else if (obj instanceof Dialog) {
            DialogFilter.LJIIJ.LIZJ(obj);
        } else {
            if (!(obj instanceof View)) {
                return;
            }
            C2303961F0d.LJIIIZ.LIZJ(obj);
        }
    }

    public static ResumeFilterReason LIZ(Object obj, ResumeFuncOrigin resumeFuncOrigin) {
        if (obj instanceof Activity) {
            return ActivityFilter.LJIIJ.LIZIZ((Activity) obj, resumeFuncOrigin);
        }
        if (obj instanceof Fragment) {
            return FragmentFilter.LJIILJJIL.LIZIZ((Fragment) obj, resumeFuncOrigin);
        }
        if (obj instanceof Dialog) {
            return DialogFilter.LJIIJ.LIZIZ((Dialog) obj, resumeFuncOrigin);
        }
        if (obj instanceof View) {
            return C2303961F0d.LJIIIZ.LIZIZ(obj, resumeFuncOrigin);
        }
        return ResumeFilterReason.Other;
    }

    public static void LIZLLL(Object obj, PauseFuncOrigin pauseFuncOrigin) {
        ALogger.INSTANCE.btmLayer2(LIZJ, false, new ALambdaS137S1000000_50(obj.getClass().getName(), 35));
        if (obj instanceof Activity) {
            ActivityFilter.LJIIJ.LIZLLL(obj, pauseFuncOrigin);
            return;
        }
        if (obj instanceof Fragment) {
            FragmentFilter.LJIILJJIL.LIZLLL(obj, pauseFuncOrigin);
        } else if (obj instanceof Dialog) {
            DialogFilter.LJIIJ.LIZLLL(obj, pauseFuncOrigin);
        } else {
            if (!(obj instanceof View)) {
                return;
            }
            C2303961F0d.LJIIIZ.LIZLLL(obj, pauseFuncOrigin);
        }
    }

    public static void LJFF(Object obj, ResumeFuncOrigin resumeFuncOrigin) {
        if (obj instanceof Activity) {
            ActivityFilter.LJIIJ.LJFF(obj, resumeFuncOrigin);
            return;
        }
        if (obj instanceof Fragment) {
            FragmentFilter.LJIILJJIL.LJFF(obj, resumeFuncOrigin);
        } else if (obj instanceof Dialog) {
            DialogFilter.LJIIJ.LJFF(obj, resumeFuncOrigin);
        } else {
            if (!(obj instanceof View)) {
                return;
            }
            C2303961F0d.LJIIIZ.LJFF(obj, resumeFuncOrigin);
        }
    }

    public static ResumeFilterReason LJ(Object obj, ResumeFuncOrigin resumeFuncOrigin) {
        ALogger.INSTANCE.btmLayer2(LIZIZ, false, new ALambdaS137S1000000_50(obj.getClass().getName(), 36));
        if (obj instanceof Activity) {
            return ActivityFilter.LJIIJ.LJ(obj, resumeFuncOrigin);
        }
        if (obj instanceof Fragment) {
            return FragmentFilter.LJIILJJIL.LJ(obj, resumeFuncOrigin);
        }
        if (obj instanceof Dialog) {
            return DialogFilter.LJIIJ.LJ(obj, resumeFuncOrigin);
        }
        if (obj instanceof View) {
            return C2303961F0d.LJIIIZ.LJ(obj, resumeFuncOrigin);
        }
        return ResumeFilterReason.Other;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, X.1F0T] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, X.1F0T] */
    /* JADX WARN: Type inference failed for: r1v20, types: [T, X.1F0T] */
    /* JADX WARN: Type inference failed for: r1v33, types: [T, X.1F0T] */
    public static void LIZIZ(Object obj, PageProp pageProp) {
        PageProp pageProp2;
        PageProp pageProp3 = pageProp;
        String name = obj.getClass().getName();
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btmLayer2(LIZ, false, new ALambdaS137S1000000_50(name, 33));
        C1F0T c1f0t = null;
        if (obj instanceof Activity) {
            ActivityFilter.LJIIJ.getClass();
            ActivityFilter.LJII((Activity) obj, null, pageProp3);
            return;
        }
        if (obj instanceof Fragment) {
            FragmentFilter.LJIILJJIL.getClass();
            FragmentFilter.LJIIIIZZ((Fragment) obj, null, pageProp3);
            return;
        }
        if (obj instanceof Dialog) {
            Dialog dialog = (Dialog) obj;
            DialogFilter.LJIIJ.getClass();
            String name2 = dialog.getClass().getName();
            String str = BtmPageRecorder.LIZ;
            PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(dialog);
            if (pageInfoStackLJIIIIZZ != null) {
                aLogger.btmLayer2(DialogFilter.LJII, false, new ALambdaS211S1100000_35(name2, pageInfoStackLJIIIIZZ, 2));
                return;
            }
            aLogger.btmLayer2(DialogFilter.LJII, false, new ALambdaS174S1200000_50(name2, (Bundle) null, pageProp3, 9));
            if (pageProp3 == null) {
                pageProp3 = BtmPageUtils.INSTANCE.getPageProp(dialog);
            }
            boolean z = BtmPageLifecycleCallbackV2.LIZ;
            if (pageProp3 == null) {
                Intrinsics.throwNpe();
            }
            BufferBtm bufferBtmLIZIZ = BtmPageLifecycleCallbackV2.LIZIZ(dialog, pageProp3, false, null, null);
            InterfaceC2303931F0a.LJIILLIIL.getClass();
            InterfaceC2303931F0a interfaceC2303931F0aLIZ = C2303941F0b.LIZ(dialog);
            interfaceC2303931F0aLIZ.LJFF(true, false);
            BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJIIL();
            Activity activityLIZ = C1F0Y.LIZ(dialog);
            if (activityLIZ != null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? LIZ2 = PageWoods.LIZ(activityLIZ);
                objectRef.element = LIZ2;
                if (LIZ2 == 0) {
                    ?? c1f0t2 = new C1F0T(activityLIZ);
                    c1f0t2.c.LJFF(false, false);
                    objectRef.element = c1f0t2;
                    PageWoods.LIZIZ(c1f0t2);
                }
                C1F0T c1f0t3 = (C1F0T) objectRef.element;
                c1f0t3.LJIIJ(interfaceC2303931F0aLIZ, c1f0t3.c);
                aLogger.btmLayer2(DialogFilter.LJIIIIZZ, false, new ALambdaS3S1320000_39(dialog.getClass().getName(), objectRef, interfaceC2303931F0aLIZ, dialog, true, false, 0));
                c1f0t = (C1F0T) objectRef.element;
            }
            BaseFilter.LIZ(dialog, c1f0t, bufferBtmLIZIZ);
            return;
        }
        if (!(obj instanceof View)) {
            return;
        }
        View view = (View) obj;
        C2303961F0d.LJIIIZ.getClass();
        String name3 = view.getClass().getName();
        aLogger.btmLayer2(C2303961F0d.LJII, false, new ALambdaS174S1200000_50(name3, (Bundle) null, pageProp3, 11));
        PageProp[] pagePropArr = {pageProp3, BtmPageUtils.INSTANCE.getPageProp(view)};
        int i = 0;
        while (true) {
            pageProp2 = pagePropArr[i];
            if (pageProp2 != null) {
                break;
            }
            i++;
            if (i >= 2) {
                pageProp2 = null;
                break;
            }
        }
        ALogger aLogger2 = ALogger.INSTANCE;
        aLogger2.btmLayer2(C2303961F0d.LJII, false, new ALambdaS211S1100000_35(name3, pageProp2, 4));
        boolean z2 = BtmPageLifecycleCallbackV2.LIZ;
        if (pageProp2 == null) {
            Intrinsics.throwNpe();
        }
        BufferBtm bufferBtmLIZIZ2 = BtmPageLifecycleCallbackV2.LIZIZ(view, pageProp2, false, null, null);
        InterfaceC2303931F0a.LJIILLIIL.getClass();
        InterfaceC2303931F0a interfaceC2303931F0aLIZ2 = C2303941F0b.LIZ(view);
        interfaceC2303931F0aLIZ2.LJFF(true, false);
        BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJIIL();
        Activity activityLIZIZ = C1F0Y.LIZIZ(view);
        if (activityLIZIZ != null) {
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            ?? LIZ3 = PageWoods.LIZ(activityLIZIZ);
            objectRef2.element = LIZ3;
            if (LIZ3 == 0) {
                ?? c1f0t4 = new C1F0T(activityLIZIZ);
                c1f0t4.c.LJFF(false, false);
                objectRef2.element = c1f0t4;
                PageWoods.LIZIZ(c1f0t4);
            }
            C1F0T c1f0t5 = (C1F0T) objectRef2.element;
            c1f0t5.LJIIJ(interfaceC2303931F0aLIZ2, c1f0t5.c);
            String name4 = view.getClass().getName();
            view = view;
            aLogger2.btmLayer2(C2303961F0d.LJIIIIZZ, false, new ALambdaS3S1320000_39(name4, objectRef2, interfaceC2303931F0aLIZ2, view, true, false, 2));
            c1f0t = (C1F0T) objectRef2.element;
        }
        BaseFilter.LIZ(view, c1f0t, bufferBtmLIZIZ2);
    }
}
