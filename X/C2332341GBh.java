package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1GBh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2332341GBh {
    public C2332381GBl LIZJ;
    public C1G1A LIZLLL;
    public InterfaceC1508420pFN<JsonObject> LJ;
    public boolean LJFF;
    public Map<String, ?> LJIIIIZZ;
    public String LIZ = "";
    public String LIZIZ = "";
    public boolean LJI = true;
    public String LJII = "";

    public final C1GC2 LIZ() {
        Uri uri;
        Uri uri2;
        String scheme;
        String encodedAuthority;
        List<String> listEmptyList;
        String path;
        if (!Settings.LIZ().LJIJJ() || TextUtils.isEmpty(this.LIZIZ)) {
            return null;
        }
        if (!TextUtils.isEmpty(this.LIZ)) {
            uri = Uri.parse(this.LIZ);
        } else {
            uri = this.LIZJ.LJI;
        }
        if (!this.LIZIZ.startsWith("javascript:")) {
            String str = this.LIZIZ;
            if (str != null && (uri2 = Uri.parse(str)) != null) {
                List<String> it = uri2.getPathSegments();
                Intrinsics.checkNotNullExpressionValue(it, "it");
                if (!(!it.isEmpty()) || (((scheme = uri2.getScheme()) == null && (uri == null || (scheme = uri.getScheme()) == null)) || ((encodedAuthority = uri2.getEncodedAuthority()) == null && (uri == null || (encodedAuthority = uri.getEncodedAuthority()) == null)))) {
                    return null;
                }
                if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.first((List) it), ".")) {
                    if (uri == null || (listEmptyList = uri.getPathSegments()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (uri == null || (path = uri.getPath()) == null) {
                        path = "";
                    }
                    if (!StringsKt__StringsKt.endsWith$default((CharSequence) path, '/', false, 2, (Object) null)) {
                        listEmptyList = CollectionsKt___CollectionsKt.dropLast(listEmptyList, 1);
                    }
                    it = CollectionsKt___CollectionsKt.plus((Collection) listEmptyList, (Iterable) CollectionsKt___CollectionsKt.drop(it, 1));
                }
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(it, "/", null, null, 0, null, null, 62, null);
                Uri.Builder builder = new Uri.Builder();
                builder.scheme(scheme);
                builder.encodedAuthority(encodedAuthority);
                builder.encodedQuery(uri2.getEncodedQuery());
                builder.path(strJoinToString$default);
                Uri uriBuild = builder.build();
                if (uriBuild != null) {
                    this.LIZIZ = uriBuild.toString();
                }
            }
            return null;
        }
        C2332381GBl c2332381GBl = this.LIZJ;
        if (c2332381GBl == null) {
            return null;
        }
        C1G1A c1g1a = this.LIZLLL;
        if (c1g1a == null) {
            c1g1a = c2332381GBl.LJIIJ;
        }
        C1GCT c1gct = new C1GCT(PiaMethod.Scope.Worker, c2332381GBl, c2332381GBl.LJIIIIZZ);
        C2332381GBl c2332381GBl2 = this.LIZJ;
        try {
            return new C1GC2(c2332381GBl2, this.LJII, this.LIZIZ, uri, c1g1a, c1gct, c2332381GBl2.LJIIJJI, this.LJ, this.LJFF, this.LJI, this.LJIIIIZZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.wo.Worker$CreateParams$Builder", "bu", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
