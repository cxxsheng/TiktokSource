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

/* renamed from: X.1IkR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396201IkR extends GeneratedMessageV3.Builder<C2396201IkR> implements InterfaceC2394521Ihj {
    public Object codeName_;
    public int code_;
    public long faultAddress_;
    public SingleFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> faultAdjacentMetadataBuilder_;
    public TombstoneProtos.MemoryDump faultAdjacentMetadata_;
    public boolean hasFaultAddress_;
    public boolean hasSender_;
    public Object name_;
    public int number_;
    public int senderPid_;
    public int senderUid_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return TombstoneProtos.LJI;
    }

    private void maybeForceBuilderInitialization() {
    }

    @Override // X.InterfaceC2394521Ihj
    public int getCode() {
        return this.code_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return TombstoneProtos.LJI;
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

    @Override // X.InterfaceC2394521Ihj
    public int getSenderPid() {
        return this.senderPid_;
    }

    @Override // X.InterfaceC2394521Ihj
    public int getSenderUid() {
        return this.senderUid_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    public C2396201IkR clearCode() {
        this.code_ = 0;
        onChanged();
        return this;
    }

    public C2396201IkR clearFaultAddress() {
        this.faultAddress_ = 0L;
        onChanged();
        return this;
    }

    public C2396201IkR clearHasFaultAddress() {
        this.hasFaultAddress_ = false;
        onChanged();
        return this;
    }

    public C2396201IkR clearHasSender() {
        this.hasSender_ = false;
        onChanged();
        return this;
    }

    public C2396201IkR clearNumber() {
        this.number_ = 0;
        onChanged();
        return this;
    }

    public C2396201IkR clearSenderPid() {
        this.senderPid_ = 0;
        onChanged();
        return this;
    }

    public C2396201IkR clearSenderUid() {
        this.senderUid_ = 0;
        onChanged();
        return this;
    }

    public C2396201IkR() {
        this.name_ = "";
        this.codeName_ = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    public C2396201IkR clearCodeName() {
        this.codeName_ = TombstoneProtos.Signal.getDefaultInstance().getCodeName();
        onChanged();
        return this;
    }

    public C2396201IkR clearFaultAdjacentMetadata() {
        if (this.faultAdjacentMetadataBuilder_ == null) {
            this.faultAdjacentMetadata_ = null;
            onChanged();
            return this;
        }
        this.faultAdjacentMetadata_ = null;
        this.faultAdjacentMetadataBuilder_ = null;
        return this;
    }

    public C2396201IkR clearName() {
        this.name_ = TombstoneProtos.Signal.getDefaultInstance().getName();
        onChanged();
        return this;
    }

    public C2396141IkL getFaultAdjacentMetadataBuilder() {
        onChanged();
        return (C2396141IkL) getFaultAdjacentMetadataFieldBuilder().getBuilder();
    }

    @Override // X.InterfaceC2394521Ihj
    public boolean hasFaultAdjacentMetadata() {
        if (this.faultAdjacentMetadataBuilder_ == null && this.faultAdjacentMetadata_ == null) {
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJII;
        fieldAccessorTable.ensureFieldAccessorsInitialized(TombstoneProtos.Signal.class, C2396201IkR.class);
        return fieldAccessorTable;
    }

    private SingleFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> getFaultAdjacentMetadataFieldBuilder() {
        if (this.faultAdjacentMetadataBuilder_ == null) {
            this.faultAdjacentMetadataBuilder_ = new SingleFieldBuilderV3<>(getFaultAdjacentMetadata(), getParentForChildren(), isClean());
            this.faultAdjacentMetadata_ = null;
        }
        return this.faultAdjacentMetadataBuilder_;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.Signal build() {
        TombstoneProtos.Signal signalBuildPartial = buildPartial();
        if (signalBuildPartial.isInitialized()) {
            return signalBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) signalBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    @Override // X.InterfaceC2394521Ihj
    public String getCodeName() {
        Object obj = this.codeName_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.codeName_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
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

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public TombstoneProtos.Signal getDefaultInstanceForType() {
        return TombstoneProtos.Signal.getDefaultInstance();
    }

    @Override // X.InterfaceC2394521Ihj
    public TombstoneProtos.MemoryDump getFaultAdjacentMetadata() {
        SingleFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> singleFieldBuilderV3 = this.faultAdjacentMetadataBuilder_;
        if (singleFieldBuilderV3 == null) {
            TombstoneProtos.MemoryDump memoryDump = this.faultAdjacentMetadata_;
            if (memoryDump == null) {
                return TombstoneProtos.MemoryDump.getDefaultInstance();
            }
            return memoryDump;
        }
        return (TombstoneProtos.MemoryDump) singleFieldBuilderV3.getMessage();
    }

    @Override // X.InterfaceC2394521Ihj
    public InterfaceC2394481Ihf getFaultAdjacentMetadataOrBuilder() {
        SingleFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> singleFieldBuilderV3 = this.faultAdjacentMetadataBuilder_;
        if (singleFieldBuilderV3 != null) {
            return (InterfaceC2394481Ihf) singleFieldBuilderV3.getMessageOrBuilder();
        }
        TombstoneProtos.MemoryDump memoryDump = this.faultAdjacentMetadata_;
        if (memoryDump == null) {
            return TombstoneProtos.MemoryDump.getDefaultInstance();
        }
        return memoryDump;
    }

    @Override // X.InterfaceC2394521Ihj
    public String getName() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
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

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.Signal buildPartial() {
        TombstoneProtos.Signal signal = new TombstoneProtos.Signal(this);
        signal.number_ = this.number_;
        signal.name_ = this.name_;
        signal.code_ = this.code_;
        signal.codeName_ = this.codeName_;
        signal.hasSender_ = this.hasSender_;
        signal.senderUid_ = this.senderUid_;
        signal.senderPid_ = this.senderPid_;
        signal.hasFaultAddress_ = this.hasFaultAddress_;
        signal.faultAddress_ = this.faultAddress_;
        SingleFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> singleFieldBuilderV3 = this.faultAdjacentMetadataBuilder_;
        if (singleFieldBuilderV3 == null) {
            signal.faultAdjacentMetadata_ = this.faultAdjacentMetadata_;
        } else {
            signal.faultAdjacentMetadata_ = (TombstoneProtos.MemoryDump) singleFieldBuilderV3.build();
        }
        onBuilt();
        return signal;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396201IkR clear() {
        super.clear();
        this.number_ = 0;
        this.name_ = "";
        this.code_ = 0;
        this.codeName_ = "";
        this.hasSender_ = false;
        this.senderUid_ = 0;
        this.senderPid_ = 0;
        this.hasFaultAddress_ = false;
        this.faultAddress_ = 0L;
        if (this.faultAdjacentMetadataBuilder_ == null) {
            this.faultAdjacentMetadata_ = null;
            return this;
        }
        this.faultAdjacentMetadata_ = null;
        this.faultAdjacentMetadataBuilder_ = null;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396201IkR mo29clone() {
        return (C2396201IkR) super.mo29clone();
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
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396201IkR setCode(int i) {
        this.code_ = i;
        onChanged();
        return this;
    }

    public C2396201IkR setFaultAddress(long j) {
        this.faultAddress_ = j;
        onChanged();
        return this;
    }

    public C2396201IkR setHasFaultAddress(boolean z) {
        this.hasFaultAddress_ = z;
        onChanged();
        return this;
    }

    public C2396201IkR setHasSender(boolean z) {
        this.hasSender_ = z;
        onChanged();
        return this;
    }

    public C2396201IkR setNumber(int i) {
        this.number_ = i;
        onChanged();
        return this;
    }

    public C2396201IkR setSenderPid(int i) {
        this.senderPid_ = i;
        onChanged();
        return this;
    }

    public C2396201IkR setSenderUid(int i) {
        this.senderUid_ = i;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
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
    public /* bridge */ /* synthetic */ Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396201IkR setCodeName(String str) {
        if (str != null) {
            this.codeName_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396201IkR setCodeNameBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.codeName_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396201IkR setName(String str) {
        if (str != null) {
            this.name_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396201IkR setNameBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.name_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396201IkR(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.name_ = "";
        this.codeName_ = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396201IkR clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    public C2396201IkR mergeFaultAdjacentMetadata(TombstoneProtos.MemoryDump memoryDump) {
        SingleFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> singleFieldBuilderV3 = this.faultAdjacentMetadataBuilder_;
        if (singleFieldBuilderV3 == null) {
            TombstoneProtos.MemoryDump memoryDump2 = this.faultAdjacentMetadata_;
            if (memoryDump2 != null) {
                C2396141IkL c2396141IkLNewBuilder = TombstoneProtos.MemoryDump.newBuilder(memoryDump2);
                c2396141IkLNewBuilder.mergeFrom(memoryDump);
                this.faultAdjacentMetadata_ = c2396141IkLNewBuilder.buildPartial();
            } else {
                this.faultAdjacentMetadata_ = memoryDump;
            }
            onChanged();
            return this;
        }
        singleFieldBuilderV3.mergeFrom(memoryDump);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396201IkR setFaultAdjacentMetadata(TombstoneProtos.MemoryDump memoryDump) {
        SingleFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> singleFieldBuilderV3 = this.faultAdjacentMetadataBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (memoryDump != null) {
                this.faultAdjacentMetadata_ = memoryDump;
                onChanged();
                return this;
            }
            throw null;
        }
        singleFieldBuilderV3.setMessage(memoryDump);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396201IkR setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396201IkR clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396201IkR mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396201IkR setFaultAdjacentMetadata(C2396141IkL c2396141IkL) {
        SingleFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> singleFieldBuilderV3 = this.faultAdjacentMetadataBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.faultAdjacentMetadata_ = c2396141IkL.build();
            onChanged();
            return this;
        }
        singleFieldBuilderV3.setMessage(c2396141IkL.build());
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396201IkR mergeFrom(Message message) {
        if (message instanceof TombstoneProtos.Signal) {
            mergeFrom((TombstoneProtos.Signal) message);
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

    public C2396201IkR mergeFrom(TombstoneProtos.Signal signal) {
        if (signal == TombstoneProtos.Signal.getDefaultInstance()) {
            return this;
        }
        if (signal.getNumber() != 0) {
            setNumber(signal.getNumber());
        }
        if (!signal.getName().isEmpty()) {
            this.name_ = signal.name_;
            onChanged();
        }
        if (signal.getCode() != 0) {
            setCode(signal.getCode());
        }
        if (!signal.getCodeName().isEmpty()) {
            this.codeName_ = signal.codeName_;
            onChanged();
        }
        if (signal.getHasSender()) {
            setHasSender(signal.getHasSender());
        }
        if (signal.getSenderUid() != 0) {
            setSenderUid(signal.getSenderUid());
        }
        if (signal.getSenderPid() != 0) {
            setSenderPid(signal.getSenderPid());
        }
        if (signal.getHasFaultAddress()) {
            setHasFaultAddress(signal.getHasFaultAddress());
        }
        if (signal.getFaultAddress() != 0) {
            setFaultAddress(signal.getFaultAddress());
        }
        if (signal.hasFaultAdjacentMetadata()) {
            mergeFaultAdjacentMetadata(signal.getFaultAdjacentMetadata());
        }
        mergeUnknownFields(signal.unknownFields);
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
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
    public /* bridge */ /* synthetic */ Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396201IkR addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396201IkR setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396201IkR mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                TombstoneProtos.Signal partialFrom = TombstoneProtos.Signal.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom28", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                TombstoneProtos.Signal signal = (TombstoneProtos.Signal) e.getUnfinishedMessage();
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
    public C2396201IkR setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
