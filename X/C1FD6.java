package X;

import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FD6, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FD6 implements C1FDH {
    public static final C1FD6 LIZ = new C1FD6();

    @Override // X.C1FDH
    public final void LIZ(MediaModel mediaModel, Function1 onSuccess, Function1 onError) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        onSuccess.invoke(new C01Y6());
    }
}
