package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ImThreadSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MNU, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MNU extends C577040MdP<BaseContent> {
    @Override // X.C577040MdP, X.C0MXR
    public final Object LIZLLL() {
        return LJ();
    }

    @Override // X.C577040MdP
    /* renamed from: LJIIL */
    public final BaseContent LIZLLL() {
        return LJ();
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public final SystemContent LJ() {
        return C577340Mdt.LJ(this.LIZ, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MNU(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return new C0MNR(injectionAware, this);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (!eachMsg.isRecalled() || !MessageExtKt.LJIIIIZZ(eachMsg) || !ImThreadSetting.LIZ()) {
            return false;
        }
        return true;
    }
}
