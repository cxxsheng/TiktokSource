package com.alibaba.gaiax.utils;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class JsonExt {
    public static final JsonExt INSTANCE = new JsonExt();

    private final boolean isArrayType(String str) {
        if (str.length() > 0 && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "[", false, 2, (Object) null)) {
            return true;
        }
        return false;
    }

    public final int getArrayIndex(String arrayKey) {
        Intrinsics.checkNotNullParameter(arrayKey, "arrayKey");
        if (!isArrayType(arrayKey)) {
            return -1;
        }
        if (GXExtJsonKt.sArrayPattern == null) {
            GXExtJsonKt.sArrayPattern = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(?<=\\[)(.+?)(?=\\])");
        }
        return matchArrayIndex(arrayKey, -1);
    }

    public final String getArrayKey(String arrayKey) {
        boolean z;
        int iIndexOf$default;
        Intrinsics.checkNotNullParameter(arrayKey, "arrayKey");
        if (arrayKey.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) arrayKey, "[", 0, false, 6, (Object) null)) < 0) {
            return "";
        }
        String strSubstring = arrayKey.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String getNextKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.length() > 0) {
            Object[] array = StringsKt__StringsKt.split$default((CharSequence) key, new String[]{"."}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (array != null) {
                String[] strArr = (String[]) array;
                if (strArr.length > 1) {
                    return strArr[1];
                }
                return "";
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        return "";
    }

    public final String[] parserKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String[] strArr = new String[0];
        if (key.length() > 0) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) key, ".", 0, false, 6, (Object) null);
            if (iIndexOf$default == -1) {
                return new String[]{key};
            }
            int i = iIndexOf$default + 1;
            if (i < key.length()) {
                String strSubstring = key.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String strSubstring2 = key.substring(i);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                return new String[]{strSubstring, strSubstring2};
            }
            String strSubstring3 = key.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return new String[]{strSubstring3};
        }
        return strArr;
    }

    public final JSONArray getJSONArrayExt(Object source, String expression) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(expression, "expression");
        return getJSONArray2Ext(source, expression);
    }

    public final JSONObject getJSONObjectExt(Object source, String expression) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(expression, "expression");
        return getJSONObjectExt2(source, expression);
    }

    private final int matchArrayIndex(String str, int i) {
        Matcher matcher;
        try {
            Pattern pattern = GXExtJsonKt.sArrayPattern;
            if (pattern != null && (matcher = pattern.matcher(str)) != null && matcher.find()) {
                String strGroup = matcher.group();
                Intrinsics.checkNotNullExpressionValue(strGroup, "m.group()");
                return Integer.parseInt(strGroup);
            }
            return i;
        } catch (Exception unused) {
            return i;
        }
    }

    public final boolean getBooleanExt(Object source, String expression) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(expression, "expression");
        return StringsKt__StringsJVMKt.equals("true", getStringExt(source, expression), true);
    }

    public final double getDoubleExt(Object source, String expression) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(expression, "expression");
        String stringExt = getStringExt(source, expression);
        try {
            if (stringExt.length() <= 0) {
                return -1.0d;
            }
            return Double.parseDouble(stringExt);
        } catch (Exception unused) {
            return -1.0d;
        }
    }

    public final float getFloatExt(Object source, String expression) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(expression, "expression");
        String stringExt = getStringExt(source, expression);
        try {
            if (stringExt.length() <= 0) {
                return -1.0f;
            }
            return Float.parseFloat(stringExt);
        } catch (Exception unused) {
            return -1.0f;
        }
    }

    public final int getIntExt(Object source, String expression) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(expression, "expression");
        String stringExt = getStringExt(source, expression);
        try {
            if (stringExt.length() <= 0) {
                return -1;
            }
            return Integer.parseInt(stringExt);
        } catch (Exception unused) {
            return -1;
        }
    }

    public final long getLongExt(Object source, String expression) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(expression, "expression");
        String stringExt = getStringExt(source, expression);
        try {
            if (stringExt.length() <= 0) {
                return -1L;
            }
            return Long.parseLong(stringExt);
        } catch (Exception unused) {
            return -1L;
        }
    }

    public final String getStringExt(Object source, String expression) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(expression, "expression");
        String stringExtCanNull = getStringExtCanNull(source, expression);
        if (stringExtCanNull == null) {
            return "";
        }
        return stringExtCanNull;
    }

    public final String getStringExt(Object source, String... keyParams) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(keyParams, "keyParams");
        for (String str : keyParams) {
            if (!TextUtils.isEmpty(str)) {
                String stringExt = getStringExt(source, str);
                if (!TextUtils.isEmpty(stringExt)) {
                    return stringExt;
                }
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final org.json.JSONArray getJSONArray2Ext(java.lang.Object r7, java.lang.String r8) throws org.json.JSONException {
        /*
            r6 = this;
            if (r8 == 0) goto Lc0
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r8)     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> Lc8
            java.lang.String[] r3 = r6.parserKey(r0)     // Catch: java.lang.Exception -> Lc8
            int r0 = r3.length     // Catch: java.lang.Exception -> Lc8
            r5 = 0
            r2 = 1
            if (r0 != 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            r0 = r0 ^ 1
            if (r0 == 0) goto Lc8
            r4 = r3[r5]     // Catch: java.lang.Exception -> Lc8
            int r1 = r3.length     // Catch: java.lang.Exception -> Lc8
            r0 = 2
            if (r1 < r0) goto L30
            r3 = r3[r2]     // Catch: java.lang.Exception -> Lc8
        L22:
            int r2 = r6.getArrayIndex(r4)     // Catch: java.lang.Exception -> Lc8
            r1 = -1
            if (r3 == 0) goto L65
            int r0 = r3.length()     // Catch: java.lang.Exception -> Lc8
            if (r0 <= 0) goto L33
            goto L32
        L30:
            r3 = 0
            goto L22
        L32:
            r5 = 1
        L33:
            if (r5 == 0) goto L65
            if (r2 != r1) goto L54
            if (r7 == 0) goto L4c
            org.json.JSONObject r7 = (org.json.JSONObject) r7     // Catch: java.lang.Exception -> Lc8
            java.lang.Object r1 = r7.get(r4)     // Catch: java.lang.Exception -> Lc8
            boolean r0 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lc8
            if (r0 != 0) goto L47
            boolean r0 = r1 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto Lc8
        L47:
            org.json.JSONArray r0 = r6.getJSONArray2Ext(r1, r3)     // Catch: java.lang.Exception -> Lc8
            return r0
        L4c:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = "null cannot be cast to non-null type org.json.JSONObject"
            r1.<init>(r0)     // Catch: java.lang.Exception -> Lc8
            throw r1     // Catch: java.lang.Exception -> Lc8
        L54:
            java.lang.Object r1 = r6.getObjFromArray(r7, r4, r2)     // Catch: java.lang.Exception -> Lc8
            boolean r0 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lc8
            if (r0 != 0) goto L60
            boolean r0 = r1 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto Lc8
        L60:
            org.json.JSONArray r0 = r6.getJSONArray2Ext(r1, r3)     // Catch: java.lang.Exception -> Lc8
            return r0
        L65:
            if (r2 != r1) goto L80
            boolean r0 = r7 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto L80
            r0 = r7
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: java.lang.Exception -> Lc8
            boolean r0 = r0.has(r4)     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto Lc8
            org.json.JSONObject r7 = (org.json.JSONObject) r7     // Catch: java.lang.Exception -> Lc8
            org.json.JSONArray r1 = r7.optJSONArray(r4)     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = "source.optJSONArray(firstKey)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> Lc8
            return r1
        L80:
            java.lang.String r1 = r6.getArrayKey(r4)     // Catch: java.lang.Exception -> Lc8
            boolean r0 = r7 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto La7
            r0 = r7
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: java.lang.Exception -> Lc8
            boolean r0 = r0.has(r1)     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto Lc8
            org.json.JSONObject r7 = (org.json.JSONObject) r7     // Catch: java.lang.Exception -> Lc8
            org.json.JSONArray r1 = r7.optJSONArray(r1)     // Catch: java.lang.Exception -> Lc8
            int r0 = r1.length()     // Catch: java.lang.Exception -> Lc8
            if (r0 <= r2) goto Lc8
            org.json.JSONArray r1 = r1.optJSONArray(r2)     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = "jsonArray.optJSONArray(arrayIndex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> Lc8
            return r1
        La7:
            boolean r0 = r7 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto Lc8
            r0 = r7
            org.json.JSONArray r0 = (org.json.JSONArray) r0     // Catch: java.lang.Exception -> Lc8
            int r0 = r0.length()     // Catch: java.lang.Exception -> Lc8
            if (r0 <= r2) goto Lc8
            org.json.JSONArray r7 = (org.json.JSONArray) r7     // Catch: java.lang.Exception -> Lc8
            org.json.JSONArray r1 = r7.optJSONArray(r2)     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = "source.optJSONArray(arrayIndex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> Lc8
            return r1
        Lc0:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.CharSequence"
            r1.<init>(r0)     // Catch: java.lang.Exception -> Lc8
            throw r1     // Catch: java.lang.Exception -> Lc8
        Lc8:
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.gaiax.utils.JsonExt.getJSONArray2Ext(java.lang.Object, java.lang.String):org.json.JSONArray");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final org.json.JSONObject getJSONObjectExt2(java.lang.Object r7, java.lang.String r8) throws org.json.JSONException {
        /*
            r6 = this;
            if (r8 == 0) goto Lc0
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r8)     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> Lc8
            java.lang.String[] r3 = r6.parserKey(r0)     // Catch: java.lang.Exception -> Lc8
            int r0 = r3.length     // Catch: java.lang.Exception -> Lc8
            r5 = 0
            r2 = 1
            if (r0 != 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            r0 = r0 ^ 1
            if (r0 == 0) goto Lc8
            r4 = r3[r5]     // Catch: java.lang.Exception -> Lc8
            int r1 = r3.length     // Catch: java.lang.Exception -> Lc8
            r0 = 2
            if (r1 < r0) goto L30
            r3 = r3[r2]     // Catch: java.lang.Exception -> Lc8
        L22:
            int r2 = r6.getArrayIndex(r4)     // Catch: java.lang.Exception -> Lc8
            r1 = -1
            if (r3 == 0) goto L65
            int r0 = r3.length()     // Catch: java.lang.Exception -> Lc8
            if (r0 <= 0) goto L33
            goto L32
        L30:
            r3 = 0
            goto L22
        L32:
            r5 = 1
        L33:
            if (r5 == 0) goto L65
            if (r2 != r1) goto L54
            if (r7 == 0) goto L4c
            org.json.JSONObject r7 = (org.json.JSONObject) r7     // Catch: java.lang.Exception -> Lc8
            java.lang.Object r1 = r7.get(r4)     // Catch: java.lang.Exception -> Lc8
            boolean r0 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lc8
            if (r0 != 0) goto L47
            boolean r0 = r1 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto Lc8
        L47:
            org.json.JSONObject r0 = r6.getJSONObjectExt2(r1, r3)     // Catch: java.lang.Exception -> Lc8
            return r0
        L4c:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = "null cannot be cast to non-null type org.json.JSONObject"
            r1.<init>(r0)     // Catch: java.lang.Exception -> Lc8
            throw r1     // Catch: java.lang.Exception -> Lc8
        L54:
            java.lang.Object r1 = r6.getObjFromArray(r7, r4, r2)     // Catch: java.lang.Exception -> Lc8
            boolean r0 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lc8
            if (r0 != 0) goto L60
            boolean r0 = r1 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto Lc8
        L60:
            org.json.JSONObject r0 = r6.getJSONObjectExt2(r1, r3)     // Catch: java.lang.Exception -> Lc8
            return r0
        L65:
            if (r2 != r1) goto L80
            boolean r0 = r7 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto L80
            r0 = r7
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: java.lang.Exception -> Lc8
            boolean r0 = r0.has(r4)     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto Lc8
            org.json.JSONObject r7 = (org.json.JSONObject) r7     // Catch: java.lang.Exception -> Lc8
            org.json.JSONObject r1 = r7.optJSONObject(r4)     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = "source.optJSONObject(firstKey)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> Lc8
            return r1
        L80:
            java.lang.String r1 = r6.getArrayKey(r4)     // Catch: java.lang.Exception -> Lc8
            boolean r0 = r7 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto La7
            r0 = r7
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: java.lang.Exception -> Lc8
            boolean r0 = r0.has(r1)     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto Lc8
            org.json.JSONObject r7 = (org.json.JSONObject) r7     // Catch: java.lang.Exception -> Lc8
            org.json.JSONArray r1 = r7.optJSONArray(r1)     // Catch: java.lang.Exception -> Lc8
            int r0 = r1.length()     // Catch: java.lang.Exception -> Lc8
            if (r0 <= r2) goto Lc8
            org.json.JSONObject r1 = r1.optJSONObject(r2)     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = "jsonArray.optJSONObject(arrayIndex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> Lc8
            return r1
        La7:
            boolean r0 = r7 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto Lc8
            r0 = r7
            org.json.JSONArray r0 = (org.json.JSONArray) r0     // Catch: java.lang.Exception -> Lc8
            int r0 = r0.length()     // Catch: java.lang.Exception -> Lc8
            if (r0 <= r2) goto Lc8
            org.json.JSONArray r7 = (org.json.JSONArray) r7     // Catch: java.lang.Exception -> Lc8
            org.json.JSONObject r1 = r7.optJSONObject(r2)     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = "source.optJSONObject(arrayIndex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> Lc8
            return r1
        Lc0:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.CharSequence"
            r1.<init>(r0)     // Catch: java.lang.Exception -> Lc8
            throw r1     // Catch: java.lang.Exception -> Lc8
        Lc8:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.gaiax.utils.JsonExt.getJSONObjectExt2(java.lang.Object, java.lang.String):org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getAnyExt(java.lang.Object r8, java.lang.String r9) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "expression"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r6 = 0
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r9)     // Catch: java.lang.Exception -> Lb0
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> Lb0
            java.lang.String[] r3 = r7.parserKey(r0)     // Catch: java.lang.Exception -> Lb0
            int r0 = r3.length     // Catch: java.lang.Exception -> Lb0
            r5 = 0
            r2 = 1
            if (r0 != 0) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            r0 = r0 ^ 1
            if (r0 == 0) goto Lb0
            r4 = r3[r5]     // Catch: java.lang.Exception -> Lb0
            int r1 = r3.length     // Catch: java.lang.Exception -> Lb0
            r0 = 2
            if (r1 < r0) goto L39
            r3 = r3[r2]     // Catch: java.lang.Exception -> Lb0
        L2b:
            int r2 = r7.getArrayIndex(r4)     // Catch: java.lang.Exception -> Lb0
            r1 = -1
            if (r3 == 0) goto L64
            int r0 = r3.length()     // Catch: java.lang.Exception -> Lb0
            if (r0 <= 0) goto L3c
            goto L3b
        L39:
            r3 = r6
            goto L2b
        L3b:
            r5 = 1
        L3c:
            if (r5 == 0) goto L64
            if (r2 != r1) goto L53
            org.json.JSONObject r8 = (org.json.JSONObject) r8     // Catch: java.lang.Exception -> Lb0
            java.lang.Object r1 = r8.get(r4)     // Catch: java.lang.Exception -> Lb0
            boolean r0 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lb0
            if (r0 != 0) goto L4e
            boolean r0 = r1 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto Lb0
        L4e:
            java.lang.Object r0 = r7.getAnyExt(r1, r3)     // Catch: java.lang.Exception -> Lb0
            return r0
        L53:
            java.lang.Object r1 = r7.getObjFromArray(r8, r4, r2)     // Catch: java.lang.Exception -> Lb0
            boolean r0 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lb0
            if (r0 != 0) goto L5f
            boolean r0 = r1 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto Lb0
        L5f:
            java.lang.Object r0 = r7.getAnyExt(r1, r3)     // Catch: java.lang.Exception -> Lb0
            return r0
        L64:
            if (r2 != r1) goto L7a
            boolean r0 = r8 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto L7a
            r0 = r8
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: java.lang.Exception -> Lb0
            boolean r0 = r0.has(r4)     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto Lb0
            org.json.JSONObject r8 = (org.json.JSONObject) r8     // Catch: java.lang.Exception -> Lb0
            java.lang.Object r0 = r8.opt(r4)     // Catch: java.lang.Exception -> Lb0
            return r0
        L7a:
            java.lang.String r1 = r7.getArrayKey(r4)     // Catch: java.lang.Exception -> Lb0
            boolean r0 = r8 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto L9c
            r0 = r8
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: java.lang.Exception -> Lb0
            boolean r0 = r0.has(r1)     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto Lb0
            org.json.JSONObject r8 = (org.json.JSONObject) r8     // Catch: java.lang.Exception -> Lb0
            org.json.JSONArray r1 = r8.optJSONArray(r1)     // Catch: java.lang.Exception -> Lb0
            int r0 = r1.length()     // Catch: java.lang.Exception -> Lb0
            if (r0 <= r2) goto Lb0
            java.lang.Object r0 = r1.get(r2)     // Catch: java.lang.Exception -> Lb0
            return r0
        L9c:
            boolean r0 = r8 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto Lb0
            r0 = r8
            org.json.JSONArray r0 = (org.json.JSONArray) r0     // Catch: java.lang.Exception -> Lb0
            int r0 = r0.length()     // Catch: java.lang.Exception -> Lb0
            if (r0 <= r2) goto Lb0
            org.json.JSONArray r8 = (org.json.JSONArray) r8     // Catch: java.lang.Exception -> Lb0
            java.lang.Object r0 = r8.get(r2)     // Catch: java.lang.Exception -> Lb0
            return r0
        Lb0:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.gaiax.utils.JsonExt.getAnyExt(java.lang.Object, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getStringExtCanNull(java.lang.Object r8, java.lang.String r9) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "expression"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r2 = 0
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r9)     // Catch: java.lang.Exception -> Lb0
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> Lb0
            java.lang.String[] r4 = r7.parserKey(r0)     // Catch: java.lang.Exception -> Lb0
            int r0 = r4.length     // Catch: java.lang.Exception -> Lb0
            r6 = 0
            r3 = 1
            if (r0 != 0) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            r0 = r0 ^ 1
            if (r0 == 0) goto Lb0
            r5 = r4[r6]     // Catch: java.lang.Exception -> Lb0
            int r1 = r4.length     // Catch: java.lang.Exception -> Lb0
            r0 = 2
            if (r1 < r0) goto L39
            r4 = r4[r3]     // Catch: java.lang.Exception -> Lb0
        L2b:
            int r3 = r7.getArrayIndex(r5)     // Catch: java.lang.Exception -> Lb0
            r1 = -1
            if (r4 == 0) goto L64
            int r0 = r4.length()     // Catch: java.lang.Exception -> Lb0
            if (r0 <= 0) goto L3c
            goto L3b
        L39:
            r4 = r2
            goto L2b
        L3b:
            r6 = 1
        L3c:
            if (r6 == 0) goto L64
            if (r3 != r1) goto L53
            org.json.JSONObject r8 = (org.json.JSONObject) r8     // Catch: java.lang.Exception -> Lb0
            java.lang.Object r1 = r8.get(r5)     // Catch: java.lang.Exception -> Lb0
            boolean r0 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lb0
            if (r0 != 0) goto L4e
            boolean r0 = r1 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto Lb0
        L4e:
            java.lang.String r0 = r7.getStringExtCanNull(r1, r4)     // Catch: java.lang.Exception -> Lb0
            return r0
        L53:
            java.lang.Object r1 = r7.getObjFromArray(r8, r5, r3)     // Catch: java.lang.Exception -> Lb0
            boolean r0 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lb0
            if (r0 != 0) goto L5f
            boolean r0 = r1 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto Lb0
        L5f:
            java.lang.String r0 = r7.getStringExtCanNull(r1, r4)     // Catch: java.lang.Exception -> Lb0
            return r0
        L64:
            if (r3 != r1) goto L7a
            boolean r0 = r8 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto L7a
            r0 = r8
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: java.lang.Exception -> Lb0
            boolean r0 = r0.has(r5)     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto Lb0
            org.json.JSONObject r8 = (org.json.JSONObject) r8     // Catch: java.lang.Exception -> Lb0
            java.lang.String r0 = r8.optString(r5, r2)     // Catch: java.lang.Exception -> Lb0
            return r0
        L7a:
            java.lang.String r1 = r7.getArrayKey(r5)     // Catch: java.lang.Exception -> Lb0
            boolean r0 = r8 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto L9c
            r0 = r8
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: java.lang.Exception -> Lb0
            boolean r0 = r0.has(r1)     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto Lb0
            org.json.JSONObject r8 = (org.json.JSONObject) r8     // Catch: java.lang.Exception -> Lb0
            org.json.JSONArray r1 = r8.optJSONArray(r1)     // Catch: java.lang.Exception -> Lb0
            int r0 = r1.length()     // Catch: java.lang.Exception -> Lb0
            if (r0 <= r3) goto Lb0
            java.lang.String r0 = r1.optString(r3, r2)     // Catch: java.lang.Exception -> Lb0
            return r0
        L9c:
            boolean r0 = r8 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto Lb0
            r0 = r8
            org.json.JSONArray r0 = (org.json.JSONArray) r0     // Catch: java.lang.Exception -> Lb0
            int r0 = r0.length()     // Catch: java.lang.Exception -> Lb0
            if (r0 <= r3) goto Lb0
            org.json.JSONArray r8 = (org.json.JSONArray) r8     // Catch: java.lang.Exception -> Lb0
            java.lang.String r0 = r8.optString(r3, r2)     // Catch: java.lang.Exception -> Lb0
            return r0
        Lb0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.gaiax.utils.JsonExt.getStringExtCanNull(java.lang.Object, java.lang.String):java.lang.String");
    }

    public final Object getObjFromArray(Object src, String arrayIndexKey, int i) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(arrayIndexKey, "arrayIndexKey");
        String arrayKey = getArrayKey(arrayIndexKey);
        if (src instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) src;
            if (jSONObject.has(arrayKey)) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(arrayKey);
                if (jSONArrayOptJSONArray.length() > i) {
                    return jSONArrayOptJSONArray.get(i);
                }
                return null;
            }
            return null;
        }
        if (src instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) src;
            if (jSONArray.length() > i) {
                return jSONArray.get(i);
            }
            return null;
        }
        return null;
    }

    public final JSONObject setValueToCloneExt(Object source, String expression, Object value) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(expression, "expression");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            JSONObject jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) source));
            setValueExt(jSONObject, expression, value);
            return jSONObject;
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public final void setValueExt(Object source, String expression, Object value) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(expression, "expression");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            String[] strArr = parserKey(expression);
            if (strArr.length != 0) {
                String str2 = strArr[0];
                if (strArr.length >= 2) {
                    str = strArr[1];
                } else {
                    str = null;
                }
                int arrayIndex = getArrayIndex(str2);
                if (str != null && str.length() > 0) {
                    if (arrayIndex == -1) {
                        if (source instanceof JSONObject) {
                            Object objOpt = ((JSONObject) source).opt(str2);
                            if ((objOpt instanceof JSONObject) || (objOpt instanceof JSONArray)) {
                                setValueExt(objOpt, str, value);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    Object objFromArray = getObjFromArray(source, str2, arrayIndex);
                    if ((objFromArray instanceof JSONObject) || (objFromArray instanceof JSONArray)) {
                        setValueExt(objFromArray, str, value);
                        return;
                    }
                    return;
                }
                if (arrayIndex == -1 && (source instanceof JSONObject)) {
                    ((JSONObject) source).put(str2, value);
                    return;
                }
                String arrayKey = getArrayKey(str2);
                if (source instanceof JSONObject) {
                    if (((JSONObject) source).has(arrayKey)) {
                        ((JSONObject) source).optJSONArray(arrayKey).put(arrayIndex, value);
                    }
                } else if (source instanceof JSONArray) {
                    ((JSONArray) source).put(arrayIndex, value);
                }
            }
        } catch (Exception unused) {
        }
    }
}
