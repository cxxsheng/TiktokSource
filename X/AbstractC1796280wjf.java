package X;

import android.content.Context;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0wjf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1796280wjf {
    public final Context LIZ;
    public final JSONObject LIZIZ;

    public int LIZJ() {
        return 4;
    }

    public int LIZLLL() {
        return 1;
    }

    public final String LJFF() {
        String strOptString = this.LIZIZ.optString("image", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(IMAGE, \"\")");
        return strOptString;
    }

    public final int LIZ() {
        return (int) UIUtils.dip2Px(this.LIZ, this.LIZIZ.optInt("borderRadius", LIZJ()));
    }

    public final float LIZIZ() {
        return UIUtils.dip2Px(this.LIZ, this.LIZIZ.optInt("borderWidth", LIZLLL()));
    }

    public final int LJ() {
        return (int) UIUtils.dip2Px(this.LIZ, this.LIZIZ.optInt("height", -1));
    }

    public final int LJI() {
        return (int) UIUtils.dip2Px(this.LIZ, this.LIZIZ.optInt("left", -1));
    }

    public final int LJIIIIZZ() {
        return (int) UIUtils.dip2Px(this.LIZ, this.LIZIZ.optInt("top", -1));
    }

    public final int LJIIIZ() {
        return (int) UIUtils.dip2Px(this.LIZ, this.LIZIZ.optInt("width", -1));
    }

    public final int LJII() {
        String strOptString = this.LIZIZ.optString("textAlign", "center");
        if (Intrinsics.areEqual(strOptString, "right")) {
            return 5;
        }
        if (Intrinsics.areEqual(strOptString, "left")) {
            return 3;
        }
        return 17;
    }

    public AbstractC1796280wjf(Context context, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.LIZ = context;
        this.LIZIZ = jsonObject;
    }
}
