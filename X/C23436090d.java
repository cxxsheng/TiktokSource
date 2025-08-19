package X;

import com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImplKt$genAsync$1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* renamed from: X.090d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23436090d {
    public static final Deferred LIZ(Function1 action, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        return BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new PixelPlasticAlbumChosenImplKt$genAsync$1(action, null), 3, null);
    }
}
