package X;

import Y.ACallableS137S0200000_44;
import Y.AConsumerS131S0100000_44;
import android.content.ContentResolver;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18IW, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18IW extends AbstractC21304418It {
    public final String a = "[XReadCalendarEventMethod]";

    public static void LIZ(C21302718Ic c21302718Ic, C18IV c18iv, ContentResolver contentResolver) {
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS137S0200000_44(c21302718Ic, contentResolver, 20)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44(c18iv, 86), new AConsumerS131S0100000_44(c18iv, 87)), "params: XReadCalendarEve…message}\")\n            })");
    }
}
