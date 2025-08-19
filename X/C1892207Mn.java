package X;

import com.bytedance.android.livesdk.dislike.ItemType;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Mn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1892207Mn extends C07MS {
    public final C1892307Mo LIZJ;

    @Override // X.C07MS
    public final boolean LIZ(C07MS item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!(item instanceof C1892207Mn)) {
            return false;
        }
        C1892307Mo c1892307Mo = ((C1892207Mn) item).LIZJ;
        C1892307Mo setting = this.LIZJ;
        c1892307Mo.getClass();
        Intrinsics.checkNotNullParameter(setting, "setting");
        if (setting.LIZJ != c1892307Mo.LIZJ || setting.LIZIZ != c1892307Mo.LIZIZ || setting.LIZ != c1892307Mo.LIZ) {
            return false;
        }
        return super.LIZ(item);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1892207Mn(C1892307Mo notificationSettingVO, OptionAction optionAction, ItemType identity) {
        super(identity, optionAction);
        Intrinsics.checkNotNullParameter(notificationSettingVO, "notificationSettingVO");
        Intrinsics.checkNotNullParameter(optionAction, "optionAction");
        Intrinsics.checkNotNullParameter(identity, "identity");
        this.LIZJ = notificationSettingVO;
    }
}
