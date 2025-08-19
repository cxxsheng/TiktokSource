package X;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.ClassLoaderUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Array;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vmr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759820vmr {
    public static final InterfaceC1759830vms<?>[] LIZ = {new InterfaceC1759830vms<Object>() { // from class: X.0vhs
        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
        }

        @Override // X.InterfaceC1759830vms
        public final Object createFromParcel(Parcel parcel) {
            return null;
        }
    }, new InterfaceC1759830vms<Byte>() { // from class: X.0vn9
        @Override // X.InterfaceC1759830vms
        public final Byte createFromParcel(Parcel parcel) {
            return Byte.valueOf(parcel.readByte());
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeByte(((Byte) obj).byteValue());
        }
    }, new InterfaceC1759830vms<Short>() { // from class: X.0vnB
        @Override // X.InterfaceC1759830vms
        public final Short createFromParcel(Parcel parcel) {
            return Short.valueOf((short) parcel.readInt());
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeInt(((Short) obj).intValue());
        }
    }, new InterfaceC1759830vms<Integer>() { // from class: X.0vhp
        @Override // X.InterfaceC1759830vms
        public final Integer createFromParcel(Parcel parcel) {
            return Integer.valueOf(parcel.readInt());
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeInt(((Integer) obj).intValue());
        }
    }, new InterfaceC1759830vms<Long>() { // from class: X.0vhq
        @Override // X.InterfaceC1759830vms
        public final Long createFromParcel(Parcel parcel) {
            return Long.valueOf(parcel.readLong());
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeLong(((Long) obj).longValue());
        }
    }, new InterfaceC1759830vms<Float>() { // from class: X.0vho
        @Override // X.InterfaceC1759830vms
        public final Float createFromParcel(Parcel parcel) {
            return Float.valueOf(parcel.readFloat());
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeFloat(((Float) obj).floatValue());
        }
    }, new InterfaceC1759830vms<Double>() { // from class: X.0vmq
        @Override // X.InterfaceC1759830vms
        public final Double createFromParcel(Parcel parcel) {
            return Double.valueOf(parcel.readDouble());
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeDouble(((Double) obj).doubleValue());
        }
    }, new InterfaceC1759830vms<Boolean>() { // from class: X.0vhr
        @Override // X.InterfaceC1759830vms
        public final Boolean createFromParcel(Parcel parcel) {
            boolean z = true;
            if (parcel.readInt() != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeInt(Boolean.TRUE.equals(obj) ? 1 : 0);
        }
    }, new InterfaceC1759830vms<Character>() { // from class: X.0vnA
        @Override // X.InterfaceC1759830vms
        public final Character createFromParcel(Parcel parcel) {
            return Character.valueOf((char) parcel.readInt());
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeInt(((Character) obj).charValue());
        }
    }, new InterfaceC1759830vms<byte[]>() { // from class: X.0vmu
        @Override // X.InterfaceC1759830vms
        public final byte[] createFromParcel(Parcel parcel) {
            return parcel.createByteArray();
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeByteArray((byte[]) obj);
        }
    }, new InterfaceC1759830vms<short[]>() { // from class: X.0vmy
        @Override // X.InterfaceC1759830vms
        public final short[] createFromParcel(Parcel parcel) {
            int i = parcel.readInt();
            if (i >= 0 && i <= (parcel.dataAvail() >> 2)) {
                short[] sArr = new short[i];
                for (int i2 = 0; i2 < i; i2++) {
                    sArr[i2] = (short) parcel.readInt();
                }
                return sArr;
            }
            return null;
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            short[] sArr = (short[]) obj;
            if (sArr != null) {
                parcel.writeInt(sArr.length);
                for (short s : sArr) {
                    parcel.writeInt(s);
                }
                return;
            }
            parcel.writeInt(-1);
        }
    }, new InterfaceC1759830vms<int[]>() { // from class: X.0vn2
        @Override // X.InterfaceC1759830vms
        public final int[] createFromParcel(Parcel parcel) {
            return parcel.createIntArray();
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeIntArray((int[]) obj);
        }
    }, new InterfaceC1759830vms<long[]>() { // from class: X.0vmx
        @Override // X.InterfaceC1759830vms
        public final long[] createFromParcel(Parcel parcel) {
            return parcel.createLongArray();
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeLongArray((long[]) obj);
        }
    }, new InterfaceC1759830vms<float[]>() { // from class: X.0vmw
        @Override // X.InterfaceC1759830vms
        public final float[] createFromParcel(Parcel parcel) {
            return parcel.createFloatArray();
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeFloatArray((float[]) obj);
        }
    }, new InterfaceC1759830vms<double[]>() { // from class: X.0vmv
        @Override // X.InterfaceC1759830vms
        public final double[] createFromParcel(Parcel parcel) {
            return parcel.createDoubleArray();
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeDoubleArray((double[]) obj);
        }
    }, new InterfaceC1759830vms<boolean[]>() { // from class: X.0vim
        @Override // X.InterfaceC1759830vms
        public final boolean[] createFromParcel(Parcel parcel) {
            return parcel.createBooleanArray();
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeBooleanArray((boolean[]) obj);
        }
    }, new InterfaceC1759830vms<char[]>() { // from class: X.0vn5
        @Override // X.InterfaceC1759830vms
        public final char[] createFromParcel(Parcel parcel) {
            return parcel.createCharArray();
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeCharArray((char[]) obj);
        }
    }, new InterfaceC1759830vms<String>() { // from class: X.0vhx
        @Override // X.InterfaceC1759830vms
        public final String createFromParcel(Parcel parcel) {
            return parcel.readString();
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeString((String) obj);
        }
    }, new InterfaceC1759830vms<String[]>() { // from class: X.0vht
        @Override // X.InterfaceC1759830vms
        public final String[] createFromParcel(Parcel parcel) {
            return parcel.createStringArray();
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeStringArray((String[]) obj);
        }
    }, new InterfaceC1759830vms<CharSequence>() { // from class: X.0vn7
        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.CharSequence, java.lang.Object] */
        @Override // X.InterfaceC1759830vms
        public final CharSequence createFromParcel(Parcel parcel) {
            return TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            TextUtils.writeToParcel((CharSequence) obj, parcel, 0);
        }
    }, new InterfaceC1759830vms<CharSequence[]>() { // from class: X.0vn8
        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC1759830vms
        public final CharSequence[] createFromParcel(Parcel parcel) {
            int i = parcel.readInt();
            if (i >= 0) {
                CharSequence[] charSequenceArr = new CharSequence[i];
                for (int i2 = 0; i2 < i; i2++) {
                    charSequenceArr[i2] = TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
                }
                return charSequenceArr;
            }
            return null;
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            CharSequence[] charSequenceArr = (CharSequence[]) obj;
            if (charSequenceArr != null) {
                parcel.writeInt(charSequenceArr.length);
                for (CharSequence charSequence : charSequenceArr) {
                    TextUtils.writeToParcel(charSequence, parcel, 0);
                }
                return;
            }
            parcel.writeInt(-1);
        }
    }, new InterfaceC1759830vms<Parcelable>() { // from class: X.0vn0
        @Override // X.InterfaceC1759830vms
        public final Parcelable createFromParcel(Parcel parcel) {
            return parcel.readParcelable(ClassLoaderUtil.getApplicationClassLoader());
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            Parcelable parcelable = (Parcelable) obj;
            if (i == 1) {
                parcelable.writeToParcel(parcel, i);
            } else {
                parcel.writeParcelable(parcelable, i);
            }
        }
    }, new InterfaceC1759830vms<Parcelable[]>() { // from class: X.0vnC
        /* JADX WARN: Type inference failed for: r2v3, types: [android.os.Parcelable[], java.lang.Object[]] */
        @Override // X.InterfaceC1759830vms
        public final Parcelable[] createFromParcel(Parcel parcel) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(parcel.readString());
                int i = parcel.readInt();
                if (i >= 0) {
                    ?? r2 = (Object[]) Array.newInstance((Class<?>) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, i);
                    for (int i2 = 0; i2 < i; i2++) {
                        r2[i2] = parcel.readParcelable(ClassLoaderUtil.getApplicationClassLoader());
                    }
                    return r2;
                }
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.ip.typ.typ5", "cfpar3", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return null;
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            parcel.writeString(parcelableArr.getClass().getComponentType().getName());
            parcel.writeParcelableArray(parcelableArr, i);
        }
    }, new InterfaceC1759830vms<List>() { // from class: X.0vn1
        @Override // X.InterfaceC1759830vms
        public final List createFromParcel(Parcel parcel) {
            return parcel.readArrayList(ClassLoaderUtil.getApplicationClassLoader());
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeList((List) obj);
        }
    }, new InterfaceC1759830vms<Map>() { // from class: X.0vn6
        @Override // X.InterfaceC1759830vms
        public final Map createFromParcel(Parcel parcel) {
            return parcel.readHashMap(ClassLoaderUtil.getApplicationClassLoader());
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            parcel.writeMap((Map) obj);
        }
    }, new InterfaceC1759830vms<JSONObject>() { // from class: X.0viw
        @Override // X.InterfaceC1759830vms
        public final JSONObject createFromParcel(Parcel parcel) {
            boolean z;
            String string = parcel.readString();
            if (string != null && string.trim().length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    return new JSONObject(string);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp.ip.typ.typ9", "cfpar3", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("IPC_JSONObjectType", "JSONType createFromParcel catch exception", e);
                    return null;
                }
            }
            return null;
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            parcel.writeString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }, new InterfaceC1759830vms<JSONArray>() { // from class: X.0viy
        @Override // X.InterfaceC1759830vms
        public final JSONArray createFromParcel(Parcel parcel) {
            boolean z;
            String string = parcel.readString();
            if (string != null && string.trim().length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    return new JSONArray(string);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp.ip.typ.typ7", "cfpar3", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("IPC_JSONArrayType", "JSONArrayType createFromParcel catch exception", e);
                    return null;
                }
            }
            return null;
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            String string;
            JSONArray jSONArray = (JSONArray) obj;
            if (jSONArray == null) {
                string = null;
            } else {
                string = jSONArray.toString();
            }
            parcel.writeString(string);
        }
    }, new InterfaceC1759830vms<C1759950vn4>() { // from class: X.0vn3
        @Override // X.InterfaceC1759830vms
        public final C1759950vn4 createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new C1759950vn4(string, null, z);
        }

        @Override // X.InterfaceC1759830vms
        public final void LIZ(Object obj, int i, Parcel parcel) {
            C1759950vn4 c1759950vn4 = (C1759950vn4) obj;
            c1759950vn4.getClass();
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.writeString(c1759950vn4.LIZ);
            parcel.writeByte(c1759950vn4.LIZJ ? (byte) 1 : (byte) 0);
        }
    }};
}
