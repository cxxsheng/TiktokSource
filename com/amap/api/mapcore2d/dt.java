package com.amap.api.mapcore2d;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public class dt {
    public static Map<Class<? extends ds>, ds> d = new HashMap();
    public dw a;
    public SQLiteDatabase b;
    public ds c;

    private boolean a(Annotation annotation) {
        return annotation != null;
    }

    /* renamed from: com_amap_api_mapcore2d_dt_-797838904_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m188x42e4b740(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-797838904);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static synchronized ds a(Class<? extends ds> cls) {
        if (d.get(cls) == null) {
            d.put(cls, cls.newInstance());
        }
        return d.get(cls);
    }

    public static String a(Map<String, String> map) {
        if (map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : map.keySet()) {
            if (z) {
                sb.append(str);
                sb.append(" = '");
                sb.append(map.get(str));
                sb.append("'");
                z = false;
            } else {
                sb.append(" and ");
                sb.append(str);
                sb.append(" = '");
                sb.append(map.get(str));
                sb.append("'");
            }
        }
        return sb.toString();
    }

    private <T> void a(SQLiteDatabase sQLiteDatabase, T t2) {
        ContentValues contentValuesA;
        du duVarB = b(t2.getClass());
        String strA = a(duVarB);
        if (TextUtils.isEmpty(strA) || sQLiteDatabase == null || (contentValuesA = a(t2, duVarB)) == null) {
            return;
        }
        sQLiteDatabase.insert(strA, null, contentValuesA);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00a4 A[Catch: all -> 0x00aa, DONT_GENERATE, FINALLY_INSNS, TRY_LEAVE, TryCatch #7 {all -> 0x00aa, blocks: (B:49:0x00a0, B:51:0x00a4), top: B:87:0x00a0, outer: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c7 A[Catch: all -> 0x00cd, TRY_LEAVE, TryCatch #10 {all -> 0x00cd, blocks: (B:60:0x00c3, B:62:0x00c7), top: B:92:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[Catch: all -> 0x00db, DONT_GENERATE, FINALLY_INSNS, SYNTHETIC, TryCatch #9 {, blocks: (B:4:0x0003, B:6:0x0018, B:7:0x001e, B:9:0x0022, B:23:0x0053, B:22:0x004c, B:67:0x00d7, B:66:0x00d4, B:31:0x006a, B:59:0x00bc, B:54:0x00b2, B:53:0x00ab, B:48:0x0099, B:69:0x00d9, B:43:0x0089, B:28:0x0063, B:46:0x0094, B:56:0x00b5, B:17:0x003f, B:19:0x0043, B:49:0x00a0, B:51:0x00a4), top: B:91:0x0003, inners: #0, #3, #4, #5, #6, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> java.util.List<T> a(java.lang.String r15, java.lang.Class<T> r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.dt.a(java.lang.String, java.lang.Class, boolean):java.util.List");
    }

    private <T> T a(Cursor cursor, Class<T> cls, du duVar) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Field[] fieldArrA = a((Class<?>) cls, duVar.b());
        Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
        declaredConstructor.setAccessible(true);
        T tNewInstance = declaredConstructor.newInstance(new Object[0]);
        for (Field field : fieldArrA) {
            field.setAccessible(true);
            Annotation annotation = field.getAnnotation(dv.class);
            if (annotation != null) {
                dv dvVar = (dv) annotation;
                int iB = dvVar.b();
                int iM188x42e4b740 = m188x42e4b740(cursor, dvVar.a());
                switch (iB) {
                    case 1:
                        field.set(tNewInstance, Short.valueOf(cursor.getShort(iM188x42e4b740)));
                        break;
                    case 2:
                        field.set(tNewInstance, Integer.valueOf(cursor.getInt(iM188x42e4b740)));
                        break;
                    case 3:
                        field.set(tNewInstance, Float.valueOf(cursor.getFloat(iM188x42e4b740)));
                        break;
                    case 4:
                        field.set(tNewInstance, Double.valueOf(cursor.getDouble(iM188x42e4b740)));
                        break;
                    case 5:
                        field.set(tNewInstance, Long.valueOf(cursor.getLong(iM188x42e4b740)));
                        break;
                    case 6:
                        field.set(tNewInstance, cursor.getString(iM188x42e4b740));
                        break;
                    case 7:
                        field.set(tNewInstance, cursor.getBlob(iM188x42e4b740));
                        break;
                }
            }
        }
        return tNewInstance;
    }

    private void a(Object obj, Field field, ContentValues contentValues) throws IllegalAccessException, IllegalArgumentException {
        Annotation annotation = field.getAnnotation(dv.class);
        if (annotation == null) {
        }
        dv dvVar = (dv) annotation;
        try {
            switch (dvVar.b()) {
                case 1:
                    contentValues.put(dvVar.a(), Short.valueOf(field.getShort(obj)));
                    break;
                case 2:
                    contentValues.put(dvVar.a(), Integer.valueOf(field.getInt(obj)));
                    break;
                case 3:
                    contentValues.put(dvVar.a(), Float.valueOf(field.getFloat(obj)));
                    break;
                case 4:
                    contentValues.put(dvVar.a(), Double.valueOf(field.getDouble(obj)));
                    break;
                case 5:
                    contentValues.put(dvVar.a(), Long.valueOf(field.getLong(obj)));
                    break;
                case 6:
                    contentValues.put(dvVar.a(), (String) field.get(obj));
                    break;
                case 7:
                    contentValues.put(dvVar.a(), (byte[]) field.get(obj));
                    break;
            }
        } catch (IllegalAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private ContentValues a(Object obj, du duVar) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        ContentValues contentValues = new ContentValues();
        for (Field field : a(obj.getClass(), duVar.b())) {
            field.setAccessible(true);
            a(obj, field, contentValues);
        }
        return contentValues;
    }

    private SQLiteDatabase a(boolean z) {
        try {
            if (this.b == null) {
                this.b = this.a.getReadableDatabase();
            }
        } catch (Throwable th) {
            if (!z) {
                dl.a(th, "dbs", "grd");
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return this.b;
    }

    public <T> void a(T t2) {
        a((dt) t2, false);
    }

    private <T> du b(Class<T> cls) {
        Annotation annotation = cls.getAnnotation(du.class);
        if (!a(annotation)) {
            return null;
        }
        return (du) annotation;
    }

    private <T> String a(du duVar) {
        if (duVar == null) {
            return null;
        }
        return duVar.a();
    }

    private SQLiteDatabase b(boolean z) {
        try {
            SQLiteDatabase sQLiteDatabase = this.b;
            if (sQLiteDatabase == null || sQLiteDatabase.isReadOnly()) {
                SQLiteDatabase sQLiteDatabase2 = this.b;
                if (sQLiteDatabase2 != null) {
                    sQLiteDatabase2.close();
                }
                this.b = this.a.getWritableDatabase();
            }
        } catch (Throwable th) {
            dl.a(th, "dbs", "gwd");
        }
        return this.b;
    }

    public <T> List<T> b(String str, Class<T> cls) {
        return a(str, (Class) cls, false);
    }

    public <T> void a(String str, Object obj) {
        a(str, obj, false);
    }

    public dt(Context context, ds dsVar) {
        try {
            this.a = new dw(context.getApplicationContext(), dsVar.a(), null, dsVar.b(), dsVar);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        this.c = dsVar;
    }

    private Field[] a(Class<?> cls, boolean z) {
        if (cls == null) {
            return null;
        }
        if (z) {
            return cls.getSuperclass().getDeclaredFields();
        }
        return cls.getDeclaredFields();
    }

    public void a(Object obj, String str) {
        synchronized (this.c) {
            List listB = b(str, obj.getClass());
            if (listB != null && listB.size() != 0) {
                a(str, obj);
            } else {
                a((dt) obj);
            }
        }
    }

    public <T> void a(String str, Class<T> cls) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.c) {
            String strA = a(b(cls));
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            SQLiteDatabase sQLiteDatabaseB = b(false);
            this.b = sQLiteDatabaseB;
            if (sQLiteDatabaseB == null) {
                return;
            }
            try {
                sQLiteDatabaseB.delete(strA, str, null);
                sQLiteDatabase = this.b;
            } catch (Throwable th) {
                try {
                    dl.a(th, "dbs", "dld");
                    SQLiteDatabase sQLiteDatabase2 = this.b;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.close();
                    }
                } catch (Throwable th2) {
                    SQLiteDatabase sQLiteDatabase3 = this.b;
                    if (sQLiteDatabase3 != null) {
                        sQLiteDatabase3.close();
                        this.b = null;
                    }
                    throw th2;
                }
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
                this.b = null;
            }
        }
    }

    public <T> void a(T t2, boolean z) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.c) {
            SQLiteDatabase sQLiteDatabaseB = b(z);
            this.b = sQLiteDatabaseB;
            if (sQLiteDatabaseB == null) {
                return;
            }
            try {
                a(sQLiteDatabaseB, (SQLiteDatabase) t2);
                sQLiteDatabase = this.b;
            } catch (Throwable th) {
                try {
                    dl.a(th, "dbs", "itd");
                    SQLiteDatabase sQLiteDatabase2 = this.b;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.close();
                    }
                } catch (Throwable th2) {
                    SQLiteDatabase sQLiteDatabase3 = this.b;
                    if (sQLiteDatabase3 != null) {
                        sQLiteDatabase3.close();
                        this.b = null;
                    }
                    throw th2;
                }
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
                this.b = null;
            }
        }
    }

    public <T> void a(String str, Object obj, boolean z) {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        synchronized (this.c) {
            if (obj == null) {
                return;
            }
            du duVarB = b(obj.getClass());
            String strA = a(duVarB);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            ContentValues contentValuesA = a(obj, duVarB);
            if (contentValuesA == null) {
                return;
            }
            SQLiteDatabase sQLiteDatabaseB = b(z);
            this.b = sQLiteDatabaseB;
            if (sQLiteDatabaseB == null) {
                return;
            }
            try {
                sQLiteDatabaseB.update(strA, contentValuesA, str, null);
                sQLiteDatabase2 = this.b;
            } catch (Throwable th) {
                try {
                    if (!z) {
                        dl.a(th, "dbs", "udd");
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.close();
                    }
                } finally {
                    sQLiteDatabase = this.b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.close();
                        this.b = null;
                    }
                }
            }
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.close();
                this.b = null;
            }
        }
    }
}
