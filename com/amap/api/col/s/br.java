package com.amap.api.col.s;

import O.O;
import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes41.dex */
public abstract class br extends df {
    @Override // com.amap.api.col.s.df
    public String a() {
        if (TextUtils.isEmpty(h())) {
            return h();
        }
        String strH = h();
        Uri uri = Uri.parse(strH);
        if (uri.getAuthority().startsWith("dualstack-")) {
            return strH;
        }
        if (uri.getAuthority().startsWith("restsdk.amap.com")) {
            return uri.buildUpon().authority("dualstack-arestapi.amap.com").build().toString();
        }
        return uri.buildUpon().authority(O.C("dualstack-", uri.getAuthority())).build().toString();
    }
}
