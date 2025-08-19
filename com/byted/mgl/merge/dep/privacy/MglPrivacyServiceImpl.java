package com.byted.mgl.merge.dep.privacy;

import com.byted.mgl.merge.dep.privacy.audio.PrivacyAudioImpl;
import com.byted.mgl.merge.dep.privacy.camera.PrivacyCameraImpl;
import com.byted.mgl.merge.dep.privacy.clipboard.PrivacyClipboardImpl;
import com.byted.mgl.merge.dep.privacy.device.PrivacyDeviceInfoImpl;
import com.byted.mgl.merge.dep.privacy.installer.PrivacyInstallerImpl;
import com.byted.mgl.merge.dep.privacy.location.PrivacyLocationImpl;
import com.byted.mgl.merge.dep.privacy.media.PrivacyMediaImpl;
import com.byted.mgl.merge.dep.privacy.permission.PrivacyPermissionImpl;
import com.byted.mgl.merge.dep.privacy.security.SecurityBridgeControlImpl;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.audio.IPrivacyAudio;
import com.byted.mgl.merge.service.api.privacy.camera.IPrivacyCamera;
import com.byted.mgl.merge.service.api.privacy.clipboard.IPrivacyClipboard;
import com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo;
import com.byted.mgl.merge.service.api.privacy.installer.IPrivacyInstaller;
import com.byted.mgl.merge.service.api.privacy.location.IPrivacyLocation;
import com.byted.mgl.merge.service.api.privacy.media.IPrivacyMedia;
import com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission;
import com.byted.mgl.merge.service.api.privacy.security.ISecurityBridgeControl;

/* loaded from: classes30.dex */
public class MglPrivacyServiceImpl implements IMglPrivacyService {
    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public IPrivacyAudio getAudioDelegate() {
        return PrivacyAudioImpl.INSTANCE;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public ISecurityBridgeControl getBridgeControlDelegate() {
        return SecurityBridgeControlImpl.INSTANCE;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public IPrivacyCamera getCameraDelegate() {
        return PrivacyCameraImpl.INSTANCE;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public IPrivacyClipboard getClipboardDelegate() {
        return PrivacyClipboardImpl.INSTANCE;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public IPrivacyDeviceInfo getDeviceInfoDelegate() {
        return PrivacyDeviceInfoImpl.INSTANCE;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public IPrivacyInstaller getInstallerDelegate() {
        return PrivacyInstallerImpl.INSTANCE;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public IPrivacyLocation getLocationDelegate() {
        return PrivacyLocationImpl.INSTANCE;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public IPrivacyMedia getMediaDelegate() {
        return PrivacyMediaImpl.INSTANCE;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public IPrivacyPermission getPermissionDelegate() {
        return PrivacyPermissionImpl.INSTANCE;
    }
}
