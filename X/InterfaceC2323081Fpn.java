package X;

import android.net.Uri;
import com.bytedance.ies.hunter.ability.IHunterLifecycle;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle;

/* renamed from: X.1Fpn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public interface InterfaceC2323081Fpn extends BusinessLoadLifecycle, IHunterLifecycle {
    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    void onContainerIdCallBack(String str);

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    void onFirstScreenCallBack();

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    void onLoadBulletStart(String str);

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    void onLoadBulletStart(String str, Uri uri);

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    void onLoadBusinessStart(ImDynamicPatch imDynamicPatch);

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    void onLoadClientDataParseEnd();

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    void onLoadClientDataParseStart();

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    void onLoadRawDataParseEnd();

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    void onLoadRawDataParseStart();

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    void onMeasureUpdate(int i, int i2);
}
