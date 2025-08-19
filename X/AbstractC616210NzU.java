package X;

import X.AbstractC616290Nzc;
import Y.ACListenerS7S0300000_6;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NzU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC616210NzU<E, U extends AbstractC616290Nzc<E>, V extends View> implements Disposable {
    public final List<C0BGA> a;
    public final U b;

    public abstract V LIZ(Context context);

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC616210NzU(List<? extends C0BGA> actions, U uiConfig) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        this.a = actions;
        this.b = uiConfig;
    }

    public V LIZIZ(Context context, Runnable closeDelegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(closeDelegate, "closeDelegate");
        V v = (V) LIZ(context);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = this.b.LIZJ;
        int i2 = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{i, i});
        if (!Intrinsics.areEqual(this.b.LIZLLL, C616230NzW.LJ)) {
            C616230NzW c616230NzW = this.b.LIZLLL;
            float f = c616230NzW.LIZ;
            float f2 = c616230NzW.LIZIZ;
            float f3 = c616230NzW.LIZJ;
            float f4 = c616230NzW.LIZLLL;
            float[] fArr = {f, f, f2, f2, f3, f3, f4, f4};
            ArrayList arrayList = new ArrayList(8);
            do {
                arrayList.add(Float.valueOf(DimensUtilKt.getDpFloat(Float.valueOf(fArr[i2]))));
                i2++;
            } while (i2 < 8);
            gradientDrawable.setCornerRadii(CollectionsKt___CollectionsKt.toFloatArray(arrayList));
        }
        C363000E4x.LJ(v, gradientDrawable);
        if (!this.a.isEmpty()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(v, new ACListenerS7S0300000_6(this, context, (RunnableC616350Nzi) closeDelegate, 2));
        }
        return v;
    }
}
