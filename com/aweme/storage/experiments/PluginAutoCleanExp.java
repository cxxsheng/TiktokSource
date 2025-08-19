package com.aweme.storage.experiments;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("plugin_auto_clean_exp")
/* loaded from: classes40.dex */
public final class PluginAutoCleanExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(10));

    @Group(isDefault = true)
    public static final PluginAutoCleanConfig LIZIZ = new PluginAutoCleanConfig();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(9));

    public static final PluginAutoCleanConfig LIZ() {
        return (PluginAutoCleanConfig) LIZJ.getValue();
    }

    public static final boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
