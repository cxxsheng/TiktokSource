package X;

import com.bytedance.android.livesdk.crash.TombstoneProtos;
import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import java.util.List;

/* renamed from: X.1Ihk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public interface InterfaceC2394531Ihk extends MessageOrBuilder {
    TombstoneProtos.LogMessage getLogs(int i);

    int getLogsCount();

    List<TombstoneProtos.LogMessage> getLogsList();

    InterfaceC2394461Ihd getLogsOrBuilder(int i);

    List<? extends InterfaceC2394461Ihd> getLogsOrBuilderList();

    String getName();

    ByteString getNameBytes();
}
