package com.bytedance.android.live.room.api.share;

import X.C1427140n8H;
import X.C1484160ocF;
import X.C14NT;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import io.reactivex.Single;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public interface ILiveMiddlewareShareService extends IService {
    Map<String, String> getLocalLifeShareParams(String str);

    void getQrCodeInfo(int i, String str, Function1<? super String, Unit> function1);

    Single<C1427140n8H> getShortUrl(String str);

    Single<C1427140n8H> share(C1484160ocF c1484160ocF, String str, LiveShareType liveShareType, C14NT c14nt);
}
