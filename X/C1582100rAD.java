package X;

import android.graphics.drawable.Drawable;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rAD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582100rAD extends C1596980rYD {
    public final IActivityEmoji f;

    @Override // X.C1596980rYD, com.bytedance.android.live.core.widget.text.ILiveSpan
    public final int LIZ() {
        return 3;
    }

    @Override // X.C1596980rYD, com.bytedance.android.live.core.widget.text.ILiveSpan
    public final String getDesc() {
        String name = this.f.getName();
        if (name == null) {
            return "";
        }
        return name;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1582100rAD(Drawable spanDrawable, IActivityEmoji activityEmoji, int i, int i2) {
        super(i, i2, spanDrawable);
        Intrinsics.checkNotNullParameter(spanDrawable, "spanDrawable");
        Intrinsics.checkNotNullParameter(activityEmoji, "activityEmoji");
        this.f = activityEmoji;
    }
}
