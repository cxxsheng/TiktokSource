package com.bytedance.android.live.liveinteract.api.utils;

import com.bytedance.android.live.core.log.ALogger;
import io.reactivex.functions.Consumer;

/* loaded from: classes34.dex */
public class RxErrorConsumer implements Consumer<Throwable> {
    public static final Consumer<Throwable> INSTANCE = new RxErrorConsumer();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.reactivex.functions.Consumer
    public void accept(Throwable th) {
        if (th != null) {
            ALogger.stacktrace(6, "RxErrorConsumer", th.getStackTrace());
        }
    }
}
