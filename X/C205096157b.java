package X;

import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.157b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205096157b implements InterfaceC1834650xjY {
    public final EventJsonBuilder LIZ;

    @Override // X.C15EJ
    public final Object LIZ() {
        return this.LIZ;
    }

    public final JSONObject LJJIIZI() {
        return this.LIZ.build();
    }

    public C205096157b(EventJsonBuilder eventJsonBuilder) {
        this.LIZ = eventJsonBuilder;
    }

    public final C205096157b LJJIIJZLJL(Long l) {
        this.LIZ.addValuePair("duration", l);
        return this;
    }

    public final C205096157b LJIILIIL(Boolean bool, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.addValuePair(key, bool);
        return this;
    }

    public final C205096157b LJIILLIIL(Integer num, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.addValuePair(key, num);
        return this;
    }

    public final C205096157b LJJIIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.addValuePair(key, str);
        return this;
    }
}
