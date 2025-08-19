package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538350q1e {
    public final Context LIZ;
    public final Uri LIZIZ;
    public final String LIZJ;
    public CommonLifecycle LIZLLL;
    public Bundle LJ;

    public final HybridCard LIZ() {
        Bundle bundle = this.LJ;
        if (bundle == null) {
            bundle = new Bundle();
            bundle.putString("biz_key", this.LIZJ);
        } else {
            bundle.putString("biz_key", this.LIZJ);
        }
        return Annie.LIZJ(this.LIZ, this.LIZIZ, this.LIZLLL, bundle);
    }

    public C1538350q1e(Context context, Uri uri, String bizKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        this.LIZ = context;
        this.LIZIZ = uri;
        this.LIZJ = bizKey;
    }
}
