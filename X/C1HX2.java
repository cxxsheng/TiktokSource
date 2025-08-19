package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.protobuf.model.TimonAction;
import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapField;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.UnknownFieldSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: X.1HX2, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HX2 extends GeneratedMessageV3.Builder<C1HX2> implements InterfaceC19518111Hs {
    public int action_;
    public int bitField0_;
    public boolean isActive_;
    public Object name_;
    public MapField<String, Integer> permissions_;
    public List<Long> timestamps_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return C1HX5.LIZLLL;
    }

    private void maybeForceBuilderInitialization() {
    }

    @Override // X.InterfaceC19518111Hs
    public int getActionValue() {
        return this.action_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return C1HX5.LIZLLL;
    }

    @Override // X.InterfaceC19518111Hs
    public boolean getIsActive() {
        return this.isActive_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    public C1HX2 clearAction() {
        this.action_ = 0;
        onChanged();
        return this;
    }

    public C1HX2 clearIsActive() {
        this.isActive_ = false;
        onChanged();
        return this;
    }

    @Override // X.InterfaceC19518111Hs
    public Map<String, Integer> getPermissions() {
        return getPermissionsMap();
    }

    @Override // X.InterfaceC19518111Hs
    public int getTimestampsCount() {
        return this.timestamps_.size();
    }

    @Override // X.InterfaceC19518111Hs
    public List<Long> getTimestampsList() {
        return Collections.unmodifiableList(this.timestamps_);
    }

    private MapField<String, Integer> internalGetPermissions() {
        MapField<String, Integer> mapField = this.permissions_;
        if (mapField == null) {
            return MapField.emptyMapField(C1HX1.LIZ);
        }
        return mapField;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    public C1HX2 clearName() {
        this.name_ = TimonAction.getDefaultInstance().getName();
        onChanged();
        return this;
    }

    public C1HX2 clearPermissions() {
        internalGetMutablePermissions().getMutableMap().clear();
        return this;
    }

    public C1HX2 clearTimestamps() {
        this.timestamps_ = Collections.emptyList();
        this.bitField0_ &= -3;
        onChanged();
        return this;
    }

    @Override // X.InterfaceC19518111Hs
    public TimonAction.Action getAction() {
        TimonAction.Action actionValueOf = TimonAction.Action.valueOf(this.action_);
        if (actionValueOf == null) {
            return TimonAction.Action.UNRECOGNIZED;
        }
        return actionValueOf;
    }

    public Map<String, Integer> getMutablePermissions() {
        return internalGetMutablePermissions().getMutableMap();
    }

    @Override // X.InterfaceC19518111Hs
    public int getPermissionsCount() {
        return internalGetPermissions().getMap().size();
    }

    @Override // X.InterfaceC19518111Hs
    public Map<String, Integer> getPermissionsMap() {
        return internalGetPermissions().getMap();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = C1HX5.LJ;
        fieldAccessorTable.ensureFieldAccessorsInitialized(TimonAction.class, C1HX2.class);
        return fieldAccessorTable;
    }

    public C1HX2() {
        this.timestamps_ = Collections.emptyList();
        this.name_ = "";
        maybeForceBuilderInitialization();
    }

    private void ensureTimestampsIsMutable() {
        if ((this.bitField0_ & 2) != 2) {
            this.timestamps_ = new ArrayList(this.timestamps_);
            this.bitField0_ |= 2;
        }
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TimonAction build() {
        TimonAction timonActionBuildPartial = buildPartial();
        if (timonActionBuildPartial.isInitialized()) {
            return timonActionBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) timonActionBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public TimonAction getDefaultInstanceForType() {
        return TimonAction.getDefaultInstance();
    }

    @Override // X.InterfaceC19518111Hs
    public String getName() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC19518111Hs
    public ByteString getNameBytes() {
        Object obj = this.name_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.name_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    private MapField<String, Integer> internalGetMutablePermissions() {
        onChanged();
        if (this.permissions_ == null) {
            this.permissions_ = MapField.newMapField(C1HX1.LIZ);
        }
        if (!this.permissions_.isMutable()) {
            this.permissions_ = this.permissions_.copy();
        }
        return this.permissions_;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TimonAction buildPartial() {
        TimonAction timonAction = new TimonAction(this);
        int i = this.bitField0_;
        timonAction.action_ = this.action_;
        if ((i & 2) == 2) {
            this.timestamps_ = Collections.unmodifiableList(this.timestamps_);
            this.bitField0_ &= -3;
        }
        timonAction.timestamps_ = this.timestamps_;
        timonAction.name_ = this.name_;
        timonAction.isActive_ = this.isActive_;
        MapField<String, Integer> mapFieldInternalGetPermissions = internalGetPermissions();
        timonAction.permissions_ = mapFieldInternalGetPermissions;
        mapFieldInternalGetPermissions.makeImmutable();
        timonAction.bitField0_ = 0;
        onBuilt();
        return timonAction;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C1HX2 clear() {
        super.clear();
        this.action_ = 0;
        this.timestamps_ = Collections.emptyList();
        this.bitField0_ &= -3;
        this.name_ = "";
        this.isActive_ = false;
        internalGetMutablePermissions().clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C1HX2 mo29clone() {
        return (C1HX2) super.mo29clone();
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
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C1HX2 setActionValue(int i) {
        this.action_ = i;
        onChanged();
        return this;
    }

    public C1HX2 setIsActive(boolean z) {
        this.isActive_ = z;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    public C1HX2 addAllTimestamps(Iterable<? extends Long> iterable) {
        ensureTimestampsIsMutable();
        AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.timestamps_);
        onChanged();
        return this;
    }

    public C1HX2 addTimestamps(long j) {
        ensureTimestampsIsMutable();
        this.timestamps_.add(Long.valueOf(j));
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

    @Override // X.InterfaceC19518111Hs
    public long getTimestamps(int i) {
        return this.timestamps_.get(i).longValue();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C1HX2 putAllPermissions(Map<String, Integer> map) {
        internalGetMutablePermissions().getMutableMap().putAll(map);
        return this;
    }

    public C1HX2 removePermissions(String str) {
        if (str != null) {
            internalGetMutablePermissions().getMutableMap().remove(str);
            return this;
        }
        throw null;
    }

    public C1HX2 setAction(TimonAction.Action action) {
        if (action != null) {
            this.action_ = action.getNumber();
            onChanged();
            return this;
        }
        throw null;
    }

    public C1HX2 setName(String str) {
        if (str != null) {
            this.name_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C1HX2 setNameBytes(ByteString byteString) {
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

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C1HX2 clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // X.InterfaceC19518111Hs
    public boolean containsPermissions(String str) {
        if (str != null) {
            return internalGetPermissions().getMap().containsKey(str);
        }
        throw null;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public MapField internalGetMapField(int i) {
        if (i == 5) {
            return internalGetPermissions();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid map field number: ");
        sb.append(i);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public MapField internalGetMutableMapField(int i) {
        if (i == 5) {
            return internalGetMutablePermissions();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid map field number: ");
        sb.append(i);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C1HX2 setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    public C1HX2(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.timestamps_ = Collections.emptyList();
        this.name_ = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C1HX2 clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    @Override // X.InterfaceC19518111Hs
    public int getPermissionsOrThrow(String str) {
        if (str != null) {
            Map<String, Integer> map = internalGetPermissions().getMap();
            if (map.containsKey(str)) {
                return map.get(str).intValue();
            }
            throw new IllegalArgumentException();
        }
        throw null;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C1HX2 mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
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
    public C1HX2 mergeFrom(Message message) {
        if (message instanceof TimonAction) {
            mergeFrom((TimonAction) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C1HX2 mergeFrom(TimonAction timonAction) {
        if (timonAction == TimonAction.getDefaultInstance()) {
            return this;
        }
        if (timonAction.action_ != 0) {
            setActionValue(timonAction.getActionValue());
        }
        if (!timonAction.timestamps_.isEmpty()) {
            if (this.timestamps_.isEmpty()) {
                this.timestamps_ = timonAction.timestamps_;
                this.bitField0_ &= -3;
            } else {
                ensureTimestampsIsMutable();
                this.timestamps_.addAll(timonAction.timestamps_);
            }
            onChanged();
        }
        if (!timonAction.getName().isEmpty()) {
            this.name_ = timonAction.name_;
            onChanged();
        }
        if (timonAction.getIsActive()) {
            setIsActive(timonAction.getIsActive());
        }
        internalGetMutablePermissions().mergeFrom(timonAction.internalGetPermissions());
        mergeUnknownFields(timonAction.unknownFields);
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
    public /* bridge */ /* synthetic */ AbstractMessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        setField(fieldDescriptor, obj);
        return this;
    }

    public C1HX2 setTimestamps(int i, long j) {
        ensureTimestampsIsMutable();
        this.timestamps_.set(i, Long.valueOf(j));
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C1HX2 addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // X.InterfaceC19518111Hs
    public int getPermissionsOrDefault(String str, int i) {
        if (str != null) {
            Map<String, Integer> map = internalGetPermissions().getMap();
            if (map.containsKey(str)) {
                return map.get(str).intValue();
            }
            return i;
        }
        throw null;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    public C1HX2 putPermissions(String str, int i) {
        if (str != null) {
            internalGetMutablePermissions().getMutableMap().put(str, Integer.valueOf(i));
            return this;
        }
        throw null;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C1HX2 setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C1HX2 mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                TimonAction partialFrom = TimonAction.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.tim.protobuf.mo.TimonAction$Builder", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                TimonAction timonAction = (TimonAction) e.getUnfinishedMessage();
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
    public C1HX2 setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
