package com.bytedance.android.anniex.ability.service;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.base.service.IAnnieXService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class IAnnieXBizPropsProvider implements IAnnieXService {
    public void LIZ(Map<String, Object> originProps, KitType kitType, String bid, Uri uri) {
        Intrinsics.checkNotNullParameter(originProps, "originProps");
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    public Map<String, Object> LIZIZ(KitType kitType, String bid, Uri uri) {
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public Map<String, Object> LIZJ(String str, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return null;
    }

    public Map<String, Object> LIZLLL(String bid, KitType kitType, Context context) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        return null;
    }
}
