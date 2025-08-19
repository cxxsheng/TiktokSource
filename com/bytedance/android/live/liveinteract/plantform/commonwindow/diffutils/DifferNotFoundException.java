package com.bytedance.android.live.liveinteract.plantform.commonwindow.diffutils;

/* loaded from: classes8.dex */
public class DifferNotFoundException extends RuntimeException {
    public DifferNotFoundException(Class<?> cls) {
        super("Do you have registered the differ for {className}.class in the DiffTypeTool?".replace("{className}", cls.getSimpleName()));
    }
}
