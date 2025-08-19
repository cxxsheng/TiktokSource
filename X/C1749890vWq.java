package X;

import Y.AConsumerS121S0100000_34;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.p029switch.ConsecutiveChatSwitchApi;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS32S0310000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vWq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1749890vWq {
    public static final void LIZIZ(SwitchCompat switchCompat, boolean z) {
        if (switchCompat.isAttachedToWindow() && switchCompat.isChecked() != z) {
            switchCompat.setChecked(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(com.bytedance.im.core.model.Conversation r7, java.lang.String r8) {
        /*
            r4 = 0
            if (r7 == 0) goto L68
            com.bytedance.im.core.model.ConversationSettingInfo r0 = r7.getSettingInfo()
        L7:
            java.lang.String r2 = ""
            if (r0 != 0) goto L46
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r8)
            if (r0 == 0) goto L66
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            if (r8 != 0) goto L1d
            r8 = r2
        L1d:
            java.lang.String r3 = r0.getCachedSwitchValue(r8)
        L21:
            r6 = 0
            if (r3 == 0) goto L44
            int r0 = r3.length()
            if (r0 == 0) goto L44
            r0 = 0
        L2b:
            r5 = 24
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.STREAK
            if (r7 == 0) goto L42
            java.lang.String r1 = r7.getConversationId()
        L37:
            java.lang.String r0 = "getConsecutiveChatSwitch global"
            X.C1749990vX0.LIZ(r2, r0, r1, r4, r5)
            int r0 = X.C1730140v0z.LIZ
            if (r0 != 0) goto L41
            r6 = 1
        L41:
            return r6
        L42:
            r1 = r4
            goto L37
        L44:
            r0 = 1
            goto L2b
        L46:
            java.util.Map r1 = r0.getExt()
            if (r1 == 0) goto L66
            java.lang.String r0 = "a:consecutive_conv_switch_off"
            java.lang.Object r3 = r1.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L66
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            if (r8 != 0) goto L62
            r8 = r2
        L62:
            r0.updateSwitchValue(r8, r3)
            goto L21
        L66:
            r3 = r4
            goto L21
        L68:
            r0 = r4
            goto L7
        L6a:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.STREAK
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getConsecutiveChatSwitch: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r7 == 0) goto L8e
            java.lang.String r0 = r7.getConversationId()
        L82:
            X.C1749990vX0.LIZ(r2, r1, r0, r4, r5)
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            r0 = r0 ^ 1
            return r0
        L8e:
            r0 = r4
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1749890vWq.LIZ(com.bytedance.im.core.model.Conversation, java.lang.String):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0vWr] */
    public static final void LIZJ(WeakReference switchRef, Conversation conversation, boolean z, Function1 function1) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(switchRef, "switchRef");
        IMModuleTag iMModuleTag = IMModuleTag.STREAK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateConsecutiveChatSwitch to: ");
        sb.append(z);
        C1749990vX0.LIZ(iMModuleTag, StringBuilderCache.release(sb), conversation.getConversationId(), null, 24);
        if (LIZ(conversation, conversation.getConversationId()) == z) {
            function1.invoke(Boolean.TRUE);
            return;
        }
        final int i = !z ? 1 : 0;
        TextView textView = (TextView) switchRef.get();
        if (textView != null) {
            textView.setEnabled(false);
        }
        ConsecutiveChatSwitchApi.LIZ.getClass();
        ConsecutiveChatSwitchApi value = ConsecutiveChatSwitchApi.Companion.LIZIZ.getValue();
        final long conversationShortId = conversation.getConversationShortId();
        value.setConsecutiveChatSwitch(new Object(conversationShortId, i) { // from class: X.0vWr

            @SerializedName("conv_short_id")
            public final long LIZ;

            @SerializedName("switch_status")
            public final int LIZIZ;

            {
                this.LIZ = conversationShortId;
                this.LIZIZ = i;
            }
        }).subscribeOn(ImThreadManager.LIZLLL()).observeOn(Schedulers.from(MainThreadExecutor.INSTANCE)).subscribe(new AConsumerS121S0100000_34(new ALambdaS32S0310000_34(switchRef, (WeakReference<SwitchCompat>) conversation, (Conversation) z, (boolean) function1, (Function1<? super Boolean, Unit>) 3), 111), new AConsumerS121S0100000_34(new ALambdaS32S0310000_34(switchRef, (WeakReference<SwitchCompat>) conversation, (Conversation) z, (boolean) function1, (Function1<? super Boolean, Unit>) 4), 111));
    }
}
