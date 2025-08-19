package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RZs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702250RZs {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ(String str) {
        Lazy lazy = SCreationConfig.LIZ;
        Lazy lazy2 = SCreationConfig.LJ;
        if (((List) lazy2.getValue()).isEmpty()) {
            return true;
        }
        return CollectionsKt___CollectionsKt.contains((List) lazy2.getValue(), str);
    }

    @JvmStatic
    public static final void LIZ(Intent intent, String str) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra("sc_activity", LIZIZ(str));
    }
}
