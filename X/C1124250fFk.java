package X;

/* renamed from: X.0fFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1124250fFk {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r9, X.C1146020for r10) {
        /*
            java.lang.String r0 = "eventName"
            r4 = r9
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "mobParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = new com.ss.android.ugc.aweme.app.event.EventMapBuilder
            r3.<init>()
            java.util.Map<java.lang.String, java.lang.String> r0 = r10.LIZ
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L1a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r3.appendParam(r1, r0)
            goto L1a
        L36:
            java.lang.String r0 = "enter_from"
            java.lang.String r1 = r3.getValue(r0)
            if (r1 == 0) goto L68
            java.lang.String r0 = "task_page"
            boolean r1 = r1.equals(r0)
            r0 = 1
            if (r1 != r0) goto L68
        L47:
            java.lang.String r1 = "params_for_activity"
            if (r0 == 0) goto L62
            java.lang.String r0 = "normal_task"
            r3.appendParam(r1, r0)
        L50:
            java.util.Map r5 = r3.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.contact.delegate.ContactMobDelegate"
            java.lang.String r7 = "com.ss.android.ugc.aweme.contact.delegate.ContactMobDelegate"
            java.lang.String r8 = "sendMob"
            java.lang.String r9 = "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/contact/api/mob/ContactMobParams;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            return
        L62:
            java.lang.String r0 = "ug_activity"
            r3.appendParam(r1, r0)
            goto L50
        L68:
            r0 = 0
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1124250fFk.LIZ(java.lang.String, X.0for):void");
    }
}
