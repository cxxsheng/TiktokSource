package com.bytedance.android.ec.window.base.dynamicview.provider;

import X.AbstractC616910O1m;
import X.AbstractC616920O1n;
import X.C0O1U;
import X.C0O1Z;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewGroup;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public abstract class DynamicViewFactory {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 74));

    public abstract Map<String, Function4<String, String, C0O1Z, AbstractC616910O1m, AbstractC616920O1n<?, ?>>> LIZ();

    public abstract UIViewGroup<? extends ViewGroup, ?, ?, ?> LIZIZ(String str, String str2, String str3, C0O1Z c0o1z, JsonObject jsonObject, List<? extends AbstractC616920O1n<? extends View, ? extends ViewGroup.LayoutParams>> list, AbstractC616910O1m abstractC616910O1m);

    public abstract C0O1U LIZJ(String str);

    public abstract boolean LIZLLL(String str);
}
