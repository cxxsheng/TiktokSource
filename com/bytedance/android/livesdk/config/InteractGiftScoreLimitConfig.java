package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class InteractGiftScoreLimitConfig {

    @SerializedName("scenes")
    public ArrayList<Integer> LIZ;

    public final ArrayList<Integer> getScenes() {
        return this.LIZ;
    }

    public InteractGiftScoreLimitConfig() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(8);
        arrayList.add(12);
        arrayList.add(5);
        arrayList.add(16);
        arrayList.add(9);
        this(arrayList);
    }

    public InteractGiftScoreLimitConfig(ArrayList<Integer> scenes) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        this.LIZ = scenes;
    }
}
