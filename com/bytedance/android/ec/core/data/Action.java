package com.bytedance.android.ec.core.data;

/* loaded from: classes53.dex */
public class Action<T> {
    public final T content;
    public boolean hasBeenHandled;

    public static /* synthetic */ void getHasBeenHandled$annotations() {
    }

    public final boolean getHasBeenHandled() {
        return this.hasBeenHandled;
    }

    public final T peekContent() {
        return this.content;
    }

    public final T getContentIfNotHandled() {
        if (this.hasBeenHandled) {
            return null;
        }
        this.hasBeenHandled = true;
        return this.content;
    }

    public Action(T t2) {
        this.content = t2;
    }
}
