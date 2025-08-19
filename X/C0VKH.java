package X;

import com.ss.android.ugc.aweme.account.business.subaccount.DialogType;

/* renamed from: X.0VKH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VKH {
    public static DialogType LIZ(Integer num) {
        if (num == null) {
            return DialogType.CREATE_WITH_SWITCH;
        }
        DialogType dialogType = DialogType.map.get(num);
        if (dialogType == null) {
            return DialogType.CREATE_WITH_SWITCH;
        }
        return dialogType;
    }
}
