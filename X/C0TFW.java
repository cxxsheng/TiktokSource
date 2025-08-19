package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0TFW, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TFW {
    public static final void LIZ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        if (aweme != null && aweme.isMultiImage()) {
            eventMapBuilder.appendParam("content_type", "multi_photo");
        }
    }
}
