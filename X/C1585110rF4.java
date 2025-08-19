package X;

import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.widget.text.ILiveSpan;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddleWareHostEmoji;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;

/* renamed from: X.0rF4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585110rF4 {
    public static C1585110rF4 LIZJ;
    public final C1584080rDP LIZ = new Object() { // from class: X.0rDP
    };
    public final C1585120rF5 LIZIZ = new C1585120rF5();

    public static C1585110rF4 LIZ() {
        if (LIZJ == null) {
            LIZJ = new C1585110rF4();
        }
        return LIZJ;
    }

    public final void LIZIZ(SpannableString spannableString, int i) {
        this.LIZIZ.getClass();
        Iterator it = ((ArrayList) C1585120rF5.LIZJ(spannableString)).iterator();
        while (it.hasNext()) {
            C1585140rF7 c1585140rF7 = (C1585140rF7) it.next();
            Drawable drawable = c1585140rF7.LIZ;
            if (drawable != null) {
                C1585120rF5.LIZ(spannableString, drawable, c1585140rF7.LIZIZ, c1585140rF7.LIZJ, (int) (C1586550rHO.LIZ(drawable, i) + 0.5f), i, null);
            }
        }
    }

    public final SpannableString LIZJ(CharSequence charSequence, float f) {
        boolean z;
        this.LIZIZ.getClass();
        if (charSequence == null) {
            return null;
        }
        ILiveSpan[] iLiveSpanArr = new ILiveSpan[0];
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            C2225308gy[] c2225308gyArr = (C2225308gy[]) spannable.getSpans(0, charSequence.length(), C2225308gy.class);
            if (c2225308gyArr != null && c2225308gyArr.length > 0) {
                for (C2225308gy c2225308gy : c2225308gyArr) {
                    spannable.removeSpan(c2225308gy);
                }
            }
            iLiveSpanArr = (ILiveSpan[]) spannable.getSpans(0, charSequence.length(), ILiveSpan.class);
        }
        SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
        try {
            Matcher matcher = C1585120rF5.LIZIZ.matcher(charSequence);
            while (matcher.find()) {
                String strGroup = matcher.group();
                int iStart = matcher.start();
                int iEnd = matcher.end();
                if (new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_INPUT_EMOJI_PARSE_IGNORE_LIVESPAN
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    int length = iLiveSpanArr.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            ILiveSpan iLiveSpan = iLiveSpanArr[i];
                            int spanStart = spannableStringValueOf.getSpanStart(iLiveSpan);
                            int spanEnd = spannableStringValueOf.getSpanEnd(iLiveSpan);
                            if (iLiveSpan.canIgnoreEmojiSpanReplace() && iStart >= spanStart && iEnd <= spanEnd) {
                                z = true;
                                break;
                            }
                            i++;
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (z) {
                    }
                }
                Drawable realDrawable = ((IMiddleWareHostEmoji) ServiceManager.getService(IMiddleWareHostEmoji.class)).getRealDrawable(strGroup);
                if (realDrawable != null) {
                    C1585120rF5.LIZ(spannableStringValueOf, realDrawable, iStart, iEnd, (int) (C1586550rHO.LIZ(realDrawable, f) + 0.5f), (int) (0.5f + f), String.valueOf(charSequence.subSequence(iStart, iEnd)));
                }
            }
            return spannableStringValueOf;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.em.eng.hos10", "paemwfonsi", "java/lang/Exception", ProfileManager.VERSION);
            return spannableStringValueOf;
        }
    }
}
