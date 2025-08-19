package X;

import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.utils.IImHandler;
import java.util.List;

/* renamed from: X.14kY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20395514kY {
    void H1(IImHandler iImHandler);

    void L(RequestItem requestItem);

    void LLLLJ(List<Long> list);

    void clear();

    void release();

    void z(Response response, TraceStruct traceStruct);
}
