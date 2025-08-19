package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0wKS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780650wKS {
    public final String LIZ;
    public final Object LIZIZ;
    public final int LIZJ;
    public boolean LIZLLL;
    public final int LJ;
    public final List<C1780650wKS> LJFF;

    public C1780650wKS(int i, Object content, String key) {
        int i2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = key;
        this.LIZIZ = content;
        this.LIZJ = i;
        if ((content instanceof JSONObject) && ((JSONObject) content).names() != null && ((JSONObject) content).names().length() != 0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        this.LJ = i2;
        this.LJFF = new ArrayList();
    }
}
