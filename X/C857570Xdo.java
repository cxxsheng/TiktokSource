package X;

import com.bytedance.oscar.api.director.AccountInfo;
import com.bytedance.oscar.api.director.DirectorModuleApi;
import com.bytedance.oscar.logger.LLog;

/* renamed from: X.0Xdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857570Xdo implements DirectorModuleApi {
    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public final void addKillAppGesture() {
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public final void deleteRecordPermission() {
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public final AccountInfo getPersonalAccountList(String str) {
        return null;
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public final AccountInfo getPublicAccountList() {
        return null;
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public final String getUserAccountName() {
        return "";
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public final boolean isCapturing() {
        return false;
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public final boolean saveAccountInfo(String str, String str2, String str3, String str4, int i) {
        return false;
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public final String saveToLocal(String str, String str2, String str3, String str4, boolean z) {
        return null;
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public final void startRecord() {
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public final void uploadGestureData() {
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public final DirectorModuleApi.CaptureType finishCapture() {
        return DirectorModuleApi.CaptureType.UNKNOWN;
    }

    @Override // com.bytedance.oscar.api.director.DirectorModuleApi
    public final void startCapture() {
        LLog.LJIIIZ.getClass();
        LLog.LJIIIIZZ("DirectorModuleNoop", "DirectorModuleNoop startCapture", new Object[0]);
    }
}
