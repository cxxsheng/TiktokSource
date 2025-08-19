package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PBI;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionUpdateHandlers$23 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionUpdateHandlers$23(Object obj) {
        super(1, obj, C0PBI.class, "notifySingStateChanged", "notifySingStateChanged(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b7 A[Catch: Exception -> 0x01e7, all -> 0x020d, PHI: r19 r20 r21
      0x01b7: PHI (r19v6 boolean) = (r19v2 boolean), (r19v7 boolean) binds: [B:106:0x01b5, B:97:0x01a6] A[DONT_GENERATE, DONT_INLINE]
      0x01b7: PHI (r20v5 int) = (r20v1 int), (r20v6 int) binds: [B:106:0x01b5, B:97:0x01a6] A[DONT_GENERATE, DONT_INLINE]
      0x01b7: PHI (r21v4 java.lang.String) = (r21v0 java.lang.String), (r21v5 java.lang.String) binds: [B:106:0x01b5, B:97:0x01a6] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x01e7, blocks: (B:36:0x009d, B:40:0x00d0, B:43:0x00d9, B:44:0x00db, B:46:0x00df, B:48:0x00e5, B:51:0x00f0, B:53:0x00f6, B:56:0x0101, B:58:0x0107, B:62:0x0113, B:64:0x0119, B:68:0x0125, B:70:0x012b, B:71:0x012f, B:73:0x0151, B:76:0x0159, B:75:0x0157, B:77:0x0169, B:66:0x011f, B:60:0x010d, B:54:0x00fb, B:49:0x00ea, B:41:0x00d5, B:79:0x016f, B:81:0x0177, B:86:0x0184, B:88:0x0188, B:90:0x018e, B:91:0x0192, B:93:0x0198, B:94:0x019c, B:96:0x01a2, B:107:0x01b7, B:109:0x01bd, B:113:0x01c7, B:115:0x01cd, B:116:0x01d1, B:119:0x01d8), top: B:130:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c3 A[PHI: r19 r20 r21
      0x01c3: PHI (r19v3 boolean) = (r19v2 boolean), (r19v6 boolean), (r19v6 boolean) binds: [B:106:0x01b5, B:108:0x01bb, B:110:0x01c1] A[DONT_GENERATE, DONT_INLINE]
      0x01c3: PHI (r20v2 int) = (r20v1 int), (r20v5 int), (r20v5 int) binds: [B:106:0x01b5, B:108:0x01bb, B:110:0x01c1] A[DONT_GENERATE, DONT_INLINE]
      0x01c3: PHI (r21v1 java.lang.String) = (r21v0 java.lang.String), (r21v4 java.lang.String), (r21v4 java.lang.String) binds: [B:106:0x01b5, B:108:0x01bb, B:110:0x01c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01c7 A[Catch: Exception -> 0x01e7, all -> 0x020d, PHI: r19 r20 r21 r22
      0x01c7: PHI (r19v5 boolean) = (r19v3 boolean), (r19v6 boolean) binds: [B:112:0x01c5, B:110:0x01c1] A[DONT_GENERATE, DONT_INLINE]
      0x01c7: PHI (r20v4 int) = (r20v2 int), (r20v5 int) binds: [B:112:0x01c5, B:110:0x01c1] A[DONT_GENERATE, DONT_INLINE]
      0x01c7: PHI (r21v3 java.lang.String) = (r21v1 java.lang.String), (r21v4 java.lang.String) binds: [B:112:0x01c5, B:110:0x01c1] A[DONT_GENERATE, DONT_INLINE]
      0x01c7: PHI (r22v2 java.lang.String) = (r22v0 java.lang.String), (r22v3 java.lang.String) binds: [B:112:0x01c5, B:110:0x01c1] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x01e7, blocks: (B:36:0x009d, B:40:0x00d0, B:43:0x00d9, B:44:0x00db, B:46:0x00df, B:48:0x00e5, B:51:0x00f0, B:53:0x00f6, B:56:0x0101, B:58:0x0107, B:62:0x0113, B:64:0x0119, B:68:0x0125, B:70:0x012b, B:71:0x012f, B:73:0x0151, B:76:0x0159, B:75:0x0157, B:77:0x0169, B:66:0x011f, B:60:0x010d, B:54:0x00fb, B:49:0x00ea, B:41:0x00d5, B:79:0x016f, B:81:0x0177, B:86:0x0184, B:88:0x0188, B:90:0x018e, B:91:0x0192, B:93:0x0198, B:94:0x019c, B:96:0x01a2, B:107:0x01b7, B:109:0x01bd, B:113:0x01c7, B:115:0x01cd, B:116:0x01d1, B:119:0x01d8), top: B:130:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0113 A[Catch: Exception -> 0x01e7, all -> 0x020d, PHI: r3
      0x0113: PHI (r3v9 'idStr' java.lang.String) = (r3v3 'idStr' java.lang.String), (r3v11 'idStr' java.lang.String) binds: [B:61:0x0111, B:59:0x010b] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x01e7, blocks: (B:36:0x009d, B:40:0x00d0, B:43:0x00d9, B:44:0x00db, B:46:0x00df, B:48:0x00e5, B:51:0x00f0, B:53:0x00f6, B:56:0x0101, B:58:0x0107, B:62:0x0113, B:64:0x0119, B:68:0x0125, B:70:0x012b, B:71:0x012f, B:73:0x0151, B:76:0x0159, B:75:0x0157, B:77:0x0169, B:66:0x011f, B:60:0x010d, B:54:0x00fb, B:49:0x00ea, B:41:0x00d5, B:79:0x016f, B:81:0x0177, B:86:0x0184, B:88:0x0188, B:90:0x018e, B:91:0x0192, B:93:0x0198, B:94:0x019c, B:96:0x01a2, B:107:0x01b7, B:109:0x01bd, B:113:0x01c7, B:115:0x01cd, B:116:0x01d1, B:119:0x01d8), top: B:130:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011f A[Catch: Exception -> 0x01e7, all -> 0x020d, PHI: r3
      0x011f: PHI (r3v4 'idStr' java.lang.String) = (r3v3 'idStr' java.lang.String), (r3v9 'idStr' java.lang.String), (r3v9 'idStr' java.lang.String) binds: [B:61:0x0111, B:63:0x0117, B:65:0x011d] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x01e7, blocks: (B:36:0x009d, B:40:0x00d0, B:43:0x00d9, B:44:0x00db, B:46:0x00df, B:48:0x00e5, B:51:0x00f0, B:53:0x00f6, B:56:0x0101, B:58:0x0107, B:62:0x0113, B:64:0x0119, B:68:0x0125, B:70:0x012b, B:71:0x012f, B:73:0x0151, B:76:0x0159, B:75:0x0157, B:77:0x0169, B:66:0x011f, B:60:0x010d, B:54:0x00fb, B:49:0x00ea, B:41:0x00d5, B:79:0x016f, B:81:0x0177, B:86:0x0184, B:88:0x0188, B:90:0x018e, B:91:0x0192, B:93:0x0198, B:94:0x019c, B:96:0x01a2, B:107:0x01b7, B:109:0x01bd, B:113:0x01c7, B:115:0x01cd, B:116:0x01d1, B:119:0x01d8), top: B:130:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0125 A[Catch: Exception -> 0x01e7, all -> 0x020d, PHI: r3 r4
      0x0125: PHI (r3v8 'idStr' java.lang.String) = (r3v4 'idStr' java.lang.String), (r3v9 'idStr' java.lang.String) binds: [B:67:0x0123, B:65:0x011d] A[DONT_GENERATE, DONT_INLINE]
      0x0125: PHI (r4v11 'lyricUrl' java.lang.String) = (r4v7 'lyricUrl' java.lang.String), (r4v13 'lyricUrl' java.lang.String) binds: [B:67:0x0123, B:65:0x011d] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x01e7, blocks: (B:36:0x009d, B:40:0x00d0, B:43:0x00d9, B:44:0x00db, B:46:0x00df, B:48:0x00e5, B:51:0x00f0, B:53:0x00f6, B:56:0x0101, B:58:0x0107, B:62:0x0113, B:64:0x0119, B:68:0x0125, B:70:0x012b, B:71:0x012f, B:73:0x0151, B:76:0x0159, B:75:0x0157, B:77:0x0169, B:66:0x011f, B:60:0x010d, B:54:0x00fb, B:49:0x00ea, B:41:0x00d5, B:79:0x016f, B:81:0x0177, B:86:0x0184, B:88:0x0188, B:90:0x018e, B:91:0x0192, B:93:0x0198, B:94:0x019c, B:96:0x01a2, B:107:0x01b7, B:109:0x01bd, B:113:0x01c7, B:115:0x01cd, B:116:0x01d1, B:119:0x01d8), top: B:130:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0169 A[Catch: Exception -> 0x01e7, all -> 0x020d, PHI: r3 r4
      0x0169: PHI (r3v5 'idStr' java.lang.String) = (r3v4 'idStr' java.lang.String), (r3v8 'idStr' java.lang.String) binds: [B:67:0x0123, B:69:0x0129] A[DONT_GENERATE, DONT_INLINE]
      0x0169: PHI (r4v8 'lyricUrl' java.lang.String) = (r4v7 'lyricUrl' java.lang.String), (r4v11 'lyricUrl' java.lang.String) binds: [B:67:0x0123, B:69:0x0129] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x01e7, blocks: (B:36:0x009d, B:40:0x00d0, B:43:0x00d9, B:44:0x00db, B:46:0x00df, B:48:0x00e5, B:51:0x00f0, B:53:0x00f6, B:56:0x0101, B:58:0x0107, B:62:0x0113, B:64:0x0119, B:68:0x0125, B:70:0x012b, B:71:0x012f, B:73:0x0151, B:76:0x0159, B:75:0x0157, B:77:0x0169, B:66:0x011f, B:60:0x010d, B:54:0x00fb, B:49:0x00ea, B:41:0x00d5, B:79:0x016f, B:81:0x0177, B:86:0x0184, B:88:0x0188, B:90:0x018e, B:91:0x0192, B:93:0x0198, B:94:0x019c, B:96:0x01a2, B:107:0x01b7, B:109:0x01bd, B:113:0x01c7, B:115:0x01cd, B:116:0x01d1, B:119:0x01d8), top: B:130:0x009d }] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.JsonObject invoke(com.google.gson.JsonObject r31) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionUpdateHandlers$23.invoke(com.google.gson.JsonObject):com.google.gson.JsonObject");
    }
}
