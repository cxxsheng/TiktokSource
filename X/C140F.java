package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("follow_feed_quick_comment_emoji_list")
/* renamed from: X.140F, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C140F {
    public static final C140F LIZ = new C140F();

    @Group(isDefault = true)
    public static final C140G[] LIZIZ;

    static {
        C140G c140g = new C140G();
        c140g.LIZLLL("[赞]");
        c140g.LIZJ("[赞][赞][赞]");
        C140G c140g2 = new C140G();
        c140g2.LIZLLL("[笑哭]");
        c140g2.LIZJ("[笑哭][笑哭][笑哭]");
        C140G c140g3 = new C140G();
        c140g3.LIZLLL("[鼓掌]");
        c140g3.LIZJ("[鼓掌][鼓掌][鼓掌]");
        LIZIZ = new C140G[]{c140g, c140g2, c140g3};
    }
}
