package X;

import com.bytedance.android.livesdk.crash.TombstoneProtos;
import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

/* renamed from: X.1Ihc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public interface InterfaceC2394451Ihc extends MessageOrBuilder {
    TombstoneProtos.Cause.DetailsCase getDetailsCase();

    String getHumanReadable();

    ByteString getHumanReadableBytes();

    TombstoneProtos.MemoryError getMemoryError();

    InterfaceC2394731Ii4 getMemoryErrorOrBuilder();

    boolean hasMemoryError();
}
