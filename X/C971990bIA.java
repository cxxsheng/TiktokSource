package X;

import android.graphics.Bitmap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bIA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C971990bIA extends AbstractC1004080c7v {
    public final List<Pair<String, Bitmap>> LJ;

    @Override // X.AbstractC1004080c7v
    public final String LIZ(int i) {
        return this.LJ.get(i).getFirst();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C971990bIA(String str, String str2, String title, List configs) {
        super(str, str2, title);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(configs, "configs");
        this.LJ = configs;
    }
}
