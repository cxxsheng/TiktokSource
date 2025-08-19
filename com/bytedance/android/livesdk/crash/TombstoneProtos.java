package com.bytedance.android.livesdk.crash;

import X.C2394831IiE;
import X.C2394861IiH;
import X.C2394871IiI;
import X.C2396041IkB;
import X.C2396051IkC;
import X.C2396061IkD;
import X.C2396071IkE;
import X.C2396091IkG;
import X.C2396101IkH;
import X.C2396111IkI;
import X.C2396121IkJ;
import X.C2396131IkK;
import X.C2396141IkL;
import X.C2396151IkM;
import X.C2396181IkP;
import X.C2396191IkQ;
import X.C2396201IkR;
import X.C2396211IkS;
import X.InterfaceC2394451Ihc;
import X.InterfaceC2394461Ihd;
import X.InterfaceC2394471Ihe;
import X.InterfaceC2394481Ihf;
import X.InterfaceC2394491Ihg;
import X.InterfaceC2394501Ihh;
import X.InterfaceC2394511Ihi;
import X.InterfaceC2394521Ihj;
import X.InterfaceC2394531Ihk;
import X.InterfaceC2394691Ii0;
import X.InterfaceC2394701Ii1;
import X.InterfaceC2394711Ii2;
import X.InterfaceC2394731Ii4;
import X.InterfaceC2394781Ii9;
import X.InterfaceC2394801IiB;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.livesdk.crash.TombstoneProtos;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.LazyStringList;
import com.google.protobuf.MapEntry;
import com.google.protobuf.MapField;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.UnknownFieldSet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes50.dex */
public final class TombstoneProtos {
    public static final Descriptors.Descriptor LIZ;
    public static final GeneratedMessageV3.FieldAccessorTable LIZIZ;
    public static final Descriptors.Descriptor LIZJ;
    public static final GeneratedMessageV3.FieldAccessorTable LIZLLL;
    public static final Descriptors.Descriptor LJ;
    public static final Descriptors.Descriptor LJFF;
    public static final Descriptors.Descriptor LJI;
    public static final GeneratedMessageV3.FieldAccessorTable LJII;
    public static final Descriptors.Descriptor LJIIIIZZ;
    public static final GeneratedMessageV3.FieldAccessorTable LJIIIZ;
    public static final Descriptors.Descriptor LJIIJ;
    public static final GeneratedMessageV3.FieldAccessorTable LJIIJJI;
    public static final Descriptors.Descriptor LJIIL;
    public static final GeneratedMessageV3.FieldAccessorTable LJIILIIL;
    public static final Descriptors.Descriptor LJIILJJIL;
    public static final GeneratedMessageV3.FieldAccessorTable LJIILL;
    public static final Descriptors.Descriptor LJIILLIIL;
    public static final GeneratedMessageV3.FieldAccessorTable LJIIZILJ;
    public static final Descriptors.Descriptor LJIJ;
    public static final GeneratedMessageV3.FieldAccessorTable LJIJI;
    public static final Descriptors.Descriptor LJIJJ;
    public static final GeneratedMessageV3.FieldAccessorTable LJIJJLI;
    public static final Descriptors.Descriptor LJIL;
    public static final GeneratedMessageV3.FieldAccessorTable LJJ;
    public static final Descriptors.Descriptor LJJI;
    public static final GeneratedMessageV3.FieldAccessorTable LJJIFFI;
    public static final Descriptors.Descriptor LJJII;
    public static final GeneratedMessageV3.FieldAccessorTable LJJIII;
    public static final Descriptors.Descriptor LJJIIJ;
    public static final GeneratedMessageV3.FieldAccessorTable LJJIIJZLJL;
    public static final Descriptors.Descriptor LJJIIZ;
    public static final GeneratedMessageV3.FieldAccessorTable LJJIIZI;
    public static Descriptors.FileDescriptor LJJIJ;

    public static final class Cause extends GeneratedMessageV3 implements InterfaceC2394451Ihc {
        public static final Cause DEFAULT_INSTANCE = new Cause();
        public static final Parser<Cause> PARSER = new AbstractParser<Cause>() { // from class: X.1IjX
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TombstoneProtos.Cause(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public int detailsCase_;
        public Object details_;
        public volatile Object humanReadable_;
        public byte memoizedIsInitialized;

        public enum DetailsCase implements Internal.EnumLite {
            MEMORY_ERROR(2),
            DETAILS_NOT_SET(0);

            public final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public int getNumber() {
                return this.value;
            }

            public static DetailsCase valueOf(int i) {
                return forNumber(i);
            }

            public static DetailsCase forNumber(int i) {
                if (i != 0) {
                    if (i != 2) {
                        return null;
                    }
                    return MEMORY_ERROR;
                }
                return DETAILS_NOT_SET;
            }

            DetailsCase(int i) {
                this.value = i;
            }
        }

        public static Cause getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TombstoneProtos.LJIIL;
        }

        public static Parser<Cause> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public Cause getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<Cause> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static Cause parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static Cause parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static C2396071IkE newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // X.InterfaceC2394451Ihc
        public DetailsCase getDetailsCase() {
            return DetailsCase.forNumber(this.detailsCase_);
        }

        public Cause() {
            this.memoizedIsInitialized = (byte) -1;
            this.humanReadable_ = "";
        }

        @Override // X.InterfaceC2394451Ihc
        public MemoryError getMemoryError() {
            if (this.detailsCase_ == 2) {
                return (MemoryError) this.details_;
            }
            return MemoryError.getDefaultInstance();
        }

        @Override // X.InterfaceC2394451Ihc
        public InterfaceC2394731Ii4 getMemoryErrorOrBuilder() {
            if (this.detailsCase_ == 2) {
                return (MemoryError) this.details_;
            }
            return MemoryError.getDefaultInstance();
        }

        @Override // X.InterfaceC2394451Ihc
        public boolean hasMemoryError() {
            if (this.detailsCase_ == 2) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJIILIIL;
            fieldAccessorTable.ensureFieldAccessorsInitialized(Cause.class, C2396071IkE.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // X.InterfaceC2394451Ihc
        public String getHumanReadable() {
            Object obj = this.humanReadable_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.humanReadable_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394451Ihc
        public ByteString getHumanReadableBytes() {
            Object obj = this.humanReadable_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.humanReadable_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396071IkE toBuilder() {
            C2394831IiE c2394831IiE = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396071IkE();
            }
            C2396071IkE c2396071IkE = new C2396071IkE();
            c2396071IkE.mergeFrom(this);
            return c2396071IkE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            if (!getHumanReadableBytes().isEmpty()) {
                iComputeMessageSize = 0 + GeneratedMessageV3.computeStringSize(1, this.humanReadable_);
            }
            if (this.detailsCase_ == 2) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, (AbstractMessageLite) this.details_);
            }
            int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getHumanReadable().hashCode();
            if (this.detailsCase_ == 2) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getMemoryError().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396071IkE newBuilderForType() {
            return newBuilder();
        }

        public static C2396071IkE newBuilder(Cause cause) {
            C2396071IkE builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(cause);
            return builder;
        }

        public Cause(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Cause parseDelimitedFrom(InputStream inputStream) {
            return (Cause) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getHumanReadableBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.humanReadable_);
            }
            if (this.detailsCase_ == 2) {
                codedOutputStream.writeMessage(2, (AbstractMessageLite) this.details_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Cause)) {
                return super.equals(obj);
            }
            Cause cause = (Cause) obj;
            if (!getHumanReadable().equals(cause.getHumanReadable()) || !getDetailsCase().equals(cause.getDetailsCase())) {
                return false;
            }
            if ((this.detailsCase_ != 2 || getMemoryError().equals(cause.getMemoryError())) && this.unknownFields.equals(cause.unknownFields)) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396071IkE newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396071IkE(builderParent);
        }

        public static Cause parseFrom(InputStream inputStream) {
            return (Cause) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Cause parseFrom(CodedInputStream codedInputStream) {
            return (Cause) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Cause parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Cause parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Cause) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Cause parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Cause parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Cause) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Cause parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Cause) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Cause parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public Cause(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            C2396041IkB builder;
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                while (true) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag == 0) {
                                    break;
                                }
                                if (tag != 10) {
                                    if (tag != 18) {
                                        if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                            break;
                                        }
                                    } else {
                                        if (this.detailsCase_ == 2) {
                                            builder = ((MemoryError) this.details_).toBuilder();
                                        } else {
                                            builder = null;
                                        }
                                        MessageLite message = codedInputStream.readMessage(MemoryError.parser(), extensionRegistryLite);
                                        this.details_ = message;
                                        if (builder != null) {
                                            builder.mergeFrom((MemoryError) message);
                                            this.details_ = builder.buildPartial();
                                        }
                                        this.detailsCase_ = 2;
                                    }
                                } else {
                                    this.humanReadable_ = codedInputStream.readString();
                                }
                            } catch (InvalidProtocolBufferException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom9", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                                e.setUnfinishedMessage(this);
                                throw e;
                            }
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.tom9", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static Cause parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }
    }

    public static final class MemoryDump extends GeneratedMessageV3 implements InterfaceC2394481Ihf {
        public static final MemoryDump DEFAULT_INSTANCE = new MemoryDump();
        public static final Parser<MemoryDump> PARSER = new AbstractParser<MemoryDump>() { // from class: X.1Ijm
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TombstoneProtos.MemoryDump(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public long beginAddress_;
        public volatile Object mappingName_;
        public byte memoizedIsInitialized;
        public ByteString memory_;
        public int metadataCase_;
        public Object metadata_;
        public volatile Object registerName_;

        public enum MetadataCase implements Internal.EnumLite {
            ARM_MTE_METADATA(6),
            METADATA_NOT_SET(0);

            public final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public int getNumber() {
                return this.value;
            }

            public static MetadataCase valueOf(int i) {
                return forNumber(i);
            }

            public static MetadataCase forNumber(int i) {
                if (i != 0) {
                    if (i != 6) {
                        return null;
                    }
                    return ARM_MTE_METADATA;
                }
                return METADATA_NOT_SET;
            }

            MetadataCase(int i) {
                this.value = i;
            }
        }

        public static MemoryDump getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TombstoneProtos.LJIL;
        }

        public static Parser<MemoryDump> parser() {
            return PARSER;
        }

        @Override // X.InterfaceC2394481Ihf
        public long getBeginAddress() {
            return this.beginAddress_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public MemoryDump getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394481Ihf
        public ByteString getMemory() {
            return this.memory_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<MemoryDump> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static MemoryDump parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MemoryDump parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static C2396141IkL newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // X.InterfaceC2394481Ihf
        public MetadataCase getMetadataCase() {
            return MetadataCase.forNumber(this.metadataCase_);
        }

        @Override // X.InterfaceC2394481Ihf
        public ArmMTEMetadata getArmMteMetadata() {
            if (this.metadataCase_ == 6) {
                return (ArmMTEMetadata) this.metadata_;
            }
            return ArmMTEMetadata.getDefaultInstance();
        }

        @Override // X.InterfaceC2394481Ihf
        public InterfaceC2394471Ihe getArmMteMetadataOrBuilder() {
            if (this.metadataCase_ == 6) {
                return (ArmMTEMetadata) this.metadata_;
            }
            return ArmMTEMetadata.getDefaultInstance();
        }

        @Override // X.InterfaceC2394481Ihf
        public boolean hasArmMteMetadata() {
            if (this.metadataCase_ == 6) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJJ;
            fieldAccessorTable.ensureFieldAccessorsInitialized(MemoryDump.class, C2396141IkL.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public MemoryDump() {
            this.memoizedIsInitialized = (byte) -1;
            this.registerName_ = "";
            this.mappingName_ = "";
            this.memory_ = ByteString.EMPTY;
        }

        @Override // X.InterfaceC2394481Ihf
        public String getMappingName() {
            Object obj = this.mappingName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.mappingName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394481Ihf
        public ByteString getMappingNameBytes() {
            Object obj = this.mappingName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.mappingName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394481Ihf
        public String getRegisterName() {
            Object obj = this.registerName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.registerName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394481Ihf
        public ByteString getRegisterNameBytes() {
            Object obj = this.registerName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.registerName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396141IkL toBuilder() {
            C2394831IiE c2394831IiE = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396141IkL();
            }
            C2396141IkL c2396141IkL = new C2396141IkL();
            c2396141IkL.mergeFrom(this);
            return c2396141IkL;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396141IkL newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            if (!getRegisterNameBytes().isEmpty()) {
                iComputeMessageSize = 0 + GeneratedMessageV3.computeStringSize(1, this.registerName_);
            }
            if (!getMappingNameBytes().isEmpty()) {
                iComputeMessageSize += GeneratedMessageV3.computeStringSize(2, this.mappingName_);
            }
            long j = this.beginAddress_;
            if (j != 0) {
                iComputeMessageSize += CodedOutputStream.computeUInt64Size(3, j);
            }
            if (!this.memory_.isEmpty()) {
                iComputeMessageSize += CodedOutputStream.computeBytesSize(4, this.memory_);
            }
            if (this.metadataCase_ == 6) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(6, (AbstractMessageLite) this.metadata_);
            }
            int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getRegisterName().hashCode()) * 37) + 2) * 53) + getMappingName().hashCode()) * 37) + 3) * 53) + Internal.hashLong(getBeginAddress())) * 37) + 4) * 53) + getMemory().hashCode();
            if (this.metadataCase_ == 6) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + getArmMteMetadata().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public MemoryDump(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396141IkL newBuilder(MemoryDump memoryDump) {
            C2396141IkL builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(memoryDump);
            return builder;
        }

        public static MemoryDump parseDelimitedFrom(InputStream inputStream) {
            return (MemoryDump) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MemoryDump parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static MemoryDump parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static MemoryDump parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static MemoryDump parseFrom(InputStream inputStream) {
            return (MemoryDump) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MemoryDump)) {
                return super.equals(obj);
            }
            MemoryDump memoryDump = (MemoryDump) obj;
            if (!getRegisterName().equals(memoryDump.getRegisterName()) || !getMappingName().equals(memoryDump.getMappingName()) || getBeginAddress() != memoryDump.getBeginAddress() || !getMemory().equals(memoryDump.getMemory()) || !getMetadataCase().equals(memoryDump.getMetadataCase())) {
                return false;
            }
            if ((this.metadataCase_ != 6 || getArmMteMetadata().equals(memoryDump.getArmMteMetadata())) && this.unknownFields.equals(memoryDump.unknownFields)) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396141IkL newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396141IkL(builderParent);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getRegisterNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.registerName_);
            }
            if (!getMappingNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.mappingName_);
            }
            long j = this.beginAddress_;
            if (j != 0) {
                codedOutputStream.writeUInt64(3, j);
            }
            if (!this.memory_.isEmpty()) {
                codedOutputStream.writeBytes(4, this.memory_);
            }
            if (this.metadataCase_ == 6) {
                codedOutputStream.writeMessage(6, (AbstractMessageLite) this.metadata_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static MemoryDump parseFrom(CodedInputStream codedInputStream) {
            return (MemoryDump) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MemoryDump parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (MemoryDump) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public MemoryDump(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            C2396151IkM builder;
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                while (true) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0) {
                                break;
                            }
                            if (tag != 10) {
                                if (tag != 18) {
                                    if (tag != 24) {
                                        if (tag != 34) {
                                            if (tag != 50) {
                                                if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                                    break;
                                                }
                                            } else {
                                                if (this.metadataCase_ == 6) {
                                                    builder = ((ArmMTEMetadata) this.metadata_).toBuilder();
                                                } else {
                                                    builder = null;
                                                }
                                                MessageLite message = codedInputStream.readMessage(ArmMTEMetadata.parser(), extensionRegistryLite);
                                                this.metadata_ = message;
                                                if (builder != null) {
                                                    builder.mergeFrom((ArmMTEMetadata) message);
                                                    this.metadata_ = builder.buildPartial();
                                                }
                                                this.metadataCase_ = 6;
                                            }
                                        } else {
                                            this.memory_ = codedInputStream.readBytes();
                                        }
                                    } else {
                                        this.beginAddress_ = codedInputStream.readUInt64();
                                    }
                                } else {
                                    this.mappingName_ = codedInputStream.readString();
                                }
                            } else {
                                this.registerName_ = codedInputStream.readString();
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom3", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.tom3", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static MemoryDump parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (MemoryDump) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MemoryDump parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (MemoryDump) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static MemoryDump parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }
    }

    public static final class MemoryError extends GeneratedMessageV3 implements InterfaceC2394731Ii4 {
        public static final MemoryError DEFAULT_INSTANCE = new MemoryError();
        public static final Parser<MemoryError> PARSER = new AbstractParser<MemoryError>() { // from class: X.1Ijv
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TombstoneProtos.MemoryError(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public int locationCase_;
        public Object location_;
        public byte memoizedIsInitialized;
        public int tool_;
        public int type_;

        public enum LocationCase implements Internal.EnumLite {
            HEAP(3),
            LOCATION_NOT_SET(0);

            public final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public int getNumber() {
                return this.value;
            }

            public static LocationCase valueOf(int i) {
                return forNumber(i);
            }

            public static LocationCase forNumber(int i) {
                if (i != 0) {
                    if (i != 3) {
                        return null;
                    }
                    return HEAP;
                }
                return LOCATION_NOT_SET;
            }

            LocationCase(int i) {
                this.value = i;
            }
        }

        public enum Tool implements ProtocolMessageEnum {
            GWP_ASAN(0),
            SCUDO(1),
            UNRECOGNIZED(-1);

            public final int value;
            public static final Internal.EnumLiteMap<Tool> internalValueMap = new Internal.EnumLiteMap<Tool>() { // from class: X.1IiM
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public final Internal.EnumLite findValueByNumber(int i) {
                    return TombstoneProtos.MemoryError.Tool.forNumber(i);
                }
            };
            public static final Tool[] VALUES = values();

            public static Internal.EnumLiteMap<Tool> internalGetValueMap() {
                return internalValueMap;
            }

            @Override // com.google.protobuf.ProtocolMessageEnum
            public final Descriptors.EnumDescriptor getDescriptorForType() {
                return getDescriptor();
            }

            public static final Descriptors.EnumDescriptor getDescriptor() {
                return MemoryError.getDescriptor().getEnumTypes().get(0);
            }

            @Override // com.google.protobuf.ProtocolMessageEnum, com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Override // com.google.protobuf.ProtocolMessageEnum
            public final Descriptors.EnumValueDescriptor getValueDescriptor() {
                return getDescriptor().getValues().get(ordinal());
            }

            public static Tool valueOf(int i) {
                return forNumber(i);
            }

            public static Tool forNumber(int i) {
                if (i != 0) {
                    if (i != 1) {
                        return null;
                    }
                    return SCUDO;
                }
                return GWP_ASAN;
            }

            public static Tool valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
                if (enumValueDescriptor.getType() == getDescriptor()) {
                    if (enumValueDescriptor.getIndex() == -1) {
                        return UNRECOGNIZED;
                    }
                    return VALUES[enumValueDescriptor.getIndex()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }

            Tool(int i) {
                this.value = i;
            }
        }

        public enum Type implements ProtocolMessageEnum {
            UNKNOWN(0),
            USE_AFTER_FREE(1),
            DOUBLE_FREE(2),
            INVALID_FREE(3),
            BUFFER_OVERFLOW(4),
            BUFFER_UNDERFLOW(5),
            UNRECOGNIZED(-1);

            public final int value;
            public static final Internal.EnumLiteMap<Type> internalValueMap = new Internal.EnumLiteMap<Type>() { // from class: X.1IiN
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public final Internal.EnumLite findValueByNumber(int i) {
                    return TombstoneProtos.MemoryError.Type.forNumber(i);
                }
            };
            public static final Type[] VALUES = values();

            public static Internal.EnumLiteMap<Type> internalGetValueMap() {
                return internalValueMap;
            }

            @Override // com.google.protobuf.ProtocolMessageEnum
            public final Descriptors.EnumDescriptor getDescriptorForType() {
                return getDescriptor();
            }

            public static final Descriptors.EnumDescriptor getDescriptor() {
                return MemoryError.getDescriptor().getEnumTypes().get(1);
            }

            @Override // com.google.protobuf.ProtocolMessageEnum, com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Override // com.google.protobuf.ProtocolMessageEnum
            public final Descriptors.EnumValueDescriptor getValueDescriptor() {
                return getDescriptor().getValues().get(ordinal());
            }

            public static Type valueOf(int i) {
                return forNumber(i);
            }

            public static Type forNumber(int i) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        return null;
                                    }
                                    return BUFFER_UNDERFLOW;
                                }
                                return BUFFER_OVERFLOW;
                            }
                            return INVALID_FREE;
                        }
                        return DOUBLE_FREE;
                    }
                    return USE_AFTER_FREE;
                }
                return UNKNOWN;
            }

            public static Type valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
                if (enumValueDescriptor.getType() == getDescriptor()) {
                    if (enumValueDescriptor.getIndex() == -1) {
                        return UNRECOGNIZED;
                    }
                    return VALUES[enumValueDescriptor.getIndex()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }

            Type(int i) {
                this.value = i;
            }
        }

        public static MemoryError getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TombstoneProtos.LJIIJ;
        }

        public static Parser<MemoryError> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public MemoryError getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<MemoryError> getParserForType() {
            return PARSER;
        }

        @Override // X.InterfaceC2394731Ii4
        public int getToolValue() {
            return this.tool_;
        }

        @Override // X.InterfaceC2394731Ii4
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static MemoryError parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (MemoryError) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MemoryError parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (MemoryError) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static C2396041IkB newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // X.InterfaceC2394731Ii4
        public LocationCase getLocationCase() {
            return LocationCase.forNumber(this.locationCase_);
        }

        @Override // X.InterfaceC2394731Ii4
        public HeapObject getHeap() {
            if (this.locationCase_ == 3) {
                return (HeapObject) this.location_;
            }
            return HeapObject.getDefaultInstance();
        }

        @Override // X.InterfaceC2394731Ii4
        public InterfaceC2394691Ii0 getHeapOrBuilder() {
            if (this.locationCase_ == 3) {
                return (HeapObject) this.location_;
            }
            return HeapObject.getDefaultInstance();
        }

        @Override // X.InterfaceC2394731Ii4
        public Tool getTool() {
            Tool toolValueOf = Tool.valueOf(this.tool_);
            if (toolValueOf == null) {
                return Tool.UNRECOGNIZED;
            }
            return toolValueOf;
        }

        @Override // X.InterfaceC2394731Ii4
        public Type getType() {
            Type typeValueOf = Type.valueOf(this.type_);
            if (typeValueOf == null) {
                return Type.UNRECOGNIZED;
            }
            return typeValueOf;
        }

        @Override // X.InterfaceC2394731Ii4
        public boolean hasHeap() {
            if (this.locationCase_ == 3) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJIIJJI;
            fieldAccessorTable.ensureFieldAccessorsInitialized(MemoryError.class, C2396041IkB.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public MemoryError() {
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396041IkB toBuilder() {
            C2394831IiE c2394831IiE = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396041IkB();
            }
            C2396041IkB c2396041IkB = new C2396041IkB();
            c2396041IkB.mergeFrom(this);
            return c2396041IkB;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396041IkB newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            if (this.tool_ != Tool.GWP_ASAN.getNumber()) {
                iComputeMessageSize = 0 + CodedOutputStream.computeEnumSize(1, this.tool_);
            }
            if (this.type_ != Type.UNKNOWN.getNumber()) {
                iComputeMessageSize += CodedOutputStream.computeEnumSize(2, this.type_);
            }
            if (this.locationCase_ == 3) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(3, (AbstractMessageLite) this.location_);
            }
            int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.tool_) * 37) + 2) * 53) + this.type_;
            if (this.locationCase_ == 3) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getHeap().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public MemoryError(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396041IkB newBuilder(MemoryError memoryError) {
            C2396041IkB builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(memoryError);
            return builder;
        }

        public static MemoryError parseDelimitedFrom(InputStream inputStream) {
            return (MemoryError) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MemoryError parseFrom(CodedInputStream codedInputStream) {
            return (MemoryError) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MemoryError parseFrom(InputStream inputStream) {
            return (MemoryError) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MemoryError parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (this.tool_ != Tool.GWP_ASAN.getNumber()) {
                codedOutputStream.writeEnum(1, this.tool_);
            }
            if (this.type_ != Type.UNKNOWN.getNumber()) {
                codedOutputStream.writeEnum(2, this.type_);
            }
            if (this.locationCase_ == 3) {
                codedOutputStream.writeMessage(3, (AbstractMessageLite) this.location_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static MemoryError parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MemoryError)) {
                return super.equals(obj);
            }
            MemoryError memoryError = (MemoryError) obj;
            if (this.tool_ != memoryError.tool_ || this.type_ != memoryError.type_ || !getLocationCase().equals(memoryError.getLocationCase())) {
                return false;
            }
            if ((this.locationCase_ != 3 || getHeap().equals(memoryError.getHeap())) && this.unknownFields.equals(memoryError.unknownFields)) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396041IkB newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396041IkB(builderParent);
        }

        public static MemoryError parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static MemoryError parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (MemoryError) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public MemoryError(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            C2396051IkC builder;
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                while (true) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag == 0) {
                                    break;
                                }
                                if (tag != 8) {
                                    if (tag != 16) {
                                        if (tag != 26) {
                                            if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                                break;
                                            }
                                        } else {
                                            if (this.locationCase_ == 3) {
                                                builder = ((HeapObject) this.location_).toBuilder();
                                            } else {
                                                builder = null;
                                            }
                                            MessageLite message = codedInputStream.readMessage(HeapObject.parser(), extensionRegistryLite);
                                            this.location_ = message;
                                            if (builder != null) {
                                                builder.mergeFrom((HeapObject) message);
                                                this.location_ = builder.buildPartial();
                                            }
                                            this.locationCase_ = 3;
                                        }
                                    } else {
                                        this.type_ = codedInputStream.readEnum();
                                    }
                                } else {
                                    this.tool_ = codedInputStream.readEnum();
                                }
                            } catch (InvalidProtocolBufferException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom8", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                                e.setUnfinishedMessage(this);
                                throw e;
                            }
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.tom8", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static MemoryError parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MemoryError parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static MemoryError parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }
    }

    public enum Architecture implements ProtocolMessageEnum {
        ARM32(0),
        ARM64(1),
        X86(2),
        X86_64(3),
        RISCV64(4),
        NONE(5),
        UNRECOGNIZED(-1);

        public final int value;
        public static final Internal.EnumLiteMap<Architecture> internalValueMap = new Internal.EnumLiteMap<Architecture>() { // from class: X.1IiK
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public final Internal.EnumLite findValueByNumber(int i) {
                return TombstoneProtos.Architecture.forNumber(i);
            }
        };
        public static final Architecture[] VALUES = values();

        public static Internal.EnumLiteMap<Architecture> internalGetValueMap() {
            return internalValueMap;
        }

        @Override // com.google.protobuf.ProtocolMessageEnum
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return TombstoneProtos.LJJIJ.getEnumTypes().get(0);
        }

        @Override // com.google.protobuf.ProtocolMessageEnum, com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Override // com.google.protobuf.ProtocolMessageEnum
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            return getDescriptor().getValues().get(ordinal());
        }

        public static Architecture valueOf(int i) {
            return forNumber(i);
        }

        public static Architecture forNumber(int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    return null;
                                }
                                return NONE;
                            }
                            return RISCV64;
                        }
                        return X86_64;
                    }
                    return X86;
                }
                return ARM64;
            }
            return ARM32;
        }

        public static Architecture valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                if (enumValueDescriptor.getIndex() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        Architecture(int i) {
            this.value = i;
        }
    }

    public static final class ArmMTEMetadata extends GeneratedMessageV3 implements InterfaceC2394471Ihe {
        public static final ArmMTEMetadata DEFAULT_INSTANCE = new ArmMTEMetadata();
        public static final Parser<ArmMTEMetadata> PARSER = new AbstractParser<ArmMTEMetadata>() { // from class: X.1Ijt
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TombstoneProtos.ArmMTEMetadata(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public byte memoizedIsInitialized;
        public ByteString memoryTags_;

        public static ArmMTEMetadata getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TombstoneProtos.LJIJJ;
        }

        public static Parser<ArmMTEMetadata> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public ArmMTEMetadata getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394471Ihe
        public ByteString getMemoryTags() {
            return this.memoryTags_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<ArmMTEMetadata> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static ArmMTEMetadata parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ArmMTEMetadata) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ArmMTEMetadata parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ArmMTEMetadata) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static C2396151IkM newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public ArmMTEMetadata() {
            this.memoizedIsInitialized = (byte) -1;
            this.memoryTags_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJIJJLI;
            fieldAccessorTable.ensureFieldAccessorsInitialized(ArmMTEMetadata.class, C2396151IkM.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396151IkM toBuilder() {
            C2394831IiE c2394831IiE = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396151IkM();
            }
            C2396151IkM c2396151IkM = new C2396151IkM();
            c2396151IkM.mergeFrom(this);
            return c2396151IkM;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBytesSize = 0;
            if (!this.memoryTags_.isEmpty()) {
                iComputeBytesSize = 0 + CodedOutputStream.computeBytesSize(1, this.memoryTags_);
            }
            int serializedSize = iComputeBytesSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getMemoryTags().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396151IkM newBuilderForType() {
            return newBuilder();
        }

        public static C2396151IkM newBuilder(ArmMTEMetadata armMTEMetadata) {
            C2396151IkM builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(armMTEMetadata);
            return builder;
        }

        public static ArmMTEMetadata parseDelimitedFrom(InputStream inputStream) {
            return (ArmMTEMetadata) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ArmMTEMetadata parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public ArmMTEMetadata(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ArmMTEMetadata parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!this.memoryTags_.isEmpty()) {
                codedOutputStream.writeBytes(1, this.memoryTags_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static ArmMTEMetadata parseFrom(CodedInputStream codedInputStream) {
            return (ArmMTEMetadata) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ArmMTEMetadata)) {
                return super.equals(obj);
            }
            ArmMTEMetadata armMTEMetadata = (ArmMTEMetadata) obj;
            if (getMemoryTags().equals(armMTEMetadata.getMemoryTags()) && this.unknownFields.equals(armMTEMetadata.unknownFields)) {
                return true;
            }
            return false;
        }

        public static ArmMTEMetadata parseFrom(InputStream inputStream) {
            return (ArmMTEMetadata) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396151IkM newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396151IkM(builderParent);
        }

        public static ArmMTEMetadata parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static ArmMTEMetadata parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ArmMTEMetadata) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public ArmMTEMetadata(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                while (true) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0) {
                                break;
                            }
                            if (tag != 10) {
                                if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                    break;
                                }
                            } else {
                                this.memoryTags_ = codedInputStream.readBytes();
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom2", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.tom2", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static ArmMTEMetadata parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ArmMTEMetadata parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ArmMTEMetadata parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }
    }

    public static final class BacktraceFrame extends GeneratedMessageV3 implements InterfaceC2394491Ihg {
        public static final BacktraceFrame DEFAULT_INSTANCE = new BacktraceFrame();
        public static final Parser<BacktraceFrame> PARSER = new AbstractParser<BacktraceFrame>() { // from class: X.1Ijn
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TombstoneProtos.BacktraceFrame(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public volatile Object buildId_;
        public long fileMapOffset_;
        public volatile Object fileName_;
        public volatile Object functionName_;
        public long functionOffset_;
        public byte memoizedIsInitialized;
        public long pc_;
        public long relPc_;
        public long sp_;

        public static BacktraceFrame getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TombstoneProtos.LJIJ;
        }

        public static Parser<BacktraceFrame> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public BacktraceFrame getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394491Ihg
        public long getFileMapOffset() {
            return this.fileMapOffset_;
        }

        @Override // X.InterfaceC2394491Ihg
        public long getFunctionOffset() {
            return this.functionOffset_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<BacktraceFrame> getParserForType() {
            return PARSER;
        }

        @Override // X.InterfaceC2394491Ihg
        public long getPc() {
            return this.pc_;
        }

        @Override // X.InterfaceC2394491Ihg
        public long getRelPc() {
            return this.relPc_;
        }

        @Override // X.InterfaceC2394491Ihg
        public long getSp() {
            return this.sp_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static BacktraceFrame parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static BacktraceFrame parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static C2396131IkK newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public BacktraceFrame() {
            this.memoizedIsInitialized = (byte) -1;
            this.functionName_ = "";
            this.fileName_ = "";
            this.buildId_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJIJI;
            fieldAccessorTable.ensureFieldAccessorsInitialized(BacktraceFrame.class, C2396131IkK.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // X.InterfaceC2394491Ihg
        public String getBuildId() {
            Object obj = this.buildId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.buildId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394491Ihg
        public ByteString getBuildIdBytes() {
            Object obj = this.buildId_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.buildId_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394491Ihg
        public String getFileName() {
            Object obj = this.fileName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.fileName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394491Ihg
        public ByteString getFileNameBytes() {
            Object obj = this.fileName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.fileName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394491Ihg
        public String getFunctionName() {
            Object obj = this.functionName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.functionName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394491Ihg
        public ByteString getFunctionNameBytes() {
            Object obj = this.functionName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.functionName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396131IkK toBuilder() {
            C2394831IiE c2394831IiE = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396131IkK();
            }
            C2396131IkK c2396131IkK = new C2396131IkK();
            c2396131IkK.mergeFrom(this);
            return c2396131IkK;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396131IkK newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            long j = this.relPc_;
            int iComputeStringSize = 0;
            if (j != 0) {
                iComputeStringSize = 0 + CodedOutputStream.computeUInt64Size(1, j);
            }
            long j2 = this.pc_;
            if (j2 != 0) {
                iComputeStringSize += CodedOutputStream.computeUInt64Size(2, j2);
            }
            long j3 = this.sp_;
            if (j3 != 0) {
                iComputeStringSize += CodedOutputStream.computeUInt64Size(3, j3);
            }
            if (!getFunctionNameBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.functionName_);
            }
            long j4 = this.functionOffset_;
            if (j4 != 0) {
                iComputeStringSize += CodedOutputStream.computeUInt64Size(5, j4);
            }
            if (!getFileNameBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(6, this.fileName_);
            }
            long j5 = this.fileMapOffset_;
            if (j5 != 0) {
                iComputeStringSize += CodedOutputStream.computeUInt64Size(7, j5);
            }
            if (!getBuildIdBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(8, this.buildId_);
            }
            int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + Internal.hashLong(getRelPc())) * 37) + 2) * 53) + Internal.hashLong(getPc())) * 37) + 3) * 53) + Internal.hashLong(getSp())) * 37) + 4) * 53) + getFunctionName().hashCode()) * 37) + 5) * 53) + Internal.hashLong(getFunctionOffset())) * 37) + 6) * 53) + getFileName().hashCode()) * 37) + 7) * 53) + Internal.hashLong(getFileMapOffset())) * 37) + 8) * 53) + getBuildId().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static C2396131IkK newBuilder(BacktraceFrame backtraceFrame) {
            C2396131IkK builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(backtraceFrame);
            return builder;
        }

        public BacktraceFrame(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static BacktraceFrame parseDelimitedFrom(InputStream inputStream) {
            return (BacktraceFrame) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396131IkK newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396131IkK(builderParent);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            long j = this.relPc_;
            if (j != 0) {
                codedOutputStream.writeUInt64(1, j);
            }
            long j2 = this.pc_;
            if (j2 != 0) {
                codedOutputStream.writeUInt64(2, j2);
            }
            long j3 = this.sp_;
            if (j3 != 0) {
                codedOutputStream.writeUInt64(3, j3);
            }
            if (!getFunctionNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.functionName_);
            }
            long j4 = this.functionOffset_;
            if (j4 != 0) {
                codedOutputStream.writeUInt64(5, j4);
            }
            if (!getFileNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 6, this.fileName_);
            }
            long j5 = this.fileMapOffset_;
            if (j5 != 0) {
                codedOutputStream.writeUInt64(7, j5);
            }
            if (!getBuildIdBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 8, this.buildId_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BacktraceFrame)) {
                return super.equals(obj);
            }
            BacktraceFrame backtraceFrame = (BacktraceFrame) obj;
            if (getRelPc() == backtraceFrame.getRelPc() && getPc() == backtraceFrame.getPc() && getSp() == backtraceFrame.getSp() && getFunctionName().equals(backtraceFrame.getFunctionName()) && getFunctionOffset() == backtraceFrame.getFunctionOffset() && getFileName().equals(backtraceFrame.getFileName()) && getFileMapOffset() == backtraceFrame.getFileMapOffset() && getBuildId().equals(backtraceFrame.getBuildId()) && this.unknownFields.equals(backtraceFrame.unknownFields)) {
                return true;
            }
            return false;
        }

        public static BacktraceFrame parseFrom(InputStream inputStream) {
            return (BacktraceFrame) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static BacktraceFrame parseFrom(CodedInputStream codedInputStream) {
            return (BacktraceFrame) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static BacktraceFrame parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static BacktraceFrame parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (BacktraceFrame) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BacktraceFrame parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (BacktraceFrame) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BacktraceFrame parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (BacktraceFrame) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static BacktraceFrame parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static BacktraceFrame parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public BacktraceFrame(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                while (true) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag == 0) {
                                    break;
                                }
                                if (tag != 8) {
                                    if (tag != 16) {
                                        if (tag != 24) {
                                            if (tag != 34) {
                                                if (tag != 40) {
                                                    if (tag != 50) {
                                                        if (tag != 56) {
                                                            if (tag != 66) {
                                                                if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                                                    break;
                                                                }
                                                            } else {
                                                                this.buildId_ = codedInputStream.readString();
                                                            }
                                                        } else {
                                                            this.fileMapOffset_ = codedInputStream.readUInt64();
                                                        }
                                                    } else {
                                                        this.fileName_ = codedInputStream.readString();
                                                    }
                                                } else {
                                                    this.functionOffset_ = codedInputStream.readUInt64();
                                                }
                                            } else {
                                                this.functionName_ = codedInputStream.readString();
                                            }
                                        } else {
                                            this.sp_ = codedInputStream.readUInt64();
                                        }
                                    } else {
                                        this.pc_ = codedInputStream.readUInt64();
                                    }
                                } else {
                                    this.relPc_ = codedInputStream.readUInt64();
                                }
                            } catch (InvalidProtocolBufferException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom4", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                                e.setUnfinishedMessage(this);
                                throw e;
                            }
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.tom4", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static BacktraceFrame parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }
    }

    public static final class CrashDetail extends GeneratedMessageV3 implements InterfaceC2394501Ihh {
        public static final CrashDetail DEFAULT_INSTANCE = new CrashDetail();
        public static final Parser<CrashDetail> PARSER = new AbstractParser<CrashDetail>() { // from class: X.1IjY
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TombstoneProtos.CrashDetail(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public ByteString data_;
        public byte memoizedIsInitialized;
        public ByteString name_;

        public static CrashDetail getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TombstoneProtos.LIZ;
        }

        public static Parser<CrashDetail> parser() {
            return PARSER;
        }

        @Override // X.InterfaceC2394501Ihh
        public ByteString getData() {
            return this.data_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public CrashDetail getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394501Ihh
        public ByteString getName() {
            return this.name_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<CrashDetail> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static CrashDetail parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static CrashDetail parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static C2396111IkI newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LIZIZ;
            fieldAccessorTable.ensureFieldAccessorsInitialized(CrashDetail.class, C2396111IkI.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public CrashDetail() {
            this.memoizedIsInitialized = (byte) -1;
            ByteString byteString = ByteString.EMPTY;
            this.name_ = byteString;
            this.data_ = byteString;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396111IkI toBuilder() {
            C2394831IiE c2394831IiE = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396111IkI();
            }
            C2396111IkI c2396111IkI = new C2396111IkI();
            c2396111IkI.mergeFrom(this);
            return c2396111IkI;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBytesSize = 0;
            if (!this.name_.isEmpty()) {
                iComputeBytesSize = 0 + CodedOutputStream.computeBytesSize(1, this.name_);
            }
            if (!this.data_.isEmpty()) {
                iComputeBytesSize += CodedOutputStream.computeBytesSize(2, this.data_);
            }
            int serializedSize = iComputeBytesSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 37) + 2) * 53) + getData().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396111IkI newBuilderForType() {
            return newBuilder();
        }

        public CrashDetail(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396111IkI newBuilder(CrashDetail crashDetail) {
            C2396111IkI builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(crashDetail);
            return builder;
        }

        public static CrashDetail parseDelimitedFrom(InputStream inputStream) {
            return (CrashDetail) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static CrashDetail parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static CrashDetail parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static CrashDetail parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CrashDetail)) {
                return super.equals(obj);
            }
            CrashDetail crashDetail = (CrashDetail) obj;
            if (getName().equals(crashDetail.getName()) && getData().equals(crashDetail.getData()) && this.unknownFields.equals(crashDetail.unknownFields)) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!this.name_.isEmpty()) {
                codedOutputStream.writeBytes(1, this.name_);
            }
            if (!this.data_.isEmpty()) {
                codedOutputStream.writeBytes(2, this.data_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static CrashDetail parseFrom(CodedInputStream codedInputStream) {
            return (CrashDetail) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396111IkI newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396111IkI(builderParent);
        }

        public static CrashDetail parseFrom(InputStream inputStream) {
            return (CrashDetail) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static CrashDetail parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CrashDetail) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public CrashDetail(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                while (true) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag == 0) {
                                    break;
                                }
                                if (tag != 10) {
                                    if (tag != 18) {
                                        if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                            break;
                                        }
                                    } else {
                                        this.data_ = codedInputStream.readBytes();
                                    }
                                } else {
                                    this.name_ = codedInputStream.readBytes();
                                }
                            } catch (InvalidProtocolBufferException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom13", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                                e.setUnfinishedMessage(this);
                                throw e;
                            }
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.tom13", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static CrashDetail parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CrashDetail) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static CrashDetail parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CrashDetail) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CrashDetail parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }
    }

    public static final class FD extends GeneratedMessageV3 implements InterfaceC2394511Ihi {
        public static final FD DEFAULT_INSTANCE = new FD();
        public static final Parser<FD> PARSER = new AbstractParser<FD>() { // from class: X.1IjZ
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TombstoneProtos.FD(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public int fd_;
        public byte memoizedIsInitialized;
        public volatile Object owner_;
        public volatile Object path_;
        public long tag_;

        public static FD getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TombstoneProtos.LJJII;
        }

        public static Parser<FD> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public FD getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394511Ihi
        public int getFd() {
            return this.fd_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<FD> getParserForType() {
            return PARSER;
        }

        @Override // X.InterfaceC2394511Ihi
        public long getTag() {
            return this.tag_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static FD parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static FD parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static C2396181IkP newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJJIII;
            fieldAccessorTable.ensureFieldAccessorsInitialized(FD.class, C2396181IkP.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public FD() {
            this.memoizedIsInitialized = (byte) -1;
            this.path_ = "";
            this.owner_ = "";
        }

        @Override // X.InterfaceC2394511Ihi
        public String getOwner() {
            Object obj = this.owner_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.owner_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394511Ihi
        public ByteString getOwnerBytes() {
            Object obj = this.owner_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.owner_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394511Ihi
        public String getPath() {
            Object obj = this.path_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.path_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394511Ihi
        public ByteString getPathBytes() {
            Object obj = this.path_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.path_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396181IkP toBuilder() {
            C2394831IiE c2394831IiE = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396181IkP();
            }
            C2396181IkP c2396181IkP = new C2396181IkP();
            c2396181IkP.mergeFrom(this);
            return c2396181IkP;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396181IkP newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.fd_;
            int iComputeUInt64Size = 0;
            if (i2 != 0) {
                iComputeUInt64Size = 0 + CodedOutputStream.computeInt32Size(1, i2);
            }
            if (!getPathBytes().isEmpty()) {
                iComputeUInt64Size += GeneratedMessageV3.computeStringSize(2, this.path_);
            }
            if (!getOwnerBytes().isEmpty()) {
                iComputeUInt64Size += GeneratedMessageV3.computeStringSize(3, this.owner_);
            }
            long j = this.tag_;
            if (j != 0) {
                iComputeUInt64Size += CodedOutputStream.computeUInt64Size(4, j);
            }
            int serializedSize = iComputeUInt64Size + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getFd()) * 37) + 2) * 53) + getPath().hashCode()) * 37) + 3) * 53) + getOwner().hashCode()) * 37) + 4) * 53) + Internal.hashLong(getTag())) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public FD(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396181IkP newBuilder(FD fd) {
            C2396181IkP builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(fd);
            return builder;
        }

        public static FD parseDelimitedFrom(InputStream inputStream) {
            return (FD) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            int i = this.fd_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            if (!getPathBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.path_);
            }
            if (!getOwnerBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.owner_);
            }
            long j = this.tag_;
            if (j != 0) {
                codedOutputStream.writeUInt64(4, j);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FD)) {
                return super.equals(obj);
            }
            FD fd = (FD) obj;
            if (getFd() == fd.getFd() && getPath().equals(fd.getPath()) && getOwner().equals(fd.getOwner()) && getTag() == fd.getTag() && this.unknownFields.equals(fd.unknownFields)) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396181IkP newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396181IkP(builderParent);
        }

        public static FD parseFrom(CodedInputStream codedInputStream) {
            return (FD) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static FD parseFrom(InputStream inputStream) {
            return (FD) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static FD parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static FD parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (FD) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static FD parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (FD) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static FD parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (FD) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static FD parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public FD(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                while (true) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0) {
                                break;
                            }
                            if (tag != 8) {
                                if (tag != 18) {
                                    if (tag != 26) {
                                        if (tag != 32) {
                                            if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                                break;
                                            }
                                        } else {
                                            this.tag_ = codedInputStream.readUInt64();
                                        }
                                    } else {
                                        this.owner_ = codedInputStream.readString();
                                    }
                                } else {
                                    this.path_ = codedInputStream.readString();
                                }
                            } else {
                                this.fd_ = codedInputStream.readInt32();
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom1", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.tom1", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static FD parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static FD parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }
    }

    public static final class HeapObject extends GeneratedMessageV3 implements InterfaceC2394691Ii0 {
        public static final HeapObject DEFAULT_INSTANCE = new HeapObject();
        public static final Parser<HeapObject> PARSER = new AbstractParser<HeapObject>() { // from class: X.1Iju
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TombstoneProtos.HeapObject(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public long address_;
        public List<BacktraceFrame> allocationBacktrace_;
        public long allocationTid_;
        public int bitField0_;
        public List<BacktraceFrame> deallocationBacktrace_;
        public long deallocationTid_;
        public byte memoizedIsInitialized;
        public long size_;

        public static HeapObject getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TombstoneProtos.LJIIIIZZ;
        }

        public static Parser<HeapObject> parser() {
            return PARSER;
        }

        @Override // X.InterfaceC2394691Ii0
        public long getAddress() {
            return this.address_;
        }

        @Override // X.InterfaceC2394691Ii0
        public List<BacktraceFrame> getAllocationBacktraceList() {
            return this.allocationBacktrace_;
        }

        @Override // X.InterfaceC2394691Ii0
        public List<? extends InterfaceC2394491Ihg> getAllocationBacktraceOrBuilderList() {
            return this.allocationBacktrace_;
        }

        @Override // X.InterfaceC2394691Ii0
        public long getAllocationTid() {
            return this.allocationTid_;
        }

        @Override // X.InterfaceC2394691Ii0
        public List<BacktraceFrame> getDeallocationBacktraceList() {
            return this.deallocationBacktrace_;
        }

        @Override // X.InterfaceC2394691Ii0
        public List<? extends InterfaceC2394491Ihg> getDeallocationBacktraceOrBuilderList() {
            return this.deallocationBacktrace_;
        }

        @Override // X.InterfaceC2394691Ii0
        public long getDeallocationTid() {
            return this.deallocationTid_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public HeapObject getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<HeapObject> getParserForType() {
            return PARSER;
        }

        @Override // X.InterfaceC2394691Ii0
        public long getSize() {
            return this.size_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static HeapObject parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (HeapObject) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static HeapObject parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (HeapObject) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static C2396051IkC newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // X.InterfaceC2394691Ii0
        public int getAllocationBacktraceCount() {
            return this.allocationBacktrace_.size();
        }

        @Override // X.InterfaceC2394691Ii0
        public int getDeallocationBacktraceCount() {
            return this.deallocationBacktrace_.size();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJIIIZ;
            fieldAccessorTable.ensureFieldAccessorsInitialized(HeapObject.class, C2396051IkC.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public HeapObject() {
            this.memoizedIsInitialized = (byte) -1;
            this.allocationBacktrace_ = Collections.emptyList();
            this.deallocationTid_ = 0L;
            this.deallocationBacktrace_ = Collections.emptyList();
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396051IkC toBuilder() {
            C2394831IiE c2394831IiE = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396051IkC();
            }
            C2396051IkC c2396051IkC = new C2396051IkC();
            c2396051IkC.mergeFrom(this);
            return c2396051IkC;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396051IkC newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int iComputeMessageSize;
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            long j = this.address_;
            if (j != 0) {
                iComputeMessageSize = CodedOutputStream.computeUInt64Size(1, j);
            } else {
                iComputeMessageSize = 0;
            }
            long j2 = this.size_;
            if (j2 != 0) {
                iComputeMessageSize += CodedOutputStream.computeUInt64Size(2, j2);
            }
            long j3 = this.allocationTid_;
            if (j3 != 0) {
                iComputeMessageSize += CodedOutputStream.computeUInt64Size(3, j3);
            }
            for (int i2 = 0; i2 < this.allocationBacktrace_.size(); i2++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(4, this.allocationBacktrace_.get(i2));
            }
            long j4 = this.deallocationTid_;
            if (j4 != 0) {
                iComputeMessageSize += CodedOutputStream.computeUInt64Size(5, j4);
            }
            for (int i3 = 0; i3 < this.deallocationBacktrace_.size(); i3++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(6, this.deallocationBacktrace_.get(i3));
            }
            int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + Internal.hashLong(getAddress())) * 37) + 2) * 53) + Internal.hashLong(getSize())) * 37) + 3) * 53) + Internal.hashLong(getAllocationTid());
            if (getAllocationBacktraceCount() > 0) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + getAllocationBacktraceList().hashCode();
            }
            int iHashLong = (((iHashCode * 37) + 5) * 53) + Internal.hashLong(getDeallocationTid());
            if (getDeallocationBacktraceCount() > 0) {
                iHashLong = (((iHashLong * 37) + 6) * 53) + getDeallocationBacktraceList().hashCode();
            }
            int iHashCode2 = (iHashLong * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public HeapObject(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396051IkC newBuilder(HeapObject heapObject) {
            C2396051IkC builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(heapObject);
            return builder;
        }

        public static HeapObject parseFrom(InputStream inputStream) {
            return (HeapObject) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        @Override // X.InterfaceC2394691Ii0
        public BacktraceFrame getAllocationBacktrace(int i) {
            return this.allocationBacktrace_.get(i);
        }

        @Override // X.InterfaceC2394691Ii0
        public InterfaceC2394491Ihg getAllocationBacktraceOrBuilder(int i) {
            return this.allocationBacktrace_.get(i);
        }

        @Override // X.InterfaceC2394691Ii0
        public BacktraceFrame getDeallocationBacktrace(int i) {
            return this.deallocationBacktrace_.get(i);
        }

        @Override // X.InterfaceC2394691Ii0
        public InterfaceC2394491Ihg getDeallocationBacktraceOrBuilder(int i) {
            return this.deallocationBacktrace_.get(i);
        }

        public static HeapObject parseDelimitedFrom(InputStream inputStream) {
            return (HeapObject) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static HeapObject parseFrom(CodedInputStream codedInputStream) {
            return (HeapObject) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static HeapObject parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static HeapObject parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof HeapObject)) {
                return super.equals(obj);
            }
            HeapObject heapObject = (HeapObject) obj;
            if (getAddress() == heapObject.getAddress() && getSize() == heapObject.getSize() && getAllocationTid() == heapObject.getAllocationTid() && getAllocationBacktraceList().equals(heapObject.getAllocationBacktraceList()) && getDeallocationTid() == heapObject.getDeallocationTid() && getDeallocationBacktraceList().equals(heapObject.getDeallocationBacktraceList()) && this.unknownFields.equals(heapObject.unknownFields)) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396051IkC newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396051IkC(builderParent);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            long j = this.address_;
            if (j != 0) {
                codedOutputStream.writeUInt64(1, j);
            }
            long j2 = this.size_;
            if (j2 != 0) {
                codedOutputStream.writeUInt64(2, j2);
            }
            long j3 = this.allocationTid_;
            if (j3 != 0) {
                codedOutputStream.writeUInt64(3, j3);
            }
            for (int i = 0; i < this.allocationBacktrace_.size(); i++) {
                codedOutputStream.writeMessage(4, this.allocationBacktrace_.get(i));
            }
            long j4 = this.deallocationTid_;
            if (j4 != 0) {
                codedOutputStream.writeUInt64(5, j4);
            }
            for (int i2 = 0; i2 < this.deallocationBacktrace_.size(); i2++) {
                codedOutputStream.writeMessage(6, this.deallocationBacktrace_.get(i2));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static HeapObject parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static HeapObject parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (HeapObject) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public HeapObject(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z = false;
                int i = 0;
                while (true) {
                    if (z) {
                        break;
                    }
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag != 8) {
                                    if (tag != 16) {
                                        if (tag != 24) {
                                            if (tag != 34) {
                                                if (tag != 40) {
                                                    if (tag != 50) {
                                                        if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                                        }
                                                    } else {
                                                        if ((i & 32) != 32) {
                                                            this.deallocationBacktrace_ = new ArrayList();
                                                            i |= 32;
                                                        }
                                                        this.deallocationBacktrace_.add((BacktraceFrame) codedInputStream.readMessage(BacktraceFrame.parser(), extensionRegistryLite));
                                                    }
                                                } else {
                                                    this.deallocationTid_ = codedInputStream.readUInt64();
                                                }
                                            } else {
                                                if ((i & 8) != 8) {
                                                    this.allocationBacktrace_ = new ArrayList();
                                                    i |= 8;
                                                }
                                                this.allocationBacktrace_.add((BacktraceFrame) codedInputStream.readMessage(BacktraceFrame.parser(), extensionRegistryLite));
                                            }
                                        } else {
                                            this.allocationTid_ = codedInputStream.readUInt64();
                                        }
                                    } else {
                                        this.size_ = codedInputStream.readUInt64();
                                    }
                                } else {
                                    this.address_ = codedInputStream.readUInt64();
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom7", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.tom7", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        if ((i & 8) == 8) {
                            this.allocationBacktrace_ = Collections.unmodifiableList(this.allocationBacktrace_);
                        }
                        if ((i & 32) == 32) {
                            this.deallocationBacktrace_ = Collections.unmodifiableList(this.deallocationBacktrace_);
                        }
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static HeapObject parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static HeapObject parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static HeapObject parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }
    }

    public static final class LogBuffer extends GeneratedMessageV3 implements InterfaceC2394531Ihk {
        public static final LogBuffer DEFAULT_INSTANCE = new LogBuffer();
        public static final Parser<LogBuffer> PARSER = new AbstractParser<LogBuffer>() { // from class: X.1Ija
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TombstoneProtos.LogBuffer(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public int bitField0_;
        public List<LogMessage> logs_;
        public byte memoizedIsInitialized;
        public volatile Object name_;

        public static LogBuffer getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TombstoneProtos.LJJIIJ;
        }

        public static Parser<LogBuffer> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public LogBuffer getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394531Ihk
        public List<LogMessage> getLogsList() {
            return this.logs_;
        }

        @Override // X.InterfaceC2394531Ihk
        public List<? extends InterfaceC2394461Ihd> getLogsOrBuilderList() {
            return this.logs_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<LogBuffer> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static LogBuffer parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static LogBuffer parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static C2396061IkD newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // X.InterfaceC2394531Ihk
        public int getLogsCount() {
            return this.logs_.size();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJJIIJZLJL;
            fieldAccessorTable.ensureFieldAccessorsInitialized(LogBuffer.class, C2396061IkD.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public LogBuffer() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
            this.logs_ = Collections.emptyList();
        }

        @Override // X.InterfaceC2394531Ihk
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394531Ihk
        public ByteString getNameBytes() {
            Object obj = this.name_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.name_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396061IkD toBuilder() {
            C2394831IiE c2394831IiE = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396061IkD();
            }
            C2396061IkD c2396061IkD = new C2396061IkD();
            c2396061IkD.mergeFrom(this);
            return c2396061IkD;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int iComputeMessageSize;
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            if (!getNameBytes().isEmpty()) {
                iComputeMessageSize = GeneratedMessageV3.computeStringSize(1, this.name_);
            } else {
                iComputeMessageSize = 0;
            }
            for (int i2 = 0; i2 < this.logs_.size(); i2++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, this.logs_.get(i2));
            }
            int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode();
            if (getLogsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getLogsList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396061IkD newBuilderForType() {
            return newBuilder();
        }

        public LogBuffer(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396061IkD newBuilder(LogBuffer logBuffer) {
            C2396061IkD builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(logBuffer);
            return builder;
        }

        @Override // X.InterfaceC2394531Ihk
        public LogMessage getLogs(int i) {
            return this.logs_.get(i);
        }

        @Override // X.InterfaceC2394531Ihk
        public InterfaceC2394461Ihd getLogsOrBuilder(int i) {
            return this.logs_.get(i);
        }

        public static LogBuffer parseDelimitedFrom(InputStream inputStream) {
            return (LogBuffer) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LogBuffer)) {
                return super.equals(obj);
            }
            LogBuffer logBuffer = (LogBuffer) obj;
            if (getName().equals(logBuffer.getName()) && getLogsList().equals(logBuffer.getLogsList()) && this.unknownFields.equals(logBuffer.unknownFields)) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
            }
            for (int i = 0; i < this.logs_.size(); i++) {
                codedOutputStream.writeMessage(2, this.logs_.get(i));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396061IkD newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396061IkD(builderParent);
        }

        public static LogBuffer parseFrom(CodedInputStream codedInputStream) {
            return (LogBuffer) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static LogBuffer parseFrom(InputStream inputStream) {
            return (LogBuffer) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static LogBuffer parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static LogBuffer parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (LogBuffer) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static LogBuffer parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (LogBuffer) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static LogBuffer parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (LogBuffer) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static LogBuffer parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static LogBuffer parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public LogBuffer(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z = false;
                int i = 0;
                while (true) {
                    if (z) {
                        break;
                    }
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag != 10) {
                                        if (tag != 18) {
                                            if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                            }
                                        } else {
                                            if ((i & 2) != 2) {
                                                this.logs_ = new ArrayList();
                                                i |= 2;
                                            }
                                            this.logs_.add((LogMessage) codedInputStream.readMessage(LogMessage.parser(), extensionRegistryLite));
                                        }
                                    } else {
                                        this.name_ = codedInputStream.readString();
                                    }
                                }
                                z = true;
                            } catch (InvalidProtocolBufferException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom14", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                                e.setUnfinishedMessage(this);
                                throw e;
                            }
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.tom14", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        if ((i & 2) == 2) {
                            this.logs_ = Collections.unmodifiableList(this.logs_);
                        }
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static LogBuffer parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }
    }

    public static final class LogMessage extends GeneratedMessageV3 implements InterfaceC2394461Ihd {
        public static final LogMessage DEFAULT_INSTANCE = new LogMessage();
        public static final Parser<LogMessage> PARSER = new AbstractParser<LogMessage>() { // from class: X.1Ijb
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TombstoneProtos.LogMessage(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public byte memoizedIsInitialized;
        public volatile Object message_;
        public int pid_;
        public int priority_;
        public volatile Object tag_;
        public int tid_;
        public volatile Object timestamp_;

        public static LogMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TombstoneProtos.LJJIIZ;
        }

        public static Parser<LogMessage> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public LogMessage getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<LogMessage> getParserForType() {
            return PARSER;
        }

        @Override // X.InterfaceC2394461Ihd
        public int getPid() {
            return this.pid_;
        }

        @Override // X.InterfaceC2394461Ihd
        public int getPriority() {
            return this.priority_;
        }

        @Override // X.InterfaceC2394461Ihd
        public int getTid() {
            return this.tid_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static LogMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static LogMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static C2396101IkH newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public LogMessage() {
            this.memoizedIsInitialized = (byte) -1;
            this.timestamp_ = "";
            this.tag_ = "";
            this.message_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJJIIZI;
            fieldAccessorTable.ensureFieldAccessorsInitialized(LogMessage.class, C2396101IkH.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // X.InterfaceC2394461Ihd
        public String getMessage() {
            Object obj = this.message_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.message_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394461Ihd
        public ByteString getMessageBytes() {
            Object obj = this.message_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.message_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394461Ihd
        public String getTag() {
            Object obj = this.tag_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.tag_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394461Ihd
        public ByteString getTagBytes() {
            Object obj = this.tag_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.tag_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394461Ihd
        public String getTimestamp() {
            Object obj = this.timestamp_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.timestamp_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394461Ihd
        public ByteString getTimestampBytes() {
            Object obj = this.timestamp_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.timestamp_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396101IkH toBuilder() {
            C2394831IiE c2394831IiE = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396101IkH();
            }
            C2396101IkH c2396101IkH = new C2396101IkH();
            c2396101IkH.mergeFrom(this);
            return c2396101IkH;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396101IkH newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!getTimestampBytes().isEmpty()) {
                iComputeStringSize = 0 + GeneratedMessageV3.computeStringSize(1, this.timestamp_);
            }
            int i2 = this.pid_;
            if (i2 != 0) {
                iComputeStringSize += CodedOutputStream.computeUInt32Size(2, i2);
            }
            int i3 = this.tid_;
            if (i3 != 0) {
                iComputeStringSize += CodedOutputStream.computeUInt32Size(3, i3);
            }
            int i4 = this.priority_;
            if (i4 != 0) {
                iComputeStringSize += CodedOutputStream.computeUInt32Size(4, i4);
            }
            if (!getTagBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(5, this.tag_);
            }
            if (!getMessageBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(6, this.message_);
            }
            int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getTimestamp().hashCode()) * 37) + 2) * 53) + getPid()) * 37) + 3) * 53) + getTid()) * 37) + 4) * 53) + getPriority()) * 37) + 5) * 53) + getTag().hashCode()) * 37) + 6) * 53) + getMessage().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static C2396101IkH newBuilder(LogMessage logMessage) {
            C2396101IkH builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(logMessage);
            return builder;
        }

        public static LogMessage parseDelimitedFrom(InputStream inputStream) {
            return (LogMessage) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static LogMessage parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public LogMessage(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static LogMessage parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static LogMessage parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static LogMessage parseFrom(CodedInputStream codedInputStream) {
            return (LogMessage) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LogMessage)) {
                return super.equals(obj);
            }
            LogMessage logMessage = (LogMessage) obj;
            if (getTimestamp().equals(logMessage.getTimestamp()) && getPid() == logMessage.getPid() && getTid() == logMessage.getTid() && getPriority() == logMessage.getPriority() && getTag().equals(logMessage.getTag()) && getMessage().equals(logMessage.getMessage()) && this.unknownFields.equals(logMessage.unknownFields)) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396101IkH newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396101IkH(builderParent);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getTimestampBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.timestamp_);
            }
            int i = this.pid_;
            if (i != 0) {
                codedOutputStream.writeUInt32(2, i);
            }
            int i2 = this.tid_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(3, i2);
            }
            int i3 = this.priority_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(4, i3);
            }
            if (!getTagBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 5, this.tag_);
            }
            if (!getMessageBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 6, this.message_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static LogMessage parseFrom(InputStream inputStream) {
            return (LogMessage) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static LogMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (LogMessage) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public LogMessage(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                while (true) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag == 0) {
                                    break;
                                }
                                if (tag != 10) {
                                    if (tag != 16) {
                                        if (tag != 24) {
                                            if (tag != 32) {
                                                if (tag != 42) {
                                                    if (tag != 50) {
                                                        if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                                            break;
                                                        }
                                                    } else {
                                                        this.message_ = codedInputStream.readString();
                                                    }
                                                } else {
                                                    this.tag_ = codedInputStream.readString();
                                                }
                                            } else {
                                                this.priority_ = codedInputStream.readUInt32();
                                            }
                                        } else {
                                            this.tid_ = codedInputStream.readUInt32();
                                        }
                                    } else {
                                        this.pid_ = codedInputStream.readUInt32();
                                    }
                                } else {
                                    this.timestamp_ = codedInputStream.readString();
                                }
                            } catch (InvalidProtocolBufferException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom6", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                                e.setUnfinishedMessage(this);
                                throw e;
                            }
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.tom6", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static LogMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (LogMessage) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static LogMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (LogMessage) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static LogMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }
    }

    public static final class MemoryMapping extends GeneratedMessageV3 implements InterfaceC2394781Ii9 {
        public static final MemoryMapping DEFAULT_INSTANCE = new MemoryMapping();
        public static final Parser<MemoryMapping> PARSER = new AbstractParser<MemoryMapping>() { // from class: X.1Ijc
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TombstoneProtos.MemoryMapping(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public long beginAddress_;
        public volatile Object buildId_;
        public long endAddress_;
        public boolean execute_;
        public long loadBias_;
        public volatile Object mappingName_;
        public byte memoizedIsInitialized;
        public long offset_;
        public boolean read_;
        public boolean write_;

        public static MemoryMapping getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TombstoneProtos.LJJI;
        }

        public static Parser<MemoryMapping> parser() {
            return PARSER;
        }

        @Override // X.InterfaceC2394781Ii9
        public long getBeginAddress() {
            return this.beginAddress_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public MemoryMapping getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394781Ii9
        public long getEndAddress() {
            return this.endAddress_;
        }

        @Override // X.InterfaceC2394781Ii9
        public boolean getExecute() {
            return this.execute_;
        }

        @Override // X.InterfaceC2394781Ii9
        public long getLoadBias() {
            return this.loadBias_;
        }

        @Override // X.InterfaceC2394781Ii9
        public long getOffset() {
            return this.offset_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<MemoryMapping> getParserForType() {
            return PARSER;
        }

        @Override // X.InterfaceC2394781Ii9
        public boolean getRead() {
            return this.read_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // X.InterfaceC2394781Ii9
        public boolean getWrite() {
            return this.write_;
        }

        public static MemoryMapping parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (MemoryMapping) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MemoryMapping parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (MemoryMapping) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static C2396211IkS newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJJIFFI;
            fieldAccessorTable.ensureFieldAccessorsInitialized(MemoryMapping.class, C2396211IkS.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public MemoryMapping() {
            this.memoizedIsInitialized = (byte) -1;
            this.mappingName_ = "";
            this.buildId_ = "";
        }

        @Override // X.InterfaceC2394781Ii9
        public String getBuildId() {
            Object obj = this.buildId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.buildId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394781Ii9
        public ByteString getBuildIdBytes() {
            Object obj = this.buildId_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.buildId_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394781Ii9
        public String getMappingName() {
            Object obj = this.mappingName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.mappingName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394781Ii9
        public ByteString getMappingNameBytes() {
            Object obj = this.mappingName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.mappingName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396211IkS toBuilder() {
            C2394831IiE c2394831IiE = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396211IkS();
            }
            C2396211IkS c2396211IkS = new C2396211IkS();
            c2396211IkS.mergeFrom(this);
            return c2396211IkS;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396211IkS newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            long j = this.beginAddress_;
            int iComputeUInt64Size = 0;
            if (j != 0) {
                iComputeUInt64Size = 0 + CodedOutputStream.computeUInt64Size(1, j);
            }
            long j2 = this.endAddress_;
            if (j2 != 0) {
                iComputeUInt64Size += CodedOutputStream.computeUInt64Size(2, j2);
            }
            long j3 = this.offset_;
            if (j3 != 0) {
                iComputeUInt64Size += CodedOutputStream.computeUInt64Size(3, j3);
            }
            boolean z = this.read_;
            if (z) {
                iComputeUInt64Size += CodedOutputStream.computeBoolSize(4, z);
            }
            boolean z2 = this.write_;
            if (z2) {
                iComputeUInt64Size += CodedOutputStream.computeBoolSize(5, z2);
            }
            boolean z3 = this.execute_;
            if (z3) {
                iComputeUInt64Size += CodedOutputStream.computeBoolSize(6, z3);
            }
            if (!getMappingNameBytes().isEmpty()) {
                iComputeUInt64Size += GeneratedMessageV3.computeStringSize(7, this.mappingName_);
            }
            if (!getBuildIdBytes().isEmpty()) {
                iComputeUInt64Size += GeneratedMessageV3.computeStringSize(8, this.buildId_);
            }
            long j4 = this.loadBias_;
            if (j4 != 0) {
                iComputeUInt64Size += CodedOutputStream.computeUInt64Size(9, j4);
            }
            int serializedSize = iComputeUInt64Size + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + Internal.hashLong(getBeginAddress())) * 37) + 2) * 53) + Internal.hashLong(getEndAddress())) * 37) + 3) * 53) + Internal.hashLong(getOffset())) * 37) + 4) * 53) + Internal.hashBoolean(getRead())) * 37) + 5) * 53) + Internal.hashBoolean(getWrite())) * 37) + 6) * 53) + Internal.hashBoolean(getExecute())) * 37) + 7) * 53) + getMappingName().hashCode()) * 37) + 8) * 53) + getBuildId().hashCode()) * 37) + 9) * 53) + Internal.hashLong(getLoadBias())) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public MemoryMapping(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396211IkS newBuilder(MemoryMapping memoryMapping) {
            C2396211IkS builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(memoryMapping);
            return builder;
        }

        public static MemoryMapping parseDelimitedFrom(InputStream inputStream) {
            return (MemoryMapping) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MemoryMapping parseFrom(CodedInputStream codedInputStream) {
            return (MemoryMapping) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MemoryMapping parseFrom(InputStream inputStream) {
            return (MemoryMapping) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MemoryMapping parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static MemoryMapping parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396211IkS newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396211IkS(builderParent);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            long j = this.beginAddress_;
            if (j != 0) {
                codedOutputStream.writeUInt64(1, j);
            }
            long j2 = this.endAddress_;
            if (j2 != 0) {
                codedOutputStream.writeUInt64(2, j2);
            }
            long j3 = this.offset_;
            if (j3 != 0) {
                codedOutputStream.writeUInt64(3, j3);
            }
            boolean z = this.read_;
            if (z) {
                codedOutputStream.writeBool(4, z);
            }
            boolean z2 = this.write_;
            if (z2) {
                codedOutputStream.writeBool(5, z2);
            }
            boolean z3 = this.execute_;
            if (z3) {
                codedOutputStream.writeBool(6, z3);
            }
            if (!getMappingNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 7, this.mappingName_);
            }
            if (!getBuildIdBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 8, this.buildId_);
            }
            long j4 = this.loadBias_;
            if (j4 != 0) {
                codedOutputStream.writeUInt64(9, j4);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static MemoryMapping parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MemoryMapping)) {
                return super.equals(obj);
            }
            MemoryMapping memoryMapping = (MemoryMapping) obj;
            if (getBeginAddress() == memoryMapping.getBeginAddress() && getEndAddress() == memoryMapping.getEndAddress() && getOffset() == memoryMapping.getOffset() && getRead() == memoryMapping.getRead() && getWrite() == memoryMapping.getWrite() && getExecute() == memoryMapping.getExecute() && getMappingName().equals(memoryMapping.getMappingName()) && getBuildId().equals(memoryMapping.getBuildId()) && getLoadBias() == memoryMapping.getLoadBias() && this.unknownFields.equals(memoryMapping.unknownFields)) {
                return true;
            }
            return false;
        }

        public static MemoryMapping parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (MemoryMapping) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public MemoryMapping(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                while (true) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0) {
                                break;
                            }
                            if (tag != 8) {
                                if (tag != 16) {
                                    if (tag != 24) {
                                        if (tag != 32) {
                                            if (tag != 40) {
                                                if (tag != 48) {
                                                    if (tag != 58) {
                                                        if (tag != 66) {
                                                            if (tag != 72) {
                                                                if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                                                    break;
                                                                }
                                                            } else {
                                                                this.loadBias_ = codedInputStream.readUInt64();
                                                            }
                                                        } else {
                                                            this.buildId_ = codedInputStream.readString();
                                                        }
                                                    } else {
                                                        this.mappingName_ = codedInputStream.readString();
                                                    }
                                                } else {
                                                    this.execute_ = codedInputStream.readBool();
                                                }
                                            } else {
                                                this.write_ = codedInputStream.readBool();
                                            }
                                        } else {
                                            this.read_ = codedInputStream.readBool();
                                        }
                                    } else {
                                        this.offset_ = codedInputStream.readUInt64();
                                    }
                                } else {
                                    this.endAddress_ = codedInputStream.readUInt64();
                                }
                            } else {
                                this.beginAddress_ = codedInputStream.readUInt64();
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom10", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.tom10", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static MemoryMapping parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MemoryMapping parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static MemoryMapping parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }
    }

    public static final class Register extends GeneratedMessageV3 implements InterfaceC2394711Ii2 {
        public static final Register DEFAULT_INSTANCE = new Register();
        public static final Parser<Register> PARSER = new AbstractParser<Register>() { // from class: X.1Ijd
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TombstoneProtos.Register(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public byte memoizedIsInitialized;
        public volatile Object name_;
        public long u64_;

        public static Register getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TombstoneProtos.LJIILJJIL;
        }

        public static Parser<Register> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public Register getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<Register> getParserForType() {
            return PARSER;
        }

        @Override // X.InterfaceC2394711Ii2
        public long getU64() {
            return this.u64_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static Register parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Register parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static C2396091IkG newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public Register() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJIILL;
            fieldAccessorTable.ensureFieldAccessorsInitialized(Register.class, C2396091IkG.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // X.InterfaceC2394711Ii2
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394711Ii2
        public ByteString getNameBytes() {
            Object obj = this.name_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.name_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396091IkG toBuilder() {
            C2394831IiE c2394831IiE = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396091IkG();
            }
            C2396091IkG c2396091IkG = new C2396091IkG();
            c2396091IkG.mergeFrom(this);
            return c2396091IkG;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt64Size = 0;
            if (!getNameBytes().isEmpty()) {
                iComputeUInt64Size = 0 + GeneratedMessageV3.computeStringSize(1, this.name_);
            }
            long j = this.u64_;
            if (j != 0) {
                iComputeUInt64Size += CodedOutputStream.computeUInt64Size(2, j);
            }
            int serializedSize = iComputeUInt64Size + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 37) + 2) * 53) + Internal.hashLong(getU64())) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396091IkG newBuilderForType() {
            return newBuilder();
        }

        public static C2396091IkG newBuilder(Register register) {
            C2396091IkG builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(register);
            return builder;
        }

        public static Register parseDelimitedFrom(InputStream inputStream) {
            return (Register) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Register parseFrom(InputStream inputStream) {
            return (Register) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public Register(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Register parseFrom(CodedInputStream codedInputStream) {
            return (Register) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Register parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Register)) {
                return super.equals(obj);
            }
            Register register = (Register) obj;
            if (getName().equals(register.getName()) && getU64() == register.getU64() && this.unknownFields.equals(register.unknownFields)) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
            }
            long j = this.u64_;
            if (j != 0) {
                codedOutputStream.writeUInt64(2, j);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static Register parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396091IkG newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396091IkG(builderParent);
        }

        public static Register parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static Register parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Register) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public Register(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                while (true) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag == 0) {
                                    break;
                                }
                                if (tag != 10) {
                                    if (tag != 16) {
                                        if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                            break;
                                        }
                                    } else {
                                        this.u64_ = codedInputStream.readUInt64();
                                    }
                                } else {
                                    this.name_ = codedInputStream.readString();
                                }
                            } catch (InvalidProtocolBufferException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom5", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                                e.setUnfinishedMessage(this);
                                throw e;
                            }
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.tom5", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static Register parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Register) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Register parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Register) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Register parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }
    }

    public static final class Signal extends GeneratedMessageV3 implements InterfaceC2394521Ihj {
        public static final Signal DEFAULT_INSTANCE = new Signal();
        public static final Parser<Signal> PARSER = new AbstractParser<Signal>() { // from class: X.1Ijw
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TombstoneProtos.Signal(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public volatile Object codeName_;
        public int code_;
        public long faultAddress_;
        public MemoryDump faultAdjacentMetadata_;
        public boolean hasFaultAddress_;
        public boolean hasSender_;
        public byte memoizedIsInitialized;
        public volatile Object name_;
        public int number_;
        public int senderPid_;
        public int senderUid_;

        public static Signal getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TombstoneProtos.LJI;
        }

        public static Parser<Signal> parser() {
            return PARSER;
        }

        @Override // X.InterfaceC2394521Ihj
        public int getCode() {
            return this.code_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public Signal getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394521Ihj
        public long getFaultAddress() {
            return this.faultAddress_;
        }

        @Override // X.InterfaceC2394521Ihj
        public boolean getHasFaultAddress() {
            return this.hasFaultAddress_;
        }

        @Override // X.InterfaceC2394521Ihj
        public boolean getHasSender() {
            return this.hasSender_;
        }

        @Override // X.InterfaceC2394521Ihj
        public int getNumber() {
            return this.number_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<Signal> getParserForType() {
            return PARSER;
        }

        @Override // X.InterfaceC2394521Ihj
        public int getSenderPid() {
            return this.senderPid_;
        }

        @Override // X.InterfaceC2394521Ihj
        public int getSenderUid() {
            return this.senderUid_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static Signal parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Signal parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static C2396201IkR newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // X.InterfaceC2394521Ihj
        public InterfaceC2394481Ihf getFaultAdjacentMetadataOrBuilder() {
            return getFaultAdjacentMetadata();
        }

        @Override // X.InterfaceC2394521Ihj
        public boolean hasFaultAdjacentMetadata() {
            if (this.faultAdjacentMetadata_ != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2394521Ihj
        public MemoryDump getFaultAdjacentMetadata() {
            MemoryDump memoryDump = this.faultAdjacentMetadata_;
            if (memoryDump == null) {
                return MemoryDump.getDefaultInstance();
            }
            return memoryDump;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJII;
            fieldAccessorTable.ensureFieldAccessorsInitialized(Signal.class, C2396201IkR.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public Signal() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
            this.codeName_ = "";
        }

        @Override // X.InterfaceC2394521Ihj
        public String getCodeName() {
            Object obj = this.codeName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.codeName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394521Ihj
        public ByteString getCodeNameBytes() {
            Object obj = this.codeName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.codeName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394521Ihj
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394521Ihj
        public ByteString getNameBytes() {
            Object obj = this.name_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.name_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396201IkR toBuilder() {
            C2394831IiE c2394831IiE = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396201IkR();
            }
            C2396201IkR c2396201IkR = new C2396201IkR();
            c2396201IkR.mergeFrom(this);
            return c2396201IkR;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396201IkR newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.number_;
            int iComputeMessageSize = 0;
            if (i2 != 0) {
                iComputeMessageSize = 0 + CodedOutputStream.computeInt32Size(1, i2);
            }
            if (!getNameBytes().isEmpty()) {
                iComputeMessageSize += GeneratedMessageV3.computeStringSize(2, this.name_);
            }
            int i3 = this.code_;
            if (i3 != 0) {
                iComputeMessageSize += CodedOutputStream.computeInt32Size(3, i3);
            }
            if (!getCodeNameBytes().isEmpty()) {
                iComputeMessageSize += GeneratedMessageV3.computeStringSize(4, this.codeName_);
            }
            boolean z = this.hasSender_;
            if (z) {
                iComputeMessageSize += CodedOutputStream.computeBoolSize(5, z);
            }
            int i4 = this.senderUid_;
            if (i4 != 0) {
                iComputeMessageSize += CodedOutputStream.computeInt32Size(6, i4);
            }
            int i5 = this.senderPid_;
            if (i5 != 0) {
                iComputeMessageSize += CodedOutputStream.computeInt32Size(7, i5);
            }
            boolean z2 = this.hasFaultAddress_;
            if (z2) {
                iComputeMessageSize += CodedOutputStream.computeBoolSize(8, z2);
            }
            long j = this.faultAddress_;
            if (j != 0) {
                iComputeMessageSize += CodedOutputStream.computeUInt64Size(9, j);
            }
            if (this.faultAdjacentMetadata_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(10, getFaultAdjacentMetadata());
            }
            int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getNumber()) * 37) + 2) * 53) + getName().hashCode()) * 37) + 3) * 53) + getCode()) * 37) + 4) * 53) + getCodeName().hashCode()) * 37) + 5) * 53) + Internal.hashBoolean(getHasSender())) * 37) + 6) * 53) + getSenderUid()) * 37) + 7) * 53) + getSenderPid()) * 37) + 8) * 53) + Internal.hashBoolean(getHasFaultAddress())) * 37) + 9) * 53) + Internal.hashLong(getFaultAddress());
            if (hasFaultAdjacentMetadata()) {
                iHashCode = (((iHashCode * 37) + 10) * 53) + getFaultAdjacentMetadata().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public Signal(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396201IkR newBuilder(Signal signal) {
            C2396201IkR builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(signal);
            return builder;
        }

        public static Signal parseDelimitedFrom(InputStream inputStream) {
            return (Signal) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Signal parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Signal parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static Signal parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static Signal parseFrom(CodedInputStream codedInputStream) {
            return (Signal) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396201IkR newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396201IkR(builderParent);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            int i = this.number_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            if (!getNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.name_);
            }
            int i2 = this.code_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(3, i2);
            }
            if (!getCodeNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.codeName_);
            }
            boolean z = this.hasSender_;
            if (z) {
                codedOutputStream.writeBool(5, z);
            }
            int i3 = this.senderUid_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(6, i3);
            }
            int i4 = this.senderPid_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(7, i4);
            }
            boolean z2 = this.hasFaultAddress_;
            if (z2) {
                codedOutputStream.writeBool(8, z2);
            }
            long j = this.faultAddress_;
            if (j != 0) {
                codedOutputStream.writeUInt64(9, j);
            }
            if (this.faultAdjacentMetadata_ != null) {
                codedOutputStream.writeMessage(10, getFaultAdjacentMetadata());
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static Signal parseFrom(InputStream inputStream) {
            return (Signal) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            boolean z;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Signal)) {
                return super.equals(obj);
            }
            Signal signal = (Signal) obj;
            if (getNumber() == signal.getNumber() && getName().equals(signal.getName()) && getCode() == signal.getCode() && getCodeName().equals(signal.getCodeName()) && getHasSender() == signal.getHasSender() && getSenderUid() == signal.getSenderUid() && getSenderPid() == signal.getSenderPid() && getHasFaultAddress() == signal.getHasFaultAddress() && getFaultAddress() == signal.getFaultAddress() && hasFaultAdjacentMetadata() == signal.hasFaultAdjacentMetadata()) {
                z = true;
            } else {
                z = false;
            }
            if (hasFaultAdjacentMetadata()) {
                if (!z || !getFaultAdjacentMetadata().equals(signal.getFaultAdjacentMetadata())) {
                    return false;
                }
            } else if (!z) {
                return false;
            }
            if (this.unknownFields.equals(signal.unknownFields)) {
                return true;
            }
            return false;
        }

        public static Signal parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Signal) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public Signal(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            C2396141IkL builder;
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                while (true) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            switch (tag) {
                                case 0:
                                    break;
                                case 8:
                                    this.number_ = codedInputStream.readInt32();
                                case 18:
                                    this.name_ = codedInputStream.readString();
                                case 24:
                                    this.code_ = codedInputStream.readInt32();
                                case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                    this.codeName_ = codedInputStream.readString();
                                case 40:
                                    this.hasSender_ = codedInputStream.readBool();
                                case 48:
                                    this.senderUid_ = codedInputStream.readInt32();
                                case 56:
                                    this.senderPid_ = codedInputStream.readInt32();
                                case 64:
                                    this.hasFaultAddress_ = codedInputStream.readBool();
                                case 72:
                                    this.faultAddress_ = codedInputStream.readUInt64();
                                case 82:
                                    MemoryDump memoryDump = this.faultAdjacentMetadata_;
                                    if (memoryDump != null) {
                                        builder = memoryDump.toBuilder();
                                    } else {
                                        builder = null;
                                    }
                                    MemoryDump memoryDump2 = (MemoryDump) codedInputStream.readMessage(MemoryDump.parser(), extensionRegistryLite);
                                    this.faultAdjacentMetadata_ = memoryDump2;
                                    if (builder != null) {
                                        builder.mergeFrom(memoryDump2);
                                        this.faultAdjacentMetadata_ = builder.buildPartial();
                                    }
                                default:
                                    if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                        break;
                                    }
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom12", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.tom12", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static Signal parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Signal) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Signal parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Signal) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Signal parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }
    }

    public static final class Thread extends GeneratedMessageV3 implements InterfaceC2394701Ii1 {
        public static final Thread DEFAULT_INSTANCE = new Thread();
        public static final Parser<Thread> PARSER = new AbstractParser<Thread>() { // from class: X.1Ije
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TombstoneProtos.Thread(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public LazyStringList backtraceNote_;
        public int bitField0_;
        public List<BacktraceFrame> currentBacktrace_;
        public int id_;
        public byte memoizedIsInitialized;
        public List<MemoryDump> memoryDump_;
        public volatile Object name_;
        public long pacEnabledKeys_;
        public List<Register> registers_;
        public long taggedAddrCtrl_;
        public LazyStringList unreadableElfFiles_;

        public static Thread getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TombstoneProtos.LJIILLIIL;
        }

        public static Parser<Thread> parser() {
            return PARSER;
        }

        @Override // X.InterfaceC2394701Ii1
        public ProtocolStringList getBacktraceNoteList() {
            return this.backtraceNote_;
        }

        @Override // X.InterfaceC2394701Ii1
        public List<BacktraceFrame> getCurrentBacktraceList() {
            return this.currentBacktrace_;
        }

        @Override // X.InterfaceC2394701Ii1
        public List<? extends InterfaceC2394491Ihg> getCurrentBacktraceOrBuilderList() {
            return this.currentBacktrace_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public Thread getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394701Ii1
        public int getId() {
            return this.id_;
        }

        @Override // X.InterfaceC2394701Ii1
        public List<MemoryDump> getMemoryDumpList() {
            return this.memoryDump_;
        }

        @Override // X.InterfaceC2394701Ii1
        public List<? extends InterfaceC2394481Ihf> getMemoryDumpOrBuilderList() {
            return this.memoryDump_;
        }

        @Override // X.InterfaceC2394701Ii1
        public long getPacEnabledKeys() {
            return this.pacEnabledKeys_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<Thread> getParserForType() {
            return PARSER;
        }

        @Override // X.InterfaceC2394701Ii1
        public List<Register> getRegistersList() {
            return this.registers_;
        }

        @Override // X.InterfaceC2394701Ii1
        public List<? extends InterfaceC2394711Ii2> getRegistersOrBuilderList() {
            return this.registers_;
        }

        @Override // X.InterfaceC2394701Ii1
        public long getTaggedAddrCtrl() {
            return this.taggedAddrCtrl_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // X.InterfaceC2394701Ii1
        public ProtocolStringList getUnreadableElfFilesList() {
            return this.unreadableElfFiles_;
        }

        public static Thread parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Thread parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static C2396121IkJ newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // X.InterfaceC2394701Ii1
        public int getBacktraceNoteCount() {
            return this.backtraceNote_.size();
        }

        @Override // X.InterfaceC2394701Ii1
        public int getCurrentBacktraceCount() {
            return this.currentBacktrace_.size();
        }

        @Override // X.InterfaceC2394701Ii1
        public int getMemoryDumpCount() {
            return this.memoryDump_.size();
        }

        @Override // X.InterfaceC2394701Ii1
        public int getRegistersCount() {
            return this.registers_.size();
        }

        @Override // X.InterfaceC2394701Ii1
        public int getUnreadableElfFilesCount() {
            return this.unreadableElfFiles_.size();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJIIZILJ;
            fieldAccessorTable.ensureFieldAccessorsInitialized(Thread.class, C2396121IkJ.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // X.InterfaceC2394701Ii1
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394701Ii1
        public ByteString getNameBytes() {
            Object obj = this.name_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.name_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396121IkJ toBuilder() {
            C2394831IiE c2394831IiE = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396121IkJ();
            }
            C2396121IkJ c2396121IkJ = new C2396121IkJ();
            c2396121IkJ.mergeFrom(this);
            return c2396121IkJ;
        }

        public Thread() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
            this.registers_ = Collections.emptyList();
            LazyStringList lazyStringList = LazyStringArrayList.EMPTY;
            this.backtraceNote_ = lazyStringList;
            this.unreadableElfFiles_ = lazyStringList;
            this.currentBacktrace_ = Collections.emptyList();
            this.memoryDump_ = Collections.emptyList();
            this.taggedAddrCtrl_ = 0L;
            this.pacEnabledKeys_ = 0L;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396121IkJ newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int iComputeInt64Size;
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.id_;
            if (i2 != 0) {
                iComputeInt64Size = CodedOutputStream.computeInt32Size(1, i2);
            } else {
                iComputeInt64Size = 0;
            }
            if (!getNameBytes().isEmpty()) {
                iComputeInt64Size += GeneratedMessageV3.computeStringSize(2, this.name_);
            }
            for (int i3 = 0; i3 < this.registers_.size(); i3++) {
                iComputeInt64Size += CodedOutputStream.computeMessageSize(3, this.registers_.get(i3));
            }
            for (int i4 = 0; i4 < this.currentBacktrace_.size(); i4++) {
                iComputeInt64Size += CodedOutputStream.computeMessageSize(4, this.currentBacktrace_.get(i4));
            }
            for (int i5 = 0; i5 < this.memoryDump_.size(); i5++) {
                iComputeInt64Size += CodedOutputStream.computeMessageSize(5, this.memoryDump_.get(i5));
            }
            long j = this.taggedAddrCtrl_;
            if (j != 0) {
                iComputeInt64Size += CodedOutputStream.computeInt64Size(6, j);
            }
            int iComputeStringSizeNoTag = 0;
            for (int i6 = 0; i6 < this.backtraceNote_.size(); i6++) {
                iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.backtraceNote_.getRaw(i6));
            }
            int size = iComputeInt64Size + iComputeStringSizeNoTag + getBacktraceNoteList().size();
            long j2 = this.pacEnabledKeys_;
            if (j2 != 0) {
                size += CodedOutputStream.computeInt64Size(8, j2);
            }
            int iComputeStringSizeNoTag2 = 0;
            for (int i7 = 0; i7 < this.unreadableElfFiles_.size(); i7++) {
                iComputeStringSizeNoTag2 += GeneratedMessageV3.computeStringSizeNoTag(this.unreadableElfFiles_.getRaw(i7));
            }
            int size2 = size + iComputeStringSizeNoTag2 + getUnreadableElfFilesList().size() + this.unknownFields.getSerializedSize();
            this.memoizedSize = size2;
            return size2;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getId()) * 37) + 2) * 53) + getName().hashCode();
            if (getRegistersCount() > 0) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getRegistersList().hashCode();
            }
            if (getBacktraceNoteCount() > 0) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + getBacktraceNoteList().hashCode();
            }
            if (getUnreadableElfFilesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 9) * 53) + getUnreadableElfFilesList().hashCode();
            }
            if (getCurrentBacktraceCount() > 0) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + getCurrentBacktraceList().hashCode();
            }
            if (getMemoryDumpCount() > 0) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + getMemoryDumpList().hashCode();
            }
            int iHashLong = (((((((((iHashCode * 37) + 6) * 53) + Internal.hashLong(getTaggedAddrCtrl())) * 37) + 8) * 53) + Internal.hashLong(getPacEnabledKeys())) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashLong;
            return iHashLong;
        }

        @Override // X.InterfaceC2394701Ii1
        public ByteString getBacktraceNoteBytes(int i) {
            return this.backtraceNote_.getByteString(i);
        }

        @Override // X.InterfaceC2394701Ii1
        public ByteString getUnreadableElfFilesBytes(int i) {
            return this.unreadableElfFiles_.getByteString(i);
        }

        public Thread(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396121IkJ newBuilder(Thread thread) {
            C2396121IkJ builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(thread);
            return builder;
        }

        public static Thread parseDelimitedFrom(InputStream inputStream) {
            return (Thread) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Thread parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        @Override // X.InterfaceC2394701Ii1
        public String getBacktraceNote(int i) {
            return this.backtraceNote_.get(i);
        }

        @Override // X.InterfaceC2394701Ii1
        public BacktraceFrame getCurrentBacktrace(int i) {
            return this.currentBacktrace_.get(i);
        }

        @Override // X.InterfaceC2394701Ii1
        public InterfaceC2394491Ihg getCurrentBacktraceOrBuilder(int i) {
            return this.currentBacktrace_.get(i);
        }

        @Override // X.InterfaceC2394701Ii1
        public MemoryDump getMemoryDump(int i) {
            return this.memoryDump_.get(i);
        }

        @Override // X.InterfaceC2394701Ii1
        public InterfaceC2394481Ihf getMemoryDumpOrBuilder(int i) {
            return this.memoryDump_.get(i);
        }

        @Override // X.InterfaceC2394701Ii1
        public Register getRegisters(int i) {
            return this.registers_.get(i);
        }

        @Override // X.InterfaceC2394701Ii1
        public InterfaceC2394711Ii2 getRegistersOrBuilder(int i) {
            return this.registers_.get(i);
        }

        @Override // X.InterfaceC2394701Ii1
        public String getUnreadableElfFiles(int i) {
            return this.unreadableElfFiles_.get(i);
        }

        public static Thread parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Thread parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static Thread parseFrom(InputStream inputStream) {
            return (Thread) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396121IkJ newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396121IkJ(builderParent);
        }

        public static Thread parseFrom(CodedInputStream codedInputStream) {
            return (Thread) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Thread)) {
                return super.equals(obj);
            }
            Thread thread = (Thread) obj;
            if (getId() == thread.getId() && getName().equals(thread.getName()) && getRegistersList().equals(thread.getRegistersList()) && getBacktraceNoteList().equals(thread.getBacktraceNoteList()) && getUnreadableElfFilesList().equals(thread.getUnreadableElfFilesList()) && getCurrentBacktraceList().equals(thread.getCurrentBacktraceList()) && getMemoryDumpList().equals(thread.getMemoryDumpList()) && getTaggedAddrCtrl() == thread.getTaggedAddrCtrl() && getPacEnabledKeys() == thread.getPacEnabledKeys() && this.unknownFields.equals(thread.unknownFields)) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            int i = this.id_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            if (!getNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.name_);
            }
            for (int i2 = 0; i2 < this.registers_.size(); i2++) {
                codedOutputStream.writeMessage(3, this.registers_.get(i2));
            }
            for (int i3 = 0; i3 < this.currentBacktrace_.size(); i3++) {
                codedOutputStream.writeMessage(4, this.currentBacktrace_.get(i3));
            }
            for (int i4 = 0; i4 < this.memoryDump_.size(); i4++) {
                codedOutputStream.writeMessage(5, this.memoryDump_.get(i4));
            }
            long j = this.taggedAddrCtrl_;
            if (j != 0) {
                codedOutputStream.writeInt64(6, j);
            }
            for (int i5 = 0; i5 < this.backtraceNote_.size(); i5++) {
                GeneratedMessageV3.writeString(codedOutputStream, 7, this.backtraceNote_.getRaw(i5));
            }
            long j2 = this.pacEnabledKeys_;
            if (j2 != 0) {
                codedOutputStream.writeInt64(8, j2);
            }
            for (int i6 = 0; i6 < this.unreadableElfFiles_.size(); i6++) {
                GeneratedMessageV3.writeString(codedOutputStream, 9, this.unreadableElfFiles_.getRaw(i6));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static Thread parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Thread) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public Thread(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z = false;
                int i = 0;
                while (true) {
                    if (z) {
                        break;
                    }
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag != 8) {
                                    if (tag != 18) {
                                        if (tag != 26) {
                                            if (tag != 34) {
                                                if (tag != 42) {
                                                    if (tag != 48) {
                                                        if (tag != 58) {
                                                            if (tag != 64) {
                                                                if (tag != 74) {
                                                                    if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                                                    }
                                                                } else {
                                                                    String string = codedInputStream.readString();
                                                                    if ((i & 16) != 16) {
                                                                        this.unreadableElfFiles_ = new LazyStringArrayList();
                                                                        i |= 16;
                                                                    }
                                                                    this.unreadableElfFiles_.add((LazyStringList) string);
                                                                }
                                                            } else {
                                                                this.pacEnabledKeys_ = codedInputStream.readInt64();
                                                            }
                                                        } else {
                                                            String string2 = codedInputStream.readString();
                                                            if ((i & 8) != 8) {
                                                                this.backtraceNote_ = new LazyStringArrayList();
                                                                i |= 8;
                                                            }
                                                            this.backtraceNote_.add((LazyStringList) string2);
                                                        }
                                                    } else {
                                                        this.taggedAddrCtrl_ = codedInputStream.readInt64();
                                                    }
                                                } else {
                                                    if ((i & 64) != 64) {
                                                        this.memoryDump_ = new ArrayList();
                                                        i |= 64;
                                                    }
                                                    this.memoryDump_.add((MemoryDump) codedInputStream.readMessage(MemoryDump.parser(), extensionRegistryLite));
                                                }
                                            } else {
                                                if ((i & 32) != 32) {
                                                    this.currentBacktrace_ = new ArrayList();
                                                    i |= 32;
                                                }
                                                this.currentBacktrace_.add((BacktraceFrame) codedInputStream.readMessage(BacktraceFrame.parser(), extensionRegistryLite));
                                            }
                                        } else {
                                            if ((i & 4) != 4) {
                                                this.registers_ = new ArrayList();
                                                i |= 4;
                                            }
                                            this.registers_.add((Register) codedInputStream.readMessage(Register.parser(), extensionRegistryLite));
                                        }
                                    } else {
                                        this.name_ = codedInputStream.readString();
                                    }
                                } else {
                                    this.id_ = codedInputStream.readInt32();
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.tom", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        if ((i & 4) == 4) {
                            this.registers_ = Collections.unmodifiableList(this.registers_);
                        }
                        if ((i & 32) == 32) {
                            this.currentBacktrace_ = Collections.unmodifiableList(this.currentBacktrace_);
                        }
                        if ((i & 64) == 64) {
                            this.memoryDump_ = Collections.unmodifiableList(this.memoryDump_);
                        }
                        if ((i & 8) == 8) {
                            this.backtraceNote_ = this.backtraceNote_.getUnmodifiableView();
                        }
                        if ((i & 16) == 16) {
                            this.unreadableElfFiles_ = this.unreadableElfFiles_.getUnmodifiableView();
                        }
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static Thread parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Thread) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Thread parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Thread) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Thread parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }
    }

    public static final class Tombstone extends GeneratedMessageV3 implements InterfaceC2394801IiB {
        public static final Tombstone DEFAULT_INSTANCE = new Tombstone();
        public static final Parser<Tombstone> PARSER = new AbstractParser<Tombstone>() { // from class: X.1Ijo
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TombstoneProtos.Tombstone(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public volatile Object abortMessage_;
        public int arch_;
        public int bitField0_;
        public volatile Object buildFingerprint_;
        public List<Cause> causes_;
        public LazyStringList commandLine_;
        public List<CrashDetail> crashDetails_;
        public int guestArch_;
        public MapField<Integer, Thread> guestThreads_;
        public boolean hasBeen16KbMode_;
        public List<LogBuffer> logBuffers_;
        public byte memoizedIsInitialized;
        public List<MemoryMapping> memoryMappings_;
        public List<FD> openFds_;
        public int pageSize_;
        public int pid_;
        public int processUptime_;
        public volatile Object revision_;
        public volatile Object selinuxLabel_;
        public Signal signalInfo_;
        public MapField<Integer, Thread> threads_;
        public int tid_;
        public volatile Object timestamp_;
        public int uid_;

        public static Tombstone getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TombstoneProtos.LIZJ;
        }

        public static Parser<Tombstone> parser() {
            return PARSER;
        }

        @Override // X.InterfaceC2394801IiB
        public int getArchValue() {
            return this.arch_;
        }

        @Override // X.InterfaceC2394801IiB
        public List<Cause> getCausesList() {
            return this.causes_;
        }

        @Override // X.InterfaceC2394801IiB
        public List<? extends InterfaceC2394451Ihc> getCausesOrBuilderList() {
            return this.causes_;
        }

        @Override // X.InterfaceC2394801IiB
        public ProtocolStringList getCommandLineList() {
            return this.commandLine_;
        }

        @Override // X.InterfaceC2394801IiB
        public List<CrashDetail> getCrashDetailsList() {
            return this.crashDetails_;
        }

        @Override // X.InterfaceC2394801IiB
        public List<? extends InterfaceC2394501Ihh> getCrashDetailsOrBuilderList() {
            return this.crashDetails_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public Tombstone getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394801IiB
        public int getGuestArchValue() {
            return this.guestArch_;
        }

        @Override // X.InterfaceC2394801IiB
        public boolean getHasBeen16KbMode() {
            return this.hasBeen16KbMode_;
        }

        @Override // X.InterfaceC2394801IiB
        public List<LogBuffer> getLogBuffersList() {
            return this.logBuffers_;
        }

        @Override // X.InterfaceC2394801IiB
        public List<? extends InterfaceC2394531Ihk> getLogBuffersOrBuilderList() {
            return this.logBuffers_;
        }

        @Override // X.InterfaceC2394801IiB
        public List<MemoryMapping> getMemoryMappingsList() {
            return this.memoryMappings_;
        }

        @Override // X.InterfaceC2394801IiB
        public List<? extends InterfaceC2394781Ii9> getMemoryMappingsOrBuilderList() {
            return this.memoryMappings_;
        }

        @Override // X.InterfaceC2394801IiB
        public List<FD> getOpenFdsList() {
            return this.openFds_;
        }

        @Override // X.InterfaceC2394801IiB
        public List<? extends InterfaceC2394511Ihi> getOpenFdsOrBuilderList() {
            return this.openFds_;
        }

        @Override // X.InterfaceC2394801IiB
        public int getPageSize() {
            return this.pageSize_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<Tombstone> getParserForType() {
            return PARSER;
        }

        @Override // X.InterfaceC2394801IiB
        public int getPid() {
            return this.pid_;
        }

        @Override // X.InterfaceC2394801IiB
        public int getProcessUptime() {
            return this.processUptime_;
        }

        @Override // X.InterfaceC2394801IiB
        public int getTid() {
            return this.tid_;
        }

        @Override // X.InterfaceC2394801IiB
        public int getUid() {
            return this.uid_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static Tombstone parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Tombstone parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static C2396191IkQ newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // X.InterfaceC2394801IiB
        public int getCausesCount() {
            return this.causes_.size();
        }

        @Override // X.InterfaceC2394801IiB
        public int getCommandLineCount() {
            return this.commandLine_.size();
        }

        @Override // X.InterfaceC2394801IiB
        public int getCrashDetailsCount() {
            return this.crashDetails_.size();
        }

        @Override // X.InterfaceC2394801IiB
        public Map<Integer, Thread> getGuestThreads() {
            return getGuestThreadsMap();
        }

        @Override // X.InterfaceC2394801IiB
        public int getLogBuffersCount() {
            return this.logBuffers_.size();
        }

        @Override // X.InterfaceC2394801IiB
        public int getMemoryMappingsCount() {
            return this.memoryMappings_.size();
        }

        @Override // X.InterfaceC2394801IiB
        public int getOpenFdsCount() {
            return this.openFds_.size();
        }

        @Override // X.InterfaceC2394801IiB
        public InterfaceC2394521Ihj getSignalInfoOrBuilder() {
            return getSignalInfo();
        }

        @Override // X.InterfaceC2394801IiB
        public Map<Integer, Thread> getThreads() {
            return getThreadsMap();
        }

        @Override // X.InterfaceC2394801IiB
        public boolean hasSignalInfo() {
            if (this.signalInfo_ != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2394801IiB
        public Architecture getArch() {
            Architecture architectureValueOf = Architecture.valueOf(this.arch_);
            if (architectureValueOf == null) {
                return Architecture.UNRECOGNIZED;
            }
            return architectureValueOf;
        }

        @Override // X.InterfaceC2394801IiB
        public Architecture getGuestArch() {
            Architecture architectureValueOf = Architecture.valueOf(this.guestArch_);
            if (architectureValueOf == null) {
                return Architecture.UNRECOGNIZED;
            }
            return architectureValueOf;
        }

        @Override // X.InterfaceC2394801IiB
        public int getGuestThreadsCount() {
            return internalGetGuestThreads().getMap().size();
        }

        @Override // X.InterfaceC2394801IiB
        public Map<Integer, Thread> getGuestThreadsMap() {
            return internalGetGuestThreads().getMap();
        }

        @Override // X.InterfaceC2394801IiB
        public Signal getSignalInfo() {
            Signal signal = this.signalInfo_;
            if (signal == null) {
                return Signal.getDefaultInstance();
            }
            return signal;
        }

        @Override // X.InterfaceC2394801IiB
        public int getThreadsCount() {
            return internalGetThreads().getMap().size();
        }

        @Override // X.InterfaceC2394801IiB
        public Map<Integer, Thread> getThreadsMap() {
            return internalGetThreads().getMap();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LIZLLL;
            fieldAccessorTable.ensureFieldAccessorsInitialized(Tombstone.class, C2396191IkQ.class);
            return fieldAccessorTable;
        }

        public MapField<Integer, Thread> internalGetGuestThreads() {
            MapField<Integer, Thread> mapField = this.guestThreads_;
            if (mapField == null) {
                return MapField.emptyMapField(C2394861IiH.LIZ);
            }
            return mapField;
        }

        public MapField<Integer, Thread> internalGetThreads() {
            MapField<Integer, Thread> mapField = this.threads_;
            if (mapField == null) {
                return MapField.emptyMapField(C2394871IiI.LIZ);
            }
            return mapField;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // X.InterfaceC2394801IiB
        public String getAbortMessage() {
            Object obj = this.abortMessage_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.abortMessage_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394801IiB
        public ByteString getAbortMessageBytes() {
            Object obj = this.abortMessage_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.abortMessage_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394801IiB
        public String getBuildFingerprint() {
            Object obj = this.buildFingerprint_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.buildFingerprint_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394801IiB
        public ByteString getBuildFingerprintBytes() {
            Object obj = this.buildFingerprint_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.buildFingerprint_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394801IiB
        public String getRevision() {
            Object obj = this.revision_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.revision_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394801IiB
        public ByteString getRevisionBytes() {
            Object obj = this.revision_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.revision_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394801IiB
        public String getSelinuxLabel() {
            Object obj = this.selinuxLabel_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.selinuxLabel_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394801IiB
        public ByteString getSelinuxLabelBytes() {
            Object obj = this.selinuxLabel_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.selinuxLabel_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394801IiB
        public String getTimestamp() {
            Object obj = this.timestamp_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.timestamp_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394801IiB
        public ByteString getTimestampBytes() {
            Object obj = this.timestamp_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.timestamp_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396191IkQ toBuilder() {
            C2394831IiE c2394831IiE = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396191IkQ();
            }
            C2396191IkQ c2396191IkQ = new C2396191IkQ();
            c2396191IkQ.mergeFrom(this);
            return c2396191IkQ;
        }

        public Tombstone() {
            this.memoizedIsInitialized = (byte) -1;
            this.buildFingerprint_ = "";
            this.revision_ = "";
            this.timestamp_ = "";
            this.selinuxLabel_ = "";
            this.commandLine_ = LazyStringArrayList.EMPTY;
            this.abortMessage_ = "";
            this.crashDetails_ = Collections.emptyList();
            this.causes_ = Collections.emptyList();
            this.memoryMappings_ = Collections.emptyList();
            this.logBuffers_ = Collections.emptyList();
            this.openFds_ = Collections.emptyList();
            this.pageSize_ = 0;
            this.hasBeen16KbMode_ = false;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396191IkQ newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.arch_) * 37) + 24) * 53) + this.guestArch_) * 37) + 2) * 53) + getBuildFingerprint().hashCode()) * 37) + 3) * 53) + getRevision().hashCode()) * 37) + 4) * 53) + getTimestamp().hashCode()) * 37) + 5) * 53) + getPid()) * 37) + 6) * 53) + getTid()) * 37) + 7) * 53) + getUid()) * 37) + 8) * 53) + getSelinuxLabel().hashCode();
            if (getCommandLineCount() > 0) {
                iHashCode = (((iHashCode * 37) + 9) * 53) + getCommandLineList().hashCode();
            }
            int processUptime = (((iHashCode * 37) + 20) * 53) + getProcessUptime();
            if (hasSignalInfo()) {
                processUptime = (((processUptime * 37) + 10) * 53) + getSignalInfo().hashCode();
            }
            int iHashCode2 = (((processUptime * 37) + 14) * 53) + getAbortMessage().hashCode();
            if (getCrashDetailsCount() > 0) {
                iHashCode2 = (((iHashCode2 * 37) + 21) * 53) + getCrashDetailsList().hashCode();
            }
            if (getCausesCount() > 0) {
                iHashCode2 = (((iHashCode2 * 37) + 15) * 53) + getCausesList().hashCode();
            }
            if (!internalGetThreads().getMap().isEmpty()) {
                iHashCode2 = (((iHashCode2 * 37) + 16) * 53) + internalGetThreads().hashCode();
            }
            if (!internalGetGuestThreads().getMap().isEmpty()) {
                iHashCode2 = (((iHashCode2 * 37) + 25) * 53) + internalGetGuestThreads().hashCode();
            }
            if (getMemoryMappingsCount() > 0) {
                iHashCode2 = (((iHashCode2 * 37) + 17) * 53) + getMemoryMappingsList().hashCode();
            }
            if (getLogBuffersCount() > 0) {
                iHashCode2 = (((iHashCode2 * 37) + 18) * 53) + getLogBuffersList().hashCode();
            }
            if (getOpenFdsCount() > 0) {
                iHashCode2 = (((iHashCode2 * 37) + 19) * 53) + getOpenFdsList().hashCode();
            }
            int pageSize = (((((((((iHashCode2 * 37) + 22) * 53) + getPageSize()) * 37) + 23) * 53) + Internal.hashBoolean(getHasBeen16KbMode())) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = pageSize;
            return pageSize;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int iComputeStringSize;
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            if (this.arch_ != Architecture.ARM32.getNumber()) {
                iComputeStringSize = CodedOutputStream.computeEnumSize(1, this.arch_);
            } else {
                iComputeStringSize = 0;
            }
            if (!getBuildFingerprintBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.buildFingerprint_);
            }
            if (!getRevisionBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.revision_);
            }
            if (!getTimestampBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.timestamp_);
            }
            int i2 = this.pid_;
            if (i2 != 0) {
                iComputeStringSize += CodedOutputStream.computeUInt32Size(5, i2);
            }
            int i3 = this.tid_;
            if (i3 != 0) {
                iComputeStringSize += CodedOutputStream.computeUInt32Size(6, i3);
            }
            int i4 = this.uid_;
            if (i4 != 0) {
                iComputeStringSize += CodedOutputStream.computeUInt32Size(7, i4);
            }
            if (!getSelinuxLabelBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(8, this.selinuxLabel_);
            }
            int iComputeStringSizeNoTag = 0;
            for (int i5 = 0; i5 < this.commandLine_.size(); i5++) {
                iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.commandLine_.getRaw(i5));
            }
            int size = iComputeStringSize + iComputeStringSizeNoTag + getCommandLineList().size();
            if (this.signalInfo_ != null) {
                size += CodedOutputStream.computeMessageSize(10, getSignalInfo());
            }
            if (!getAbortMessageBytes().isEmpty()) {
                size += GeneratedMessageV3.computeStringSize(14, this.abortMessage_);
            }
            for (int i6 = 0; i6 < this.causes_.size(); i6++) {
                size += CodedOutputStream.computeMessageSize(15, this.causes_.get(i6));
            }
            for (Map.Entry<Integer, Thread> entry : internalGetThreads().getMap().entrySet()) {
                MapEntry.Builder<Integer, Thread> builderNewBuilderForType = C2394871IiI.LIZ.newBuilderForType();
                builderNewBuilderForType.setKey(entry.getKey());
                builderNewBuilderForType.setValue(entry.getValue());
                size += CodedOutputStream.computeMessageSize(16, builderNewBuilderForType.build());
            }
            for (int i7 = 0; i7 < this.memoryMappings_.size(); i7++) {
                size += CodedOutputStream.computeMessageSize(17, this.memoryMappings_.get(i7));
            }
            for (int i8 = 0; i8 < this.logBuffers_.size(); i8++) {
                size += CodedOutputStream.computeMessageSize(18, this.logBuffers_.get(i8));
            }
            for (int i9 = 0; i9 < this.openFds_.size(); i9++) {
                size += CodedOutputStream.computeMessageSize(19, this.openFds_.get(i9));
            }
            int i10 = this.processUptime_;
            if (i10 != 0) {
                size += CodedOutputStream.computeUInt32Size(20, i10);
            }
            for (int i11 = 0; i11 < this.crashDetails_.size(); i11++) {
                size += CodedOutputStream.computeMessageSize(21, this.crashDetails_.get(i11));
            }
            int i12 = this.pageSize_;
            if (i12 != 0) {
                size += CodedOutputStream.computeUInt32Size(22, i12);
            }
            boolean z = this.hasBeen16KbMode_;
            if (z) {
                size += CodedOutputStream.computeBoolSize(23, z);
            }
            if (this.guestArch_ != Architecture.ARM32.getNumber()) {
                size += CodedOutputStream.computeEnumSize(24, this.guestArch_);
            }
            for (Map.Entry<Integer, Thread> entry2 : internalGetGuestThreads().getMap().entrySet()) {
                MapEntry.Builder<Integer, Thread> builderNewBuilderForType2 = C2394861IiH.LIZ.newBuilderForType();
                builderNewBuilderForType2.setKey(entry2.getKey());
                builderNewBuilderForType2.setValue(entry2.getValue());
                size += CodedOutputStream.computeMessageSize(25, builderNewBuilderForType2.build());
            }
            int serializedSize = size + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // X.InterfaceC2394801IiB
        public ByteString getCommandLineBytes(int i) {
            return this.commandLine_.getByteString(i);
        }

        public Tombstone(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396191IkQ newBuilder(Tombstone tombstone) {
            C2396191IkQ builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(tombstone);
            return builder;
        }

        public static Tombstone parseDelimitedFrom(InputStream inputStream) {
            return (Tombstone) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Tombstone parseFrom(InputStream inputStream) {
            return (Tombstone) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        @Override // X.InterfaceC2394801IiB
        public Cause getCauses(int i) {
            return this.causes_.get(i);
        }

        @Override // X.InterfaceC2394801IiB
        public InterfaceC2394451Ihc getCausesOrBuilder(int i) {
            return this.causes_.get(i);
        }

        @Override // X.InterfaceC2394801IiB
        public String getCommandLine(int i) {
            return this.commandLine_.get(i);
        }

        @Override // X.InterfaceC2394801IiB
        public CrashDetail getCrashDetails(int i) {
            return this.crashDetails_.get(i);
        }

        @Override // X.InterfaceC2394801IiB
        public InterfaceC2394501Ihh getCrashDetailsOrBuilder(int i) {
            return this.crashDetails_.get(i);
        }

        @Override // X.InterfaceC2394801IiB
        public LogBuffer getLogBuffers(int i) {
            return this.logBuffers_.get(i);
        }

        @Override // X.InterfaceC2394801IiB
        public InterfaceC2394531Ihk getLogBuffersOrBuilder(int i) {
            return this.logBuffers_.get(i);
        }

        @Override // X.InterfaceC2394801IiB
        public MemoryMapping getMemoryMappings(int i) {
            return this.memoryMappings_.get(i);
        }

        @Override // X.InterfaceC2394801IiB
        public InterfaceC2394781Ii9 getMemoryMappingsOrBuilder(int i) {
            return this.memoryMappings_.get(i);
        }

        @Override // X.InterfaceC2394801IiB
        public FD getOpenFds(int i) {
            return this.openFds_.get(i);
        }

        @Override // X.InterfaceC2394801IiB
        public InterfaceC2394511Ihi getOpenFdsOrBuilder(int i) {
            return this.openFds_.get(i);
        }

        public static Tombstone parseFrom(CodedInputStream codedInputStream) {
            return (Tombstone) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        @Override // X.InterfaceC2394801IiB
        public boolean containsGuestThreads(int i) {
            return internalGetGuestThreads().getMap().containsKey(Integer.valueOf(i));
        }

        @Override // X.InterfaceC2394801IiB
        public boolean containsThreads(int i) {
            return internalGetThreads().getMap().containsKey(Integer.valueOf(i));
        }

        public static Tombstone parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        @Override // X.InterfaceC2394801IiB
        public Thread getGuestThreadsOrThrow(int i) {
            Map<Integer, Thread> map = internalGetGuestThreads().getMap();
            if (map.containsKey(Integer.valueOf(i))) {
                return map.get(Integer.valueOf(i));
            }
            throw new IllegalArgumentException();
        }

        @Override // X.InterfaceC2394801IiB
        public Thread getThreadsOrThrow(int i) {
            Map<Integer, Thread> map = internalGetThreads().getMap();
            if (map.containsKey(Integer.valueOf(i))) {
                return map.get(Integer.valueOf(i));
            }
            throw new IllegalArgumentException();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public MapField internalGetMapField(int i) {
            if (i != 16) {
                if (i == 25) {
                    return internalGetGuestThreads();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid map field number: ");
                sb.append(i);
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
            return internalGetThreads();
        }

        public static Tombstone parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396191IkQ newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396191IkQ(builderParent);
        }

        public static Tombstone parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            boolean z;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Tombstone)) {
                return super.equals(obj);
            }
            Tombstone tombstone = (Tombstone) obj;
            if (this.arch_ == tombstone.arch_ && this.guestArch_ == tombstone.guestArch_ && getBuildFingerprint().equals(tombstone.getBuildFingerprint()) && getRevision().equals(tombstone.getRevision()) && getTimestamp().equals(tombstone.getTimestamp()) && getPid() == tombstone.getPid() && getTid() == tombstone.getTid() && getUid() == tombstone.getUid() && getSelinuxLabel().equals(tombstone.getSelinuxLabel()) && getCommandLineList().equals(tombstone.getCommandLineList()) && getProcessUptime() == tombstone.getProcessUptime() && hasSignalInfo() == tombstone.hasSignalInfo()) {
                z = true;
            } else {
                z = false;
            }
            if (hasSignalInfo()) {
                if (!z || !getSignalInfo().equals(tombstone.getSignalInfo())) {
                    return false;
                }
            } else if (!z) {
                return false;
            }
            if (getAbortMessage().equals(tombstone.getAbortMessage()) && getCrashDetailsList().equals(tombstone.getCrashDetailsList()) && getCausesList().equals(tombstone.getCausesList()) && internalGetThreads().equals(tombstone.internalGetThreads()) && internalGetGuestThreads().equals(tombstone.internalGetGuestThreads()) && getMemoryMappingsList().equals(tombstone.getMemoryMappingsList()) && getLogBuffersList().equals(tombstone.getLogBuffersList()) && getOpenFdsList().equals(tombstone.getOpenFdsList()) && getPageSize() == tombstone.getPageSize() && getHasBeen16KbMode() == tombstone.getHasBeen16KbMode() && this.unknownFields.equals(tombstone.unknownFields)) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (this.arch_ != Architecture.ARM32.getNumber()) {
                codedOutputStream.writeEnum(1, this.arch_);
            }
            if (!getBuildFingerprintBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.buildFingerprint_);
            }
            if (!getRevisionBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.revision_);
            }
            if (!getTimestampBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.timestamp_);
            }
            int i = this.pid_;
            if (i != 0) {
                codedOutputStream.writeUInt32(5, i);
            }
            int i2 = this.tid_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(6, i2);
            }
            int i3 = this.uid_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(7, i3);
            }
            if (!getSelinuxLabelBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 8, this.selinuxLabel_);
            }
            for (int i4 = 0; i4 < this.commandLine_.size(); i4++) {
                GeneratedMessageV3.writeString(codedOutputStream, 9, this.commandLine_.getRaw(i4));
            }
            if (this.signalInfo_ != null) {
                codedOutputStream.writeMessage(10, getSignalInfo());
            }
            if (!getAbortMessageBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 14, this.abortMessage_);
            }
            for (int i5 = 0; i5 < this.causes_.size(); i5++) {
                codedOutputStream.writeMessage(15, this.causes_.get(i5));
            }
            GeneratedMessageV3.serializeIntegerMapTo(codedOutputStream, internalGetThreads(), C2394871IiI.LIZ, 16);
            for (int i6 = 0; i6 < this.memoryMappings_.size(); i6++) {
                codedOutputStream.writeMessage(17, this.memoryMappings_.get(i6));
            }
            for (int i7 = 0; i7 < this.logBuffers_.size(); i7++) {
                codedOutputStream.writeMessage(18, this.logBuffers_.get(i7));
            }
            for (int i8 = 0; i8 < this.openFds_.size(); i8++) {
                codedOutputStream.writeMessage(19, this.openFds_.get(i8));
            }
            int i9 = this.processUptime_;
            if (i9 != 0) {
                codedOutputStream.writeUInt32(20, i9);
            }
            for (int i10 = 0; i10 < this.crashDetails_.size(); i10++) {
                codedOutputStream.writeMessage(21, this.crashDetails_.get(i10));
            }
            int i11 = this.pageSize_;
            if (i11 != 0) {
                codedOutputStream.writeUInt32(22, i11);
            }
            boolean z = this.hasBeen16KbMode_;
            if (z) {
                codedOutputStream.writeBool(23, z);
            }
            if (this.guestArch_ != Architecture.ARM32.getNumber()) {
                codedOutputStream.writeEnum(24, this.guestArch_);
            }
            GeneratedMessageV3.serializeIntegerMapTo(codedOutputStream, internalGetGuestThreads(), C2394861IiH.LIZ, 25);
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static Tombstone parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Tombstone) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        @Override // X.InterfaceC2394801IiB
        public Thread getGuestThreadsOrDefault(int i, Thread thread) {
            Map<Integer, Thread> map = internalGetGuestThreads().getMap();
            if (map.containsKey(Integer.valueOf(i))) {
                return map.get(Integer.valueOf(i));
            }
            return thread;
        }

        @Override // X.InterfaceC2394801IiB
        public Thread getThreadsOrDefault(int i, Thread thread) {
            Map<Integer, Thread> map = internalGetThreads().getMap();
            if (map.containsKey(Integer.valueOf(i))) {
                return map.get(Integer.valueOf(i));
            }
            return thread;
        }

        public static Tombstone parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Tombstone) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public Tombstone(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            C2396201IkR builder;
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z = false;
                int i = 0;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            switch (tag) {
                                case 0:
                                    z = true;
                                case 8:
                                    this.arch_ = codedInputStream.readEnum();
                                case 18:
                                    this.buildFingerprint_ = codedInputStream.readString();
                                case 26:
                                    this.revision_ = codedInputStream.readString();
                                case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                    this.timestamp_ = codedInputStream.readString();
                                case 40:
                                    this.pid_ = codedInputStream.readUInt32();
                                case 48:
                                    this.tid_ = codedInputStream.readUInt32();
                                case 56:
                                    this.uid_ = codedInputStream.readUInt32();
                                case 66:
                                    this.selinuxLabel_ = codedInputStream.readString();
                                case 74:
                                    String string = codedInputStream.readString();
                                    if ((i & 512) != 512) {
                                        this.commandLine_ = new LazyStringArrayList();
                                        i |= 512;
                                    }
                                    this.commandLine_.add((LazyStringList) string);
                                case 82:
                                    Signal signal = this.signalInfo_;
                                    if (signal != null) {
                                        builder = signal.toBuilder();
                                    } else {
                                        builder = null;
                                    }
                                    Signal signal2 = (Signal) codedInputStream.readMessage(Signal.parser(), extensionRegistryLite);
                                    this.signalInfo_ = signal2;
                                    if (builder != null) {
                                        builder.mergeFrom(signal2);
                                        this.signalInfo_ = builder.buildPartial();
                                    }
                                case 114:
                                    this.abortMessage_ = codedInputStream.readString();
                                case 122:
                                    if ((i & 16384) != 16384) {
                                        this.causes_ = new ArrayList();
                                        i |= 16384;
                                    }
                                    this.causes_.add((Cause) codedInputStream.readMessage(Cause.parser(), extensionRegistryLite));
                                case 130:
                                    if ((i & 32768) != 32768) {
                                        this.threads_ = MapField.newMapField(C2394871IiI.LIZ);
                                        i |= 32768;
                                    }
                                    MapEntry mapEntry = (MapEntry) codedInputStream.readMessage(C2394871IiI.LIZ.getParserForType(), extensionRegistryLite);
                                    this.threads_.getMutableMap().put((Integer) mapEntry.getKey(), (Thread) mapEntry.getValue());
                                case 138:
                                    if ((i & 131072) != 131072) {
                                        this.memoryMappings_ = new ArrayList();
                                        i |= 131072;
                                    }
                                    this.memoryMappings_.add((MemoryMapping) codedInputStream.readMessage(MemoryMapping.parser(), extensionRegistryLite));
                                case 146:
                                    if ((i & 262144) != 262144) {
                                        this.logBuffers_ = new ArrayList();
                                        i |= 262144;
                                    }
                                    this.logBuffers_.add((LogBuffer) codedInputStream.readMessage(LogBuffer.parser(), extensionRegistryLite));
                                case 154:
                                    if ((i & 524288) != 524288) {
                                        this.openFds_ = new ArrayList();
                                        i |= 524288;
                                    }
                                    this.openFds_.add((FD) codedInputStream.readMessage(FD.parser(), extensionRegistryLite));
                                case BalanceExecutionNormalLow.ID /* 160 */:
                                    this.processUptime_ = codedInputStream.readUInt32();
                                case 170:
                                    if ((i & 8192) != 8192) {
                                        this.crashDetails_ = new ArrayList();
                                        i |= 8192;
                                    }
                                    this.crashDetails_.add((CrashDetail) codedInputStream.readMessage(CrashDetail.parser(), extensionRegistryLite));
                                case 176:
                                    this.pageSize_ = codedInputStream.readUInt32();
                                case 184:
                                    this.hasBeen16KbMode_ = codedInputStream.readBool();
                                case 192:
                                    this.guestArch_ = codedInputStream.readEnum();
                                case 202:
                                    if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 65536) {
                                        this.guestThreads_ = MapField.newMapField(C2394861IiH.LIZ);
                                        i |= LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
                                    }
                                    MapEntry mapEntry2 = (MapEntry) codedInputStream.readMessage(C2394861IiH.LIZ.getParserForType(), extensionRegistryLite);
                                    this.guestThreads_.getMutableMap().put((Integer) mapEntry2.getKey(), (Thread) mapEntry2.getValue());
                                default:
                                    if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                        z = true;
                                    }
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom11", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.tom11", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        if ((i & 512) == 512) {
                            this.commandLine_ = this.commandLine_.getUnmodifiableView();
                        }
                        if ((i & 16384) == 16384) {
                            this.causes_ = Collections.unmodifiableList(this.causes_);
                        }
                        if ((i & 131072) == 131072) {
                            this.memoryMappings_ = Collections.unmodifiableList(this.memoryMappings_);
                        }
                        if ((i & 262144) == 262144) {
                            this.logBuffers_ = Collections.unmodifiableList(this.logBuffers_);
                        }
                        if ((i & 524288) == 524288) {
                            this.openFds_ = Collections.unmodifiableList(this.openFds_);
                        }
                        if ((i & 8192) == 8192) {
                            this.crashDetails_ = Collections.unmodifiableList(this.crashDetails_);
                        }
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                if ((i & 512) == 512) {
                    this.commandLine_ = this.commandLine_.getUnmodifiableView();
                }
                if ((i & 16384) == 16384) {
                    this.causes_ = Collections.unmodifiableList(this.causes_);
                }
                if ((i & 131072) == 131072) {
                    this.memoryMappings_ = Collections.unmodifiableList(this.memoryMappings_);
                }
                if ((i & 262144) == 262144) {
                    this.logBuffers_ = Collections.unmodifiableList(this.logBuffers_);
                }
                if ((i & 524288) == 524288) {
                    this.openFds_ = Collections.unmodifiableList(this.openFds_);
                }
                if ((i & 8192) == 8192) {
                    this.crashDetails_ = Collections.unmodifiableList(this.crashDetails_);
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
                return;
            }
            throw null;
        }

        public static Tombstone parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Tombstone) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Tombstone parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }
    }

    static {
        Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u000ftombstone.proto\"0\n\u000bCrashDetail\u0012\f\n\u0004name\u0018\u0001 \u0001(\f\u0012\f\n\u0004data\u0018\u0002 \u0001(\fJ\u0005\b\u0003\u0010è\u0007\"Ö\u0005\n\tTombstone\u0012\u001b\n\u0004arch\u0018\u0001 \u0001(\u000e2\r.Architecture\u0012!\n\nguest_arch\u0018\u0018 \u0001(\u000e2\r.Architecture\u0012\u0019\n\u0011build_fingerprint\u0018\u0002 \u0001(\t\u0012\u0010\n\brevision\u0018\u0003 \u0001(\t\u0012\u0011\n\ttimestamp\u0018\u0004 \u0001(\t\u0012\u000b\n\u0003pid\u0018\u0005 \u0001(\r\u0012\u000b\n\u0003tid\u0018\u0006 \u0001(\r\u0012\u000b\n\u0003uid\u0018\u0007 \u0001(\r\u0012\u0015\n\rselinux_label\u0018\b \u0001(\t\u0012\u0014\n\fcommand_line\u0018\t \u0003(\t\u0012\u0016\n\u000eprocess_uptime\u0018\u0014 \u0001(\r\u0012\u001c\n\u000bsignal_info\u0018\n \u0001(\u000b2\u0007.Signal\u0012\u0015\n\rabort_message\u0018\u000e \u0001(\t\u0012#\n\rcrash_details\u0018\u0015 \u0003(\u000b2\f.CrashDetail\u0012\u0016\n\u0006causes\u0018\u000f \u0003(\u000b2\u0006.Cause\u0012(\n\u0007threads\u0018\u0010 \u0003(\u000b2\u0017.Tombstone.ThreadsEntry\u00123\n\rguest_threads\u0018\u0019 \u0003(\u000b2\u001c.Tombstone.GuestThreadsEntry\u0012'\n\u000fmemory_mappings\u0018\u0011 \u0003(\u000b2\u000e.MemoryMapping\u0012\u001f\n\u000blog_buffers\u0018\u0012 \u0003(\u000b2\n.LogBuffer\u0012\u0015\n\bopen_fds\u0018\u0013 \u0003(\u000b2\u0003.FD\u0012\u0011\n\tpage_size\u0018\u0016 \u0001(\r\u0012\u001a\n\u0012has_been_16kb_mode\u0018\u0017 \u0001(\b\u001a7\n\fThreadsEntry\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\r\u0012\u0016\n\u0005value\u0018\u0002 \u0001(\u000b2\u0007.Thread:\u00028\u0001\u001a<\n\u0011GuestThreadsEntry\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\r\u0012\u0016\n\u0005value\u0018\u0002 \u0001(\u000b2\u0007.Thread:\u00028\u0001J\u0005\b\u001a\u0010è\u0007\"ê\u0001\n\u0006Signal\u0012\u000e\n\u0006number\u0018\u0001 \u0001(\u0005\u0012\f\n\u0004name\u0018\u0002 \u0001(\t\u0012\f\n\u0004code\u0018\u0003 \u0001(\u0005\u0012\u0011\n\tcode_name\u0018\u0004 \u0001(\t\u0012\u0012\n\nhas_sender\u0018\u0005 \u0001(\b\u0012\u0012\n\nsender_uid\u0018\u0006 \u0001(\u0005\u0012\u0012\n\nsender_pid\u0018\u0007 \u0001(\u0005\u0012\u0019\n\u0011has_fault_address\u0018\b \u0001(\b\u0012\u0015\n\rfault_address\u0018\t \u0001(\u0004\u0012,\n\u0017fault_adjacent_metadata\u0018\n \u0001(\u000b2\u000b.MemoryDumpJ\u0005\b\u000b\u0010è\u0007\"½\u0001\n\nHeapObject\u0012\u000f\n\u0007address\u0018\u0001 \u0001(\u0004\u0012\f\n\u0004size\u0018\u0002 \u0001(\u0004\u0012\u0016\n\u000eallocation_tid\u0018\u0003 \u0001(\u0004\u0012-\n\u0014allocation_backtrace\u0018\u0004 \u0003(\u000b2\u000f.BacktraceFrame\u0012\u0018\n\u0010deallocation_tid\u0018\u0005 \u0001(\u0004\u0012/\n\u0016deallocation_backtrace\u0018\u0006 \u0003(\u000b2\u000f.BacktraceFrame\"¥\u0002\n\u000bMemoryError\u0012\u001f\n\u0004tool\u0018\u0001 \u0001(\u000e2\u0011.MemoryError.Tool\u0012\u001f\n\u0004type\u0018\u0002 \u0001(\u000e2\u0011.MemoryError.Type\u0012\u001b\n\u0004heap\u0018\u0003 \u0001(\u000b2\u000b.HeapObjectH\u0000\"&\n\u0004Tool\u0012\f\n\bGWP_ASAN\u0010\u0000\u0012\t\n\u0005SCUDO\u0010\u0001\"\u0005\b\u0002\u0010ç\u0007\"|\n\u0004Type\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\u0012\n\u000eUSE_AFTER_FREE\u0010\u0001\u0012\u000f\n\u000bDOUBLE_FREE\u0010\u0002\u0012\u0010\n\fINVALID_FREE\u0010\u0003\u0012\u0013\n\u000fBUFFER_OVERFLOW\u0010\u0004\u0012\u0014\n\u0010BUFFER_UNDERFLOW\u0010\u0005\"\u0005\b\u0006\u0010ç\u0007B\n\n\blocationJ\u0005\b\u0004\u0010è\u0007\"W\n\u0005Cause\u0012\u0016\n\u000ehuman_readable\u0018\u0001 \u0001(\t\u0012$\n\fmemory_error\u0018\u0002 \u0001(\u000b2\f.MemoryErrorH\u0000B\t\n\u0007detailsJ\u0005\b\u0003\u0010è\u0007\",\n\bRegister\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u000b\n\u0003u64\u0018\u0002 \u0001(\u0004J\u0005\b\u0003\u0010è\u0007\"ÿ\u0001\n\u0006Thread\u0012\n\n\u0002id\u0018\u0001 \u0001(\u0005\u0012\f\n\u0004name\u0018\u0002 \u0001(\t\u0012\u001c\n\tregisters\u0018\u0003 \u0003(\u000b2\t.Register\u0012\u0016\n\u000ebacktrace_note\u0018\u0007 \u0003(\t\u0012\u001c\n\u0014unreadable_elf_files\u0018\t \u0003(\t\u0012*\n\u0011current_backtrace\u0018\u0004 \u0003(\u000b2\u000f.BacktraceFrame\u0012 \n\u000bmemory_dump\u0018\u0005 \u0003(\u000b2\u000b.MemoryDump\u0012\u0018\n\u0010tagged_addr_ctrl\u0018\u0006 \u0001(\u0003\u0012\u0018\n\u0010pac_enabled_keys\u0018\b \u0001(\u0003J\u0005\b\n\u0010è\u0007\"\u00ad\u0001\n\u000eBacktraceFrame\u0012\u000e\n\u0006rel_pc\u0018\u0001 \u0001(\u0004\u0012\n\n\u0002pc\u0018\u0002 \u0001(\u0004\u0012\n\n\u0002sp\u0018\u0003 \u0001(\u0004\u0012\u0015\n\rfunction_name\u0018\u0004 \u0001(\t\u0012\u0017\n\u000ffunction_offset\u0018\u0005 \u0001(\u0004\u0012\u0011\n\tfile_name\u0018\u0006 \u0001(\t\u0012\u0017\n\u000ffile_map_offset\u0018\u0007 \u0001(\u0004\u0012\u0010\n\bbuild_id\u0018\b \u0001(\tJ\u0005\b\t\u0010è\u0007\",\n\u000eArmMTEMetadata\u0012\u0013\n\u000bmemory_tags\u0018\u0001 \u0001(\fJ\u0005\b\u0002\u0010è\u0007\"¦\u0001\n\nMemoryDump\u0012\u0015\n\rregister_name\u0018\u0001 \u0001(\t\u0012\u0014\n\fmapping_name\u0018\u0002 \u0001(\t\u0012\u0015\n\rbegin_address\u0018\u0003 \u0001(\u0004\u0012\u000e\n\u0006memory\u0018\u0004 \u0001(\f\u0012+\n\u0010arm_mte_metadata\u0018\u0006 \u0001(\u000b2\u000f.ArmMTEMetadataH\u0000B\n\n\bmetadataJ\u0004\b\u0005\u0010\u0006J\u0005\b\u0007\u0010è\u0007\"»\u0001\n\rMemoryMapping\u0012\u0015\n\rbegin_address\u0018\u0001 \u0001(\u0004\u0012\u0013\n\u000bend_address\u0018\u0002 \u0001(\u0004\u0012\u000e\n\u0006offset\u0018\u0003 \u0001(\u0004\u0012\f\n\u0004read\u0018\u0004 \u0001(\b\u0012\r\n\u0005write\u0018\u0005 \u0001(\b\u0012\u000f\n\u0007execute\u0018\u0006 \u0001(\b\u0012\u0014\n\fmapping_name\u0018\u0007 \u0001(\t\u0012\u0010\n\bbuild_id\u0018\b \u0001(\t\u0012\u0011\n\tload_bias\u0018\t \u0001(\u0004J\u0005\b\n\u0010è\u0007\"A\n\u0002FD\u0012\n\n\u0002fd\u0018\u0001 \u0001(\u0005\u0012\f\n\u0004path\u0018\u0002 \u0001(\t\u0012\r\n\u0005owner\u0018\u0003 \u0001(\t\u0012\u000b\n\u0003tag\u0018\u0004 \u0001(\u0004J\u0005\b\u0005\u0010è\u0007\";\n\tLogBuffer\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u0019\n\u0004logs\u0018\u0002 \u0003(\u000b2\u000b.LogMessageJ\u0005\b\u0003\u0010è\u0007\"p\n\nLogMessage\u0012\u0011\n\ttimestamp\u0018\u0001 \u0001(\t\u0012\u000b\n\u0003pid\u0018\u0002 \u0001(\r\u0012\u000b\n\u0003tid\u0018\u0003 \u0001(\r\u0012\u0010\n\bpriority\u0018\u0004 \u0001(\r\u0012\u000b\n\u0003tag\u0018\u0005 \u0001(\t\u0012\u000f\n\u0007message\u0018\u0006 \u0001(\tJ\u0005\b\u0007\u0010è\u0007*W\n\fArchitecture\u0012\t\n\u0005ARM32\u0010\u0000\u0012\t\n\u0005ARM64\u0010\u0001\u0012\u0007\n\u0003X86\u0010\u0002\u0012\n\n\u0006X86_64\u0010\u0003\u0012\u000b\n\u0007RISCV64\u0010\u0004\u0012\b\n\u0004NONE\u0010\u0005\"\u0005\b\u0006\u0010ç\u0007B(\n\u0015com.android.server.osB\u000fTombstoneProtosb\u0006proto3"}, new Descriptors.FileDescriptor[0], new Descriptors.FileDescriptor.InternalDescriptorAssigner() { // from class: X.1IiE
            @Override // com.google.protobuf.Descriptors.FileDescriptor.InternalDescriptorAssigner
            public final ExtensionRegistry assignDescriptors(Descriptors.FileDescriptor fileDescriptor) {
                TombstoneProtos.LJJIJ = fileDescriptor;
                return null;
            }
        });
        Descriptors.Descriptor descriptor = LJJIJ.getMessageTypes().get(0);
        LIZ = descriptor;
        LIZIZ = new GeneratedMessageV3.FieldAccessorTable(descriptor, new String[]{"Name", "Data"});
        Descriptors.Descriptor descriptor2 = LJJIJ.getMessageTypes().get(1);
        LIZJ = descriptor2;
        LIZLLL = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Arch", "GuestArch", "BuildFingerprint", "Revision", "Timestamp", "Pid", "Tid", "Uid", "SelinuxLabel", "CommandLine", "ProcessUptime", "SignalInfo", "AbortMessage", "CrashDetails", "Causes", "Threads", "GuestThreads", "MemoryMappings", "LogBuffers", "OpenFds", "PageSize", "HasBeen16KbMode"});
        Descriptors.Descriptor descriptor3 = descriptor2.getNestedTypes().get(0);
        LJ = descriptor3;
        new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Key", "Value"});
        Descriptors.Descriptor descriptor4 = descriptor2.getNestedTypes().get(1);
        LJFF = descriptor4;
        new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Key", "Value"});
        Descriptors.Descriptor descriptor5 = LJJIJ.getMessageTypes().get(2);
        LJI = descriptor5;
        LJII = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"Number", "Name", "Code", "CodeName", "HasSender", "SenderUid", "SenderPid", "HasFaultAddress", "FaultAddress", "FaultAdjacentMetadata"});
        Descriptors.Descriptor descriptor6 = LJJIJ.getMessageTypes().get(3);
        LJIIIIZZ = descriptor6;
        LJIIIZ = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Address", "Size", "AllocationTid", "AllocationBacktrace", "DeallocationTid", "DeallocationBacktrace"});
        Descriptors.Descriptor descriptor7 = LJJIJ.getMessageTypes().get(4);
        LJIIJ = descriptor7;
        LJIIJJI = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"Tool", "Type", "Heap", "Location"});
        Descriptors.Descriptor descriptor8 = LJJIJ.getMessageTypes().get(5);
        LJIIL = descriptor8;
        LJIILIIL = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"HumanReadable", "MemoryError", "Details"});
        Descriptors.Descriptor descriptor9 = LJJIJ.getMessageTypes().get(6);
        LJIILJJIL = descriptor9;
        LJIILL = new GeneratedMessageV3.FieldAccessorTable(descriptor9, new String[]{"Name", "U64"});
        Descriptors.Descriptor descriptor10 = LJJIJ.getMessageTypes().get(7);
        LJIILLIIL = descriptor10;
        LJIIZILJ = new GeneratedMessageV3.FieldAccessorTable(descriptor10, new String[]{"Id", "Name", "Registers", "BacktraceNote", "UnreadableElfFiles", "CurrentBacktrace", "MemoryDump", "TaggedAddrCtrl", "PacEnabledKeys"});
        Descriptors.Descriptor descriptor11 = LJJIJ.getMessageTypes().get(8);
        LJIJ = descriptor11;
        LJIJI = new GeneratedMessageV3.FieldAccessorTable(descriptor11, new String[]{"RelPc", "Pc", "Sp", "FunctionName", "FunctionOffset", "FileName", "FileMapOffset", "BuildId"});
        Descriptors.Descriptor descriptor12 = LJJIJ.getMessageTypes().get(9);
        LJIJJ = descriptor12;
        LJIJJLI = new GeneratedMessageV3.FieldAccessorTable(descriptor12, new String[]{"MemoryTags"});
        Descriptors.Descriptor descriptor13 = LJJIJ.getMessageTypes().get(10);
        LJIL = descriptor13;
        LJJ = new GeneratedMessageV3.FieldAccessorTable(descriptor13, new String[]{"RegisterName", "MappingName", "BeginAddress", "Memory", "ArmMteMetadata", "Metadata"});
        Descriptors.Descriptor descriptor14 = LJJIJ.getMessageTypes().get(11);
        LJJI = descriptor14;
        LJJIFFI = new GeneratedMessageV3.FieldAccessorTable(descriptor14, new String[]{"BeginAddress", "EndAddress", "Offset", "Read", "Write", "Execute", "MappingName", "BuildId", "LoadBias"});
        Descriptors.Descriptor descriptor15 = LJJIJ.getMessageTypes().get(12);
        LJJII = descriptor15;
        LJJIII = new GeneratedMessageV3.FieldAccessorTable(descriptor15, new String[]{"Fd", "Path", "Owner", "Tag"});
        Descriptors.Descriptor descriptor16 = LJJIJ.getMessageTypes().get(13);
        LJJIIJ = descriptor16;
        LJJIIJZLJL = new GeneratedMessageV3.FieldAccessorTable(descriptor16, new String[]{"Name", "Logs"});
        Descriptors.Descriptor descriptor17 = LJJIJ.getMessageTypes().get(14);
        LJJIIZ = descriptor17;
        LJJIIZI = new GeneratedMessageV3.FieldAccessorTable(descriptor17, new String[]{"Timestamp", "Pid", "Tid", "Priority", "Tag", "Message"});
    }
}
