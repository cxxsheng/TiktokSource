package X;

import android.content.SharedPreferences;

/* renamed from: X.0Htv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459880Htv {
    public static final Object LJI = new Object();
    public static volatile C459880Htv LJII;
    public SharedPreferences LIZ;
    public SharedPreferences LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public String LJ;
    public final C02NI<String, Object> LJFF = new C02NI<>();

    public static C459880Htv LIZ() {
        if (LJII == null) {
            synchronized (C459880Htv.class) {
                if (LJII == null) {
                    LJII = new C459880Htv();
                }
            }
        }
        return LJII;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C459880Htv() throws java.io.IOException {
        /*
            r6 = this;
            r6.<init>()
            X.02NI r0 = new X.02NI
            r0.<init>()
            r6.LJFF = r0
            android.content.Context r0 = com.bytedance.mira.Mira.LIZ
            java.lang.String r2 = X.C440040H7f.LIZIZ(r0)
            r6.LIZJ = r2
            java.lang.String r1 = "[^a-zA-Z0-9_]"
            java.lang.String r0 = "_"
            java.lang.String r0 = r2.replaceAll(r1, r0)
            r6.LIZJ = r0
            X.0Hqu r0 = X.C458010Hqu.LIZIZ()
            int r1 = r0.LIZIZ
            r6.LIZLLL = r1
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r5 = "ext_last_run_in_plugin_activity_name_list_key_"
            r0.append(r5)
            r0.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r6.LJ = r0
            java.lang.String r2 = r6.LIZJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ext_plugin_multi_process_version_"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.content.Context r0 = com.bytedance.mira.Mira.LIZ
            r3 = 0
            android.content.SharedPreferences r0 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r0, r1, r3)
            r6.LIZ = r0
            java.lang.String r2 = r6.LIZJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ext_plugin_multi_process_info_"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.content.Context r0 = com.bytedance.mira.Mira.LIZ
            android.content.SharedPreferences r0 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r0, r1, r3)
            r6.LIZIZ = r0
            android.content.SharedPreferences r0 = r6.LIZ
            java.lang.String r4 = "ext_last_host_update_version_code"
            r3 = -1
            int r2 = r0.getInt(r4, r3)
            if (r2 == r3) goto L9b
            int r0 = r6.LIZLLL
            if (r2 == r0) goto L95
            android.content.SharedPreferences r0 = r6.LIZIZ
            android.content.SharedPreferences$Editor r1 = r0.edit()
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r5)
            r0.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            android.content.SharedPreferences$Editor r0 = r1.remove(r0)
            r0.apply()
        L95:
            if (r2 == r3) goto L9b
            int r0 = r6.LIZLLL
            if (r2 == r0) goto Laa
        L9b:
            android.content.SharedPreferences r0 = r6.LIZ
            android.content.SharedPreferences$Editor r1 = r0.edit()
            int r0 = r6.LIZLLL
            android.content.SharedPreferences$Editor r0 = r1.putInt(r4, r0)
            r0.apply()
        Laa:
            android.content.SharedPreferences r2 = r6.LIZIZ
            java.lang.String r1 = r6.LJ
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Set r0 = r2.getStringSet(r1, r0)
            java.util.Iterator r2 = r0.iterator()
        Lbb:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lcb
            java.lang.Object r1 = r2.next()
            X.02NI<java.lang.String, java.lang.Object> r0 = r6.LJFF
            r0.LIZIZ(r1)
            goto Lbb
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C459880Htv.<init>():void");
    }
}
