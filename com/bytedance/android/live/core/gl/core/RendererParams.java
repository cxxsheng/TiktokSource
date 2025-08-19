package com.bytedance.android.live.core.gl.core;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class RendererParams {
    public final Context LIZ;
    public final Managers LIZIZ;
    public int LIZJ;
    public final Pair<Integer, Integer> LIZLLL;
    public long LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public final Managers getManagers() {
        return this.LIZIZ;
    }

    public RendererParams(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(packageName);
        sb.append(":drawable/");
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(packageName);
        sb2.append(":raw/");
        StringBuilderCache.release(sb2);
        this.LIZIZ = new Managers(0);
        this.LIZLLL = new Pair<>(770, 771);
        this.LJ = System.currentTimeMillis();
        this.LJFF = true;
        this.LJI = true;
    }
}
