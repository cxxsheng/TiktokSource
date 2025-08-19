package X;

import X.AbstractC615220Nxt;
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

/* renamed from: X.0Nxx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC615260Nxx<E, U extends AbstractC615220Nxt<E>, V extends View> implements Disposable {
    public final List<AbstractC615340Ny5> a;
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
    public AbstractC615260Nxx(List<? extends AbstractC615340Ny5> actions, U uiConfig) {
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
        if (!Intrinsics.areEqual(this.b.LIZLLL, C615160Nxn.LJ)) {
            float[] fArrLIZIZ = this.b.LIZLLL.LIZIZ();
            ArrayList arrayList = new ArrayList(8);
            do {
                arrayList.add(Float.valueOf(DimensUtilKt.getDpFloat(Float.valueOf(fArrLIZIZ[i2]))));
                i2++;
            } while (i2 < 8);
            gradientDrawable.setCornerRadii(CollectionsKt___CollectionsKt.toFloatArray(arrayList));
        }
        C612510NtW.LIZLLL(v, gradientDrawable);
        if (!this.a.isEmpty()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(v, new ACListenerS7S0300000_6(this, context, (RunnableC615320Ny3) closeDelegate, 20));
        }
        return v;
    }
}
