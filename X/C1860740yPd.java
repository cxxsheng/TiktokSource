package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.emoji.view.EmojiSpan;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession;
import com.ss.android.ugc.aweme.im.service.experiment.ImSessionHintEmojiCountSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860740yPd {
    public static final Pattern LIZ;

    static {
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\[)([^\\[\\]]+)(])");
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
        LIZ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
    }

    public static void LIZJ(final Function0 hintGetCallBack) {
        Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            hintGetCallBack.invoke();
        } else {
            C580930Mjg.LIZIZ(new Runnable(hintGetCallBack) { // from class: X.0yQ1
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(hintGetCallBack, "function");
                    this.a = hintGetCallBack;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }

    @JvmStatic
    public static final String LIZLLL(AbstractC1859050yMu mSession) {
        Intrinsics.checkNotNullParameter(mSession, "mSession");
        if (mSession.LJJ() == 0) {
            ChatSession chatSession = (ChatSession) mSession;
            String strLIZLLL = C1850920y9n.LIZLLL(chatSession);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getUserName: name=");
            sb.append(strLIZLLL);
            sb.append(" time=");
            sb.append(chatSession.LJIL());
            StringBuilderCache.release(sb);
            return strLIZLLL;
        }
        if (mSession.LJJ() == 1) {
            ChatSession chatSession2 = (ChatSession) mSession;
            String strLIZLLL2 = C1850920y9n.LIZLLL(chatSession2);
            if (strLIZLLL2 != null) {
                return strLIZLLL2;
            }
            return chatSession2.LJIIIZ();
        }
        return mSession.LJIIIZ();
    }

    public static List LIZIZ(Context context, CharSequence charSequence, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (charSequence == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int size = ((ArrayList) EmojiViewHelper.LJIIL(context, charSequence.toString(), null)).size();
        if (!TextUtils.isEmpty(charSequence) && size > 0) {
            ArrayList arrayList = new ArrayList();
            try {
                Matcher matcher = LIZ.matcher(charSequence);
                while (matcher.find()) {
                    int iStart = matcher.start();
                    int iEnd = matcher.end();
                    String strGroup = matcher.group();
                    Intrinsics.checkNotNull(strGroup);
                    arrayList.add(new C1860960yPz(iStart + i, iEnd + i, strGroup));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ses.hin.ses2", "chemo3", "java/lang/Exception", ProfileManager.VERSION);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static CharSequence LIZ(AppCompatTextView textView, CharSequence charSequence, Context context) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(context, "context");
        if (charSequence == null) {
            return null;
        }
        List listLJIIL = EmojiViewHelper.LJIIL(context, charSequence.toString(), null);
        ArrayList arrayList = (ArrayList) listLJIIL;
        int size = arrayList.size();
        if (!TextUtils.isEmpty(charSequence) && size > 0) {
            SpannableString spannableString = new SpannableString(charSequence);
            EmojiSpan[] emojiSpanArr = (EmojiSpan[]) spannableString.getSpans(0, charSequence.length(), EmojiSpan.class);
            if (emojiSpanArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (emojiSpanArr.length != size) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int length = emojiSpanArr.length;
                for (int i = 0; i < length; i++) {
                    EmojiSpan emojiSpan = emojiSpanArr[i];
                    spannableString.removeSpan(emojiSpan);
                    if (i < size && !z2) {
                        CharSequence text = emojiSpan.getText();
                        Intrinsics.checkNotNull(listLJIIL);
                        Object obj = arrayList.get(i);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.CharSequence");
                        if (!TextUtils.equals(text, (CharSequence) obj)) {
                            z2 = true;
                        }
                    }
                }
                if (!z2) {
                    return charSequence;
                }
            }
            ISmallEmojiAdapter smartAdapter = EmojiServiceProxy.get().getSmartAdapter();
            try {
                Matcher matcher = LIZ.matcher(charSequence);
                for (int i2 = 0; matcher.find() && i2 <= ((Number) ImSessionHintEmojiCountSettings.LIZ.getValue()).intValue(); i2++) {
                    int iStart = matcher.start();
                    int iEnd = matcher.end();
                    String strGroup = matcher.group();
                    Drawable drawableTryGetTc21Emoji = EmojiServiceProxy.get().tryGetTc21Emoji(context, strGroup);
                    if (drawableTryGetTc21Emoji == null) {
                        strGroup.toString();
                        drawableTryGetTc21Emoji = smartAdapter.getRealDrawable(context, strGroup);
                    }
                    if (drawableTryGetTc21Emoji != null) {
                        int lineHeight = textView.getLineHeight();
                        drawableTryGetTc21Emoji.setBounds(0, 0, (int) ((lineHeight * ((drawableTryGetTc21Emoji.getIntrinsicWidth() + 0.0f) / drawableTryGetTc21Emoji.getIntrinsicHeight())) + 0.5f), lineHeight);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new EmojiSpan(drawableTryGetTc21Emoji, Integer.valueOf(iEnd - iStart), strGroup, "SessionHintHelper-checkEmoji1"), iStart, iEnd, 33);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ses.hin.ses2", "chem", "java/lang/Exception", ProfileManager.VERSION);
            }
            return spannableString;
        }
        return charSequence;
    }
}
