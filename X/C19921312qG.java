package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12qG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19921312qG {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("max_lines")
    public final int LIZIZ;

    @SerializedName("sub_items")
    public final List<C1BBZ> LIZJ;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final List<C1BBZ> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C19921312qG() {
        this("", UserPublishActiveness.INVALID_VALUE, CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19921312qG(String title, int i, List<? extends C1BBZ> subItems) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subItems, "subItems");
        this.LIZ = title;
        this.LIZIZ = i;
        this.LIZJ = subItems;
    }
}
