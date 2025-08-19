package X;

import com.bytedance.timon.protobuf.model.TimonAction;
import com.bytedance.timon.protobuf.model.TimonLog;
import com.google.protobuf.MessageOrBuilder;
import java.util.List;

/* renamed from: X.1HX8, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1HX8 extends MessageOrBuilder {
    TimonAction getActions(int i);

    int getActionsCount();

    List<TimonAction> getActionsList();

    InterfaceC19518111Hs getActionsOrBuilder(int i);

    List<? extends InterfaceC19518111Hs> getActionsOrBuilderList();

    TimonLog getLogs(int i);

    int getLogsCount();

    List<TimonLog> getLogsList();

    InterfaceC19518211Ht getLogsOrBuilder(int i);

    List<? extends InterfaceC19518211Ht> getLogsOrBuilderList();

    int getStackTree(int i);

    int getStackTreeCount();

    List<Integer> getStackTreeList();
}
