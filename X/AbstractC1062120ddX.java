package X;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0ddX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1062120ddX {
    public static final /* synthetic */ int LIZLLL = 0;
    public VideoCommentPageParam LIZ;
    public CommentRoot<?> LIZIZ;
    public User LIZJ;

    public abstract void LIZ(InterfaceC1062090ddU interfaceC1062090ddU);

    public abstract void LIZIZ(IBDXBridgeContext iBDXBridgeContext, CompletionBlock<Object> completionBlock);

    public abstract void LIZJ(IBDXBridgeContext iBDXBridgeContext, InterfaceC1062090ddU interfaceC1062090ddU, CompletionBlock<Object> completionBlock);
}
