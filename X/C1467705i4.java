package X;

import X.InterfaceC1467805i5;
import android.content.Context;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.TagDesc;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05i4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1467705i4<T extends InterfaceC1467805i5> {
    public final Function1<TagDesc, Boolean> LIZ;
    public final Function1<Context, T> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1467705i4(Function1<? super TagDesc, Boolean> matcher, Function1<? super Context, ? extends T> creator) {
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.LIZ = matcher;
        this.LIZIZ = creator;
    }
}
