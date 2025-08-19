package com.bytedance.android.live.service.preinflate;

import X.C0ZMZ;
import X.C1295704vQ;
import X.InterfaceC955770as0;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfilePreInflateUtil {
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(49));
    public static final List<String> LJFF = new ArrayList();

    public static boolean LIZ() {
        if (C0ZMZ.LIZ.getValue().intValue() > 0) {
            return true;
        }
        return false;
    }

    public static void LIZLLL(FragmentActivity activity, List preViewInfos) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(preViewInfos, "preViewInfos");
        InterfaceC955770as0 interfaceC955770as0LIZ = ViewPools.LIZ(activity);
        Iterator it = preViewInfos.iterator();
        while (it.hasNext()) {
            LIZIZ(interfaceC955770as0LIZ, (ProfilePreInflateViewInfo) it.next());
        }
    }

    public static void LIZIZ(InterfaceC955770as0 interfaceC955770as0, ProfilePreInflateViewInfo profilePreInflateViewInfo) {
        int count = profilePreInflateViewInfo.getCount() - interfaceC955770as0.getCacheCount(profilePreInflateViewInfo.getResId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fullWannaCache, tag = ");
        sb.append(profilePreInflateViewInfo.getTag());
        sb.append(", repeatCount = ");
        sb.append(count);
        ALogger.i("NewUserProfile_PreLayout", StringBuilderCache.release(sb));
        if (count > 0) {
            int i = 0;
            do {
                interfaceC955770as0.preInflateWithParentClass(profilePreInflateViewInfo.getResId(), profilePreInflateViewInfo.getContainerViewClass());
                i++;
            } while (i < count);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0as1] */
    public static View LIZJ(final ProfilePreInflateViewInfo viewInfo, Context context, LayoutInflater fallbackInflater, ViewGroup viewGroup, boolean z) throws Throwable {
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(viewInfo, "viewInfo");
        Intrinsics.checkNotNullParameter(fallbackInflater, "fallbackInflater");
        viewInfo.setUsed(true);
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        if (fragmentActivityLIZIZ == null) {
            zLIZ = false;
        } else {
            zLIZ = ViewPools.LIZ(fragmentActivityLIZIZ).LIZ(viewInfo.getResId());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check hasCachedView, tag = ");
        sb.append(viewInfo.getTag());
        sb.append(", layoutId = ");
        sb.append(viewInfo.getResId());
        sb.append(" has cache view: ");
        sb.append(zLIZ);
        ALogger.i("NewUserProfile_PreLayout", StringBuilderCache.release(sb));
        LJ++;
        if (zLIZ) {
            LIZLLL++;
        }
        FragmentActivity fragmentActivityLIZIZ2 = C1295704vQ.LIZIZ(context);
        if (fragmentActivityLIZIZ2 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inflate error, activity is null, tag = ");
            sb2.append(viewInfo.getTag());
            ALogger.e("NewUserProfile_PreLayout", StringBuilderCache.release(sb2));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(fallbackInflater, viewInfo.getResId(), viewGroup, z);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        ALogger.i("NewUserProfile_PreLayout", "get cache view from view pool");
        View viewInflate = ViewPools.LIZ(fragmentActivityLIZIZ2).inflate(viewInfo.getResId(), viewGroup, z);
        final InterfaceC955770as0 interfaceC955770as0LIZ = ViewPools.LIZ(fragmentActivityLIZIZ2);
        ArrayList arrayList = (ArrayList) LJFF;
        if (arrayList.contains(viewInfo.getTag())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("commit delay task fail, tag = ");
            sb3.append(viewInfo.getTag());
            sb3.append(" is in delay list");
            ALogger.i("NewUserProfile_PreLayout", StringBuilderCache.release(sb3));
            return viewInflate;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("commit delay task success, tag = ");
        sb4.append(viewInfo.getTag());
        ALogger.i("NewUserProfile_PreLayout", StringBuilderCache.release(sb4));
        arrayList.add(viewInfo.getTag());
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        interfaceC955770as0LIZ.LIZIZ(((Number) value).longValue(), new Runnable() { // from class: X.0as1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((ArrayList) ProfilePreInflateUtil.LJFF).remove(viewInfo.getTag());
                ProfilePreInflateUtil.LIZIZ(interfaceC955770as0LIZ, viewInfo);
            }
        });
        return viewInflate;
    }
}
