package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.protobuf.model.TimonLog;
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

/* renamed from: X.1HXB, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HXB extends GeneratedMessageV3.Builder<C1HXB> implements InterfaceC19518211Ht {
    public int action_;
    public int apiId_;
    public Object apiName_;
    public int appMode_;
    public int bitField0_;
    public Object bpeaToken_;
    public int count_;
    public int hashToken_;
    public boolean isDowngrade_;
    public MapField<String, String> params_;
    public List<Long> timestamps_;
    public Object topPage_;
    public int type_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return C1HX5.LIZ;
    }

    private void maybeForceBuilderInitialization() {
    }

    @Override // X.InterfaceC19518211Ht
    public int getActionValue() {
        return this.action_;
    }

    @Override // X.InterfaceC19518211Ht
    public int getApiId() {
        return this.apiId_;
    }

    @Override // X.InterfaceC19518211Ht
    public int getAppMode() {
        return this.appMode_;
    }

    @Override // X.InterfaceC19518211Ht
    public int getCount() {
        return this.count_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return C1HX5.LIZ;
    }

    @Override // X.InterfaceC19518211Ht
    public int getHashToken() {
        return this.hashToken_;
    }

    @Override // X.InterfaceC19518211Ht
    public boolean getIsDowngrade() {
        return this.isDowngrade_;
    }

    @Override // X.InterfaceC19518211Ht
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    public C1HXB clearAction() {
        this.action_ = 0;
        onChanged();
        return this;
    }

    public C1HXB clearApiId() {
        this.apiId_ = 0;
        onChanged();
        return this;
    }

    public C1HXB clearAppMode() {
        this.appMode_ = 0;
        onChanged();
        return this;
    }

    public C1HXB clearCount() {
        this.count_ = 0;
        onChanged();
        return this;
    }

    public C1HXB clearHashToken() {
        this.hashToken_ = 0;
        onChanged();
        return this;
    }

    public C1HXB clearIsDowngrade() {
        this.isDowngrade_ = false;
        onChanged();
        return this;
    }

    public C1HXB clearType() {
        this.type_ = 0;
        onChanged();
        return this;
    }

    @Override // X.InterfaceC19518211Ht
    public Map<String, String> getParams() {
        return getParamsMap();
    }

    @Override // X.InterfaceC19518211Ht
    public int getTimestampsCount() {
        return this.timestamps_.size();
    }

    @Override // X.InterfaceC19518211Ht
    public List<Long> getTimestampsList() {
        return Collections.unmodifiableList(this.timestamps_);
    }

    private MapField<String, String> internalGetParams() {
        MapField<String, String> mapField = this.params_;
        if (mapField == null) {
            return MapField.emptyMapField(C1HX7.LIZ);
        }
        return mapField;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    public C1HXB clearApiName() {
        this.apiName_ = TimonLog.getDefaultInstance().getApiName();
        onChanged();
        return this;
    }

    public C1HXB clearBpeaToken() {
        this.bpeaToken_ = TimonLog.getDefaultInstance().getBpeaToken();
        onChanged();
        return this;
    }

    public C1HXB clearParams() {
        internalGetMutableParams().getMutableMap().clear();
        return this;
    }

    public C1HXB clearTimestamps() {
        this.timestamps_ = Collections.emptyList();
        this.bitField0_ &= -3;
        onChanged();
        return this;
    }

    public C1HXB clearTopPage() {
        this.topPage_ = TimonLog.getDefaultInstance().getTopPage();
        onChanged();
        return this;
    }

    @Override // X.InterfaceC19518211Ht
    public TimonLog.Action getAction() {
        TimonLog.Action actionValueOf = TimonLog.Action.valueOf(this.action_);
        if (actionValueOf == null) {
            return TimonLog.Action.UNRECOGNIZED;
        }
        return actionValueOf;
    }

    public Map<String, String> getMutableParams() {
        return internalGetMutableParams().getMutableMap();
    }

    @Override // X.InterfaceC19518211Ht
    public int getParamsCount() {
        return internalGetParams().getMap().size();
    }

    @Override // X.InterfaceC19518211Ht
    public Map<String, String> getParamsMap() {
        return internalGetParams().getMap();
    }

    @Override // X.InterfaceC19518211Ht
    public TimonLog.LogType getType() {
        TimonLog.LogType logTypeValueOf = TimonLog.LogType.valueOf(this.type_);
        if (logTypeValueOf == null) {
            return TimonLog.LogType.UNRECOGNIZED;
        }
        return logTypeValueOf;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = C1HX5.LIZIZ;
        fieldAccessorTable.ensureFieldAccessorsInitialized(TimonLog.class, C1HXB.class);
        return fieldAccessorTable;
    }

    private void ensureTimestampsIsMutable() {
        if ((this.bitField0_ & 2) != 2) {
            this.timestamps_ = new ArrayList(this.timestamps_);
            this.bitField0_ |= 2;
        }
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TimonLog build() {
        TimonLog timonLogBuildPartial = buildPartial();
        if (timonLogBuildPartial.isInitialized()) {
            return timonLogBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) timonLogBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    @Override // X.InterfaceC19518211Ht
    public String getApiName() {
        Object obj = this.apiName_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.apiName_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC19518211Ht
    public ByteString getApiNameBytes() {
        Object obj = this.apiName_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.apiName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // X.InterfaceC19518211Ht
    public String getBpeaToken() {
        Object obj = this.bpeaToken_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.bpeaToken_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC19518211Ht
    public ByteString getBpeaTokenBytes() {
        Object obj = this.bpeaToken_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.bpeaToken_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public TimonLog getDefaultInstanceForType() {
        return TimonLog.getDefaultInstance();
    }

    @Override // X.InterfaceC19518211Ht
    public String getTopPage() {
        Object obj = this.topPage_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.topPage_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC19518211Ht
    public ByteString getTopPageBytes() {
        Object obj = this.topPage_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.topPage_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    public C1HXB() {
        this.timestamps_ = Collections.emptyList();
        this.apiName_ = "";
        this.bpeaToken_ = "";
        this.action_ = 0;
        this.topPage_ = "";
        maybeForceBuilderInitialization();
    }

    private MapField<String, String> internalGetMutableParams() {
        onChanged();
        if (this.params_ == null) {
            this.params_ = MapField.newMapField(C1HX7.LIZ);
        }
        if (!this.params_.isMutable()) {
            this.params_ = this.params_.copy();
        }
        return this.params_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public TimonLog buildPartial() {
        TimonLog timonLog = new TimonLog(this);
        int i = this.bitField0_;
        timonLog.type_ = this.type_;
        if ((i & 2) == 2) {
            this.timestamps_ = Collections.unmodifiableList(this.timestamps_);
            this.bitField0_ &= -3;
        }
        timonLog.timestamps_ = this.timestamps_;
        timonLog.apiId_ = this.apiId_;
        timonLog.apiName_ = this.apiName_;
        timonLog.bpeaToken_ = this.bpeaToken_;
        timonLog.isDowngrade_ = this.isDowngrade_;
        MapField<String, String> mapFieldInternalGetParams = internalGetParams();
        timonLog.params_ = mapFieldInternalGetParams;
        mapFieldInternalGetParams.makeImmutable();
        timonLog.count_ = this.count_;
        timonLog.action_ = this.action_;
        timonLog.topPage_ = this.topPage_;
        timonLog.appMode_ = this.appMode_;
        timonLog.hashToken_ = this.hashToken_;
        timonLog.bitField0_ = 0;
        onBuilt();
        return timonLog;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C1HXB clear() {
        super.clear();
        this.type_ = 0;
        this.timestamps_ = Collections.emptyList();
        this.bitField0_ &= -3;
        this.apiId_ = 0;
        this.apiName_ = "";
        this.bpeaToken_ = "";
        this.isDowngrade_ = false;
        internalGetMutableParams().clear();
        this.count_ = 0;
        this.action_ = 0;
        this.topPage_ = "";
        this.appMode_ = 0;
        this.hashToken_ = 0;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C1HXB mo29clone() {
        return (C1HXB) super.mo29clone();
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

    public C1HXB setActionValue(int i) {
        this.action_ = i;
        onChanged();
        return this;
    }

    public C1HXB setApiId(int i) {
        this.apiId_ = i;
        onChanged();
        return this;
    }

    public C1HXB setAppMode(int i) {
        this.appMode_ = i;
        onChanged();
        return this;
    }

    public C1HXB setCount(int i) {
        this.count_ = i;
        onChanged();
        return this;
    }

    public C1HXB setHashToken(int i) {
        this.hashToken_ = i;
        onChanged();
        return this;
    }

    public C1HXB setIsDowngrade(boolean z) {
        this.isDowngrade_ = z;
        onChanged();
        return this;
    }

    public C1HXB setTypeValue(int i) {
        this.type_ = i;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    public C1HXB addAllTimestamps(Iterable<? extends Long> iterable) {
        ensureTimestampsIsMutable();
        AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.timestamps_);
        onChanged();
        return this;
    }

    public C1HXB addTimestamps(long j) {
        ensureTimestampsIsMutable();
        this.timestamps_.add(Long.valueOf(j));
        onChanged();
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

    @Override // X.InterfaceC19518211Ht
    public long getTimestamps(int i) {
        return this.timestamps_.get(i).longValue();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C1HXB putAllParams(Map<String, String> map) {
        internalGetMutableParams().getMutableMap().putAll(map);
        return this;
    }

    public C1HXB removeParams(String str) {
        if (str != null) {
            internalGetMutableParams().getMutableMap().remove(str);
            return this;
        }
        throw null;
    }

    public C1HXB setAction(TimonLog.Action action) {
        if (action != null) {
            this.action_ = action.getNumber();
            onChanged();
            return this;
        }
        throw null;
    }

    public C1HXB setApiName(String str) {
        if (str != null) {
            this.apiName_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C1HXB setApiNameBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.apiName_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C1HXB setBpeaToken(String str) {
        if (str != null) {
            this.bpeaToken_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C1HXB setBpeaTokenBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.bpeaToken_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C1HXB setTopPage(String str) {
        if (str != null) {
            this.topPage_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C1HXB setTopPageBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.topPage_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C1HXB setType(TimonLog.LogType logType) {
        if (logType != null) {
            this.type_ = logType.getNumber();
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

    public C1HXB(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.timestamps_ = Collections.emptyList();
        this.apiName_ = "";
        this.bpeaToken_ = "";
        this.action_ = 0;
        this.topPage_ = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C1HXB clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // X.InterfaceC19518211Ht
    public boolean containsParams(String str) {
        if (str != null) {
            return internalGetParams().getMap().containsKey(str);
        }
        throw null;
    }

    @Override // X.InterfaceC19518211Ht
    public String getParamsOrThrow(String str) {
        if (str != null) {
            Map<String, String> map = internalGetParams().getMap();
            if (map.containsKey(str)) {
                return map.get(str);
            }
            throw new IllegalArgumentException();
        }
        throw null;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public MapField internalGetMapField(int i) {
        if (i == 7) {
            return internalGetParams();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid map field number: ");
        sb.append(i);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public MapField internalGetMutableMapField(int i) {
        if (i == 7) {
            return internalGetMutableParams();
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
    public final C1HXB setUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.setUnknownFieldsProto3(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C1HXB clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C1HXB mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        super.mergeUnknownFields(unknownFieldSet);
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
    public C1HXB mergeFrom(Message message) {
        if (message instanceof TimonLog) {
            mergeFrom((TimonLog) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C1HXB mergeFrom(TimonLog timonLog) {
        if (timonLog == TimonLog.getDefaultInstance()) {
            return this;
        }
        if (timonLog.type_ != 0) {
            setTypeValue(timonLog.getTypeValue());
        }
        if (!timonLog.timestamps_.isEmpty()) {
            if (this.timestamps_.isEmpty()) {
                this.timestamps_ = timonLog.timestamps_;
                this.bitField0_ &= -3;
            } else {
                ensureTimestampsIsMutable();
                this.timestamps_.addAll(timonLog.timestamps_);
            }
            onChanged();
        }
        if (timonLog.getApiId() != 0) {
            setApiId(timonLog.getApiId());
        }
        if (!timonLog.getApiName().isEmpty()) {
            this.apiName_ = timonLog.apiName_;
            onChanged();
        }
        if (!timonLog.getBpeaToken().isEmpty()) {
            this.bpeaToken_ = timonLog.bpeaToken_;
            onChanged();
        }
        if (timonLog.getIsDowngrade()) {
            setIsDowngrade(timonLog.getIsDowngrade());
        }
        internalGetMutableParams().mergeFrom(timonLog.internalGetParams());
        if (timonLog.getCount() != 0) {
            setCount(timonLog.getCount());
        }
        if (timonLog.action_ != 0) {
            setActionValue(timonLog.getActionValue());
        }
        if (!timonLog.getTopPage().isEmpty()) {
            this.topPage_ = timonLog.topPage_;
            onChanged();
        }
        if (timonLog.getAppMode() != 0) {
            setAppMode(timonLog.getAppMode());
        }
        if (timonLog.getHashToken() != 0) {
            setHashToken(timonLog.getHashToken());
        }
        mergeUnknownFields(timonLog.unknownFields);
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

    public C1HXB setTimestamps(int i, long j) {
        ensureTimestampsIsMutable();
        this.timestamps_.set(i, Long.valueOf(j));
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C1HXB addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // X.InterfaceC19518211Ht
    public String getParamsOrDefault(String str, String str2) {
        if (str != null) {
            Map<String, String> map = internalGetParams().getMap();
            if (map.containsKey(str)) {
                return map.get(str);
            }
            return str2;
        }
        throw null;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    public C1HXB putParams(String str, String str2) {
        if (str != null && str2 != null) {
            internalGetMutableParams().getMutableMap().put(str, str2);
            return this;
        }
        throw null;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C1HXB setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C1HXB mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                TimonLog partialFrom = TimonLog.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.tim.protobuf.mo.TimonLog$Builder", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                TimonLog timonLog = (TimonLog) e.getUnfinishedMessage();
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
    public C1HXB setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
