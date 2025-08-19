package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.usergrowth.data.deviceinfo.DeviceInfo;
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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UnknownFieldSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1Ikb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396301Ikb extends GeneratedMessageV3.Builder<C2396301Ikb> implements InterfaceC2394881IiJ {
    public SingleFieldBuilderV3<DeviceInfo.AppIconLocation, C2396321Ikd, InterfaceC2394581Ihp> appIconLocationBuilder_;
    public DeviceInfo.AppIconLocation appIconLocation_;
    public RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> appListBuilder_;
    public SingleFieldBuilderV3<DeviceInfo.AppListNotUploadReason, C2396371Iki, InterfaceC2394621Iht> appListNotUploadReasonBuilder_;
    public DeviceInfo.AppListNotUploadReason appListNotUploadReason_;
    public SingleFieldBuilderV3<DeviceInfo.AppListUploadType, C2396381Ikj, InterfaceC2394631Ihu> appListUploadTypeBuilder_;
    public DeviceInfo.AppListUploadType appListUploadType_;
    public List<DeviceInfo.InstallApp> appList_;
    public RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> appLocationInfoListBuilder_;
    public List<DeviceInfo.AppLocationInfo> appLocationInfoList_;
    public SingleFieldBuilderV3<DeviceInfo.AudioInfo, C2396361Ikh, InterfaceC2394601Ihr> audioInfoBuilder_;
    public DeviceInfo.AudioInfo audioInfo_;
    public int bitField0_;
    public RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> deviceUuidListBuilder_;
    public List<DeviceInfo.DeviceUuid> deviceUuidList_;
    public SingleFieldBuilderV3<DeviceInfo.Font, C2396341Ikf, InterfaceC2394551Ihm> fontBuilder_;
    public SingleFieldBuilderV3<DeviceInfo.FontInfo, C2396331Ike, InterfaceC2394541Ihl> fontInfoBuilder_;
    public DeviceInfo.FontInfo fontInfo_;
    public DeviceInfo.Font font_;
    public SingleFieldBuilderV3<DeviceInfo.ModelInfo, C2396281IkZ, InterfaceC2394721Ii3> modelInfoBuilder_;
    public DeviceInfo.ModelInfo modelInfo_;
    public RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> networkTypesBuilder_;
    public List<DeviceInfo.NetworkType> networkTypes_;
    public RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> preinstallFileListBuilder_;
    public List<DeviceInfo.PreinstallFile> preinstallFileList_;
    public SingleFieldBuilderV3<DeviceInfo.PreinstallPath, C2396291Ika, InterfaceC2394651Ihw> preinstallPathBuilder_;
    public DeviceInfo.PreinstallPath preinstallPath_;
    public RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> recentAppListBuilder_;
    public List<DeviceInfo.RecentApp> recentAppList_;
    public RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> simSerialBuilder_;
    public List<DeviceInfo.SimSerial> simSerial_;
    public SingleFieldBuilderV3<DeviceInfo.Theme, C2396351Ikg, InterfaceC2394641Ihv> themeBuilder_;
    public DeviceInfo.Theme theme_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396301Ikb mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396301Ikb setUnknownFields(UnknownFieldSet unknownFieldSet) {
        return this;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return DeviceInfo.LJIL;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return DeviceInfo.LJIL;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    public C2396231IkU addAppLocationInfoListBuilder() {
        return (C2396231IkU) getAppLocationInfoListFieldBuilder().addBuilder(DeviceInfo.AppLocationInfo.getDefaultInstance());
    }

    public C2396271IkY addDeviceUuidListBuilder() {
        return (C2396271IkY) getDeviceUuidListFieldBuilder().addBuilder(DeviceInfo.DeviceUuid.getDefaultInstance());
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    public C2396301Ikb clearAppIconLocation() {
        if (this.appIconLocationBuilder_ == null) {
            this.appIconLocation_ = null;
            onChanged();
            return this;
        }
        this.appIconLocation_ = null;
        this.appIconLocationBuilder_ = null;
        return this;
    }

    public C2396301Ikb clearAppListNotUploadReason() {
        if (this.appListNotUploadReasonBuilder_ == null) {
            this.appListNotUploadReason_ = null;
            onChanged();
            return this;
        }
        this.appListNotUploadReason_ = null;
        this.appListNotUploadReasonBuilder_ = null;
        return this;
    }

    public C2396301Ikb clearAppListUploadType() {
        if (this.appListUploadTypeBuilder_ == null) {
            this.appListUploadType_ = null;
            onChanged();
            return this;
        }
        this.appListUploadType_ = null;
        this.appListUploadTypeBuilder_ = null;
        return this;
    }

    public C2396301Ikb clearAudioInfo() {
        if (this.audioInfoBuilder_ == null) {
            this.audioInfo_ = null;
            onChanged();
            return this;
        }
        this.audioInfo_ = null;
        this.audioInfoBuilder_ = null;
        return this;
    }

    public C2396301Ikb clearFont() {
        if (this.fontBuilder_ == null) {
            this.font_ = null;
            onChanged();
            return this;
        }
        this.font_ = null;
        this.fontBuilder_ = null;
        return this;
    }

    public C2396301Ikb clearFontInfo() {
        if (this.fontInfoBuilder_ == null) {
            this.fontInfo_ = null;
            onChanged();
            return this;
        }
        this.fontInfo_ = null;
        this.fontInfoBuilder_ = null;
        return this;
    }

    public C2396301Ikb clearModelInfo() {
        if (this.modelInfoBuilder_ == null) {
            this.modelInfo_ = null;
            onChanged();
            return this;
        }
        this.modelInfo_ = null;
        this.modelInfoBuilder_ = null;
        return this;
    }

    public C2396301Ikb clearPreinstallPath() {
        if (this.preinstallPathBuilder_ == null) {
            this.preinstallPath_ = null;
            onChanged();
            return this;
        }
        this.preinstallPath_ = null;
        this.preinstallPathBuilder_ = null;
        return this;
    }

    public C2396301Ikb clearTheme() {
        if (this.themeBuilder_ == null) {
            this.theme_ = null;
            onChanged();
            return this;
        }
        this.theme_ = null;
        this.themeBuilder_ = null;
        return this;
    }

    public C2396321Ikd getAppIconLocationBuilder() {
        onChanged();
        return (C2396321Ikd) getAppIconLocationFieldBuilder().getBuilder();
    }

    public List<C2396311Ikc> getAppListBuilderList() {
        return getAppListFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394881IiJ
    public int getAppListCount() {
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV3 = this.appListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.appList_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394881IiJ
    public List<DeviceInfo.InstallApp> getAppListList() {
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV3 = this.appListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.appList_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    public C2396371Iki getAppListNotUploadReasonBuilder() {
        onChanged();
        return (C2396371Iki) getAppListNotUploadReasonFieldBuilder().getBuilder();
    }

    @Override // X.InterfaceC2394881IiJ
    public List<? extends InterfaceC2394791IiA> getAppListOrBuilderList() {
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV3 = this.appListBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.appList_);
    }

    public C2396381Ikj getAppListUploadTypeBuilder() {
        onChanged();
        return (C2396381Ikj) getAppListUploadTypeFieldBuilder().getBuilder();
    }

    public List<C2396231IkU> getAppLocationInfoListBuilderList() {
        return getAppLocationInfoListFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394881IiJ
    public int getAppLocationInfoListCount() {
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV3 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.appLocationInfoList_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394881IiJ
    public List<DeviceInfo.AppLocationInfo> getAppLocationInfoListList() {
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV3 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.appLocationInfoList_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394881IiJ
    public List<? extends InterfaceC2394591Ihq> getAppLocationInfoListOrBuilderList() {
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV3 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.appLocationInfoList_);
    }

    public C2396361Ikh getAudioInfoBuilder() {
        onChanged();
        return (C2396361Ikh) getAudioInfoFieldBuilder().getBuilder();
    }

    public List<C2396271IkY> getDeviceUuidListBuilderList() {
        return getDeviceUuidListFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394881IiJ
    public int getDeviceUuidListCount() {
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV3 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.deviceUuidList_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394881IiJ
    public List<DeviceInfo.DeviceUuid> getDeviceUuidListList() {
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV3 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.deviceUuidList_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394881IiJ
    public List<? extends InterfaceC2394611Ihs> getDeviceUuidListOrBuilderList() {
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV3 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.deviceUuidList_);
    }

    public C2396341Ikf getFontBuilder() {
        onChanged();
        return (C2396341Ikf) getFontFieldBuilder().getBuilder();
    }

    public C2396331Ike getFontInfoBuilder() {
        onChanged();
        return (C2396331Ike) getFontInfoFieldBuilder().getBuilder();
    }

    public C2396281IkZ getModelInfoBuilder() {
        onChanged();
        return (C2396281IkZ) getModelInfoFieldBuilder().getBuilder();
    }

    public List<C2396241IkV> getNetworkTypesBuilderList() {
        return getNetworkTypesFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394881IiJ
    public int getNetworkTypesCount() {
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV3 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.networkTypes_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394881IiJ
    public List<DeviceInfo.NetworkType> getNetworkTypesList() {
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV3 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.networkTypes_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394881IiJ
    public List<? extends InterfaceC2394561Ihn> getNetworkTypesOrBuilderList() {
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV3 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.networkTypes_);
    }

    public List<C2396251IkW> getPreinstallFileListBuilderList() {
        return getPreinstallFileListFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394881IiJ
    public int getPreinstallFileListCount() {
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV3 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.preinstallFileList_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394881IiJ
    public List<DeviceInfo.PreinstallFile> getPreinstallFileListList() {
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV3 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.preinstallFileList_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394881IiJ
    public List<? extends InterfaceC2394661Ihx> getPreinstallFileListOrBuilderList() {
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV3 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.preinstallFileList_);
    }

    public C2396291Ika getPreinstallPathBuilder() {
        onChanged();
        return (C2396291Ika) getPreinstallPathFieldBuilder().getBuilder();
    }

    public List<C2396261IkX> getRecentAppListBuilderList() {
        return getRecentAppListFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394881IiJ
    public int getRecentAppListCount() {
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV3 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.recentAppList_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394881IiJ
    public List<DeviceInfo.RecentApp> getRecentAppListList() {
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV3 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.recentAppList_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394881IiJ
    public List<? extends InterfaceC2394681Ihz> getRecentAppListOrBuilderList() {
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV3 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.recentAppList_);
    }

    public List<C2396221IkT> getSimSerialBuilderList() {
        return getSimSerialFieldBuilder().getBuilderList();
    }

    @Override // X.InterfaceC2394881IiJ
    public int getSimSerialCount() {
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.simSerial_.size();
        }
        return repeatedFieldBuilderV3.getCount();
    }

    @Override // X.InterfaceC2394881IiJ
    public List<DeviceInfo.SimSerial> getSimSerialList() {
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return Collections.unmodifiableList(this.simSerial_);
        }
        return repeatedFieldBuilderV3.getMessageList();
    }

    @Override // X.InterfaceC2394881IiJ
    public List<? extends InterfaceC2394671Ihy> getSimSerialOrBuilderList() {
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 != null) {
            return repeatedFieldBuilderV3.getMessageOrBuilderList();
        }
        return Collections.unmodifiableList(this.simSerial_);
    }

    public C2396351Ikg getThemeBuilder() {
        onChanged();
        return (C2396351Ikg) getThemeFieldBuilder().getBuilder();
    }

    @Override // X.InterfaceC2394881IiJ
    public boolean hasAppIconLocation() {
        if (this.appIconLocationBuilder_ == null && this.appIconLocation_ == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2394881IiJ
    public boolean hasAppListNotUploadReason() {
        if (this.appListNotUploadReasonBuilder_ == null && this.appListNotUploadReason_ == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2394881IiJ
    public boolean hasAppListUploadType() {
        if (this.appListUploadTypeBuilder_ == null && this.appListUploadType_ == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2394881IiJ
    public boolean hasAudioInfo() {
        if (this.audioInfoBuilder_ == null && this.audioInfo_ == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2394881IiJ
    public boolean hasFont() {
        if (this.fontBuilder_ == null && this.font_ == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2394881IiJ
    public boolean hasFontInfo() {
        if (this.fontInfoBuilder_ == null && this.fontInfo_ == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2394881IiJ
    public boolean hasModelInfo() {
        if (this.modelInfoBuilder_ == null && this.modelInfo_ == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2394881IiJ
    public boolean hasPreinstallPath() {
        if (this.preinstallPathBuilder_ == null && this.preinstallPath_ == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2394881IiJ
    public boolean hasTheme() {
        if (this.themeBuilder_ == null && this.theme_ == null) {
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJJ;
        fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceInfo.RestartUploadInfo.class, C2396301Ikb.class);
        return fieldAccessorTable;
    }

    private void ensureAppListIsMutable() {
        if ((this.bitField0_ & 2) != 2) {
            this.appList_ = new ArrayList(this.appList_);
            this.bitField0_ |= 2;
        }
    }

    private void ensureAppLocationInfoListIsMutable() {
        if ((this.bitField0_ & 4096) != 4096) {
            this.appLocationInfoList_ = new ArrayList(this.appLocationInfoList_);
            this.bitField0_ |= 4096;
        }
    }

    private void ensureDeviceUuidListIsMutable() {
        if ((this.bitField0_ & 2048) != 2048) {
            this.deviceUuidList_ = new ArrayList(this.deviceUuidList_);
            this.bitField0_ |= 2048;
        }
    }

    private void ensureNetworkTypesIsMutable() {
        if ((this.bitField0_ & 8) != 8) {
            this.networkTypes_ = new ArrayList(this.networkTypes_);
            this.bitField0_ |= 8;
        }
    }

    private void ensurePreinstallFileListIsMutable() {
        if ((this.bitField0_ & 16384) != 16384) {
            this.preinstallFileList_ = new ArrayList(this.preinstallFileList_);
            this.bitField0_ |= 16384;
        }
    }

    private void ensureRecentAppListIsMutable() {
        if ((this.bitField0_ & 4) != 4) {
            this.recentAppList_ = new ArrayList(this.recentAppList_);
            this.bitField0_ |= 4;
        }
    }

    private void ensureSimSerialIsMutable() {
        if ((this.bitField0_ & 1) != 1) {
            this.simSerial_ = new ArrayList(this.simSerial_);
            this.bitField0_ |= 1;
        }
    }

    private SingleFieldBuilderV3<DeviceInfo.AppIconLocation, C2396321Ikd, InterfaceC2394581Ihp> getAppIconLocationFieldBuilder() {
        if (this.appIconLocationBuilder_ == null) {
            this.appIconLocationBuilder_ = new SingleFieldBuilderV3<>(getAppIconLocation(), getParentForChildren(), isClean());
            this.appIconLocation_ = null;
        }
        return this.appIconLocationBuilder_;
    }

    private SingleFieldBuilderV3<DeviceInfo.AppListNotUploadReason, C2396371Iki, InterfaceC2394621Iht> getAppListNotUploadReasonFieldBuilder() {
        if (this.appListNotUploadReasonBuilder_ == null) {
            this.appListNotUploadReasonBuilder_ = new SingleFieldBuilderV3<>(getAppListNotUploadReason(), getParentForChildren(), isClean());
            this.appListNotUploadReason_ = null;
        }
        return this.appListNotUploadReasonBuilder_;
    }

    private SingleFieldBuilderV3<DeviceInfo.AppListUploadType, C2396381Ikj, InterfaceC2394631Ihu> getAppListUploadTypeFieldBuilder() {
        if (this.appListUploadTypeBuilder_ == null) {
            this.appListUploadTypeBuilder_ = new SingleFieldBuilderV3<>(getAppListUploadType(), getParentForChildren(), isClean());
            this.appListUploadType_ = null;
        }
        return this.appListUploadTypeBuilder_;
    }

    private SingleFieldBuilderV3<DeviceInfo.AudioInfo, C2396361Ikh, InterfaceC2394601Ihr> getAudioInfoFieldBuilder() {
        if (this.audioInfoBuilder_ == null) {
            this.audioInfoBuilder_ = new SingleFieldBuilderV3<>(getAudioInfo(), getParentForChildren(), isClean());
            this.audioInfo_ = null;
        }
        return this.audioInfoBuilder_;
    }

    private SingleFieldBuilderV3<DeviceInfo.Font, C2396341Ikf, InterfaceC2394551Ihm> getFontFieldBuilder() {
        if (this.fontBuilder_ == null) {
            this.fontBuilder_ = new SingleFieldBuilderV3<>(getFont(), getParentForChildren(), isClean());
            this.font_ = null;
        }
        return this.fontBuilder_;
    }

    private SingleFieldBuilderV3<DeviceInfo.FontInfo, C2396331Ike, InterfaceC2394541Ihl> getFontInfoFieldBuilder() {
        if (this.fontInfoBuilder_ == null) {
            this.fontInfoBuilder_ = new SingleFieldBuilderV3<>(getFontInfo(), getParentForChildren(), isClean());
            this.fontInfo_ = null;
        }
        return this.fontInfoBuilder_;
    }

    private SingleFieldBuilderV3<DeviceInfo.ModelInfo, C2396281IkZ, InterfaceC2394721Ii3> getModelInfoFieldBuilder() {
        if (this.modelInfoBuilder_ == null) {
            this.modelInfoBuilder_ = new SingleFieldBuilderV3<>(getModelInfo(), getParentForChildren(), isClean());
            this.modelInfo_ = null;
        }
        return this.modelInfoBuilder_;
    }

    private SingleFieldBuilderV3<DeviceInfo.PreinstallPath, C2396291Ika, InterfaceC2394651Ihw> getPreinstallPathFieldBuilder() {
        if (this.preinstallPathBuilder_ == null) {
            this.preinstallPathBuilder_ = new SingleFieldBuilderV3<>(getPreinstallPath(), getParentForChildren(), isClean());
            this.preinstallPath_ = null;
        }
        return this.preinstallPathBuilder_;
    }

    private SingleFieldBuilderV3<DeviceInfo.Theme, C2396351Ikg, InterfaceC2394641Ihv> getThemeFieldBuilder() {
        if (this.themeBuilder_ == null) {
            this.themeBuilder_ = new SingleFieldBuilderV3<>(getTheme(), getParentForChildren(), isClean());
            this.theme_ = null;
        }
        return this.themeBuilder_;
    }

    private void maybeForceBuilderInitialization() {
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            getSimSerialFieldBuilder();
            getAppListFieldBuilder();
            getRecentAppListFieldBuilder();
            getNetworkTypesFieldBuilder();
            getDeviceUuidListFieldBuilder();
            getAppLocationInfoListFieldBuilder();
            getPreinstallFileListFieldBuilder();
        }
    }

    public C2396311Ikc addAppListBuilder() {
        return (C2396311Ikc) getAppListFieldBuilder().addBuilder(DeviceInfo.InstallApp.getDefaultInstance());
    }

    public C2396241IkV addNetworkTypesBuilder() {
        return (C2396241IkV) getNetworkTypesFieldBuilder().addBuilder(DeviceInfo.NetworkType.getDefaultInstance());
    }

    public C2396251IkW addPreinstallFileListBuilder() {
        return (C2396251IkW) getPreinstallFileListFieldBuilder().addBuilder(DeviceInfo.PreinstallFile.getDefaultInstance());
    }

    public C2396261IkX addRecentAppListBuilder() {
        return (C2396261IkX) getRecentAppListFieldBuilder().addBuilder(DeviceInfo.RecentApp.getDefaultInstance());
    }

    public C2396221IkT addSimSerialBuilder() {
        return (C2396221IkT) getSimSerialFieldBuilder().addBuilder(DeviceInfo.SimSerial.getDefaultInstance());
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public DeviceInfo.RestartUploadInfo build() {
        DeviceInfo.RestartUploadInfo restartUploadInfoBuildPartial = buildPartial();
        if (restartUploadInfoBuildPartial.isInitialized()) {
            return restartUploadInfoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) restartUploadInfoBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    public C2396301Ikb clearAppList() {
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV3 = this.appListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.appList_ = Collections.emptyList();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    public C2396301Ikb clearAppLocationInfoList() {
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV3 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.appLocationInfoList_ = Collections.emptyList();
            this.bitField0_ &= -4097;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    public C2396301Ikb clearDeviceUuidList() {
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV3 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.deviceUuidList_ = Collections.emptyList();
            this.bitField0_ &= -2049;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    public C2396301Ikb clearNetworkTypes() {
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV3 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.networkTypes_ = Collections.emptyList();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    public C2396301Ikb clearPreinstallFileList() {
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV3 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.preinstallFileList_ = Collections.emptyList();
            this.bitField0_ &= -16385;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    public C2396301Ikb clearRecentAppList() {
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV3 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.recentAppList_ = Collections.emptyList();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    public C2396301Ikb clearSimSerial() {
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.simSerial_ = Collections.emptyList();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.clear();
        return this;
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.AppIconLocation getAppIconLocation() {
        SingleFieldBuilderV3<DeviceInfo.AppIconLocation, C2396321Ikd, InterfaceC2394581Ihp> singleFieldBuilderV3 = this.appIconLocationBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.AppIconLocation appIconLocation = this.appIconLocation_;
            if (appIconLocation == null) {
                return DeviceInfo.AppIconLocation.getDefaultInstance();
            }
            return appIconLocation;
        }
        return (DeviceInfo.AppIconLocation) singleFieldBuilderV3.getMessage();
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394581Ihp getAppIconLocationOrBuilder() {
        SingleFieldBuilderV3<DeviceInfo.AppIconLocation, C2396321Ikd, InterfaceC2394581Ihp> singleFieldBuilderV3 = this.appIconLocationBuilder_;
        if (singleFieldBuilderV3 != null) {
            return (InterfaceC2394581Ihp) singleFieldBuilderV3.getMessageOrBuilder();
        }
        DeviceInfo.AppIconLocation appIconLocation = this.appIconLocation_;
        if (appIconLocation == null) {
            return DeviceInfo.AppIconLocation.getDefaultInstance();
        }
        return appIconLocation;
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.AppListNotUploadReason getAppListNotUploadReason() {
        SingleFieldBuilderV3<DeviceInfo.AppListNotUploadReason, C2396371Iki, InterfaceC2394621Iht> singleFieldBuilderV3 = this.appListNotUploadReasonBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.AppListNotUploadReason appListNotUploadReason = this.appListNotUploadReason_;
            if (appListNotUploadReason == null) {
                return DeviceInfo.AppListNotUploadReason.getDefaultInstance();
            }
            return appListNotUploadReason;
        }
        return (DeviceInfo.AppListNotUploadReason) singleFieldBuilderV3.getMessage();
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394621Iht getAppListNotUploadReasonOrBuilder() {
        SingleFieldBuilderV3<DeviceInfo.AppListNotUploadReason, C2396371Iki, InterfaceC2394621Iht> singleFieldBuilderV3 = this.appListNotUploadReasonBuilder_;
        if (singleFieldBuilderV3 != null) {
            return (InterfaceC2394621Iht) singleFieldBuilderV3.getMessageOrBuilder();
        }
        DeviceInfo.AppListNotUploadReason appListNotUploadReason = this.appListNotUploadReason_;
        if (appListNotUploadReason == null) {
            return DeviceInfo.AppListNotUploadReason.getDefaultInstance();
        }
        return appListNotUploadReason;
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.AppListUploadType getAppListUploadType() {
        SingleFieldBuilderV3<DeviceInfo.AppListUploadType, C2396381Ikj, InterfaceC2394631Ihu> singleFieldBuilderV3 = this.appListUploadTypeBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.AppListUploadType appListUploadType = this.appListUploadType_;
            if (appListUploadType == null) {
                return DeviceInfo.AppListUploadType.getDefaultInstance();
            }
            return appListUploadType;
        }
        return (DeviceInfo.AppListUploadType) singleFieldBuilderV3.getMessage();
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394631Ihu getAppListUploadTypeOrBuilder() {
        SingleFieldBuilderV3<DeviceInfo.AppListUploadType, C2396381Ikj, InterfaceC2394631Ihu> singleFieldBuilderV3 = this.appListUploadTypeBuilder_;
        if (singleFieldBuilderV3 != null) {
            return (InterfaceC2394631Ihu) singleFieldBuilderV3.getMessageOrBuilder();
        }
        DeviceInfo.AppListUploadType appListUploadType = this.appListUploadType_;
        if (appListUploadType == null) {
            return DeviceInfo.AppListUploadType.getDefaultInstance();
        }
        return appListUploadType;
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.AudioInfo getAudioInfo() {
        SingleFieldBuilderV3<DeviceInfo.AudioInfo, C2396361Ikh, InterfaceC2394601Ihr> singleFieldBuilderV3 = this.audioInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.AudioInfo audioInfo = this.audioInfo_;
            if (audioInfo == null) {
                return DeviceInfo.AudioInfo.getDefaultInstance();
            }
            return audioInfo;
        }
        return (DeviceInfo.AudioInfo) singleFieldBuilderV3.getMessage();
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394601Ihr getAudioInfoOrBuilder() {
        SingleFieldBuilderV3<DeviceInfo.AudioInfo, C2396361Ikh, InterfaceC2394601Ihr> singleFieldBuilderV3 = this.audioInfoBuilder_;
        if (singleFieldBuilderV3 != null) {
            return (InterfaceC2394601Ihr) singleFieldBuilderV3.getMessageOrBuilder();
        }
        DeviceInfo.AudioInfo audioInfo = this.audioInfo_;
        if (audioInfo == null) {
            return DeviceInfo.AudioInfo.getDefaultInstance();
        }
        return audioInfo;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public DeviceInfo.RestartUploadInfo getDefaultInstanceForType() {
        return DeviceInfo.RestartUploadInfo.getDefaultInstance();
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.Font getFont() {
        SingleFieldBuilderV3<DeviceInfo.Font, C2396341Ikf, InterfaceC2394551Ihm> singleFieldBuilderV3 = this.fontBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.Font font = this.font_;
            if (font == null) {
                return DeviceInfo.Font.getDefaultInstance();
            }
            return font;
        }
        return (DeviceInfo.Font) singleFieldBuilderV3.getMessage();
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.FontInfo getFontInfo() {
        SingleFieldBuilderV3<DeviceInfo.FontInfo, C2396331Ike, InterfaceC2394541Ihl> singleFieldBuilderV3 = this.fontInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.FontInfo fontInfo = this.fontInfo_;
            if (fontInfo == null) {
                return DeviceInfo.FontInfo.getDefaultInstance();
            }
            return fontInfo;
        }
        return (DeviceInfo.FontInfo) singleFieldBuilderV3.getMessage();
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394541Ihl getFontInfoOrBuilder() {
        SingleFieldBuilderV3<DeviceInfo.FontInfo, C2396331Ike, InterfaceC2394541Ihl> singleFieldBuilderV3 = this.fontInfoBuilder_;
        if (singleFieldBuilderV3 != null) {
            return (InterfaceC2394541Ihl) singleFieldBuilderV3.getMessageOrBuilder();
        }
        DeviceInfo.FontInfo fontInfo = this.fontInfo_;
        if (fontInfo == null) {
            return DeviceInfo.FontInfo.getDefaultInstance();
        }
        return fontInfo;
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394551Ihm getFontOrBuilder() {
        SingleFieldBuilderV3<DeviceInfo.Font, C2396341Ikf, InterfaceC2394551Ihm> singleFieldBuilderV3 = this.fontBuilder_;
        if (singleFieldBuilderV3 != null) {
            return (InterfaceC2394551Ihm) singleFieldBuilderV3.getMessageOrBuilder();
        }
        DeviceInfo.Font font = this.font_;
        if (font == null) {
            return DeviceInfo.Font.getDefaultInstance();
        }
        return font;
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.ModelInfo getModelInfo() {
        SingleFieldBuilderV3<DeviceInfo.ModelInfo, C2396281IkZ, InterfaceC2394721Ii3> singleFieldBuilderV3 = this.modelInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.ModelInfo modelInfo = this.modelInfo_;
            if (modelInfo == null) {
                return DeviceInfo.ModelInfo.getDefaultInstance();
            }
            return modelInfo;
        }
        return (DeviceInfo.ModelInfo) singleFieldBuilderV3.getMessage();
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394721Ii3 getModelInfoOrBuilder() {
        SingleFieldBuilderV3<DeviceInfo.ModelInfo, C2396281IkZ, InterfaceC2394721Ii3> singleFieldBuilderV3 = this.modelInfoBuilder_;
        if (singleFieldBuilderV3 != null) {
            return (InterfaceC2394721Ii3) singleFieldBuilderV3.getMessageOrBuilder();
        }
        DeviceInfo.ModelInfo modelInfo = this.modelInfo_;
        if (modelInfo == null) {
            return DeviceInfo.ModelInfo.getDefaultInstance();
        }
        return modelInfo;
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.PreinstallPath getPreinstallPath() {
        SingleFieldBuilderV3<DeviceInfo.PreinstallPath, C2396291Ika, InterfaceC2394651Ihw> singleFieldBuilderV3 = this.preinstallPathBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.PreinstallPath preinstallPath = this.preinstallPath_;
            if (preinstallPath == null) {
                return DeviceInfo.PreinstallPath.getDefaultInstance();
            }
            return preinstallPath;
        }
        return (DeviceInfo.PreinstallPath) singleFieldBuilderV3.getMessage();
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394651Ihw getPreinstallPathOrBuilder() {
        SingleFieldBuilderV3<DeviceInfo.PreinstallPath, C2396291Ika, InterfaceC2394651Ihw> singleFieldBuilderV3 = this.preinstallPathBuilder_;
        if (singleFieldBuilderV3 != null) {
            return (InterfaceC2394651Ihw) singleFieldBuilderV3.getMessageOrBuilder();
        }
        DeviceInfo.PreinstallPath preinstallPath = this.preinstallPath_;
        if (preinstallPath == null) {
            return DeviceInfo.PreinstallPath.getDefaultInstance();
        }
        return preinstallPath;
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.Theme getTheme() {
        SingleFieldBuilderV3<DeviceInfo.Theme, C2396351Ikg, InterfaceC2394641Ihv> singleFieldBuilderV3 = this.themeBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.Theme theme = this.theme_;
            if (theme == null) {
                return DeviceInfo.Theme.getDefaultInstance();
            }
            return theme;
        }
        return (DeviceInfo.Theme) singleFieldBuilderV3.getMessage();
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394641Ihv getThemeOrBuilder() {
        SingleFieldBuilderV3<DeviceInfo.Theme, C2396351Ikg, InterfaceC2394641Ihv> singleFieldBuilderV3 = this.themeBuilder_;
        if (singleFieldBuilderV3 != null) {
            return (InterfaceC2394641Ihv) singleFieldBuilderV3.getMessageOrBuilder();
        }
        DeviceInfo.Theme theme = this.theme_;
        if (theme == null) {
            return DeviceInfo.Theme.getDefaultInstance();
        }
        return theme;
    }

    private RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> getAppListFieldBuilder() {
        boolean z;
        if (this.appListBuilder_ == null) {
            List<DeviceInfo.InstallApp> list = this.appList_;
            if ((this.bitField0_ & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            this.appListBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.appList_ = null;
        }
        return this.appListBuilder_;
    }

    private RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> getAppLocationInfoListFieldBuilder() {
        boolean z;
        if (this.appLocationInfoListBuilder_ == null) {
            List<DeviceInfo.AppLocationInfo> list = this.appLocationInfoList_;
            if ((this.bitField0_ & 4096) == 4096) {
                z = true;
            } else {
                z = false;
            }
            this.appLocationInfoListBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.appLocationInfoList_ = null;
        }
        return this.appLocationInfoListBuilder_;
    }

    private RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> getDeviceUuidListFieldBuilder() {
        boolean z;
        if (this.deviceUuidListBuilder_ == null) {
            List<DeviceInfo.DeviceUuid> list = this.deviceUuidList_;
            if ((this.bitField0_ & 2048) == 2048) {
                z = true;
            } else {
                z = false;
            }
            this.deviceUuidListBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.deviceUuidList_ = null;
        }
        return this.deviceUuidListBuilder_;
    }

    private RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> getNetworkTypesFieldBuilder() {
        boolean z;
        if (this.networkTypesBuilder_ == null) {
            List<DeviceInfo.NetworkType> list = this.networkTypes_;
            if ((this.bitField0_ & 8) == 8) {
                z = true;
            } else {
                z = false;
            }
            this.networkTypesBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.networkTypes_ = null;
        }
        return this.networkTypesBuilder_;
    }

    private RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> getPreinstallFileListFieldBuilder() {
        boolean z;
        if (this.preinstallFileListBuilder_ == null) {
            List<DeviceInfo.PreinstallFile> list = this.preinstallFileList_;
            if ((this.bitField0_ & 16384) == 16384) {
                z = true;
            } else {
                z = false;
            }
            this.preinstallFileListBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.preinstallFileList_ = null;
        }
        return this.preinstallFileListBuilder_;
    }

    private RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> getRecentAppListFieldBuilder() {
        boolean z;
        if (this.recentAppListBuilder_ == null) {
            List<DeviceInfo.RecentApp> list = this.recentAppList_;
            if ((this.bitField0_ & 4) == 4) {
                z = true;
            } else {
                z = false;
            }
            this.recentAppListBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.recentAppList_ = null;
        }
        return this.recentAppListBuilder_;
    }

    private RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> getSimSerialFieldBuilder() {
        if (this.simSerialBuilder_ == null) {
            List<DeviceInfo.SimSerial> list = this.simSerial_;
            boolean z = true;
            if ((this.bitField0_ & 1) != 1) {
                z = false;
            }
            this.simSerialBuilder_ = new RepeatedFieldBuilderV3<>(list, z, getParentForChildren(), isClean());
            this.simSerial_ = null;
        }
        return this.simSerialBuilder_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    public C2396301Ikb() {
        this.simSerial_ = Collections.emptyList();
        this.appList_ = Collections.emptyList();
        this.recentAppList_ = Collections.emptyList();
        this.networkTypes_ = Collections.emptyList();
        this.font_ = null;
        this.theme_ = null;
        this.appIconLocation_ = null;
        this.appListNotUploadReason_ = null;
        this.audioInfo_ = null;
        this.fontInfo_ = null;
        this.appListUploadType_ = null;
        this.deviceUuidList_ = Collections.emptyList();
        this.appLocationInfoList_ = Collections.emptyList();
        this.modelInfo_ = null;
        this.preinstallFileList_ = Collections.emptyList();
        this.preinstallPath_ = null;
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396301Ikb clear() {
        super.clear();
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            this.simSerial_ = Collections.emptyList();
            this.bitField0_ &= -2;
        } else {
            repeatedFieldBuilderV3.clear();
        }
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV32 = this.appListBuilder_;
        if (repeatedFieldBuilderV32 == null) {
            this.appList_ = Collections.emptyList();
            this.bitField0_ &= -3;
        } else {
            repeatedFieldBuilderV32.clear();
        }
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV33 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV33 == null) {
            this.recentAppList_ = Collections.emptyList();
            this.bitField0_ &= -5;
        } else {
            repeatedFieldBuilderV33.clear();
        }
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV34 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV34 == null) {
            this.networkTypes_ = Collections.emptyList();
            this.bitField0_ &= -9;
        } else {
            repeatedFieldBuilderV34.clear();
        }
        if (this.fontBuilder_ == null) {
            this.font_ = null;
        } else {
            this.font_ = null;
            this.fontBuilder_ = null;
        }
        if (this.themeBuilder_ == null) {
            this.theme_ = null;
        } else {
            this.theme_ = null;
            this.themeBuilder_ = null;
        }
        if (this.appIconLocationBuilder_ == null) {
            this.appIconLocation_ = null;
        } else {
            this.appIconLocation_ = null;
            this.appIconLocationBuilder_ = null;
        }
        if (this.appListNotUploadReasonBuilder_ == null) {
            this.appListNotUploadReason_ = null;
        } else {
            this.appListNotUploadReason_ = null;
            this.appListNotUploadReasonBuilder_ = null;
        }
        if (this.audioInfoBuilder_ == null) {
            this.audioInfo_ = null;
        } else {
            this.audioInfo_ = null;
            this.audioInfoBuilder_ = null;
        }
        if (this.fontInfoBuilder_ == null) {
            this.fontInfo_ = null;
        } else {
            this.fontInfo_ = null;
            this.fontInfoBuilder_ = null;
        }
        if (this.appListUploadTypeBuilder_ == null) {
            this.appListUploadType_ = null;
        } else {
            this.appListUploadType_ = null;
            this.appListUploadTypeBuilder_ = null;
        }
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV35 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV35 == null) {
            this.deviceUuidList_ = Collections.emptyList();
            this.bitField0_ &= -2049;
        } else {
            repeatedFieldBuilderV35.clear();
        }
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV36 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV36 == null) {
            this.appLocationInfoList_ = Collections.emptyList();
            this.bitField0_ &= -4097;
        } else {
            repeatedFieldBuilderV36.clear();
        }
        if (this.modelInfoBuilder_ == null) {
            this.modelInfo_ = null;
        } else {
            this.modelInfo_ = null;
            this.modelInfoBuilder_ = null;
        }
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV37 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV37 == null) {
            this.preinstallFileList_ = Collections.emptyList();
            this.bitField0_ &= -16385;
        } else {
            repeatedFieldBuilderV37.clear();
        }
        if (this.preinstallPathBuilder_ == null) {
            this.preinstallPath_ = null;
            return this;
        }
        this.preinstallPath_ = null;
        this.preinstallPathBuilder_ = null;
        return this;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public DeviceInfo.RestartUploadInfo buildPartial() {
        DeviceInfo.RestartUploadInfo restartUploadInfo = new DeviceInfo.RestartUploadInfo(this);
        int i = this.bitField0_;
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if ((i & 1) == 1) {
                this.simSerial_ = Collections.unmodifiableList(this.simSerial_);
                this.bitField0_ &= -2;
            }
            restartUploadInfo.simSerial_ = this.simSerial_;
        } else {
            restartUploadInfo.simSerial_ = repeatedFieldBuilderV3.build();
        }
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV32 = this.appListBuilder_;
        if (repeatedFieldBuilderV32 == null) {
            if ((this.bitField0_ & 2) == 2) {
                this.appList_ = Collections.unmodifiableList(this.appList_);
                this.bitField0_ &= -3;
            }
            restartUploadInfo.appList_ = this.appList_;
        } else {
            restartUploadInfo.appList_ = repeatedFieldBuilderV32.build();
        }
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV33 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV33 == null) {
            if ((this.bitField0_ & 4) == 4) {
                this.recentAppList_ = Collections.unmodifiableList(this.recentAppList_);
                this.bitField0_ &= -5;
            }
            restartUploadInfo.recentAppList_ = this.recentAppList_;
        } else {
            restartUploadInfo.recentAppList_ = repeatedFieldBuilderV33.build();
        }
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV34 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV34 == null) {
            if ((this.bitField0_ & 8) == 8) {
                this.networkTypes_ = Collections.unmodifiableList(this.networkTypes_);
                this.bitField0_ &= -9;
            }
            restartUploadInfo.networkTypes_ = this.networkTypes_;
        } else {
            restartUploadInfo.networkTypes_ = repeatedFieldBuilderV34.build();
        }
        SingleFieldBuilderV3<DeviceInfo.Font, C2396341Ikf, InterfaceC2394551Ihm> singleFieldBuilderV3 = this.fontBuilder_;
        if (singleFieldBuilderV3 == null) {
            restartUploadInfo.font_ = this.font_;
        } else {
            restartUploadInfo.font_ = (DeviceInfo.Font) singleFieldBuilderV3.build();
        }
        SingleFieldBuilderV3<DeviceInfo.Theme, C2396351Ikg, InterfaceC2394641Ihv> singleFieldBuilderV32 = this.themeBuilder_;
        if (singleFieldBuilderV32 == null) {
            restartUploadInfo.theme_ = this.theme_;
        } else {
            restartUploadInfo.theme_ = (DeviceInfo.Theme) singleFieldBuilderV32.build();
        }
        SingleFieldBuilderV3<DeviceInfo.AppIconLocation, C2396321Ikd, InterfaceC2394581Ihp> singleFieldBuilderV33 = this.appIconLocationBuilder_;
        if (singleFieldBuilderV33 == null) {
            restartUploadInfo.appIconLocation_ = this.appIconLocation_;
        } else {
            restartUploadInfo.appIconLocation_ = (DeviceInfo.AppIconLocation) singleFieldBuilderV33.build();
        }
        SingleFieldBuilderV3<DeviceInfo.AppListNotUploadReason, C2396371Iki, InterfaceC2394621Iht> singleFieldBuilderV34 = this.appListNotUploadReasonBuilder_;
        if (singleFieldBuilderV34 == null) {
            restartUploadInfo.appListNotUploadReason_ = this.appListNotUploadReason_;
        } else {
            restartUploadInfo.appListNotUploadReason_ = (DeviceInfo.AppListNotUploadReason) singleFieldBuilderV34.build();
        }
        SingleFieldBuilderV3<DeviceInfo.AudioInfo, C2396361Ikh, InterfaceC2394601Ihr> singleFieldBuilderV35 = this.audioInfoBuilder_;
        if (singleFieldBuilderV35 == null) {
            restartUploadInfo.audioInfo_ = this.audioInfo_;
        } else {
            restartUploadInfo.audioInfo_ = (DeviceInfo.AudioInfo) singleFieldBuilderV35.build();
        }
        SingleFieldBuilderV3<DeviceInfo.FontInfo, C2396331Ike, InterfaceC2394541Ihl> singleFieldBuilderV36 = this.fontInfoBuilder_;
        if (singleFieldBuilderV36 == null) {
            restartUploadInfo.fontInfo_ = this.fontInfo_;
        } else {
            restartUploadInfo.fontInfo_ = (DeviceInfo.FontInfo) singleFieldBuilderV36.build();
        }
        SingleFieldBuilderV3<DeviceInfo.AppListUploadType, C2396381Ikj, InterfaceC2394631Ihu> singleFieldBuilderV37 = this.appListUploadTypeBuilder_;
        if (singleFieldBuilderV37 == null) {
            restartUploadInfo.appListUploadType_ = this.appListUploadType_;
        } else {
            restartUploadInfo.appListUploadType_ = (DeviceInfo.AppListUploadType) singleFieldBuilderV37.build();
        }
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV35 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV35 == null) {
            if ((this.bitField0_ & 2048) == 2048) {
                this.deviceUuidList_ = Collections.unmodifiableList(this.deviceUuidList_);
                this.bitField0_ &= -2049;
            }
            restartUploadInfo.deviceUuidList_ = this.deviceUuidList_;
        } else {
            restartUploadInfo.deviceUuidList_ = repeatedFieldBuilderV35.build();
        }
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV36 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV36 == null) {
            if ((this.bitField0_ & 4096) == 4096) {
                this.appLocationInfoList_ = Collections.unmodifiableList(this.appLocationInfoList_);
                this.bitField0_ &= -4097;
            }
            restartUploadInfo.appLocationInfoList_ = this.appLocationInfoList_;
        } else {
            restartUploadInfo.appLocationInfoList_ = repeatedFieldBuilderV36.build();
        }
        SingleFieldBuilderV3<DeviceInfo.ModelInfo, C2396281IkZ, InterfaceC2394721Ii3> singleFieldBuilderV38 = this.modelInfoBuilder_;
        if (singleFieldBuilderV38 == null) {
            restartUploadInfo.modelInfo_ = this.modelInfo_;
        } else {
            restartUploadInfo.modelInfo_ = (DeviceInfo.ModelInfo) singleFieldBuilderV38.build();
        }
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV37 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV37 == null) {
            if ((this.bitField0_ & 16384) == 16384) {
                this.preinstallFileList_ = Collections.unmodifiableList(this.preinstallFileList_);
                this.bitField0_ &= -16385;
            }
            restartUploadInfo.preinstallFileList_ = this.preinstallFileList_;
        } else {
            restartUploadInfo.preinstallFileList_ = repeatedFieldBuilderV37.build();
        }
        SingleFieldBuilderV3<DeviceInfo.PreinstallPath, C2396291Ika, InterfaceC2394651Ihw> singleFieldBuilderV39 = this.preinstallPathBuilder_;
        if (singleFieldBuilderV39 == null) {
            restartUploadInfo.preinstallPath_ = this.preinstallPath_;
        } else {
            restartUploadInfo.preinstallPath_ = (DeviceInfo.PreinstallPath) singleFieldBuilderV39.build();
        }
        restartUploadInfo.bitField0_ = 0;
        onBuilt();
        return restartUploadInfo;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396301Ikb mo29clone() {
        return (C2396301Ikb) super.mo29clone();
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

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396311Ikc addAppListBuilder(int i) {
        return (C2396311Ikc) getAppListFieldBuilder().addBuilder(i, DeviceInfo.InstallApp.getDefaultInstance());
    }

    public C2396241IkV addNetworkTypesBuilder(int i) {
        return (C2396241IkV) getNetworkTypesFieldBuilder().addBuilder(i, DeviceInfo.NetworkType.getDefaultInstance());
    }

    public C2396251IkW addPreinstallFileListBuilder(int i) {
        return (C2396251IkW) getPreinstallFileListFieldBuilder().addBuilder(i, DeviceInfo.PreinstallFile.getDefaultInstance());
    }

    public C2396261IkX addRecentAppListBuilder(int i) {
        return (C2396261IkX) getRecentAppListFieldBuilder().addBuilder(i, DeviceInfo.RecentApp.getDefaultInstance());
    }

    public C2396221IkT addSimSerialBuilder(int i) {
        return (C2396221IkT) getSimSerialFieldBuilder().addBuilder(i, DeviceInfo.SimSerial.getDefaultInstance());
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

    public C2396311Ikc getAppListBuilder(int i) {
        return (C2396311Ikc) getAppListFieldBuilder().getBuilder(i);
    }

    public C2396231IkU getAppLocationInfoListBuilder(int i) {
        return (C2396231IkU) getAppLocationInfoListFieldBuilder().getBuilder(i);
    }

    public C2396271IkY getDeviceUuidListBuilder(int i) {
        return (C2396271IkY) getDeviceUuidListFieldBuilder().getBuilder(i);
    }

    public C2396241IkV getNetworkTypesBuilder(int i) {
        return (C2396241IkV) getNetworkTypesFieldBuilder().getBuilder(i);
    }

    public C2396251IkW getPreinstallFileListBuilder(int i) {
        return (C2396251IkW) getPreinstallFileListFieldBuilder().getBuilder(i);
    }

    public C2396261IkX getRecentAppListBuilder(int i) {
        return (C2396261IkX) getRecentAppListFieldBuilder().getBuilder(i);
    }

    public C2396221IkT getSimSerialBuilder(int i) {
        return (C2396221IkT) getSimSerialFieldBuilder().getBuilder(i);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396301Ikb addAllAppList(Iterable<? extends DeviceInfo.InstallApp> iterable) {
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV3 = this.appListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureAppListIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.appList_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396301Ikb addAllAppLocationInfoList(Iterable<? extends DeviceInfo.AppLocationInfo> iterable) {
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV3 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureAppLocationInfoListIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.appLocationInfoList_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396301Ikb addAllDeviceUuidList(Iterable<? extends DeviceInfo.DeviceUuid> iterable) {
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV3 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureDeviceUuidListIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.deviceUuidList_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396301Ikb addAllNetworkTypes(Iterable<? extends DeviceInfo.NetworkType> iterable) {
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV3 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureNetworkTypesIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.networkTypes_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396301Ikb addAllPreinstallFileList(Iterable<? extends DeviceInfo.PreinstallFile> iterable) {
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV3 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensurePreinstallFileListIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.preinstallFileList_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396301Ikb addAllRecentAppList(Iterable<? extends DeviceInfo.RecentApp> iterable) {
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV3 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureRecentAppListIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.recentAppList_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396301Ikb addAllSimSerial(Iterable<? extends DeviceInfo.SimSerial> iterable) {
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureSimSerialIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.simSerial_);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addAllMessages(iterable);
        return this;
    }

    public C2396231IkU addAppLocationInfoListBuilder(int i) {
        return (C2396231IkU) getAppLocationInfoListFieldBuilder().addBuilder(i, DeviceInfo.AppLocationInfo.getDefaultInstance());
    }

    public C2396271IkY addDeviceUuidListBuilder(int i) {
        return (C2396271IkY) getDeviceUuidListFieldBuilder().addBuilder(i, DeviceInfo.DeviceUuid.getDefaultInstance());
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396301Ikb clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.InstallApp getAppList(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV3 = this.appListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.appList_.get(i);
        }
        return (DeviceInfo.InstallApp) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394791IiA getAppListOrBuilder(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV3 = this.appListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.appList_.get(i);
        }
        return (InterfaceC2394791IiA) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.AppLocationInfo getAppLocationInfoList(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV3 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.appLocationInfoList_.get(i);
        }
        return (DeviceInfo.AppLocationInfo) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394591Ihq getAppLocationInfoListOrBuilder(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV3 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.appLocationInfoList_.get(i);
        }
        return (InterfaceC2394591Ihq) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.DeviceUuid getDeviceUuidList(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV3 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.deviceUuidList_.get(i);
        }
        return (DeviceInfo.DeviceUuid) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394611Ihs getDeviceUuidListOrBuilder(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV3 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.deviceUuidList_.get(i);
        }
        return (InterfaceC2394611Ihs) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.NetworkType getNetworkTypes(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV3 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.networkTypes_.get(i);
        }
        return (DeviceInfo.NetworkType) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394561Ihn getNetworkTypesOrBuilder(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV3 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.networkTypes_.get(i);
        }
        return (InterfaceC2394561Ihn) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.PreinstallFile getPreinstallFileList(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV3 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.preinstallFileList_.get(i);
        }
        return (DeviceInfo.PreinstallFile) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394661Ihx getPreinstallFileListOrBuilder(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV3 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.preinstallFileList_.get(i);
        }
        return (InterfaceC2394661Ihx) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.RecentApp getRecentAppList(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV3 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.recentAppList_.get(i);
        }
        return (DeviceInfo.RecentApp) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394681Ihz getRecentAppListOrBuilder(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV3 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.recentAppList_.get(i);
        }
        return (InterfaceC2394681Ihz) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    @Override // X.InterfaceC2394881IiJ
    public DeviceInfo.SimSerial getSimSerial(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.simSerial_.get(i);
        }
        return (DeviceInfo.SimSerial) repeatedFieldBuilderV3.getMessage(i);
    }

    @Override // X.InterfaceC2394881IiJ
    public InterfaceC2394671Ihy getSimSerialOrBuilder(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            return this.simSerial_.get(i);
        }
        return (InterfaceC2394671Ihy) repeatedFieldBuilderV3.getMessageOrBuilder(i);
    }

    public C2396301Ikb mergeAppIconLocation(DeviceInfo.AppIconLocation appIconLocation) {
        SingleFieldBuilderV3<DeviceInfo.AppIconLocation, C2396321Ikd, InterfaceC2394581Ihp> singleFieldBuilderV3 = this.appIconLocationBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.AppIconLocation appIconLocation2 = this.appIconLocation_;
            if (appIconLocation2 != null) {
                C2396321Ikd c2396321IkdNewBuilder = DeviceInfo.AppIconLocation.newBuilder(appIconLocation2);
                c2396321IkdNewBuilder.mergeFrom(appIconLocation);
                this.appIconLocation_ = c2396321IkdNewBuilder.buildPartial();
            } else {
                this.appIconLocation_ = appIconLocation;
            }
            onChanged();
            return this;
        }
        singleFieldBuilderV3.mergeFrom(appIconLocation);
        return this;
    }

    public C2396301Ikb mergeAppListNotUploadReason(DeviceInfo.AppListNotUploadReason appListNotUploadReason) {
        SingleFieldBuilderV3<DeviceInfo.AppListNotUploadReason, C2396371Iki, InterfaceC2394621Iht> singleFieldBuilderV3 = this.appListNotUploadReasonBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.AppListNotUploadReason appListNotUploadReason2 = this.appListNotUploadReason_;
            if (appListNotUploadReason2 != null) {
                C2396371Iki c2396371IkiNewBuilder = DeviceInfo.AppListNotUploadReason.newBuilder(appListNotUploadReason2);
                c2396371IkiNewBuilder.mergeFrom(appListNotUploadReason);
                this.appListNotUploadReason_ = c2396371IkiNewBuilder.buildPartial();
            } else {
                this.appListNotUploadReason_ = appListNotUploadReason;
            }
            onChanged();
            return this;
        }
        singleFieldBuilderV3.mergeFrom(appListNotUploadReason);
        return this;
    }

    public C2396301Ikb mergeAppListUploadType(DeviceInfo.AppListUploadType appListUploadType) {
        SingleFieldBuilderV3<DeviceInfo.AppListUploadType, C2396381Ikj, InterfaceC2394631Ihu> singleFieldBuilderV3 = this.appListUploadTypeBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.AppListUploadType appListUploadType2 = this.appListUploadType_;
            if (appListUploadType2 != null) {
                C2396381Ikj c2396381IkjNewBuilder = DeviceInfo.AppListUploadType.newBuilder(appListUploadType2);
                c2396381IkjNewBuilder.mergeFrom(appListUploadType);
                this.appListUploadType_ = c2396381IkjNewBuilder.buildPartial();
            } else {
                this.appListUploadType_ = appListUploadType;
            }
            onChanged();
            return this;
        }
        singleFieldBuilderV3.mergeFrom(appListUploadType);
        return this;
    }

    public C2396301Ikb mergeAudioInfo(DeviceInfo.AudioInfo audioInfo) {
        SingleFieldBuilderV3<DeviceInfo.AudioInfo, C2396361Ikh, InterfaceC2394601Ihr> singleFieldBuilderV3 = this.audioInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.AudioInfo audioInfo2 = this.audioInfo_;
            if (audioInfo2 != null) {
                C2396361Ikh c2396361IkhNewBuilder = DeviceInfo.AudioInfo.newBuilder(audioInfo2);
                c2396361IkhNewBuilder.mergeFrom(audioInfo);
                this.audioInfo_ = c2396361IkhNewBuilder.buildPartial();
            } else {
                this.audioInfo_ = audioInfo;
            }
            onChanged();
            return this;
        }
        singleFieldBuilderV3.mergeFrom(audioInfo);
        return this;
    }

    public C2396301Ikb mergeFont(DeviceInfo.Font font) {
        SingleFieldBuilderV3<DeviceInfo.Font, C2396341Ikf, InterfaceC2394551Ihm> singleFieldBuilderV3 = this.fontBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.Font font2 = this.font_;
            if (font2 != null) {
                C2396341Ikf c2396341IkfNewBuilder = DeviceInfo.Font.newBuilder(font2);
                c2396341IkfNewBuilder.mergeFrom(font);
                this.font_ = c2396341IkfNewBuilder.buildPartial();
            } else {
                this.font_ = font;
            }
            onChanged();
            return this;
        }
        singleFieldBuilderV3.mergeFrom(font);
        return this;
    }

    public C2396301Ikb mergeFontInfo(DeviceInfo.FontInfo fontInfo) {
        SingleFieldBuilderV3<DeviceInfo.FontInfo, C2396331Ike, InterfaceC2394541Ihl> singleFieldBuilderV3 = this.fontInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.FontInfo fontInfo2 = this.fontInfo_;
            if (fontInfo2 != null) {
                C2396331Ike c2396331IkeNewBuilder = DeviceInfo.FontInfo.newBuilder(fontInfo2);
                c2396331IkeNewBuilder.mergeFrom(fontInfo);
                this.fontInfo_ = c2396331IkeNewBuilder.buildPartial();
            } else {
                this.fontInfo_ = fontInfo;
            }
            onChanged();
            return this;
        }
        singleFieldBuilderV3.mergeFrom(fontInfo);
        return this;
    }

    public C2396301Ikb mergeModelInfo(DeviceInfo.ModelInfo modelInfo) {
        SingleFieldBuilderV3<DeviceInfo.ModelInfo, C2396281IkZ, InterfaceC2394721Ii3> singleFieldBuilderV3 = this.modelInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.ModelInfo modelInfo2 = this.modelInfo_;
            if (modelInfo2 != null) {
                C2396281IkZ c2396281IkZNewBuilder = DeviceInfo.ModelInfo.newBuilder(modelInfo2);
                c2396281IkZNewBuilder.mergeFrom(modelInfo);
                this.modelInfo_ = c2396281IkZNewBuilder.buildPartial();
            } else {
                this.modelInfo_ = modelInfo;
            }
            onChanged();
            return this;
        }
        singleFieldBuilderV3.mergeFrom(modelInfo);
        return this;
    }

    public C2396301Ikb mergePreinstallPath(DeviceInfo.PreinstallPath preinstallPath) {
        SingleFieldBuilderV3<DeviceInfo.PreinstallPath, C2396291Ika, InterfaceC2394651Ihw> singleFieldBuilderV3 = this.preinstallPathBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.PreinstallPath preinstallPath2 = this.preinstallPath_;
            if (preinstallPath2 != null) {
                C2396291Ika c2396291IkaNewBuilder = DeviceInfo.PreinstallPath.newBuilder(preinstallPath2);
                c2396291IkaNewBuilder.mergeFrom(preinstallPath);
                this.preinstallPath_ = c2396291IkaNewBuilder.buildPartial();
            } else {
                this.preinstallPath_ = preinstallPath;
            }
            onChanged();
            return this;
        }
        singleFieldBuilderV3.mergeFrom(preinstallPath);
        return this;
    }

    public C2396301Ikb mergeTheme(DeviceInfo.Theme theme) {
        SingleFieldBuilderV3<DeviceInfo.Theme, C2396351Ikg, InterfaceC2394641Ihv> singleFieldBuilderV3 = this.themeBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.Theme theme2 = this.theme_;
            if (theme2 != null) {
                C2396351Ikg c2396351IkgNewBuilder = DeviceInfo.Theme.newBuilder(theme2);
                c2396351IkgNewBuilder.mergeFrom(theme);
                this.theme_ = c2396351IkgNewBuilder.buildPartial();
            } else {
                this.theme_ = theme;
            }
            onChanged();
            return this;
        }
        singleFieldBuilderV3.mergeFrom(theme);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396301Ikb removeAppList(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV3 = this.appListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureAppListIsMutable();
            this.appList_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C2396301Ikb removeAppLocationInfoList(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV3 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureAppLocationInfoListIsMutable();
            this.appLocationInfoList_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C2396301Ikb removeDeviceUuidList(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV3 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureDeviceUuidListIsMutable();
            this.deviceUuidList_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C2396301Ikb removeNetworkTypes(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV3 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureNetworkTypesIsMutable();
            this.networkTypes_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C2396301Ikb removePreinstallFileList(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV3 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensurePreinstallFileListIsMutable();
            this.preinstallFileList_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C2396301Ikb removeRecentAppList(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV3 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureRecentAppListIsMutable();
            this.recentAppList_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C2396301Ikb removeSimSerial(int i) {
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureSimSerialIsMutable();
            this.simSerial_.remove(i);
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.remove(i);
        return this;
    }

    public C2396301Ikb setAppIconLocation(DeviceInfo.AppIconLocation appIconLocation) {
        SingleFieldBuilderV3<DeviceInfo.AppIconLocation, C2396321Ikd, InterfaceC2394581Ihp> singleFieldBuilderV3 = this.appIconLocationBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (appIconLocation != null) {
                this.appIconLocation_ = appIconLocation;
                onChanged();
                return this;
            }
            throw null;
        }
        singleFieldBuilderV3.setMessage(appIconLocation);
        return this;
    }

    public C2396301Ikb setAppListNotUploadReason(DeviceInfo.AppListNotUploadReason appListNotUploadReason) {
        SingleFieldBuilderV3<DeviceInfo.AppListNotUploadReason, C2396371Iki, InterfaceC2394621Iht> singleFieldBuilderV3 = this.appListNotUploadReasonBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (appListNotUploadReason != null) {
                this.appListNotUploadReason_ = appListNotUploadReason;
                onChanged();
                return this;
            }
            throw null;
        }
        singleFieldBuilderV3.setMessage(appListNotUploadReason);
        return this;
    }

    public C2396301Ikb setAppListUploadType(DeviceInfo.AppListUploadType appListUploadType) {
        SingleFieldBuilderV3<DeviceInfo.AppListUploadType, C2396381Ikj, InterfaceC2394631Ihu> singleFieldBuilderV3 = this.appListUploadTypeBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (appListUploadType != null) {
                this.appListUploadType_ = appListUploadType;
                onChanged();
                return this;
            }
            throw null;
        }
        singleFieldBuilderV3.setMessage(appListUploadType);
        return this;
    }

    public C2396301Ikb setAudioInfo(DeviceInfo.AudioInfo audioInfo) {
        SingleFieldBuilderV3<DeviceInfo.AudioInfo, C2396361Ikh, InterfaceC2394601Ihr> singleFieldBuilderV3 = this.audioInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (audioInfo != null) {
                this.audioInfo_ = audioInfo;
                onChanged();
                return this;
            }
            throw null;
        }
        singleFieldBuilderV3.setMessage(audioInfo);
        return this;
    }

    public C2396301Ikb setFont(DeviceInfo.Font font) {
        SingleFieldBuilderV3<DeviceInfo.Font, C2396341Ikf, InterfaceC2394551Ihm> singleFieldBuilderV3 = this.fontBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (font != null) {
                this.font_ = font;
                onChanged();
                return this;
            }
            throw null;
        }
        singleFieldBuilderV3.setMessage(font);
        return this;
    }

    public C2396301Ikb setFontInfo(DeviceInfo.FontInfo fontInfo) {
        SingleFieldBuilderV3<DeviceInfo.FontInfo, C2396331Ike, InterfaceC2394541Ihl> singleFieldBuilderV3 = this.fontInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (fontInfo != null) {
                this.fontInfo_ = fontInfo;
                onChanged();
                return this;
            }
            throw null;
        }
        singleFieldBuilderV3.setMessage(fontInfo);
        return this;
    }

    public C2396301Ikb setModelInfo(DeviceInfo.ModelInfo modelInfo) {
        SingleFieldBuilderV3<DeviceInfo.ModelInfo, C2396281IkZ, InterfaceC2394721Ii3> singleFieldBuilderV3 = this.modelInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (modelInfo != null) {
                this.modelInfo_ = modelInfo;
                onChanged();
                return this;
            }
            throw null;
        }
        singleFieldBuilderV3.setMessage(modelInfo);
        return this;
    }

    public C2396301Ikb setPreinstallPath(DeviceInfo.PreinstallPath preinstallPath) {
        SingleFieldBuilderV3<DeviceInfo.PreinstallPath, C2396291Ika, InterfaceC2394651Ihw> singleFieldBuilderV3 = this.preinstallPathBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (preinstallPath != null) {
                this.preinstallPath_ = preinstallPath;
                onChanged();
                return this;
            }
            throw null;
        }
        singleFieldBuilderV3.setMessage(preinstallPath);
        return this;
    }

    public C2396301Ikb setTheme(DeviceInfo.Theme theme) {
        SingleFieldBuilderV3<DeviceInfo.Theme, C2396351Ikg, InterfaceC2394641Ihv> singleFieldBuilderV3 = this.themeBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (theme != null) {
                this.theme_ = theme;
                onChanged();
                return this;
            }
            throw null;
        }
        singleFieldBuilderV3.setMessage(theme);
        return this;
    }

    public C2396301Ikb addAppList(DeviceInfo.InstallApp installApp) {
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV3 = this.appListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (installApp != null) {
                ensureAppListIsMutable();
                this.appList_.add(installApp);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(installApp);
        return this;
    }

    public C2396301Ikb addAppLocationInfoList(C2396231IkU c2396231IkU) {
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV3 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureAppLocationInfoListIsMutable();
            this.appLocationInfoList_.add(c2396231IkU.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396231IkU.build());
        return this;
    }

    public C2396301Ikb addDeviceUuidList(DeviceInfo.DeviceUuid deviceUuid) {
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV3 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (deviceUuid != null) {
                ensureDeviceUuidListIsMutable();
                this.deviceUuidList_.add(deviceUuid);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(deviceUuid);
        return this;
    }

    public C2396301Ikb addNetworkTypes(DeviceInfo.NetworkType networkType) {
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV3 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (networkType != null) {
                ensureNetworkTypesIsMutable();
                this.networkTypes_.add(networkType);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(networkType);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396301Ikb clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    public C2396301Ikb setAppIconLocation(C2396321Ikd c2396321Ikd) {
        SingleFieldBuilderV3<DeviceInfo.AppIconLocation, C2396321Ikd, InterfaceC2394581Ihp> singleFieldBuilderV3 = this.appIconLocationBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.appIconLocation_ = c2396321Ikd.build();
            onChanged();
            return this;
        }
        singleFieldBuilderV3.setMessage(c2396321Ikd.build());
        return this;
    }

    public C2396301Ikb setAppListNotUploadReason(C2396371Iki c2396371Iki) {
        SingleFieldBuilderV3<DeviceInfo.AppListNotUploadReason, C2396371Iki, InterfaceC2394621Iht> singleFieldBuilderV3 = this.appListNotUploadReasonBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.appListNotUploadReason_ = c2396371Iki.build();
            onChanged();
            return this;
        }
        singleFieldBuilderV3.setMessage(c2396371Iki.build());
        return this;
    }

    public C2396301Ikb setAppListUploadType(C2396381Ikj c2396381Ikj) {
        SingleFieldBuilderV3<DeviceInfo.AppListUploadType, C2396381Ikj, InterfaceC2394631Ihu> singleFieldBuilderV3 = this.appListUploadTypeBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.appListUploadType_ = c2396381Ikj.build();
            onChanged();
            return this;
        }
        singleFieldBuilderV3.setMessage(c2396381Ikj.build());
        return this;
    }

    public C2396301Ikb setAudioInfo(C2396361Ikh c2396361Ikh) {
        SingleFieldBuilderV3<DeviceInfo.AudioInfo, C2396361Ikh, InterfaceC2394601Ihr> singleFieldBuilderV3 = this.audioInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.audioInfo_ = c2396361Ikh.build();
            onChanged();
            return this;
        }
        singleFieldBuilderV3.setMessage(c2396361Ikh.build());
        return this;
    }

    public C2396301Ikb setFont(C2396341Ikf c2396341Ikf) {
        SingleFieldBuilderV3<DeviceInfo.Font, C2396341Ikf, InterfaceC2394551Ihm> singleFieldBuilderV3 = this.fontBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.font_ = c2396341Ikf.build();
            onChanged();
            return this;
        }
        singleFieldBuilderV3.setMessage(c2396341Ikf.build());
        return this;
    }

    public C2396301Ikb setFontInfo(C2396331Ike c2396331Ike) {
        SingleFieldBuilderV3<DeviceInfo.FontInfo, C2396331Ike, InterfaceC2394541Ihl> singleFieldBuilderV3 = this.fontInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.fontInfo_ = c2396331Ike.build();
            onChanged();
            return this;
        }
        singleFieldBuilderV3.setMessage(c2396331Ike.build());
        return this;
    }

    public C2396301Ikb setModelInfo(C2396281IkZ c2396281IkZ) {
        SingleFieldBuilderV3<DeviceInfo.ModelInfo, C2396281IkZ, InterfaceC2394721Ii3> singleFieldBuilderV3 = this.modelInfoBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.modelInfo_ = c2396281IkZ.build();
            onChanged();
            return this;
        }
        singleFieldBuilderV3.setMessage(c2396281IkZ.build());
        return this;
    }

    public C2396301Ikb setPreinstallPath(C2396291Ika c2396291Ika) {
        SingleFieldBuilderV3<DeviceInfo.PreinstallPath, C2396291Ika, InterfaceC2394651Ihw> singleFieldBuilderV3 = this.preinstallPathBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.preinstallPath_ = c2396291Ika.build();
            onChanged();
            return this;
        }
        singleFieldBuilderV3.setMessage(c2396291Ika.build());
        return this;
    }

    public C2396301Ikb setTheme(C2396351Ikg c2396351Ikg) {
        SingleFieldBuilderV3<DeviceInfo.Theme, C2396351Ikg, InterfaceC2394641Ihv> singleFieldBuilderV3 = this.themeBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.theme_ = c2396351Ikg.build();
            onChanged();
            return this;
        }
        singleFieldBuilderV3.setMessage(c2396351Ikg.build());
        return this;
    }

    public C2396301Ikb addAppList(C2396311Ikc c2396311Ikc) {
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV3 = this.appListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureAppListIsMutable();
            this.appList_.add(c2396311Ikc.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396311Ikc.build());
        return this;
    }

    public C2396301Ikb addPreinstallFileList(C2396251IkW c2396251IkW) {
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV3 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensurePreinstallFileListIsMutable();
            this.preinstallFileList_.add(c2396251IkW.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396251IkW.build());
        return this;
    }

    public C2396301Ikb addRecentAppList(C2396261IkX c2396261IkX) {
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV3 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureRecentAppListIsMutable();
            this.recentAppList_.add(c2396261IkX.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396261IkX.build());
        return this;
    }

    public C2396301Ikb addSimSerial(C2396221IkT c2396221IkT) {
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureSimSerialIsMutable();
            this.simSerial_.add(c2396221IkT.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396221IkT.build());
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(Message message) {
        mergeFrom(message);
        return this;
    }

    public C2396301Ikb(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        this.simSerial_ = Collections.emptyList();
        this.appList_ = Collections.emptyList();
        this.recentAppList_ = Collections.emptyList();
        this.networkTypes_ = Collections.emptyList();
        this.font_ = null;
        this.theme_ = null;
        this.appIconLocation_ = null;
        this.appListNotUploadReason_ = null;
        this.audioInfo_ = null;
        this.fontInfo_ = null;
        this.appListUploadType_ = null;
        this.deviceUuidList_ = Collections.emptyList();
        this.appLocationInfoList_ = Collections.emptyList();
        this.modelInfo_ = null;
        this.preinstallFileList_ = Collections.emptyList();
        this.preinstallPath_ = null;
        maybeForceBuilderInitialization();
    }

    public C2396301Ikb addAppLocationInfoList(DeviceInfo.AppLocationInfo appLocationInfo) {
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV3 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (appLocationInfo != null) {
                ensureAppLocationInfoListIsMutable();
                this.appLocationInfoList_.add(appLocationInfo);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(appLocationInfo);
        return this;
    }

    public C2396301Ikb addDeviceUuidList(C2396271IkY c2396271IkY) {
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV3 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureDeviceUuidListIsMutable();
            this.deviceUuidList_.add(c2396271IkY.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396271IkY.build());
        return this;
    }

    public C2396301Ikb addNetworkTypes(C2396241IkV c2396241IkV) {
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV3 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureNetworkTypesIsMutable();
            this.networkTypes_.add(c2396241IkV.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(c2396241IkV.build());
        return this;
    }

    public C2396301Ikb addPreinstallFileList(DeviceInfo.PreinstallFile preinstallFile) {
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV3 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (preinstallFile != null) {
                ensurePreinstallFileListIsMutable();
                this.preinstallFileList_.add(preinstallFile);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(preinstallFile);
        return this;
    }

    public C2396301Ikb addRecentAppList(DeviceInfo.RecentApp recentApp) {
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV3 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (recentApp != null) {
                ensureRecentAppListIsMutable();
                this.recentAppList_.add(recentApp);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(recentApp);
        return this;
    }

    public C2396301Ikb addSimSerial(DeviceInfo.SimSerial simSerial) {
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (simSerial != null) {
                ensureSimSerialIsMutable();
                this.simSerial_.add(simSerial);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(simSerial);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(Message message) {
        mergeFrom(message);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396301Ikb mergeFrom(Message message) {
        if (message instanceof DeviceInfo.RestartUploadInfo) {
            mergeFrom((DeviceInfo.RestartUploadInfo) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    public C2396301Ikb mergeFrom(DeviceInfo.RestartUploadInfo restartUploadInfo) {
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> simSerialFieldBuilder;
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> appListFieldBuilder;
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> recentAppListFieldBuilder;
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> networkTypesFieldBuilder;
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> deviceUuidListFieldBuilder;
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> appLocationInfoListFieldBuilder;
        if (restartUploadInfo == DeviceInfo.RestartUploadInfo.getDefaultInstance()) {
            return this;
        }
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> preinstallFileListFieldBuilder = null;
        if (this.simSerialBuilder_ == null) {
            if (!restartUploadInfo.simSerial_.isEmpty()) {
                if (this.simSerial_.isEmpty()) {
                    this.simSerial_ = restartUploadInfo.simSerial_;
                    this.bitField0_ &= -2;
                } else {
                    ensureSimSerialIsMutable();
                    this.simSerial_.addAll(restartUploadInfo.simSerial_);
                }
                onChanged();
            }
        } else if (!restartUploadInfo.simSerial_.isEmpty()) {
            if (this.simSerialBuilder_.isEmpty()) {
                this.simSerialBuilder_.dispose();
                this.simSerialBuilder_ = null;
                this.simSerial_ = restartUploadInfo.simSerial_;
                this.bitField0_ &= -2;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    simSerialFieldBuilder = getSimSerialFieldBuilder();
                } else {
                    simSerialFieldBuilder = null;
                }
                this.simSerialBuilder_ = simSerialFieldBuilder;
            } else {
                this.simSerialBuilder_.addAllMessages(restartUploadInfo.simSerial_);
            }
        }
        if (this.appListBuilder_ == null) {
            if (!restartUploadInfo.appList_.isEmpty()) {
                if (this.appList_.isEmpty()) {
                    this.appList_ = restartUploadInfo.appList_;
                    this.bitField0_ &= -3;
                } else {
                    ensureAppListIsMutable();
                    this.appList_.addAll(restartUploadInfo.appList_);
                }
                onChanged();
            }
        } else if (!restartUploadInfo.appList_.isEmpty()) {
            if (this.appListBuilder_.isEmpty()) {
                this.appListBuilder_.dispose();
                this.appListBuilder_ = null;
                this.appList_ = restartUploadInfo.appList_;
                this.bitField0_ &= -3;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    appListFieldBuilder = getAppListFieldBuilder();
                } else {
                    appListFieldBuilder = null;
                }
                this.appListBuilder_ = appListFieldBuilder;
            } else {
                this.appListBuilder_.addAllMessages(restartUploadInfo.appList_);
            }
        }
        if (this.recentAppListBuilder_ == null) {
            if (!restartUploadInfo.recentAppList_.isEmpty()) {
                if (this.recentAppList_.isEmpty()) {
                    this.recentAppList_ = restartUploadInfo.recentAppList_;
                    this.bitField0_ &= -5;
                } else {
                    ensureRecentAppListIsMutable();
                    this.recentAppList_.addAll(restartUploadInfo.recentAppList_);
                }
                onChanged();
            }
        } else if (!restartUploadInfo.recentAppList_.isEmpty()) {
            if (this.recentAppListBuilder_.isEmpty()) {
                this.recentAppListBuilder_.dispose();
                this.recentAppListBuilder_ = null;
                this.recentAppList_ = restartUploadInfo.recentAppList_;
                this.bitField0_ &= -5;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    recentAppListFieldBuilder = getRecentAppListFieldBuilder();
                } else {
                    recentAppListFieldBuilder = null;
                }
                this.recentAppListBuilder_ = recentAppListFieldBuilder;
            } else {
                this.recentAppListBuilder_.addAllMessages(restartUploadInfo.recentAppList_);
            }
        }
        if (this.networkTypesBuilder_ == null) {
            if (!restartUploadInfo.networkTypes_.isEmpty()) {
                if (this.networkTypes_.isEmpty()) {
                    this.networkTypes_ = restartUploadInfo.networkTypes_;
                    this.bitField0_ &= -9;
                } else {
                    ensureNetworkTypesIsMutable();
                    this.networkTypes_.addAll(restartUploadInfo.networkTypes_);
                }
                onChanged();
            }
        } else if (!restartUploadInfo.networkTypes_.isEmpty()) {
            if (this.networkTypesBuilder_.isEmpty()) {
                this.networkTypesBuilder_.dispose();
                this.networkTypesBuilder_ = null;
                this.networkTypes_ = restartUploadInfo.networkTypes_;
                this.bitField0_ &= -9;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    networkTypesFieldBuilder = getNetworkTypesFieldBuilder();
                } else {
                    networkTypesFieldBuilder = null;
                }
                this.networkTypesBuilder_ = networkTypesFieldBuilder;
            } else {
                this.networkTypesBuilder_.addAllMessages(restartUploadInfo.networkTypes_);
            }
        }
        if (restartUploadInfo.hasFont()) {
            mergeFont(restartUploadInfo.getFont());
        }
        if (restartUploadInfo.hasTheme()) {
            mergeTheme(restartUploadInfo.getTheme());
        }
        if (restartUploadInfo.hasAppIconLocation()) {
            mergeAppIconLocation(restartUploadInfo.getAppIconLocation());
        }
        if (restartUploadInfo.hasAppListNotUploadReason()) {
            mergeAppListNotUploadReason(restartUploadInfo.getAppListNotUploadReason());
        }
        if (restartUploadInfo.hasAudioInfo()) {
            mergeAudioInfo(restartUploadInfo.getAudioInfo());
        }
        if (restartUploadInfo.hasFontInfo()) {
            mergeFontInfo(restartUploadInfo.getFontInfo());
        }
        if (restartUploadInfo.hasAppListUploadType()) {
            mergeAppListUploadType(restartUploadInfo.getAppListUploadType());
        }
        if (this.deviceUuidListBuilder_ == null) {
            if (!restartUploadInfo.deviceUuidList_.isEmpty()) {
                if (this.deviceUuidList_.isEmpty()) {
                    this.deviceUuidList_ = restartUploadInfo.deviceUuidList_;
                    this.bitField0_ &= -2049;
                } else {
                    ensureDeviceUuidListIsMutable();
                    this.deviceUuidList_.addAll(restartUploadInfo.deviceUuidList_);
                }
                onChanged();
            }
        } else if (!restartUploadInfo.deviceUuidList_.isEmpty()) {
            if (this.deviceUuidListBuilder_.isEmpty()) {
                this.deviceUuidListBuilder_.dispose();
                this.deviceUuidListBuilder_ = null;
                this.deviceUuidList_ = restartUploadInfo.deviceUuidList_;
                this.bitField0_ &= -2049;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    deviceUuidListFieldBuilder = getDeviceUuidListFieldBuilder();
                } else {
                    deviceUuidListFieldBuilder = null;
                }
                this.deviceUuidListBuilder_ = deviceUuidListFieldBuilder;
            } else {
                this.deviceUuidListBuilder_.addAllMessages(restartUploadInfo.deviceUuidList_);
            }
        }
        if (this.appLocationInfoListBuilder_ == null) {
            if (!restartUploadInfo.appLocationInfoList_.isEmpty()) {
                if (this.appLocationInfoList_.isEmpty()) {
                    this.appLocationInfoList_ = restartUploadInfo.appLocationInfoList_;
                    this.bitField0_ &= -4097;
                } else {
                    ensureAppLocationInfoListIsMutable();
                    this.appLocationInfoList_.addAll(restartUploadInfo.appLocationInfoList_);
                }
                onChanged();
            }
        } else if (!restartUploadInfo.appLocationInfoList_.isEmpty()) {
            if (this.appLocationInfoListBuilder_.isEmpty()) {
                this.appLocationInfoListBuilder_.dispose();
                this.appLocationInfoListBuilder_ = null;
                this.appLocationInfoList_ = restartUploadInfo.appLocationInfoList_;
                this.bitField0_ &= -4097;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    appLocationInfoListFieldBuilder = getAppLocationInfoListFieldBuilder();
                } else {
                    appLocationInfoListFieldBuilder = null;
                }
                this.appLocationInfoListBuilder_ = appLocationInfoListFieldBuilder;
            } else {
                this.appLocationInfoListBuilder_.addAllMessages(restartUploadInfo.appLocationInfoList_);
            }
        }
        if (restartUploadInfo.hasModelInfo()) {
            mergeModelInfo(restartUploadInfo.getModelInfo());
        }
        if (this.preinstallFileListBuilder_ == null) {
            if (!restartUploadInfo.preinstallFileList_.isEmpty()) {
                if (this.preinstallFileList_.isEmpty()) {
                    this.preinstallFileList_ = restartUploadInfo.preinstallFileList_;
                    this.bitField0_ &= -16385;
                } else {
                    ensurePreinstallFileListIsMutable();
                    this.preinstallFileList_.addAll(restartUploadInfo.preinstallFileList_);
                }
                onChanged();
            }
        } else if (!restartUploadInfo.preinstallFileList_.isEmpty()) {
            if (this.preinstallFileListBuilder_.isEmpty()) {
                this.preinstallFileListBuilder_.dispose();
                this.preinstallFileListBuilder_ = null;
                this.preinstallFileList_ = restartUploadInfo.preinstallFileList_;
                this.bitField0_ &= -16385;
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    preinstallFileListFieldBuilder = getPreinstallFileListFieldBuilder();
                }
                this.preinstallFileListBuilder_ = preinstallFileListFieldBuilder;
            } else {
                this.preinstallFileListBuilder_.addAllMessages(restartUploadInfo.preinstallFileList_);
            }
        }
        if (restartUploadInfo.hasPreinstallPath()) {
            mergePreinstallPath(restartUploadInfo.getPreinstallPath());
        }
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
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        setField(fieldDescriptor, obj);
        return this;
    }

    public C2396301Ikb addAppList(int i, DeviceInfo.InstallApp installApp) {
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV3 = this.appListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (installApp != null) {
                ensureAppListIsMutable();
                this.appList_.add(i, installApp);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, installApp);
        return this;
    }

    public C2396301Ikb addAppLocationInfoList(int i, DeviceInfo.AppLocationInfo appLocationInfo) {
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV3 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (appLocationInfo != null) {
                ensureAppLocationInfoListIsMutable();
                this.appLocationInfoList_.add(i, appLocationInfo);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, appLocationInfo);
        return this;
    }

    public C2396301Ikb addDeviceUuidList(int i, DeviceInfo.DeviceUuid deviceUuid) {
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV3 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (deviceUuid != null) {
                ensureDeviceUuidListIsMutable();
                this.deviceUuidList_.add(i, deviceUuid);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, deviceUuid);
        return this;
    }

    public C2396301Ikb addNetworkTypes(int i, DeviceInfo.NetworkType networkType) {
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV3 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (networkType != null) {
                ensureNetworkTypesIsMutable();
                this.networkTypes_.add(i, networkType);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, networkType);
        return this;
    }

    public C2396301Ikb addPreinstallFileList(int i, DeviceInfo.PreinstallFile preinstallFile) {
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV3 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (preinstallFile != null) {
                ensurePreinstallFileListIsMutable();
                this.preinstallFileList_.add(i, preinstallFile);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, preinstallFile);
        return this;
    }

    public C2396301Ikb addRecentAppList(int i, DeviceInfo.RecentApp recentApp) {
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV3 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (recentApp != null) {
                ensureRecentAppListIsMutable();
                this.recentAppList_.add(i, recentApp);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, recentApp);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396301Ikb addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    public C2396301Ikb addSimSerial(int i, DeviceInfo.SimSerial simSerial) {
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (simSerial != null) {
                ensureSimSerialIsMutable();
                this.simSerial_.add(i, simSerial);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.addMessage(i, simSerial);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    public C2396301Ikb setAppList(int i, DeviceInfo.InstallApp installApp) {
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV3 = this.appListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (installApp != null) {
                ensureAppListIsMutable();
                this.appList_.set(i, installApp);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, installApp);
        return this;
    }

    public C2396301Ikb setAppLocationInfoList(int i, DeviceInfo.AppLocationInfo appLocationInfo) {
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV3 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (appLocationInfo != null) {
                ensureAppLocationInfoListIsMutable();
                this.appLocationInfoList_.set(i, appLocationInfo);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, appLocationInfo);
        return this;
    }

    public C2396301Ikb setDeviceUuidList(int i, DeviceInfo.DeviceUuid deviceUuid) {
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV3 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (deviceUuid != null) {
                ensureDeviceUuidListIsMutable();
                this.deviceUuidList_.set(i, deviceUuid);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, deviceUuid);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396301Ikb setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    public C2396301Ikb setNetworkTypes(int i, DeviceInfo.NetworkType networkType) {
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV3 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (networkType != null) {
                ensureNetworkTypesIsMutable();
                this.networkTypes_.set(i, networkType);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, networkType);
        return this;
    }

    public C2396301Ikb setPreinstallFileList(int i, DeviceInfo.PreinstallFile preinstallFile) {
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV3 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (preinstallFile != null) {
                ensurePreinstallFileListIsMutable();
                this.preinstallFileList_.set(i, preinstallFile);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, preinstallFile);
        return this;
    }

    public C2396301Ikb setRecentAppList(int i, DeviceInfo.RecentApp recentApp) {
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV3 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (recentApp != null) {
                ensureRecentAppListIsMutable();
                this.recentAppList_.set(i, recentApp);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, recentApp);
        return this;
    }

    public C2396301Ikb setSimSerial(int i, DeviceInfo.SimSerial simSerial) {
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            if (simSerial != null) {
                ensureSimSerialIsMutable();
                this.simSerial_.set(i, simSerial);
                onChanged();
                return this;
            }
            throw null;
        }
        repeatedFieldBuilderV3.setMessage(i, simSerial);
        return this;
    }

    public C2396301Ikb addPreinstallFileList(int i, C2396251IkW c2396251IkW) {
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV3 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensurePreinstallFileListIsMutable();
            this.preinstallFileList_.add(i, c2396251IkW.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396251IkW.build());
        return this;
    }

    public C2396301Ikb addRecentAppList(int i, C2396261IkX c2396261IkX) {
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV3 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureRecentAppListIsMutable();
            this.recentAppList_.add(i, c2396261IkX.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396261IkX.build());
        return this;
    }

    public C2396301Ikb addSimSerial(int i, C2396221IkT c2396221IkT) {
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureSimSerialIsMutable();
            this.simSerial_.add(i, c2396221IkT.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396221IkT.build());
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    public C2396301Ikb setAppList(int i, C2396311Ikc c2396311Ikc) {
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV3 = this.appListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureAppListIsMutable();
            this.appList_.set(i, c2396311Ikc.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396311Ikc.build());
        return this;
    }

    public C2396301Ikb setAppLocationInfoList(int i, C2396231IkU c2396231IkU) {
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV3 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureAppLocationInfoListIsMutable();
            this.appLocationInfoList_.set(i, c2396231IkU.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396231IkU.build());
        return this;
    }

    public C2396301Ikb setDeviceUuidList(int i, C2396271IkY c2396271IkY) {
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV3 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureDeviceUuidListIsMutable();
            this.deviceUuidList_.set(i, c2396271IkY.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396271IkY.build());
        return this;
    }

    public C2396301Ikb setNetworkTypes(int i, C2396241IkV c2396241IkV) {
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV3 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureNetworkTypesIsMutable();
            this.networkTypes_.set(i, c2396241IkV.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396241IkV.build());
        return this;
    }

    public C2396301Ikb setPreinstallFileList(int i, C2396251IkW c2396251IkW) {
        RepeatedFieldBuilderV3<DeviceInfo.PreinstallFile, C2396251IkW, InterfaceC2394661Ihx> repeatedFieldBuilderV3 = this.preinstallFileListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensurePreinstallFileListIsMutable();
            this.preinstallFileList_.set(i, c2396251IkW.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396251IkW.build());
        return this;
    }

    public C2396301Ikb setRecentAppList(int i, C2396261IkX c2396261IkX) {
        RepeatedFieldBuilderV3<DeviceInfo.RecentApp, C2396261IkX, InterfaceC2394681Ihz> repeatedFieldBuilderV3 = this.recentAppListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureRecentAppListIsMutable();
            this.recentAppList_.set(i, c2396261IkX.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396261IkX.build());
        return this;
    }

    public C2396301Ikb setSimSerial(int i, C2396221IkT c2396221IkT) {
        RepeatedFieldBuilderV3<DeviceInfo.SimSerial, C2396221IkT, InterfaceC2394671Ihy> repeatedFieldBuilderV3 = this.simSerialBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureSimSerialIsMutable();
            this.simSerial_.set(i, c2396221IkT.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.setMessage(i, c2396221IkT.build());
        return this;
    }

    public C2396301Ikb addAppLocationInfoList(int i, C2396231IkU c2396231IkU) {
        RepeatedFieldBuilderV3<DeviceInfo.AppLocationInfo, C2396231IkU, InterfaceC2394591Ihq> repeatedFieldBuilderV3 = this.appLocationInfoListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureAppLocationInfoListIsMutable();
            this.appLocationInfoList_.add(i, c2396231IkU.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396231IkU.build());
        return this;
    }

    public C2396301Ikb addDeviceUuidList(int i, C2396271IkY c2396271IkY) {
        RepeatedFieldBuilderV3<DeviceInfo.DeviceUuid, C2396271IkY, InterfaceC2394611Ihs> repeatedFieldBuilderV3 = this.deviceUuidListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureDeviceUuidListIsMutable();
            this.deviceUuidList_.add(i, c2396271IkY.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396271IkY.build());
        return this;
    }

    public C2396301Ikb addNetworkTypes(int i, C2396241IkV c2396241IkV) {
        RepeatedFieldBuilderV3<DeviceInfo.NetworkType, C2396241IkV, InterfaceC2394561Ihn> repeatedFieldBuilderV3 = this.networkTypesBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureNetworkTypesIsMutable();
            this.networkTypes_.add(i, c2396241IkV.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396241IkV.build());
        return this;
    }

    public C2396301Ikb addAppList(int i, C2396311Ikc c2396311Ikc) {
        RepeatedFieldBuilderV3<DeviceInfo.InstallApp, C2396311Ikc, InterfaceC2394791IiA> repeatedFieldBuilderV3 = this.appListBuilder_;
        if (repeatedFieldBuilderV3 == null) {
            ensureAppListIsMutable();
            this.appList_.add(i, c2396311Ikc.build());
            onChanged();
            return this;
        }
        repeatedFieldBuilderV3.addMessage(i, c2396311Ikc.build());
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396301Ikb mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                DeviceInfo.RestartUploadInfo partialFrom = DeviceInfo.RestartUploadInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$RestartUploadInfo$Builder", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                DeviceInfo.RestartUploadInfo restartUploadInfo = (DeviceInfo.RestartUploadInfo) e.getUnfinishedMessage();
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
    public C2396301Ikb setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
