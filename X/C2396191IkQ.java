package X;

import com.bytedance.android.livesdk.crash.TombstoneProtos;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.LazyStringList;
import com.google.protobuf.MapField;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UnknownFieldSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: X.1IkQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396191IkQ extends GeneratedMessageV3.Builder<C2396191IkQ> implements InterfaceC2394801IiB {
    public Object abortMessage_;
    public int arch_;
    public int bitField0_;
    public Object buildFingerprint_;
    public RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> causesBuilder_;
    public List<TombstoneProtos.Cause> causes_;
    public LazyStringList commandLine_;
    public RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> crashDetailsBuilder_;
    public List<TombstoneProtos.CrashDetail> crashDetails_;
    public int guestArch_;
    public MapField<Integer, TombstoneProtos.Thread> guestThreads_;
    public boolean hasBeen16KbMode_;
    public RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> logBuffersBuilder_;
    public List<TombstoneProtos.LogBuffer> logBuffers_;
    public RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> memoryMappingsBuilder_;
    public List<TombstoneProtos.MemoryMapping> memoryMappings_;
    public RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> openFdsBuilder_;
    public List<TombstoneProtos.FD> openFds_;
    public int pageSize_;
    public int pid_;
    public int processUptime_;
    public Object revision_;
    public Object selinuxLabel_;
    public SingleFieldBuilderV3<TombstoneProtos.Signal, C2396201IkR, InterfaceC2394521Ihj> signalInfoBuilder_;
    public TombstoneProtos.Signal signalInfo_;
    public MapField<Integer, TombstoneProtos.Thread> threads_;
    public int tid_;
    public Object timestamp_;
    public int uid_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return TombstoneProtos.LIZJ;
    }

    @Override // X.InterfaceC2394801IiB
    public int getArchValue() {
        return this.arch_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return TombstoneProtos.LIZJ;
    }

    @Override // X.InterfaceC2394801IiB
    public int getGuestArchValue() {
        return this.guestArch_;
    }

    @Override // X.InterfaceC2394801IiB
    public boolean getHasBeen16KbMode() {
        return this.hasBeen16KbMode_;
    }

    @Override // X.InterfaceC2394801IiB
    public int getPageSize() {
        return this.pageSize_;
    }

    @Override // X.InterfaceC2394801IiB
    public int getPid() {
        return this.pid_;
    }

    @Override // X.InterfaceC2394801IiB
    public int getProcessUptime() {
        return this.processUptime_;
    }

    @Override // X.InterfaceC2394801IiB
    public int getTid() {
        return this.tid_;
    }

    @Override // X.InterfaceC2394801IiB
    public int getUid() {
        return this.uid_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    public C2396191IkQ clearArch() {
        this.arch_ = 0;
        onChanged();
        return this;
    }

    public C2396191IkQ clearGuestArch() {
        this.guestArch_ = 0;
        onChanged();
        return this;
    }

    public C2396191IkQ clearHasBeen16KbMode() {
        this.hasBeen16KbMode_ = false;
        onChanged();
        return this;
    }

    public C2396191IkQ clearPageSize() {
        this.pageSize_ = 0;
        onChanged();
        return this;
    }

    public C2396191IkQ clearPid() {
        this.pid_ = 0;
        onChanged();
        return this;
    }

    public C2396191IkQ clearProcessUptime() {
        this.processUptime_ = 0;
        onChanged();
        return this;
    }

    public C2396191IkQ clearTid() {
        this.tid_ = 0;
        onChanged();
        return this;
    }

    public C2396191IkQ clearUid() {
        this.uid_ = 0;
        onChanged();
        return this;
    }

    @Override // X.InterfaceC2394801IiB
    public int getCommandLineCount() {
        return this.commandLine_.size();
    }

    @Override // X.InterfaceC2394801IiB
    public Map<Integer, TombstoneProtos.Thread> getGuestThreads() {
        return getGuestThreadsMap();
    }

    @Override // X.InterfaceC2394801IiB
    public Map<Integer, TombstoneProtos.Thread> getThreads() {
        return getThreadsMap();
    }

    private MapField<Integer, TombstoneProtos.Thread> internalGetGuestThreads() {
        MapField<Integer, TombstoneProtos.Thread> mapField = this.guestThreads_;
        if (mapField == null) {
            return MapField.emptyMapField(C2394861IiH.LIZ);
        }
        return mapField;
    }

    private MapField<Integer, TombstoneProtos.Thread> internalGetThreads() {
        MapField<Integer, TombstoneProtos.Thread> mapField = this.threads_;
        if (mapField == null) {
            return MapField.emptyMapField(C2394871IiI.LIZ);
        }
        return mapField;
    }

    public C2396111IkI addCrashDetailsBuilder() {
        return (C2396111IkI) getCrashDetailsFieldBuilder().addBuilder(TombstoneProtos.CrashDetail.getDefaultInstance());
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    public C2396191IkQ clearAbortMessage() {
        this.abortMessage_ = TombstoneProtos.Tombstone.getDefaultInstance().getAbortMessage();
        onChanged();
        return this;
    }

    public C2396191IkQ clearBuildFingerprint() {
        this.buildFingerprint_ = TombstoneProtos.Tombstone.getDefaultInstance().getBuildFingerprint();
        onChanged();
        return this;
    }

    public C2396191IkQ clearCommandLine() {
        this.commandLine_ = LazyStringArrayList.EMPTY;
        this.bitField0_ &= -513;
        onChanged();
        return this;
    }

    public C2396191IkQ clearGuestThreads() {
        internalGetMutableGuestThreads().getMutableMap().clear();
        return this;
    }

    public C2396191IkQ clearRevision() {
        this.revision_ = TombstoneProtos.Tombstone.getDefaultInstance().getRevision();
        onChanged();
        return this;
    }

    public C2396191IkQ clearSelinuxLabel() {
        this.selinuxLabel_ = TombstoneProtos.Tombstone.getDefaultInstance().getSelinuxLabel();
        onChanged();
        return this;
    }

    public C2396191IkQ clearSignalInfo() {
        if (this.signalInfoBuilder_ == null) {
            this.signalInfo_ = null;
            onChanged();
            return this;
        }
        this.signalInfo_ = null;
        this.signalInfoBuilder_ = null;
        return this;
    }

    public C2396191IkQ clearThreads() {
        internalGetMutableThreads().getMutableMap().clear();
        return this;
    }

    public C2396191IkQ clearTimestamp() {
        this.timestamp_ = TombstoneProtos.Tombstone.getDefaultInstance().getTimestamp();
        onChanged();
        return this;
    }

    @Override // X.InterfaceC2394801IiB
    public TombstoneProtos.Architecture getArch() {
        TombstoneProtos.Architecture architectureValueOf = TombstoneProtos.Architecture.valueOf(this.arch_);
        if (architectureValueOf == null) {
            return TombstoneProtos.Architecture.UNRECOGNIZED;
        }
        return architectureValueOf;
    }

    public List<C2396071IkE> getCausesBuilderList() {
        return getCausesFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394801IiB
    public int getCausesCount() {
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV3 = this.causesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.causes_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394801IiB
    public List<TombstoneProtos.Cause> getCausesList() {
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV3 = this.causesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.causes_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394801IiB
    public List<? extends InterfaceC2394451Ihc> getCausesOrBuilderList() {
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV3 = this.causesBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.causes_);
    }

    @Override // X.InterfaceC2394801IiB
    public ProtocolStringList getCommandLineList() {
        return this.commandLine_.getUnmodifiableView();
    }

    public List<C2396111IkI> getCrashDetailsBuilderList() {
        return getCrashDetailsFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394801IiB
    public int getCrashDetailsCount() {
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.crashDetails_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394801IiB
    public List<TombstoneProtos.CrashDetail> getCrashDetailsList() {
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.crashDetails_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394801IiB
    public List<? extends InterfaceC2394501Ihh> getCrashDetailsOrBuilderList() {
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.crashDetails_);
    }

    @Override // X.InterfaceC2394801IiB
    public TombstoneProtos.Architecture getGuestArch() {
        TombstoneProtos.Architecture architectureValueOf = TombstoneProtos.Architecture.valueOf(this.guestArch_);
        if (architectureValueOf == null) {
            return TombstoneProtos.Architecture.UNRECOGNIZED;
        }
        return architectureValueOf;
    }

    @Override // X.InterfaceC2394801IiB
    public int getGuestThreadsCount() {
        return internalGetGuestThreads().getMap().size();
    }

    @Override // X.InterfaceC2394801IiB
    public Map<Integer, TombstoneProtos.Thread> getGuestThreadsMap() {
        return internalGetGuestThreads().getMap();
    }

    public List<C2396061IkD> getLogBuffersBuilderList() {
        return getLogBuffersFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394801IiB
    public int getLogBuffersCount() {
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV3 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.logBuffers_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394801IiB
    public List<TombstoneProtos.LogBuffer> getLogBuffersList() {
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV3 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.logBuffers_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394801IiB
    public List<? extends InterfaceC2394531Ihk> getLogBuffersOrBuilderList() {
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV3 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.logBuffers_);
    }

    public List<C2396211IkS> getMemoryMappingsBuilderList() {
        return getMemoryMappingsFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394801IiB
    public int getMemoryMappingsCount() {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV3 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.memoryMappings_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394801IiB
    public List<TombstoneProtos.MemoryMapping> getMemoryMappingsList() {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV3 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.memoryMappings_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394801IiB
    public List<? extends InterfaceC2394781Ii9> getMemoryMappingsOrBuilderList() {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV3 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.memoryMappings_);
    }

    public Map<Integer, TombstoneProtos.Thread> getMutableGuestThreads() {
        return internalGetMutableGuestThreads().getMutableMap();
    }

    public Map<Integer, TombstoneProtos.Thread> getMutableThreads() {
        return internalGetMutableThreads().getMutableMap();
    }

    public List<C2396181IkP> getOpenFdsBuilderList() {
        return getOpenFdsFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394801IiB
    public int getOpenFdsCount() {
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV3 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.openFds_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394801IiB
    public List<TombstoneProtos.FD> getOpenFdsList() {
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV3 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.openFds_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394801IiB
    public List<? extends InterfaceC2394511Ihi> getOpenFdsOrBuilderList() {
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV3 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.openFds_);
    }

    public C2396201IkR getSignalInfoBuilder() {
        onChanged();
        return (C2396201IkR) getSignalInfoFieldBuilder().getBuilder();
    }

    @Override // X.InterfaceC2394801IiB
    public int getThreadsCount() {
        return internalGetThreads().getMap().size();
    }

    @Override // X.InterfaceC2394801IiB
    public Map<Integer, TombstoneProtos.Thread> getThreadsMap() {
        return internalGetThreads().getMap();
    }

    @Override // X.InterfaceC2394801IiB
    public boolean hasSignalInfo() {
        if (this.signalInfoBuilder_ == null && this.signalInfo_ == null) {
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LIZLLL;
        fieldAccessorTable.ensureFieldAccessorsInitialized(TombstoneProtos.Tombstone.class, C2396191IkQ.class);
        return fieldAccessorTable;
    }

    private void ensureCausesIsMutable() {
        if ((this.bitField0_ & 16384) != 16384) {
            this.causes_ = new ArrayList(this.causes_);
            this.bitField0_ |= 16384;
        }
    }

    private void ensureCommandLineIsMutable() {
        if ((this.bitField0_ & 512) != 512) {
            this.commandLine_ = new LazyStringArrayList(this.commandLine_);
            this.bitField0_ |= 512;
        }
    }

    private void ensureCrashDetailsIsMutable() {
        if ((this.bitField0_ & 8192) != 8192) {
            this.crashDetails_ = new ArrayList(this.crashDetails_);
            this.bitField0_ |= 8192;
        }
    }

    private void ensureLogBuffersIsMutable() {
        if ((this.bitField0_ & 262144) != 262144) {
            this.logBuffers_ = new ArrayList(this.logBuffers_);
            this.bitField0_ |= 262144;
        }
    }

    private void ensureMemoryMappingsIsMutable() {
        if ((this.bitField0_ & 131072) != 131072) {
            this.memoryMappings_ = new ArrayList(this.memoryMappings_);
            this.bitField0_ |= 131072;
        }
    }

    private void ensureOpenFdsIsMutable() {
        if ((this.bitField0_ & 524288) != 524288) {
            this.openFds_ = new ArrayList(this.openFds_);
            this.bitField0_ |= 524288;
        }
    }

    private SingleFieldBuilderV3<TombstoneProtos.Signal, C2396201IkR, InterfaceC2394521Ihj> getSignalInfoFieldBuilder() {
        if (this.signalInfoBuilder_ == null) {
            this.signalInfoBuilder_ = new SingleFieldBuilderV3<>(getSignalInfo(), getParentForChildren(), isClean());
            this.signalInfo_ = null;
        }
        return this.signalInfoBuilder_;
    }

    private void maybeForceBuilderInitialization() {
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            getCrashDetailsFieldBuilder();
            getCausesFieldBuilder();
            getMemoryMappingsFieldBuilder();
            getLogBuffersFieldBuilder();
            getOpenFdsFieldBuilder();
        }
    }

    public C2396071IkE addCausesBuilder() {
        return (C2396071IkE) getCausesFieldBuilder().addBuilder(TombstoneProtos.Cause.getDefaultInstance());
    }

    public C2396061IkD addLogBuffersBuilder() {
        return (C2396061IkD) getLogBuffersFieldBuilder().addBuilder(TombstoneProtos.LogBuffer.getDefaultInstance());
    }

    public C2396211IkS addMemoryMappingsBuilder() {
        return (C2396211IkS) getMemoryMappingsFieldBuilder().addBuilder(TombstoneProtos.MemoryMapping.getDefaultInstance());
    }

    public C2396181IkP addOpenFdsBuilder() {
        return (C2396181IkP) getOpenFdsFieldBuilder().addBuilder(TombstoneProtos.FD.getDefaultInstance());
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.Tombstone build() {
        TombstoneProtos.Tombstone tombstoneBuildPartial = buildPartial();
        if (tombstoneBuildPartial.isInitialized()) {
            return tombstoneBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) tombstoneBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    public C2396191IkQ clearCauses() {
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV3 = this.causesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.causes_ = Collections.emptyList();
            this.bitField0_ &= -16385;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    public C2396191IkQ clearCrashDetails() {
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.crashDetails_ = Collections.emptyList();
            this.bitField0_ &= -8193;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    public C2396191IkQ clearLogBuffers() {
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV3 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.logBuffers_ = Collections.emptyList();
            this.bitField0_ &= -262145;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    public C2396191IkQ clearMemoryMappings() {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV3 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.memoryMappings_ = Collections.emptyList();
            this.bitField0_ &= -131073;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    public C2396191IkQ clearOpenFds() {
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV3 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.openFds_ = Collections.emptyList();
            this.bitField0_ &= -524289;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    @Override // X.InterfaceC2394801IiB
    public String getAbortMessage() {
        Object obj = this.abortMessage_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.abortMessage_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394801IiB
    public ByteString getAbortMessageBytes() {
        Object obj = this.abortMessage_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.abortMessage_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // X.InterfaceC2394801IiB
    public String getBuildFingerprint() {
        Object obj = this.buildFingerprint_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.buildFingerprint_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394801IiB
    public ByteString getBuildFingerprintBytes() {
        Object obj = this.buildFingerprint_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.buildFingerprint_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public TombstoneProtos.Tombstone getDefaultInstanceForType() {
        return TombstoneProtos.Tombstone.getDefaultInstance();
    }

    @Override // X.InterfaceC2394801IiB
    public String getRevision() {
        Object obj = this.revision_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.revision_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394801IiB
    public ByteString getRevisionBytes() {
        Object obj = this.revision_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.revision_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // X.InterfaceC2394801IiB
    public String getSelinuxLabel() {
        Object obj = this.selinuxLabel_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.selinuxLabel_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394801IiB
    public ByteString getSelinuxLabelBytes() {
        Object obj = this.selinuxLabel_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.selinuxLabel_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // X.InterfaceC2394801IiB
    public TombstoneProtos.Signal getSignalInfo() {
        SingleFieldBuilderV3<TombstoneProtos.Signal, C2396201IkR, InterfaceC2394521Ihj> singleFieldBuilderV3 = this.signalInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            TombstoneProtos.Signal signal = this.signalInfo_;
            if (signal == null) {
                return TombstoneProtos.Signal.getDefaultInstance();
            }
            return signal;
        }
        return (TombstoneProtos.Signal) singleFieldBuilderV3.getMessage();
    }

    @Override // X.InterfaceC2394801IiB
    public InterfaceC2394521Ihj getSignalInfoOrBuilder() {
        SingleFieldBuilderV3<TombstoneProtos.Signal, C2396201IkR, InterfaceC2394521Ihj> singleFieldBuilderV3 = this.signalInfoBuilder_;
        if (singleFieldBuilderV3 != null) {
            return (InterfaceC2394521Ihj) singleFieldBuilderV3.getMessageOrBuilder();
        }
        TombstoneProtos.Signal signal = this.signalInfo_;
        if (signal == null) {
            return TombstoneProtos.Signal.getDefaultInstance();
        }
        return signal;
    }

    @Override // X.InterfaceC2394801IiB
    public String getTimestamp() {
        Object obj = this.timestamp_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.timestamp_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394801IiB
    public ByteString getTimestampBytes() {
        Object obj = this.timestamp_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.timestamp_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    public C2396191IkQ() {
        this.buildFingerprint_ = "";
        this.revision_ = "";
        this.timestamp_ = "";
        this.selinuxLabel_ = "";
        this.commandLine_ = LazyStringArrayList.EMPTY;
        this.abortMessage_ = "";
        this.crashDetails_ = Collections.emptyList();
        this.causes_ = Collections.emptyList();
        this.memoryMappings_ = Collections.emptyList();
        this.logBuffers_ = Collections.emptyList();
        this.openFds_ = Collections.emptyList();
        maybeForceBuilderInitialization();
    }

    private RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> getCausesFieldBuilder() {
        boolean z;
        if (this.causesBuilder_ == null) {
            List<TombstoneProtos.Cause> list = this.causes_;
            if ((this.bitField0_ & 16384) == 16384) {
                z = true;
            } else {
                z = false;
            }
            this.causesBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.causes_ = null;
        }
        return this.causesBuilder_;
    }

    private RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> getCrashDetailsFieldBuilder() {
        boolean z;
        if (this.crashDetailsBuilder_ == null) {
            List<TombstoneProtos.CrashDetail> list = this.crashDetails_;
            if ((this.bitField0_ & 8192) == 8192) {
                z = true;
            } else {
                z = false;
            }
            this.crashDetailsBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.crashDetails_ = null;
        }
        return this.crashDetailsBuilder_;
    }

    private RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> getLogBuffersFieldBuilder() {
        boolean z;
        if (this.logBuffersBuilder_ == null) {
            List<TombstoneProtos.LogBuffer> list = this.logBuffers_;
            if ((this.bitField0_ & 262144) == 262144) {
                z = true;
            } else {
                z = false;
            }
            this.logBuffersBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.logBuffers_ = null;
        }
        return this.logBuffersBuilder_;
    }

    private RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> getMemoryMappingsFieldBuilder() {
        boolean z;
        if (this.memoryMappingsBuilder_ == null) {
            List<TombstoneProtos.MemoryMapping> list = this.memoryMappings_;
            if ((this.bitField0_ & 131072) == 131072) {
                z = true;
            } else {
                z = false;
            }
            this.memoryMappingsBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.memoryMappings_ = null;
        }
        return this.memoryMappingsBuilder_;
    }

    private RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> getOpenFdsFieldBuilder() {
        boolean z;
        if (this.openFdsBuilder_ == null) {
            List<TombstoneProtos.FD> list = this.openFds_;
            if ((this.bitField0_ & 524288) == 524288) {
                z = true;
            } else {
                z = false;
            }
            this.openFdsBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.openFds_ = null;
        }
        return this.openFdsBuilder_;
    }

    private MapField<Integer, TombstoneProtos.Thread> internalGetMutableGuestThreads() {
        onChanged();
        if (this.guestThreads_ == null) {
            this.guestThreads_ = MapField.newMapField(C2394861IiH.LIZ);
        }
        if (!this.guestThreads_.isMutable()) {
            this.guestThreads_ = this.guestThreads_.copy();
        }
        return this.guestThreads_;
    }

    private MapField<Integer, TombstoneProtos.Thread> internalGetMutableThreads() {
        onChanged();
        if (this.threads_ == null) {
            this.threads_ = MapField.newMapField(C2394871IiI.LIZ);
        }
        if (!this.threads_.isMutable()) {
            this.threads_ = this.threads_.copy();
        }
        return this.threads_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396191IkQ clear() {
        super.clear();
        this.arch_ = 0;
        this.guestArch_ = 0;
        this.buildFingerprint_ = "";
        this.revision_ = "";
        this.timestamp_ = "";
        this.pid_ = 0;
        this.tid_ = 0;
        this.uid_ = 0;
        this.selinuxLabel_ = "";
        this.commandLine_ = LazyStringArrayList.EMPTY;
        this.bitField0_ &= -513;
        this.processUptime_ = 0;
        if (this.signalInfoBuilder_ == null) {
            this.signalInfo_ = null;
        } else {
            this.signalInfo_ = null;
            this.signalInfoBuilder_ = null;
        }
        this.abortMessage_ = "";
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.crashDetails_ = Collections.emptyList();
            this.bitField0_ &= -8193;
        } else {
            repeatedFieldBuilderV3.clear();
        }
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV32 = this.causesBuilder_;
        if (repeatedFieldBuilderV32 == null) {
            this.causes_ = Collections.emptyList();
            this.bitField0_ &= -16385;
        } else {
            repeatedFieldBuilderV32.clear();
        }
        internalGetMutableThreads().clear();
        internalGetMutableGuestThreads().clear();
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV33 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV33 == null) {
            this.memoryMappings_ = Collections.emptyList();
            this.bitField0_ &= -131073;
        } else {
            repeatedFieldBuilderV33.clear();
        }
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV34 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV34 == null) {
            this.logBuffers_ = Collections.emptyList();
            this.bitField0_ &= -262145;
        } else {
            repeatedFieldBuilderV34.clear();
        }
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV35 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV35 == null) {
            this.openFds_ = Collections.emptyList();
            this.bitField0_ &= -524289;
        } else {
            repeatedFieldBuilderV35.clear();
        }
        this.pageSize_ = 0;
        this.hasBeen16KbMode_ = false;
        return this;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.Tombstone buildPartial() {
        TombstoneProtos.Tombstone tombstone = new TombstoneProtos.Tombstone(this);
        tombstone.arch_ = this.arch_;
        tombstone.guestArch_ = this.guestArch_;
        tombstone.buildFingerprint_ = this.buildFingerprint_;
        tombstone.revision_ = this.revision_;
        tombstone.timestamp_ = this.timestamp_;
        tombstone.pid_ = this.pid_;
        tombstone.tid_ = this.tid_;
        tombstone.uid_ = this.uid_;
        tombstone.selinuxLabel_ = this.selinuxLabel_;
        if ((this.bitField0_ & 512) == 512) {
            this.commandLine_ = this.commandLine_.getUnmodifiableView();
            this.bitField0_ &= -513;
        }
        tombstone.commandLine_ = this.commandLine_;
        tombstone.processUptime_ = this.processUptime_;
        SingleFieldBuilderV3<TombstoneProtos.Signal, C2396201IkR, InterfaceC2394521Ihj> singleFieldBuilderV3 = this.signalInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            tombstone.signalInfo_ = this.signalInfo_;
        } else {
            tombstone.signalInfo_ = (TombstoneProtos.Signal) singleFieldBuilderV3.build();
        }
        tombstone.abortMessage_ = this.abortMessage_;
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if ((this.bitField0_ & 8192) == 8192) {
                this.crashDetails_ = Collections.unmodifiableList(this.crashDetails_);
                this.bitField0_ &= -8193;
            }
            tombstone.crashDetails_ = this.crashDetails_;
        } else {
            tombstone.crashDetails_ = repeatedFieldBuilderV3.build();
        }
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV32 = this.causesBuilder_;
        if (repeatedFieldBuilderV32 == null) {
            if ((this.bitField0_ & 16384) == 16384) {
                this.causes_ = Collections.unmodifiableList(this.causes_);
                this.bitField0_ &= -16385;
            }
            tombstone.causes_ = this.causes_;
        } else {
            tombstone.causes_ = repeatedFieldBuilderV32.build();
        }
        MapField<Integer, TombstoneProtos.Thread> mapFieldInternalGetThreads = internalGetThreads();
        tombstone.threads_ = mapFieldInternalGetThreads;
        mapFieldInternalGetThreads.makeImmutable();
        MapField<Integer, TombstoneProtos.Thread> mapFieldInternalGetGuestThreads = internalGetGuestThreads();
        tombstone.guestThreads_ = mapFieldInternalGetGuestThreads;
        mapFieldInternalGetGuestThreads.makeImmutable();
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV33 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV33 == null) {
            if ((this.bitField0_ & 131072) == 131072) {
                this.memoryMappings_ = Collections.unmodifiableList(this.memoryMappings_);
                this.bitField0_ &= -131073;
            }
            tombstone.memoryMappings_ = this.memoryMappings_;
        } else {
            tombstone.memoryMappings_ = repeatedFieldBuilderV33.build();
        }
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV34 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV34 == null) {
            if ((this.bitField0_ & 262144) == 262144) {
                this.logBuffers_ = Collections.unmodifiableList(this.logBuffers_);
                this.bitField0_ &= -262145;
            }
            tombstone.logBuffers_ = this.logBuffers_;
        } else {
            tombstone.logBuffers_ = repeatedFieldBuilderV34.build();
        }
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV35 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV35 == null) {
            if ((this.bitField0_ & 524288) == 524288) {
                this.openFds_ = Collections.unmodifiableList(this.openFds_);
                this.bitField0_ &= -524289;
            }
            tombstone.openFds_ = this.openFds_;
        } else {
            tombstone.openFds_ = repeatedFieldBuilderV35.build();
        }
        tombstone.pageSize_ = this.pageSize_;
        tombstone.hasBeen16KbMode_ = this.hasBeen16KbMode_;
        tombstone.bitField0_ = 0;
        onBuilt();
        return tombstone;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396191IkQ mo29clone() {
        return (C2396191IkQ) super.mo29clone();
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

    @Override // X.InterfaceC2394801IiB
    public ByteString getCommandLineBytes(int i) {
        return this.commandLine_.getByteString(i);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396191IkQ setArchValue(int i) {
        this.arch_ = i;
        onChanged();
        return this;
    }

    public C2396191IkQ setGuestArchValue(int i) {
        this.guestArch_ = i;
        onChanged();
        return this;
    }

    public C2396191IkQ setHasBeen16KbMode(boolean z) {
        this.hasBeen16KbMode_ = z;
        onChanged();
        return this;
    }

    public C2396191IkQ setPageSize(int i) {
        this.pageSize_ = i;
        onChanged();
        return this;
    }

    public C2396191IkQ setPid(int i) {
        this.pid_ = i;
        onChanged();
        return this;
    }

    public C2396191IkQ setProcessUptime(int i) {
        this.processUptime_ = i;
        onChanged();
        return this;
    }

    public C2396191IkQ setTid(int i) {
        this.tid_ = i;
        onChanged();
        return this;
    }

    public C2396191IkQ setUid(int i) {
        this.uid_ = i;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396191IkQ addAllCommandLine(Iterable<String> iterable) {
        ensureCommandLineIsMutable();
        AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.commandLine_);
        onChanged();
        return this;
    }

    public C2396071IkE addCausesBuilder(int i) {
        return (C2396071IkE) getCausesFieldBuilder().addBuilder(i, TombstoneProtos.Cause.getDefaultInstance());
    }

    public C2396191IkQ addCommandLine(String str) {
        if (str != null) {
            ensureCommandLineIsMutable();
            this.commandLine_.add((LazyStringList) str);
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396061IkD addLogBuffersBuilder(int i) {
        return (C2396061IkD) getLogBuffersFieldBuilder().addBuilder(i, TombstoneProtos.LogBuffer.getDefaultInstance());
    }

    public C2396211IkS addMemoryMappingsBuilder(int i) {
        return (C2396211IkS) getMemoryMappingsFieldBuilder().addBuilder(i, TombstoneProtos.MemoryMapping.getDefaultInstance());
    }

    public C2396181IkP addOpenFdsBuilder(int i) {
        return (C2396181IkP) getOpenFdsFieldBuilder().addBuilder(i, TombstoneProtos.FD.getDefaultInstance());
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

    public C2396071IkE getCausesBuilder(int i) {
        return (C2396071IkE) getCausesFieldBuilder().getBuilder(i);
    }

    @Override // X.InterfaceC2394801IiB
    public String getCommandLine(int i) {
        return this.commandLine_.get(i);
    }

    public C2396111IkI getCrashDetailsBuilder(int i) {
        return (C2396111IkI) getCrashDetailsFieldBuilder().getBuilder(i);
    }

    public C2396061IkD getLogBuffersBuilder(int i) {
        return (C2396061IkD) getLogBuffersFieldBuilder().getBuilder(i);
    }

    public C2396211IkS getMemoryMappingsBuilder(int i) {
        return (C2396211IkS) getMemoryMappingsFieldBuilder().getBuilder(i);
    }

    public C2396181IkP getOpenFdsBuilder(int i) {
        return (C2396181IkP) getOpenFdsFieldBuilder().getBuilder(i);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396191IkQ putAllGuestThreads(Map<Integer, TombstoneProtos.Thread> map) {
        internalGetMutableGuestThreads().getMutableMap().putAll(map);
        return this;
    }

    public C2396191IkQ putAllThreads(Map<Integer, TombstoneProtos.Thread> map) {
        internalGetMutableThreads().getMutableMap().putAll(map);
        return this;
    }

    public C2396191IkQ removeGuestThreads(int i) {
        internalGetMutableGuestThreads().getMutableMap().remove(Integer.valueOf(i));
        return this;
    }

    public C2396191IkQ removeThreads(int i) {
        internalGetMutableThreads().getMutableMap().remove(Integer.valueOf(i));
        return this;
    }

    public C2396191IkQ setAbortMessage(String str) {
        if (str != null) {
            this.abortMessage_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396191IkQ setAbortMessageBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.abortMessage_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396191IkQ setArch(TombstoneProtos.Architecture architecture) {
        if (architecture != null) {
            this.arch_ = architecture.getNumber();
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396191IkQ setBuildFingerprint(String str) {
        if (str != null) {
            this.buildFingerprint_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396191IkQ setBuildFingerprintBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.buildFingerprint_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396191IkQ setGuestArch(TombstoneProtos.Architecture architecture) {
        if (architecture != null) {
            this.guestArch_ = architecture.getNumber();
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396191IkQ setRevision(String str) {
        if (str != null) {
            this.revision_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396191IkQ setRevisionBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.revision_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396191IkQ setSelinuxLabel(String str) {
        if (str != null) {
            this.selinuxLabel_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396191IkQ setSelinuxLabelBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.selinuxLabel_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396191IkQ setTimestamp(String str) {
        if (str != null) {
            this.timestamp_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396191IkQ setTimestampBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.timestamp_ = byteString;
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

    public C2396191IkQ addAllCauses(Iterable<? extends TombstoneProtos.Cause> iterable) {
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV3 = this.causesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureCausesIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.causes_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396191IkQ addAllCrashDetails(Iterable<? extends TombstoneProtos.CrashDetail> iterable) {
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureCrashDetailsIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.crashDetails_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396191IkQ addAllLogBuffers(Iterable<? extends TombstoneProtos.LogBuffer> iterable) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV3 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureLogBuffersIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.logBuffers_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396191IkQ addAllMemoryMappings(Iterable<? extends TombstoneProtos.MemoryMapping> iterable) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV3 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureMemoryMappingsIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.memoryMappings_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396191IkQ addAllOpenFds(Iterable<? extends TombstoneProtos.FD> iterable) {
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV3 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureOpenFdsIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.openFds_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396191IkQ addCommandLineBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureCommandLineIsMutable();
            this.commandLine_.add(byteString);
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396111IkI addCrashDetailsBuilder(int i) {
        return (C2396111IkI) getCrashDetailsFieldBuilder().addBuilder(i, TombstoneProtos.CrashDetail.getDefaultInstance());
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396191IkQ clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // X.InterfaceC2394801IiB
    public boolean containsGuestThreads(int i) {
        return internalGetGuestThreads().getMap().containsKey(Integer.valueOf(i));
    }

    @Override // X.InterfaceC2394801IiB
    public boolean containsThreads(int i) {
        return internalGetThreads().getMap().containsKey(Integer.valueOf(i));
    }

    @Override // X.InterfaceC2394801IiB
    public TombstoneProtos.Cause getCauses(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV3 = this.causesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.causes_.get(i);
        }
        return (TombstoneProtos.Cause) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394801IiB
    public InterfaceC2394451Ihc getCausesOrBuilder(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV3 = this.causesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.causes_.get(i);
        }
        return (InterfaceC2394451Ihc) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // X.InterfaceC2394801IiB
    public TombstoneProtos.CrashDetail getCrashDetails(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.crashDetails_.get(i);
        }
        return (TombstoneProtos.CrashDetail) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394801IiB
    public InterfaceC2394501Ihh getCrashDetailsOrBuilder(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.crashDetails_.get(i);
        }
        return (InterfaceC2394501Ihh) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // X.InterfaceC2394801IiB
    public TombstoneProtos.LogBuffer getLogBuffers(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV3 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.logBuffers_.get(i);
        }
        return (TombstoneProtos.LogBuffer) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394801IiB
    public InterfaceC2394531Ihk getLogBuffersOrBuilder(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV3 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.logBuffers_.get(i);
        }
        return (InterfaceC2394531Ihk) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // X.InterfaceC2394801IiB
    public TombstoneProtos.MemoryMapping getMemoryMappings(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV3 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.memoryMappings_.get(i);
        }
        return (TombstoneProtos.MemoryMapping) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394801IiB
    public InterfaceC2394781Ii9 getMemoryMappingsOrBuilder(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV3 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.memoryMappings_.get(i);
        }
        return (InterfaceC2394781Ii9) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // X.InterfaceC2394801IiB
    public TombstoneProtos.FD getOpenFds(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV3 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.openFds_.get(i);
        }
        return (TombstoneProtos.FD) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394801IiB
    public InterfaceC2394511Ihi getOpenFdsOrBuilder(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV3 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.openFds_.get(i);
        }
        return (InterfaceC2394511Ihi) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    public C2396191IkQ mergeSignalInfo(TombstoneProtos.Signal signal) {
        SingleFieldBuilderV3<TombstoneProtos.Signal, C2396201IkR, InterfaceC2394521Ihj> singleFieldBuilderV3 = this.signalInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            TombstoneProtos.Signal signal2 = this.signalInfo_;
            if (signal2 != null) {
                C2396201IkR c2396201IkRNewBuilder = TombstoneProtos.Signal.newBuilder(signal2);
                c2396201IkRNewBuilder.mergeFrom(signal);
                this.signalInfo_ = c2396201IkRNewBuilder.buildPartial();
            } else {
                this.signalInfo_ = signal;
            }
            onChanged();
            return this;
        }
        singleFieldBuilderV3.mergeFrom(signal);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396191IkQ removeCauses(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV3 = this.causesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureCausesIsMutable();
            this.causes_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C2396191IkQ removeCrashDetails(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureCrashDetailsIsMutable();
            this.crashDetails_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C2396191IkQ removeLogBuffers(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV3 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureLogBuffersIsMutable();
            this.logBuffers_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C2396191IkQ removeMemoryMappings(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV3 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureMemoryMappingsIsMutable();
            this.memoryMappings_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C2396191IkQ removeOpenFds(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV3 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureOpenFdsIsMutable();
            this.openFds_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C2396191IkQ setSignalInfo(TombstoneProtos.Signal signal) {
        SingleFieldBuilderV3<TombstoneProtos.Signal, C2396201IkR, InterfaceC2394521Ihj> singleFieldBuilderV3 = this.signalInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (signal != null) {
                this.signalInfo_ = signal;
                onChanged();
                return this;
            }
            throw null;
        }
        singleFieldBuilderV3.setMessage(signal);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396191IkQ setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    public C2396191IkQ addCrashDetails(C2396111IkI c2396111IkI) {
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureCrashDetailsIsMutable();
            this.crashDetails_.add(c2396111IkI.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396111IkI.build());
        return this;
    }

    public C2396191IkQ addLogBuffers(TombstoneProtos.LogBuffer logBuffer) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV3 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (logBuffer != null) {
                ensureLogBuffersIsMutable();
                this.logBuffers_.add(logBuffer);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(logBuffer);
        return this;
    }

    public C2396191IkQ addMemoryMappings(TombstoneProtos.MemoryMapping memoryMapping) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV3 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (memoryMapping != null) {
                ensureMemoryMappingsIsMutable();
                this.memoryMappings_.add(memoryMapping);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(memoryMapping);
        return this;
    }

    public C2396191IkQ addOpenFds(TombstoneProtos.FD fd) {
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV3 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (fd != null) {
                ensureOpenFdsIsMutable();
                this.openFds_.add(fd);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(fd);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396191IkQ clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    @Override // X.InterfaceC2394801IiB
    public TombstoneProtos.Thread getGuestThreadsOrThrow(int i) {
        Map<Integer, TombstoneProtos.Thread> map = internalGetGuestThreads().getMap();
        if (map.containsKey(Integer.valueOf(i))) {
            return map.get(Integer.valueOf(i));
        }
        throw new IllegalArgumentException();
    }

    @Override // X.InterfaceC2394801IiB
    public TombstoneProtos.Thread getThreadsOrThrow(int i) {
        Map<Integer, TombstoneProtos.Thread> map = internalGetThreads().getMap();
        if (map.containsKey(Integer.valueOf(i))) {
            return map.get(Integer.valueOf(i));
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public MapField internalGetMapField(int i) {
        if (i != 16) {
            if (i == 25) {
                return internalGetGuestThreads();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid map field number: ");
            sb.append(i);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        return internalGetThreads();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public MapField internalGetMutableMapField(int i) {
        if (i != 16) {
            if (i == 25) {
                return internalGetMutableGuestThreads();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid map field number: ");
            sb.append(i);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        return internalGetMutableThreads();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396191IkQ mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396191IkQ setSignalInfo(C2396201IkR c2396201IkR) {
        SingleFieldBuilderV3<TombstoneProtos.Signal, C2396201IkR, InterfaceC2394521Ihj> singleFieldBuilderV3 = this.signalInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.signalInfo_ = c2396201IkR.build();
            onChanged();
            return this;
        }
        singleFieldBuilderV3.setMessage(c2396201IkR.build());
        return this;
    }

    public C2396191IkQ(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.buildFingerprint_ = "";
        this.revision_ = "";
        this.timestamp_ = "";
        this.selinuxLabel_ = "";
        this.commandLine_ = LazyStringArrayList.EMPTY;
        this.abortMessage_ = "";
        this.crashDetails_ = Collections.emptyList();
        this.causes_ = Collections.emptyList();
        this.memoryMappings_ = Collections.emptyList();
        this.logBuffers_ = Collections.emptyList();
        this.openFds_ = Collections.emptyList();
        maybeForceBuilderInitialization();
    }

    public C2396191IkQ addCauses(C2396071IkE c2396071IkE) {
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV3 = this.causesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureCausesIsMutable();
            this.causes_.add(c2396071IkE.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396071IkE.build());
        return this;
    }

    public C2396191IkQ addLogBuffers(C2396061IkD c2396061IkD) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV3 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureLogBuffersIsMutable();
            this.logBuffers_.add(c2396061IkD.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396061IkD.build());
        return this;
    }

    public C2396191IkQ addMemoryMappings(C2396211IkS c2396211IkS) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV3 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureMemoryMappingsIsMutable();
            this.memoryMappings_.add(c2396211IkS.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396211IkS.build());
        return this;
    }

    public C2396191IkQ addOpenFds(C2396181IkP c2396181IkP) {
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV3 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureOpenFdsIsMutable();
            this.openFds_.add(c2396181IkP.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396181IkP.build());
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396191IkQ mergeFrom(Message message) {
        if (message instanceof TombstoneProtos.Tombstone) {
            mergeFrom((TombstoneProtos.Tombstone) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C2396191IkQ addCauses(TombstoneProtos.Cause cause) {
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV3 = this.causesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (cause != null) {
                ensureCausesIsMutable();
                this.causes_.add(cause);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(cause);
        return this;
    }

    public C2396191IkQ addCrashDetails(TombstoneProtos.CrashDetail crashDetail) {
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (crashDetail != null) {
                ensureCrashDetailsIsMutable();
                this.crashDetails_.add(crashDetail);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(crashDetail);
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

    public C2396191IkQ mergeFrom(TombstoneProtos.Tombstone tombstone) {
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> crashDetailsFieldBuilder;
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> causesFieldBuilder;
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> memoryMappingsFieldBuilder;
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> logBuffersFieldBuilder;
        if (tombstone == TombstoneProtos.Tombstone.getDefaultInstance()) {
            return this;
        }
        if (tombstone.arch_ != 0) {
            setArchValue(tombstone.getArchValue());
        }
        if (tombstone.guestArch_ != 0) {
            setGuestArchValue(tombstone.getGuestArchValue());
        }
        if (!tombstone.getBuildFingerprint().isEmpty()) {
            this.buildFingerprint_ = tombstone.buildFingerprint_;
            onChanged();
        }
        if (!tombstone.getRevision().isEmpty()) {
            this.revision_ = tombstone.revision_;
            onChanged();
        }
        if (!tombstone.getTimestamp().isEmpty()) {
            this.timestamp_ = tombstone.timestamp_;
            onChanged();
        }
        if (tombstone.getPid() != 0) {
            setPid(tombstone.getPid());
        }
        if (tombstone.getTid() != 0) {
            setTid(tombstone.getTid());
        }
        if (tombstone.getUid() != 0) {
            setUid(tombstone.getUid());
        }
        if (!tombstone.getSelinuxLabel().isEmpty()) {
            this.selinuxLabel_ = tombstone.selinuxLabel_;
            onChanged();
        }
        if (!tombstone.commandLine_.isEmpty()) {
            if (this.commandLine_.isEmpty()) {
                this.commandLine_ = tombstone.commandLine_;
                this.bitField0_ &= -513;
            } else {
                ensureCommandLineIsMutable();
                this.commandLine_.addAll(tombstone.commandLine_);
            }
            onChanged();
        }
        if (tombstone.getProcessUptime() != 0) {
            setProcessUptime(tombstone.getProcessUptime());
        }
        if (tombstone.hasSignalInfo()) {
            mergeSignalInfo(tombstone.getSignalInfo());
        }
        if (!tombstone.getAbortMessage().isEmpty()) {
            this.abortMessage_ = tombstone.abortMessage_;
            onChanged();
        }
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> openFdsFieldBuilder = null;
        if (this.crashDetailsBuilder_ == null) {
            if (!tombstone.crashDetails_.isEmpty()) {
                if (this.crashDetails_.isEmpty()) {
                    this.crashDetails_ = tombstone.crashDetails_;
                    this.bitField0_ &= -8193;
                } else {
                    ensureCrashDetailsIsMutable();
                    this.crashDetails_.addAll(tombstone.crashDetails_);
                }
                onChanged();
            }
        } else if (!tombstone.crashDetails_.isEmpty()) {
            if (this.crashDetailsBuilder_.isEmpty()) {
                this.crashDetailsBuilder_.dispose();
                this.crashDetailsBuilder_ = null;
                this.crashDetails_ = tombstone.crashDetails_;
                this.bitField0_ &= -8193;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    crashDetailsFieldBuilder = getCrashDetailsFieldBuilder();
                } else {
                    crashDetailsFieldBuilder = null;
                }
                this.crashDetailsBuilder_ = crashDetailsFieldBuilder;
            } else {
                this.crashDetailsBuilder_.addAllMessages(tombstone.crashDetails_);
            }
        }
        if (this.causesBuilder_ == null) {
            if (!tombstone.causes_.isEmpty()) {
                if (this.causes_.isEmpty()) {
                    this.causes_ = tombstone.causes_;
                    this.bitField0_ &= -16385;
                } else {
                    ensureCausesIsMutable();
                    this.causes_.addAll(tombstone.causes_);
                }
                onChanged();
            }
        } else if (!tombstone.causes_.isEmpty()) {
            if (this.causesBuilder_.isEmpty()) {
                this.causesBuilder_.dispose();
                this.causesBuilder_ = null;
                this.causes_ = tombstone.causes_;
                this.bitField0_ &= -16385;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    causesFieldBuilder = getCausesFieldBuilder();
                } else {
                    causesFieldBuilder = null;
                }
                this.causesBuilder_ = causesFieldBuilder;
            } else {
                this.causesBuilder_.addAllMessages(tombstone.causes_);
            }
        }
        internalGetMutableThreads().mergeFrom(tombstone.internalGetThreads());
        internalGetMutableGuestThreads().mergeFrom(tombstone.internalGetGuestThreads());
        if (this.memoryMappingsBuilder_ == null) {
            if (!tombstone.memoryMappings_.isEmpty()) {
                if (this.memoryMappings_.isEmpty()) {
                    this.memoryMappings_ = tombstone.memoryMappings_;
                    this.bitField0_ &= -131073;
                } else {
                    ensureMemoryMappingsIsMutable();
                    this.memoryMappings_.addAll(tombstone.memoryMappings_);
                }
                onChanged();
            }
        } else if (!tombstone.memoryMappings_.isEmpty()) {
            if (this.memoryMappingsBuilder_.isEmpty()) {
                this.memoryMappingsBuilder_.dispose();
                this.memoryMappingsBuilder_ = null;
                this.memoryMappings_ = tombstone.memoryMappings_;
                this.bitField0_ &= -131073;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    memoryMappingsFieldBuilder = getMemoryMappingsFieldBuilder();
                } else {
                    memoryMappingsFieldBuilder = null;
                }
                this.memoryMappingsBuilder_ = memoryMappingsFieldBuilder;
            } else {
                this.memoryMappingsBuilder_.addAllMessages(tombstone.memoryMappings_);
            }
        }
        if (this.logBuffersBuilder_ == null) {
            if (!tombstone.logBuffers_.isEmpty()) {
                if (this.logBuffers_.isEmpty()) {
                    this.logBuffers_ = tombstone.logBuffers_;
                    this.bitField0_ &= -262145;
                } else {
                    ensureLogBuffersIsMutable();
                    this.logBuffers_.addAll(tombstone.logBuffers_);
                }
                onChanged();
            }
        } else if (!tombstone.logBuffers_.isEmpty()) {
            if (this.logBuffersBuilder_.isEmpty()) {
                this.logBuffersBuilder_.dispose();
                this.logBuffersBuilder_ = null;
                this.logBuffers_ = tombstone.logBuffers_;
                this.bitField0_ &= -262145;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    logBuffersFieldBuilder = getLogBuffersFieldBuilder();
                } else {
                    logBuffersFieldBuilder = null;
                }
                this.logBuffersBuilder_ = logBuffersFieldBuilder;
            } else {
                this.logBuffersBuilder_.addAllMessages(tombstone.logBuffers_);
            }
        }
        if (this.openFdsBuilder_ == null) {
            if (!tombstone.openFds_.isEmpty()) {
                if (this.openFds_.isEmpty()) {
                    this.openFds_ = tombstone.openFds_;
                    this.bitField0_ &= -524289;
                } else {
                    ensureOpenFdsIsMutable();
                    this.openFds_.addAll(tombstone.openFds_);
                }
                onChanged();
            }
        } else if (!tombstone.openFds_.isEmpty()) {
            if (this.openFdsBuilder_.isEmpty()) {
                this.openFdsBuilder_.dispose();
                this.openFdsBuilder_ = null;
                this.openFds_ = tombstone.openFds_;
                this.bitField0_ &= -524289;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    openFdsFieldBuilder = getOpenFdsFieldBuilder();
                }
                this.openFdsBuilder_ = openFdsFieldBuilder;
            } else {
                this.openFdsBuilder_.addAllMessages(tombstone.openFds_);
            }
        }
        if (tombstone.getPageSize() != 0) {
            setPageSize(tombstone.getPageSize());
        }
        if (tombstone.getHasBeen16KbMode()) {
            setHasBeen16KbMode(tombstone.getHasBeen16KbMode());
        }
        mergeUnknownFields(tombstone.unknownFields);
        onChanged();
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
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    public C2396191IkQ setCommandLine(int i, String str) {
        if (str != null) {
            ensureCommandLineIsMutable();
            this.commandLine_.set(i, (int) str);
            onChanged();
            return this;
        }
        throw null;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        setField(fieldDescriptor, obj);
        return this;
    }

    public C2396191IkQ addCauses(int i, TombstoneProtos.Cause cause) {
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV3 = this.causesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (cause != null) {
                ensureCausesIsMutable();
                this.causes_.add(i, cause);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, cause);
        return this;
    }

    public C2396191IkQ addCrashDetails(int i, TombstoneProtos.CrashDetail crashDetail) {
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (crashDetail != null) {
                ensureCrashDetailsIsMutable();
                this.crashDetails_.add(i, crashDetail);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, crashDetail);
        return this;
    }

    public C2396191IkQ addLogBuffers(int i, TombstoneProtos.LogBuffer logBuffer) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV3 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (logBuffer != null) {
                ensureLogBuffersIsMutable();
                this.logBuffers_.add(i, logBuffer);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, logBuffer);
        return this;
    }

    public C2396191IkQ addMemoryMappings(int i, TombstoneProtos.MemoryMapping memoryMapping) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV3 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (memoryMapping != null) {
                ensureMemoryMappingsIsMutable();
                this.memoryMappings_.add(i, memoryMapping);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, memoryMapping);
        return this;
    }

    public C2396191IkQ addOpenFds(int i, TombstoneProtos.FD fd) {
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV3 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (fd != null) {
                ensureOpenFdsIsMutable();
                this.openFds_.add(i, fd);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, fd);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396191IkQ addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // X.InterfaceC2394801IiB
    public TombstoneProtos.Thread getGuestThreadsOrDefault(int i, TombstoneProtos.Thread thread) {
        Map<Integer, TombstoneProtos.Thread> map = internalGetGuestThreads().getMap();
        if (map.containsKey(Integer.valueOf(i))) {
            return map.get(Integer.valueOf(i));
        }
        return thread;
    }

    @Override // X.InterfaceC2394801IiB
    public TombstoneProtos.Thread getThreadsOrDefault(int i, TombstoneProtos.Thread thread) {
        Map<Integer, TombstoneProtos.Thread> map = internalGetThreads().getMap();
        if (map.containsKey(Integer.valueOf(i))) {
            return map.get(Integer.valueOf(i));
        }
        return thread;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    public C2396191IkQ putGuestThreads(int i, TombstoneProtos.Thread thread) {
        if (thread != null) {
            internalGetMutableGuestThreads().getMutableMap().put(Integer.valueOf(i), thread);
            return this;
        }
        throw null;
    }

    public C2396191IkQ putThreads(int i, TombstoneProtos.Thread thread) {
        if (thread != null) {
            internalGetMutableThreads().getMutableMap().put(Integer.valueOf(i), thread);
            return this;
        }
        throw null;
    }

    public C2396191IkQ setCauses(int i, TombstoneProtos.Cause cause) {
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV3 = this.causesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (cause != null) {
                ensureCausesIsMutable();
                this.causes_.set(i, cause);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, cause);
        return this;
    }

    public C2396191IkQ setCrashDetails(int i, TombstoneProtos.CrashDetail crashDetail) {
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (crashDetail != null) {
                ensureCrashDetailsIsMutable();
                this.crashDetails_.set(i, crashDetail);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, crashDetail);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396191IkQ setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    public C2396191IkQ setLogBuffers(int i, TombstoneProtos.LogBuffer logBuffer) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV3 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (logBuffer != null) {
                ensureLogBuffersIsMutable();
                this.logBuffers_.set(i, logBuffer);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, logBuffer);
        return this;
    }

    public C2396191IkQ setMemoryMappings(int i, TombstoneProtos.MemoryMapping memoryMapping) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV3 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (memoryMapping != null) {
                ensureMemoryMappingsIsMutable();
                this.memoryMappings_.set(i, memoryMapping);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, memoryMapping);
        return this;
    }

    public C2396191IkQ setOpenFds(int i, TombstoneProtos.FD fd) {
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV3 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (fd != null) {
                ensureOpenFdsIsMutable();
                this.openFds_.set(i, fd);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, fd);
        return this;
    }

    public C2396191IkQ addCauses(int i, C2396071IkE c2396071IkE) {
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV3 = this.causesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureCausesIsMutable();
            this.causes_.add(i, c2396071IkE.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396071IkE.build());
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    public C2396191IkQ setCauses(int i, C2396071IkE c2396071IkE) {
        RepeatedFieldBuilderV3<TombstoneProtos.Cause, C2396071IkE, InterfaceC2394451Ihc> repeatedFieldBuilderV3 = this.causesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureCausesIsMutable();
            this.causes_.set(i, c2396071IkE.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396071IkE.build());
        return this;
    }

    public C2396191IkQ setCrashDetails(int i, C2396111IkI c2396111IkI) {
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureCrashDetailsIsMutable();
            this.crashDetails_.set(i, c2396111IkI.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396111IkI.build());
        return this;
    }

    public C2396191IkQ setLogBuffers(int i, C2396061IkD c2396061IkD) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV3 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureLogBuffersIsMutable();
            this.logBuffers_.set(i, c2396061IkD.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396061IkD.build());
        return this;
    }

    public C2396191IkQ setMemoryMappings(int i, C2396211IkS c2396211IkS) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV3 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureMemoryMappingsIsMutable();
            this.memoryMappings_.set(i, c2396211IkS.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396211IkS.build());
        return this;
    }

    public C2396191IkQ setOpenFds(int i, C2396181IkP c2396181IkP) {
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV3 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureOpenFdsIsMutable();
            this.openFds_.set(i, c2396181IkP.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396181IkP.build());
        return this;
    }

    public C2396191IkQ addCrashDetails(int i, C2396111IkI c2396111IkI) {
        RepeatedFieldBuilderV3<TombstoneProtos.CrashDetail, C2396111IkI, InterfaceC2394501Ihh> repeatedFieldBuilderV3 = this.crashDetailsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureCrashDetailsIsMutable();
            this.crashDetails_.add(i, c2396111IkI.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396111IkI.build());
        return this;
    }

    public C2396191IkQ addLogBuffers(int i, C2396061IkD c2396061IkD) {
        RepeatedFieldBuilderV3<TombstoneProtos.LogBuffer, C2396061IkD, InterfaceC2394531Ihk> repeatedFieldBuilderV3 = this.logBuffersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureLogBuffersIsMutable();
            this.logBuffers_.add(i, c2396061IkD.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396061IkD.build());
        return this;
    }

    public C2396191IkQ addMemoryMappings(int i, C2396211IkS c2396211IkS) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryMapping, C2396211IkS, InterfaceC2394781Ii9> repeatedFieldBuilderV3 = this.memoryMappingsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureMemoryMappingsIsMutable();
            this.memoryMappings_.add(i, c2396211IkS.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396211IkS.build());
        return this;
    }

    public C2396191IkQ addOpenFds(int i, C2396181IkP c2396181IkP) {
        RepeatedFieldBuilderV3<TombstoneProtos.FD, C2396181IkP, InterfaceC2394511Ihi> repeatedFieldBuilderV3 = this.openFdsBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureOpenFdsIsMutable();
            this.openFds_.add(i, c2396181IkP.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396181IkP.build());
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396191IkQ mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                TombstoneProtos.Tombstone partialFrom = TombstoneProtos.Tombstone.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom23", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                TombstoneProtos.Tombstone tombstone = (TombstoneProtos.Tombstone) e.getUnfinishedMessage();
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
    public C2396191IkQ setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
