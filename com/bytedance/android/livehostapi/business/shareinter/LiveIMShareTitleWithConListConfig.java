package com.bytedance.android.livehostapi.business.shareinter;

import X.C20691315rA;
import X.InterfaceC1848730y6G;
import X.InterfaceC20691615rD;
import android.app.Activity;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveIMShareTitleWithConListConfig {
    public final Activity LIZ;
    public ViewGroup LIZIZ;
    public Fragment LIZJ;
    public ShareParams LJ;
    public C20691315rA LJI;
    public InterfaceC20691615rD LJII;
    public InterfaceC1848730y6G LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LIZLLL = true;
    public boolean LJFF = true;

    public static final class Builder {
        public final Activity LIZ;
        public ViewGroup LIZIZ;
        public Fragment LIZJ;
        public boolean LIZLLL;
        public ShareParams LJ;
        public final boolean LJFF;
        public final boolean LJI;
        public C20691315rA LJII;
        public boolean LJIIIIZZ;

        public final void setFragment(Fragment fragment) {
            this.LIZJ = fragment;
        }

        public Builder(Activity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZ = context;
            this.LIZLLL = true;
            this.LJFF = true;
            this.LJI = true;
        }
    }

    public LiveIMShareTitleWithConListConfig(Activity activity) {
        this.LIZ = activity;
    }
}
