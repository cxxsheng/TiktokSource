package com.bytedance.android.gamecp.common.network.preload;

import X.C212717186e;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;

/* loaded from: classes39.dex */
public final class PreloadManager {
    public static final Lazy<PreloadManager> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(4));
    public final C212717186e<String, Object> LIZ = new C212717186e<>();
    public final ConcurrentHashMap<String, PreloadState> LIZIZ = new ConcurrentHashMap<>();
}
