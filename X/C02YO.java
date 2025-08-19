package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02YO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02YO {

    @SerializedName("disk_cache")
    public final String LIZ;

    @SerializedName("backup_disk_cache_map")
    public Map<String, String> LIZIZ;

    @SerializedName("enter_from_to_backup_disk_cache_map")
    public Map<String, String> LIZJ;

    @SerializedName("biz_tags")
    public final List<String> LIZLLL;

    @SerializedName("scene_tags")
    public final List<String> LJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LJFF;

    @SerializedName("pattern")
    public final String LJI;

    public final Map<String, String> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final void LJ(Map<String, String> map) {
        this.LIZIZ = map;
    }

    public final String LIZJ(String str, String str2) {
        Set<Map.Entry<String, String>> setEntrySet;
        Object next;
        String str3;
        String str4;
        if (str == null && str2 == null) {
            return this.LIZ;
        }
        Map<String, String> map = this.LIZIZ;
        if (map != null && str != null && (str4 = map.get(str)) != null) {
            return str4;
        }
        Map<String, String> map2 = this.LIZJ;
        if (map2 != null && str2 != null && (setEntrySet = map2.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) ((Map.Entry) next).getKey(), false, 2, (Object) null)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry != null && (str3 = (String) entry.getValue()) != null) {
                return str3;
            }
        }
        return this.LIZ;
    }

    public final boolean LIZLLL(String str, String str2, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        List<String> list = this.LIZLLL;
        if (list != null && !list.isEmpty() && (str == null || !this.LIZLLL.contains(str))) {
            return false;
        }
        List<String> list2 = this.LJ;
        if (list2 != null && !list2.isEmpty() && (str2 == null || !this.LJ.contains(str2))) {
            return false;
        }
        String str3 = this.LJFF;
        if (str3 != null && !StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) str3, false, 2, (Object) null)) {
            return false;
        }
        if (this.LJI == null || Regex.find$default(new Regex(this.LJI), url, 0, 2, null) != null) {
            return true;
        }
        return false;
    }
}
