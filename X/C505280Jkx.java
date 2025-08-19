package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jkx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505280Jkx {
    public static final AVMusic LIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Serializable serializableExtra = intent.getSerializableExtra("extra_images_chosen_music");
        if (serializableExtra instanceof AVMusic) {
            return (AVMusic) serializableExtra;
        }
        return null;
    }

    public static final List<C0KNM> LIZIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Serializable serializableExtra = intent.getSerializableExtra("key.poicomment.image.edited.result");
        if (serializableExtra instanceof List) {
            return (List) serializableExtra;
        }
        return null;
    }

    public static final BaseShortVideoContext LIZJ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Object serializableExtra = intent.getSerializableExtra("key.poicomment.video.result");
        if (serializableExtra instanceof BaseShortVideoContext) {
            return (BaseShortVideoContext) serializableExtra;
        }
        return null;
    }
}
