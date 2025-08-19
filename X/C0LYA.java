package X;

import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.im.abtest.ChatThemeCacheBugFixSetting;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeKeva;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0LYA, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LYA implements InterfaceC20452714tm {
    public static final C0LYA a;
    public static final ConcurrentHashMap<String, ChatTheme> b;

    static {
        C0LYA c0lya = new C0LYA();
        a = c0lya;
        b = new ConcurrentHashMap<>();
        if (((Boolean) ChatThemeCacheBugFixSetting.LIZ.getValue()).booleanValue()) {
            C20437814rN.LIZ().LIZ(c0lya);
        }
    }

    public static String LIZ(String themeExtKey) throws NumberFormatException {
        String str;
        Intrinsics.checkNotNullParameter(themeExtKey, "themeExtKey");
        C548800LXn c548800LXnLJ = C552350Leg.LJ(themeExtKey);
        if (c548800LXnLJ != null && (str = c548800LXnLJ.LIZ) != null) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() >= 2) {
                return (String) listSplit$default.get(1);
            }
            return null;
        }
        return null;
    }

    public static ChatTheme LIZIZ(String key) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(key, "key");
        String strLIZ = LIZ(key);
        if (strLIZ == null) {
            return null;
        }
        ChatTheme chatTheme = b.get(strLIZ);
        if (chatTheme == null) {
            Lazy lazy = ChatThemeKeva.LIZ;
            ChatTheme chatTheme2 = (ChatTheme) GsonUtil.LJ(ChatTheme.class, ((Keva) ChatThemeKeva.LIZ.getValue()).getString(strLIZ, null));
            if (chatTheme2 == null) {
                return null;
            }
            for (ChatThemeBg chatThemeBg : chatTheme2.getBgList()) {
                if (chatThemeBg != null) {
                    C552350Leg.LIZIZ(chatThemeBg);
                }
            }
            b.put(strLIZ, chatTheme2);
            return chatTheme2;
        }
        return chatTheme;
    }

    public static void LIZJ(ChatTheme chatTheme, String key) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(key, "key");
        String strLIZ = LIZ(key);
        if (strLIZ == null) {
            return;
        }
        b.put(strLIZ, chatTheme);
        Lazy lazy = ChatThemeKeva.LIZ;
        ChatThemeKeva.LIZ(strLIZ, GsonUtil.LJIIJJI(chatTheme));
    }

    @Override // X.InterfaceC20452714tm
    public final void onAccountChange(AccountChangeType type, C20440214rl c20440214rl) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (((Boolean) ChatThemeCacheBugFixSetting.LIZ.getValue()).booleanValue()) {
            b.clear();
            ((Keva) ChatThemeKeva.LIZ.getValue()).clear();
        }
    }
}
