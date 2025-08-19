package X;

import android.os.Parcel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pson.PsonException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03Wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C898703Wk {
    public static Object LIZ(Parcel parcel) throws JSONException {
        int i = parcel.readInt();
        if (i > 65535) {
            int i2 = i >> 16;
            int i3 = i & 65535;
            if (i2 == 2) {
                return Integer.valueOf(i3);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("readParcel short type error ");
            sb.append(i2);
            throw new PsonException(StringBuilderCache.release(sb));
        }
        int i4 = 0;
        switch (i) {
            case 1:
                return parcel.readString();
            case 2:
                return Integer.valueOf(parcel.readInt());
            case 3:
                return Double.valueOf(parcel.readDouble());
            case 4:
                return Boolean.TRUE;
            case 5:
                return Boolean.FALSE;
            case 6:
                JSONObject jSONObject = new JSONObject();
                int i5 = parcel.readInt();
                while (i4 < i5) {
                    jSONObject.put(parcel.readString(), LIZ(parcel));
                    i4++;
                }
                return jSONObject;
            case 7:
                JSONArray jSONArray = new JSONArray();
                int i6 = parcel.readInt();
                while (i4 < i6) {
                    jSONArray.put(LIZ(parcel));
                    i4++;
                }
                return jSONArray;
            case 8:
                JSONArray jSONArray2 = new JSONArray();
                int i7 = parcel.readInt();
                while (i4 < i7) {
                    jSONArray2.put(parcel.readString());
                    i4++;
                }
                return jSONArray2;
            case 9:
                JSONArray jSONArray3 = new JSONArray();
                int i8 = parcel.readInt();
                while (i4 < i8) {
                    jSONArray3.put(parcel.readInt());
                    i4++;
                }
                return jSONArray3;
            case 10:
                JSONArray jSONArray4 = new JSONArray();
                int i9 = parcel.readInt();
                int i10 = parcel.readInt();
                String[] strArr = new String[i10];
                for (int i11 = 0; i11 < i10; i11++) {
                    strArr[i11] = parcel.readString();
                }
                for (int i12 = 0; i12 < i9; i12++) {
                    JSONObject jSONObject2 = new JSONObject();
                    int i13 = parcel.readInt();
                    for (int i14 = 0; i14 < i13; i14++) {
                        jSONObject2.put(strArr[parcel.readInt()], LIZ(parcel));
                    }
                    jSONArray4.put(jSONObject2);
                }
                return jSONArray4;
            case 11:
                JSONArray jSONArray5 = new JSONArray();
                int i15 = parcel.readInt();
                while (i4 < i15) {
                    jSONArray5.put(parcel.readDouble());
                    i4++;
                }
                return jSONArray5;
            case 12:
                return JSONObject.NULL;
            case 13:
                return Long.valueOf(parcel.readLong());
            default:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("readParcel type error ");
                sb2.append(i);
                throw new PsonException(StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void LIZIZ(Parcel parcel, Object obj) throws JSONException {
        int i;
        int i2;
        int i3;
        if (obj instanceof String) {
            parcel.writeInt(1);
            parcel.writeString((String) obj);
            return;
        }
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            if (iIntValue <= 65535 && iIntValue >= 0) {
                parcel.writeInt(iIntValue | 131072);
                return;
            } else {
                parcel.writeInt(2);
                parcel.writeInt(iIntValue);
                return;
            }
        }
        if (obj instanceof Double) {
            parcel.writeInt(3);
            parcel.writeDouble(((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Boolean) {
            if (Boolean.TRUE.equals(obj)) {
                i3 = 4;
            } else {
                i3 = 5;
            }
            parcel.writeInt(i3);
            return;
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            parcel.writeInt(6);
            parcel.writeInt(jSONObject.length());
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                parcel.writeString(next);
                LIZIZ(parcel, jSONObject.get(next));
            }
            return;
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            int i4 = 7;
            int i5 = 0;
            if (length > 1) {
                Object obj2 = jSONArray.get(0);
                if (obj2 instanceof String) {
                    i = 8;
                } else if (obj2 instanceof Integer) {
                    i = 9;
                } else if (obj2 instanceof Double) {
                    i = 11;
                }
                int i6 = 0;
                while (true) {
                    Object obj3 = jSONArray.get(i6);
                    if (obj3 instanceof String) {
                        i2 = 8;
                    } else if (obj3 instanceof Integer) {
                        i2 = 9;
                    } else if (!(obj3 instanceof Double)) {
                        break;
                    } else {
                        i2 = 11;
                    }
                    if (i2 != i) {
                        break;
                    }
                    i6++;
                    if (i6 >= length) {
                        if (i != 10 || length >= 10) {
                            i4 = i;
                        }
                    }
                }
            }
            parcel.writeInt(i4);
            int length2 = jSONArray.length();
            parcel.writeInt(length2);
            switch (i4) {
                case 8:
                    while (i5 < length2) {
                        parcel.writeString((String) jSONArray.get(i5));
                        i5++;
                    }
                    return;
                case 9:
                    while (i5 < length2) {
                        parcel.writeInt(((Integer) jSONArray.get(i5)).intValue());
                        i5++;
                    }
                    return;
                case 10:
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int length3 = jSONArray.length();
                    for (int i7 = 0; i7 < length3; i7++) {
                        Iterator<String> itKeys2 = ((JSONObject) jSONArray.get(i7)).keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            if (linkedHashMap.get(next2) == null) {
                                linkedHashMap.put(next2, Integer.valueOf(linkedHashMap.size()));
                            }
                        }
                    }
                    parcel.writeInt(linkedHashMap.size());
                    Iterator it = linkedHashMap.keySet().iterator();
                    while (it.hasNext()) {
                        parcel.writeString((String) it.next());
                    }
                    int length4 = jSONArray.length();
                    while (i5 < length4) {
                        JSONObject jSONObject2 = (JSONObject) jSONArray.get(i5);
                        parcel.writeInt(jSONObject2.length());
                        Iterator<String> itKeys3 = jSONObject2.keys();
                        while (itKeys3.hasNext()) {
                            String next3 = itKeys3.next();
                            parcel.writeInt(((Integer) linkedHashMap.get(next3)).intValue());
                            LIZIZ(parcel, jSONObject2.get(next3));
                        }
                        i5++;
                    }
                    return;
                case 11:
                    while (i5 < length2) {
                        parcel.writeDouble(((Double) jSONArray.get(i5)).doubleValue());
                        i5++;
                    }
                    return;
                default:
                    while (i5 < length2) {
                        LIZIZ(parcel, jSONArray.get(i5));
                        i5++;
                    }
                    return;
            }
        }
        if (obj != JSONObject.NULL && obj != null) {
            if (obj instanceof Long) {
                parcel.writeInt(13);
                parcel.writeLong(((Long) obj).longValue());
                return;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("writeParcel type error ");
                sb.append(obj.getClass());
                throw new PsonException(StringBuilderCache.release(sb));
            }
        }
        parcel.writeInt(12);
    }
}
