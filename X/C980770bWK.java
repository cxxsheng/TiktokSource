package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bWK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980770bWK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Object context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = (Context) context;
        C972160bIR.LIZ.getClass();
        Intrinsics.checkNotNullParameter(context2, "context");
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context2, "lted_tag_config_v1", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        C972160bIR.LIZLLL = sharedPreferences;
        C972160bIR.LIZIZ = SetsKt__SetsKt.emptySet();
    }
}
