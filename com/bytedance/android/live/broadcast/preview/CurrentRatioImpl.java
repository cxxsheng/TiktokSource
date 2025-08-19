package com.bytedance.android.live.broadcast.preview;

import com.bytedance.android.live.broadcast.api.utils.api.ICurrentRatioService;
import kotlin.Pair;

/* loaded from: classes12.dex */
public class CurrentRatioImpl implements ICurrentRatioService {
    public static volatile CurrentRatioImpl b;
    public Pair<Integer, Integer> a;

    public static CurrentRatioImpl LIZIZ() {
        if (b == null) {
            synchronized (CurrentRatioImpl.class) {
                if (b == null) {
                    b = new CurrentRatioImpl();
                }
            }
        }
        return b;
    }

    @Override // com.bytedance.android.live.broadcast.api.utils.api.ICurrentRatioService
    public final Pair<Integer, Integer> LLLFFI() {
        return this.a;
    }
}
