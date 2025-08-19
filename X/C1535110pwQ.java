package X;

import android.content.Context;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.lite.AnnieXLiteFragment;
import com.bytedance.android.anniex.lite.container.AnnieXLitePageContainer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0pwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1535110pwQ extends AbstractC1535700pxN {
    public final C1535100pwP LIZ;
    public final AnnieXLitePageContainer LIZIZ;
    public final C1535730pxQ LIZJ;
    public final Context LIZLLL;
    public AnnieXLiteFragment LJ;

    @Override // X.AbstractC1535700pxN
    public final IContainer LIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1535700pxN
    public final void LIZIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        AnnieXLiteFragment annieXLiteFragment = this.LJ;
        if (annieXLiteFragment != null) {
            annieXLiteFragment.loadSchema(schema, null);
        }
    }

    public C1535110pwQ(C1535100pwP builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder;
        this.LIZIZ = new AnnieXLitePageContainer(builder);
        this.LIZJ = builder.LJIIJ;
        this.LIZLLL = builder.LIZJ();
    }

    public final void LIZJ(final String str) {
        Context context = this.LIZLLL;
        if (context instanceof FragmentActivity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            final FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                AnnieXLiteFragment annieXLiteFragment = this.LJ;
                if (annieXLiteFragment != null) {
                    annieXLiteFragment.showNow(fragmentActivity.getSupportFragmentManager(), str);
                    return;
                }
                return;
            }
            TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new Runnable() { // from class: X.0pwR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AnnieXLiteFragment annieXLiteFragment2 = this.a.LJ;
                    if (annieXLiteFragment2 != null) {
                        annieXLiteFragment2.showNow(fragmentActivity.getSupportFragmentManager(), str);
                    }
                }
            });
        }
    }
}
