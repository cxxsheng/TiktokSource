package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class InteractGiftEmojiConfig {

    @SerializedName("support_scenes")
    public ArrayList<Integer> LIZ;

    @SerializedName("throttle")
    public long LIZIZ;

    public final ArrayList<Integer> getSupportScenes() {
        return this.LIZ;
    }

    public final long getThrottle() {
        return this.LIZIZ;
    }

    public InteractGiftEmojiConfig() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(8);
        arrayList.add(12);
        arrayList.add(5);
        arrayList.add(16);
        arrayList.add(9);
        this(arrayList, 200L);
    }

    public InteractGiftEmojiConfig(ArrayList<Integer> supportScenes, long j) {
        Intrinsics.checkNotNullParameter(supportScenes, "supportScenes");
        this.LIZ = supportScenes;
        this.LIZIZ = j;
    }
}
