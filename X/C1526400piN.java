package X;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.bullet.service.schema.IParam;
import com.bytedance.ies.bullet.service.schema.ISchemaMonitor;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.schema.SchemaMonitorEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0piN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526400piN implements ISchemaMutableData {
    public final ISchemaMonitor LIZ;
    public Bundle LIZIZ;
    public final Uri LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public final boolean LJI;
    public final Map<String, String> LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public final Map<String, Long> LJIIJ;
    public final Map<String, String> LJIIJJI;
    public long LJIIL;
    public final Map<String, String> LJIILIIL;
    public final Map<String, Integer> LJIILJJIL;
    public final Map<String, String> LJIILL;

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaData
    public final Bundle getBundle() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaData
    public final long getConvertEndTimeStamp() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaData
    public final String getFragment() {
        return this.LJFF;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaData
    public final Uri getOriginUrl() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaData
    public final long getParseTimeStamp() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaData
    public final String getPath() {
        return this.LJ;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaData
    public final Map<String, String> getQueryItems() {
        return this.LJIILL;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaData
    public final String getScheme() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaData
    public final String getHost() {
        String str = this.LJ;
        if (str != null) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null);
            if (iIndexOf$default != -1) {
                String strSubstring = str.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
            return str;
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaData
    public final boolean isWeb() {
        String str;
        if (Intrinsics.areEqual(this.LIZLLL, "http") || Intrinsics.areEqual(this.LIZLLL, "https") || ((str = this.LJ) != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "reactnative", false, 2, (Object) null))) {
            return true;
        }
        String str2 = this.LJ;
        if (str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "webview", false, 2, (Object) null)) {
            return true;
        }
        return false;
    }

    public final void LJ() {
        Map<String, String> mapMapOf;
        this.LJIIIZ = System.currentTimeMillis();
        if (this.LJIIJJI.isEmpty()) {
            mapMapOf = null;
        } else {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry entry : ((LinkedHashMap) this.LJIIJJI).entrySet()) {
                sb.append((String) entry.getKey());
                sb.append(',');
                sb2.append((String) entry.getValue());
                sb2.append(',');
            }
            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("error_converter_names", sb.toString()), TuplesKt.to("error_converter_msg", sb2.toString()));
        }
        this.LIZ.report(SchemaMonitorEvent.CONVERT, this, this.LJII, mapMapOf, this.LJIIJ);
        ((LinkedHashMap) this.LJIIJJI).clear();
        ((LinkedHashMap) this.LJIIJ).clear();
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaData
    public final Uri getUrl() {
        String str = this.LIZLLL;
        if (str != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("://");
            sb.append(this.LJ);
            boolean z = true;
            if (!this.LJIILL.isEmpty()) {
                sb.append('?');
                for (Map.Entry entry : ((LinkedHashMap) this.LJIILL).entrySet()) {
                    if (z) {
                        z = false;
                    } else {
                        sb.append('&');
                    }
                    sb.append((String) entry.getKey());
                    sb.append('=');
                    sb.append(Uri.encode((String) entry.getValue()));
                }
            }
            String str2 = this.LJFF;
            if (str2 != null) {
                sb.append('#');
                sb.append(str2);
            }
            Uri uri = Uri.parse(sb.toString());
            if (uri != null) {
                return uri;
            }
        }
        Uri EMPTY = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        return EMPTY;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaMutableData
    public final void setPath(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LJ = path;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaMutableData
    public final void setScheme(String scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        this.LIZLLL = scheme;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaMutableData
    public final void LIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Bundle bundle2 = this.LIZIZ;
        if (bundle2 == null) {
            this.LIZIZ = bundle;
        } else {
            bundle2.putAll(bundle);
        }
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaMutableData
    public final void removeParam(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJIILL.remove(key);
    }

    public final void LIZLLL(boolean z) {
        this.LJIIJ.put("parse_duration", Long.valueOf(System.currentTimeMillis() - this.LJIIIIZZ));
        if (z) {
            this.LJIIJJI.put("parse_error", "invalid url");
            LJ();
        }
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaMutableData
    public final void LIZIZ(Uri uri) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, '?', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return;
        }
        int i = iIndexOf$default + 1;
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) string, '#', i, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            strSubstring = string.substring(i, string.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = string.substring(i, iIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        Iterator it = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new char[]{'&'}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new char[]{'='}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 2) {
                String strDecode = Uri.decode((String) listSplit$default.get(0));
                String strDecode2 = Uri.decode((String) listSplit$default.get(1));
                if (strDecode != null && strDecode2 != null && ((LinkedHashMap) this.LJIILL).get(strDecode) == null) {
                    this.LJIILL.put(strDecode, strDecode2);
                }
            }
        }
    }

    public final void LIZJ(String name) {
        Map<String, String> mapMapOf;
        Intrinsics.checkNotNullParameter(name, "name");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIIL;
        Map<String, String> mapPlus = MapsKt__MapsKt.plus(this.LJII, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("model_name", name)));
        if (this.LJIILIIL.isEmpty()) {
            mapMapOf = null;
        } else {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry entry : ((LinkedHashMap) this.LJIILIIL).entrySet()) {
                sb.append((String) entry.getKey());
                sb.append(',');
                sb2.append((String) entry.getValue());
                sb2.append(',');
            }
            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("error_param_names", sb.toString()), TuplesKt.to("error_param_msg", sb2.toString()));
        }
        if (!this.LJI) {
            this.LIZ.report(SchemaMonitorEvent.GENERATE, this, mapPlus, mapMapOf, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis))));
        }
        ((LinkedHashMap) this.LJIILIIL).clear();
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaMutableData
    public final void addParam(String key, IParam value, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (z || ((LinkedHashMap) this.LJIILL).get(key) == null) {
            this.LJIILL.put(key, value.valueToString());
        }
    }

    public C1526400piN(Uri uri, ISchemaMonitor schemaMonitor, boolean z) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaMonitor, "schemaMonitor");
        this.LIZ = schemaMonitor;
        this.LIZJ = uri;
        this.LJII = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", uri.toString()));
        this.LJIIJ = new LinkedHashMap();
        this.LJIIJJI = new LinkedHashMap();
        this.LJIILIIL = new LinkedHashMap();
        this.LJIILJJIL = new LinkedHashMap();
        this.LJIILL = new LinkedHashMap();
        this.LJI = z;
    }
}
