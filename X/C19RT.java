package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19RT, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19RT {
    public static final FragmentActivity LIZ(MensaContext mensaContext) {
        Intrinsics.checkNotNullParameter(mensaContext, "<this>");
        return mensaContext.getQContext().activity();
    }

    public static final Aweme LIZIZ(MensaContext mensaContext) {
        Intrinsics.checkNotNullParameter(mensaContext, "<this>");
        return mensaContext.getMParams().LIZ;
    }

    public static final FragmentActivity LIZJ(MensaContext mensaContext) {
        Intrinsics.checkNotNullParameter(mensaContext, "<this>");
        return mensaContext.getQContext().activity();
    }

    public static final ScrollMentionTextView LIZLLL(MensaContext mensaContext) {
        Intrinsics.checkNotNullParameter(mensaContext, "<this>");
        return mensaContext.getMParams().LIZIZ.LIZ;
    }

    public static final C19SL LJFF(MensaContext mensaContext) {
        Intrinsics.checkNotNullParameter(mensaContext, "<this>");
        return mensaContext.getMParams().LIZIZ;
    }

    public static final String LJ(MensaContext mensaContext) {
        String eventType;
        Intrinsics.checkNotNullParameter(mensaContext, "<this>");
        VideoItemParams videoItemParams = mensaContext.getMParams().LIZJ;
        if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
            return "";
        }
        return eventType;
    }
}
