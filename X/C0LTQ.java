package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0LTQ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LTQ {

    @SerializedName("aweme_list")
    public final List<Aweme> LIZ;

    public final List<Aweme> LIZ() {
        return this.LIZ;
    }

    public C0LTQ() {
        this(new ArrayList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0LTQ(List<? extends Aweme> list) {
        this.LIZ = list;
    }
}
