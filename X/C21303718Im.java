package X;

import Y.ACallableS137S0200000_44;
import Y.AConsumerS131S0100000_44;
import Y.AConsumerS289S0200000_44;
import android.content.ContentResolver;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21303718Im extends AbstractC21304018Ip {
    public final String a = "[XDeleteCalendarEventMethod]";

    public static void LIZ(C21304218Ir c21304218Ir, InterfaceC21303918Io interfaceC21303918Io, ContentResolver contentResolver) {
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS137S0200000_44(c21304218Ir, contentResolver, 19)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44(interfaceC21303918Io, 85), new AConsumerS289S0200000_44(interfaceC21303918Io, c21304218Ir, 6)), "params: XDeleteCalendarE…     )\n                })");
    }
}
