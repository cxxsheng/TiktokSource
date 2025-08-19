package X;

import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentEntry;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig;
import java.util.Map;

/* renamed from: X.0qzW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1575470qzW {
    boolean LIZ(CommentFlowContext commentFlowContext);

    CommentInputConfig LIZIZ(CommentFlowContext commentFlowContext);

    void LIZJ(CommentFlowContext commentFlowContext);

    void LIZLLL(CommentFlowContext commentFlowContext);

    CommentFlowContext LJ(CommentEntry commentEntry, OpenInputSource openInputSource, Map<Object, ? extends Object> map);

    void LJFF(CommentFlowContext commentFlowContext);

    void destroy();

    String getName();
}
