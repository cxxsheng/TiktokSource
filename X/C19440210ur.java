package X;

import android.app.Application;
import android.content.SharedPreferences;
import com.bytedance.contactsKit.service.param.ContactsInitParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.10ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19440210ur {
    public static final C19440210ur LIZ = new C19440210ur();

    public static SharedPreferences LIZ() {
        Application application;
        ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
        if (contactsInitParamsLIZ != null && (application = contactsInitParamsLIZ.LIZIZ) != null) {
            return KevaSpAopHook.getSharedPreferences(application, "contacts_sp", 0);
        }
        return null;
    }

    public static void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactsSp.");
        sb.append(str);
        C194855115e.LIZ(StringBuilderCache.release(sb));
    }

    public static void LIZJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLastDidPermissionStatus: bool=");
        sb.append(z);
        LIZIZ(StringBuilderCache.release(sb));
        SharedPreferences sharedPreferencesLIZ = LIZ();
        if (sharedPreferencesLIZ != null) {
            LIZLLL(sharedPreferencesLIZ, "key_last_did_permission_status", z);
        }
    }

    public static void LJ(boolean z) {
        boolean z2;
        SharedPreferences sharedPreferencesLIZ;
        SharedPreferences sharedPreferencesLIZ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeUidPermission: bool=");
        sb.append(z);
        LIZIZ(StringBuilderCache.release(sb));
        SharedPreferences sharedPreferencesLIZ3 = LIZ();
        boolean z3 = false;
        if (sharedPreferencesLIZ3 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_store_uid_permission_");
            sb2.append(C194857115g.LIZJ.LIZIZ());
            z2 = sharedPreferencesLIZ3.getBoolean(StringBuilderCache.release(sb2), false);
        } else {
            z2 = false;
        }
        if (!z2 && (sharedPreferencesLIZ2 = LIZ()) != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("key_store_uid_permission_");
            sb3.append(C194857115g.LIZJ.LIZIZ());
            LIZLLL(sharedPreferencesLIZ2, StringBuilderCache.release(sb3), true);
        }
        SharedPreferences sharedPreferencesLIZ4 = LIZ();
        if (sharedPreferencesLIZ4 != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("key_uid_permission_");
            sb4.append(C194857115g.LIZJ.LIZIZ());
            String strRelease = StringBuilderCache.release(sb4);
            if (C19356310hK.LIZ() && z) {
                z3 = true;
            }
            LIZLLL(sharedPreferencesLIZ4, strRelease, z3);
        }
        if (z && (sharedPreferencesLIZ = LIZ()) != null) {
            LIZLLL(sharedPreferencesLIZ, "key_has_granted_any_uid_permission", true);
        }
    }

    public static void LIZLLL(SharedPreferences sharedPreferences, String str, boolean z) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (editorEdit != null) {
            editorEdit.putBoolean(str, z);
            editorEdit.apply();
        }
    }
}
