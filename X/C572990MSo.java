package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContentKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MSo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C572990MSo extends C577040MdP<ExchangeVideoContent> {
    @Override // X.C577040MdP, X.C0MXR
    public final Object LJ() {
        ExchangeMediaContent exchangeMediaContent = (ExchangeMediaContent) super.LJ();
        if (exchangeMediaContent != null) {
            exchangeMediaContent.isChangeView = true;
            return exchangeMediaContent;
        }
        return null;
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILIIL */
    public final BaseContent LJ() {
        ExchangeMediaContent exchangeMediaContent = (ExchangeMediaContent) super.LJ();
        if (exchangeMediaContent != null) {
            exchangeMediaContent.isChangeView = true;
            return exchangeMediaContent;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C572990MSo(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100052)) {
            return new C572980MSn(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() != 116) {
            return false;
        }
        ExchangeMediaContent exchangeMediaContent = (ExchangeMediaContent) CommonExtKt.LJJJZ(eachMsg, StoryVideoContent.class, true);
        if (C20456814uR.LIZIZ(eachMsg) && ExchangeMediaContentKt.isGroupPFPType(exchangeMediaContent)) {
            return false;
        }
        return !eachMsg.isRecalled();
    }
}
