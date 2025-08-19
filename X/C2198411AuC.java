package X;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.LinearLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.profile.ProfileHeaderLoggerUtil;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1AuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198411AuC implements InterfaceC19407610pb {
    public static boolean b;
    public static boolean c;
    public static UrlModel d;
    public static LinearLayout f;
    public static SmartImageView g;
    public static DmtTextView h;
    public static String i;
    public static boolean j;
    public static boolean k;
    public static final C2198411AuC a = new C2198411AuC();
    public static String e = "";

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    public static void LJI(String str) {
        String str2;
        DmtTextView dmtTextView = h;
        if (dmtTextView != null) {
            if (str != null) {
                str2 = str;
            } else {
                str2 = "";
            }
            dmtTextView.setText(str2);
        }
        i = str;
    }

    public static JSONObject LIZLLL(CardEntry cardEntry) {
        String str;
        boolean z;
        if (cardEntry != null && (str = cardEntry.cardData) != null) {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                str = null;
            }
            if (str != null) {
                try {
                    return new JSONObject(str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pr.new27.mus43", "gdjson", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        return null;
    }

    public static C2198421AuD LJFF(JSONObject jSONObject) {
        return new C2198421AuD(jSONObject.optString("id"), jSONObject.optString("url"), jSONObject.optString("text"), jSONObject.optInt("click_count", 0), jSONObject.optInt("show_count", 0));
    }

    public static void LJ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        C2198421AuD c2198421AuDLJFF;
        String str;
        SmartImageView smartImageView = g;
        if (smartImageView == null || smartImageView.getVisibility() != 0 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("subtitle_icon_config")) == null || (str = (c2198421AuDLJFF = LJFF(jSONObjectOptJSONObject)).LIZ) == null) {
            return;
        }
        String strLIZIZ = LIZIZ("key_card_show_count", str);
        Lazy lazy = MusicKVUtils.LIZ;
        int iIntValue = ((Number) MusicKVUtils.LIZLLL(strLIZIZ, 0)).intValue() + 1;
        MusicKVUtils.LJI(Integer.valueOf(iIntValue), strLIZIZ);
        j = true;
        C19813712Xk c19813712Xk = C19813712Xk.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicCardEntryService#markSubtitleIconShow: curShowCount=");
        sb.append(iIntValue);
        sb.append(", showCount=");
        sb.append(c2198421AuDLJFF.LJ);
        c19813712Xk.LIZJ(StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f3, code lost:
    
        if (r3 < r6.LJ) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(org.json.JSONObject r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2198411AuC.LJIIIZ(org.json.JSONObject):void");
    }

    public static String LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static C777250UUe LIZ(C19408410pj c19408410pj, boolean z) {
        CardEntry cardEntry;
        boolean zAreEqual;
        String str;
        CharSequence text;
        String string;
        JSONObject jSONObjectOptJSONObject = null;
        if (c19408410pj != null) {
            cardEntry = c19408410pj.LIZLLL;
        } else {
            cardEntry = null;
        }
        JSONObject jSONObjectLIZLLL = LIZLLL(cardEntry);
        int iIntValue = 0;
        if (jSONObjectLIZLLL != null) {
            zAreEqual = Intrinsics.areEqual(jSONObjectLIZLLL.opt("mini_luna"), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (z) {
            if (jSONObjectLIZLLL != null) {
                jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("subtitle_icon_config");
            }
            String str2 = "";
            if (jSONObjectOptJSONObject == null || (str = LJFF(jSONObjectOptJSONObject).LIZ) == null) {
                str = "";
            }
            if (str.length() != 0) {
                Lazy lazy = MusicKVUtils.LIZ;
                iIntValue = ((Number) MusicKVUtils.LIZLLL(LIZIZ("key_card_show_count", str), 0)).intValue();
            }
            ProfileHeaderLoggerUtil.EntranceFunctionType entranceFunctionType = ProfileHeaderLoggerUtil.EntranceFunctionType.MY_MUSIC;
            Integer numValueOf = Integer.valueOf(iIntValue);
            DmtTextView dmtTextView = h;
            if (dmtTextView != null && (text = dmtTextView.getText()) != null && (string = text.toString()) != null) {
                str2 = string;
            }
            return new C777250UUe(entranceFunctionType, numValueOf, str2, Boolean.valueOf(zAreEqual));
        }
        return new C777250UUe(ProfileHeaderLoggerUtil.EntranceFunctionType.TA_MUSIC, null, null, Boolean.valueOf(zAreEqual));
    }

    public static void LJII(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        if (k) {
            return;
        }
        if (d != null) {
            Lazy lazy = MusicKVUtils.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_card_icon_gif_show");
            sb.append(AccountProxyService.userService().getCurUserId());
            if (!((Boolean) MusicKVUtils.LIZLLL(StringBuilderCache.release(sb), Boolean.FALSE)).booleanValue()) {
                if (iProfileCardEntryView != null) {
                    iProfileCardEntryView.LJIILIIL(d, new BaseControllerListener<ImageInfo>() { // from class: X.0ysl
                        public final /* synthetic */ boolean LIZ = false;

                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
                            AnimatedDrawable2 animatedDrawable2;
                            if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                                final boolean z = this.LIZ;
                                final int frameCount = animatedDrawable2.getFrameCount();
                                animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0ysm
                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i2) {
                                        if (i2 == frameCount - 1 && !z) {
                                            if (C1878820ysn.LIZ == null) {
                                                C1878820ysn.LIZ = ((Drawable) animatable).getCurrent();
                                            }
                                            System.currentTimeMillis();
                                            ((AnimatedDrawable2) animatable).stop();
                                        }
                                    }
                                });
                            }
                        }
                    });
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key_card_icon_gif_show");
                sb2.append(AccountProxyService.userService().getCurUserId());
                MusicKVUtils.LJI(Boolean.TRUE, StringBuilderCache.release(sb2));
            }
        }
        if (!c && StringUtilsKt.isNonNullOrEmpty(e)) {
            c = true;
            Lazy lazy2 = MusicKVUtils.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("key_card_subtitle_show_count");
            sb3.append(AccountProxyService.userService().getCurUserId());
            int iIntValue = ((Number) MusicKVUtils.LIZLLL(StringBuilderCache.release(sb3), 0)).intValue() + 1;
            if (iIntValue <= 4) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("key_card_subtitle_show_count");
                sb4.append(AccountProxyService.userService().getCurUserId());
                MusicKVUtils.LJI(Integer.valueOf(iIntValue), StringBuilderCache.release(sb4));
                if (iIntValue == 4 && c19408410pj != null && c19408410pj.LIZLLL != null && c19408410pj != null && c19408410pj.LIZJ != null) {
                    LJI(c19408410pj.LIZLLL.subtitle);
                    e = "";
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x015a  */
    @Override // X.InterfaceC19407610pb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC19408910po LIZJ(X.C19408410pj r11, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r12, androidx.fragment.app.FragmentActivity r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2198411AuC.LIZJ(X.10pj, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView, androidx.fragment.app.FragmentActivity):X.10po");
    }
}
