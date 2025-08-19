package X;

import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.card.LocalMessageMangerInitHelperSingleChat;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0utf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725600utf extends LocalMessageMangerInitHelperSingleChat {
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.card.LocalMessageMangerInitHelperSingleChat
    public final boolean LIZ() {
        if (this.LJIIIIZZ && this.LJIIIZ && this.LJIIJ) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.card.LocalMessageMangerInitHelperSingleChat
    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the initGroupBusinessDone ");
        sb.append(this.LJIIIZ);
        sb.append(" isGroupInfoFetchDone ");
        sb.append(this.LJIIIIZZ);
        sb.append(" isUserActiveStatusFetchedDone ");
        sb.append(this.LJIIJ);
        IMLog.i(StringBuilderCache.release(sb));
        super.LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1725600utf(WeakHandler weakHandler, C1725620uth initCallback) {
        super(weakHandler, initCallback);
        Intrinsics.checkNotNullParameter(weakHandler, "weakHandler");
        Intrinsics.checkNotNullParameter(initCallback, "initCallback");
    }
}
