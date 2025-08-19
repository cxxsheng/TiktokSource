package X;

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
import com.ss.android.ugc.aweme.im.format.model.response.Format;

/* renamed from: X.1IkA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396031IkA extends GeneratedMessageV3.Builder<C2396031IkA> implements InterfaceC2394821IiD {
    public int audioDataPartSize_;
    public ByteString audioData_;
    public int bits_;
    public int channels_;
    public boolean done_;
    public int errCode_;
    public Object format_;
    public int id_;
    public int rate_;
    public Object streamId_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return Format.LIZJ;
    }

    private void maybeForceBuilderInitialization() {
    }

    @Override // X.InterfaceC2394821IiD
    public ByteString getAudioData() {
        return this.audioData_;
    }

    @Override // X.InterfaceC2394821IiD
    public int getAudioDataPartSize() {
        return this.audioDataPartSize_;
    }

    @Override // X.InterfaceC2394821IiD
    public int getBits() {
        return this.bits_;
    }

    @Override // X.InterfaceC2394821IiD
    public int getChannels() {
        return this.channels_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return Format.LIZJ;
    }

    @Override // X.InterfaceC2394821IiD
    public boolean getDone() {
        return this.done_;
    }

    @Override // X.InterfaceC2394821IiD
    public int getErrCodeValue() {
        return this.errCode_;
    }

    @Override // X.InterfaceC2394821IiD
    public int getId() {
        return this.id_;
    }

    @Override // X.InterfaceC2394821IiD
    public int getRate() {
        return this.rate_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    public C2396031IkA clearAudioDataPartSize() {
        this.audioDataPartSize_ = 0;
        onChanged();
        return this;
    }

    public C2396031IkA clearBits() {
        this.bits_ = 0;
        onChanged();
        return this;
    }

    public C2396031IkA clearChannels() {
        this.channels_ = 0;
        onChanged();
        return this;
    }

    public C2396031IkA clearDone() {
        this.done_ = false;
        onChanged();
        return this;
    }

    public C2396031IkA clearErrCode() {
        this.errCode_ = 0;
        onChanged();
        return this;
    }

    public C2396031IkA clearId() {
        this.id_ = 0;
        onChanged();
        return this;
    }

    public C2396031IkA clearRate() {
        this.rate_ = 0;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    public C2396031IkA clearAudioData() {
        this.audioData_ = Format.StreamAudioV1PartResponse.Data.getDefaultInstance().getAudioData();
        onChanged();
        return this;
    }

    public C2396031IkA clearFormat() {
        this.format_ = Format.StreamAudioV1PartResponse.Data.getDefaultInstance().getFormat();
        onChanged();
        return this;
    }

    public C2396031IkA clearStreamId() {
        this.streamId_ = Format.StreamAudioV1PartResponse.Data.getDefaultInstance().getStreamId();
        onChanged();
        return this;
    }

    @Override // X.InterfaceC2394821IiD
    public Format.ErrorCode getErrCode() {
        Format.ErrorCode errorCodeValueOf = Format.ErrorCode.valueOf(this.errCode_);
        if (errorCodeValueOf == null) {
            return Format.ErrorCode.UNRECOGNIZED;
        }
        return errorCodeValueOf;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Format.LIZLLL;
        fieldAccessorTable.ensureFieldAccessorsInitialized(Format.StreamAudioV1PartResponse.Data.class, C2396031IkA.class);
        return fieldAccessorTable;
    }

    public C2396031IkA() {
        this.format_ = "";
        this.streamId_ = "";
        this.audioData_ = ByteString.EMPTY;
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public Format.StreamAudioV1PartResponse.Data build() {
        Format.StreamAudioV1PartResponse.Data dataBuildPartial = buildPartial();
        if (dataBuildPartial.isInitialized()) {
            return dataBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) dataBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public Format.StreamAudioV1PartResponse.Data getDefaultInstanceForType() {
        return Format.StreamAudioV1PartResponse.Data.getDefaultInstance();
    }

    @Override // X.InterfaceC2394821IiD
    public String getFormat() {
        Object obj = this.format_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.format_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394821IiD
    public ByteString getFormatBytes() {
        Object obj = this.format_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.format_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // X.InterfaceC2394821IiD
    public String getStreamId() {
        Object obj = this.streamId_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.streamId_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394821IiD
    public ByteString getStreamIdBytes() {
        Object obj = this.streamId_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.streamId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public Format.StreamAudioV1PartResponse.Data buildPartial() {
        Format.StreamAudioV1PartResponse.Data data = new Format.StreamAudioV1PartResponse.Data(this);
        data.id_ = this.id_;
        data.format_ = this.format_;
        data.rate_ = this.rate_;
        data.bits_ = this.bits_;
        data.channels_ = this.channels_;
        data.audioDataPartSize_ = this.audioDataPartSize_;
        data.done_ = this.done_;
        data.streamId_ = this.streamId_;
        data.errCode_ = this.errCode_;
        data.audioData_ = this.audioData_;
        onBuilt();
        return data;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396031IkA clear() {
        super.clear();
        this.id_ = 0;
        this.format_ = "";
        this.rate_ = 0;
        this.bits_ = 0;
        this.channels_ = 0;
        this.audioDataPartSize_ = 0;
        this.done_ = false;
        this.streamId_ = "";
        this.errCode_ = 0;
        this.audioData_ = ByteString.EMPTY;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396031IkA mo29clone() {
        return (C2396031IkA) super.mo29clone();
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
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396031IkA setAudioDataPartSize(int i) {
        this.audioDataPartSize_ = i;
        onChanged();
        return this;
    }

    public C2396031IkA setBits(int i) {
        this.bits_ = i;
        onChanged();
        return this;
    }

    public C2396031IkA setChannels(int i) {
        this.channels_ = i;
        onChanged();
        return this;
    }

    public C2396031IkA setDone(boolean z) {
        this.done_ = z;
        onChanged();
        return this;
    }

    public C2396031IkA setErrCodeValue(int i) {
        this.errCode_ = i;
        onChanged();
        return this;
    }

    public C2396031IkA setId(int i) {
        this.id_ = i;
        onChanged();
        return this;
    }

    public C2396031IkA setRate(int i) {
        this.rate_ = i;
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
    public /* bridge */ /* synthetic */ Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396031IkA setAudioData(ByteString byteString) {
        if (byteString != null) {
            this.audioData_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396031IkA setErrCode(Format.ErrorCode errorCode) {
        if (errorCode != null) {
            this.errCode_ = errorCode.getNumber();
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396031IkA setFormat(String str) {
        if (str != null) {
            this.format_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396031IkA setFormatBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.format_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396031IkA setStreamId(String str) {
        if (str != null) {
            this.streamId_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396031IkA setStreamIdBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.streamId_ = byteString;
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
    public C2396031IkA clearField(Descriptors.FieldDescriptor fieldDescriptor) {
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
    public final C2396031IkA setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    public C2396031IkA(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.format_ = "";
        this.streamId_ = "";
        this.audioData_ = ByteString.EMPTY;
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396031IkA clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396031IkA mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.mergeUnknownFields(unknownFieldSet);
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
    public C2396031IkA mergeFrom(Message message) {
        if (message instanceof Format.StreamAudioV1PartResponse.Data) {
            mergeFrom((Format.StreamAudioV1PartResponse.Data) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C2396031IkA mergeFrom(Format.StreamAudioV1PartResponse.Data data) {
        if (data == Format.StreamAudioV1PartResponse.Data.getDefaultInstance()) {
            return this;
        }
        if (data.getId() != 0) {
            setId(data.getId());
        }
        if (!data.getFormat().isEmpty()) {
            this.format_ = data.format_;
            onChanged();
        }
        if (data.getRate() != 0) {
            setRate(data.getRate());
        }
        if (data.getBits() != 0) {
            setBits(data.getBits());
        }
        if (data.getChannels() != 0) {
            setChannels(data.getChannels());
        }
        if (data.getAudioDataPartSize() != 0) {
            setAudioDataPartSize(data.getAudioDataPartSize());
        }
        if (data.getDone()) {
            setDone(data.getDone());
        }
        if (!data.getStreamId().isEmpty()) {
            this.streamId_ = data.streamId_;
            onChanged();
        }
        if (data.errCode_ != 0) {
            setErrCodeValue(data.getErrCodeValue());
        }
        if (data.getAudioData() != ByteString.EMPTY) {
            setAudioData(data.getAudioData());
        }
        mergeUnknownFields(data.unknownFields);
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
    public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396031IkA addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396031IkA setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396031IkA mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                Format.StreamAudioV1PartResponse.Data partialFrom = Format.StreamAudioV1PartResponse.Data.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.mo.res4.for40", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                Format.StreamAudioV1PartResponse.Data data = (Format.StreamAudioV1PartResponse.Data) e.getUnfinishedMessage();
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
    public C2396031IkA setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
