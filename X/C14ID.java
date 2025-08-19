package X;

import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.InsertBizType;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.InsertType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14ID, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C14ID {
    public final InsertBizType LIZ;
    public final Map<String, String> LIZIZ;

    public C14ID(InsertType insertType, InsertBizType insertBizType, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(insertType, "insertType");
        Intrinsics.checkNotNullParameter(insertBizType, "insertBizType");
        this.LIZ = insertBizType;
        this.LIZIZ = map;
    }
}
