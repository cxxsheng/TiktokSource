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

/* renamed from: X.1IkE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396071IkE extends GeneratedMessageV3.Builder<C2396071IkE> implements InterfaceC2394451Ihc {
    public int detailsCase_;
    public Object details_;
    public Object humanReadable_;
    public SingleFieldBuilderV3<TombstoneProtos.MemoryError, C2396041IkB, InterfaceC2394731Ii4> memoryErrorBuilder_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return TombstoneProtos.LJIIL;
    }

    private void maybeForceBuilderInitialization() {
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return TombstoneProtos.LJIIL;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    @Override // X.InterfaceC2394451Ihc
    public TombstoneProtos.Cause.DetailsCase getDetailsCase() {
        return TombstoneProtos.Cause.DetailsCase.forNumber(this.detailsCase_);
    }

    public C2396071IkE() {
        this.humanReadable_ = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    public C2396071IkE clearDetails() {
        this.detailsCase_ = 0;
        this.details_ = null;
        onChanged();
        return this;
    }

    public C2396071IkE clearHumanReadable() {
        this.humanReadable_ = TombstoneProtos.Cause.getDefaultInstance().getHumanReadable();
        onChanged();
        return this;
    }

    public C2396041IkB getMemoryErrorBuilder() {
        return (C2396041IkB) getMemoryErrorFieldBuilder().getBuilder();
    }

    @Override // X.InterfaceC2394451Ihc
    public boolean hasMemoryError() {
        if (this.detailsCase_ == 2) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJIILIIL;
        fieldAccessorTable.ensureFieldAccessorsInitialized(TombstoneProtos.Cause.class, C2396071IkE.class);
        return fieldAccessorTable;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.Cause build() {
        TombstoneProtos.Cause causeBuildPartial = buildPartial();
        if (causeBuildPartial.isInitialized()) {
            return causeBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) causeBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    public C2396071IkE clearMemoryError() {
        SingleFieldBuilderV3<TombstoneProtos.MemoryError, C2396041IkB, InterfaceC2394731Ii4> singleFieldBuilderV3 = this.memoryErrorBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (this.detailsCase_ == 2) {
                this.detailsCase_ = 0;
                this.details_ = null;
                onChanged();
            }
            return this;
        }
        if (this.detailsCase_ == 2) {
            this.detailsCase_ = 0;
            this.details_ = null;
        }
        singleFieldBuilderV3.clear();
        return this;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public TombstoneProtos.Cause getDefaultInstanceForType() {
        return TombstoneProtos.Cause.getDefaultInstance();
    }

    @Override // X.InterfaceC2394451Ihc
    public String getHumanReadable() {
        Object obj = this.humanReadable_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.humanReadable_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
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

    @Override // X.InterfaceC2394451Ihc
    public InterfaceC2394731Ii4 getMemoryErrorOrBuilder() {
        int i = this.detailsCase_;
        if (i == 2) {
            SingleFieldBuilderV3<TombstoneProtos.MemoryError, C2396041IkB, InterfaceC2394731Ii4> singleFieldBuilderV3 = this.memoryErrorBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (InterfaceC2394731Ii4) singleFieldBuilderV3.getMessageOrBuilder();
            }
        } else if (i != 2) {
            return TombstoneProtos.MemoryError.getDefaultInstance();
        }
        return (TombstoneProtos.MemoryError) this.details_;
    }

    private SingleFieldBuilderV3<TombstoneProtos.MemoryError, C2396041IkB, InterfaceC2394731Ii4> getMemoryErrorFieldBuilder() {
        if (this.memoryErrorBuilder_ == null) {
            if (this.detailsCase_ != 2) {
                this.details_ = TombstoneProtos.MemoryError.getDefaultInstance();
            }
            this.memoryErrorBuilder_ = new SingleFieldBuilderV3<>((AbstractMessage) this.details_, getParentForChildren(), isClean());
            this.details_ = null;
        }
        this.detailsCase_ = 2;
        onChanged();
        return this.memoryErrorBuilder_;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.Cause buildPartial() {
        TombstoneProtos.Cause cause = new TombstoneProtos.Cause(this);
        cause.humanReadable_ = this.humanReadable_;
        if (this.detailsCase_ == 2) {
            SingleFieldBuilderV3<TombstoneProtos.MemoryError, C2396041IkB, InterfaceC2394731Ii4> singleFieldBuilderV3 = this.memoryErrorBuilder_;
            if (singleFieldBuilderV3 == null) {
                cause.details_ = this.details_;
            } else {
                cause.details_ = singleFieldBuilderV3.build();
            }
        }
        cause.detailsCase_ = this.detailsCase_;
        onBuilt();
        return cause;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    @Override // X.InterfaceC2394451Ihc
    public TombstoneProtos.MemoryError getMemoryError() {
        SingleFieldBuilderV3<TombstoneProtos.MemoryError, C2396041IkB, InterfaceC2394731Ii4> singleFieldBuilderV3 = this.memoryErrorBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (this.detailsCase_ == 2) {
                return (TombstoneProtos.MemoryError) this.details_;
            }
            return TombstoneProtos.MemoryError.getDefaultInstance();
        }
        if (this.detailsCase_ == 2) {
            return (TombstoneProtos.MemoryError) singleFieldBuilderV3.getMessage();
        }
        return TombstoneProtos.MemoryError.getDefaultInstance();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396071IkE clear() {
        super.clear();
        this.humanReadable_ = "";
        this.detailsCase_ = 0;
        this.details_ = null;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396071IkE mo29clone() {
        return (C2396071IkE) super.mo29clone();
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
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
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

    public C2396071IkE setHumanReadable(String str) {
        if (str != null) {
            this.humanReadable_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396071IkE setHumanReadableBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.humanReadable_ = byteString;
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

    public C2396071IkE(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.humanReadable_ = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396071IkE clearField(Descriptors.FieldDescriptor fieldDescriptor) {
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

    public C2396071IkE setMemoryError(TombstoneProtos.MemoryError memoryError) {
        SingleFieldBuilderV3<TombstoneProtos.MemoryError, C2396041IkB, InterfaceC2394731Ii4> singleFieldBuilderV3 = this.memoryErrorBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (memoryError != null) {
                this.details_ = memoryError;
                onChanged();
            } else {
                throw null;
            }
        } else {
            singleFieldBuilderV3.setMessage(memoryError);
        }
        this.detailsCase_ = 2;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396071IkE setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396071IkE clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    public C2396071IkE mergeMemoryError(TombstoneProtos.MemoryError memoryError) {
        SingleFieldBuilderV3<TombstoneProtos.MemoryError, C2396041IkB, InterfaceC2394731Ii4> singleFieldBuilderV3 = this.memoryErrorBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (this.detailsCase_ == 2 && this.details_ != TombstoneProtos.MemoryError.getDefaultInstance()) {
                C2396041IkB c2396041IkBNewBuilder = TombstoneProtos.MemoryError.newBuilder((TombstoneProtos.MemoryError) this.details_);
                c2396041IkBNewBuilder.mergeFrom(memoryError);
                this.details_ = c2396041IkBNewBuilder.buildPartial();
            } else {
                this.details_ = memoryError;
            }
            onChanged();
        } else {
            if (this.detailsCase_ == 2) {
                singleFieldBuilderV3.mergeFrom(memoryError);
            }
            this.memoryErrorBuilder_.setMessage(memoryError);
        }
        this.detailsCase_ = 2;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396071IkE mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396071IkE setMemoryError(C2396041IkB c2396041IkB) {
        SingleFieldBuilderV3<TombstoneProtos.MemoryError, C2396041IkB, InterfaceC2394731Ii4> singleFieldBuilderV3 = this.memoryErrorBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.details_ = c2396041IkB.build();
            onChanged();
        } else {
            singleFieldBuilderV3.setMessage(c2396041IkB.build());
        }
        this.detailsCase_ = 2;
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

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396071IkE mergeFrom(Message message) {
        if (message instanceof TombstoneProtos.Cause) {
            mergeFrom((TombstoneProtos.Cause) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C2396071IkE mergeFrom(TombstoneProtos.Cause cause) {
        if (cause == TombstoneProtos.Cause.getDefaultInstance()) {
            return this;
        }
        if (!cause.getHumanReadable().isEmpty()) {
            this.humanReadable_ = cause.humanReadable_;
            onChanged();
        }
        if (C2394431Iha.LIZIZ[cause.getDetailsCase().ordinal()] == 1) {
            mergeMemoryError(cause.getMemoryError());
        }
        mergeUnknownFields(cause.unknownFields);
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
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396071IkE addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396071IkE setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396071IkE mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                TombstoneProtos.Cause partialFrom = TombstoneProtos.Cause.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom29", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                TombstoneProtos.Cause cause = (TombstoneProtos.Cause) e.getUnfinishedMessage();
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
    public C2396071IkE setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
