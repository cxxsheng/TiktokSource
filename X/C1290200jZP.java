package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.mime.TypedInput;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.IOException;

/* renamed from: X.0jZP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290200jZP<T> implements Converter<TypedInput, T> {
    public final ProtoAdapter<T> LIZ;

    public C1290200jZP(ProtoAdapter<T> protoAdapter) {
        this.LIZ = protoAdapter;
    }

    @Override // com.bytedance.retrofit2.Converter
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final T convert(TypedInput typedInput) throws IOException {
        try {
            return this.LIZ.decode(typedInput.in());
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.api.wir2", "con1", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(th);
                throw th;
            } finally {
                typedInput.in().reset();
            }
        }
    }
}
