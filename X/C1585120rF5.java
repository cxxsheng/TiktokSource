package X;

import android.graphics.drawable.Drawable;
import android.text.Spannable;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddleWareHostEmoji;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.0rF5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585120rF5 {
    public static final Pattern LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\[[a-zA-Z0-9\\u4e00-\\u9fa5]+\\]");
    public List<BaseEmoji> LIZ;

    public static List LIZJ(CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        if (charSequence != null && charSequence.length() >= 3) {
            StringBuilder sb = new StringBuilder();
            boolean z = false;
            int i = 0;
            for (int i2 = 0; i2 < charSequence.length(); i2++) {
                char cCharAt = charSequence.charAt(i2);
                if (cCharAt == '[') {
                    sb.setLength(0);
                    sb.append('[');
                    z = true;
                    i = i2;
                } else if (cCharAt == ']') {
                    if (z) {
                        sb.append(']');
                        Drawable realDrawable = ((IMiddleWareHostEmoji) ServiceManager.getService(IMiddleWareHostEmoji.class)).getRealDrawable(sb.toString());
                        if (realDrawable != null) {
                            arrayList.add(new C1585140rF7(realDrawable, i, i2 + 1));
                        }
                        sb.setLength(0);
                        z = false;
                    }
                } else if (z) {
                    sb.append(cCharAt);
                }
            }
        }
        return arrayList;
    }

    public final List<C1585140rF7> LIZIZ(CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        try {
            Matcher matcher = LIZIZ.matcher(charSequence);
            while (matcher.find()) {
                String strGroup = matcher.group();
                int iStart = matcher.start();
                int iEnd = matcher.end();
                Drawable realDrawable = ((IMiddleWareHostEmoji) ServiceManager.getService(IMiddleWareHostEmoji.class)).getRealDrawable(strGroup);
                if (realDrawable != null) {
                    arrayList.add(new C1585140rF7(realDrawable, iStart, iEnd));
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.em.eng.hos10", "gemindli", "java/lang/Exception", ProfileManager.VERSION);
            return arrayList;
        }
    }

    public static void LIZ(Spannable spannable, Drawable drawable, int i, int i2, int i3, int i4, String str) {
        if (spannable != null && spannable.length() != 0 && i >= 0 && i <= spannable.length() && i <= i2 && i2 <= spannable.length()) {
            drawable.setBounds(0, 0, i3, i4);
            C2225308gy c2225308gy = new C2225308gy(drawable);
            c2225308gy.a = 2;
            c2225308gy.b = 2;
            c2225308gy.c = str;
            spannable.setSpan(c2225308gy, i, i2, 33);
        }
    }
}
