package com.bytedance.android.live.liveinteract.chatroom.chatroom.ui;

import X.C0BP2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS837S0100000_6;

/* loaded from: classes52.dex */
public final class LiveAvatarViewAnimManager {
    public final List<C0BP2> LIZ = new ArrayList();
    public final int LIZIZ = 1100;
    public final int LIZJ = 640;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public LiveAvatarViewAnimManager() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS837S0100000_6(this, 73));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS837S0100000_6(this, 74));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS837S0100000_6(this, 72));
    }
}
