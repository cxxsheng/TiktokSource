package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1C1c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227771C1c {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final List<String> LIZIZ;
    public String LIZJ;
    public Long LIZLLL;

    public C2227771C1c(String playtype, String name, String iconurl, JSONObject _rawJson_, List userreceiveguide) {
        Intrinsics.checkNotNullParameter(playtype, "playtype");
        Intrinsics.checkNotNullParameter(userreceiveguide, "userreceiveguide");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(iconurl, "iconurl");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.LIZ = playtype;
        this.LIZIZ = userreceiveguide;
    }
}
