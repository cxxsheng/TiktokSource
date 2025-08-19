package X;

import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.internal.Setting;

/* renamed from: X.19qM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21705519qM implements TTWebSdk.ISettingListener {
    public final /* synthetic */ Setting LIZ;

    public final void LIZ() {
        this.LIZ.LJFF.countDown();
    }

    public C21705519qM(Setting setting) {
        this.LIZ = setting;
    }
}
