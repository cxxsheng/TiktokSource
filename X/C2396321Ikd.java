package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.usergrowth.data.deviceinfo.DeviceInfo;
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

/* renamed from: X.1Ikd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396321Ikd extends GeneratedMessageV3.Builder<C2396321Ikd> implements InterfaceC2394581Ihp {
    public long currentX_;
    public Object iconLocation_;
    public Object launcherName_;
    public Object referrer_;
    public long width_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396321Ikd mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396321Ikd setUnknownFields(UnknownFieldSet unknownFieldSet) {
        return this;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return DeviceInfo.LJIILLIIL;
    }

    private void maybeForceBuilderInitialization() {
    }

    @Override // X.InterfaceC2394581Ihp
    public long getCurrentX() {
        return this.currentX_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return DeviceInfo.LJIILLIIL;
    }

    @Override // X.InterfaceC2394581Ihp
    public long getWidth() {
        return this.width_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    public C2396321Ikd clearCurrentX() {
        this.currentX_ = 0L;
        onChanged();
        return this;
    }

    public C2396321Ikd clearWidth() {
        this.width_ = 0L;
        onChanged();
        return this;
    }

    public C2396321Ikd() {
        this.launcherName_ = "";
        this.iconLocation_ = "";
        this.referrer_ = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    public C2396321Ikd clearIconLocation() {
        this.iconLocation_ = DeviceInfo.AppIconLocation.getDefaultInstance().getIconLocation();
        onChanged();
        return this;
    }

    public C2396321Ikd clearLauncherName() {
        this.launcherName_ = DeviceInfo.AppIconLocation.getDefaultInstance().getLauncherName();
        onChanged();
        return this;
    }

    public C2396321Ikd clearReferrer() {
        this.referrer_ = DeviceInfo.AppIconLocation.getDefaultInstance().getReferrer();
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJIIZILJ;
        fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceInfo.AppIconLocation.class, C2396321Ikd.class);
        return fieldAccessorTable;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public DeviceInfo.AppIconLocation build() {
        DeviceInfo.AppIconLocation appIconLocationBuildPartial = buildPartial();
        if (appIconLocationBuildPartial.isInitialized()) {
            return appIconLocationBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) appIconLocationBuildPartial);
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public DeviceInfo.AppIconLocation buildPartial() {
        DeviceInfo.AppIconLocation appIconLocation = new DeviceInfo.AppIconLocation(this);
        appIconLocation.launcherName_ = this.launcherName_;
        appIconLocation.iconLocation_ = this.iconLocation_;
        appIconLocation.currentX_ = this.currentX_;
        appIconLocation.width_ = this.width_;
        appIconLocation.referrer_ = this.referrer_;
        onBuilt();
        return appIconLocation;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public DeviceInfo.AppIconLocation getDefaultInstanceForType() {
        return DeviceInfo.AppIconLocation.getDefaultInstance();
    }

    @Override // X.InterfaceC2394581Ihp
    public String getIconLocation() {
        Object obj = this.iconLocation_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.iconLocation_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394581Ihp
    public ByteString getIconLocationBytes() {
        Object obj = this.iconLocation_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.iconLocation_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // X.InterfaceC2394581Ihp
    public String getLauncherName() {
        Object obj = this.launcherName_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.launcherName_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394581Ihp
    public ByteString getLauncherNameBytes() {
        Object obj = this.launcherName_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.launcherName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // X.InterfaceC2394581Ihp
    public String getReferrer() {
        Object obj = this.referrer_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.referrer_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394581Ihp
    public ByteString getReferrerBytes() {
        Object obj = this.referrer_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.referrer_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396321Ikd clear() {
        super.clear();
        this.launcherName_ = "";
        this.iconLocation_ = "";
        this.currentX_ = 0L;
        this.width_ = 0L;
        this.referrer_ = "";
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396321Ikd mo29clone() {
        return (C2396321Ikd) super.mo29clone();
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

    public C2396321Ikd setCurrentX(long j) {
        this.currentX_ = j;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396321Ikd setWidth(long j) {
        this.width_ = j;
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

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396321Ikd setIconLocation(String str) {
        if (str != null) {
            this.iconLocation_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396321Ikd setIconLocationBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.iconLocation_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396321Ikd setLauncherName(String str) {
        if (str != null) {
            this.launcherName_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396321Ikd setLauncherNameBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.launcherName_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396321Ikd setReferrer(String str) {
        if (str != null) {
            this.referrer_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396321Ikd setReferrerBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.referrer_ = byteString;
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

    public C2396321Ikd(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.launcherName_ = "";
        this.iconLocation_ = "";
        this.referrer_ = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396321Ikd clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396321Ikd clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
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
    public C2396321Ikd mergeFrom(Message message) {
        if (message instanceof DeviceInfo.AppIconLocation) {
            mergeFrom((DeviceInfo.AppIconLocation) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C2396321Ikd mergeFrom(DeviceInfo.AppIconLocation appIconLocation) {
        if (appIconLocation == DeviceInfo.AppIconLocation.getDefaultInstance()) {
            return this;
        }
        if (!appIconLocation.getLauncherName().isEmpty()) {
            this.launcherName_ = appIconLocation.launcherName_;
            onChanged();
        }
        if (!appIconLocation.getIconLocation().isEmpty()) {
            this.iconLocation_ = appIconLocation.iconLocation_;
            onChanged();
        }
        if (appIconLocation.getCurrentX() != 0) {
            setCurrentX(appIconLocation.getCurrentX());
        }
        if (appIconLocation.getWidth() != 0) {
            setWidth(appIconLocation.getWidth());
        }
        if (!appIconLocation.getReferrer().isEmpty()) {
            this.referrer_ = appIconLocation.referrer_;
            onChanged();
        }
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

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396321Ikd addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396321Ikd setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396321Ikd mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                DeviceInfo.AppIconLocation partialFrom = DeviceInfo.AppIconLocation.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$AppIconLocation$Builder", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                DeviceInfo.AppIconLocation appIconLocation = (DeviceInfo.AppIconLocation) e.getUnfinishedMessage();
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
    public C2396321Ikd setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
