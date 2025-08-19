package com.bytedance.android.live.broadcast.category.viewmodel;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.CategoryScene;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class PreviewCategoryViewModel extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(306));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(BuildConfig.VERSION_CODE));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(120));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(431));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(118));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(123));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(124));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(432));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(429));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(122));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(433));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(430));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5595m = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(305));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(303));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(304));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(302));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(301));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(119));

    public final NextLiveData<HashMap<CategoryScene, List<CategoryNode>>> Yk1() {
        return (NextLiveData) this.e.getValue();
    }

    public final NextLiveData<List<CategoryNode>> Zk1() {
        return (NextLiveData) this.h.getValue();
    }

    public final NextLiveData<CategoryNode> al1() {
        return (NextLiveData) this.j.getValue();
    }

    public final NextLiveData<CategoryNode> bl1() {
        return (NextLiveData) this.f.getValue();
    }

    public final NextLiveData<Boolean> cl1() {
        return (NextLiveData) this.o.getValue();
    }
}
