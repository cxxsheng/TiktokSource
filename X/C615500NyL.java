package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.mime.TypedInput;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NyL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615500NyL implements Converter<TypedInput, Object> {
    @Override // com.bytedance.retrofit2.Converter
    public final /* bridge */ /* synthetic */ Object convert(TypedInput typedInput) {
        return LIZ(typedInput);
    }

    public static C615470NyI LIZ(TypedInput value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            InputStream inputStreamIn = value.in();
            C615490NyK c615490NyK = new C615490NyK();
            Intrinsics.checkNotNull(inputStreamIn);
            c615490NyK.LIZ(inputStreamIn);
            return new C615470NyI(c615490NyK, inputStreamIn);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ssr1.chu.ssr4", "con1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
