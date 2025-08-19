package com.bytedance.android.live.base.model.user;

import X.C280530AsK;
import X.C284460Ayf;
import X.C918490Zts;
import android.os.Bundle;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public interface UserIdCompat {
    public static final Companion Companion = Companion.LIZ;

    /* renamed from: com.bytedance.android.live.base.model.user.UserIdCompat$-CC, reason: invalid class name */
    /* loaded from: classes52.dex */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static boolean compareEqual(String str, String str2) {
            return UserIdCompat.Companion.compareEqual(str, str2);
        }

        public static UserIdCompat getEmpty() {
            return UserIdCompat.Companion.getEmpty();
        }

        @JvmStatic
        public static boolean isValidUid(String str) {
            return UserIdCompat.Companion.isValidUid(str);
        }

        @JvmStatic
        public static String readUidStrFromBundle(Bundle bundle, String str) {
            return UserIdCompat.Companion.readUidStrFromBundle(bundle, str);
        }

        @JvmStatic
        public static String readUidStrFromBundle(Bundle bundle, String str, String str2) {
            return UserIdCompat.Companion.readUidStrFromBundle(bundle, str, str2);
        }

        @JvmStatic
        public static String readUidStrFromJSONObject(String str, JSONObject jSONObject) {
            return UserIdCompat.Companion.readUidStrFromJSONObject(str, jSONObject);
        }

        @JvmStatic
        public static long toAwemeUserId(String str) {
            return UserIdCompat.Companion.toAwemeUserId(str);
        }

        @JvmStatic
        public static Object toUserIdCompatibleType(String str) {
            return UserIdCompat.Companion.toUserIdCompatibleType(str);
        }

        @JvmStatic
        public static String userId(Long l, String str) {
            return UserIdCompat.Companion.userId(l, str);
        }

        @JvmStatic
        public static String userId(String str, String str2) {
            return UserIdCompat.Companion.userId(str, str2);
        }

        @JvmStatic
        public static UserIdCompat userIdCompat(Long l, String str) {
            return UserIdCompat.Companion.userIdCompat(l, str);
        }

        @JvmStatic
        public static UserIdCompat userIdCompat(String str, String str2) {
            return UserIdCompat.Companion.userIdCompat(str, str2);
        }

        @JvmStatic
        public static <T> Map<String, T> userIdKeys(Map<Long, ? extends T> map, Map<String, ? extends T> map2) {
            return UserIdCompat.Companion.userIdKeys(map, map2);
        }

        @JvmStatic
        public static List<String> userIds(List<Long> list, List<String> list2) {
            return UserIdCompat.Companion.userIds(list, list2);
        }

        @JvmStatic
        public static String validUidOrVal(String str, String str2) {
            return UserIdCompat.Companion.validUidOrVal(str, str2);
        }
    }

    boolean LIZ();

    long getAwemeUserId();

    String getOpenUserId();

    String getUserId();

    /* loaded from: classes52.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C284460Ayf LIZIZ = new UserIdCompat() { // from class: X.0Ayf
            @Override // com.bytedance.android.live.base.model.user.UserIdCompat
            public final long getAwemeUserId() {
                return 0L;
            }

            @Override // com.bytedance.android.live.base.model.user.UserIdCompat
            public final String getOpenUserId() {
                return "0";
            }

            @Override // com.bytedance.android.live.base.model.user.UserIdCompat
            public final String getUserId() {
                return String.valueOf(0L);
            }

            @Override // com.bytedance.android.live.base.model.user.UserIdCompat
            public final boolean LIZ() {
                if (Intrinsics.areEqual(this, UserIdCompat.Companion.getEmpty())) {
                    return false;
                }
                return C280530AsK.LIZ(0L);
            }
        };

        @JvmStatic
        public final String userId(String str, String str2) {
            return str == null ? "0" : str;
        }

        @JvmStatic
        public final <T> T userIdObjects(T t2, T t3) {
            return t2;
        }

        public final UserIdCompat getEmpty() {
            return LIZIZ;
        }

        @JvmStatic
        public final boolean isValidUid(String str) {
            if (str == null) {
                return false;
            }
            return C280530AsK.LIZIZ(str);
        }

        @JvmStatic
        public final String validUidOrNull(String str) {
            if (str != null && C280530AsK.LIZIZ(str)) {
                return str;
            }
            return null;
        }

        @JvmStatic
        public final long toAwemeUserId(String str) {
            if (str != null && C280530AsK.LIZIZ(str)) {
                return C918490Zts.LJFF(str);
            }
            return 0L;
        }

        @JvmStatic
        public final Object toUserIdCompatibleType(String str) {
            long jLJFF;
            if (C280530AsK.LIZIZ(str)) {
                jLJFF = C918490Zts.LJFF(str);
            } else {
                jLJFF = 0;
            }
            return Long.valueOf(jLJFF);
        }

        @JvmStatic
        public final UserIdCompat userIdCompat(final String str, final String str2) {
            return new UserIdCompat() { // from class: X.0B5O
                @Override // com.bytedance.android.live.base.model.user.UserIdCompat
                public final long getAwemeUserId() {
                    return KtExtFunsKt.parseLong(str);
                }

                @Override // com.bytedance.android.live.base.model.user.UserIdCompat
                public final String getOpenUserId() {
                    String str3 = str2;
                    if (str3 == null) {
                        return "0";
                    }
                    return str3;
                }

                @Override // com.bytedance.android.live.base.model.user.UserIdCompat
                public final String getUserId() {
                    return String.valueOf(getAwemeUserId());
                }

                @Override // com.bytedance.android.live.base.model.user.UserIdCompat
                public final boolean LIZ() {
                    if (Intrinsics.areEqual(this, UserIdCompat.Companion.getEmpty())) {
                        return false;
                    }
                    return C280530AsK.LIZ(getAwemeUserId());
                }
            };
        }

        @JvmStatic
        public final String readUidStrFromBundle(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return readUidStrFromBundle(bundle, key, "0");
        }

        @JvmStatic
        public final String readUidStrFromJSONObject(String key, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(key, "key");
            return readUidStrFromJSONObject(key, "0", jSONObject);
        }

        @JvmStatic
        public final String userId(Long l, String str) {
            String string;
            if (l != null) {
                string = l.toString();
            } else {
                string = null;
            }
            return userId(string, str);
        }

        @JvmStatic
        public final UserIdCompat userIdCompat(Long l, String str) {
            String string;
            if (l != null) {
                string = l.toString();
            } else {
                string = null;
            }
            return userIdCompat(string, str);
        }

        @JvmStatic
        public final String validUidOrVal(String str, String defVal) {
            Intrinsics.checkNotNullParameter(defVal, "defVal");
            if (str != null && C280530AsK.LIZIZ(str)) {
                return str;
            }
            return defVal;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean compareEqual(java.lang.Long r4, java.lang.String r5) {
            /*
                r3 = this;
                r2 = 1
                if (r4 == 0) goto L2b
                long r0 = r4.longValue()
                boolean r0 = X.C280530AsK.LIZ(r0)
                if (r0 != r2) goto L20
                if (r5 == 0) goto L1e
                boolean r0 = X.C280530AsK.LIZIZ(r5)
                if (r0 != r2) goto L1e
                java.lang.String r0 = r4.toString()
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
                return r0
            L1e:
                if (r4 == 0) goto L2b
            L20:
                long r0 = r4.longValue()
                boolean r0 = X.C280530AsK.LIZ(r0)
                if (r0 != r2) goto L2b
                goto L33
            L2b:
                if (r5 == 0) goto L34
                boolean r0 = X.C280530AsK.LIZIZ(r5)
                if (r0 != r2) goto L34
            L33:
                r2 = 0
            L34:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.base.model.user.UserIdCompat.Companion.compareEqual(java.lang.Long, java.lang.String):boolean");
        }

        @JvmStatic
        public final <T> Map<String, T> userIdKeys(Map<Long, ? extends T> map, Map<String, ? extends T> map2) {
            if (map != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                Iterator<T> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    linkedHashMap.put(String.valueOf(((Number) entry.getKey()).longValue()), entry.getValue());
                }
                return linkedHashMap;
            }
            return MapsKt__MapsKt.emptyMap();
        }

        @JvmStatic
        public final List<String> userIds(List<Long> list, List<String> list2) {
            if (list != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(((Number) it.next()).longValue()));
                }
                return arrayList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean compareEqual(java.lang.String r4, java.lang.Long r5) {
            /*
                r3 = this;
                r2 = 1
                if (r4 == 0) goto L27
                boolean r0 = X.C280530AsK.LIZIZ(r4)
                if (r0 != r2) goto L20
                if (r5 == 0) goto L1e
                long r0 = r5.longValue()
                boolean r0 = X.C280530AsK.LIZ(r0)
                if (r0 != r2) goto L1e
                java.lang.String r0 = r5.toString()
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
                return r0
            L1e:
                if (r4 == 0) goto L27
            L20:
                boolean r0 = X.C280530AsK.LIZIZ(r4)
                if (r0 != r2) goto L27
                goto L33
            L27:
                if (r5 == 0) goto L34
                long r0 = r5.longValue()
                boolean r0 = X.C280530AsK.LIZ(r0)
                if (r0 != r2) goto L34
            L33:
                r2 = 0
            L34:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.base.model.user.UserIdCompat.Companion.compareEqual(java.lang.String, java.lang.Long):boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean compareEqual(java.lang.String r3, java.lang.String r4) {
            /*
                r2 = this;
                r1 = 1
                if (r3 == 0) goto L1f
                boolean r0 = X.C280530AsK.LIZIZ(r3)
                if (r0 != r1) goto L18
                if (r4 == 0) goto L16
                boolean r0 = X.C280530AsK.LIZIZ(r4)
                if (r0 != r1) goto L16
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            L15:
                return r1
            L16:
                if (r3 == 0) goto L1f
            L18:
                boolean r0 = X.C280530AsK.LIZIZ(r3)
                if (r0 != r1) goto L1f
                goto L27
            L1f:
                if (r4 == 0) goto L15
                boolean r0 = X.C280530AsK.LIZIZ(r4)
                if (r0 != r1) goto L15
            L27:
                r1 = 0
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.base.model.user.UserIdCompat.Companion.compareEqual(java.lang.String, java.lang.String):boolean");
        }

        @JvmStatic
        public final String readUidStrFromJSONObject(String key, String defaultVal, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(defaultVal, "defaultVal");
            if (jSONObject == null || !jSONObject.has(key)) {
                return defaultVal;
            }
            String strOptString = jSONObject.optString(key, defaultVal);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        }

        @JvmStatic
        public final String readUidStrFromBundle(Bundle bundle, String key, String defaultVal) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(defaultVal, "defaultVal");
            if (bundle == null || !bundle.containsKey(key)) {
                return defaultVal;
            }
            String string = bundle.getString(key);
            if (string == null) {
                return String.valueOf(bundle.getLong(key, 0L));
            }
            return string;
        }
    }
}
