package X;

import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.100f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192178100f extends XBizEvent.EditTemplateEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C192178100f(String creationId, boolean z, ArrayList ids) {
        super(creationId, ids, z, XBizEvent.EditTemplateEvent.FromType.ORIGINAL_CUTSAME);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(ids, "ids");
    }
}
