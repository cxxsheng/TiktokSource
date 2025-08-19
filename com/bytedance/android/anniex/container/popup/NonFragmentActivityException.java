package com.bytedance.android.anniex.container.popup;

/* loaded from: classes26.dex */
public final class NonFragmentActivityException extends Exception {
    public NonFragmentActivityException() {
        super("context must be FragmentActivity or it's child class");
    }
}
