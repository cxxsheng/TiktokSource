package X;

import X.C1745390vPa;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.format.rips.publish.FormatBottomMsgPublishConfig$1;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709620uTt implements InterfaceC1709380uTV {
    public final InterfaceC1728110uxi a;
    public final Function4<View, SessionInfo, String, List<Message>, Boolean> b;

    public C1709620uTt() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1709620uTt)) {
            return false;
        }
        C1709620uTt c1709620uTt = (C1709620uTt) obj;
        return Intrinsics.areEqual(this.a, c1709620uTt.a) && Intrinsics.areEqual(this.b, c1709620uTt.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Function4<View, SessionInfo, String, List<Message>, Boolean> function4 = this.b;
        return iHashCode + (function4 == null ? 0 : function4.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatBottomMsgPublishConfig(ripsContext=");
        sb.append(this.a);
        sb.append(", onPublishClick=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a.LJI();
    }

    public C1709620uTt(InterfaceC1728110uxi ripsContext) {
        FormatBottomMsgPublishConfig$1 formatBottomMsgPublishConfig$1 = (FormatBottomMsgPublishConfig$1) new Function4<View, SessionInfo, String, List<? extends Message>, Boolean>() { // from class: com.ss.android.ugc.aweme.im.format.rips.publish.FormatBottomMsgPublishConfig$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Boolean invoke(View view, SessionInfo sessionInfo, String str, List<? extends Message> list) {
                String str2;
                View view2 = view;
                SessionInfo sessionInfo2 = sessionInfo;
                String conversationId = str;
                List<? extends Message> msgList = list;
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(sessionInfo2, "sessionInfo");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(msgList, "msgList");
                List<Integer> list2 = C1745390vPa.LIZ;
                if (sessionInfo2.getLoadingByHalfScreen()) {
                    str2 = "chat_half";
                } else {
                    str2 = "chat";
                }
                C1745390vPa.LIZIZ(null, sessionInfo2, msgList, str2, "long_press_publish", MapsKt__MapsKt.emptyMap());
                return Boolean.TRUE;
            }
        };
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.a = ripsContext;
        this.b = formatBottomMsgPublishConfig$1;
    }
}
