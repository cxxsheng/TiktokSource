package X;

import com.bytedance.im.core.db.ICondition;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.14tQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C20450514tQ implements ICondition {
    public final /* synthetic */ int LIZ;

    @Override // com.bytedance.im.core.db.ICondition
    public final boolean check(ICursor iCursor) {
        return !iCursor.getString(this.LIZ).contains(Constants.COLON_SEPARATOR);
    }
}
