package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AOR, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AOR extends XBizEvent.CoreEvent {
    public final String LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1AOR(CreationData creation, String str) {
        Intrinsics.checkNotNullParameter(creation, "creation");
        String creationId = creation.getEditContextModel().getCreationId();
        super(creationId == null ? "none" : creationId, creation, XBizEvent.CoreEvent.FromPage.PUBLISH_END);
        this.LJ = str;
    }
}
