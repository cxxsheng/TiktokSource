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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UnknownFieldSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1IkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396061IkD extends GeneratedMessageV3.Builder<C2396061IkD> implements InterfaceC2394531Ihk {
    public int bitField0_;
    public RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> logsBuilder_;
    public List<TombstoneProtos.LogMessage> logs_;
    public Object name_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return TombstoneProtos.LJJIIJ;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return TombstoneProtos.LJJIIJ;
    }

    private void maybeForceBuilderInitialization() {
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            getLogsFieldBuilder();
        }
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    public C2396061IkD clearName() {
        this.name_ = TombstoneProtos.LogBuffer.getDefaultInstance().getName();
        onChanged();
        return this;
    }

    public List<C2396101IkH> getLogsBuilderList() {
        return getLogsFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394531Ihk
    public int getLogsCount() {
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.logs_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394531Ihk
    public List<TombstoneProtos.LogMessage> getLogsList() {
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.logs_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394531Ihk
    public List<? extends InterfaceC2394461Ihd> getLogsOrBuilderList() {
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.logs_);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJJIIJZLJL;
        fieldAccessorTable.ensureFieldAccessorsInitialized(TombstoneProtos.LogBuffer.class, C2396061IkD.class);
        return fieldAccessorTable;
    }

    public C2396061IkD() {
        this.name_ = "";
        this.logs_ = Collections.emptyList();
        maybeForceBuilderInitialization();
    }

    private void ensureLogsIsMutable() {
        if ((this.bitField0_ & 2) != 2) {
            this.logs_ = new ArrayList(this.logs_);
            this.bitField0_ |= 2;
        }
    }

    public C2396101IkH addLogsBuilder() {
        return (C2396101IkH) getLogsFieldBuilder().addBuilder(TombstoneProtos.LogMessage.getDefaultInstance());
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.LogBuffer build() {
        TombstoneProtos.LogBuffer logBufferBuildPartial = buildPartial();
        if (logBufferBuildPartial.isInitialized()) {
            return logBufferBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) logBufferBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    public C2396061IkD clearLogs() {
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.logs_ = Collections.emptyList();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public TombstoneProtos.LogBuffer getDefaultInstanceForType() {
        return TombstoneProtos.LogBuffer.getDefaultInstance();
    }

    @Override // X.InterfaceC2394531Ihk
    public String getName() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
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

    private RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> getLogsFieldBuilder() {
        boolean z;
        if (this.logsBuilder_ == null) {
            List<TombstoneProtos.LogMessage> list = this.logs_;
            if ((this.bitField0_ & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            this.logsBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.logs_ = null;
        }
        return this.logsBuilder_;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.LogBuffer buildPartial() {
        TombstoneProtos.LogBuffer logBuffer = new TombstoneProtos.LogBuffer(this);
        logBuffer.name_ = this.name_;
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if ((this.bitField0_ & 2) == 2) {
                this.logs_ = Collections.unmodifiableList(this.logs_);
                this.bitField0_ &= -3;
            }
            logBuffer.logs_ = this.logs_;
        } else {
            logBuffer.logs_ = repeatedFieldBuilderV3.build();
        }
        logBuffer.bitField0_ = 0;
        onBuilt();
        return logBuffer;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396061IkD clear() {
        super.clear();
        this.name_ = "";
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.logs_ = Collections.emptyList();
            this.bitField0_ &= -3;
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396061IkD mo29clone() {
        return (C2396061IkD) super.mo29clone();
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

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396101IkH addLogsBuilder(int i) {
        return (C2396101IkH) getLogsFieldBuilder().addBuilder(i, TombstoneProtos.LogMessage.getDefaultInstance());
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

    public C2396101IkH getLogsBuilder(int i) {
        return (C2396101IkH) getLogsFieldBuilder().getBuilder(i);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396061IkD setName(String str) {
        if (str != null) {
            this.name_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396061IkD setNameBytes(ByteString byteString) {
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

    public C2396061IkD addAllLogs(Iterable<? extends TombstoneProtos.LogMessage> iterable) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureLogsIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.logs_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396061IkD clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // X.InterfaceC2394531Ihk
    public TombstoneProtos.LogMessage getLogs(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.logs_.get(i);
        }
        return (TombstoneProtos.LogMessage) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394531Ihk
    public InterfaceC2394461Ihd getLogsOrBuilder(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.logs_.get(i);
        }
        return (InterfaceC2394461Ihd) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396061IkD removeLogs(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureLogsIsMutable();
            this.logs_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396061IkD setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    public C2396061IkD(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.name_ = "";
        this.logs_ = Collections.emptyList();
        maybeForceBuilderInitialization();
    }

    public C2396061IkD addLogs(TombstoneProtos.LogMessage logMessage) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (logMessage != null) {
                ensureLogsIsMutable();
                this.logs_.add(logMessage);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(logMessage);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396061IkD clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396061IkD mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396061IkD addLogs(C2396101IkH c2396101IkH) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureLogsIsMutable();
            this.logs_.add(c2396101IkH.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396101IkH.build());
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
    public C2396061IkD mergeFrom(Message message) {
        if (message instanceof TombstoneProtos.LogBuffer) {
            mergeFrom((TombstoneProtos.LogBuffer) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C2396061IkD mergeFrom(TombstoneProtos.LogBuffer logBuffer) {
        if (logBuffer == TombstoneProtos.LogBuffer.getDefaultInstance()) {
            return this;
        }
        if (!logBuffer.getName().isEmpty()) {
            this.name_ = logBuffer.name_;
            onChanged();
        }
        if (this.logsBuilder_ == null) {
            if (!logBuffer.logs_.isEmpty()) {
                if (this.logs_.isEmpty()) {
                    this.logs_ = logBuffer.logs_;
                    this.bitField0_ &= -3;
                } else {
                    ensureLogsIsMutable();
                    this.logs_.addAll(logBuffer.logs_);
                }
                onChanged();
            }
        } else if (!logBuffer.logs_.isEmpty()) {
            if (this.logsBuilder_.isEmpty()) {
                this.logsBuilder_.dispose();
                RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> logsFieldBuilder = null;
                this.logsBuilder_ = null;
                this.logs_ = logBuffer.logs_;
                this.bitField0_ &= -3;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    logsFieldBuilder = getLogsFieldBuilder();
                }
                this.logsBuilder_ = logsFieldBuilder;
            } else {
                this.logsBuilder_.addAllMessages(logBuffer.logs_);
            }
        }
        mergeUnknownFields(logBuffer.unknownFields);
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
    public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        setField(fieldDescriptor, obj);
        return this;
    }

    public C2396061IkD addLogs(int i, TombstoneProtos.LogMessage logMessage) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (logMessage != null) {
                ensureLogsIsMutable();
                this.logs_.add(i, logMessage);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, logMessage);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396061IkD addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396061IkD setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    public C2396061IkD setLogs(int i, TombstoneProtos.LogMessage logMessage) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (logMessage != null) {
                ensureLogsIsMutable();
                this.logs_.set(i, logMessage);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, logMessage);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    public C2396061IkD setLogs(int i, C2396101IkH c2396101IkH) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureLogsIsMutable();
            this.logs_.set(i, c2396101IkH.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396101IkH.build());
        return this;
    }

    public C2396061IkD addLogs(int i, C2396101IkH c2396101IkH) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogMessage, C2396101IkH, InterfaceC2394461Ihd> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureLogsIsMutable();
            this.logs_.add(i, c2396101IkH.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396101IkH.build());
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396061IkD mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                TombstoneProtos.LogBuffer partialFrom = TombstoneProtos.LogBuffer.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom17", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                TombstoneProtos.LogBuffer logBuffer = (TombstoneProtos.LogBuffer) e.getUnfinishedMessage();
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
    public C2396061IkD setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
