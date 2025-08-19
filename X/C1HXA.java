package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.protobuf.model.LogPackage;
import com.bytedance.timon.protobuf.model.TimonAction;
import com.bytedance.timon.protobuf.model.TimonLog;
import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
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

/* renamed from: X.1HXA, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HXA extends GeneratedMessageV3.Builder<C1HXA> implements C1HX8 {
    public RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> actionsBuilder_;
    public List<TimonAction> actions_;
    public int bitField0_;
    public RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> logsBuilder_;
    public List<TimonLog> logs_;
    public List<Integer> stackTree_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return C1HX5.LJI;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return C1HX5.LJI;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    @Override // X.C1HX8
    public int getStackTreeCount() {
        return this.stackTree_.size();
    }

    @Override // X.C1HX8
    public List<Integer> getStackTreeList() {
        return Collections.unmodifiableList(this.stackTree_);
    }

    private void maybeForceBuilderInitialization() {
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            getLogsFieldBuilder();
            getActionsFieldBuilder();
        }
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    public C1HXA clearStackTree() {
        this.stackTree_ = Collections.emptyList();
        this.bitField0_ &= -5;
        onChanged();
        return this;
    }

    public List<C1HX2> getActionsBuilderList() {
        return getActionsFieldBuilder().getBuilderList();
    }

    @Override // X.C1HX8
    public int getActionsCount() {
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV3 = this.actionsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.actions_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.C1HX8
    public List<TimonAction> getActionsList() {
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV3 = this.actionsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.actions_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.C1HX8
    public List<? extends InterfaceC19518111Hs> getActionsOrBuilderList() {
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV3 = this.actionsBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.actions_);
    }

    public List<C1HXB> getLogsBuilderList() {
        return getLogsFieldBuilder().getBuilderList();
    }

    @Override // X.C1HX8
    public int getLogsCount() {
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.logs_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.C1HX8
    public List<TimonLog> getLogsList() {
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.logs_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.C1HX8
    public List<? extends InterfaceC19518211Ht> getLogsOrBuilderList() {
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.logs_);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = C1HX5.LJII;
        fieldAccessorTable.ensureFieldAccessorsInitialized(LogPackage.class, C1HXA.class);
        return fieldAccessorTable;
    }

    public C1HXA() {
        this.logs_ = Collections.emptyList();
        this.actions_ = Collections.emptyList();
        this.stackTree_ = Collections.emptyList();
        maybeForceBuilderInitialization();
    }

    private void ensureActionsIsMutable() {
        if ((this.bitField0_ & 2) != 2) {
            this.actions_ = new ArrayList(this.actions_);
            this.bitField0_ |= 2;
        }
    }

    private void ensureLogsIsMutable() {
        if ((this.bitField0_ & 1) != 1) {
            this.logs_ = new ArrayList(this.logs_);
            this.bitField0_ |= 1;
        }
    }

    private void ensureStackTreeIsMutable() {
        if ((this.bitField0_ & 4) != 4) {
            this.stackTree_ = new ArrayList(this.stackTree_);
            this.bitField0_ |= 4;
        }
    }

    public C1HX2 addActionsBuilder() {
        return (C1HX2) getActionsFieldBuilder().addBuilder(TimonAction.getDefaultInstance());
    }

    public C1HXB addLogsBuilder() {
        return (C1HXB) getLogsFieldBuilder().addBuilder(TimonLog.getDefaultInstance());
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public LogPackage build() {
        LogPackage logPackageBuildPartial = buildPartial();
        if (logPackageBuildPartial.isInitialized()) {
            return logPackageBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) logPackageBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    public C1HXA clearActions() {
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV3 = this.actionsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.actions_ = Collections.emptyList();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    public C1HXA clearLogs() {
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.logs_ = Collections.emptyList();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public LogPackage getDefaultInstanceForType() {
        return LogPackage.getDefaultInstance();
    }

    private RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> getActionsFieldBuilder() {
        boolean z;
        if (this.actionsBuilder_ == null) {
            List<TimonAction> list = this.actions_;
            if ((this.bitField0_ & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            this.actionsBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.actions_ = null;
        }
        return this.actionsBuilder_;
    }

    private RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> getLogsFieldBuilder() {
        if (this.logsBuilder_ == null) {
            List<TimonLog> list = this.logs_;
            boolean z = true;
            if ((this.bitField0_ & 1) != 1) {
                z = false;
            }
            this.logsBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.logs_ = null;
        }
        return this.logsBuilder_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public LogPackage buildPartial() {
        LogPackage logPackage = new LogPackage(this);
        int i = this.bitField0_;
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if ((i & 1) == 1) {
                this.logs_ = Collections.unmodifiableList(this.logs_);
                this.bitField0_ &= -2;
            }
            logPackage.logs_ = this.logs_;
        } else {
            logPackage.logs_ = repeatedFieldBuilderV3.build();
        }
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV32 = this.actionsBuilder_;
        if (repeatedFieldBuilderV32 == null) {
            if ((this.bitField0_ & 2) == 2) {
                this.actions_ = Collections.unmodifiableList(this.actions_);
                this.bitField0_ &= -3;
            }
            logPackage.actions_ = this.actions_;
        } else {
            logPackage.actions_ = repeatedFieldBuilderV32.build();
        }
        if ((this.bitField0_ & 4) == 4) {
            this.stackTree_ = Collections.unmodifiableList(this.stackTree_);
            this.bitField0_ &= -5;
        }
        logPackage.stackTree_ = this.stackTree_;
        onBuilt();
        return logPackage;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C1HXA clear() {
        super.clear();
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.logs_ = Collections.emptyList();
            this.bitField0_ &= -2;
        } else {
            repeatedFieldBuilderV3.clear();
        }
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV32 = this.actionsBuilder_;
        if (repeatedFieldBuilderV32 == null) {
            this.actions_ = Collections.emptyList();
            this.bitField0_ &= -3;
        } else {
            repeatedFieldBuilderV32.clear();
        }
        this.stackTree_ = Collections.emptyList();
        this.bitField0_ &= -5;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C1HXA mo29clone() {
        return (C1HXA) super.mo29clone();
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
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    public C1HX2 addActionsBuilder(int i) {
        return (C1HX2) getActionsFieldBuilder().addBuilder(i, TimonAction.getDefaultInstance());
    }

    public C1HXA addAllStackTree(Iterable<? extends Integer> iterable) {
        ensureStackTreeIsMutable();
        AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.stackTree_);
        onChanged();
        return this;
    }

    public C1HXB addLogsBuilder(int i) {
        return (C1HXB) getLogsFieldBuilder().addBuilder(i, TimonLog.getDefaultInstance());
    }

    public C1HXA addStackTree(int i) {
        ensureStackTreeIsMutable();
        this.stackTree_.add(Integer.valueOf(i));
        onChanged();
        return this;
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

    public C1HX2 getActionsBuilder(int i) {
        return (C1HX2) getActionsFieldBuilder().getBuilder(i);
    }

    public C1HXB getLogsBuilder(int i) {
        return (C1HXB) getLogsFieldBuilder().getBuilder(i);
    }

    @Override // X.C1HX8
    public int getStackTree(int i) {
        return this.stackTree_.get(i).intValue();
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

    public C1HXA addActions(C1HX2 c1hx2) {
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV3 = this.actionsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureActionsIsMutable();
            this.actions_.add(c1hx2.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c1hx2.build());
        return this;
    }

    public C1HXA addAllActions(Iterable<? extends TimonAction> iterable) {
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV3 = this.actionsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureActionsIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.actions_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C1HXA addAllLogs(Iterable<? extends TimonLog> iterable) {
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureLogsIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.logs_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C1HXA addLogs(C1HXB c1hxb) {
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureLogsIsMutable();
            this.logs_.add(c1hxb.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c1hxb.build());
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C1HXA clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // X.C1HX8
    public TimonAction getActions(int i) {
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV3 = this.actionsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.actions_.get(i);
        }
        return (TimonAction) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.C1HX8
    public InterfaceC19518111Hs getActionsOrBuilder(int i) {
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV3 = this.actionsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.actions_.get(i);
        }
        return (InterfaceC19518111Hs) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // X.C1HX8
    public TimonLog getLogs(int i) {
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.logs_.get(i);
        }
        return (TimonLog) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.C1HX8
    public InterfaceC19518211Ht getLogsOrBuilder(int i) {
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.logs_.get(i);
        }
        return (InterfaceC19518211Ht) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C1HXA removeActions(int i) {
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV3 = this.actionsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureActionsIsMutable();
            this.actions_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C1HXA removeLogs(int i) {
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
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
    public final C1HXA setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    public C1HXA(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.logs_ = Collections.emptyList();
        this.actions_ = Collections.emptyList();
        this.stackTree_ = Collections.emptyList();
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C1HXA clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C1HXA mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.mergeUnknownFields(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(Message message) {
        mergeFrom(message);
        return this;
    }

    public C1HXA addActions(TimonAction timonAction) {
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV3 = this.actionsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (timonAction != null) {
                ensureActionsIsMutable();
                this.actions_.add(timonAction);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(timonAction);
        return this;
    }

    public C1HXA addLogs(TimonLog timonLog) {
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (timonLog != null) {
                ensureLogsIsMutable();
                this.logs_.add(timonLog);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(timonLog);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(Message message) {
        mergeFrom(message);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C1HXA mergeFrom(Message message) {
        if (message instanceof LogPackage) {
            mergeFrom((LogPackage) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C1HXA mergeFrom(LogPackage logPackage) {
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> logsFieldBuilder;
        if (logPackage == LogPackage.getDefaultInstance()) {
            return this;
        }
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> actionsFieldBuilder = null;
        if (this.logsBuilder_ == null) {
            if (!logPackage.logs_.isEmpty()) {
                if (this.logs_.isEmpty()) {
                    this.logs_ = logPackage.logs_;
                    this.bitField0_ &= -2;
                } else {
                    ensureLogsIsMutable();
                    this.logs_.addAll(logPackage.logs_);
                }
                onChanged();
            }
        } else if (!logPackage.logs_.isEmpty()) {
            if (this.logsBuilder_.isEmpty()) {
                this.logsBuilder_.dispose();
                this.logsBuilder_ = null;
                this.logs_ = logPackage.logs_;
                this.bitField0_ &= -2;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    logsFieldBuilder = getLogsFieldBuilder();
                } else {
                    logsFieldBuilder = null;
                }
                this.logsBuilder_ = logsFieldBuilder;
            } else {
                this.logsBuilder_.addAllMessages(logPackage.logs_);
            }
        }
        if (this.actionsBuilder_ == null) {
            if (!logPackage.actions_.isEmpty()) {
                if (this.actions_.isEmpty()) {
                    this.actions_ = logPackage.actions_;
                    this.bitField0_ &= -3;
                } else {
                    ensureActionsIsMutable();
                    this.actions_.addAll(logPackage.actions_);
                }
                onChanged();
            }
        } else if (!logPackage.actions_.isEmpty()) {
            if (this.actionsBuilder_.isEmpty()) {
                this.actionsBuilder_.dispose();
                this.actionsBuilder_ = null;
                this.actions_ = logPackage.actions_;
                this.bitField0_ &= -3;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    actionsFieldBuilder = getActionsFieldBuilder();
                }
                this.actionsBuilder_ = actionsFieldBuilder;
            } else {
                this.actionsBuilder_.addAllMessages(logPackage.actions_);
            }
        }
        if (!logPackage.stackTree_.isEmpty()) {
            if (this.stackTree_.isEmpty()) {
                this.stackTree_ = logPackage.stackTree_;
                this.bitField0_ &= -5;
            } else {
                ensureStackTreeIsMutable();
                this.stackTree_.addAll(logPackage.stackTree_);
            }
            onChanged();
        }
        mergeUnknownFields(logPackage.unknownFields);
        onChanged();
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

    public C1HXA setStackTree(int i, int i2) {
        ensureStackTreeIsMutable();
        this.stackTree_.set(i, Integer.valueOf(i2));
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C1HXA addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    public C1HXA setActions(int i, C1HX2 c1hx2) {
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV3 = this.actionsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureActionsIsMutable();
            this.actions_.set(i, c1hx2.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c1hx2.build());
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C1HXA setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    public C1HXA setLogs(int i, C1HXB c1hxb) {
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureLogsIsMutable();
            this.logs_.set(i, c1hxb.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c1hxb.build());
        return this;
    }

    public C1HXA addActions(int i, C1HX2 c1hx2) {
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV3 = this.actionsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureActionsIsMutable();
            this.actions_.add(i, c1hx2.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c1hx2.build());
        return this;
    }

    public C1HXA addLogs(int i, C1HXB c1hxb) {
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureLogsIsMutable();
            this.logs_.add(i, c1hxb.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c1hxb.build());
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    public C1HXA setActions(int i, TimonAction timonAction) {
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV3 = this.actionsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (timonAction != null) {
                ensureActionsIsMutable();
                this.actions_.set(i, timonAction);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, timonAction);
        return this;
    }

    public C1HXA setLogs(int i, TimonLog timonLog) {
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (timonLog != null) {
                ensureLogsIsMutable();
                this.logs_.set(i, timonLog);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, timonLog);
        return this;
    }

    public C1HXA addActions(int i, TimonAction timonAction) {
        RepeatedFieldBuilderV3<TimonAction, C1HX2, InterfaceC19518111Hs> repeatedFieldBuilderV3 = this.actionsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (timonAction != null) {
                ensureActionsIsMutable();
                this.actions_.add(i, timonAction);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, timonAction);
        return this;
    }

    public C1HXA addLogs(int i, TimonLog timonLog) {
        RepeatedFieldBuilderV3<TimonLog, C1HXB, InterfaceC19518211Ht> repeatedFieldBuilderV3 = this.logsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (timonLog != null) {
                ensureLogsIsMutable();
                this.logs_.add(i, timonLog);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, timonLog);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C1HXA mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                LogPackage partialFrom = LogPackage.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.tim.protobuf.mo.LogPackage$Builder", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                LogPackage logPackage = (LogPackage) e.getUnfinishedMessage();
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
    public C1HXA setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
