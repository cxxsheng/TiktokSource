package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.jato.view.InflateType;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.ab.InflateLeakRevertAB;
import com.ss.android.ugc.aweme.lancet.ViewInflateLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W77, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W77 extends LayoutInflater {
    public final C0W78 LIZ;

    @Override // android.view.LayoutInflater
    public final LayoutInflater cloneInContext(Context newContext) {
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        return new C0W77(this, newContext, this.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W77(Context context, C1054930dRw c1054930dRw) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = c1054930dRw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W77(LayoutInflater layoutInflater, Context context, C0W78 c0w78) {
        super(layoutInflater, context);
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = c0w78;
    }

    @Override // android.view.LayoutInflater
    public final View inflate(int i, ViewGroup viewGroup, boolean z) throws Throwable {
        View viewLIZ;
        boolean z2;
        View viewInflate;
        long jElapsedRealtime;
        Context context;
        Context context2;
        C0W78 c0w78 = this.LIZ;
        Context context3 = null;
        if (c0w78 != null) {
            viewLIZ = c0w78.LIZ();
        } else {
            viewLIZ = null;
        }
        if (viewLIZ != null) {
            return viewLIZ;
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            viewInflate = super.inflate(i, viewGroup, z);
        } else {
            ThreadLocal<LayoutInflater> threadLocal = ViewInflateLancet.layoutInflater;
            if (threadLocal.get() == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                threadLocal.set(this);
            }
            InflateType inflateType = InflateType.sys;
            ViewInflateLancet.onInflateStart(i, inflateType);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!InflateLeakRevertAB.LIZ()) {
                try {
                    viewInflate = super.inflate(i, viewGroup, z);
                    if (z2) {
                        threadLocal.set(null);
                    }
                    jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    if (viewInflate != null) {
                        context = viewInflate.getContext();
                    } else {
                        context = null;
                    }
                    ViewInflateLancet.onInfateEnd(viewInflate, i, inflateType, jElapsedRealtime, context);
                } catch (Throwable th) {
                    if (z2) {
                        ViewInflateLancet.layoutInflater.set(null);
                    }
                    ViewInflateLancet.onInfateEnd(null, i, InflateType.sys, SystemClock.elapsedRealtime() - jElapsedRealtime2, null);
                    throw th;
                }
            } else {
                try {
                    viewInflate = super.inflate(i, viewGroup, z);
                    if (z2) {
                        try {
                            threadLocal.set(null);
                        } catch (Throwable th2) {
                            th = th2;
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                            InflateType inflateType2 = InflateType.sys;
                            if (viewInflate != null) {
                                context3 = viewInflate.getContext();
                            }
                            ViewInflateLancet.onInfateEnd(viewInflate, i, inflateType2, jElapsedRealtime3, context3);
                            throw th;
                        }
                    }
                    jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    if (viewInflate != null) {
                        context2 = viewInflate.getContext();
                    } else {
                        context2 = null;
                    }
                    ViewInflateLancet.onInfateEnd(viewInflate, i, inflateType, jElapsedRealtime, context2);
                } catch (Throwable th3) {
                    th = th3;
                    viewInflate = null;
                }
            }
            if (viewInflate != null) {
                context3 = viewInflate.getContext();
            }
            ViewInflateLancet.report("sys", i, jElapsedRealtime, context3);
            ViewInflateLancet.postInflate(viewInflate, i);
        }
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
