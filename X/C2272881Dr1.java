package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272881Dr1 extends AbstractRunnableC2272891Dr2<View> {
    public CallbackRunnable _d_p;
    public final int h;
    public final int i;
    public WeakReference<Context> j;
    public final WeakReference<FrameLayout> k;
    public final View[] l;

    /* renamed from: m, reason: collision with root package name */
    public final int[] f4751m;

    @Override // X.AbstractRunnableC2272891Dr2
    public final void LJI() {
        this.j = new WeakReference<>(null);
    }

    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [R, X.04MQ] */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.View] */
    @Override // X.AbstractRunnableC2272891Dr2
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public final View LJFF() throws Throwable {
        LayoutInflater layoutInflaterFrom;
        ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = 0;
        view = null;
        View view = null;
        try {
            Context context = this.j.get();
            if (context != null && (layoutInflaterFrom = LayoutInflater.from(context)) != null) {
                Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, this.i, this.k.get(), false);
                return Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.su.vie10", "oact", "java/lang/Exception", ProfileManager.VERSION);
            this.d = -1;
            LJI();
            this.b = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            this.c = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            view = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return view;
    }

    @Override // X.AbstractRunnableC2272891Dr2
    public final View LIZLLL() {
        View view;
        this.f.incrementAndGet();
        int i = this.h;
        int i2 = 0;
        View view2 = null;
        for (int i3 = 0; i3 < i; i3++) {
            if (view2 == null) {
                int[] iArr = this.f4751m;
                if (iArr[i3] == 1 && (view = this.l[i3]) != null) {
                    iArr[i3] = 2;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.View");
                    this.l[i3] = null;
                    view2 = view;
                }
            }
            i2 += this.f4751m[i3];
        }
        if (i2 > ((this.h * 2) / 3) * 2) {
            C21694619ob.LIZ(this);
        }
        if (view2 != null) {
            this.e.incrementAndGet();
            return view2;
        }
        return LJFF();
    }

    @Override // X.AbstractRunnableC2272891Dr2
    public final View LJ() {
        View view;
        this.f.incrementAndGet();
        int i = this.h;
        int i2 = 0;
        View view2 = null;
        for (int i3 = 0; i3 < i; i3++) {
            if (view2 == null) {
                int[] iArr = this.f4751m;
                if (iArr[i3] == 1 && (view = this.l[i3]) != null) {
                    iArr[i3] = 2;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.View");
                    this.l[i3] = null;
                    view2 = view;
                }
            }
            i2 += this.f4751m[i3];
        }
        if (i2 > ((this.h * 2) / 3) * 2) {
            C21694619ob.LIZ(this);
        }
        if (view2 != null) {
            this.e.incrementAndGet();
            return view2;
        }
        return LJFF();
    }

    @Override // X.AbstractRunnableC2272891Dr2, java.lang.Runnable
    public final void run() {
        int i;
        int i2 = this.d;
        if (i2 == -1) {
            return;
        }
        if (i2 == 1) {
            i = 2;
        } else {
            i = 3;
        }
        this.d = i;
        try {
            int i3 = this.h;
            for (int i4 = 0; i4 < i3; i4++) {
                if (this.f4751m[i4] != 1 && this.d != -1) {
                    this.l[i4] = LJFF();
                    this.f4751m[i4] = 1;
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.su.vie10", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.d = 4;
    }

    @Override // X.AbstractRunnableC2272891Dr2
    public final void LIZ(C04MQ lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        super.LIZ(lifecycle);
    }

    @Override // X.AbstractRunnableC2272891Dr2
    public final <T> boolean LIZIZ(Class<T> clazz) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this.h <= 0) {
            return false;
        }
        for (View view : this.l) {
            if (view != null) {
                try {
                    objCreateFailure = clazz.cast(view);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.su.vie10", "chva", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                return Result.m1873isSuccessimpl(objCreateFailure);
            }
        }
        return false;
    }

    public C2272881Dr1(int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = i;
        this.i = i2;
        this.l = new View[i];
        int[] iArr = new int[i];
        for (int i3 = 0; i3 < i; i3++) {
            iArr[i3] = 0;
        }
        this.f4751m = iArr;
        this.j = new WeakReference<>(context);
        this.k = new WeakReference<>(new FrameLayout(context));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("view:");
        sb.append(this.i);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        this.g = strRelease;
    }
}
