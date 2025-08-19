package X;

import com.bytedance.android.livesdk.crash.TombstoneProtos;
import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import java.util.List;

/* renamed from: X.1Ii1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public interface InterfaceC2394701Ii1 extends MessageOrBuilder {
    String getBacktraceNote(int i);

    ByteString getBacktraceNoteBytes(int i);

    int getBacktraceNoteCount();

    List<String> getBacktraceNoteList();

    TombstoneProtos.BacktraceFrame getCurrentBacktrace(int i);

    int getCurrentBacktraceCount();

    List<TombstoneProtos.BacktraceFrame> getCurrentBacktraceList();

    InterfaceC2394491Ihg getCurrentBacktraceOrBuilder(int i);

    List<? extends InterfaceC2394491Ihg> getCurrentBacktraceOrBuilderList();

    int getId();

    TombstoneProtos.MemoryDump getMemoryDump(int i);

    int getMemoryDumpCount();

    List<TombstoneProtos.MemoryDump> getMemoryDumpList();

    InterfaceC2394481Ihf getMemoryDumpOrBuilder(int i);

    List<? extends InterfaceC2394481Ihf> getMemoryDumpOrBuilderList();

    String getName();

    ByteString getNameBytes();

    long getPacEnabledKeys();

    TombstoneProtos.Register getRegisters(int i);

    int getRegistersCount();

    List<TombstoneProtos.Register> getRegistersList();

    InterfaceC2394711Ii2 getRegistersOrBuilder(int i);

    List<? extends InterfaceC2394711Ii2> getRegistersOrBuilderList();

    long getTaggedAddrCtrl();

    String getUnreadableElfFiles(int i);

    ByteString getUnreadableElfFilesBytes(int i);

    int getUnreadableElfFilesCount();

    List<String> getUnreadableElfFilesList();
}
