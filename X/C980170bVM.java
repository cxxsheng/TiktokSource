package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bVM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980170bVM {
    public final Context LIZ;
    public final String LIZIZ;
    public NearbyPageType LIZJ;
    public String LIZLLL;
    public ViewGroup LJ;
    public Boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public JSONObject LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public Integer LJIIJJI;

    public final void LIZ(boolean z) {
        this.LJFF = Boolean.valueOf(z);
    }

    public C980170bVM(Context context, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = context;
        this.LIZIZ = schema;
    }
}
