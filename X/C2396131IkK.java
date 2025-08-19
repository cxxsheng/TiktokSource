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

/* renamed from: X.1IkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396131IkK extends GeneratedMessageV3.Builder<C2396131IkK> implements InterfaceC2394491Ihg {
    public Object buildId_;
    public long fileMapOffset_;
    public Object fileName_;
    public Object functionName_;
    public long functionOffset_;
    public long pc_;
    public long relPc_;
    public long sp_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return TombstoneProtos.LJIJ;
    }

    private void maybeForceBuilderInitialization() {
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return TombstoneProtos.LJIJ;
    }

    @Override // X.InterfaceC2394491Ihg
    public long getFileMapOffset() {
        return this.fileMapOffset_;
    }

    @Override // X.InterfaceC2394491Ihg
    public long getFunctionOffset() {
        return this.functionOffset_;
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

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    public C2396131IkK clearFileMapOffset() {
        this.fileMapOffset_ = 0L;
        onChanged();
        return this;
    }

    public C2396131IkK clearFunctionOffset() {
        this.functionOffset_ = 0L;
        onChanged();
        return this;
    }

    public C2396131IkK clearPc() {
        this.pc_ = 0L;
        onChanged();
        return this;
    }

    public C2396131IkK clearRelPc() {
        this.relPc_ = 0L;
        onChanged();
        return this;
    }

    public C2396131IkK clearSp() {
        this.sp_ = 0L;
        onChanged();
        return this;
    }

    public C2396131IkK() {
        this.functionName_ = "";
        this.fileName_ = "";
        this.buildId_ = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    public C2396131IkK clearBuildId() {
        this.buildId_ = TombstoneProtos.BacktraceFrame.getDefaultInstance().getBuildId();
        onChanged();
        return this;
    }

    public C2396131IkK clearFileName() {
        this.fileName_ = TombstoneProtos.BacktraceFrame.getDefaultInstance().getFileName();
        onChanged();
        return this;
    }

    public C2396131IkK clearFunctionName() {
        this.functionName_ = TombstoneProtos.BacktraceFrame.getDefaultInstance().getFunctionName();
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJIJI;
        fieldAccessorTable.ensureFieldAccessorsInitialized(TombstoneProtos.BacktraceFrame.class, C2396131IkK.class);
        return fieldAccessorTable;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.BacktraceFrame build() {
        TombstoneProtos.BacktraceFrame backtraceFrameBuildPartial = buildPartial();
        if (backtraceFrameBuildPartial.isInitialized()) {
            return backtraceFrameBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) backtraceFrameBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    @Override // X.InterfaceC2394491Ihg
    public String getBuildId() {
        Object obj = this.buildId_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.buildId_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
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

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public TombstoneProtos.BacktraceFrame getDefaultInstanceForType() {
        return TombstoneProtos.BacktraceFrame.getDefaultInstance();
    }

    @Override // X.InterfaceC2394491Ihg
    public String getFileName() {
        Object obj = this.fileName_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.fileName_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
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
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.functionName_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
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

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.BacktraceFrame buildPartial() {
        TombstoneProtos.BacktraceFrame backtraceFrame = new TombstoneProtos.BacktraceFrame(this);
        backtraceFrame.relPc_ = this.relPc_;
        backtraceFrame.pc_ = this.pc_;
        backtraceFrame.sp_ = this.sp_;
        backtraceFrame.functionName_ = this.functionName_;
        backtraceFrame.functionOffset_ = this.functionOffset_;
        backtraceFrame.fileName_ = this.fileName_;
        backtraceFrame.fileMapOffset_ = this.fileMapOffset_;
        backtraceFrame.buildId_ = this.buildId_;
        onBuilt();
        return backtraceFrame;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396131IkK clear() {
        super.clear();
        this.relPc_ = 0L;
        this.pc_ = 0L;
        this.sp_ = 0L;
        this.functionName_ = "";
        this.functionOffset_ = 0L;
        this.fileName_ = "";
        this.fileMapOffset_ = 0L;
        this.buildId_ = "";
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396131IkK mo29clone() {
        return (C2396131IkK) super.mo29clone();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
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

    public C2396131IkK setFileMapOffset(long j) {
        this.fileMapOffset_ = j;
        onChanged();
        return this;
    }

    public C2396131IkK setFunctionOffset(long j) {
        this.functionOffset_ = j;
        onChanged();
        return this;
    }

    public C2396131IkK setPc(long j) {
        this.pc_ = j;
        onChanged();
        return this;
    }

    public C2396131IkK setRelPc(long j) {
        this.relPc_ = j;
        onChanged();
        return this;
    }

    public C2396131IkK setSp(long j) {
        this.sp_ = j;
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
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396131IkK setBuildId(String str) {
        if (str != null) {
            this.buildId_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396131IkK setBuildIdBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.buildId_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396131IkK setFileName(String str) {
        if (str != null) {
            this.fileName_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396131IkK setFileNameBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.fileName_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396131IkK setFunctionName(String str) {
        if (str != null) {
            this.functionName_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396131IkK setFunctionNameBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.functionName_ = byteString;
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

    public C2396131IkK(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.functionName_ = "";
        this.fileName_ = "";
        this.buildId_ = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396131IkK clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396131IkK setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396131IkK clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396131IkK mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.mergeUnknownFields(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396131IkK mergeFrom(Message message) {
        if (message instanceof TombstoneProtos.BacktraceFrame) {
            mergeFrom((TombstoneProtos.BacktraceFrame) message);
            return this;
        }
        super.mergeFrom(message);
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

    public C2396131IkK mergeFrom(TombstoneProtos.BacktraceFrame backtraceFrame) {
        if (backtraceFrame == TombstoneProtos.BacktraceFrame.getDefaultInstance()) {
            return this;
        }
        if (backtraceFrame.getRelPc() != 0) {
            setRelPc(backtraceFrame.getRelPc());
        }
        if (backtraceFrame.getPc() != 0) {
            setPc(backtraceFrame.getPc());
        }
        if (backtraceFrame.getSp() != 0) {
            setSp(backtraceFrame.getSp());
        }
        if (!backtraceFrame.getFunctionName().isEmpty()) {
            this.functionName_ = backtraceFrame.functionName_;
            onChanged();
        }
        if (backtraceFrame.getFunctionOffset() != 0) {
            setFunctionOffset(backtraceFrame.getFunctionOffset());
        }
        if (!backtraceFrame.getFileName().isEmpty()) {
            this.fileName_ = backtraceFrame.fileName_;
            onChanged();
        }
        if (backtraceFrame.getFileMapOffset() != 0) {
            setFileMapOffset(backtraceFrame.getFileMapOffset());
        }
        if (!backtraceFrame.getBuildId().isEmpty()) {
            this.buildId_ = backtraceFrame.buildId_;
            onChanged();
        }
        mergeUnknownFields(backtraceFrame.unknownFields);
        onChanged();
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
    public C2396131IkK addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396131IkK setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396131IkK mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                TombstoneProtos.BacktraceFrame partialFrom = TombstoneProtos.BacktraceFrame.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom20", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                TombstoneProtos.BacktraceFrame backtraceFrame = (TombstoneProtos.BacktraceFrame) e.getUnfinishedMessage();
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
    public C2396131IkK setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
