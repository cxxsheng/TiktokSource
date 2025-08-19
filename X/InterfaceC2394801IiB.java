package X;

import com.bytedance.android.livesdk.crash.TombstoneProtos;
import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import java.util.List;
import java.util.Map;

/* renamed from: X.1IiB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public interface InterfaceC2394801IiB extends MessageOrBuilder {
    boolean containsGuestThreads(int i);

    boolean containsThreads(int i);

    String getAbortMessage();

    ByteString getAbortMessageBytes();

    TombstoneProtos.Architecture getArch();

    int getArchValue();

    String getBuildFingerprint();

    ByteString getBuildFingerprintBytes();

    TombstoneProtos.Cause getCauses(int i);

    int getCausesCount();

    List<TombstoneProtos.Cause> getCausesList();

    InterfaceC2394451Ihc getCausesOrBuilder(int i);

    List<? extends InterfaceC2394451Ihc> getCausesOrBuilderList();

    String getCommandLine(int i);

    ByteString getCommandLineBytes(int i);

    int getCommandLineCount();

    List<String> getCommandLineList();

    TombstoneProtos.CrashDetail getCrashDetails(int i);

    int getCrashDetailsCount();

    List<TombstoneProtos.CrashDetail> getCrashDetailsList();

    InterfaceC2394501Ihh getCrashDetailsOrBuilder(int i);

    List<? extends InterfaceC2394501Ihh> getCrashDetailsOrBuilderList();

    TombstoneProtos.Architecture getGuestArch();

    int getGuestArchValue();

    Map<Integer, TombstoneProtos.Thread> getGuestThreads();

    int getGuestThreadsCount();

    Map<Integer, TombstoneProtos.Thread> getGuestThreadsMap();

    TombstoneProtos.Thread getGuestThreadsOrDefault(int i, TombstoneProtos.Thread thread);

    TombstoneProtos.Thread getGuestThreadsOrThrow(int i);

    boolean getHasBeen16KbMode();

    TombstoneProtos.LogBuffer getLogBuffers(int i);

    int getLogBuffersCount();

    List<TombstoneProtos.LogBuffer> getLogBuffersList();

    InterfaceC2394531Ihk getLogBuffersOrBuilder(int i);

    List<? extends InterfaceC2394531Ihk> getLogBuffersOrBuilderList();

    TombstoneProtos.MemoryMapping getMemoryMappings(int i);

    int getMemoryMappingsCount();

    List<TombstoneProtos.MemoryMapping> getMemoryMappingsList();

    InterfaceC2394781Ii9 getMemoryMappingsOrBuilder(int i);

    List<? extends InterfaceC2394781Ii9> getMemoryMappingsOrBuilderList();

    TombstoneProtos.FD getOpenFds(int i);

    int getOpenFdsCount();

    List<TombstoneProtos.FD> getOpenFdsList();

    InterfaceC2394511Ihi getOpenFdsOrBuilder(int i);

    List<? extends InterfaceC2394511Ihi> getOpenFdsOrBuilderList();

    int getPageSize();

    int getPid();

    int getProcessUptime();

    String getRevision();

    ByteString getRevisionBytes();

    String getSelinuxLabel();

    ByteString getSelinuxLabelBytes();

    TombstoneProtos.Signal getSignalInfo();

    InterfaceC2394521Ihj getSignalInfoOrBuilder();

    Map<Integer, TombstoneProtos.Thread> getThreads();

    int getThreadsCount();

    Map<Integer, TombstoneProtos.Thread> getThreadsMap();

    TombstoneProtos.Thread getThreadsOrDefault(int i, TombstoneProtos.Thread thread);

    TombstoneProtos.Thread getThreadsOrThrow(int i);

    int getTid();

    String getTimestamp();

    ByteString getTimestampBytes();

    int getUid();

    boolean hasSignalInfo();
}
