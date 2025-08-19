package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC560930LsW {
    public abstract HashSet<String> LIZIZ();

    public abstract HashSet<Conversation> LIZJ(List<? extends Conversation> list);

    public final void LIZ(Conversation conversation, String newLabel) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(newLabel, "newLabel");
        IMModuleTag iMModuleTag = IMModuleTag.SERVICE_CONTAINER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addLabel(cid=");
        sb.append(conversation.getConversationId());
        sb.append("):before:");
        sb.append(conversation.getLabelSet());
        sb.append(",newLabel:");
        sb.append(newLabel);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Iterator<String> it = LIZIZ().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            conversation.getLabelSet().remove(next);
        }
        conversation.getLabelSet().add(newLabel);
        IMModuleTag iMModuleTag2 = IMModuleTag.SERVICE_CONTAINER;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addLabel(cid=");
        sb2.append(conversation.getConversationId());
        sb2.append("):after:");
        sb2.append(conversation.getLabelSet());
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
    }
}
