package X;

import com.ss.ugc.android.editor.base.network.RequestType;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12NK, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12NK {
    public final String LIZ;
    public RequestType LIZIZ;
    public HashMap<String, Object> LIZJ;
    public final HashMap<String, String> LIZLLL;
    public final HashMap<String, String> LJ;
    public final ArrayList<C344901Fk> LJFF;

    public C12NK(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = RequestType.GET;
        this.LIZLLL = new HashMap<>();
        this.LJ = new HashMap<>();
        this.LJFF = new ArrayList<>();
    }
}
