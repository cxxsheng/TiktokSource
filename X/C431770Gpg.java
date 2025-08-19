package X;

import android.net.Uri;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Gpg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431770Gpg {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return (String) CollectionsKt___CollectionsKt.firstOrNull((List) effect.getHintIcon().getUrlList());
    }

    public static boolean LIZIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        String strLIZ = LIZ(effect);
        if (strLIZ == null || StringsKt__StringsKt.isBlank(strLIZ)) {
            return true;
        }
        return AVFrescoHelper.isDownloaded(Uri.parse(strLIZ));
    }
}
