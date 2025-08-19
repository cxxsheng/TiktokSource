package X;

import com.bytedance.android.ec.model.third.TrackParam;
import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.0DYn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345220DYn {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(TrackParam trackParam, boolean z) {
        String str;
        if (trackParam == null) {
            return;
        }
        C345230DYo c345230DYo = new C345230DYo();
        c345230DYo.f = trackParam.getCarrierType();
        c345230DYo.g = trackParam.getGroupId();
        c345230DYo.h = trackParam.getAuthorId();
        c345230DYo.b = trackParam.getCommodityId();
        c345230DYo.a = trackParam.getCommodityType();
        c345230DYo.i = trackParam.getFollowStatus();
        c345230DYo.j = trackParam.getSourcePage();
        c345230DYo.d = trackParam.getEnterFrom();
        c345230DYo.e = trackParam.getPageName();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c345230DYo.c = str;
        c345230DYo.post(null, null);
    }
}
