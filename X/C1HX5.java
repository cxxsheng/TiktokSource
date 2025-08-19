package X;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.GeneratedMessageV3;

/* renamed from: X.1HX5, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HX5 {
    public static final Descriptors.Descriptor LIZ;
    public static final GeneratedMessageV3.FieldAccessorTable LIZIZ;
    public static final Descriptors.Descriptor LIZJ;
    public static final Descriptors.Descriptor LIZLLL;
    public static final GeneratedMessageV3.FieldAccessorTable LJ;
    public static final Descriptors.Descriptor LJFF;
    public static final Descriptors.Descriptor LJI;
    public static final GeneratedMessageV3.FieldAccessorTable LJII;
    public static final Descriptors.Descriptor LJIIIIZZ;
    public static final GeneratedMessageV3.FieldAccessorTable LJIIIZ;
    public static final Descriptors.Descriptor LJIIJ;
    public static Descriptors.FileDescriptor LJIIJJI;

    static {
        Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0015proto/timon_log.proto\"\u009f\u0004\n\bTimonLog\u0012\u001f\n\u0004type\u0018\u0001 \u0001(\u000e2\u0011.TimonLog.LogType\u0012\u0012\n\ntimestamps\u0018\u0002 \u0003(\u0003\u0012\u000e\n\u0006api_id\u0018\u0003 \u0001(\u0005\u0012\u0010\n\bapi_name\u0018\u0004 \u0001(\t\u0012\u0012\n\nbpea_token\u0018\u0005 \u0001(\t\u0012\u0014\n\fis_downgrade\u0018\u0006 \u0001(\b\u0012%\n\u0006params\u0018\u0007 \u0003(\u000b2\u0015.TimonLog.ParamsEntry\u0012\r\n\u0005count\u0018\b \u0001(\u0005\u0012 \n\u0006action\u0018\t \u0001(\u000e2\u0010.TimonLog.Action\u0012\u0010\n\btop_page\u0018\n \u0001(\t\u0012\u0010\n\bapp_mode\u0018\u000b \u0001(\u0005\u0012\u0012\n\nhash_token\u0018\f \u0001(\u0005\u001a-\n\u000bParamsEntry\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\t\u0012\r\n\u0005value\u0018\u0002 \u0001(\t:\u00028\u0001\"\u008b\u0001\n\u0007LogType\u0012\u000b\n\u0007Unknown\u0010\u0000\u0012\u000b\n\u0007ApiCall\u0010\u0001\u0012\r\n\tAppLaunch\u0010\u0002\u0012\u000e\n\nPageSwitch\u0010\u0003\u0012\r\n\tAppSwitch\u0010\u0004\u0012\u001b\n\u0017RequestPermissionResult\u0010\u0005\u0012\t\n\u0005Group\u0010\u0006\u0012\u0010\n\fShieldFilter\u0010\u0007\"E\n\u0006Action\u0012\u0011\n\rUnknownAction\u0010\u0000\u0012\u0013\n\u000fEnterForeground\u0010\u0001\u0012\u0013\n\u000fEnterBackground\u0010\u0002\"à\u0003\n\u000bTimonAction\u0012#\n\u0006action\u0018\u0001 \u0001(\u000e2\u0013.TimonAction.Action\u0012\u0012\n\ntimestamps\u0018\u0002 \u0003(\u0003\u0012\f\n\u0004name\u0018\u0003 \u0001(\t\u0012\u0011\n\tis_active\u0018\u0004 \u0001(\b\u00122\n\u000bpermissions\u0018\u0005 \u0003(\u000b2\u001d.TimonAction.PermissionsEntry\u001a2\n\u0010PermissionsEntry\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\t\u0012\r\n\u0005value\u0018\u0002 \u0001(\u0005:\u00028\u0001\"\u008e\u0002\n\u0006Action\u0012\u000b\n\u0007Unknown\u0010\u0000\u0012\u000f\n\u000bAppOnCreate\u0010\u0001\u0012\u0010\n\fAppOnDestroy\u0010\u0002\u0012\u0014\n\u0010ActivityOnCreate\u0010\u0003\u0012\u0015\n\u0011ActivityOnDestroy\u0010\u0004\u0012\u000e\n\nSceneEnter\u0010\u0005\u0012\r\n\tSceneExit\u0010\u0006\u0012\u0012\n\u000eInitialAppMode\u0010\u0007\u0012\u0017\n\u0013ToggleAgreedPrivacy\u0010\b\u0012\u0013\n\u000fToggleBasicMode\u0010\t\u0012\u0012\n\u000eToggleTeenMode\u0010\n\u0012\u001b\n\u0017InitialPermissionStatus\u0010\u000b\u0012\u0015\n\u0011GrantedPermission\u0010\f\"X\n\nLogPackage\u0012\u0017\n\u0004logs\u0018\u0001 \u0003(\u000b2\t.TimonLog\u0012\u001d\n\u0007actions\u0018\u0002 \u0003(\u000b2\f.TimonAction\u0012\u0012\n\nstack_tree\u0018\u0003 \u0003(\u0005\"g\n\nMapMessage\u0012)\n\u0007content\u0018\u0001 \u0003(\u000b2\u0018.MapMessage.ContentEntry\u001a.\n\fContentEntry\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\t\u0012\r\n\u0005value\u0018\u0002 \u0001(\t:\u00028\u0001B&\n\"com.bytedance.timon.protobuf.modelP\u0001b\u0006proto3"}, new Descriptors.FileDescriptor[0], new Descriptors.FileDescriptor.InternalDescriptorAssigner() { // from class: X.1HX6
            @Override // com.google.protobuf.Descriptors.FileDescriptor.InternalDescriptorAssigner
            public final ExtensionRegistry assignDescriptors(Descriptors.FileDescriptor fileDescriptor) {
                C1HX5.LJIIJJI = fileDescriptor;
                return null;
            }
        });
        Descriptors.Descriptor descriptor = LJIIJJI.getMessageTypes().get(0);
        LIZ = descriptor;
        LIZIZ = new GeneratedMessageV3.FieldAccessorTable(descriptor, new String[]{"Type", "Timestamps", "ApiId", "ApiName", "BpeaToken", "IsDowngrade", "Params", "Count", "Action", "TopPage", "AppMode", "HashToken"});
        Descriptors.Descriptor descriptor2 = descriptor.getNestedTypes().get(0);
        LIZJ = descriptor2;
        new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Key", "Value"});
        Descriptors.Descriptor descriptor3 = LJIIJJI.getMessageTypes().get(1);
        LIZLLL = descriptor3;
        LJ = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Action", "Timestamps", "Name", "IsActive", "Permissions"});
        Descriptors.Descriptor descriptor4 = descriptor3.getNestedTypes().get(0);
        LJFF = descriptor4;
        new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Key", "Value"});
        Descriptors.Descriptor descriptor5 = LJIIJJI.getMessageTypes().get(2);
        LJI = descriptor5;
        LJII = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"Logs", "Actions", "StackTree"});
        Descriptors.Descriptor descriptor6 = LJIIJJI.getMessageTypes().get(3);
        LJIIIIZZ = descriptor6;
        LJIIIZ = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Content"});
        Descriptors.Descriptor descriptor7 = descriptor6.getNestedTypes().get(0);
        LJIIJ = descriptor7;
        new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"Key", "Value"});
    }
}
