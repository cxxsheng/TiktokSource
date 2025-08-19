package com.bytedance.android.ec.base.service;

/* loaded from: classes.dex */
public final class Defaults {
    public static final Double LIZ = Double.valueOf(0.0d);
    public static final Float LIZIZ = Float.valueOf(0.0f);

    public static <T> T defaultValue(Class<T> cls) {
        cls.getClass();
        if (cls == Boolean.TYPE) {
            return (T) Boolean.FALSE;
        }
        if (cls == Character.TYPE) {
            return (T) (char) 0;
        }
        if (cls == Byte.TYPE) {
            return (T) (byte) 0;
        }
        if (cls == Short.TYPE) {
            return (T) (short) 0;
        }
        if (cls == Integer.TYPE) {
            return (T) 0;
        }
        if (cls == Long.TYPE) {
            return (T) 0L;
        }
        if (cls == Float.TYPE) {
            return (T) LIZIZ;
        }
        if (cls == Double.TYPE) {
            return (T) LIZ;
        }
        return null;
    }
}
