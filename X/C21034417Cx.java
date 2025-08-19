package X;

import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;

/* renamed from: X.17Cx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21034417Cx extends C17DC {
    public final ILinkMicBattleMessage LIZIZ;
    public final IBattleStatsMeta LIZJ;

    public C21034417Cx() {
        this(null, null, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21034417Cx(ILinkMicBattleMessage iLinkMicBattleMessage, IBattleStatsMeta iBattleStatsMeta, int i) {
        super("ShowPk");
        iLinkMicBattleMessage = (i & 1) != 0 ? null : iLinkMicBattleMessage;
        iBattleStatsMeta = (i & 2) != 0 ? null : iBattleStatsMeta;
        this.LIZIZ = iLinkMicBattleMessage;
        this.LIZJ = iBattleStatsMeta;
    }
}
