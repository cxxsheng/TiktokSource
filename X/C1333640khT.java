package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.music.new_model.MusicPassThroughResult;
import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0khT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333640khT {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, int i2, Intent intent, Function2 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (intent == null) {
            result.invoke(Boolean.FALSE, null);
            return;
        }
        if (i == 112 && i2 == -1) {
            Serializable serializableExtra = intent.getSerializableExtra(MusicPassThroughResult.class.getName());
            if (serializableExtra instanceof MusicPassThroughResult) {
                result.invoke(Boolean.TRUE, serializableExtra);
                return;
            } else {
                result.invoke(Boolean.FALSE, null);
                return;
            }
        }
        result.invoke(Boolean.FALSE, null);
    }
}
