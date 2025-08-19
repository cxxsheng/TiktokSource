package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JBE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JBE {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    public C0JBE(String appname, String icon, String scopename, JSONObject _rawJson_, String corpname, String corptype, String corpcode, String apptype, String licence) {
        Intrinsics.checkNotNullParameter(appname, "appname");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(scopename, "scopename");
        Intrinsics.checkNotNullParameter(corpname, "corpname");
        Intrinsics.checkNotNullParameter(corptype, "corptype");
        Intrinsics.checkNotNullParameter(corpcode, "corpcode");
        Intrinsics.checkNotNullParameter(apptype, "apptype");
        Intrinsics.checkNotNullParameter(licence, "licence");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.LIZ = appname;
        this.LIZIZ = icon;
        this.LIZJ = scopename;
        this.LIZLLL = corpname;
        this.LJ = corptype;
        this.LJFF = corpcode;
        this.LJI = apptype;
        this.LJII = licence;
    }
}
