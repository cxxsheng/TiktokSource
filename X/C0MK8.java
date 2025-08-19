package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MK8, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MK8 extends C577040MdP<SharePoiContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MK8(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 20 && !LJIILJJIL(eachMsg)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100038)) {
            return new C0MJY(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    public static boolean LJIILJJIL(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (C570490MIy.LIZ(eachMsg)) {
            return true;
        }
        Object objLJJJZ = CommonExtKt.LJJJZ(eachMsg, SharePoiContent.class, false);
        if (TextUtils.isEmpty(eachMsg.getContent()) || objLJJJZ == null) {
            return true;
        }
        return false;
    }
}
