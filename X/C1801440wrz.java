package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0wrz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801440wrz implements Cloneable {
    public String a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int j;
    public int k;
    public String f = "#000000";
    public String g = "#000000";
    public String h = "center";
    public String i = "#000000";
    public int l = 16;

    /* renamed from: m, reason: collision with root package name */
    public int f3755m = 40;

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C1801440wrz clone() {
        C1801440wrz c1801440wrz;
        try {
            c1801440wrz = (C1801440wrz) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.gam.gam158", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            c1801440wrz = new C1801440wrz();
        }
        c1801440wrz.a = this.a;
        c1801440wrz.b = this.b;
        c1801440wrz.c = this.c;
        c1801440wrz.d = this.d;
        c1801440wrz.e = this.e;
        c1801440wrz.f = this.f;
        c1801440wrz.g = this.g;
        c1801440wrz.h = this.h;
        c1801440wrz.i = this.i;
        c1801440wrz.j = this.j;
        c1801440wrz.k = this.k;
        c1801440wrz.l = this.l;
        c1801440wrz.f3755m = this.f3755m;
        return c1801440wrz;
    }

    public final byte LIZIZ(C1801440wrz c1801440wrz) {
        byte b;
        if (!TextUtils.equals(this.a, c1801440wrz.a)) {
            b = (byte) 1;
        } else {
            b = 0;
        }
        if (this.b != c1801440wrz.b || this.c != c1801440wrz.c || this.d != c1801440wrz.d || this.e != c1801440wrz.e) {
            b = (byte) (b | 2);
        }
        Object[] objArr = {this.f, this.g, this.h, this.i, Integer.valueOf(this.j), Integer.valueOf(this.k), Integer.valueOf(this.l), Integer.valueOf(this.f3755m)};
        Object[] objArr2 = {c1801440wrz.f, c1801440wrz.g, c1801440wrz.h, c1801440wrz.i, Integer.valueOf(c1801440wrz.j), Integer.valueOf(c1801440wrz.k), Integer.valueOf(c1801440wrz.l), Integer.valueOf(c1801440wrz.f3755m)};
        int i = 0;
        while (Objects.equals(objArr[i], objArr2[i])) {
            i++;
            if (i >= 8) {
                return b;
            }
        }
        return (byte) (b | 4);
    }

    public static C1801440wrz LIZJ(C1801440wrz c1801440wrz, Context context, String str, JSONObject jSONObject) {
        if (c1801440wrz == null) {
            c1801440wrz = new C1801440wrz();
        }
        if (!TextUtils.isEmpty(str)) {
            c1801440wrz.a = str;
        }
        if (jSONObject == null) {
            return c1801440wrz;
        }
        c1801440wrz.b = (int) UIUtils.dip2Px(context, jSONObject.optInt("left", c1801440wrz.b));
        c1801440wrz.c = (int) UIUtils.dip2Px(context, jSONObject.optInt("top", c1801440wrz.c));
        c1801440wrz.d = (int) UIUtils.dip2Px(context, jSONObject.optInt("width", c1801440wrz.d));
        c1801440wrz.e = (int) UIUtils.dip2Px(context, jSONObject.optInt("height", c1801440wrz.e));
        c1801440wrz.f = jSONObject.optString("backgroundColor", c1801440wrz.f);
        c1801440wrz.g = jSONObject.optString("borderColor", c1801440wrz.g);
        c1801440wrz.j = (int) UIUtils.dip2Px(context, jSONObject.optInt("borderWidth", c1801440wrz.j));
        c1801440wrz.k = (int) UIUtils.dip2Px(context, jSONObject.optInt("borderRadius", c1801440wrz.k));
        c1801440wrz.h = jSONObject.optString("textAlign", c1801440wrz.h);
        c1801440wrz.l = jSONObject.optInt("fontSize", c1801440wrz.l);
        c1801440wrz.f3755m = (int) UIUtils.dip2Px(context, jSONObject.optInt("lineHeight", c1801440wrz.f3755m));
        c1801440wrz.i = jSONObject.optString("textColor", c1801440wrz.i);
        return c1801440wrz;
    }
}
