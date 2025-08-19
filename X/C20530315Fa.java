package X;

import com.ss.android.ugc.aweme.im.compatible.LegacyPushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.aweme.im.service.service.IImInnerPushService;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Fa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20530315Fa implements IImInnerPushService {
    @Override // com.ss.android.ugc.aweme.im.service.service.IImInnerPushService
    public final ImHintDialogFragment LJJIIJ(C1351240l9r fragment, PushGuideMessage pushGuideMessage) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(pushGuideMessage, "pushGuideMessage");
        return LegacyPushGuideManager.LIZIZ(fragment, "personal_homepage", pushGuideMessage, true);
    }
}
