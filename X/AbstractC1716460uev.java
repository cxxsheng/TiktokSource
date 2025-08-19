package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0uev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1716460uev extends AbstractC1859420yNV {
    public final AbstractC1859050yMu LJ;
    public final Conversation LJFF;

    public abstract String LJIIJ();

    public abstract String LJIIJJI();

    public abstract String LJIIL(int i);

    public abstract String LJIILIIL();

    public abstract int LJIILJJIL();

    public abstract void LJIILL(int i, Function1<? super CharSequence, Unit> function1);

    public abstract void LJIILLIIL(int i, Function1<? super CharSequence, Unit> function1);

    public abstract void LJIJI();

    public final CharSequence LJIJ() {
        String str;
        Map<String, String> localExt = this.LJFF.getLocalExt();
        String str2 = null;
        if (localExt != null) {
            str = localExt.get("a:s_milestone_hint_4_fans");
        } else {
            str = null;
        }
        Map<String, String> localKV = this.LJFF.getLocalKV();
        if (localKV != null) {
            str2 = localKV.get("a:s_milestone_hint_4_fans");
        }
        if (str != null && str.length() > 0 && (str2 == null || str2.length() <= 0 || !Intrinsics.areEqual(str2, str))) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            if (listSplit$default.size() >= 3 && Intrinsics.areEqual(listSplit$default.get(0), LJIIJ())) {
                String str3 = (String) listSplit$default.get(1);
                if (System.currentTimeMillis() <= C522410KUa.LJ((String) listSplit$default.get(2))) {
                    return str3;
                }
            }
        }
        return "";
    }

    @Override // X.AbstractC1859420yNV
    public final void LIZIZ(int i, Function1<? super CharSequence, Unit> hintGetCallBack) {
        Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
        ConversationCoreInfo coreInfo = this.LJFF.getCoreInfo();
        if (coreInfo != null && coreInfo.getOwner() == C568800MCl.LIZLLL()) {
            LJIILLIIL(i, hintGetCallBack);
        } else {
            LJIILL(i, hintGetCallBack);
        }
    }

    public final CharSequence LJIIIZ(int i, int i2) {
        String strLJIIL;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(LJIILIIL());
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        spannableStringBuilder.append((CharSequence) strRelease);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i), 0, strRelease.length(), 33);
        if (1 <= i2) {
            if (i2 < 10) {
                strLJIIL = LJIIJJI();
            } else {
                strLJIIL = LJIIL(i2);
            }
            spannableStringBuilder.append((CharSequence) strLJIIL);
            return spannableStringBuilder;
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1716460uev(Context context, Conversation conversation, AbstractC1859050yMu session) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.LJ = session;
        this.LJFF = conversation;
    }

    public final void LJIIZILJ(final int i, final String key, final Function1 hintGetCallBack) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
        String conversationId = this.LJFF.getConversationId();
        Map<String, String> localExt = this.LJFF.getLocalExt();
        List listSplit$default = null;
        if (localExt != null && (str = localExt.get(key)) != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        }
        if (listSplit$default != null) {
            if ((!listSplit$default.isEmpty()) && ((CharSequence) listSplit$default.get(0)).length() > 0) {
                C1745320vPT.LIZ().LJIIIIZZ(conversationId, (String) listSplit$default.get(0), new IRequestListener<Message>() { // from class: X.0ueu
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        hintGetCallBack.invoke("");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onSuccess(com.bytedance.im.core.model.Message r12) {
                        /*
                            r11 = this;
                            com.bytedance.im.core.model.Message r12 = (com.bytedance.im.core.model.Message) r12
                            X.0uev r4 = r11.a
                            java.lang.String r3 = r2
                            int r2 = r3
                            r4.getClass()
                            java.lang.String r0 = "key"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                            if (r12 == 0) goto L7d
                            java.util.Map r1 = r12.getExt()
                            if (r1 == 0) goto L7d
                            java.lang.String r0 = "a:milestone_wish"
                            java.lang.Object r5 = r1.get(r0)
                            java.lang.String r5 = (java.lang.String) r5
                            if (r5 == 0) goto L7d
                            java.lang.String r0 = ":"
                            java.lang.String[] r6 = new java.lang.String[]{r0}
                            r7 = 0
                            r9 = 6
                            r10 = 0
                            r8 = r7
                            java.util.List r8 = kotlin.text.StringsKt.split$default(r5, r6, r7, r8, r9, r10)
                            if (r8 == 0) goto L7d
                            int r1 = r8.size()
                            r0 = 3
                            if (r1 < r0) goto L7d
                            com.bytedance.im.core.model.Conversation r9 = r4.LJFF
                            r0 = 0
                            java.lang.Object r0 = r8.get(r0)
                            java.lang.String r0 = (java.lang.String) r0
                            r7 = -1
                            int r6 = X.C522410KUa.LIZIZ(r7, r0)
                            r0 = 2
                            java.lang.Object r0 = r8.get(r0)
                            java.lang.String r0 = (java.lang.String) r0
                            long r0 = X.C522410KUa.LJ(r0)
                            r4.LJIILJJIL()
                            java.lang.String r5 = "for_hint"
                            boolean r0 = X.C579210Mgu.LIZ(r9, r6, r0, r5)
                            if (r0 == 0) goto L7d
                            r0 = 1
                            java.lang.Object r0 = r8.get(r0)
                            java.lang.String r0 = (java.lang.String) r0
                            int r0 = X.C522410KUa.LIZIZ(r7, r0)
                            java.lang.CharSequence r1 = r4.LJIIIIZZ(r0, r12, r3, r2)
                        L6c:
                            boolean r0 = android.text.TextUtils.isEmpty(r1)
                            if (r0 != 0) goto L77
                            X.0uev r0 = r11.a
                            r0.LJIJI()
                        L77:
                            kotlin.jvm.functions.Function1<java.lang.CharSequence, kotlin.Unit> r0 = r4
                            r0.invoke(r1)
                            return
                        L7d:
                            java.lang.String r1 = ""
                            goto L6c
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1716450ueu.onSuccess(java.lang.Object):void");
                    }
                });
                return;
            } else {
                hintGetCallBack.invoke("");
                return;
            }
        }
        hintGetCallBack.invoke("");
    }

    public CharSequence LJIIIIZZ(int i, Message message, String key, int i2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(key, "key");
        if (i == -1 || i <= 0) {
            return "";
        }
        if (!message.isRecalled()) {
            return LJIIIZ(i2, i);
        }
        if (i == 1) {
            ConversationExtKt.LLLFZ(this.LJFF, key, "", null);
            return "";
        }
        return LJIIIZ(i2, i);
    }
}
