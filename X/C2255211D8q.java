package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255211D8q {
    public final Context LIZ;
    public final Aweme LIZIZ;
    public String LIZJ;
    public LifecycleOwner LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public String LJI;
    public boolean LJII;
    public final Map<String, String> LJIIIIZZ;

    public C2255211D8q(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = aweme;
        this.LIZJ = "";
        this.LJ = true;
        this.LJIIIIZZ = new LinkedHashMap();
    }

    public final void LIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            this.LJIIIIZZ.put(key, str);
        }
    }
}
