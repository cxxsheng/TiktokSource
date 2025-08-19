package X;

import Y.ACallableS71S0300000_44;
import Y.AConsumerS49S0400000_44;
import android.content.ContentResolver;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Ib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21302618Ib extends AbstractC21304718Iw {
    public final String a = "[XCreateCalendarEventMethod]";

    public final void LIZ(C21304818Ix c21304818Ix, C18IZ c18iz, XBridgePlatformType xBridgePlatformType, ContentResolver contentResolver) {
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS71S0300000_44(this, c21304818Ix, contentResolver, 4)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS49S0400000_44(this, c21304818Ix, c18iz, xBridgePlatformType, contentResolver, 0), new Consumer() { // from class: X.04Yi
            @Override // io.reactivex.functions.Consumer
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
            }
        }), "private fun dispatchActi… /* onError */ {})\n\n    }");
    }
}
