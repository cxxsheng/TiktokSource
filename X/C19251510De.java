package X;

import com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10De, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19251510De {
    public static AbsRecUserItemView LIZ(C192285104i recUserContext, Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(recUserContext, "recUserContext");
        Object objNewInstance = cls.getConstructor(C192285104i.class).newInstance(recUserContext);
        Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
        return (AbsRecUserItemView) objNewInstance;
    }
}
