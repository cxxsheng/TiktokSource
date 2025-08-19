package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("anti_addict_notice_strategy")
/* renamed from: X.0kIJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318040kIJ {
    public static final C1318040kIJ LIZ = new C1318040kIJ();

    @Group(isDefault = true, value = "默认(抖音开，抖极/火山关，乐购(商城)默认关)")
    public static final int LIZIZ = -1;
    public static final int LIZJ = ABManager.getInstance().getIntValue(true, "anti_addict_notice_strategy", 31744, -1);
}
