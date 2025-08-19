package X;

import com.bytedance.usergrowth.data.deviceinfo.DeviceInfo;
import com.google.protobuf.MessageOrBuilder;
import java.util.List;

/* renamed from: X.1IiJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public interface InterfaceC2394881IiJ extends MessageOrBuilder {
    DeviceInfo.AppIconLocation getAppIconLocation();

    InterfaceC2394581Ihp getAppIconLocationOrBuilder();

    DeviceInfo.InstallApp getAppList(int i);

    int getAppListCount();

    List<DeviceInfo.InstallApp> getAppListList();

    DeviceInfo.AppListNotUploadReason getAppListNotUploadReason();

    InterfaceC2394621Iht getAppListNotUploadReasonOrBuilder();

    InterfaceC2394791IiA getAppListOrBuilder(int i);

    List<? extends InterfaceC2394791IiA> getAppListOrBuilderList();

    DeviceInfo.AppListUploadType getAppListUploadType();

    InterfaceC2394631Ihu getAppListUploadTypeOrBuilder();

    DeviceInfo.AppLocationInfo getAppLocationInfoList(int i);

    int getAppLocationInfoListCount();

    List<DeviceInfo.AppLocationInfo> getAppLocationInfoListList();

    InterfaceC2394591Ihq getAppLocationInfoListOrBuilder(int i);

    List<? extends InterfaceC2394591Ihq> getAppLocationInfoListOrBuilderList();

    DeviceInfo.AudioInfo getAudioInfo();

    InterfaceC2394601Ihr getAudioInfoOrBuilder();

    DeviceInfo.DeviceUuid getDeviceUuidList(int i);

    int getDeviceUuidListCount();

    List<DeviceInfo.DeviceUuid> getDeviceUuidListList();

    InterfaceC2394611Ihs getDeviceUuidListOrBuilder(int i);

    List<? extends InterfaceC2394611Ihs> getDeviceUuidListOrBuilderList();

    DeviceInfo.Font getFont();

    DeviceInfo.FontInfo getFontInfo();

    InterfaceC2394541Ihl getFontInfoOrBuilder();

    InterfaceC2394551Ihm getFontOrBuilder();

    DeviceInfo.ModelInfo getModelInfo();

    InterfaceC2394721Ii3 getModelInfoOrBuilder();

    DeviceInfo.NetworkType getNetworkTypes(int i);

    int getNetworkTypesCount();

    List<DeviceInfo.NetworkType> getNetworkTypesList();

    InterfaceC2394561Ihn getNetworkTypesOrBuilder(int i);

    List<? extends InterfaceC2394561Ihn> getNetworkTypesOrBuilderList();

    DeviceInfo.PreinstallFile getPreinstallFileList(int i);

    int getPreinstallFileListCount();

    List<DeviceInfo.PreinstallFile> getPreinstallFileListList();

    InterfaceC2394661Ihx getPreinstallFileListOrBuilder(int i);

    List<? extends InterfaceC2394661Ihx> getPreinstallFileListOrBuilderList();

    DeviceInfo.PreinstallPath getPreinstallPath();

    InterfaceC2394651Ihw getPreinstallPathOrBuilder();

    DeviceInfo.RecentApp getRecentAppList(int i);

    int getRecentAppListCount();

    List<DeviceInfo.RecentApp> getRecentAppListList();

    InterfaceC2394681Ihz getRecentAppListOrBuilder(int i);

    List<? extends InterfaceC2394681Ihz> getRecentAppListOrBuilderList();

    DeviceInfo.SimSerial getSimSerial(int i);

    int getSimSerialCount();

    List<DeviceInfo.SimSerial> getSimSerialList();

    InterfaceC2394671Ihy getSimSerialOrBuilder(int i);

    List<? extends InterfaceC2394671Ihy> getSimSerialOrBuilderList();

    DeviceInfo.Theme getTheme();

    InterfaceC2394641Ihv getThemeOrBuilder();

    boolean hasAppIconLocation();

    boolean hasAppListNotUploadReason();

    boolean hasAppListUploadType();

    boolean hasAudioInfo();

    boolean hasFont();

    boolean hasFontInfo();

    boolean hasModelInfo();

    boolean hasPreinstallPath();

    boolean hasTheme();
}
