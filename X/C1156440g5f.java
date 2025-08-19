package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.forest.model.PreloadConfig;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156440g5f {

    @SerializedName("enable_forest_preload_by_router")
    public boolean LIZ;

    @SerializedName("enable_forest_preload_by_taskpage")
    public boolean LIZIZ;

    @SerializedName("enable_prefetch_by_router")
    public boolean LIZJ;

    @SerializedName("enable_prefetch_by_taskpage")
    public boolean LIZLLL;

    @SerializedName("enable_forest_preload_feed_ready")
    public boolean LJ;

    @SerializedName("enable_forest_preload_app_settings_update")
    public boolean LJFF;

    @SerializedName("preload_config")
    public List<C1156510g5m> LJI;

    @SerializedName("prefetch_config")
    public List<String> LJII;

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LIZ;
    }

    public final boolean LJII() {
        return this.LIZIZ;
    }

    public final List<C1156510g5m> LJIIIIZZ() {
        return this.LJI;
    }

    public final boolean LIZ(String str) {
        List<String> list;
        if (CollectionUtils.isEmpty(this.LJII) || (list = this.LJII) == null || !list.contains(str)) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ(String str) {
        String strLIZIZ;
        String path;
        List<C1156510g5m> list = this.LJI;
        if (list == null) {
            return false;
        }
        for (C1156510g5m c1156510g5m : list) {
            if (c1156510g5m != null) {
                C1156530g5o c1156530g5oLIZLLL = c1156510g5m.LIZLLL();
                String strLIZIZ2 = null;
                if (c1156530g5oLIZLLL != null) {
                    strLIZIZ = c1156530g5oLIZLLL.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                if (!TextUtils.isEmpty(strLIZIZ)) {
                    C1156530g5o c1156530g5oLIZLLL2 = c1156510g5m.LIZLLL();
                    if (c1156530g5oLIZLLL2 != null) {
                        strLIZIZ2 = c1156530g5oLIZLLL2.LIZIZ();
                    }
                    Uri uri = Uri.parse(strLIZIZ2);
                    Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(it.mainResource?.url)");
                    path = uri.getPath();
                } else {
                    path = "";
                }
                if (TextUtils.equals(path, str) && (Intrinsics.areEqual(c1156510g5m.LJFF(), "common") || Intrinsics.areEqual(c1156510g5m.LJFF(), "all"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final PreloadConfig LJIIIZ(String str) {
        String strLIZIZ;
        String path;
        String strLIZIZ2;
        List<C1156510g5m> list = this.LJI;
        if (list != null) {
            for (C1156510g5m c1156510g5m : list) {
                if (c1156510g5m != null) {
                    C1156530g5o c1156530g5oLIZLLL = c1156510g5m.LIZLLL();
                    if (c1156530g5oLIZLLL != null) {
                        strLIZIZ = c1156530g5oLIZLLL.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    if (!TextUtils.isEmpty(strLIZIZ)) {
                        C1156530g5o c1156530g5oLIZLLL2 = c1156510g5m.LIZLLL();
                        if (c1156530g5oLIZLLL2 != null) {
                            strLIZIZ2 = c1156530g5oLIZLLL2.LIZIZ();
                        } else {
                            strLIZIZ2 = null;
                        }
                        Uri uri = Uri.parse(strLIZIZ2);
                        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(it.mainResource?.url)");
                        path = uri.getPath();
                    } else {
                        path = "";
                    }
                    if (TextUtils.equals(path, str)) {
                        c1156510g5m.LIZ();
                        return c1156510g5m.LJII;
                    }
                }
            }
        }
        return null;
    }
}
