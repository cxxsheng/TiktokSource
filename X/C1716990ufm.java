package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ufm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716990ufm {
    public static final C1717030ufq LIZ(final View rootView, final SessionInfo sessionInfo, final Function0<Unit> function0, final Function0<Unit> function02, final Function1<? super C1717030ufq, Unit> function1) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (C568870MCs.LIZ) {
            return new C1717030ufq(rootView, sessionInfo, function0, function02, function1) { // from class: X.0ufn
                public final SmartImageView l;

                @Override // X.C1717030ufq
                public final void LIZIZ(boolean z) {
                }

                @Override // X.C1717030ufq
                public final String LIZLLL(HalfFastReplyInfo refInfo) {
                    Intrinsics.checkNotNullParameter(refInfo, "refInfo");
                    String title = refInfo.getTitle();
                    if (title == null) {
                        return "回复";
                    }
                    return title;
                }

                @Override // X.C1717030ufq
                public final void LJ(HalfFastReplyInfo refInfo) {
                    IMUrlModel coverUrl;
                    Intrinsics.checkNotNullParameter(refInfo, "refInfo");
                    SmartImageView smartImageView = this.l;
                    if (smartImageView != null) {
                        ExternalRefInfo externalRef = refInfo.getExternalRef();
                        if (externalRef != null) {
                            coverUrl = externalRef.getCoverUrl();
                        } else {
                            coverUrl = null;
                        }
                        C0MNG.LIZIZ(smartImageView, coverUrl, false);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(rootView, sessionInfo, function0, function02, function1);
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                    Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                    this.l = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b3);
                }
            };
        }
        return new C1717030ufq(rootView, sessionInfo, function0, function02, function1);
    }

    public static final C1716960ufj LIZIZ(final View rootView, final boolean z, final Function0<Unit> function0, final Function0<Unit> function02, final Function1<? super C1716960ufj, Unit> function1) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (C568870MCs.LIZ) {
            return new C1716960ufj(rootView, z, function0, function02, function1) { // from class: X.0ufl
                public boolean p;

                @Override // X.C1716960ufj
                public final void LIZIZ(boolean z2) {
                }

                @Override // X.C1716960ufj, X.InterfaceC1716930ufg
                public final void updateByCurMsg() {
                    onMsgAwemeStatusChange(this.j);
                }

                @Override // X.C1716960ufj, X.InterfaceC1716930ufg
                public final boolean onMsgAwemeStatusChange(Message message) {
                    Long lValueOf;
                    Long lValueOf2 = null;
                    if (message != null) {
                        lValueOf = Long.valueOf(message.getMsgId());
                    } else {
                        lValueOf = null;
                    }
                    Message message2 = this.j;
                    if (message2 != null) {
                        lValueOf2 = Long.valueOf(message2.getMsgId());
                    }
                    if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
                        return false;
                    }
                    if (message != null) {
                        if (C1732790v5G.LJIIIIZZ(message) == this.p) {
                            return false;
                        }
                        bindView(message);
                    }
                    return true;
                }

                /* JADX WARN: Removed duplicated region for block: B:96:0x0163  */
                @Override // X.C1716960ufj
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJII(com.bytedance.im.core.model.Message r9, com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r10) {
                    /*
                        Method dump skipped, instructions count: 526
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1716980ufl.LJII(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint):void");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(rootView, z, function0, function02, function1);
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                    this.k = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b3);
                    this.p = true;
                }
            };
        }
        return new C1716960ufj(rootView, z, function0, function02, function1);
    }
}
