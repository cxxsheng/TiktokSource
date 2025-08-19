package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0aOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937730aOu {
    public final Context LIZ;
    public SharedPreferences LIZIZ;
    public SharedPreferences LIZJ;
    public final String LIZLLL;
    public Map<String, ? extends Object> LJ;
    public ConcurrentHashMap<String, Object> LJFF;
    public final AtomicInteger LJI;
    public final AtomicInteger LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final ConcurrentHashMap<String, Integer> LJIIJ;
    public boolean LJIIJJI;
    public final ConcurrentHashMap<String, Boolean> LJIIL;

    public final SharedPreferences.Editor LIZJ() {
        LJII();
        SharedPreferences sharedPreferences = this.LIZIZ;
        if (sharedPreferences != null) {
            return sharedPreferences.edit();
        }
        return null;
    }

    public final Map<String, Object> LJFF() {
        Map<String, ?> all;
        Map<String, ?> map;
        LJII();
        C937740aOv c937740aOv = C937100aNt.LIZJ;
        if (c937740aOv.LJFF) {
            this.LJIIJJI = true;
        }
        if (c937740aOv.LJ) {
            if (this.LJFF.isEmpty()) {
                SharedPreferences sharedPreferences = this.LIZIZ;
                if (sharedPreferences == null || (map = sharedPreferences.getAll()) == null) {
                    map = new HashMap<>();
                }
                if (!map.isEmpty()) {
                    this.LJFF = new ConcurrentHashMap<>(map);
                }
                return map;
            }
            return new HashMap(this.LJFF);
        }
        SharedPreferences sharedPreferences2 = this.LIZIZ;
        if (sharedPreferences2 == null || (all = sharedPreferences2.getAll()) == null) {
            return new HashMap();
        }
        return all;
    }

    public final void LJII() {
        Context context;
        Context context2;
        if (this.LIZIZ == null && (context2 = this.LIZ) != null) {
            if (C937100aNt.LIZJ.LIZ) {
                this.LIZIZ = new SharedPreferencesC284610Ayu(KevaSpAopHook.getSharedPreferences(context2, this.LIZLLL, 0));
            } else {
                this.LIZIZ = KevaSpAopHook.getSharedPreferences(context2, this.LIZLLL, 0);
            }
        }
        if (this.LIZJ == null) {
            C937740aOv c937740aOv = C937100aNt.LIZJ;
            if (c937740aOv.LIZIZ && (context = this.LIZ) != null) {
                if (c937740aOv.LIZ) {
                    this.LIZJ = new SharedPreferencesC284610Ayu(KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache_key", 0));
                } else {
                    this.LIZJ = KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache_key", 0);
                }
            }
        }
    }

    public final Map<String, Object> LJ() {
        Map<String, ?> mapLJFF;
        SharedPreferences.Editor editorEdit;
        LJII();
        C937740aOv c937740aOv = C937100aNt.LIZJ;
        if (c937740aOv.LJFF) {
            this.LJIIJJI = true;
        }
        if (c937740aOv.LIZIZ) {
            SharedPreferences sharedPreferences = this.LIZJ;
            if (sharedPreferences == null || (mapLJFF = sharedPreferences.getAll()) == null) {
                mapLJFF = new HashMap<>();
            }
        } else {
            mapLJFF = LJFF();
        }
        if (C937100aNt.LIZJ.LIZIZ && mapLJFF.isEmpty()) {
            if (this.LJIIIIZZ) {
                return new HashMap();
            }
            this.LJIIIIZZ = true;
            Map<String, Object> mapLJFF2 = LJFF();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : mapLJFF2.entrySet()) {
                if (StringsKt__StringsJVMKt.startsWith$default(entry.getKey(), "__origin_Type__", false, 2, null)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            SharedPreferences sharedPreferences2 = this.LIZJ;
            if (sharedPreferences2 == null || (editorEdit = sharedPreferences2.edit()) == null) {
                return mapLJFF2;
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str = (String) entry2.getKey();
                Object value = entry2.getValue();
                if (value instanceof Integer) {
                    editorEdit.putInt(str, ((Number) value).intValue());
                }
            }
            editorEdit.apply();
            return mapLJFF2;
        }
        return mapLJFF;
    }

    public static boolean LJIILJJIL(SharedPreferences.Editor editor) {
        if (editor == null) {
            return false;
        }
        editor.apply();
        return true;
    }

    public final boolean LJIIIIZZ(String str) {
        SharedPreferences.Editor editorRemove;
        SharedPreferences.Editor editorRemove2;
        SharedPreferences.Editor editorEdit;
        LJII();
        SharedPreferences sharedPreferences = this.LIZIZ;
        if (sharedPreferences == null || !sharedPreferences.contains(str)) {
            return true;
        }
        SharedPreferences.Editor editorRemove3 = null;
        if (str != null && !StringsKt__StringsJVMKt.startsWith$default(str, "__origin_Type__", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("__origin_Type__");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (C937100aNt.LIZJ.LIZIZ) {
                SharedPreferences sharedPreferences2 = this.LIZJ;
                if (sharedPreferences2 != null && sharedPreferences2.contains(strRelease)) {
                    SharedPreferences sharedPreferences3 = this.LIZJ;
                    if (sharedPreferences3 != null && (editorEdit = sharedPreferences3.edit()) != null) {
                        editorRemove2 = editorEdit.remove(strRelease);
                    } else {
                        editorRemove2 = null;
                    }
                    LJIILJJIL(editorRemove2);
                }
            } else {
                SharedPreferences sharedPreferences4 = this.LIZIZ;
                if (sharedPreferences4 != null && sharedPreferences4.contains(strRelease)) {
                    SharedPreferences.Editor editorLIZJ = LIZJ();
                    if (editorLIZJ != null) {
                        editorRemove = editorLIZJ.remove(strRelease);
                    } else {
                        editorRemove = null;
                    }
                    LJIILJJIL(editorRemove);
                }
            }
        }
        SharedPreferences.Editor editorLIZJ2 = LIZJ();
        if (editorLIZJ2 != null) {
            editorRemove3 = editorLIZJ2.remove(str);
        }
        return LJIILJJIL(editorRemove3);
    }

    public final int LIZLLL(String str) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("__origin_Type__");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        boolean z = false;
        Object obj = null;
        if ((!C937100aNt.LIZJ.LJFF || this.LJIIJJI) && !this.LJIIIZ) {
            LJII();
            if (C937100aNt.LIZJ.LIZIZ) {
                this.LJ = LJ();
            } else {
                Map<String, ? extends Object> mapLJ = LJ();
                this.LJ = mapLJ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, ? extends Object> entry : mapLJ.entrySet()) {
                    if (StringsKt__StringsJVMKt.startsWith$default(entry.getKey(), "__origin_Type__", false, 2, null) && (Intrinsics.areEqual(entry.getValue(), (Object) 4) || Intrinsics.areEqual(entry.getValue(), (Object) 3))) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            this.LJIIIZ = true;
        }
        Map<String, ? extends Object> map = this.LJ;
        if (map != null && map.containsKey(strRelease)) {
            z = true;
        }
        if (z) {
            Map<String, ? extends Object> map2 = this.LJ;
            if (map2 != null) {
                obj = map2.get(strRelease);
            }
            if (!(obj instanceof Integer)) {
                return -1;
            }
            numValueOf = (Integer) obj;
        } else if (C937100aNt.LIZJ.LIZIZ) {
            SharedPreferences sharedPreferences = this.LIZJ;
            if (sharedPreferences == null) {
                return -1;
            }
            numValueOf = Integer.valueOf(sharedPreferences.getInt(strRelease, -1));
        } else {
            SharedPreferences sharedPreferences2 = this.LIZIZ;
            if (sharedPreferences2 == null) {
                return -1;
            }
            numValueOf = Integer.valueOf(sharedPreferences2.getInt(strRelease, -1));
        }
        if (numValueOf == null) {
            return -1;
        }
        return numValueOf.intValue();
    }

    public C937730aOu(Context context, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.LIZ = context;
        this.LIZLLL = fileName;
        this.LJFF = new ConcurrentHashMap<>();
        new ConcurrentHashMap();
        this.LJI = new AtomicInteger(0);
        this.LJII = new AtomicInteger(0);
        this.LJIIJ = new ConcurrentHashMap<>();
        this.LJIIL = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
    
        if (r1.equals("false") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0086, code lost:
    
        if (r1.equals("true") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008f, code lost:
    
        if (r1.equals("1.0") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0098, code lost:
    
        if (r1.equals("0.0") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x009d, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a0, code lost:
    
        return java.lang.Boolean.FALSE;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean LIZ(java.lang.String r5, boolean r6) {
        /*
            r4 = this;
            X.0aOv r0 = X.C937100aNt.LIZJ
            boolean r0 = r0.LJFF
            r3 = 0
            if (r0 == 0) goto La6
            boolean r0 = r4.LJIIJJI
            if (r0 != 0) goto La6
            android.content.SharedPreferences r0 = r4.LIZIZ
            if (r0 == 0) goto L2e
            boolean r0 = r0.getBoolean(r5, r6)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        L17:
            android.content.SharedPreferences r1 = r4.LIZIZ
            if (r1 == 0) goto L2c
            r0 = r6 ^ 1
            boolean r0 = r1.getBoolean(r5, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L25:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L30
            return r2
        L2c:
            r0 = r3
            goto L25
        L2e:
            r2 = r3
            goto L17
        L30:
            android.content.SharedPreferences r0 = r4.LIZIZ
            r2 = -1
            if (r0 == 0) goto L3d
            int r0 = r0.getInt(r5, r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L3d:
            r1 = 1
            if (r3 == 0) goto L59
            int r0 = r3.intValue()
            if (r0 == r2) goto L59
            int r0 = r3.intValue()
            if (r0 == 0) goto L56
            if (r0 == r1) goto L53
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            return r0
        L53:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L56:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L59:
            android.content.SharedPreferences r1 = r4.LIZIZ
            if (r1 == 0) goto La1
            java.lang.String r0 = ""
            java.lang.String r1 = r1.getString(r5, r0)
            if (r1 == 0) goto La1
            int r0 = r1.length()
            if (r0 <= 0) goto La1
            int r0 = r1.hashCode()
            switch(r0) {
                case 47602: goto L92;
                case 48563: goto L89;
                case 3569038: goto L80;
                case 97196323: goto L77;
                default: goto L72;
            }
        L72:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            return r0
        L77:
            java.lang.String r0 = "false"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L9e
            goto L72
        L80:
            java.lang.String r0 = "true"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L9b
            goto L72
        L89:
            java.lang.String r0 = "1.0"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L9b
            goto L72
        L92:
            java.lang.String r0 = "0.0"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L9e
            goto L72
        L9b:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L9e:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        La1:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            return r0
        La6:
            android.content.SharedPreferences r0 = r4.LIZIZ
            if (r0 == 0) goto Lbf
            java.util.Map r0 = r0.getAll()
            if (r0 == 0) goto Lbf
            java.lang.Object r0 = r0.get(r5)
            if (r0 == 0) goto Lbf
            boolean r0 = X.C937720aOt.LIZ(r0, r6)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        Lbf:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C937730aOu.LIZ(java.lang.String, boolean):java.lang.Boolean");
    }

    public final boolean LJIIIZ(SharedPreferences.Editor editor, String str, boolean z) {
        SharedPreferences.Editor editorPutBoolean;
        if (editor == null) {
            SharedPreferences.Editor editorLIZJ = LIZJ();
            if (editorLIZJ != null) {
                editorPutBoolean = editorLIZJ.putBoolean(str, z);
            } else {
                editorPutBoolean = null;
            }
            return LJIILJJIL(editorPutBoolean);
        }
        if (editor.putBoolean(str, z) != null) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJ(SharedPreferences.Editor editor, String str, int i) {
        SharedPreferences.Editor editorPutInt;
        if (editor == null) {
            SharedPreferences.Editor editorLIZJ = LIZJ();
            if (editorLIZJ != null) {
                editorPutInt = editorLIZJ.putInt(str, i);
            } else {
                editorPutInt = null;
            }
            return LJIILJJIL(editorPutInt);
        }
        if (editor.putInt(str, i) != null) {
            return true;
        }
        return false;
    }

    public final boolean LJIIL(SharedPreferences.Editor editor, String str, long j) {
        SharedPreferences.Editor editorPutLong;
        if (editor == null) {
            SharedPreferences.Editor editorLIZJ = LIZJ();
            if (editorLIZJ != null) {
                editorPutLong = editorLIZJ.putLong(str, j);
            } else {
                editorPutLong = null;
            }
            return LJIILJJIL(editorPutLong);
        }
        if (editor.putLong(str, j) != null) {
            return true;
        }
        return false;
    }

    public final boolean LJIILIIL(SharedPreferences.Editor editor, String str, String str2) {
        SharedPreferences.Editor editorPutString;
        if (editor == null) {
            SharedPreferences.Editor editorLIZJ = LIZJ();
            if (editorLIZJ != null) {
                editorPutString = editorLIZJ.putString(str, str2);
            } else {
                editorPutString = null;
            }
            return LJIILJJIL(editorPutString);
        }
        if (editor.putString(str, str2) != null) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJJI(int i, String str, boolean z) {
        SharedPreferences.Editor editorPutInt;
        SharedPreferences.Editor editorEdit;
        LJII();
        if (z) {
            SharedPreferences sharedPreferences = this.LIZJ;
            if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
                editorPutInt = editorEdit.putInt(str, i);
            } else {
                editorPutInt = null;
            }
            return LJIILJJIL(editorPutInt);
        }
        if (str != null) {
            this.LJIIJ.put(str, Integer.valueOf(i));
            return true;
        }
        return false;
    }

    public final boolean LIZIZ(Integer num, String str, boolean z) {
        SharedPreferences sharedPreferences;
        Long lValueOf;
        String string;
        Boolean boolValueOf;
        if (num != null) {
            if (num.intValue() == 4) {
                SharedPreferences sharedPreferences2 = this.LIZIZ;
                if (sharedPreferences2 != null && (boolValueOf = Boolean.valueOf(sharedPreferences2.getBoolean(str, z))) != null) {
                    boolValueOf.booleanValue();
                    return C937720aOt.LIZ(boolValueOf, z);
                }
                return z;
            }
            if (num.intValue() == 3) {
                SharedPreferences sharedPreferences3 = this.LIZIZ;
                if (sharedPreferences3 == null || (string = sharedPreferences3.getString(str, null)) == null) {
                    return z;
                }
                return C937720aOt.LIZ(string, z);
            }
            if (num.intValue() != 2 || (sharedPreferences = this.LIZIZ) == null || (lValueOf = Long.valueOf(sharedPreferences.getLong(str, -100L))) == null || lValueOf.longValue() == -100) {
                return z;
            }
            lValueOf.longValue();
            return C937720aOt.LIZ(lValueOf, z);
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0208  */
    /* JADX WARN: Type inference failed for: r13v0, types: [T] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r13v12, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r13v13, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v18, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v22, types: [T] */
    /* JADX WARN: Type inference failed for: r13v24, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v28, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r13v29, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r13v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r13v60 */
    /* JADX WARN: Type inference failed for: r13v61 */
    /* JADX WARN: Type inference failed for: r13v62 */
    /* JADX WARN: Type inference failed for: r13v63 */
    /* JADX WARN: Type inference failed for: r13v64 */
    /* JADX WARN: Type inference failed for: r13v65 */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Float] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T LJI(java.lang.String r12, T r13, java.lang.reflect.Type r14) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C937730aOu.LJI(java.lang.String, java.lang.Object, java.lang.reflect.Type):java.lang.Object");
    }
}
