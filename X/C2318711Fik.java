package X;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.davinciresource.jni.PairStringString;
import com.ss.ugc.android.davinciresource.jni.VecPairStringString;
import com.ss.ugc.android.davinciresource.jni.VecString;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Fik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318711Fik extends SQLiteOpenHelper {
    public final String a;
    public final List<String> b;

    public static int LIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1934955221);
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

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.android.davinciresource.jni.VecVecString LIZIZ() {
        /*
            r25 = this;
            com.ss.ugc.android.davinciresource.jni.VecVecString r2 = new com.ss.ugc.android.davinciresource.jni.VecVecString
            r2.<init>()
            r0 = r25
            java.util.List<java.lang.String> r1 = r0.b
            int r1 = r1.size()
            java.lang.String[] r5 = new java.lang.String[r1]
            java.util.List<java.lang.String> r1 = r0.b
            int r4 = r1.size()
            r15 = 0
            r3 = 0
        L17:
            if (r3 >= r4) goto L24
            java.util.List<java.lang.String> r1 = r0.b
            java.lang.Object r1 = r1.get(r3)
            r5[r3] = r1
            int r3 = r3 + 1
            goto L17
        L24:
            android.database.sqlite.SQLiteDatabase r3 = r0.getReadableDatabase()
            java.lang.String r4 = r0.a
            r6 = 0
            r7 = r6
            r8 = r6
            r9 = r6
            r10 = r6
            android.database.Cursor r11 = r3.query(r4, r5, r6, r7, r8, r9, r10)
        L33:
            boolean r1 = r11.moveToNext()
            if (r1 == 0) goto Ld9
            com.ss.ugc.android.davinciresource.jni.VecString r1 = new com.ss.ugc.android.davinciresource.jni.VecString
            r1.<init>()
            java.util.List<java.lang.String> r3 = r0.b
            java.util.Iterator r6 = r3.iterator()
        L44:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto Ld4
            java.lang.Object r5 = r6.next()
            java.lang.String r5 = (java.lang.String) r5
            r4 = 104503(0x19837, float:1.4644E-40)
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r11)
            if (r3 != 0) goto Lcf
            r3 = 1
            java.lang.Object[] r12 = new java.lang.Object[r3]
            r12[r15] = r5
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r11, r12)
            if (r3 != 0) goto Lcf
            com.bytedance.helios.statichook.api.HeliosApiHook r7 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r7.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r14 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r3 = "(Ljava/lang/String;)I"
            r14.<init>(r15, r3)
            r3 = 224860957(0xd671b1d, float:7.1215007E-31)
            r14.setHashTokenValue(r3)
            r14.psm = r15
            r8 = 104503(0x19837, float:1.4644E-40)
            java.lang.String r9 = "android/database/Cursor"
            java.lang.String r10 = "getColumnIndex"
            java.lang.String r13 = "int"
            com.bytedance.helios.statichook.api.Result r4 = r7.preInvoke(r8, r9, r10, r11, r12, r13, r14)
            boolean r3 = r4.isIntercept()
            if (r3 == 0) goto Lb3
            java.lang.String r9 = "android/database/Cursor"
            java.lang.String r10 = "getColumnIndex"
            java.lang.Object r13 = r4.getReturnValue()
            r7.postInvoke(r8, r9, r10, r11, r12, r13, r14, r15)
            java.lang.Object r3 = r4.getReturnValue()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
        La0:
            java.lang.String r4 = ""
            if (r3 <= 0) goto Laf
            java.lang.String r3 = r11.getString(r3)
            if (r3 == 0) goto Lab
            r4 = r3
        Lab:
            r1.add(r4)
            goto L44
        Laf:
            r1.add(r4)
            goto L44
        Lb3:
            int r3 = r11.getColumnIndex(r5)
            java.lang.String r18 = "android/database/Cursor"
            java.lang.String r19 = "getColumnIndex"
            java.lang.Integer r22 = java.lang.Integer.valueOf(r3)
            r24 = 1
            r16 = r7
            r17 = r8
            r20 = r11
            r21 = r12
            r23 = r14
            r16.postInvoke(r17, r18, r19, r20, r21, r22, r23, r24)
            goto La0
        Lcf:
            int r3 = r11.getColumnIndex(r5)
            goto La0
        Ld4:
            r2.add(r1)
            goto L33
        Ld9:
            r11.close()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2318711Fik.LIZIZ():com.ss.ugc.android.davinciresource.jni.VecVecString");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.android.davinciresource.jni.VecString LJI(java.lang.String r25) {
        /*
            r24 = this;
            r3 = r24
            java.util.List<java.lang.String> r0 = r3.b
            int r0 = r0.size()
            java.lang.String[] r6 = new java.lang.String[r0]
            java.util.List<java.lang.String> r0 = r3.b
            int r2 = r0.size()
            r14 = 0
            r1 = 0
        L12:
            if (r1 >= r2) goto L1f
            java.util.List<java.lang.String> r0 = r3.b
            java.lang.Object r0 = r0.get(r1)
            r6[r1] = r0
            int r1 = r1 + 1
            goto L12
        L1f:
            android.database.sqlite.SQLiteDatabase r4 = r3.getReadableDatabase()
            java.lang.String r5 = r3.a
            java.lang.String r7 = "id=?"
            r1 = 1
            java.lang.String[] r8 = new java.lang.String[r1]
            r8[r14] = r25
            r9 = 0
            r10 = r9
            r11 = r9
            android.database.Cursor r10 = r4.query(r5, r6, r7, r8, r9, r10, r11)
            com.ss.ugc.android.davinciresource.jni.VecString r0 = new com.ss.ugc.android.davinciresource.jni.VecString
            r0.<init>()
            boolean r2 = r10.moveToNext()
            if (r2 == 0) goto Ld2
            java.util.List<java.lang.String> r2 = r3.b
            java.util.Iterator r5 = r2.iterator()
        L44:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto Ld2
            java.lang.Object r4 = r5.next()
            java.lang.String r4 = (java.lang.String) r4
            r3 = 104503(0x19837, float:1.4644E-40)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r10)
            if (r2 != 0) goto Lcd
            java.lang.Object[] r11 = new java.lang.Object[r1]
            r11[r14] = r4
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r10, r11)
            if (r2 != 0) goto Lcd
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r2 = "(Ljava/lang/String;)I"
            r13.<init>(r14, r2)
            r2 = 1400896339(0x537ffb53, float:1.09943318E12)
            r13.setHashTokenValue(r2)
            r13.psm = r14
            r7 = 104503(0x19837, float:1.4644E-40)
            java.lang.String r8 = "android/database/Cursor"
            java.lang.String r9 = "getColumnIndex"
            java.lang.String r12 = "int"
            com.bytedance.helios.statichook.api.Result r3 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r2 = r3.isIntercept()
            if (r2 == 0) goto Lb2
            java.lang.String r8 = "android/database/Cursor"
            java.lang.String r9 = "getColumnIndex"
            java.lang.Object r12 = r3.getReturnValue()
            r6.postInvoke(r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.Object r2 = r3.getReturnValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
        L9f:
            java.lang.String r3 = ""
            if (r2 <= 0) goto Lae
            java.lang.String r2 = r10.getString(r2)
            if (r2 == 0) goto Laa
            r3 = r2
        Laa:
            r0.add(r3)
            goto L44
        Lae:
            r0.add(r3)
            goto L44
        Lb2:
            int r2 = r10.getColumnIndex(r4)
            java.lang.String r17 = "android/database/Cursor"
            java.lang.String r18 = "getColumnIndex"
            java.lang.Integer r21 = java.lang.Integer.valueOf(r2)
            r15 = r6
            r16 = r7
            r19 = r10
            r20 = r11
            r22 = r13
            r23 = r1
            r15.postInvoke(r16, r17, r18, r19, r20, r21, r22, r23)
            goto L9f
        Lcd:
            int r2 = r10.getColumnIndex(r4)
            goto L9f
        Ld2:
            r10.close()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2318711Fik.LJI(java.lang.String):com.ss.ugc.android.davinciresource.jni.VecString");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CREATE TABLE IF NOT EXISTS `");
        sb.append(this.a);
        sb.append("` (\n");
        sb.append("\t`");
        sb.append("id");
        sb.append("`\tTEXT NOT NULL PRIMARY KEY UNIQUE,\n");
        String strRelease2 = StringBuilderCache.release(sb);
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            String str = this.b.get(i);
            if (!StringsKt__StringsKt.isBlank(str)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease2);
                if (i == this.b.size() - 1) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("\t`");
                    sb3.append(str);
                    sb3.append("`\tTEXT\n");
                    strRelease = StringBuilderCache.release(sb3);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("\t`");
                    sb4.append(str);
                    sb4.append("`\tTEXT,\n");
                    strRelease = StringBuilderCache.release(sb4);
                }
                sb2.append(strRelease);
                strRelease2 = StringBuilderCache.release(sb2);
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease2);
        sb5.append(");");
        String strRelease3 = StringBuilderCache.release(sb5);
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL(strRelease3);
        }
    }

    public final void LJIIJ(VecString vecString, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", str);
        if (vecString != null) {
            int size = vecString.size();
            for (int i = 0; i < size; i++) {
                contentValues.put(this.b.get(i), vecString.get(i));
            }
        }
        getWritableDatabase().insert(this.a, null, contentValues);
    }

    public final void LJIIL(String str, VecPairStringString vecPairStringString) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", str);
        if (vecPairStringString != null) {
            int size = vecPairStringString.size();
            for (int i = 0; i < size; i++) {
                PairStringString pairStringString = vecPairStringString.get(i);
                Intrinsics.checkExpressionValueIsNotNull(pairStringString, "keyValues[i]");
                String first = pairStringString.getFirst();
                PairStringString pairStringString2 = vecPairStringString.get(i);
                Intrinsics.checkExpressionValueIsNotNull(pairStringString2, "keyValues[i]");
                contentValues.put(first, pairStringString2.getSecond());
            }
        }
        getWritableDatabase().insert(this.a, null, contentValues);
    }

    public final void LJIILIIL(VecString vecString, String str) {
        if (LJI(str).isEmpty()) {
            LJIIJ(vecString, str);
            return;
        }
        ContentValues contentValues = new ContentValues();
        if (vecString != null) {
            int size = vecString.size();
            for (int i = 0; i < size; i++) {
                contentValues.put(this.b.get(i), vecString.get(i));
            }
        }
        getWritableDatabase().update(this.a, contentValues, "id=?", new String[]{str});
    }

    public final VecString LIZJ(PairStringString pairStringString, String str) {
        String first;
        SQLiteDatabase readableDatabase = getReadableDatabase();
        String str2 = this.a;
        String[] strArr = {str};
        StringBuilder sb = StringBuilderCache.get();
        String second = null;
        if (pairStringString != null) {
            first = pairStringString.getFirst();
        } else {
            first = null;
        }
        sb.append(first);
        sb.append("=?");
        String strRelease = StringBuilderCache.release(sb);
        String[] strArr2 = new String[1];
        if (pairStringString != null) {
            second = pairStringString.getSecond();
        }
        strArr2[0] = second;
        Cursor cursorQuery = readableDatabase.query(str2, strArr, strRelease, strArr2, null, null, null);
        VecString vecString = new VecString();
        while (cursorQuery.moveToNext()) {
            if (LIZ(cursorQuery, str) >= 0) {
                String string = cursorQuery.getString(LIZ(cursorQuery, str));
                if (string == null) {
                    string = "";
                }
                vecString.add(string);
            }
        }
        cursorQuery.close();
        return vecString;
    }

    public final void LJIILJJIL(String str, VecPairStringString vecPairStringString) {
        if (vecPairStringString == null) {
            return;
        }
        if (LJI(str).isEmpty()) {
            LJIIL(str, vecPairStringString);
            return;
        }
        ContentValues contentValues = new ContentValues();
        int size = vecPairStringString.size();
        for (int i = 0; i < size; i++) {
            PairStringString pairStringString = vecPairStringString.get(i);
            Intrinsics.checkExpressionValueIsNotNull(pairStringString, "keyValues[i]");
            String first = pairStringString.getFirst();
            PairStringString pairStringString2 = vecPairStringString.get(i);
            Intrinsics.checkExpressionValueIsNotNull(pairStringString2, "keyValues[i]");
            contentValues.put(first, pairStringString2.getSecond());
        }
        getWritableDatabase().update(this.a, contentValues, "id=?", new String[]{str});
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJFF(java.lang.String r25, java.lang.String r26) {
        /*
            r24 = this;
            r0 = r24
            android.database.sqlite.SQLiteDatabase r2 = r0.getReadableDatabase()
            java.lang.String r3 = r0.a
            r0 = 1
            java.lang.String[] r4 = new java.lang.String[r0]
            r14 = 0
            r1 = r26
            r4[r14] = r1
            java.lang.String r5 = "id=?"
            java.lang.String[] r6 = new java.lang.String[r0]
            r6[r14] = r25
            r7 = 0
            r8 = r7
            r9 = r7
            android.database.Cursor r10 = r2.query(r3, r4, r5, r6, r7, r8, r9)
            java.lang.String r5 = ""
            r4 = r5
        L20:
            boolean r2 = r10.moveToNext()
            if (r2 == 0) goto Laa
            r3 = 104503(0x19837, float:1.4644E-40)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r10)
            if (r2 != 0) goto La5
            java.lang.Object[] r11 = new java.lang.Object[r0]
            r11[r14] = r1
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r10, r11)
            if (r2 != 0) goto La5
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r2 = "(Ljava/lang/String;)I"
            r13.<init>(r14, r2)
            r2 = -1203040592(0xffffffffb84b0eb0, float:-4.841265E-5)
            r13.setHashTokenValue(r2)
            r13.psm = r14
            r7 = 104503(0x19837, float:1.4644E-40)
            java.lang.String r8 = "android/database/Cursor"
            java.lang.String r9 = "getColumnIndex"
            java.lang.String r12 = "int"
            com.bytedance.helios.statichook.api.Result r3 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r2 = r3.isIntercept()
            if (r2 == 0) goto L8a
            java.lang.String r8 = "android/database/Cursor"
            java.lang.String r9 = "getColumnIndex"
            java.lang.Object r12 = r3.getReturnValue()
            r6.postInvoke(r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.Object r2 = r3.getReturnValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
        L75:
            if (r2 < 0) goto L7e
            java.lang.String r4 = r10.getString(r2)
            if (r4 != 0) goto L7e
            r4 = r5
        L7e:
            boolean r2 = kotlin.text.StringsKt.isBlank(r4)
            r2 = r2 ^ 1
            if (r2 == 0) goto L20
            r10.close()
            return r4
        L8a:
            int r2 = r10.getColumnIndex(r1)
            java.lang.String r17 = "android/database/Cursor"
            java.lang.String r18 = "getColumnIndex"
            java.lang.Integer r21 = java.lang.Integer.valueOf(r2)
            r15 = r6
            r16 = r7
            r19 = r10
            r20 = r11
            r22 = r13
            r23 = r0
            r15.postInvoke(r16, r17, r18, r19, r20, r21, r22, r23)
            goto L75
        La5:
            int r2 = r10.getColumnIndex(r1)
            goto L75
        Laa:
            r10.close()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2318711Fik.LJFF(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.android.davinciresource.jni.VecVecString LIZLLL(com.ss.ugc.android.davinciresource.jni.PairStringString r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2318711Fik.LIZLLL(com.ss.ugc.android.davinciresource.jni.PairStringString, boolean):com.ss.ugc.android.davinciresource.jni.VecVecString");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.android.davinciresource.jni.VecVecString LJ(com.ss.ugc.android.davinciresource.jni.VecPairStringString r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2318711Fik.LJ(com.ss.ugc.android.davinciresource.jni.VecPairStringString, boolean):com.ss.ugc.android.davinciresource.jni.VecVecString");
    }

    public C2318711Fik(Context context, String str, String str2, List list) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        this.a = str2;
        this.b = list;
    }
}
