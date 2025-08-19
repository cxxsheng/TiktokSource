package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C667980Q1x {
    public final InterfaceC314510CEk LIZ;
    public final Context LIZIZ;
    public final ViewGroup LIZJ;
    public final String LIZLLL;
    public final Map<String, C0Q3E> LJ;

    public final void LIZIZ(String str) {
        View viewGQ;
        ViewGroup viewGroupLJIILLIIL;
        View viewGQ2;
        C0Q3E c0q3eRemove = this.LJ.remove(str);
        if (c0q3eRemove != null) {
            this.LIZ.Na(c0q3eRemove.LJII);
            c0q3eRemove.LIZIZ();
            InterfaceC668390Q3m interfaceC668390Q3m = c0q3eRemove.LJII;
            if (interfaceC668390Q3m != null && (viewGQ = interfaceC668390Q3m.GQ()) != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(viewGQ)) != null) {
                InterfaceC668390Q3m interfaceC668390Q3m2 = c0q3eRemove.LJII;
                if (interfaceC668390Q3m2 != null) {
                    viewGQ2 = interfaceC668390Q3m2.GQ();
                } else {
                    viewGQ2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, viewGQ2);
            }
        }
    }

    public final void LIZ(String source) {
        View viewGQ;
        ViewGroup viewGroupLJIILLIIL;
        View viewGQ2;
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy, mBizId: ");
        sb.append(this.LIZLLL);
        ALogger.i("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb));
        for (Map.Entry entry : ((LinkedHashMap) this.LJ).entrySet()) {
            InterfaceC668390Q3m interfaceC668390Q3m = ((C0Q3E) entry.getValue()).LJII;
            if (interfaceC668390Q3m != null && (viewGQ = interfaceC668390Q3m.GQ()) != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(viewGQ)) != null) {
                InterfaceC668390Q3m interfaceC668390Q3m2 = ((C0Q3E) entry.getValue()).LJII;
                if (interfaceC668390Q3m2 != null) {
                    viewGQ2 = interfaceC668390Q3m2.GQ();
                } else {
                    viewGQ2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, viewGQ2);
            }
            ((C0Q3E) entry.getValue()).LIZIZ();
        }
        ((LinkedHashMap) this.LJ).clear();
        C0Q37.LIZJ(this.LIZLLL, source);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C668030Q2c r15) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C667980Q1x.LIZJ(X.0Q2c):void");
    }

    public C667980Q1x(InterfaceC314510CEk service, Context mContext, ViewGroup mLinkRootView, String mBizId) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mLinkRootView, "mLinkRootView");
        Intrinsics.checkNotNullParameter(mBizId, "mBizId");
        this.LIZ = service;
        this.LIZIZ = mContext;
        this.LIZJ = mLinkRootView;
        this.LIZLLL = mBizId;
        this.LJ = new LinkedHashMap();
    }
}
