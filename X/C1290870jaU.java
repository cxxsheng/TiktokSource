package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nativebuffer.SuperBuffer;
import com.google.gson.internal.Primitives;

/* renamed from: X.0jaU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290870jaU {
    public static boolean LIZ(Byte b) {
        if (b.byteValue() >= 9 && b.byteValue() <= 16) {
            return true;
        }
        return false;
    }

    public static Object LIZIZ(SuperBuffer superBuffer, C1290910jaY c1290910jaY) {
        byte b = superBuffer.readByte();
        if ((b >= 0 && b <= 8) || LIZ(Byte.valueOf(b))) {
            return LIZJ(Byte.valueOf(b), superBuffer);
        }
        return C1290860jaT.LIZIZ(c1290910jaY.LIZIZ, b, superBuffer, c1290910jaY.LIZ);
    }

    public static Object LIZJ(Byte b, SuperBuffer superBuffer) {
        boolean z;
        if (b.byteValue() == 0) {
            return null;
        }
        if (b.byteValue() == 9) {
            return new Byte(superBuffer.readByte());
        }
        if (b.byteValue() == 10) {
            if (superBuffer.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new Boolean(z);
        }
        if (b.byteValue() == 11) {
            return new Character((char) superBuffer.readInt());
        }
        if (b.byteValue() == 12) {
            return new Short((short) superBuffer.readInt());
        }
        if (b.byteValue() == 13) {
            return new Integer(superBuffer.readInt());
        }
        if (b.byteValue() == 14) {
            return new Float(superBuffer.readFloat());
        }
        if (b.byteValue() == 15) {
            return new Long(superBuffer.readLong());
        }
        if (b.byteValue() == 16) {
            return new Double(superBuffer.readDouble());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("readPrimitive flag = ");
        sb.append(b);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static void LJ(SuperBuffer superBuffer, Object obj, Class<?> cls) {
        int i;
        if (cls.isPrimitive()) {
            i = 0;
        } else {
            i = 8;
        }
        Class clsUnwrap = Primitives.unwrap(cls);
        if (Byte.TYPE.equals(clsUnwrap)) {
            superBuffer.writeByte((byte) (i + 1));
            superBuffer.writeByte(((Byte) obj).byteValue());
            return;
        }
        if (Boolean.TYPE.equals(clsUnwrap)) {
            superBuffer.writeByte((byte) (i + 2));
            superBuffer.writeByte(Boolean.valueOf(((Boolean) obj).booleanValue()).booleanValue() ? (byte) 1 : (byte) 0);
            return;
        }
        if (Character.TYPE.equals(clsUnwrap)) {
            superBuffer.writeByte((byte) (i + 3));
            superBuffer.writeInt(((Integer) obj).intValue());
            return;
        }
        if (Short.TYPE.equals(clsUnwrap)) {
            superBuffer.writeByte((byte) (i + 4));
            superBuffer.writeInt(((Integer) obj).intValue());
            return;
        }
        if (Integer.TYPE.equals(clsUnwrap)) {
            superBuffer.writeByte((byte) (i + 5));
            superBuffer.writeInt(((Integer) obj).intValue());
            return;
        }
        if (Float.TYPE.equals(clsUnwrap)) {
            superBuffer.writeByte((byte) (i + 6));
            superBuffer.writeFloat(((Float) obj).floatValue());
        } else if (Long.TYPE.equals(clsUnwrap)) {
            superBuffer.writeByte((byte) (i + 7));
            superBuffer.writeLong(((Long) obj).longValue());
        } else {
            if (!Double.TYPE.equals(clsUnwrap)) {
                return;
            }
            superBuffer.writeByte((byte) (i + 8));
            superBuffer.writeDouble(((Double) obj).doubleValue());
        }
    }

    public static void LIZLLL(SuperBuffer superBuffer, Object obj, C1290900jaX c1290900jaX) {
        int i = 0;
        if (obj == null) {
            superBuffer.writeByte((byte) 0);
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls.isArray()) {
            C1290860jaT.LJIIIIZZ(c1290900jaX.LIZ, obj, superBuffer, c1290900jaX.LIZIZ);
            return;
        }
        if (!Primitives.isPrimitive(cls) && !Primitives.isWrapperType(cls)) {
            if (cls == String.class) {
                superBuffer.writeByte((byte) 17);
                superBuffer.writeString((String) obj);
                return;
            } else {
                C1290860jaT.LJIIIIZZ(c1290900jaX.LIZ, obj, superBuffer, c1290900jaX.LIZIZ);
                return;
            }
        }
        Class<?> clsUnwrap = Primitives.unwrap(cls);
        if (clsUnwrap != cls) {
            i = 8;
        }
        if (Byte.TYPE.equals(clsUnwrap)) {
            superBuffer.writeByte((byte) (i + 1));
            superBuffer.writeByte(((Byte) obj).byteValue());
            return;
        }
        if (Boolean.TYPE.equals(clsUnwrap)) {
            superBuffer.writeByte((byte) (i + 2));
            superBuffer.writeByte(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
            return;
        }
        if (Character.TYPE.equals(clsUnwrap)) {
            superBuffer.writeByte((byte) (i + 3));
            superBuffer.writeInt(((Integer) obj).intValue());
            return;
        }
        if (Short.TYPE.equals(clsUnwrap)) {
            superBuffer.writeByte((byte) (i + 4));
            superBuffer.writeInt(((Integer) obj).intValue());
            return;
        }
        if (Integer.TYPE.equals(clsUnwrap)) {
            superBuffer.writeByte((byte) (i + 5));
            superBuffer.writeInt(((Integer) obj).intValue());
            return;
        }
        if (Float.TYPE.equals(clsUnwrap)) {
            superBuffer.writeByte((byte) (i + 6));
            superBuffer.writeFloat(((Float) obj).floatValue());
        } else if (Long.TYPE.equals(clsUnwrap)) {
            superBuffer.writeByte((byte) (i + 7));
            superBuffer.writeLong(((Long) obj).longValue());
        } else {
            if (!Double.TYPE.equals(clsUnwrap)) {
                return;
            }
            superBuffer.writeByte((byte) (i + 8));
            superBuffer.writeDouble(((Double) obj).doubleValue());
        }
    }
}
