package com.bytedance.android.horizon.adapter;

import X.C1663710tHq;
import X.C1663730tHs;
import X.InterfaceC1661330tE0;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.holder.image.ImageHolderAbility;
import com.bytedance.android.horizon.holder.video.VideoHolderAbility;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonProviderConfig {
    public VideoHolderAbility LIZIZ;
    public ImageHolderAbility LIZJ;
    public Function3<? super Integer, ? super ViewGroup, ? super Boolean, ? extends View> LJ;
    public final List<IHorizonProvider<?>> LIZ = new ArrayList();
    public final int LIZLLL = R.id.kp__res_0x7f0a48fb;
    public final List<InterfaceC1661330tE0> LJFF = new ArrayList();

    public final void LIZIZ() {
        int iLayoutId;
        int i;
        ImageHolderAbility imageHolderAbility = this.LIZJ;
        if (imageHolderAbility != null) {
            iLayoutId = imageHolderAbility.layoutId();
        } else {
            iLayoutId = R.layout.__res_0x7f0d15c6;
        }
        LIZJ(iLayoutId, new ALambdaS917S0100000_33(this, 7));
        VideoHolderAbility videoHolderAbility = this.LIZIZ;
        if (videoHolderAbility != null) {
            videoHolderAbility.layoutId();
            i = R.layout.__res_0x7f0d27fb;
        } else {
            i = R.layout.__res_0x7f0d15c7;
        }
        LIZJ(i, new ALambdaS917S0100000_33(this, 10));
    }

    public final void imageHolderAbility(ImageHolderAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZJ = ability;
    }

    public final void videoHolderAbility(VideoHolderAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZIZ = ability;
    }

    public final <VH extends HorizonPagerAdapter.Holder> void registerHolder(IHorizonProvider<VH> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        ((ArrayList) this.LIZ).add(provider);
    }

    public final void LIZ(Function3<? super Integer, ? super ViewGroup, ? super Boolean, ? extends View> inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.LJ = inflater;
        for (IHorizonProvider<?> iHorizonProvider : this.LIZ) {
            if (iHorizonProvider instanceof C1663710tHq) {
                ((C1663710tHq) iHorizonProvider).LIZIZ = inflater;
            }
        }
    }

    public final void LIZJ(int i, Function1<? super C1663730tHs, Unit> dsl) {
        Intrinsics.checkNotNullParameter(dsl, "dsl");
        C1663730tHs c1663730tHs = new C1663730tHs(i);
        dsl.invoke(c1663730tHs);
        C1663710tHq c1663710tHq = new C1663710tHq(c1663730tHs);
        c1663710tHq.LIZIZ = this.LJ;
        ((ArrayList) this.LIZ).add(c1663710tHq);
    }
}
