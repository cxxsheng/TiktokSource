package X;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.player.player.PageContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AjC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191591AjC implements Parcelable.Creator<PageContext> {
    @Override // android.os.Parcelable.Creator
    public final PageContext[] newArray(int i) {
        return new PageContext[i];
    }

    @Override // android.os.Parcelable.Creator
    public final PageContext createFromParcel(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        return new PageContext(parcel);
    }

    public static PageContext LIZ(PageContext pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "<this>");
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        parcelObtain.writeValue(pageContext);
        parcelObtain.setDataPosition(0);
        Object value = parcelObtain.readValue(pageContext.getClass().getClassLoader());
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.player.player.IServiceLifecycleKt.cloneFromParcel");
        parcelObtain.recycle();
        PageContext pageContext2 = (PageContext) ((Parcelable) value);
        if (pageContext2.c == null) {
            pageContext2.c = new MobParam();
        }
        if (pageContext2.d == null) {
            pageContext2.d = new PageParam();
        }
        return pageContext2;
    }
}
