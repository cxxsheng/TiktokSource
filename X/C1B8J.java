package X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8J, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1B8J {
    public C0ME3 a;

    public void LJIILJJIL(C2FeedArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
    }

    public void LJIILL(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    public void LJIJ() {
    }

    public void LJIJJLI(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
    }

    public void LJIL() {
    }

    public void LJJ() {
    }

    public void LJJIFFI() {
    }

    public void LJJII() {
    }

    public void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void LJJIIJ(boolean z) {
    }

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void setUserVisibleHint(boolean z) {
    }

    public final C0ME3 LJIILIIL() {
        C0ME3 c0me3 = this.a;
        if (c0me3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_archContext");
            return null;
        }
        return c0me3;
    }
}
