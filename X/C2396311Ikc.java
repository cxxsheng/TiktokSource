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

/* renamed from: X.1Ikc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396311Ikc extends GeneratedMessageV3.Builder<C2396311Ikc> implements InterfaceC2394791IiA {
    public Object appName_;
    public Object appScheme_;
    public Object appSigningMD5_;
    public int appType_;
    public long appVersionCode_;
    public int isInstalled_;
    public long longVersionCode_;
    public Object packageName_;
    public Object versionName_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396311Ikc mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396311Ikc setUnknownFields(UnknownFieldSet unknownFieldSet) {
        return this;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return DeviceInfo.LJIIJ;
    }

    private void maybeForceBuilderInitialization() {
    }

    @Override // X.InterfaceC2394791IiA
    public int getAppType() {
        return this.appType_;
    }

    @Override // X.InterfaceC2394791IiA
    public long getAppVersionCode() {
        return this.appVersionCode_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return DeviceInfo.LJIIJ;
    }

    @Override // X.InterfaceC2394791IiA
    public int getIsInstalled() {
        return this.isInstalled_;
    }

    @Override // X.InterfaceC2394791IiA
    public long getLongVersionCode() {
        return this.longVersionCode_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    public C2396311Ikc clearAppType() {
        this.appType_ = 0;
        onChanged();
        return this;
    }

    public C2396311Ikc clearAppVersionCode() {
        this.appVersionCode_ = 0L;
        onChanged();
        return this;
    }

    public C2396311Ikc clearIsInstalled() {
        this.isInstalled_ = 0;
        onChanged();
        return this;
    }

    public C2396311Ikc clearLongVersionCode() {
        this.longVersionCode_ = 0L;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    public C2396311Ikc clearAppName() {
        this.appName_ = DeviceInfo.InstallApp.getDefaultInstance().getAppName();
        onChanged();
        return this;
    }

    public C2396311Ikc clearAppScheme() {
        this.appScheme_ = DeviceInfo.InstallApp.getDefaultInstance().getAppScheme();
        onChanged();
        return this;
    }

    public C2396311Ikc clearAppSigningMD5() {
        this.appSigningMD5_ = DeviceInfo.InstallApp.getDefaultInstance().getAppSigningMD5();
        onChanged();
        return this;
    }

    public C2396311Ikc clearPackageName() {
        this.packageName_ = DeviceInfo.InstallApp.getDefaultInstance().getPackageName();
        onChanged();
        return this;
    }

    public C2396311Ikc clearVersionName() {
        this.versionName_ = DeviceInfo.InstallApp.getDefaultInstance().getVersionName();
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJIIJJI;
        fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceInfo.InstallApp.class, C2396311Ikc.class);
        return fieldAccessorTable;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public DeviceInfo.InstallApp build() {
        DeviceInfo.InstallApp installAppBuildPartial = buildPartial();
        if (installAppBuildPartial.isInitialized()) {
            return installAppBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) installAppBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    @Override // X.InterfaceC2394791IiA
    public String getAppName() {
        Object obj = this.appName_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.appName_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394791IiA
    public ByteString getAppNameBytes() {
        Object obj = this.appName_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.appName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // X.InterfaceC2394791IiA
    public String getAppScheme() {
        Object obj = this.appScheme_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.appScheme_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394791IiA
    public ByteString getAppSchemeBytes() {
        Object obj = this.appScheme_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.appScheme_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // X.InterfaceC2394791IiA
    public String getAppSigningMD5() {
        Object obj = this.appSigningMD5_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.appSigningMD5_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394791IiA
    public ByteString getAppSigningMD5Bytes() {
        Object obj = this.appSigningMD5_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.appSigningMD5_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public DeviceInfo.InstallApp getDefaultInstanceForType() {
        return DeviceInfo.InstallApp.getDefaultInstance();
    }

    @Override // X.InterfaceC2394791IiA
    public String getPackageName() {
        Object obj = this.packageName_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.packageName_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394791IiA
    public ByteString getPackageNameBytes() {
        Object obj = this.packageName_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.packageName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // X.InterfaceC2394791IiA
    public String getVersionName() {
        Object obj = this.versionName_;
        if (!(obj instanceof String)) {
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.versionName_ = stringUtf8;
            return stringUtf8;
        }
        return (String) obj;
    }

    @Override // X.InterfaceC2394791IiA
    public ByteString getVersionNameBytes() {
        Object obj = this.versionName_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.versionName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    public C2396311Ikc() {
        this.packageName_ = "";
        this.versionName_ = "";
        this.appName_ = "";
        this.appSigningMD5_ = "";
        this.appScheme_ = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public DeviceInfo.InstallApp buildPartial() {
        DeviceInfo.InstallApp installApp = new DeviceInfo.InstallApp(this);
        installApp.packageName_ = this.packageName_;
        installApp.versionName_ = this.versionName_;
        installApp.longVersionCode_ = this.longVersionCode_;
        installApp.appVersionCode_ = this.appVersionCode_;
        installApp.appName_ = this.appName_;
        installApp.appType_ = this.appType_;
        installApp.isInstalled_ = this.isInstalled_;
        installApp.appSigningMD5_ = this.appSigningMD5_;
        installApp.appScheme_ = this.appScheme_;
        onBuilt();
        return installApp;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396311Ikc clear() {
        super.clear();
        this.packageName_ = "";
        this.versionName_ = "";
        this.longVersionCode_ = 0L;
        this.appVersionCode_ = 0L;
        this.appName_ = "";
        this.appType_ = 0;
        this.isInstalled_ = 0;
        this.appSigningMD5_ = "";
        this.appScheme_ = "";
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396311Ikc mo29clone() {
        return (C2396311Ikc) super.mo29clone();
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

    public C2396311Ikc setAppType(int i) {
        this.appType_ = i;
        onChanged();
        return this;
    }

    public C2396311Ikc setAppVersionCode(long j) {
        this.appVersionCode_ = j;
        onChanged();
        return this;
    }

    public C2396311Ikc setIsInstalled(int i) {
        this.isInstalled_ = i;
        onChanged();
        return this;
    }

    public C2396311Ikc setLongVersionCode(long j) {
        this.longVersionCode_ = j;
        onChanged();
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
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396311Ikc setAppName(String str) {
        if (str != null) {
            this.appName_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396311Ikc setAppNameBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.appName_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396311Ikc setAppScheme(String str) {
        if (str != null) {
            this.appScheme_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396311Ikc setAppSchemeBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.appScheme_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396311Ikc setAppSigningMD5(String str) {
        if (str != null) {
            this.appSigningMD5_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396311Ikc setAppSigningMD5Bytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.appSigningMD5_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396311Ikc setPackageName(String str) {
        if (str != null) {
            this.packageName_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396311Ikc setPackageNameBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.packageName_ = byteString;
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

    public C2396311Ikc setVersionName(String str) {
        if (str != null) {
            this.versionName_ = str;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396311Ikc setVersionNameBytes(ByteString byteString) {
        if (byteString != null) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.versionName_ = byteString;
            onChanged();
            return this;
        }
        throw null;
    }

    public C2396311Ikc(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.packageName_ = "";
        this.versionName_ = "";
        this.appName_ = "";
        this.appSigningMD5_ = "";
        this.appScheme_ = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396311Ikc clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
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

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396311Ikc clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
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
    public C2396311Ikc mergeFrom(Message message) {
        if (message instanceof DeviceInfo.InstallApp) {
            mergeFrom((DeviceInfo.InstallApp) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C2396311Ikc mergeFrom(DeviceInfo.InstallApp installApp) {
        if (installApp == DeviceInfo.InstallApp.getDefaultInstance()) {
            return this;
        }
        if (!installApp.getPackageName().isEmpty()) {
            this.packageName_ = installApp.packageName_;
            onChanged();
        }
        if (!installApp.getVersionName().isEmpty()) {
            this.versionName_ = installApp.versionName_;
            onChanged();
        }
        if (installApp.getLongVersionCode() != 0) {
            setLongVersionCode(installApp.getLongVersionCode());
        }
        if (installApp.getAppVersionCode() != 0) {
            setAppVersionCode(installApp.getAppVersionCode());
        }
        if (!installApp.getAppName().isEmpty()) {
            this.appName_ = installApp.appName_;
            onChanged();
        }
        if (installApp.getAppType() != 0) {
            setAppType(installApp.getAppType());
        }
        if (installApp.getIsInstalled() != 0) {
            setIsInstalled(installApp.getIsInstalled());
        }
        if (!installApp.getAppSigningMD5().isEmpty()) {
            this.appSigningMD5_ = installApp.appSigningMD5_;
            onChanged();
        }
        if (!installApp.getAppScheme().isEmpty()) {
            this.appScheme_ = installApp.appScheme_;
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
    public C2396311Ikc addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396311Ikc setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396311Ikc mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                DeviceInfo.InstallApp partialFrom = DeviceInfo.InstallApp.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$InstallApp$Builder", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                DeviceInfo.InstallApp installApp = (DeviceInfo.InstallApp) e.getUnfinishedMessage();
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
    public C2396311Ikc setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
