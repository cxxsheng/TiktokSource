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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UnknownFieldSet;

/* renamed from: X.1Ikk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396391Ikk extends GeneratedMessageV3.Builder<C2396391Ikk> implements InterfaceC2394751Ii6 {
    public SingleFieldBuilderV3<DeviceInfo.Acceleration, C2396401Ikl, InterfaceC2394571Iho> accelerationBuilder_;
    public DeviceInfo.Acceleration acceleration_;
    public SingleFieldBuilderV3<DeviceInfo.Gyro, C2396411Ikm, InterfaceC2394741Ii5> gyroBuilder_;
    public DeviceInfo.Gyro gyro_;

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public final C2396391Ikk mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public final C2396391Ikk setUnknownFields(UnknownFieldSet unknownFieldSet) {
        return this;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return DeviceInfo.LJJIL;
    }

    private void maybeForceBuilderInitialization() {
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return DeviceInfo.LJJIL;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder clear() {
        clear();
        return this;
    }

    public C2396391Ikk() {
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        clear();
        return this;
    }

    public C2396391Ikk clearAcceleration() {
        if (this.accelerationBuilder_ == null) {
            this.acceleration_ = null;
            onChanged();
            return this;
        }
        this.acceleration_ = null;
        this.accelerationBuilder_ = null;
        return this;
    }

    public C2396391Ikk clearGyro() {
        if (this.gyroBuilder_ == null) {
            this.gyro_ = null;
            onChanged();
            return this;
        }
        this.gyro_ = null;
        this.gyroBuilder_ = null;
        return this;
    }

    public C2396401Ikl getAccelerationBuilder() {
        onChanged();
        return (C2396401Ikl) getAccelerationFieldBuilder().getBuilder();
    }

    public C2396411Ikm getGyroBuilder() {
        onChanged();
        return (C2396411Ikm) getGyroFieldBuilder().getBuilder();
    }

    @Override // X.InterfaceC2394751Ii6
    public boolean hasAcceleration() {
        if (this.accelerationBuilder_ == null && this.acceleration_ == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2394751Ii6
    public boolean hasGyro() {
        if (this.gyroBuilder_ == null && this.gyro_ == null) {
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJJIZ;
        fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceInfo.CronUploadInfo.class, C2396391Ikk.class);
        return fieldAccessorTable;
    }

    private SingleFieldBuilderV3<DeviceInfo.Acceleration, C2396401Ikl, InterfaceC2394571Iho> getAccelerationFieldBuilder() {
        if (this.accelerationBuilder_ == null) {
            this.accelerationBuilder_ = new SingleFieldBuilderV3<>(getAcceleration(), getParentForChildren(), isClean());
            this.acceleration_ = null;
        }
        return this.accelerationBuilder_;
    }

    private SingleFieldBuilderV3<DeviceInfo.Gyro, C2396411Ikm, InterfaceC2394741Ii5> getGyroFieldBuilder() {
        if (this.gyroBuilder_ == null) {
            this.gyroBuilder_ = new SingleFieldBuilderV3<>(getGyro(), getParentForChildren(), isClean());
            this.gyro_ = null;
        }
        return this.gyroBuilder_;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public DeviceInfo.CronUploadInfo build() {
        DeviceInfo.CronUploadInfo cronUploadInfoBuildPartial = buildPartial();
        if (cronUploadInfoBuildPartial.isInitialized()) {
            return cronUploadInfoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) cronUploadInfoBuildPartial);
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder clear() {
        clear();
        return this;
    }

    @Override // X.InterfaceC2394751Ii6
    public DeviceInfo.Acceleration getAcceleration() {
        SingleFieldBuilderV3<DeviceInfo.Acceleration, C2396401Ikl, InterfaceC2394571Iho> singleFieldBuilderV3 = this.accelerationBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.Acceleration acceleration = this.acceleration_;
            if (acceleration == null) {
                return DeviceInfo.Acceleration.getDefaultInstance();
            }
            return acceleration;
        }
        return (DeviceInfo.Acceleration) singleFieldBuilderV3.getMessage();
    }

    @Override // X.InterfaceC2394751Ii6
    public InterfaceC2394571Iho getAccelerationOrBuilder() {
        SingleFieldBuilderV3<DeviceInfo.Acceleration, C2396401Ikl, InterfaceC2394571Iho> singleFieldBuilderV3 = this.accelerationBuilder_;
        if (singleFieldBuilderV3 != null) {
            return (InterfaceC2394571Iho) singleFieldBuilderV3.getMessageOrBuilder();
        }
        DeviceInfo.Acceleration acceleration = this.acceleration_;
        if (acceleration == null) {
            return DeviceInfo.Acceleration.getDefaultInstance();
        }
        return acceleration;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public DeviceInfo.CronUploadInfo getDefaultInstanceForType() {
        return DeviceInfo.CronUploadInfo.getDefaultInstance();
    }

    @Override // X.InterfaceC2394751Ii6
    public DeviceInfo.Gyro getGyro() {
        SingleFieldBuilderV3<DeviceInfo.Gyro, C2396411Ikm, InterfaceC2394741Ii5> singleFieldBuilderV3 = this.gyroBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.Gyro gyro = this.gyro_;
            if (gyro == null) {
                return DeviceInfo.Gyro.getDefaultInstance();
            }
            return gyro;
        }
        return (DeviceInfo.Gyro) singleFieldBuilderV3.getMessage();
    }

    @Override // X.InterfaceC2394751Ii6
    public InterfaceC2394741Ii5 getGyroOrBuilder() {
        SingleFieldBuilderV3<DeviceInfo.Gyro, C2396411Ikm, InterfaceC2394741Ii5> singleFieldBuilderV3 = this.gyroBuilder_;
        if (singleFieldBuilderV3 != null) {
            return (InterfaceC2394741Ii5) singleFieldBuilderV3.getMessageOrBuilder();
        }
        DeviceInfo.Gyro gyro = this.gyro_;
        if (gyro == null) {
            return DeviceInfo.Gyro.getDefaultInstance();
        }
        return gyro;
    }

    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public DeviceInfo.CronUploadInfo buildPartial() {
        DeviceInfo.CronUploadInfo cronUploadInfo = new DeviceInfo.CronUploadInfo(this);
        SingleFieldBuilderV3<DeviceInfo.Gyro, C2396411Ikm, InterfaceC2394741Ii5> singleFieldBuilderV3 = this.gyroBuilder_;
        if (singleFieldBuilderV3 == null) {
            cronUploadInfo.gyro_ = this.gyro_;
        } else {
            cronUploadInfo.gyro_ = (DeviceInfo.Gyro) singleFieldBuilderV3.build();
        }
        SingleFieldBuilderV3<DeviceInfo.Acceleration, C2396401Ikl, InterfaceC2394571Iho> singleFieldBuilderV32 = this.accelerationBuilder_;
        if (singleFieldBuilderV32 == null) {
            cronUploadInfo.acceleration_ = this.acceleration_;
        } else {
            cronUploadInfo.acceleration_ = (DeviceInfo.Acceleration) singleFieldBuilderV32.build();
        }
        onBuilt();
        return cronUploadInfo;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        clear();
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396391Ikk clear() {
        super.clear();
        if (this.gyroBuilder_ == null) {
            this.gyro_ = null;
        } else {
            this.gyro_ = null;
            this.gyroBuilder_ = null;
        }
        if (this.accelerationBuilder_ == null) {
            this.acceleration_ = null;
            return this;
        }
        this.acceleration_ = null;
        this.accelerationBuilder_ = null;
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
    /* renamed from: clone */
    public C2396391Ikk mo29clone() {
        return (C2396391Ikk) super.mo29clone();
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
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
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
    public /* bridge */ /* synthetic */ GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
        setUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396391Ikk(GeneratedMessageV3.BuilderParent builderParent) {
        super(builderParent);
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396391Ikk clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        super.clearField(fieldDescriptor);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    public C2396391Ikk mergeAcceleration(DeviceInfo.Acceleration acceleration) {
        SingleFieldBuilderV3<DeviceInfo.Acceleration, C2396401Ikl, InterfaceC2394571Iho> singleFieldBuilderV3 = this.accelerationBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.Acceleration acceleration2 = this.acceleration_;
            if (acceleration2 != null) {
                C2396401Ikl c2396401IklNewBuilder = DeviceInfo.Acceleration.newBuilder(acceleration2);
                c2396401IklNewBuilder.mergeFrom(acceleration);
                this.acceleration_ = c2396401IklNewBuilder.buildPartial();
            } else {
                this.acceleration_ = acceleration;
            }
            onChanged();
            return this;
        }
        singleFieldBuilderV3.mergeFrom(acceleration);
        return this;
    }

    public C2396391Ikk mergeGyro(DeviceInfo.Gyro gyro) {
        SingleFieldBuilderV3<DeviceInfo.Gyro, C2396411Ikm, InterfaceC2394741Ii5> singleFieldBuilderV3 = this.gyroBuilder_;
        if (singleFieldBuilderV3 == null) {
            DeviceInfo.Gyro gyro2 = this.gyro_;
            if (gyro2 != null) {
                C2396411Ikm c2396411IkmNewBuilder = DeviceInfo.Gyro.newBuilder(gyro2);
                c2396411IkmNewBuilder.mergeFrom(gyro);
                this.gyro_ = c2396411IkmNewBuilder.buildPartial();
            } else {
                this.gyro_ = gyro;
            }
            onChanged();
            return this;
        }
        singleFieldBuilderV3.mergeFrom(gyro);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
        mergeUnknownFields(unknownFieldSet);
        return this;
    }

    public C2396391Ikk setAcceleration(DeviceInfo.Acceleration acceleration) {
        SingleFieldBuilderV3<DeviceInfo.Acceleration, C2396401Ikl, InterfaceC2394571Iho> singleFieldBuilderV3 = this.accelerationBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (acceleration != null) {
                this.acceleration_ = acceleration;
                onChanged();
                return this;
            }
            throw null;
        }
        singleFieldBuilderV3.setMessage(acceleration);
        return this;
    }

    public C2396391Ikk setGyro(DeviceInfo.Gyro gyro) {
        SingleFieldBuilderV3<DeviceInfo.Gyro, C2396411Ikm, InterfaceC2394741Ii5> singleFieldBuilderV3 = this.gyroBuilder_;
        if (singleFieldBuilderV3 == null) {
            if (gyro != null) {
                this.gyro_ = gyro;
                onChanged();
                return this;
            }
            throw null;
        }
        singleFieldBuilderV3.setMessage(gyro);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396391Ikk clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        super.clearOneof(oneofDescriptor);
        return this;
    }

    public C2396391Ikk setAcceleration(C2396401Ikl c2396401Ikl) {
        SingleFieldBuilderV3<DeviceInfo.Acceleration, C2396401Ikl, InterfaceC2394571Iho> singleFieldBuilderV3 = this.accelerationBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.acceleration_ = c2396401Ikl.build();
            onChanged();
            return this;
        }
        singleFieldBuilderV3.setMessage(c2396401Ikl.build());
        return this;
    }

    public C2396391Ikk setGyro(C2396411Ikm c2396411Ikm) {
        SingleFieldBuilderV3<DeviceInfo.Gyro, C2396411Ikm, InterfaceC2394741Ii5> singleFieldBuilderV3 = this.gyroBuilder_;
        if (singleFieldBuilderV3 == null) {
            this.gyro_ = c2396411Ikm.build();
            onChanged();
            return this;
        }
        singleFieldBuilderV3.setMessage(c2396411Ikm.build());
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
    public C2396391Ikk mergeFrom(Message message) {
        if (message instanceof DeviceInfo.CronUploadInfo) {
            mergeFrom((DeviceInfo.CronUploadInfo) message);
            return this;
        }
        super.mergeFrom(message);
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

    public C2396391Ikk mergeFrom(DeviceInfo.CronUploadInfo cronUploadInfo) {
        if (cronUploadInfo == DeviceInfo.CronUploadInfo.getDefaultInstance()) {
            return this;
        }
        if (cronUploadInfo.hasGyro()) {
            mergeGyro(cronUploadInfo.getGyro());
        }
        if (cronUploadInfo.hasAcceleration()) {
            mergeAcceleration(cronUploadInfo.getAcceleration());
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
    public C2396391Ikk addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ Message.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
    public C2396391Ikk setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        super.setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public /* bridge */ /* synthetic */ AbstractMessageLite.Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        mergeFrom(codedInputStream, extensionRegistryLite);
        return this;
    }

    @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
    public C2396391Ikk mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        try {
            try {
                DeviceInfo.CronUploadInfo partialFrom = DeviceInfo.CronUploadInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (partialFrom != null) {
                    mergeFrom(partialFrom);
                }
                return this;
            } catch (InvalidProtocolBufferException e) {
                CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$CronUploadInfo$Builder", "merf", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                DeviceInfo.CronUploadInfo cronUploadInfo = (DeviceInfo.CronUploadInfo) e.getUnfinishedMessage();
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
    public C2396391Ikk setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
        super.setRepeatedField(fieldDescriptor, i, obj);
        return this;
    }
}
