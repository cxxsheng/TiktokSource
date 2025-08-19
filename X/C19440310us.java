package X;

import Y.ACallableS16S1000000_38;
import Y.ACallableS29S0110000_38;
import bolts.Task;
import com.bytedance.contactsKit.internal.cache.UserContactRelatedStorage;
import com.bytedance.contactsKit.internal.util.CommonUtilsKt;
import com.bytedance.contactsKit.service.param.ContactsInitParams;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10us, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19440310us {
    public static final C19440210ur LIZ = C19440210ur.LIZ;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ() {
        /*
            boolean r0 = com.bytedance.contactsKit.internal.util.CommonUtilsKt.LIZ()
            r3 = 0
            if (r0 != 0) goto L27
            java.lang.String r2 = "isUserContactsAccessible: config is invalid!!"
            X.C194855115e.LIZIZ(r2)
            X.115g r0 = X.C194857115g.LIZJ
            com.bytedance.contactsKit.service.param.ContactsInitParams r0 = r0.LIZ()
            if (r0 == 0) goto L1f
            java.lang.Boolean r1 = r0.LIZJ
        L16:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L21
            return r3
        L1f:
            r1 = 0
            goto L16
        L21:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r2)
            throw r0
        L27:
            boolean r0 = com.bytedance.contactsKit.internal.util.CommonUtilsKt.LIZJ()
            if (r0 != 0) goto L2e
            return r3
        L2e:
            X.10ur r0 = X.C19440310us.LIZ
            r0.getClass()
            X.115g r7 = X.C194857115g.LIZJ
            com.bytedance.contactsKit.service.param.ContactsInitParams r0 = r7.LIZ()
            r6 = 1
            if (r0 == 0) goto L90
            kotlin.jvm.functions.Function1<java.lang.String, java.lang.Boolean> r5 = r0.LJFF
            if (r5 == 0) goto L90
            android.content.SharedPreferences r2 = X.C19440210ur.LIZ()
            java.lang.String r4 = "key_store_uid_permission_"
            if (r2 == 0) goto L60
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = r7.LIZIZ()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = r2.getBoolean(r0, r3)
            if (r0 != 0) goto L90
        L60:
            java.lang.String r0 = r7.LIZIZ()
            if (r0 == 0) goto L90
            java.lang.Object r0 = r5.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L90
            X.C19440210ur.LJ(r0)
            android.content.SharedPreferences r2 = X.C19440210ur.LIZ()
            if (r2 == 0) goto L90
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = r7.LIZIZ()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C19440210ur.LIZLLL(r2, r0, r6)
        L90:
            boolean r0 = X.C19356310hK.LIZ()
            if (r0 == 0) goto Lb7
            android.content.SharedPreferences r2 = X.C19440210ur.LIZ()
            if (r2 == 0) goto Lb7
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "key_uid_permission_"
            r1.append(r0)
            java.lang.String r0 = r7.LIZIZ()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = r2.getBoolean(r0, r3)
            if (r0 == 0) goto Lb7
            r3 = 1
        Lb7:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19440310us.LIZIZ():boolean");
    }

    public static void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactsKit.onAccountUserChange: type=");
        sb.append(str);
        C194855115e.LIZ(StringBuilderCache.release(sb));
        Task.callInBackground(new ACallableS16S1000000_38(str, 0));
    }

    public static String LIZ(String str) {
        C19440410ut c19440410ut;
        Boolean bool;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactsKit.getContactName: key=");
        sb.append(str);
        C194855115e.LIZ(StringBuilderCache.release(sb));
        if (!CommonUtilsKt.LIZ()) {
            C194855115e.LIZIZ("getContactName: config is invalid!!");
            ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
            if (contactsInitParamsLIZ != null) {
                bool = contactsInitParamsLIZ.LIZJ;
            } else {
                bool = null;
            }
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                return null;
            }
            throw new RuntimeException("getContactName: config is invalid!!");
        }
        UserContactRelatedStorage userContactRelatedStorage = C19440910uy.LIZ;
        if (userContactRelatedStorage == null || (c19440410ut = (C19440410ut) ((LinkedHashMap) userContactRelatedStorage.LIZ).get(str)) == null) {
            return null;
        }
        return c19440410ut.LIZIZ;
    }

    public static void LJ(boolean z) {
        Boolean bool;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactsKit.updateUserContactsAccessible: accessible=");
        sb.append(z);
        C194855115e.LIZ(StringBuilderCache.release(sb));
        if (!CommonUtilsKt.LIZ()) {
            C194855115e.LIZIZ("updateUserContactsAccessible: config is invalid!!");
            ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
            if (contactsInitParamsLIZ != null) {
                bool = contactsInitParamsLIZ.LIZJ;
            } else {
                bool = null;
            }
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                return;
            } else {
                throw new RuntimeException("updateUserContactsAccessible: config is invalid!!");
            }
        }
        if (!CommonUtilsKt.LIZJ()) {
            return;
        }
        LIZ.getClass();
        C19440210ur.LJ(z);
    }

    public static void LIZLLL(InterfaceC19440810ux interfaceC19440810ux, boolean z) {
        Boolean bool;
        C194855115e.LIZ("ContactsKit.refreshMemoryCache");
        if (!CommonUtilsKt.LIZ()) {
            C194855115e.LIZIZ("refreshMemoryCache: config is invalid!!");
            ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
            if (contactsInitParamsLIZ != null) {
                bool = contactsInitParamsLIZ.LIZJ;
            } else {
                bool = null;
            }
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                return;
            } else {
                throw new RuntimeException("refreshMemoryCache: config is invalid!!");
            }
        }
        Task.callInBackground(new ACallableS29S0110000_38(interfaceC19440810ux, z, 0));
    }
}
