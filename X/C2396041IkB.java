package X;

import com.bytedance.android.livesdk.crash.TombstoneProtos;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UnknownFieldSet;

/* renamed from: X.1IkB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396041IkB extends GeneratedMessageV3.Builder<C2396041IkB> implements InterfaceC2394731Ii4 {
    public SingleFieldBuilderV3<TombstoneProtos.HeapObject, C2396051IkC, InterfaceC2394691Ii0> heapBuilder_;
    public int locationCase_;
    public Object location_;
    public int tool_;
    public int type_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return TombstoneProtos.LJIIJ;
    }

    private void maybeForceBuilderInitialization() {
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return TombstoneProtos.LJIIJ;
    }

    @Override // X.InterfaceC2394731Ii4
    public int getToolValue() {
        return this.tool_;
    }

    @Override // X.InterfaceC2394731Ii4
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    public C2396041IkB clearTool() {
        this.tool_ = 0;
        onChanged();
        return this;
    }

    public C2396041IkB clearType() {
        this.type_ = 0;
        onChanged();
        return this;
    }

    @Override // X.InterfaceC2394731Ii4
    public TombstoneProtos.MemoryError.LocationCase getLocationCase() {
        return TombstoneProtos.MemoryError.LocationCase.forNumber(this.locationCase_);
    }

    public C2396041IkB() {
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    public C2396041IkB clearLocation() {
        this.locationCase_ = 0;
        this.location_ = null;
        onChanged();
        return this;
    }

    public C2396051IkC getHeapBuilder() {
        return (C2396051IkC) getHeapFieldBuilder().getBuilder();
    }

    @Override // X.InterfaceC2394731Ii4
    public TombstoneProtos.MemoryError.Tool getTool() {
        TombstoneProtos.MemoryError.Tool toolValueOf = TombstoneProtos.MemoryError.Tool.valueOf(this.tool_);
        if (toolValueOf == null) {
            return TombstoneProtos.MemoryError.Tool.UNRECOGNIZED;
        }
        return toolValueOf;
    }

    @Override // X.InterfaceC2394731Ii4
    public TombstoneProtos.MemoryError.Type getType() {
        TombstoneProtos.MemoryError.Type typeValueOf = TombstoneProtos.MemoryError.Type.valueOf(this.type_);
        if (typeValueOf == null) {
            return TombstoneProtos.MemoryError.Type.UNRECOGNIZED;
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

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJIIJJI;
        fieldAccessorTable.ensureFieldAccessorsInitialized(TombstoneProtos.MemoryError.class, C2396041IkB.class);
        return fieldAccessorTable;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.MemoryError build() {
        TombstoneProtos.MemoryError memoryErrorBuildPartial = buildPartial();
        if (memoryErrorBuildPartial.isInitialized()) {
            return memoryErrorBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) memoryErrorBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    public C2396041IkB clearHeap() {
        SingleFieldBuilderV3<TombstoneProtos.HeapObject, C2396051IkC, InterfaceC2394691Ii0> singleFieldBuilderV3 = this.heapBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (this.locationCase_ == 3) {
                this.locationCase_ = 0;
                this.location_ = null;
                onChanged();
            }
            return this;
        }
        if (this.locationCase_ == 3) {
            this.locationCase_ = 0;
            this.location_ = null;
        }
        singleFieldBuilderV3.clear();
        return this;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public TombstoneProtos.MemoryError getDefaultInstanceForType() {
        return TombstoneProtos.MemoryError.getDefaultInstance();
    }

    @Override // X.InterfaceC2394731Ii4
    public InterfaceC2394691Ii0 getHeapOrBuilder() {
        int i = this.locationCase_;
        if (i == 3) {
            SingleFieldBuilderV3<TombstoneProtos.HeapObject, C2396051IkC, InterfaceC2394691Ii0> singleFieldBuilderV3 = this.heapBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (InterfaceC2394691Ii0) singleFieldBuilderV3.getMessageOrBuilder();
            }
        } else if (i != 3) {
            return TombstoneProtos.HeapObject.getDefaultInstance();
        }
        return (TombstoneProtos.HeapObject) this.location_;
    }

    private SingleFieldBuilderV3<TombstoneProtos.HeapObject, C2396051IkC, InterfaceC2394691Ii0> getHeapFieldBuilder() {
        if (this.heapBuilder_ == null) {
            if (this.locationCase_ != 3) {
                this.location_ = TombstoneProtos.HeapObject.getDefaultInstance();
            }
            this.heapBuilder_ = new SingleFieldBuilderV3<>((AbstractMessage) this.location_, getParentForChildren(), isClean());
            this.location_ = null;
        }
        this.locationCase_ = 3;
        onChanged();
        return this.heapBuilder_;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.MemoryError buildPartial() {
        TombstoneProtos.MemoryError memoryError = new TombstoneProtos.MemoryError(this);
        memoryError.tool_ = this.tool_;
        memoryError.type_ = this.type_;
        if (this.locationCase_ == 3) {
            SingleFieldBuilderV3<TombstoneProtos.HeapObject, C2396051IkC, InterfaceC2394691Ii0> singleFieldBuilderV3 = this.heapBuilder_;
            if (singleFieldBuilderV3 == null) {
                memoryError.location_ = this.location_;
            } else {
                memoryError.location_ = singleFieldBuilderV3.build();
            }
        }
        memoryError.locationCase_ = this.locationCase_;
        onBuilt();
        return memoryError;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    @Override // X.InterfaceC2394731Ii4
    public TombstoneProtos.HeapObject getHeap() {
        SingleFieldBuilderV3<TombstoneProtos.HeapObject, C2396051IkC, InterfaceC2394691Ii0> singleFieldBuilderV3 = this.heapBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (this.locationCase_ == 3) {
                return (TombstoneProtos.HeapObject) this.location_;
            }
            return TombstoneProtos.HeapObject.getDefaultInstance();
        }
        if (this.locationCase_ == 3) {
            return (TombstoneProtos.HeapObject) singleFieldBuilderV3.getMessage();
        }
        return TombstoneProtos.HeapObject.getDefaultInstance();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396041IkB clear() {
        super.clear();
        this.tool_ = 0;
        this.type_ = 0;
        this.locationCase_ = 0;
        this.location_ = null;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396041IkB mo29clone() {
        return (C2396041IkB) super.mo29clone();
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
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396041IkB setToolValue(int i) {
        this.tool_ = i;
        onChanged();
        return this;
    }

    public C2396041IkB setTypeValue(int i) {
        this.type_ = i;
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
    public /* bridge */ /* synthetic */ Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396041IkB setTool(TombstoneProtos.MemoryError.Tool tool) {
        if (tool != null) {
            this.tool_ = tool.getNumber();
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396041IkB setType(TombstoneProtos.MemoryError.Type type) {
        if (type != null) {
            this.type_ = type.getNumber();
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

    public C2396041IkB(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396041IkB clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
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

    public C2396041IkB setHeap(TombstoneProtos.HeapObject heapObject) {
        SingleFieldBuilderV3<TombstoneProtos.HeapObject, C2396051IkC, InterfaceC2394691Ii0> singleFieldBuilderV3 = this.heapBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (heapObject != null) {
                this.location_ = heapObject;
                onChanged();
            } else {
                throw null;
            }
        } else {
            singleFieldBuilderV3.setMessage(heapObject);
        }
        this.locationCase_ = 3;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396041IkB setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396041IkB clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    public C2396041IkB mergeHeap(TombstoneProtos.HeapObject heapObject) {
        SingleFieldBuilderV3<TombstoneProtos.HeapObject, C2396051IkC, InterfaceC2394691Ii0> singleFieldBuilderV3 = this.heapBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (this.locationCase_ == 3 && this.location_ != TombstoneProtos.HeapObject.getDefaultInstance()) {
                C2396051IkC c2396051IkCNewBuilder = TombstoneProtos.HeapObject.newBuilder((TombstoneProtos.HeapObject) this.location_);
                c2396051IkCNewBuilder.mergeFrom(heapObject);
                this.location_ = c2396051IkCNewBuilder.buildPartial();
            } else {
                this.location_ = heapObject;
            }
            onChanged();
        } else {
            if (this.locationCase_ == 3) {
                singleFieldBuilderV3.mergeFrom(heapObject);
            }
            this.heapBuilder_.setMessage(heapObject);
        }
        this.locationCase_ = 3;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396041IkB mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396041IkB setHeap(C2396051IkC c2396051IkC) {
        SingleFieldBuilderV3<TombstoneProtos.HeapObject, C2396051IkC, InterfaceC2394691Ii0> singleFieldBuilderV3 = this.heapBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.location_ = c2396051IkC.build();
            onChanged();
        } else {
            singleFieldBuilderV3.setMessage(c2396051IkC.build());
        }
        this.locationCase_ = 3;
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
    public C2396041IkB mergeFrom(Message message) {
        if (message instanceof TombstoneProtos.MemoryError) {
            mergeFrom((TombstoneProtos.MemoryError) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C2396041IkB mergeFrom(TombstoneProtos.MemoryError memoryError) {
        if (memoryError == TombstoneProtos.MemoryError.getDefaultInstance()) {
            return this;
        }
        if (memoryError.tool_ != 0) {
            setToolValue(memoryError.getToolValue());
        }
        if (memoryError.type_ != 0) {
            setTypeValue(memoryError.getTypeValue());
        }
        if (C2394431Iha.LIZ[memoryError.getLocationCase().ordinal()] == 1) {
            mergeHeap(memoryError.getHeap());
        }
        mergeUnknownFields(memoryError.unknownFields);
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
    public C2396041IkB addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396041IkB setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396041IkB mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                TombstoneProtos.MemoryError partialFrom = TombstoneProtos.MemoryError.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom21", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                TombstoneProtos.MemoryError memoryError = (TombstoneProtos.MemoryError) e.getUnfinishedMessage();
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
    public C2396041IkB setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
