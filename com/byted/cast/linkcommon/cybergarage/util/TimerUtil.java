package com.byted.cast.linkcommon.cybergarage.util;

/* loaded from: classes43.dex */
public final class TimerUtil {
    public static final void wait(int i) throws InterruptedException {
        try {
            Thread.sleep(i);
        } catch (Exception unused) {
        }
    }

    public static final void waitTime(int i) throws InterruptedException {
        try {
            Thread.sleep(i);
        } catch (Exception unused) {
        }
    }

    public static final void waitRandom(int i) throws InterruptedException {
        try {
            Thread.sleep((int) (Math.random() * i));
        } catch (Exception unused) {
        }
    }
}
