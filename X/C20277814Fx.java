package X;

import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Fx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20277814Fx extends C14G2 {
    public final ConcurrentHashMap<Integer, NoticeResponse> LIZ = new ConcurrentHashMap<>();

    @Override // X.C14G2
    public final void LIZ(int i) {
        this.LIZ.remove(Integer.valueOf(i));
    }

    @Override // X.C14G2
    public final NoticeResponse LIZIZ(int i) {
        return this.LIZ.get(Integer.valueOf(i));
    }

    @Override // X.C14G2
    public final void LIZJ(int i, NoticeResponse data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.put(Integer.valueOf(i), data);
    }
}
