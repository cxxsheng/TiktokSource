package X;

import android.graphics.drawable.Drawable;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rAB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582080rAB extends C1596980rYD {
    public final FusionEmoji f;
    public final int g;

    @Override // X.C1596980rYD, com.bytedance.android.live.core.widget.text.ILiveSpan
    public final int LIZ() {
        return 5;
    }

    @Override // X.C1596980rYD, com.bytedance.android.live.core.widget.text.ILiveSpan
    public final String getDesc() {
        String str = this.f.e;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String LIZIZ() {
        String strJoinToString$default;
        List<String> list = this.f.h;
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, "", null, null, 0, null, null, 62, null)) == null) {
            return getDesc();
        }
        return strJoinToString$default;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1582080rAB(Drawable spanDrawable, FusionEmoji fusionEmoji, int i, int i2) {
        super(i, i2, spanDrawable);
        Intrinsics.checkNotNullParameter(spanDrawable, "spanDrawable");
        Intrinsics.checkNotNullParameter(fusionEmoji, "fusionEmoji");
        this.f = fusionEmoji;
        this.g = 1;
    }
}
