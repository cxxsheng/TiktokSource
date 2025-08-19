package X;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import java.util.List;

@SettingsKey("search_widget_local_suggest_words")
/* renamed from: X.0fAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121150fAk {
    public static volatile List<Word> LIZ;

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ() {
        /*
            com.bytedance.ies.abmock.SettingsManager r3 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.Class<X.0f88> r2 = X.C1119530f88.class
            r1 = 0
            java.lang.String r0 = "search_widget_local_suggest_words"
            java.lang.Object r7 = r3.getValueSafely(r0, r2, r1)
            X.0f88 r7 = (X.C1119530f88) r7
            r6 = 1
            if (r7 != 0) goto L3e
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L17:
            int r0 = r4.size()
            r3 = 3
            if (r0 < r3) goto Le9
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.security.SecureRandom r1 = new java.security.SecureRandom
            r1.<init>()
        L28:
            int r0 = r2.size()
            if (r0 >= r3) goto Lc1
            int r0 = r4.size()
            int r0 = r1.nextInt(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.add(r0)
            goto L28
        L3e:
            java.util.List<com.ss.android.ugc.aweme.discover.model.suggest.Word> r5 = X.C1121150fAk.LIZ
            if (r5 != 0) goto L89
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            com.google.gson.Gson r4 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L7c
            X.0fAl r0 = new X.0fAl     // Catch: java.lang.Exception -> L7c
            r0.<init>()     // Catch: java.lang.Exception -> L7c
            java.lang.reflect.Type r3 = r0.getType()     // Catch: java.lang.Exception -> L7c
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Exception -> L7c
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Exception -> L7c
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L7c
            android.content.res.AssetManager r1 = r0.getAssets()     // Catch: java.lang.Exception -> L7c
            java.lang.String r0 = "widget_local_words.json"
            java.io.InputStream r0 = r1.open(r0)     // Catch: java.lang.Exception -> L7c
            r2.<init>(r0)     // Catch: java.lang.Exception -> L7c
            java.lang.Object r5 = r4.fromJson(r2, r3)     // Catch: java.lang.Exception -> L7c
            java.lang.String r0 = "fromJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)     // Catch: java.lang.Exception -> L7c
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Exception -> L7c
            X.C1121150fAk.LIZ = r5     // Catch: java.lang.Exception -> L7a
            java.util.Objects.toString(r5)     // Catch: java.lang.Exception -> L7a
            goto L89
        L7a:
            r4 = move-exception
            goto L7e
        L7c:
            r4 = move-exception
            r5 = r8
        L7e:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sea.w.set1.sea344"
            java.lang.String r0 = "realocwor1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L89:
            java.util.List r0 = r7.LIZ()
            java.util.List r0 = kotlin.collections.CollectionsKt.plus(r5, r0)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r0.iterator()
        L9a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lbb
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.discover.model.suggest.Word r0 = (com.ss.android.ugc.aweme.discover.model.suggest.Word) r0
            java.util.List r1 = r7.LIZIZ()
            java.lang.String r0 = r0.getId()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L9a
            r4.add(r2)
            goto L9a
        Lbb:
            java.util.List r4 = kotlin.collections.CollectionsKt.toMutableList(r4)
            goto L17
        Lc1:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        Lca:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Le8
            java.lang.Object r0 = r2.next()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Object r1 = r4.get(r0)
            r0 = r1
            com.ss.android.ugc.aweme.discover.model.suggest.Word r0 = (com.ss.android.ugc.aweme.discover.model.suggest.Word) r0
            r0.setLocalWord(r6)
            r3.add(r1)
            goto Lca
        Le8:
            return r3
        Le9:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1121150fAk.LIZ():java.util.List");
    }
}
