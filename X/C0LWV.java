package X;

import android.net.Uri;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0LWV, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LWV implements InterfaceC547080LQx<InterfaceC568000M9j> {
    public static final /* synthetic */ C0LWV a = new C0LWV();

    @Override // X.InterfaceC547080LQx
    public Uri Nq0(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        return data.getUri();
    }

    @Override // X.InterfaceC547080LQx
    public String n71(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        return data.getPath();
    }

    @Override // X.InterfaceC547080LQx
    public boolean nz0(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        return C0M9E.LIZLLL(data);
    }

    @Override // X.InterfaceC547080LQx
    public C0GRD us0(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        return data.getSourceType();
    }

    @Override // X.InterfaceC547080LQx
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final String R91(InterfaceC568000M9j data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt((data.getDuration() * 1.0f) / 1000);
        int i = iRoundToInt % 60;
        int i2 = iRoundToInt / 60;
        int i3 = i2 / 60;
        int i4 = i2 % 60;
        if (i3 == 0) {
            String str = String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i4), Integer.valueOf(i)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = String.format(Locale.getDefault(), "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i)}, 3));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }
}
