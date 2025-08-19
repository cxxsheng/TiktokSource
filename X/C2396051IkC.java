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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UnknownFieldSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1IkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396051IkC extends GeneratedMessageV3.Builder<C2396051IkC> implements InterfaceC2394691Ii0 {
    public long address_;
    public RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> allocationBacktraceBuilder_;
    public List<TombstoneProtos.BacktraceFrame> allocationBacktrace_;
    public long allocationTid_;
    public int bitField0_;
    public RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> deallocationBacktraceBuilder_;
    public List<TombstoneProtos.BacktraceFrame> deallocationBacktrace_;
    public long deallocationTid_;
    public long size_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return TombstoneProtos.LJIIIIZZ;
    }

    @Override // X.InterfaceC2394691Ii0
    public long getAddress() {
        return this.address_;
    }

    @Override // X.InterfaceC2394691Ii0
    public long getAllocationTid() {
        return this.allocationTid_;
    }

    @Override // X.InterfaceC2394691Ii0
    public long getDeallocationTid() {
        return this.deallocationTid_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return TombstoneProtos.LJIIIIZZ;
    }

    @Override // X.InterfaceC2394691Ii0
    public long getSize() {
        return this.size_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    public C2396051IkC clearAddress() {
        this.address_ = 0L;
        onChanged();
        return this;
    }

    public C2396051IkC clearAllocationTid() {
        this.allocationTid_ = 0L;
        onChanged();
        return this;
    }

    public C2396051IkC clearDeallocationTid() {
        this.deallocationTid_ = 0L;
        onChanged();
        return this;
    }

    public C2396051IkC clearSize() {
        this.size_ = 0L;
        onChanged();
        return this;
    }

    private void maybeForceBuilderInitialization() {
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            getAllocationBacktraceFieldBuilder();
            getDeallocationBacktraceFieldBuilder();
        }
    }

    public C2396131IkK addAllocationBacktraceBuilder() {
        return (C2396131IkK) getAllocationBacktraceFieldBuilder().addBuilder(TombstoneProtos.BacktraceFrame.getDefaultInstance());
    }

    public C2396131IkK addDeallocationBacktraceBuilder() {
        return (C2396131IkK) getDeallocationBacktraceFieldBuilder().addBuilder(TombstoneProtos.BacktraceFrame.getDefaultInstance());
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    public List<C2396131IkK> getAllocationBacktraceBuilderList() {
        return getAllocationBacktraceFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394691Ii0
    public int getAllocationBacktraceCount() {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.allocationBacktrace_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394691Ii0
    public List<TombstoneProtos.BacktraceFrame> getAllocationBacktraceList() {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.allocationBacktrace_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394691Ii0
    public List<? extends InterfaceC2394491Ihg> getAllocationBacktraceOrBuilderList() {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.allocationBacktrace_);
    }

    public List<C2396131IkK> getDeallocationBacktraceBuilderList() {
        return getDeallocationBacktraceFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394691Ii0
    public int getDeallocationBacktraceCount() {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.deallocationBacktrace_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394691Ii0
    public List<TombstoneProtos.BacktraceFrame> getDeallocationBacktraceList() {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.deallocationBacktrace_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394691Ii0
    public List<? extends InterfaceC2394491Ihg> getDeallocationBacktraceOrBuilderList() {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.deallocationBacktrace_);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = TombstoneProtos.LJIIIZ;
        fieldAccessorTable.ensureFieldAccessorsInitialized(TombstoneProtos.HeapObject.class, C2396051IkC.class);
        return fieldAccessorTable;
    }

    private void ensureAllocationBacktraceIsMutable() {
        if ((this.bitField0_ & 8) != 8) {
            this.allocationBacktrace_ = new ArrayList(this.allocationBacktrace_);
            this.bitField0_ |= 8;
        }
    }

    private void ensureDeallocationBacktraceIsMutable() {
        if ((this.bitField0_ & 32) != 32) {
            this.deallocationBacktrace_ = new ArrayList(this.deallocationBacktrace_);
            this.bitField0_ |= 32;
        }
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.HeapObject build() {
        TombstoneProtos.HeapObject heapObjectBuildPartial = buildPartial();
        if (heapObjectBuildPartial.isInitialized()) {
            return heapObjectBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) heapObjectBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    public C2396051IkC clearAllocationBacktrace() {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.allocationBacktrace_ = Collections.emptyList();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    public C2396051IkC clearDeallocationBacktrace() {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.deallocationBacktrace_ = Collections.emptyList();
            this.bitField0_ &= -33;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public TombstoneProtos.HeapObject getDefaultInstanceForType() {
        return TombstoneProtos.HeapObject.getDefaultInstance();
    }

    public C2396051IkC() {
        this.allocationBacktrace_ = Collections.emptyList();
        this.deallocationBacktrace_ = Collections.emptyList();
        maybeForceBuilderInitialization();
    }

    private RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> getAllocationBacktraceFieldBuilder() {
        boolean z;
        if (this.allocationBacktraceBuilder_ == null) {
            List<TombstoneProtos.BacktraceFrame> list = this.allocationBacktrace_;
            if ((this.bitField0_ & 8) == 8) {
                z = true;
            } else {
                z = false;
            }
            this.allocationBacktraceBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.allocationBacktrace_ = null;
        }
        return this.allocationBacktraceBuilder_;
    }

    private RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> getDeallocationBacktraceFieldBuilder() {
        boolean z;
        if (this.deallocationBacktraceBuilder_ == null) {
            List<TombstoneProtos.BacktraceFrame> list = this.deallocationBacktrace_;
            if ((this.bitField0_ & 32) == 32) {
                z = true;
            } else {
                z = false;
            }
            this.deallocationBacktraceBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.deallocationBacktrace_ = null;
        }
        return this.deallocationBacktraceBuilder_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TombstoneProtos.HeapObject buildPartial() {
        TombstoneProtos.HeapObject heapObject = new TombstoneProtos.HeapObject(this);
        int i = this.bitField0_;
        heapObject.address_ = this.address_;
        heapObject.size_ = this.size_;
        heapObject.allocationTid_ = this.allocationTid_;
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if ((i & 8) == 8) {
                this.allocationBacktrace_ = Collections.unmodifiableList(this.allocationBacktrace_);
                this.bitField0_ &= -9;
            }
            heapObject.allocationBacktrace_ = this.allocationBacktrace_;
        } else {
            heapObject.allocationBacktrace_ = repeatedFieldBuilderV3.build();
        }
        heapObject.deallocationTid_ = this.deallocationTid_;
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV32 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV32 == null) {
            if ((this.bitField0_ & 32) == 32) {
                this.deallocationBacktrace_ = Collections.unmodifiableList(this.deallocationBacktrace_);
                this.bitField0_ &= -33;
            }
            heapObject.deallocationBacktrace_ = this.deallocationBacktrace_;
        } else {
            heapObject.deallocationBacktrace_ = repeatedFieldBuilderV32.build();
        }
        heapObject.bitField0_ = 0;
        onBuilt();
        return heapObject;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396051IkC clear() {
        super.clear();
        this.address_ = 0L;
        this.size_ = 0L;
        this.allocationTid_ = 0L;
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.allocationBacktrace_ = Collections.emptyList();
            this.bitField0_ &= -9;
        } else {
            repeatedFieldBuilderV3.clear();
        }
        this.deallocationTid_ = 0L;
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV32 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV32 == null) {
            this.deallocationBacktrace_ = Collections.emptyList();
            this.bitField0_ &= -33;
            return this;
        }
        repeatedFieldBuilderV32.clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396051IkC mo29clone() {
        return (C2396051IkC) super.mo29clone();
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
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396051IkC setAddress(long j) {
        this.address_ = j;
        onChanged();
        return this;
    }

    public C2396051IkC setAllocationTid(long j) {
        this.allocationTid_ = j;
        onChanged();
        return this;
    }

    public C2396051IkC setDeallocationTid(long j) {
        this.deallocationTid_ = j;
        onChanged();
        return this;
    }

    public C2396051IkC setSize(long j) {
        this.size_ = j;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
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

    public C2396131IkK getAllocationBacktraceBuilder(int i) {
        return (C2396131IkK) getAllocationBacktraceFieldBuilder().getBuilder(i);
    }

    public C2396131IkK getDeallocationBacktraceBuilder(int i) {
        return (C2396131IkK) getDeallocationBacktraceFieldBuilder().getBuilder(i);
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

    public C2396051IkC(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.allocationBacktrace_ = Collections.emptyList();
        this.deallocationBacktrace_ = Collections.emptyList();
        maybeForceBuilderInitialization();
    }

    public C2396051IkC addAllAllocationBacktrace(Iterable<? extends TombstoneProtos.BacktraceFrame> iterable) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureAllocationBacktraceIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.allocationBacktrace_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396051IkC addAllDeallocationBacktrace(Iterable<? extends TombstoneProtos.BacktraceFrame> iterable) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureDeallocationBacktraceIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.deallocationBacktrace_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396131IkK addAllocationBacktraceBuilder(int i) {
        return (C2396131IkK) getAllocationBacktraceFieldBuilder().addBuilder(i, TombstoneProtos.BacktraceFrame.getDefaultInstance());
    }

    public C2396131IkK addDeallocationBacktraceBuilder(int i) {
        return (C2396131IkK) getDeallocationBacktraceFieldBuilder().addBuilder(i, TombstoneProtos.BacktraceFrame.getDefaultInstance());
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396051IkC clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // X.InterfaceC2394691Ii0
    public TombstoneProtos.BacktraceFrame getAllocationBacktrace(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.allocationBacktrace_.get(i);
        }
        return (TombstoneProtos.BacktraceFrame) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394691Ii0
    public InterfaceC2394491Ihg getAllocationBacktraceOrBuilder(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.allocationBacktrace_.get(i);
        }
        return (InterfaceC2394491Ihg) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // X.InterfaceC2394691Ii0
    public TombstoneProtos.BacktraceFrame getDeallocationBacktrace(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.deallocationBacktrace_.get(i);
        }
        return (TombstoneProtos.BacktraceFrame) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394691Ii0
    public InterfaceC2394491Ihg getDeallocationBacktraceOrBuilder(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.deallocationBacktrace_.get(i);
        }
        return (InterfaceC2394491Ihg) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396051IkC removeAllocationBacktrace(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureAllocationBacktraceIsMutable();
            this.allocationBacktrace_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C2396051IkC removeDeallocationBacktrace(int i) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureDeallocationBacktraceIsMutable();
            this.deallocationBacktrace_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396051IkC setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    public C2396051IkC addAllocationBacktrace(TombstoneProtos.BacktraceFrame backtraceFrame) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (backtraceFrame != null) {
                ensureAllocationBacktraceIsMutable();
                this.allocationBacktrace_.add(backtraceFrame);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(backtraceFrame);
        return this;
    }

    public C2396051IkC addDeallocationBacktrace(TombstoneProtos.BacktraceFrame backtraceFrame) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (backtraceFrame != null) {
                ensureDeallocationBacktraceIsMutable();
                this.deallocationBacktrace_.add(backtraceFrame);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(backtraceFrame);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396051IkC clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396051IkC mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396051IkC addAllocationBacktrace(C2396131IkK c2396131IkK) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureAllocationBacktraceIsMutable();
            this.allocationBacktrace_.add(c2396131IkK.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396131IkK.build());
        return this;
    }

    public C2396051IkC addDeallocationBacktrace(C2396131IkK c2396131IkK) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureDeallocationBacktraceIsMutable();
            this.deallocationBacktrace_.add(c2396131IkK.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396131IkK.build());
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
    public C2396051IkC mergeFrom(Message message) {
        if (message instanceof TombstoneProtos.HeapObject) {
            mergeFrom((TombstoneProtos.HeapObject) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C2396051IkC mergeFrom(TombstoneProtos.HeapObject heapObject) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> allocationBacktraceFieldBuilder;
        if (heapObject == TombstoneProtos.HeapObject.getDefaultInstance()) {
            return this;
        }
        if (heapObject.getAddress() != 0) {
            setAddress(heapObject.getAddress());
        }
        if (heapObject.getSize() != 0) {
            setSize(heapObject.getSize());
        }
        if (heapObject.getAllocationTid() != 0) {
            setAllocationTid(heapObject.getAllocationTid());
        }
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> deallocationBacktraceFieldBuilder = null;
        if (this.allocationBacktraceBuilder_ == null) {
            if (!heapObject.allocationBacktrace_.isEmpty()) {
                if (this.allocationBacktrace_.isEmpty()) {
                    this.allocationBacktrace_ = heapObject.allocationBacktrace_;
                    this.bitField0_ &= -9;
                } else {
                    ensureAllocationBacktraceIsMutable();
                    this.allocationBacktrace_.addAll(heapObject.allocationBacktrace_);
                }
                onChanged();
            }
        } else if (!heapObject.allocationBacktrace_.isEmpty()) {
            if (this.allocationBacktraceBuilder_.isEmpty()) {
                this.allocationBacktraceBuilder_.dispose();
                this.allocationBacktraceBuilder_ = null;
                this.allocationBacktrace_ = heapObject.allocationBacktrace_;
                this.bitField0_ &= -9;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    allocationBacktraceFieldBuilder = getAllocationBacktraceFieldBuilder();
                } else {
                    allocationBacktraceFieldBuilder = null;
                }
                this.allocationBacktraceBuilder_ = allocationBacktraceFieldBuilder;
            } else {
                this.allocationBacktraceBuilder_.addAllMessages(heapObject.allocationBacktrace_);
            }
        }
        if (heapObject.getDeallocationTid() != 0) {
            setDeallocationTid(heapObject.getDeallocationTid());
        }
        if (this.deallocationBacktraceBuilder_ == null) {
            if (!heapObject.deallocationBacktrace_.isEmpty()) {
                if (this.deallocationBacktrace_.isEmpty()) {
                    this.deallocationBacktrace_ = heapObject.deallocationBacktrace_;
                    this.bitField0_ &= -33;
                } else {
                    ensureDeallocationBacktraceIsMutable();
                    this.deallocationBacktrace_.addAll(heapObject.deallocationBacktrace_);
                }
                onChanged();
            }
        } else if (!heapObject.deallocationBacktrace_.isEmpty()) {
            if (this.deallocationBacktraceBuilder_.isEmpty()) {
                this.deallocationBacktraceBuilder_.dispose();
                this.deallocationBacktraceBuilder_ = null;
                this.deallocationBacktrace_ = heapObject.deallocationBacktrace_;
                this.bitField0_ &= -33;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    deallocationBacktraceFieldBuilder = getDeallocationBacktraceFieldBuilder();
                }
                this.deallocationBacktraceBuilder_ = deallocationBacktraceFieldBuilder;
            } else {
                this.deallocationBacktraceBuilder_.addAllMessages(heapObject.deallocationBacktrace_);
            }
        }
        mergeUnknownFields(heapObject.unknownFields);
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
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
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        setField(fieldDescriptor, obj);
        return this;
    }

    public C2396051IkC addAllocationBacktrace(int i, TombstoneProtos.BacktraceFrame backtraceFrame) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (backtraceFrame != null) {
                ensureAllocationBacktraceIsMutable();
                this.allocationBacktrace_.add(i, backtraceFrame);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, backtraceFrame);
        return this;
    }

    public C2396051IkC addDeallocationBacktrace(int i, TombstoneProtos.BacktraceFrame backtraceFrame) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (backtraceFrame != null) {
                ensureDeallocationBacktraceIsMutable();
                this.deallocationBacktrace_.add(i, backtraceFrame);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, backtraceFrame);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396051IkC addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    public C2396051IkC setAllocationBacktrace(int i, TombstoneProtos.BacktraceFrame backtraceFrame) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (backtraceFrame != null) {
                ensureAllocationBacktraceIsMutable();
                this.allocationBacktrace_.set(i, backtraceFrame);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, backtraceFrame);
        return this;
    }

    public C2396051IkC setDeallocationBacktrace(int i, TombstoneProtos.BacktraceFrame backtraceFrame) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (backtraceFrame != null) {
                ensureDeallocationBacktraceIsMutable();
                this.deallocationBacktrace_.set(i, backtraceFrame);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, backtraceFrame);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396051IkC setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    public C2396051IkC setAllocationBacktrace(int i, C2396131IkK c2396131IkK) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureAllocationBacktraceIsMutable();
            this.allocationBacktrace_.set(i, c2396131IkK.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396131IkK.build());
        return this;
    }

    public C2396051IkC setDeallocationBacktrace(int i, C2396131IkK c2396131IkK) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureDeallocationBacktraceIsMutable();
            this.deallocationBacktrace_.set(i, c2396131IkK.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396131IkK.build());
        return this;
    }

    public C2396051IkC addAllocationBacktrace(int i, C2396131IkK c2396131IkK) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.allocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureAllocationBacktraceIsMutable();
            this.allocationBacktrace_.add(i, c2396131IkK.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396131IkK.build());
        return this;
    }

    public C2396051IkC addDeallocationBacktrace(int i, C2396131IkK c2396131IkK) {
        RepeatedFieldBuilderV3<TombstoneProtos.BacktraceFrame, C2396131IkK, InterfaceC2394491Ihg> repeatedFieldBuilderV3 = this.deallocationBacktraceBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureDeallocationBacktraceIsMutable();
            this.deallocationBacktrace_.add(i, c2396131IkK.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396131IkK.build());
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396051IkC mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                TombstoneProtos.HeapObject partialFrom = TombstoneProtos.HeapObject.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.tom22", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                TombstoneProtos.HeapObject heapObject = (TombstoneProtos.HeapObject) e.getUnfinishedMessage();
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
    public C2396051IkC setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
