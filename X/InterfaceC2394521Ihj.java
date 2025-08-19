package X;

import com.bytedance.android.livesdk.crash.TombstoneProtos;
import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

/* renamed from: X.1Ihj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public interface InterfaceC2394521Ihj extends MessageOrBuilder {
    int getCode();

    String getCodeName();

    ByteString getCodeNameBytes();

    long getFaultAddress();

    TombstoneProtos.MemoryDump getFaultAdjacentMetadata();

    InterfaceC2394481Ihf getFaultAdjacentMetadataOrBuilder();

    boolean getHasFaultAddress();

    boolean getHasSender();

    String getName();

    ByteString getNameBytes();

    int getNumber();

    int getSenderPid();

    int getSenderUid();

    boolean hasFaultAdjacentMetadata();
}
