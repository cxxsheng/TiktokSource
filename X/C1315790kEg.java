package X;

import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.PopupWindowStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kEg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315790kEg {
    public final Keva LIZ;
    public PopupWindowStruct LIZIZ;

    public C1315790kEg() {
        Keva repo = Keva.getRepo("compliance_popup_config");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }

    public final void LIZ(PopupWindowStruct popupWindowStruct) {
        this.LIZIZ = popupWindowStruct;
        if (popupWindowStruct == null) {
            this.LIZ.erase("last_cache");
        } else {
            this.LIZ.storeString("last_cache", GsonProtectorUtils.toJson(new Gson(), popupWindowStruct));
        }
    }
}
