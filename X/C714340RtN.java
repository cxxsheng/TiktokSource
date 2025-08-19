package X;

import android.content.Intent;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RtN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714340RtN {
    @JvmStatic
    public static PublishPageAnimation LIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Parcelable parcelableExtra = intent.getParcelableExtra("key_publish_publish_page_anim");
        if (parcelableExtra instanceof PublishPageAnimation) {
            return (PublishPageAnimation) parcelableExtra;
        }
        return null;
    }

    @JvmStatic
    public static PublishPageAnimation LIZIZ(Intent intent, PublishPageAnimation defaultAnim) {
        PublishPageAnimation publishPageAnimation;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(defaultAnim, "defaultAnim");
        Parcelable parcelableExtra = intent.getParcelableExtra("key_publish_publish_page_anim");
        if ((parcelableExtra instanceof PublishPageAnimation) && (publishPageAnimation = (PublishPageAnimation) parcelableExtra) != null) {
            return publishPageAnimation;
        }
        return defaultAnim;
    }
}
