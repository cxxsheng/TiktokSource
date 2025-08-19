package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.onecard.model.ImOneCardViewContent;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MX6, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MX6 extends C577040MdP<ImOneCardViewContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MX6(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C0MX7(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 88) {
            ImOneCardViewContent imOneCardViewContent = (ImOneCardViewContent) CommonExtKt.LJJJZ(eachMsg, ImOneCardViewContent.class, true);
            boolean zLIZIZ = C1709480uTf.LIZIZ(imOneCardViewContent);
            if (!zLIZIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("one card not supported this Message to Show, with message id(");
                sb.append(eachMsg.getMsgId());
                sb.append("), sender(");
                sb.append(eachMsg.getSender());
                sb.append("), type(");
                String schema = null;
                if (imOneCardViewContent != null) {
                    numValueOf = Integer.valueOf(imOneCardViewContent.getType());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(") schema(");
                if (imOneCardViewContent != null) {
                    schema = imOneCardViewContent.getSchema();
                }
                sb.append(schema);
                sb.append(')');
                IMLog.LIZJ(StringBuilderCache.release(sb));
            }
            return zLIZIZ;
        }
        return false;
    }
}
