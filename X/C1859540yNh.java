package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yNh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859540yNh extends ContentState {

    @SerializedName("hint_types")
    public final List<Integer> LIZJ;

    public final List<Integer> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1859540yNh(String text, List<? extends AbstractC1860890yPs> descriptionSpan, List<Integer> hintTypes) {
        super(text, descriptionSpan);
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(descriptionSpan, "descriptionSpan");
        Intrinsics.checkNotNullParameter(hintTypes, "hintTypes");
        this.LIZJ = hintTypes;
    }
}
