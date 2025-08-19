package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@ProtoMessage("webcast.api.feed.Banner.Item")
/* renamed from: X.0AHc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264250AHc implements C0B2E {

    @SerializedName("id")
    public long a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String b;

    @SerializedName("url_list")
    public List<String> c;

    @SerializedName("uri")
    public String d;

    @SerializedName("height")
    public int e;

    @SerializedName("width")
    public int f;

    @SerializedName("schema_url")
    public String g;

    @IgnoreProtoFieldCheck
    @SerializedName("text")
    public String h;

    @IgnoreProtoFieldCheck
    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String i;

    @SerializedName("avg_color")
    public String j;

    @SerializedName("banner_type")
    public int k;
    public ImageModel l;

    public final int LIZIZ() {
        return this.e;
    }

    public final String LIZLLL() {
        return this.g;
    }

    public final String LJ() {
        return this.h;
    }

    public final String LJFF() {
        return this.b;
    }

    public final int LJI() {
        return this.f;
    }

    @Override // X.C0B2E
    public final long getId() {
        return this.a;
    }

    @Override // X.C0B2E
    public final String getMixId() {
        return String.valueOf(this.a);
    }

    public final ImageModel LIZJ() {
        if (this.l == null && this.c != null && this.d != null) {
            this.l = new ImageModel(this.d, this.c);
        }
        return this.l;
    }

    public final boolean LIZ(C264250AHc c264250AHc) {
        if (this == c264250AHc) {
            return true;
        }
        if (c264250AHc == null || this.a != c264250AHc.a || !StringUtils.equal(this.b, c264250AHc.b) || !StringUtils.equal(this.d, c264250AHc.d) || !StringUtils.equal(this.g, c264250AHc.g) || !StringUtils.equal(this.h, c264250AHc.h) || this.f != c264250AHc.f || this.e != c264250AHc.e) {
            return false;
        }
        List<String> list = this.c;
        if (list == null) {
            if (c264250AHc.c != null) {
                return false;
            }
            if (c264250AHc.c == null) {
                return true;
            }
        } else if (c264250AHc.c == null) {
            return false;
        }
        if (list.size() != c264250AHc.c.size()) {
            return false;
        }
        for (int i = 0; i < this.c.size(); i++) {
            if (!StringUtils.equal(this.c.get(i), c264250AHc.c.get(i))) {
                return false;
            }
        }
        if (StringUtils.equal(this.i, c264250AHc.i)) {
            return true;
        }
        return false;
    }
}
