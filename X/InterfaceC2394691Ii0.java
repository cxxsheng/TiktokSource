package X;

import com.bytedance.android.livesdk.crash.TombstoneProtos;
import com.google.protobuf.MessageOrBuilder;
import java.util.List;

/* renamed from: X.1Ii0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public interface InterfaceC2394691Ii0 extends MessageOrBuilder {
    long getAddress();

    TombstoneProtos.BacktraceFrame getAllocationBacktrace(int i);

    int getAllocationBacktraceCount();

    List<TombstoneProtos.BacktraceFrame> getAllocationBacktraceList();

    InterfaceC2394491Ihg getAllocationBacktraceOrBuilder(int i);

    List<? extends InterfaceC2394491Ihg> getAllocationBacktraceOrBuilderList();

    long getAllocationTid();

    TombstoneProtos.BacktraceFrame getDeallocationBacktrace(int i);

    int getDeallocationBacktraceCount();

    List<TombstoneProtos.BacktraceFrame> getDeallocationBacktraceList();

    InterfaceC2394491Ihg getDeallocationBacktraceOrBuilder(int i);

    List<? extends InterfaceC2394491Ihg> getDeallocationBacktraceOrBuilderList();

    long getDeallocationTid();

    long getSize();
}
