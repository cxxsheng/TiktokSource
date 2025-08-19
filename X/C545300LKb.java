package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LKb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545300LKb {
    public final Keva LIZ;

    public C545300LKb() {
        Keva repo = Keva.getRepo("super_entrance_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }

    public final Effect LIZ() {
        String string = this.LIZ.getString("super_entrance_effect", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return (Effect) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, string, Effect.class);
    }
}
