package X;

import com.bytedance.android.livesdk.crash.TombstoneProtos;
import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

/* renamed from: X.1Ihf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public interface InterfaceC2394481Ihf extends MessageOrBuilder {
    TombstoneProtos.ArmMTEMetadata getArmMteMetadata();

    InterfaceC2394471Ihe getArmMteMetadataOrBuilder();

    long getBeginAddress();

    String getMappingName();

    ByteString getMappingNameBytes();

    ByteString getMemory();

    TombstoneProtos.MemoryDump.MetadataCase getMetadataCase();

    String getRegisterName();

    ByteString getRegisterNameBytes();

    boolean hasArmMteMetadata();
}
