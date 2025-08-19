package X;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04CS, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04CS<T> {
    public final Function1<? super Context, ? extends T> LIZ;
    public final HashMap<C04CR, T> LIZIZ;
    public final String LIZJ;
    public C04CR LIZLLL;
    public Function1<? super T, Unit> LJ;
    public C04CR LJFF;
    public WeakReference<FragmentActivity> LJI;

    public final T LIZJ() {
        C04CR c04cr = this.LIZLLL;
        if (c04cr == null) {
            return null;
        }
        return this.LIZIZ.get(c04cr);
    }

    public final Boolean LJ() {
        C04CR c04cr;
        C04CR c04cr2 = this.LIZLLL;
        if (c04cr2 != null && (c04cr = this.LJFF) != null) {
            return Boolean.valueOf(Intrinsics.areEqual(c04cr2, c04cr));
        }
        return null;
    }

    public final T LIZLLL(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return this.LIZIZ.get(C04CQ.LIZ(fragmentActivity));
    }

    public C04CS(Function1<? super Context, ? extends T> createMethod) {
        Intrinsics.checkNotNullParameter(createMethod, "createMethod");
        this.LIZ = createMethod;
        this.LIZIZ = new HashMap<>();
        this.LIZJ = "MultiSceneViewManager";
    }

    public final T LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CampaignLogger.INSTANCE.d(this.LIZJ, "createViewOnActivityCreated");
        return LIZ(activity);
    }

    public final void LJI(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.areEqual(this.LIZLLL, C04CQ.LIZ(activity))) {
            LJIIIIZZ(null);
            this.LJI = null;
        }
    }

    public final void LJII(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJIIIIZZ(C04CQ.LIZ(activity));
        this.LJI = new WeakReference<>(activity);
    }

    public final void LJFF(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C04CR c04crLIZ = C04CQ.LIZ(activity);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove view in destroy:");
        sb.append(c04crLIZ.LIZ);
        campaignLogger.d(str, StringBuilderCache.release(sb));
        this.LIZIZ.remove(c04crLIZ);
    }

    public final void LJIIIIZZ(C04CR c04cr) {
        String str;
        Function1<? super T, Unit> function1;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        String str2 = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set currentActivity:");
        if (c04cr != null) {
            str = c04cr.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        campaignLogger.d(str2, StringBuilderCache.release(sb));
        if (c04cr != null && !c04cr.equals(this.LIZLLL) && (function1 = this.LJ) != null) {
            function1.invoke(this.LIZIZ.get(c04cr));
        }
        this.LIZLLL = c04cr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T LIZ(FragmentActivity fragmentActivity) {
        View view;
        CampaignLogger.INSTANCE.d(this.LIZJ, "createViewInner");
        T tInvoke = this.LIZ.invoke(fragmentActivity);
        if ((tInvoke instanceof View) && (view = (View) tInvoke) != null && Intrinsics.areEqual(C04CT.LIZ, Boolean.TRUE)) {
            Paint paint = new Paint();
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            view.setLayerType(2, paint);
        }
        this.LIZIZ.put(C04CQ.LIZ(fragmentActivity), tInvoke);
        return tInvoke;
    }
}
