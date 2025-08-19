package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import com.ss.android.ugc.aweme.lazydata.LazyDataManager;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F0o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304071F0o extends LazyDataBase {

    @SerializedName("switch")
    public final int LIZ;

    @SerializedName("config_detail_dict")
    public final Map<Integer, C2304091F0q> LIZIZ = MapsKt__MapsKt.emptyMap();

    @SerializedName("default_standard")
    public final C2304091F0q LIZJ = new C2304091F0q();

    @SerializedName("enable_minor_code_report_to_app_monitor")
    public final int LIZLLL = 1;

    @SerializedName("enable_alog_upload")
    public final int LJ;

    public final int LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "enable_alog_upload", this, Integer.valueOf(this.LJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJ;
        this.LJ = iIntValue;
        return iIntValue;
    }

    public final int LIZJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "enable_minor_code_report_to_app_monitor", this, Integer.valueOf(this.LIZLLL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZLLL;
        this.LIZLLL = iIntValue;
        return iIntValue;
    }

    public final int LJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "switch", this, Integer.valueOf(this.LIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZ;
        this.LIZ = iIntValue;
        return iIntValue;
    }

    public final C2304091F0q LIZ() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LIZJ, "default_standard");
        return this.LIZJ;
    }

    public final Map<Integer, C2304091F0q> LIZLLL() {
        boolean z;
        Map<Integer, C2304091F0q> map = this.LIZIZ;
        final Class<Integer> cls = Integer.class;
        final Class<C2304091F0q> cls2 = C2304091F0q.class;
        String lazyDataKey = getLazyDataKey();
        if (lazyDataKey != null && lazyDataKey.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && getLazyDataInitializedMarkMap() != null && !Intrinsics.areEqual(getLazyDataInitializedMarkMap().get("config_detail_dict"), Boolean.TRUE)) {
            new StringBuilder();
            String strC = O.C(getLazyDataKey(), "-config_detail_dict");
            ConcurrentHashMap<String, Pair<Keva, Keva>> concurrentHashMap = LazyDataManager.LIZ;
            Keva kevaLIZJ = LazyDataManager.LIZJ(getLazyDataRootKey());
            new StringBuilder();
            String string = kevaLIZJ.getString(O.C(strC, "-string"), null);
            if (string != null) {
                try {
                    map = (Map) new Gson().fromJson(string, new ParameterizedType() { // from class: X.1057
                        @Override // java.lang.reflect.ParameterizedType
                        public final Type getOwnerType() {
                            return null;
                        }

                        @Override // java.lang.reflect.ParameterizedType
                        public final Type getRawType() {
                            return Map.class;
                        }

                        @Override // java.lang.reflect.ParameterizedType
                        public final Type[] getActualTypeArguments() {
                            return new Type[]{cls, cls2};
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lazydata.GetValueProxy", "getMapValue", "java/lang/Exception", ProfileManager.VERSION);
                }
                getLazyDataInitializedMarkMap().put("config_detail_dict", Boolean.TRUE);
            }
        }
        this.LIZIZ = map;
        return map;
    }
}
