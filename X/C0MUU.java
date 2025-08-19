package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUU, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MUU extends C577040MdP<AudioContent> {
    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        return false;
    }

    @Override // X.C577040MdP, X.C0MXR
    public final Object LIZLLL() {
        return C577340Mdt.LIZJ(this.LIZ);
    }

    @Override // X.C577040MdP, X.C0MXR
    public final Object LJ() {
        return C577340Mdt.LIZJ(this.LIZ);
    }

    @Override // X.C577040MdP
    /* renamed from: LJIIL */
    public final BaseContent LIZLLL() {
        return C577340Mdt.LIZJ(this.LIZ);
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILIIL */
    public final BaseContent LJ() {
        return C577340Mdt.LIZJ(this.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MUU(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
