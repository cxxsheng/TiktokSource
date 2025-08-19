package X;

import Y.ACallableS71S0300000_44;
import Y.AConsumerS131S0100000_44;
import android.content.ContentResolver;
import com.bytedance.ies.xbridge.model.params.XSetCalendarEventMethodParamModel;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Jy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21307518Jy extends AbstractC21307318Jw {
    public final String c = "XSetCalendarEventMethod";

    public final void LIZ(XSetCalendarEventMethodParamModel xSetCalendarEventMethodParamModel, C18K6 c18k6, ContentResolver contentResolver) {
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS71S0300000_44(this, xSetCalendarEventMethodParamModel, contentResolver, 3)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS131S0100000_44(c18k6, 81), new AConsumerS131S0100000_44(c18k6, 82)), "private fun createAction…t.\")\n            })\n    }");
    }
}
