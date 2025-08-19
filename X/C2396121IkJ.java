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
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.LazyStringList;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UnknownFieldSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1IkJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396121IkJ extends GeneratedMessageV3.Builder<C2396121IkJ> implements InterfaceC2394701Ii1 {
    public LazyStringList backtraceNote_;
    public int bitField0_;
    public RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> currentBacktraceBuilder_;
    public List<TombstoneProtos.BacktraceFrame> currentBacktrace_;
    public int id_;
    public RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> memoryDumpBuilder_;
    public List<TombstoneProtos.MemoryDump> memoryDump_;
    public Object name_;
    public long pacEnabledKeys_;
    public RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> registersBuilder_;
    public List<TombstoneProtos.Register> registers_;
    public long taggedAddrCtrl_;
    public LazyStringList unreadableElfFiles_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return TombstoneProtos.LJIILLIIL;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return TombstoneProtos.LJIILLIIL;
    }

    @Override // X.InterfaceC2394701Ii1
    public int getId() {
        return this.id_;
    }

    @Override // X.InterfaceC2394701Ii1
    public long getPacEnabledKeys() {
        return this.pacEnabledKeys_;
    }

    @Override // X.InterfaceC2394701Ii1
    public long getTaggedAddrCtrl() {
        return this.taggedAddrCtrl_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    public C2396121IkJ clearId() {
        this.id_ = 0;
        onChanged();
        return this;
    }

    public C2396121IkJ clearPacEnabledKeys() {
        this.pacEnabledKeys_ = 0L;
        onChanged();
        return this;
    }

    public C2396121IkJ clearTaggedAddrCtrl() {
        this.taggedAddrCtrl_ = 0L;
        onChanged();
        return this;
    }

    @Override // X.InterfaceC2394701Ii1
    public int getBacktraceNoteCount() {
        return this.backtraceNote_.size();
    }

    @Override // X.InterfaceC2394701Ii1
    public int getUnreadableElfFilesCount() {
        return this.unreadableElfFiles_.size();
    }

    private void maybeForceBuilderInitialization() {
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            getRegistersFieldBuilder();
            getCurrentBacktraceFieldBuilder();
            getMemoryDumpFieldBuilder();
        }
    }

    public C2396131IkK addCurrentBacktraceBuilder() {
        return (C2396131IkK) getCurrentBacktraceFieldBuilder().addBuilder(TombstoneProtos.BacktraceFrame.getDefaultInstance());
    }

    public C2396141IkL addMemoryDumpBuilder() {
        return (C2396141IkL) getMemoryDumpFieldBuilder().addBuilder(TombstoneProtos.MemoryDump.getDefaultInstance());
    }

    public C2396091IkG addRegistersBuilder() {
        return (C2396091IkG) getRegistersFieldBuilder().addBuilder(TombstoneProtos.Register.getDefaultInstance());
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    public C2396121IkJ clearBacktraceNote() {
        this.backtraceNote_ = LazyStringArrayList.EMPTY;
        this.bitField0_ &= -9;
        onChanged();
        return this;
    }

    public C2396121IkJ clearName() {
        this.name_ = TombstoneProtos.Thread.getDefaultInstance().getName();
        onChanged();
        return this;
    }

    public C2396121IkJ clearUnreadableElfFiles() {
        this.unreadableElfFiles_ = LazyStringArrayList.EMPTY;
        this.bitField0_ &= -17;
        onChanged();
        return this;
    }

    @Override // X.InterfaceC2394701Ii1
    public ProtocolStringList getBacktraceNoteList() {
        return this.backtraceNote_.getUnmodifiableView();
    }

    public List<C2396131IkK> getCurrentBacktraceBuilderList() {
        return getCurrentBacktraceFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394701Ii1
    public int getCurrentBacktraceCount() {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.currentBacktrace_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394701Ii1
    public List<TombstoneProtos.BacktraceFrame> getCurrentBacktraceList() {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.currentBacktrace_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394701Ii1
    public List<? extends InterfaceC2394491Ihg> getCurrentBacktraceOrBuilderList() {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.currentBacktrace_);
    }

    public List<C2396141IkL> getMemoryDumpBuilderList() {
        return getMemoryDumpFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394701Ii1
    public int getMemoryDumpCount() {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV3 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.memoryDump_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394701Ii1
    public List<TombstoneProtos.MemoryDump> getMemoryDumpList() {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV3 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.memoryDump_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394701Ii1
    public List<? extends InterfaceC2394481Ihf> getMemoryDumpOrBuilderList() {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV3 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.memoryDump_);
    }

    public List<C2396091IkG> getRegistersBuilderList() {
        return getRegistersFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394701Ii1
    public int getRegistersCount() {
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.registers_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394701Ii1
    public List<TombstoneProtos.Register> getRegistersList() {
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.registers_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394701Ii1
    public List<? extends InterfaceC2394711Ii2> getRegistersOrBuilderList() {
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.registers_);
    }

    @Override // X.InterfaceC2394701Ii1
    public ProtocolStringList getUnreadableElfFilesList() {
        return this.unreadableElfFiles_.getUnmodifiableView();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJIIZILJ;
        fieldAccessorTable.ensureFieldAccessorsInitialized(TombstoneProtos.Thread.class, C2396121IkJ.class);
        return fieldAccessorTable;
    }

    private void ensureBacktraceNoteIsMutable() {
        if ((this.bitField0_ & 8) != 8) {
            this.backtraceNote_ = new LazyStringArrayList(this.backtraceNote_);
            this.bitField0_ |= 8;
        }
    }

    private void ensureCurrentBacktraceIsMutable() {
        if ((this.bitField0_ & 32) != 32) {
            this.currentBacktrace_ = new ArrayList(this.currentBacktrace_);
            this.bitField0_ |= 32;
        }
    }

    private void ensureMemoryDumpIsMutable() {
        if ((this.bitField0_ & 64) != 64) {
            this.memoryDump_ = new ArrayList(this.memoryDump_);
            this.bitField0_ |= 64;
        }
    }

    private void ensureRegistersIsMutable() {
        if ((this.bitField0_ & 4) != 4) {
            this.registers_ = new ArrayList(this.registers_);
            this.bitField0_ |= 4;
        }
    }

    private void ensureUnreadableElfFilesIsMutable() {
        if ((this.bitField0_ & 16) != 16) {
            this.unreadableElfFiles_ = new LazyStringArrayList(this.unreadableElfFiles_);
            this.bitField0_ |= 16;
        }
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.Thread build() {
        TombstoneProtos.Thread threadBuildPartial = buildPartial();
        if (threadBuildPartial.isInitialized()) {
            return threadBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) threadBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    public C2396121IkJ clearCurrentBacktrace() {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.currentBacktrace_ = Collections.emptyList();
            this.bitField0_ &= -33;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    public C2396121IkJ clearMemoryDump() {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV3 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.memoryDump_ = Collections.emptyList();
            this.bitField0_ &= -65;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    public C2396121IkJ clearRegisters() {
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.registers_ = Collections.emptyList();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public TombstoneProtos.Thread getDefaultInstanceForType() {
        return TombstoneProtos.Thread.getDefaultInstance();
    }

    @Override // X.InterfaceC2394701Ii1
    public String getName() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394701Ii1
    public ByteString getNameBytes() {
        Object obj = this.name_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.name_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    public C2396121IkJ() {
        this.name_ = "";
        this.registers_ = Collections.emptyList();
        LazyStringList lazyStringList = LazyStringArrayList.EMPTY;
        this.backtraceNote_ = lazyStringList;
        this.unreadableElfFiles_ = lazyStringList;
        this.currentBacktrace_ = Collections.emptyList();
        this.memoryDump_ = Collections.emptyList();
        maybeForceBuilderInitialization();
    }

    private RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> getCurrentBacktraceFieldBuilder() {
        boolean z;
        if (this.currentBacktraceBuilder_ == null) {
            List<TombstoneProtos.BacktraceFrame> list = this.currentBacktrace_;
            if ((this.bitField0_ & 32) == 32) {
                z = true;
            } else {
                z = false;
            }
            this.currentBacktraceBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.currentBacktrace_ = null;
        }
        return this.currentBacktraceBuilder_;
    }

    private RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> getMemoryDumpFieldBuilder() {
        boolean z;
        if (this.memoryDumpBuilder_ == null) {
            List<TombstoneProtos.MemoryDump> list = this.memoryDump_;
            if ((this.bitField0_ & 64) == 64) {
                z = true;
            } else {
                z = false;
            }
            this.memoryDumpBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.memoryDump_ = null;
        }
        return this.memoryDumpBuilder_;
    }

    private RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> getRegistersFieldBuilder() {
        boolean z;
        if (this.registersBuilder_ == null) {
            List<TombstoneProtos.Register> list = this.registers_;
            if ((this.bitField0_ & 4) == 4) {
                z = true;
            } else {
                z = false;
            }
            this.registersBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.registers_ = null;
        }
        return this.registersBuilder_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396121IkJ clear() {
        super.clear();
        this.id_ = 0;
        this.name_ = "";
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.registers_ = Collections.emptyList();
            this.bitField0_ &= -5;
        } else {
            repeatedFieldBuilderV3.clear();
        }
        LazyStringList lazyStringList = LazyStringArrayList.EMPTY;
        this.backtraceNote_ = lazyStringList;
        int i = this.bitField0_ & (-9);
        this.unreadableElfFiles_ = lazyStringList;
        this.bitField0_ = i & (-17);
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV32 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV32 == null) {
            this.currentBacktrace_ = Collections.emptyList();
            this.bitField0_ &= -33;
        } else {
            repeatedFieldBuilderV32.clear();
        }
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV33 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV33 == null) {
            this.memoryDump_ = Collections.emptyList();
            this.bitField0_ &= -65;
        } else {
            repeatedFieldBuilderV33.clear();
        }
        this.taggedAddrCtrl_ = 0L;
        this.pacEnabledKeys_ = 0L;
        return this;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.Thread buildPartial() {
        TombstoneProtos.Thread thread = new TombstoneProtos.Thread(this);
        thread.id_ = this.id_;
        thread.name_ = this.name_;
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if ((this.bitField0_ & 4) == 4) {
                this.registers_ = Collections.unmodifiableList(this.registers_);
                this.bitField0_ &= -5;
            }
            thread.registers_ = this.registers_;
        } else {
            thread.registers_ = repeatedFieldBuilderV3.build();
        }
        if ((this.bitField0_ & 8) == 8) {
            this.backtraceNote_ = this.backtraceNote_.getUnmodifiableView();
            this.bitField0_ &= -9;
        }
        thread.backtraceNote_ = this.backtraceNote_;
        if ((this.bitField0_ & 16) == 16) {
            this.unreadableElfFiles_ = this.unreadableElfFiles_.getUnmodifiableView();
            this.bitField0_ &= -17;
        }
        thread.unreadableElfFiles_ = this.unreadableElfFiles_;
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV32 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV32 == null) {
            if ((this.bitField0_ & 32) == 32) {
                this.currentBacktrace_ = Collections.unmodifiableList(this.currentBacktrace_);
                this.bitField0_ &= -33;
            }
            thread.currentBacktrace_ = this.currentBacktrace_;
        } else {
            thread.currentBacktrace_ = repeatedFieldBuilderV32.build();
        }
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV33 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV33 == null) {
            if ((this.bitField0_ & 64) == 64) {
                this.memoryDump_ = Collections.unmodifiableList(this.memoryDump_);
                this.bitField0_ &= -65;
            }
            thread.memoryDump_ = this.memoryDump_;
        } else {
            thread.memoryDump_ = repeatedFieldBuilderV33.build();
        }
        thread.taggedAddrCtrl_ = this.taggedAddrCtrl_;
        thread.pacEnabledKeys_ = this.pacEnabledKeys_;
        thread.bitField0_ = 0;
        onBuilt();
        return thread;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396121IkJ mo29clone() {
        return (C2396121IkJ) super.mo29clone();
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

    @Override // X.InterfaceC2394701Ii1
    public ByteString getBacktraceNoteBytes(int i) {
        return this.backtraceNote_.getByteString(i);
    }

    @Override // X.InterfaceC2394701Ii1
    public ByteString getUnreadableElfFilesBytes(int i) {
        return this.unreadableElfFiles_.getByteString(i);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396121IkJ setId(int i) {
        this.id_ = i;
        onChanged();
        return this;
    }

    public C2396121IkJ setPacEnabledKeys(long j) {
        this.pacEnabledKeys_ = j;
        onChanged();
        return this;
    }

    public C2396121IkJ setTaggedAddrCtrl(long j) {
        this.taggedAddrCtrl_ = j;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396121IkJ addAllBacktraceNote(Iterable<String> iterable) {
        ensureBacktraceNoteIsMutable();
        AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.backtraceNote_);
        onChanged();
        return this;
    }

    public C2396121IkJ addAllUnreadableElfFiles(Iterable<String> iterable) {
        ensureUnreadableElfFilesIsMutable();
        AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.unreadableElfFiles_);
        onChanged();
        return this;
    }

    public C2396121IkJ addBacktraceNote(String str) {
        if (str != null) {
            ensureBacktraceNoteIsMutable();
            this.backtraceNote_.add((LazyStringList) str);
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396121IkJ addUnreadableElfFiles(String str) {
        if (str != null) {
            ensureUnreadableElfFilesIsMutable();
            this.unreadableElfFiles_.add((LazyStringList) str);
            onChanged();
            return this;
        }
        throw null;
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

    @Override // X.InterfaceC2394701Ii1
    public String getBacktraceNote(int i) {
        return this.backtraceNote_.get(i);
    }

    public C2396131IkK getCurrentBacktraceBuilder(int i) {
        return (C2396131IkK) getCurrentBacktraceFieldBuilder().getBuilder(i);
    }

    public C2396141IkL getMemoryDumpBuilder(int i) {
        return (C2396141IkL) getMemoryDumpFieldBuilder().getBuilder(i);
    }

    public C2396091IkG getRegistersBuilder(int i) {
        return (C2396091IkG) getRegistersFieldBuilder().getBuilder(i);
    }

    @Override // X.InterfaceC2394701Ii1
    public String getUnreadableElfFiles(int i) {
        return this.unreadableElfFiles_.get(i);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396121IkJ setName(String str) {
        if (str != null) {
            this.name_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396121IkJ setNameBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.name_ = byteString;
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

    public C2396121IkJ addAllCurrentBacktrace(Iterable<? extends TombstoneProtos.BacktraceFrame> iterable) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureCurrentBacktraceIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.currentBacktrace_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396121IkJ addAllMemoryDump(Iterable<? extends TombstoneProtos.MemoryDump> iterable) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV3 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureMemoryDumpIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.memoryDump_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396121IkJ addAllRegisters(Iterable<? extends TombstoneProtos.Register> iterable) {
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureRegistersIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.registers_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396121IkJ addBacktraceNoteBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureBacktraceNoteIsMutable();
            this.backtraceNote_.add(byteString);
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396131IkK addCurrentBacktraceBuilder(int i) {
        return (C2396131IkK) getCurrentBacktraceFieldBuilder().addBuilder(i, TombstoneProtos.BacktraceFrame.getDefaultInstance());
    }

    public C2396141IkL addMemoryDumpBuilder(int i) {
        return (C2396141IkL) getMemoryDumpFieldBuilder().addBuilder(i, TombstoneProtos.MemoryDump.getDefaultInstance());
    }

    public C2396091IkG addRegistersBuilder(int i) {
        return (C2396091IkG) getRegistersFieldBuilder().addBuilder(i, TombstoneProtos.Register.getDefaultInstance());
    }

    public C2396121IkJ addUnreadableElfFilesBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureUnreadableElfFilesIsMutable();
            this.unreadableElfFiles_.add(byteString);
            onChanged();
            return this;
        }
        throw null;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396121IkJ clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // X.InterfaceC2394701Ii1
    public TombstoneProtos.BacktraceFrame getCurrentBacktrace(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.currentBacktrace_.get(i);
        }
        return (TombstoneProtos.BacktraceFrame) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394701Ii1
    public InterfaceC2394491Ihg getCurrentBacktraceOrBuilder(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.currentBacktrace_.get(i);
        }
        return (InterfaceC2394491Ihg) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // X.InterfaceC2394701Ii1
    public TombstoneProtos.MemoryDump getMemoryDump(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV3 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.memoryDump_.get(i);
        }
        return (TombstoneProtos.MemoryDump) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394701Ii1
    public InterfaceC2394481Ihf getMemoryDumpOrBuilder(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV3 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.memoryDump_.get(i);
        }
        return (InterfaceC2394481Ihf) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // X.InterfaceC2394701Ii1
    public TombstoneProtos.Register getRegisters(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.registers_.get(i);
        }
        return (TombstoneProtos.Register) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394701Ii1
    public InterfaceC2394711Ii2 getRegistersOrBuilder(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.registers_.get(i);
        }
        return (InterfaceC2394711Ii2) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396121IkJ removeCurrentBacktrace(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureCurrentBacktraceIsMutable();
            this.currentBacktrace_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C2396121IkJ removeMemoryDump(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV3 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureMemoryDumpIsMutable();
            this.memoryDump_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C2396121IkJ removeRegisters(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureRegistersIsMutable();
            this.registers_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396121IkJ setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    public C2396121IkJ addCurrentBacktrace(TombstoneProtos.BacktraceFrame backtraceFrame) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (backtraceFrame != null) {
                ensureCurrentBacktraceIsMutable();
                this.currentBacktrace_.add(backtraceFrame);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(backtraceFrame);
        return this;
    }

    public C2396121IkJ addMemoryDump(TombstoneProtos.MemoryDump memoryDump) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV3 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (memoryDump != null) {
                ensureMemoryDumpIsMutable();
                this.memoryDump_.add(memoryDump);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(memoryDump);
        return this;
    }

    public C2396121IkJ addRegisters(TombstoneProtos.Register register) {
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (register != null) {
                ensureRegistersIsMutable();
                this.registers_.add(register);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(register);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396121IkJ clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396121IkJ mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396121IkJ(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.name_ = "";
        this.registers_ = Collections.emptyList();
        LazyStringList lazyStringList = LazyStringArrayList.EMPTY;
        this.backtraceNote_ = lazyStringList;
        this.unreadableElfFiles_ = lazyStringList;
        this.currentBacktrace_ = Collections.emptyList();
        this.memoryDump_ = Collections.emptyList();
        maybeForceBuilderInitialization();
    }

    public C2396121IkJ addCurrentBacktrace(C2396131IkK c2396131IkK) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureCurrentBacktraceIsMutable();
            this.currentBacktrace_.add(c2396131IkK.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396131IkK.build());
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396121IkJ mergeFrom(Message message) {
        if (message instanceof TombstoneProtos.Thread) {
            mergeFrom((TombstoneProtos.Thread) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C2396121IkJ addMemoryDump(C2396141IkL c2396141IkL) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV3 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureMemoryDumpIsMutable();
            this.memoryDump_.add(c2396141IkL.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396141IkL.build());
        return this;
    }

    public C2396121IkJ addRegisters(C2396091IkG c2396091IkG) {
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureRegistersIsMutable();
            this.registers_.add(c2396091IkG.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396091IkG.build());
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

    public C2396121IkJ mergeFrom(TombstoneProtos.Thread thread) {
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> registersFieldBuilder;
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> currentBacktraceFieldBuilder;
        if (thread == TombstoneProtos.Thread.getDefaultInstance()) {
            return this;
        }
        if (thread.getId() != 0) {
            setId(thread.getId());
        }
        if (!thread.getName().isEmpty()) {
            this.name_ = thread.name_;
            onChanged();
        }
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> memoryDumpFieldBuilder = null;
        if (this.registersBuilder_ == null) {
            if (!thread.registers_.isEmpty()) {
                if (this.registers_.isEmpty()) {
                    this.registers_ = thread.registers_;
                    this.bitField0_ &= -5;
                } else {
                    ensureRegistersIsMutable();
                    this.registers_.addAll(thread.registers_);
                }
                onChanged();
            }
        } else if (!thread.registers_.isEmpty()) {
            if (this.registersBuilder_.isEmpty()) {
                this.registersBuilder_.dispose();
                this.registersBuilder_ = null;
                this.registers_ = thread.registers_;
                this.bitField0_ &= -5;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    registersFieldBuilder = getRegistersFieldBuilder();
                } else {
                    registersFieldBuilder = null;
                }
                this.registersBuilder_ = registersFieldBuilder;
            } else {
                this.registersBuilder_.addAllMessages(thread.registers_);
            }
        }
        if (!thread.backtraceNote_.isEmpty()) {
            if (this.backtraceNote_.isEmpty()) {
                this.backtraceNote_ = thread.backtraceNote_;
                this.bitField0_ &= -9;
            } else {
                ensureBacktraceNoteIsMutable();
                this.backtraceNote_.addAll(thread.backtraceNote_);
            }
            onChanged();
        }
        if (!thread.unreadableElfFiles_.isEmpty()) {
            if (this.unreadableElfFiles_.isEmpty()) {
                this.unreadableElfFiles_ = thread.unreadableElfFiles_;
                this.bitField0_ &= -17;
            } else {
                ensureUnreadableElfFilesIsMutable();
                this.unreadableElfFiles_.addAll(thread.unreadableElfFiles_);
            }
            onChanged();
        }
        if (this.currentBacktraceBuilder_ == null) {
            if (!thread.currentBacktrace_.isEmpty()) {
                if (this.currentBacktrace_.isEmpty()) {
                    this.currentBacktrace_ = thread.currentBacktrace_;
                    this.bitField0_ &= -33;
                } else {
                    ensureCurrentBacktraceIsMutable();
                    this.currentBacktrace_.addAll(thread.currentBacktrace_);
                }
                onChanged();
            }
        } else if (!thread.currentBacktrace_.isEmpty()) {
            if (this.currentBacktraceBuilder_.isEmpty()) {
                this.currentBacktraceBuilder_.dispose();
                this.currentBacktraceBuilder_ = null;
                this.currentBacktrace_ = thread.currentBacktrace_;
                this.bitField0_ &= -33;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    currentBacktraceFieldBuilder = getCurrentBacktraceFieldBuilder();
                } else {
                    currentBacktraceFieldBuilder = null;
                }
                this.currentBacktraceBuilder_ = currentBacktraceFieldBuilder;
            } else {
                this.currentBacktraceBuilder_.addAllMessages(thread.currentBacktrace_);
            }
        }
        if (this.memoryDumpBuilder_ == null) {
            if (!thread.memoryDump_.isEmpty()) {
                if (this.memoryDump_.isEmpty()) {
                    this.memoryDump_ = thread.memoryDump_;
                    this.bitField0_ &= -65;
                } else {
                    ensureMemoryDumpIsMutable();
                    this.memoryDump_.addAll(thread.memoryDump_);
                }
                onChanged();
            }
        } else if (!thread.memoryDump_.isEmpty()) {
            if (this.memoryDumpBuilder_.isEmpty()) {
                this.memoryDumpBuilder_.dispose();
                this.memoryDumpBuilder_ = null;
                this.memoryDump_ = thread.memoryDump_;
                this.bitField0_ &= -65;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    memoryDumpFieldBuilder = getMemoryDumpFieldBuilder();
                }
                this.memoryDumpBuilder_ = memoryDumpFieldBuilder;
            } else {
                this.memoryDumpBuilder_.addAllMessages(thread.memoryDump_);
            }
        }
        if (thread.getTaggedAddrCtrl() != 0) {
            setTaggedAddrCtrl(thread.getTaggedAddrCtrl());
        }
        if (thread.getPacEnabledKeys() != 0) {
            setPacEnabledKeys(thread.getPacEnabledKeys());
        }
        mergeUnknownFields(thread.unknownFields);
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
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
    public /* bridge */ /* synthetic */ Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    public C2396121IkJ setBacktraceNote(int i, String str) {
        if (str != null) {
            ensureBacktraceNoteIsMutable();
            this.backtraceNote_.set(i, (int) str);
            onChanged();
            return this;
        }
        throw null;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        setField(fieldDescriptor, obj);
        return this;
    }

    public C2396121IkJ setUnreadableElfFiles(int i, String str) {
        if (str != null) {
            ensureUnreadableElfFilesIsMutable();
            this.unreadableElfFiles_.set(i, (int) str);
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396121IkJ addCurrentBacktrace(int i, TombstoneProtos.BacktraceFrame backtraceFrame) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (backtraceFrame != null) {
                ensureCurrentBacktraceIsMutable();
                this.currentBacktrace_.add(i, backtraceFrame);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, backtraceFrame);
        return this;
    }

    public C2396121IkJ addMemoryDump(int i, TombstoneProtos.MemoryDump memoryDump) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV3 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (memoryDump != null) {
                ensureMemoryDumpIsMutable();
                this.memoryDump_.add(i, memoryDump);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, memoryDump);
        return this;
    }

    public C2396121IkJ addRegisters(int i, TombstoneProtos.Register register) {
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (register != null) {
                ensureRegistersIsMutable();
                this.registers_.add(i, register);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, register);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396121IkJ addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    public C2396121IkJ setCurrentBacktrace(int i, TombstoneProtos.BacktraceFrame backtraceFrame) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (backtraceFrame != null) {
                ensureCurrentBacktraceIsMutable();
                this.currentBacktrace_.set(i, backtraceFrame);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, backtraceFrame);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396121IkJ setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    public C2396121IkJ setMemoryDump(int i, TombstoneProtos.MemoryDump memoryDump) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV3 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (memoryDump != null) {
                ensureMemoryDumpIsMutable();
                this.memoryDump_.set(i, memoryDump);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, memoryDump);
        return this;
    }

    public C2396121IkJ setRegisters(int i, TombstoneProtos.Register register) {
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (register != null) {
                ensureRegistersIsMutable();
                this.registers_.set(i, register);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, register);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    public C2396121IkJ setCurrentBacktrace(int i, C2396131IkK c2396131IkK) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureCurrentBacktraceIsMutable();
            this.currentBacktrace_.set(i, c2396131IkK.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396131IkK.build());
        return this;
    }

    public C2396121IkJ setMemoryDump(int i, C2396141IkL c2396141IkL) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV3 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureMemoryDumpIsMutable();
            this.memoryDump_.set(i, c2396141IkL.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396141IkL.build());
        return this;
    }

    public C2396121IkJ setRegisters(int i, C2396091IkG c2396091IkG) {
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureRegistersIsMutable();
            this.registers_.set(i, c2396091IkG.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396091IkG.build());
        return this;
    }

    public C2396121IkJ addMemoryDump(int i, C2396141IkL c2396141IkL) {
        RepeatedFieldBuilderV3<TombstoneProtos.MemoryDump, C2396141IkL, InterfaceC2394481Ihf> repeatedFieldBuilderV3 = this.memoryDumpBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureMemoryDumpIsMutable();
            this.memoryDump_.add(i, c2396141IkL.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396141IkL.build());
        return this;
    }

    public C2396121IkJ addRegisters(int i, C2396091IkG c2396091IkG) {
        RepeatedFieldBuilderV3<TombstoneProtos.Register, C2396091IkG, InterfaceC2394711Ii2> repeatedFieldBuilderV3 = this.registersBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureRegistersIsMutable();
            this.registers_.add(i, c2396091IkG.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396091IkG.build());
        return this;
    }

    public C2396121IkJ addCurrentBacktrace(int i, C2396131IkK c2396131IkK) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.currentBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureCurrentBacktraceIsMutable();
            this.currentBacktrace_.add(i, c2396131IkK.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396131IkK.build());
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396121IkJ mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                TombstoneProtos.Thread partialFrom = TombstoneProtos.Thread.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom16", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                TombstoneProtos.Thread thread = (TombstoneProtos.Thread) e.getUnfinishedMessage();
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
    public C2396121IkJ setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
