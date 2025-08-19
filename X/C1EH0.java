package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.base.OutAnimation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.1EH0, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EH0 {
    public final Uri LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public Boolean LIZLLL;
    public Boolean LJ;
    public boolean LJFF;
    public final String LJI;
    public final Integer LJII;
    public final Boolean LJIIIIZZ;
    public final Boolean LJIIIZ;
    public final Integer LJIIJ;
    public final String LJIIJJI;
    public Boolean LJIIL;
    public final Integer LJIILIIL;
    public final Integer LJIILJJIL;
    public final String LJIILL;
    public final OutAnimation LJIILLIIL;
    public final Boolean LJIIZILJ;

    public final Boolean LIZ(String str) {
        String queryParameter = this.LIZ.getQueryParameter(str);
        if (queryParameter != null) {
            int iHashCode = queryParameter.hashCode();
            if (iHashCode != 48) {
                if (iHashCode != 49) {
                    if (iHashCode != 3569038) {
                        if (iHashCode != 97196323 || !queryParameter.equals("false")) {
                            return null;
                        }
                    } else if (!queryParameter.equals("true")) {
                        return null;
                    }
                } else if (!queryParameter.equals(ProfileManager.VERSION)) {
                    return null;
                }
                return Boolean.TRUE;
            }
            if (!queryParameter.equals("0")) {
                return null;
            }
            return Boolean.FALSE;
        }
        return null;
    }

    public C1EH0(Uri uri) {
        Boolean boolLIZ;
        boolean z;
        OutAnimation outAnimation;
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
        this.LJFF = C1561920qdf.LJ;
        this.LJIIIIZZ = LIZ("should_full_screen");
        Boolean boolLIZ2 = LIZ("hide_status_bar");
        int i = 0;
        if ((boolLIZ2 != null && boolLIZ2.booleanValue()) || ((boolLIZ = LIZ("trans_status_bar")) != null && boolLIZ.booleanValue())) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIIZ = Boolean.valueOf(z);
        this.LJIIJ = LIZIZ("status_bar_bg_color");
        this.LJIIJJI = uri.getQueryParameter("status_font_mode");
        this.LJIIL = LIZ("hide_nav_bar");
        this.LJIILIIL = LIZIZ("nav_bar_color");
        this.LJIILJJIL = LIZIZ("title_color");
        this.LJIILL = uri.getQueryParameter(MiPushMessage.KEY_TITLE);
        this.LIZIZ = LIZIZ("container_bg_color");
        this.LIZJ = LIZIZ("loading_bg_color");
        this.LIZLLL = LIZ("show_loading");
        this.LJ = LIZ("show_error");
        String queryParameter = uri.getQueryParameter("need_out_animation");
        OutAnimation[] outAnimationArrValues = OutAnimation.values();
        int length = outAnimationArrValues.length;
        while (true) {
            if (i < length) {
                outAnimation = outAnimationArrValues[i];
                if (Intrinsics.areEqual(queryParameter, outAnimation.getValue()) || Intrinsics.areEqual(queryParameter, outAnimation.getAliasValue())) {
                    break;
                } else {
                    i++;
                }
            } else {
                outAnimation = null;
                break;
            }
        }
        this.LJIILLIIL = outAnimation;
        this.LJIIZILJ = LIZ("is_adjust_pan");
        LIZ("keyboard_adjust");
        String queryParameter2 = this.LIZ.getQueryParameter("screen_orientation");
        this.LJII = queryParameter2 != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter2) : null;
        this.LJI = this.LIZ.getQueryParameter("fps_type");
    }

    public final Integer LIZIZ(String str) {
        try {
            String queryParameter = this.LIZ.getQueryParameter(str);
            if (queryParameter == null) {
                return null;
            }
            if (StringsKt__StringsJVMKt.startsWith$default(queryParameter, "#", false, 2, null)) {
                queryParameter = queryParameter.substring(1);
                Intrinsics.checkNotNullExpressionValue(queryParameter, "this as java.lang.String).substring(startIndex)");
            }
            int length = queryParameter.length();
            if (length != 3) {
                if (length != 6) {
                    if (length == 8) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('#');
                        sb.append(StringsKt___StringsKt.takeLast(queryParameter, 2));
                        sb.append(StringsKt___StringsKt.dropLast(queryParameter, 2));
                        queryParameter = StringBuilderCache.release(sb);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#FF");
                    sb2.append(queryParameter);
                    queryParameter = StringBuilderCache.release(sb2);
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("#FF");
                sb3.append(queryParameter.charAt(0));
                sb3.append(queryParameter.charAt(0));
                sb3.append(queryParameter.charAt(1));
                sb3.append(queryParameter.charAt(1));
                sb3.append(queryParameter.charAt(2));
                sb3.append(queryParameter.charAt(2));
                queryParameter = StringBuilderCache.release(sb3);
            }
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(queryParameter));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.hu.ba.HunterPageModel", "strtcol", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
