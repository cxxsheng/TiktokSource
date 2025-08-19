package com.bytedance.android.livehostapi.business.shareinter;

import X.InterfaceC1848750y6I;
import android.app.Activity;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveIMSharePostscriptConfig {
    public final Activity LIZ;
    public ViewGroup LIZIZ;
    public Fragment LIZJ;
    public ShareParams LIZLLL;
    public boolean LJIIIIZZ;
    public InterfaceC1848750y6I LJIIIZ;
    public boolean LJ = true;
    public boolean LJFF = true;
    public boolean LJI = true;
    public boolean LJII = true;
    public int LJIIJ = -1;

    public static final class Builder {
        public final Activity LIZ;
        public ViewGroup LIZIZ;
        public Fragment LIZJ;
        public final boolean LIZLLL;
        public final boolean LJ;
        public final boolean LJFF;
        public final int LJI;

        public final void setFragment(Fragment fragment) {
            this.LIZJ = fragment;
        }

        public Builder(Activity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZ = context;
            this.LIZLLL = true;
            this.LJ = true;
            this.LJFF = true;
            this.LJI = -1;
        }
    }

    public LiveIMSharePostscriptConfig(Activity activity) {
        this.LIZ = activity;
    }
}
