package X;

import com.bytedance.android.livesdk.crash.TombstoneProtos;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UnknownFieldSet;

/* renamed from: X.1IkL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396141IkL extends GeneratedMessageV3.Builder<C2396141IkL> implements InterfaceC2394481Ihf {
    public SingleFieldBuilderV3<TombstoneProtos.ArmMTEMetadata, C2396151IkM, InterfaceC2394471Ihe> armMteMetadataBuilder_;
    public long beginAddress_;
    public Object mappingName_;
    public ByteString memory_;
    public int metadataCase_;
    public Object metadata_;
    public Object registerName_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return TombstoneProtos.LJIL;
    }

    private void maybeForceBuilderInitialization() {
    }

    @Override // X.InterfaceC2394481Ihf
    public long getBeginAddress() {
        return this.beginAddress_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return TombstoneProtos.LJIL;
    }

    @Override // X.InterfaceC2394481Ihf
    public ByteString getMemory() {
        return this.memory_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    public C2396141IkL clearBeginAddress() {
        this.beginAddress_ = 0L;
        onChanged();
        return this;
    }

    @Override // X.InterfaceC2394481Ihf
    public TombstoneProtos.MemoryDump.MetadataCase getMetadataCase() {
        return TombstoneProtos.MemoryDump.MetadataCase.forNumber(this.metadataCase_);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    public C2396141IkL clearMappingName() {
        this.mappingName_ = TombstoneProtos.MemoryDump.getDefaultInstance().getMappingName();
        onChanged();
        return this;
    }

    public C2396141IkL clearMemory() {
        this.memory_ = TombstoneProtos.MemoryDump.getDefaultInstance().getMemory();
        onChanged();
        return this;
    }

    public C2396141IkL clearMetadata() {
        this.metadataCase_ = 0;
        this.metadata_ = null;
        onChanged();
        return this;
    }

    public C2396141IkL clearRegisterName() {
        this.registerName_ = TombstoneProtos.MemoryDump.getDefaultInstance().getRegisterName();
        onChanged();
        return this;
    }

    public C2396151IkM getArmMteMetadataBuilder() {
        return (C2396151IkM) getArmMteMetadataFieldBuilder().getBuilder();
    }

    @Override // X.InterfaceC2394481Ihf
    public boolean hasArmMteMetadata() {
        if (this.metadataCase_ == 6) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJJ;
        fieldAccessorTable.ensureFieldAccessorsInitialized(TombstoneProtos.MemoryDump.class, C2396141IkL.class);
        return fieldAccessorTable;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.MemoryDump build() {
        TombstoneProtos.MemoryDump memoryDumpBuildPartial = buildPartial();
        if (memoryDumpBuildPartial.isInitialized()) {
            return memoryDumpBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) memoryDumpBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    public C2396141IkL clearArmMteMetadata() {
        SingleFieldBuilderV3<TombstoneProtos.ArmMTEMetadata, C2396151IkM, InterfaceC2394471Ihe> singleFieldBuilderV3 = this.armMteMetadataBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (this.metadataCase_ == 6) {
                this.metadataCase_ = 0;
                this.metadata_ = null;
                onChanged();
            }
            return this;
        }
        if (this.metadataCase_ == 6) {
            this.metadataCase_ = 0;
            this.metadata_ = null;
        }
        singleFieldBuilderV3.clear();
        return this;
    }

    @Override // X.InterfaceC2394481Ihf
    public InterfaceC2394471Ihe getArmMteMetadataOrBuilder() {
        int i = this.metadataCase_;
        if (i == 6) {
            SingleFieldBuilderV3<TombstoneProtos.ArmMTEMetadata, C2396151IkM, InterfaceC2394471Ihe> singleFieldBuilderV3 = this.armMteMetadataBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (InterfaceC2394471Ihe) singleFieldBuilderV3.getMessageOrBuilder();
            }
        } else if (i != 6) {
            return TombstoneProtos.ArmMTEMetadata.getDefaultInstance();
        }
        return (TombstoneProtos.ArmMTEMetadata) this.metadata_;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public TombstoneProtos.MemoryDump getDefaultInstanceForType() {
        return TombstoneProtos.MemoryDump.getDefaultInstance();
    }

    @Override // X.InterfaceC2394481Ihf
    public String getMappingName() {
        Object obj = this.mappingName_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.mappingName_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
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
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.registerName_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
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

    public C2396141IkL() {
        this.registerName_ = "";
        this.mappingName_ = "";
        this.memory_ = ByteString.EMPTY;
        maybeForceBuilderInitialization();
    }

    private SingleFieldBuilderV3<TombstoneProtos.ArmMTEMetadata, C2396151IkM, InterfaceC2394471Ihe> getArmMteMetadataFieldBuilder() {
        if (this.armMteMetadataBuilder_ == null) {
            if (this.metadataCase_ != 6) {
                this.metadata_ = TombstoneProtos.ArmMTEMetadata.getDefaultInstance();
            }
            this.armMteMetadataBuilder_ = new SingleFieldBuilderV3<>((AbstractMessage) this.metadata_, getParentForChildren(), isClean());
            this.metadata_ = null;
        }
        this.metadataCase_ = 6;
        onChanged();
        return this.armMteMetadataBuilder_;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.MemoryDump buildPartial() {
        TombstoneProtos.MemoryDump memoryDump = new TombstoneProtos.MemoryDump(this);
        memoryDump.registerName_ = this.registerName_;
        memoryDump.mappingName_ = this.mappingName_;
        memoryDump.beginAddress_ = this.beginAddress_;
        memoryDump.memory_ = this.memory_;
        if (this.metadataCase_ == 6) {
            SingleFieldBuilderV3<TombstoneProtos.ArmMTEMetadata, C2396151IkM, InterfaceC2394471Ihe> singleFieldBuilderV3 = this.armMteMetadataBuilder_;
            if (singleFieldBuilderV3 == null) {
                memoryDump.metadata_ = this.metadata_;
            } else {
                memoryDump.metadata_ = singleFieldBuilderV3.build();
            }
        }
        memoryDump.metadataCase_ = this.metadataCase_;
        onBuilt();
        return memoryDump;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    @Override // X.InterfaceC2394481Ihf
    public TombstoneProtos.ArmMTEMetadata getArmMteMetadata() {
        SingleFieldBuilderV3<TombstoneProtos.ArmMTEMetadata, C2396151IkM, InterfaceC2394471Ihe> singleFieldBuilderV3 = this.armMteMetadataBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (this.metadataCase_ == 6) {
                return (TombstoneProtos.ArmMTEMetadata) this.metadata_;
            }
            return TombstoneProtos.ArmMTEMetadata.getDefaultInstance();
        }
        if (this.metadataCase_ == 6) {
            return (TombstoneProtos.ArmMTEMetadata) singleFieldBuilderV3.getMessage();
        }
        return TombstoneProtos.ArmMTEMetadata.getDefaultInstance();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396141IkL clear() {
        super.clear();
        this.registerName_ = "";
        this.mappingName_ = "";
        this.beginAddress_ = 0L;
        this.memory_ = ByteString.EMPTY;
        this.metadataCase_ = 0;
        this.metadata_ = null;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396141IkL mo29clone() {
        return (C2396141IkL) super.mo29clone();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396141IkL setBeginAddress(long j) {
        this.beginAddress_ = j;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396141IkL setMappingName(String str) {
        if (str != null) {
            this.mappingName_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396141IkL setMappingNameBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.mappingName_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396141IkL setMemory(ByteString byteString) {
        if (byteString != null) {
            this.memory_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396141IkL setRegisterName(String str) {
        if (str != null) {
            this.registerName_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396141IkL setRegisterNameBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.registerName_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396141IkL(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.registerName_ = "";
        this.mappingName_ = "";
        this.memory_ = ByteString.EMPTY;
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396141IkL clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396141IkL setArmMteMetadata(TombstoneProtos.ArmMTEMetadata armMTEMetadata) {
        SingleFieldBuilderV3<TombstoneProtos.ArmMTEMetadata, C2396151IkM, InterfaceC2394471Ihe> singleFieldBuilderV3 = this.armMteMetadataBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (armMTEMetadata != null) {
                this.metadata_ = armMTEMetadata;
                onChanged();
            } else {
                throw null;
            }
        } else {
            singleFieldBuilderV3.setMessage(armMTEMetadata);
        }
        this.metadataCase_ = 6;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396141IkL setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396141IkL clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    public C2396141IkL mergeArmMteMetadata(TombstoneProtos.ArmMTEMetadata armMTEMetadata) {
        SingleFieldBuilderV3<TombstoneProtos.ArmMTEMetadata, C2396151IkM, InterfaceC2394471Ihe> singleFieldBuilderV3 = this.armMteMetadataBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (this.metadataCase_ == 6 && this.metadata_ != TombstoneProtos.ArmMTEMetadata.getDefaultInstance()) {
                C2396151IkM c2396151IkMNewBuilder = TombstoneProtos.ArmMTEMetadata.newBuilder((TombstoneProtos.ArmMTEMetadata) this.metadata_);
                c2396151IkMNewBuilder.mergeFrom(armMTEMetadata);
                this.metadata_ = c2396151IkMNewBuilder.buildPartial();
            } else {
                this.metadata_ = armMTEMetadata;
            }
            onChanged();
        } else {
            if (this.metadataCase_ == 6) {
                singleFieldBuilderV3.mergeFrom(armMTEMetadata);
            }
            this.armMteMetadataBuilder_.setMessage(armMTEMetadata);
        }
        this.metadataCase_ = 6;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396141IkL mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396141IkL setArmMteMetadata(C2396151IkM c2396151IkM) {
        SingleFieldBuilderV3<TombstoneProtos.ArmMTEMetadata, C2396151IkM, InterfaceC2394471Ihe> singleFieldBuilderV3 = this.armMteMetadataBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.metadata_ = c2396151IkM.build();
            onChanged();
        } else {
            singleFieldBuilderV3.setMessage(c2396151IkM.build());
        }
        this.metadataCase_ = 6;
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(Message message) {
        mergeFrom(message);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(Message message) {
        mergeFrom(message);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396141IkL mergeFrom(Message message) {
        if (message instanceof TombstoneProtos.MemoryDump) {
            mergeFrom((TombstoneProtos.MemoryDump) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C2396141IkL mergeFrom(TombstoneProtos.MemoryDump memoryDump) {
        if (memoryDump == TombstoneProtos.MemoryDump.getDefaultInstance()) {
            return this;
        }
        if (!memoryDump.getRegisterName().isEmpty()) {
            this.registerName_ = memoryDump.registerName_;
            onChanged();
        }
        if (!memoryDump.getMappingName().isEmpty()) {
            this.mappingName_ = memoryDump.mappingName_;
            onChanged();
        }
        if (memoryDump.getBeginAddress() != 0) {
            setBeginAddress(memoryDump.getBeginAddress());
        }
        if (memoryDump.getMemory() != ByteString.EMPTY) {
            setMemory(memoryDump.getMemory());
        }
        if (C2394431Iha.LIZJ[memoryDump.getMetadataCase().ordinal()] == 1) {
            mergeArmMteMetadata(memoryDump.getArmMteMetadata());
        }
        mergeUnknownFields(memoryDump.unknownFields);
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396141IkL addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396141IkL setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396141IkL mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                TombstoneProtos.MemoryDump partialFrom = TombstoneProtos.MemoryDump.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom24", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                TombstoneProtos.MemoryDump memoryDump = (TombstoneProtos.MemoryDump) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } finally {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396141IkL setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
