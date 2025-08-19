package X;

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
import com.ss.android.ugc.aweme.im.format.model.response.Format;

/* renamed from: X.1IkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396081IkF extends GeneratedMessageV3.Builder<C2396081IkF> implements InterfaceC2394811IiC {
    public SingleFieldBuilderV3<Format.StreamAudioV1PartResponse.Data, C2396031IkA, InterfaceC2394821IiD> dataBuilder_;
    public Format.StreamAudioV1PartResponse.Data data_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return Format.LIZ;
    }

    private void maybeForceBuilderInitialization() {
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return Format.LIZ;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    public C2396081IkF() {
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    public C2396081IkF clearData() {
        if (this.dataBuilder_ == null) {
            this.data_ = null;
            onChanged();
            return this;
        }
        this.data_ = null;
        this.dataBuilder_ = null;
        return this;
    }

    public C2396031IkA getDataBuilder() {
        onChanged();
        return (C2396031IkA) getDataFieldBuilder().getBuilder();
    }

    @Override // X.InterfaceC2394811IiC
    public boolean hasData() {
        if (this.dataBuilder_ == null && this.data_ == null) {
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Format.LIZIZ;
        fieldAccessorTable.ensureFieldAccessorsInitialized(Format.StreamAudioV1PartResponse.class, C2396081IkF.class);
        return fieldAccessorTable;
    }

    private SingleFieldBuilderV3<Format.StreamAudioV1PartResponse.Data, C2396031IkA, InterfaceC2394821IiD> getDataFieldBuilder() {
        if (this.dataBuilder_ == null) {
            this.dataBuilder_ = new SingleFieldBuilderV3<>(getData(), getParentForChildren(), isClean());
            this.data_ = null;
        }
        return this.dataBuilder_;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public Format.StreamAudioV1PartResponse build() {
        Format.StreamAudioV1PartResponse streamAudioV1PartResponseBuildPartial = buildPartial();
        if (streamAudioV1PartResponseBuildPartial.isInitialized()) {
            return streamAudioV1PartResponseBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) streamAudioV1PartResponseBuildPartial);
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public Format.StreamAudioV1PartResponse buildPartial() {
        Format.StreamAudioV1PartResponse streamAudioV1PartResponse = new Format.StreamAudioV1PartResponse(this);
        SingleFieldBuilderV3<Format.StreamAudioV1PartResponse.Data, C2396031IkA, InterfaceC2394821IiD> singleFieldBuilderV3 = this.dataBuilder_;
        if (singleFieldBuilderV3 == null) {
            streamAudioV1PartResponse.data_ = this.data_;
        } else {
            streamAudioV1PartResponse.data_ = (Format.StreamAudioV1PartResponse.Data) singleFieldBuilderV3.build();
        }
        onBuilt();
        return streamAudioV1PartResponse;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    @Override // X.InterfaceC2394811IiC
    public Format.StreamAudioV1PartResponse.Data getData() {
        SingleFieldBuilderV3<Format.StreamAudioV1PartResponse.Data, C2396031IkA, InterfaceC2394821IiD> singleFieldBuilderV3 = this.dataBuilder_;
        if (singleFieldBuilderV3 == null) {
            Format.StreamAudioV1PartResponse.Data data = this.data_;
            if (data == null) {
                return Format.StreamAudioV1PartResponse.Data.getDefaultInstance();
            }
            return data;
        }
        return (Format.StreamAudioV1PartResponse.Data) singleFieldBuilderV3.getMessage();
    }

    @Override // X.InterfaceC2394811IiC
    public InterfaceC2394821IiD getDataOrBuilder() {
        SingleFieldBuilderV3<Format.StreamAudioV1PartResponse.Data, C2396031IkA, InterfaceC2394821IiD> singleFieldBuilderV3 = this.dataBuilder_;
        if (singleFieldBuilderV3 != null) {
            return (InterfaceC2394821IiD) singleFieldBuilderV3.getMessageOrBuilder();
        }
        Format.StreamAudioV1PartResponse.Data data = this.data_;
        if (data == null) {
            return Format.StreamAudioV1PartResponse.Data.getDefaultInstance();
        }
        return data;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public Format.StreamAudioV1PartResponse getDefaultInstanceForType() {
        return Format.StreamAudioV1PartResponse.getDefaultInstance();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396081IkF clear() {
        super.clear();
        if (this.dataBuilder_ == null) {
            this.data_ = null;
            return this;
        }
        this.data_ = null;
        this.dataBuilder_ = null;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396081IkF mo29clone() {
        return (C2396081IkF) super.mo29clone();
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

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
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

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396081IkF(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396081IkF clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    public C2396081IkF mergeData(Format.StreamAudioV1PartResponse.Data data) {
        SingleFieldBuilderV3<Format.StreamAudioV1PartResponse.Data, C2396031IkA, InterfaceC2394821IiD> singleFieldBuilderV3 = this.dataBuilder_;
        if (singleFieldBuilderV3 == null) {
            Format.StreamAudioV1PartResponse.Data data2 = this.data_;
            if (data2 != null) {
                C2396031IkA c2396031IkANewBuilder = Format.StreamAudioV1PartResponse.Data.newBuilder(data2);
                c2396031IkANewBuilder.mergeFrom(data);
                this.data_ = c2396031IkANewBuilder.buildPartial();
            } else {
                this.data_ = data;
            }
            onChanged();
            return this;
        }
        singleFieldBuilderV3.mergeFrom(data);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396081IkF setData(Format.StreamAudioV1PartResponse.Data data) {
        SingleFieldBuilderV3<Format.StreamAudioV1PartResponse.Data, C2396031IkA, InterfaceC2394821IiD> singleFieldBuilderV3 = this.dataBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (data != null) {
                this.data_ = data;
                onChanged();
                return this;
            }
            throw null;
        }
        singleFieldBuilderV3.setMessage(data);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396081IkF setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396081IkF clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396081IkF mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396081IkF setData(C2396031IkA c2396031IkA) {
        SingleFieldBuilderV3<Format.StreamAudioV1PartResponse.Data, C2396031IkA, InterfaceC2394821IiD> singleFieldBuilderV3 = this.dataBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.data_ = c2396031IkA.build();
            onChanged();
            return this;
        }
        singleFieldBuilderV3.setMessage(c2396031IkA.build());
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
    public C2396081IkF mergeFrom(Message message) {
        if (message instanceof Format.StreamAudioV1PartResponse) {
            mergeFrom((Format.StreamAudioV1PartResponse) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C2396081IkF mergeFrom(Format.StreamAudioV1PartResponse streamAudioV1PartResponse) {
        if (streamAudioV1PartResponse == Format.StreamAudioV1PartResponse.getDefaultInstance()) {
            return this;
        }
        if (streamAudioV1PartResponse.hasData()) {
            mergeData(streamAudioV1PartResponse.getData());
        }
        mergeUnknownFields(streamAudioV1PartResponse.unknownFields);
        onChanged();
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
    public C2396081IkF addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396081IkF setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396081IkF mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                Format.StreamAudioV1PartResponse partialFrom = Format.StreamAudioV1PartResponse.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.mo.res4.for50", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                Format.StreamAudioV1PartResponse streamAudioV1PartResponse = (Format.StreamAudioV1PartResponse) e.getUnfinishedMessage();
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
    public C2396081IkF setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
