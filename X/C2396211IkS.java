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
import com.google.protobuf.UnknownFieldSet;

/* renamed from: X.1IkS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396211IkS extends GeneratedMessageV3.Builder<C2396211IkS> implements InterfaceC2394781Ii9 {
    public long beginAddress_;
    public Object buildId_;
    public long endAddress_;
    public boolean execute_;
    public long loadBias_;
    public Object mappingName_;
    public long offset_;
    public boolean read_;
    public boolean write_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return TombstoneProtos.LJJI;
    }

    private void maybeForceBuilderInitialization() {
    }

    @Override // X.InterfaceC2394781Ii9
    public long getBeginAddress() {
        return this.beginAddress_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return TombstoneProtos.LJJI;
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

    @Override // X.InterfaceC2394781Ii9
    public boolean getRead() {
        return this.read_;
    }

    @Override // X.InterfaceC2394781Ii9
    public boolean getWrite() {
        return this.write_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    public C2396211IkS clearBeginAddress() {
        this.beginAddress_ = 0L;
        onChanged();
        return this;
    }

    public C2396211IkS clearEndAddress() {
        this.endAddress_ = 0L;
        onChanged();
        return this;
    }

    public C2396211IkS clearExecute() {
        this.execute_ = false;
        onChanged();
        return this;
    }

    public C2396211IkS clearLoadBias() {
        this.loadBias_ = 0L;
        onChanged();
        return this;
    }

    public C2396211IkS clearOffset() {
        this.offset_ = 0L;
        onChanged();
        return this;
    }

    public C2396211IkS clearRead() {
        this.read_ = false;
        onChanged();
        return this;
    }

    public C2396211IkS clearWrite() {
        this.write_ = false;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    public C2396211IkS clearBuildId() {
        this.buildId_ = TombstoneProtos.MemoryMapping.getDefaultInstance().getBuildId();
        onChanged();
        return this;
    }

    public C2396211IkS clearMappingName() {
        this.mappingName_ = TombstoneProtos.MemoryMapping.getDefaultInstance().getMappingName();
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJJIFFI;
        fieldAccessorTable.ensureFieldAccessorsInitialized(TombstoneProtos.MemoryMapping.class, C2396211IkS.class);
        return fieldAccessorTable;
    }

    public C2396211IkS() {
        this.mappingName_ = "";
        this.buildId_ = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.MemoryMapping build() {
        TombstoneProtos.MemoryMapping memoryMappingBuildPartial = buildPartial();
        if (memoryMappingBuildPartial.isInitialized()) {
            return memoryMappingBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) memoryMappingBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    @Override // X.InterfaceC2394781Ii9
    public String getBuildId() {
        Object obj = this.buildId_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.buildId_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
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

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public TombstoneProtos.MemoryMapping getDefaultInstanceForType() {
        return TombstoneProtos.MemoryMapping.getDefaultInstance();
    }

    @Override // X.InterfaceC2394781Ii9
    public String getMappingName() {
        Object obj = this.mappingName_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.mappingName_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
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

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.MemoryMapping buildPartial() {
        TombstoneProtos.MemoryMapping memoryMapping = new TombstoneProtos.MemoryMapping(this);
        memoryMapping.beginAddress_ = this.beginAddress_;
        memoryMapping.endAddress_ = this.endAddress_;
        memoryMapping.offset_ = this.offset_;
        memoryMapping.read_ = this.read_;
        memoryMapping.write_ = this.write_;
        memoryMapping.execute_ = this.execute_;
        memoryMapping.mappingName_ = this.mappingName_;
        memoryMapping.buildId_ = this.buildId_;
        memoryMapping.loadBias_ = this.loadBias_;
        onBuilt();
        return memoryMapping;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396211IkS clear() {
        super.clear();
        this.beginAddress_ = 0L;
        this.endAddress_ = 0L;
        this.offset_ = 0L;
        this.read_ = false;
        this.write_ = false;
        this.execute_ = false;
        this.mappingName_ = "";
        this.buildId_ = "";
        this.loadBias_ = 0L;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396211IkS mo29clone() {
        return (C2396211IkS) super.mo29clone();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396211IkS setBeginAddress(long j) {
        this.beginAddress_ = j;
        onChanged();
        return this;
    }

    public C2396211IkS setEndAddress(long j) {
        this.endAddress_ = j;
        onChanged();
        return this;
    }

    public C2396211IkS setExecute(boolean z) {
        this.execute_ = z;
        onChanged();
        return this;
    }

    public C2396211IkS setLoadBias(long j) {
        this.loadBias_ = j;
        onChanged();
        return this;
    }

    public C2396211IkS setOffset(long j) {
        this.offset_ = j;
        onChanged();
        return this;
    }

    public C2396211IkS setRead(boolean z) {
        this.read_ = z;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396211IkS setWrite(boolean z) {
        this.write_ = z;
        onChanged();
        return this;
    }

    public C2396211IkS(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.mappingName_ = "";
        this.buildId_ = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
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

    public C2396211IkS setBuildId(String str) {
        if (str != null) {
            this.buildId_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396211IkS setBuildIdBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.buildId_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396211IkS setMappingName(String str) {
        if (str != null) {
            this.mappingName_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396211IkS setMappingNameBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.mappingName_ = byteString;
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

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396211IkS clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396211IkS setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396211IkS clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396211IkS mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.mergeUnknownFields(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396211IkS mergeFrom(Message message) {
        if (message instanceof TombstoneProtos.MemoryMapping) {
            mergeFrom((TombstoneProtos.MemoryMapping) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(Message message) {
        mergeFrom(message);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(Message message) {
        mergeFrom(message);
        return this;
    }

    public C2396211IkS mergeFrom(TombstoneProtos.MemoryMapping memoryMapping) {
        if (memoryMapping == TombstoneProtos.MemoryMapping.getDefaultInstance()) {
            return this;
        }
        if (memoryMapping.getBeginAddress() != 0) {
            setBeginAddress(memoryMapping.getBeginAddress());
        }
        if (memoryMapping.getEndAddress() != 0) {
            setEndAddress(memoryMapping.getEndAddress());
        }
        if (memoryMapping.getOffset() != 0) {
            setOffset(memoryMapping.getOffset());
        }
        if (memoryMapping.getRead()) {
            setRead(memoryMapping.getRead());
        }
        if (memoryMapping.getWrite()) {
            setWrite(memoryMapping.getWrite());
        }
        if (memoryMapping.getExecute()) {
            setExecute(memoryMapping.getExecute());
        }
        if (!memoryMapping.getMappingName().isEmpty()) {
            this.mappingName_ = memoryMapping.mappingName_;
            onChanged();
        }
        if (!memoryMapping.getBuildId().isEmpty()) {
            this.buildId_ = memoryMapping.buildId_;
            onChanged();
        }
        if (memoryMapping.getLoadBias() != 0) {
            setLoadBias(memoryMapping.getLoadBias());
        }
        mergeUnknownFields(memoryMapping.unknownFields);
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
    public C2396211IkS addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396211IkS setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396211IkS mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                TombstoneProtos.MemoryMapping partialFrom = TombstoneProtos.MemoryMapping.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom19", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                TombstoneProtos.MemoryMapping memoryMapping = (TombstoneProtos.MemoryMapping) e.getUnfinishedMessage();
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
    public /* bridge */ /* synthetic */ Message.Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396211IkS setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
