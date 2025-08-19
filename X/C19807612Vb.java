package X;

import android.app.Application;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Vb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19807612Vb {
    public static final C19807612Vb LIZ = new C19807612Vb();

    public static void LIZ(C19807512Va nativeAppLinkModel) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
        C12W1.LIZ.getClass();
        Application application = C12W1.LJIIL;
        if (application != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(application, "sp_ad_applink_model", 0)) != null && (editorEdit = sharedPreferences.edit()) != null) {
            if (sharedPreferences.getAll().size() >= 16) {
                for (String str : sharedPreferences.getAll().keySet()) {
                    C19807512Va c19807512VaLIZ = C12VP.LIZ(sharedPreferences.getString(str, null));
                    if (c19807512VaLIZ != null && System.currentTimeMillis() - c19807512VaLIZ.LJFF > TimeUnit.HOURS.toMillis(1L)) {
                        editorEdit.remove(str);
                    }
                }
            }
            editorEdit.putString(String.valueOf(nativeAppLinkModel.LIZJ), nativeAppLinkModel.toString()).apply();
        }
    }
}
