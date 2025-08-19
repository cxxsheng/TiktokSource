package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.viewmodel;

import X.AbstractC1680730tjI;
import X.C1680990tji;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectCardClickEvent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes28.dex */
public final class DirectPlayCGCardViewModel extends ViewModel {
    public final Lazy a;
    public final Lazy b;
    public final C1680990tji<String, Pair<Integer, Integer>> c;
    public final C1680990tji<String, AbstractC1680730tjI> d;
    public final QLiveData<Pair<String, DirectCardClickEvent>> e;
    public final QLiveData<Pair<String, Boolean>> f;
    public final QLiveData<Pair<String, Boolean>> g;

    public DirectPlayCGCardViewModel() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS300S0000000_4.get$arr$(15));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS300S0000000_4.get$arr$(16));
        this.c = new C1680990tji<>();
        this.d = new C1680990tji<>();
        this.e = new QLiveData<>();
        this.f = new QLiveData<>();
        this.g = new QLiveData<>();
    }
}
