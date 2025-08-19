package X;

import com.ss.android.ugc.aweme.services.composer.editor.ClipCreateParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tmi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761170Tmi {
    public static final int LIZ(ClipCreateParams clipCreateParams) {
        Intrinsics.checkNotNullParameter(clipCreateParams, "<this>");
        if (clipCreateParams instanceof C767050TwC) {
            return ((C767050TwC) clipCreateParams).d;
        }
        if (clipCreateParams instanceof C767060TwD) {
            return ((C767060TwD) clipCreateParams).h;
        }
        throw new IllegalArgumentException("unsupported composer type");
    }

    public static final int LIZIZ(ClipCreateParams clipCreateParams) {
        Intrinsics.checkNotNullParameter(clipCreateParams, "<this>");
        if (clipCreateParams instanceof C767050TwC) {
            return ((C767050TwC) clipCreateParams).c;
        }
        if (clipCreateParams instanceof C767060TwD) {
            return ((C767060TwD) clipCreateParams).g;
        }
        throw new IllegalArgumentException("unsupported composer type");
    }
}
