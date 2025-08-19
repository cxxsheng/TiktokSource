package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GlA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428970GlA {
    public final Keva LIZ;

    public C428970GlA() {
        Keva repo = Keva.getRepo("special_plus_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }

    public final Effect LIZ() {
        String string = this.LIZ.getString("special_plus_effect", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return (Effect) C2317371Fga.LIZIZ.fromJson(string, Effect.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe3.spe14", "gspeplu1ef", "java/lang/Throwable", ProfileManager.VERSION);
            this.LIZ.storeString("special_plus_effect", "");
            return null;
        }
    }
}
