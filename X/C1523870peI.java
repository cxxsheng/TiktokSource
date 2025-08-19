package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.api.params.BaseAspectParams;
import com.bytedance.ies.argus.bean.ArgusFeId;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.ies.argus.util.CommonUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URI;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS207S1100000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0peI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523870peI extends BaseAspectParams<C1524050pea> implements InterfaceC1523310pdO {
    public static final List<String> LJIILJJIL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"about", "bytedance"});
    public final Map<String, String> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Lazy LJFF;
    public final String LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public long LJIIJ;
    public String LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;

    public C1523870peI() {
        throw null;
    }

    @Override // X.InterfaceC1523310pdO
    public final long LIZ() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.ies.argus.api.params.BaseAspectParams
    public final AbstractC1523690pe0 LJI() {
        return new C1524050pea();
    }

    public final boolean LJIIIZ() {
        return ((Boolean) this.LJIIL.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1523310pdO
    public final String LIZIZ() {
        String strLJII;
        C1524050pea c1524050pea = (C1524050pea) ((AbstractC1523690pe0) this.LIZ.getValue());
        if (c1524050pea == null || (strLJII = c1524050pea.LJII()) == null) {
            return this.LIZJ;
        }
        return strLJII;
    }

    public final String LJII() {
        if (Intrinsics.areEqual(LIZIZ(), this.LIZJ)) {
            return (String) this.LJFF.getValue();
        }
        CommonUtils commonUtils = CommonUtils.LIZ;
        String url = LIZIZ();
        commonUtils.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        String strLIZIZ = CommonUtils.LIZIZ(url);
        if (strLIZIZ != null) {
            commonUtils.getClass();
            return CommonUtils.LIZLLL(strLIZIZ);
        }
        return null;
    }

    public final String LJIIIIZZ() {
        String str;
        if (Intrinsics.areEqual(this.LJIIJJI, "unset")) {
            if (this.LJII) {
                if (LJIIIZ()) {
                    str = "sec_link_page";
                } else if (new C1523850peG().LIZ(this.LIZJ, this.LJ, (String) this.LJFF.getValue())) {
                    str = "white_inner";
                } else {
                    str = "grey_inner";
                }
            } else {
                str = "jump";
            }
            this.LJIIJJI = str;
        }
        return this.LJIIJJI;
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZJ(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (JSONObject) this.LJIILIIL.getValue();
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZLLL(ArgusVerifyAction action) {
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObject = (JSONObject) this.LJIILIIL.getValue();
        C03BY.LIZIZ("url_host", this.LJ, jSONObject);
        C03BY.LIZIZ("url_protocol", this.LJI, jSONObject);
        Map<String, String> map = this.LIZIZ;
        if (map != null) {
            setKeySet = map.keySet();
        } else {
            setKeySet = null;
        }
        C03BY.LIZIZ("header_keys", setKeySet, jSONObject);
        C03BY.LIZIZ("is_entry", Boolean.valueOf(this.LJIIIZ), jSONObject);
        C03BY.LIZIZ("is_inner_host", Boolean.valueOf(Intrinsics.areEqual(LJIIIIZZ(), "white_inner")), jSONObject);
        C03BY.LIZIZ("url_risk_type", LJIIIIZZ(), jSONObject);
        return jSONObject;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // X.AbstractC1524090pee
    public final Object LJ(String key) {
        String strLJI;
        Intrinsics.checkNotNullParameter(key, "key");
        switch (key.hashCode()) {
            case -1418483864:
                if (key.equals("url_protocol")) {
                    return this.LJI;
                }
                return null;
            case -1166331866:
                if (key.equals("is_inner_host")) {
                    return Boolean.valueOf(Intrinsics.areEqual(LJIIIIZZ(), "white_inner"));
                }
                return null;
            case -970525064:
                if (key.equals("url_host")) {
                    return this.LJ;
                }
                return null;
            case 116079:
                if (key.equals("url")) {
                    return LIZIZ();
                }
                return null;
            case 111636765:
                if (key.equals("is_entry")) {
                    return Boolean.valueOf(this.LJIIIZ);
                }
                return null;
            case 134432730:
                if (key.equals("url_risk_type")) {
                    return LJIIIIZZ();
                }
                return null;
            case 294466741:
                if (key.equals("sec_link_scene")) {
                    C1524050pea c1524050pea = (C1524050pea) ((AbstractC1523690pe0) this.LIZ.getValue());
                    if (c1524050pea != null && (strLJI = c1524050pea.LJI()) != null) {
                        return strLJI;
                    }
                    return this.LIZLLL;
                }
                return null;
            case 795307910:
                if (key.equals("headers")) {
                    return this.LIZIZ;
                }
                return null;
            default:
                return null;
        }
    }

    public C1523870peI(String url, String str, Map map, int i) {
        map = (i & 128) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZIZ = map;
        this.LIZJ = url;
        this.LIZLLL = str;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 163));
        this.LJIIJ = ArgusFeId.UNSET.getLongValue();
        this.LJIIJJI = "unset";
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 162));
        try {
            Iterator<String> it = LJIILJJIL.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (StringsKt__StringsJVMKt.startsWith$default(url, it.next(), false, 2, null)) {
                    this.LJIIIIZZ = true;
                    break;
                }
            }
            if (this.LJIIIIZZ) {
                this.LJIIJJI = "ignore_protocol";
            } else {
                URI uri = new URI(url);
                this.LJ = uri.getHost();
                this.LJI = uri.getScheme();
                uri.getPath();
                if (uri.getScheme() == null || Intrinsics.areEqual(uri.getScheme(), "http") || Intrinsics.areEqual(uri.getScheme(), "https")) {
                    this.LJII = true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.api.par2.WebLoadUrlParams", "<i", "java/lang/Exception", ProfileManager.VERSION);
            if (StringsKt__StringsJVMKt.startsWith$default(url, "http", false, 2, null)) {
                this.LJII = true;
            } else {
                this.LJIIJJI = "parse_error";
            }
        }
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS207S1100000_31(this, str, 13));
    }
}
