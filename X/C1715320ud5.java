package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ud5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715320ud5 {
    public static final List<InterfaceC1715310ud4> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1715310ud4[]{new InterfaceC1715310ud4() { // from class: X.0ud6
        @Override // X.InterfaceC1715310ud4
        public final boolean LIZ(Message message) {
            Intrinsics.checkNotNullParameter(message, "message");
            if (message.getMsgType() == 7) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC1715310ud4
        public final C1716730ufM LIZIZ(Message message) {
            TextContent textContent;
            Intrinsics.checkNotNullParameter(message, "message");
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            if (!(baseContentLIZ instanceof TextContent) || (textContent = (TextContent) baseContentLIZ) == null) {
                return null;
            }
            return new C1716730ufM(textContent.getText(), textContent.getRichTextInfos());
        }

        @Override // X.InterfaceC1715310ud4
        public final BaseContent LIZJ(Message message, String content, List<C1717130ug0> list) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(content, "content");
            TextContent textContentObtain = TextContent.obtain(content, 700, C1717520ugd.LIZ(message.getConversationId(), list));
            Intrinsics.checkNotNullExpressionValue(textContentObtain, "obtain(...)");
            return textContentObtain;
        }
    }, new InterfaceC1715310ud4() { // from class: X.0ud7
        @Override // X.InterfaceC1715310ud4
        public final boolean LIZ(Message message) {
            Intrinsics.checkNotNullParameter(message, "message");
            if (message.getMsgType() == 83) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC1715310ud4
        public final C1716730ufM LIZIZ(Message message) {
            RefContent refContent;
            Intrinsics.checkNotNullParameter(message, "message");
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            if (!(baseContentLIZ instanceof RefContent) || (refContent = (RefContent) baseContentLIZ) == null) {
                return null;
            }
            return new C1716730ufM(refContent.getText(), refContent.getRichTextInfos());
        }

        @Override // X.InterfaceC1715310ud4
        public final BaseContent LIZJ(Message message, String content, List<C1717130ug0> list) {
            RefContent refContent;
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(content, "content");
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            if (!(baseContentLIZ instanceof RefContent) || (refContent = (RefContent) baseContentLIZ) == null) {
                return null;
            }
            return RefContent.Companion.copy(refContent, content, refContent.getSceneType(), C1717520ugd.LIZ(message.getConversationId(), list));
        }
    }});

    public static C1716730ufM LIZ(Message message) {
        Object next;
        Intrinsics.checkNotNullParameter(message, "message");
        Iterator<T> it = LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC1715310ud4) next).LIZ(message)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1715310ud4 interfaceC1715310ud4 = (InterfaceC1715310ud4) next;
        if (interfaceC1715310ud4 == null) {
            return null;
        }
        return interfaceC1715310ud4.LIZIZ(message);
    }
}
