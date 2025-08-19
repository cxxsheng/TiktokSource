package X;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.service.HeadsetType;

@ServiceLookup("com.bytedance.android.livesdk.headset.HeadsetServiceImpl")
/* renamed from: X.0Zy4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC921090Zy4 extends IService {
    HeadsetType getHeadSetType(boolean z);

    void init(Context context);

    void startListenHeadSetChange();
}
