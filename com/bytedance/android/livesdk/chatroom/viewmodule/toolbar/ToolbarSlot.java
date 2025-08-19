package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS54S1000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarSlot implements Comparable<ToolbarSlot> {

    @SerializedName("priority")
    public int c;

    @SerializedName("expandable")
    public final boolean d;

    @SerializedName("id")
    public final String a = "";

    @SerializedName("items")
    public final List<List<String>> b = new ArrayList();

    @SerializedName("expand_item")
    public final String e = "";

    public final boolean LIZLLL() {
        return this.d;
    }

    public final List<List<String>> LJ() {
        return this.b;
    }

    public final int getPriority() {
        return this.c;
    }

    public final void LJFF(int i) {
        this.c = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(ToolbarSlot toolbarSlot) {
        ToolbarSlot other = toolbarSlot;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.c - other.c;
    }

    public final boolean LIZIZ(String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (LIZJ(new ALambdaS54S1000000_3(target, 4)) != null) {
            return true;
        }
        return false;
    }

    public final String LIZJ(Function1<? super String, Boolean> prediction) {
        Intrinsics.checkNotNullParameter(prediction, "prediction");
        Iterator<T> it = this.b.iterator();
        while (it.hasNext()) {
            for (String str : (List) it.next()) {
                if (prediction.invoke(str).booleanValue()) {
                    return str;
                }
            }
        }
        return null;
    }
}
