package X;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.ui.EmbaddedWindowInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Hk4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370491Hk4 implements Parcelable.Creator<EmbaddedWindowInfo> {
    @Override // android.os.Parcelable.Creator
    public final EmbaddedWindowInfo[] newArray(int i) {
        return new EmbaddedWindowInfo[i];
    }

    @Override // android.os.Parcelable.Creator
    public final EmbaddedWindowInfo createFromParcel(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        return new EmbaddedWindowInfo(parcel);
    }

    public static List LIZ(int i, int i2) {
        EmbaddedWindowInfo embaddedWindowInfo = new EmbaddedWindowInfo();
        embaddedWindowInfo.LJ();
        embaddedWindowInfo.LJFF();
        embaddedWindowInfo.LIZLLL(i);
        embaddedWindowInfo.LIZIZ(i2);
        embaddedWindowInfo.LIZJ();
        embaddedWindowInfo.LIZ();
        ArrayList arrayList = new ArrayList();
        arrayList.add(embaddedWindowInfo);
        return arrayList;
    }
}
