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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UnknownFieldSet;
import com.ss.android.ugc.aweme.im.format.model.response.Format;

/* renamed from: X.1IkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396161IkN extends GeneratedMessageV3.Builder<C2396161IkN> implements InterfaceC2394771Ii8 {
    public ByteString body_;
    public SingleFieldBuilderV3<Format.PBResponse.Header, C2396171IkO, InterfaceC2394761Ii7> headerBuilder_;
    public Format.PBResponse.Header header_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return Format.LJ;
    }

    private void maybeForceBuilderInitialization() {
    }

    @Override // X.InterfaceC2394771Ii8
    public ByteString getBody() {
        return this.body_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return Format.LJ;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    public C2396161IkN clearBody() {
        this.body_ = Format.PBResponse.getDefaultInstance().getBody();
        onChanged();
        return this;
    }

    public C2396161IkN clearHeader() {
        if (this.headerBuilder_ == null) {
            this.header_ = null;
            onChanged();
            return this;
        }
        this.header_ = null;
        this.headerBuilder_ = null;
        return this;
    }

    public C2396171IkO getHeaderBuilder() {
        onChanged();
        return (C2396171IkO) getHeaderFieldBuilder().getBuilder();
    }

    @Override // X.InterfaceC2394771Ii8
    public boolean hasHeader() {
        if (this.headerBuilder_ == null && this.header_ == null) {
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Format.LJFF;
        fieldAccessorTable.ensureFieldAccessorsInitialized(Format.PBResponse.class, C2396161IkN.class);
        return fieldAccessorTable;
    }

    public C2396161IkN() {
        this.body_ = ByteString.EMPTY;
        maybeForceBuilderInitialization();
    }

    private SingleFieldBuilderV3<Format.PBResponse.Header, C2396171IkO, InterfaceC2394761Ii7> getHeaderFieldBuilder() {
        if (this.headerBuilder_ == null) {
            this.headerBuilder_ = new SingleFieldBuilderV3<>(getHeader(), getParentForChildren(), isClean());
            this.header_ = null;
        }
        return this.headerBuilder_;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public Format.PBResponse build() {
        Format.PBResponse pBResponseBuildPartial = buildPartial();
        if (pBResponseBuildPartial.isInitialized()) {
            return pBResponseBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) pBResponseBuildPartial);
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public Format.PBResponse buildPartial() {
        Format.PBResponse pBResponse = new Format.PBResponse(this);
        SingleFieldBuilderV3<Format.PBResponse.Header, C2396171IkO, InterfaceC2394761Ii7> singleFieldBuilderV3 = this.headerBuilder_;
        if (singleFieldBuilderV3 == null) {
            pBResponse.header_ = this.header_;
        } else {
            pBResponse.header_ = (Format.PBResponse.Header) singleFieldBuilderV3.build();
        }
        pBResponse.body_ = this.body_;
        onBuilt();
        return pBResponse;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public Format.PBResponse getDefaultInstanceForType() {
        return Format.PBResponse.getDefaultInstance();
    }

    @Override // X.InterfaceC2394771Ii8
    public Format.PBResponse.Header getHeader() {
        SingleFieldBuilderV3<Format.PBResponse.Header, C2396171IkO, InterfaceC2394761Ii7> singleFieldBuilderV3 = this.headerBuilder_;
        if (singleFieldBuilderV3 == null) {
            Format.PBResponse.Header header = this.header_;
            if (header == null) {
                return Format.PBResponse.Header.getDefaultInstance();
            }
            return header;
        }
        return (Format.PBResponse.Header) singleFieldBuilderV3.getMessage();
    }

    @Override // X.InterfaceC2394771Ii8
    public InterfaceC2394761Ii7 getHeaderOrBuilder() {
        SingleFieldBuilderV3<Format.PBResponse.Header, C2396171IkO, InterfaceC2394761Ii7> singleFieldBuilderV3 = this.headerBuilder_;
        if (singleFieldBuilderV3 != null) {
            return (InterfaceC2394761Ii7) singleFieldBuilderV3.getMessageOrBuilder();
        }
        Format.PBResponse.Header header = this.header_;
        if (header == null) {
            return Format.PBResponse.Header.getDefaultInstance();
        }
        return header;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396161IkN clear() {
        super.clear();
        if (this.headerBuilder_ == null) {
            this.header_ = null;
        } else {
            this.header_ = null;
            this.headerBuilder_ = null;
        }
        this.body_ = ByteString.EMPTY;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396161IkN mo29clone() {
        return (C2396161IkN) super.mo29clone();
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
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396161IkN(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.body_ = ByteString.EMPTY;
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
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396161IkN setBody(ByteString byteString) {
        if (byteString != null) {
            this.body_ = byteString;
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

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396161IkN clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    public C2396161IkN mergeHeader(Format.PBResponse.Header header) {
        SingleFieldBuilderV3<Format.PBResponse.Header, C2396171IkO, InterfaceC2394761Ii7> singleFieldBuilderV3 = this.headerBuilder_;
        if (singleFieldBuilderV3 == null) {
            Format.PBResponse.Header header2 = this.header_;
            if (header2 != null) {
                C2396171IkO c2396171IkONewBuilder = Format.PBResponse.Header.newBuilder(header2);
                c2396171IkONewBuilder.mergeFrom(header);
                this.header_ = c2396171IkONewBuilder.buildPartial();
            } else {
                this.header_ = header;
            }
            onChanged();
            return this;
        }
        singleFieldBuilderV3.mergeFrom(header);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396161IkN setHeader(Format.PBResponse.Header header) {
        SingleFieldBuilderV3<Format.PBResponse.Header, C2396171IkO, InterfaceC2394761Ii7> singleFieldBuilderV3 = this.headerBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (header != null) {
                this.header_ = header;
                onChanged();
                return this;
            }
            throw null;
        }
        singleFieldBuilderV3.setMessage(header);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396161IkN setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396161IkN clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396161IkN mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396161IkN setHeader(C2396171IkO c2396171IkO) {
        SingleFieldBuilderV3<Format.PBResponse.Header, C2396171IkO, InterfaceC2394761Ii7> singleFieldBuilderV3 = this.headerBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.header_ = c2396171IkO.build();
            onChanged();
            return this;
        }
        singleFieldBuilderV3.setMessage(c2396171IkO.build());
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
    public C2396161IkN mergeFrom(Message message) {
        if (message instanceof Format.PBResponse) {
            mergeFrom((Format.PBResponse) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C2396161IkN mergeFrom(Format.PBResponse pBResponse) {
        if (pBResponse == Format.PBResponse.getDefaultInstance()) {
            return this;
        }
        if (pBResponse.hasHeader()) {
            mergeHeader(pBResponse.getHeader());
        }
        if (pBResponse.getBody() != ByteString.EMPTY) {
            setBody(pBResponse.getBody());
        }
        mergeUnknownFields(pBResponse.unknownFields);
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
    public C2396161IkN addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396161IkN setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396161IkN mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                Format.PBResponse partialFrom = Format.PBResponse.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.mo.res4.for37", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                Format.PBResponse pBResponse = (Format.PBResponse) e.getUnfinishedMessage();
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
    public C2396161IkN setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
