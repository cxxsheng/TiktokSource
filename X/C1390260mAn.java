package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.utils.AwemeStatusUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.spi.PermissionUsageSceneDataImpl;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0mAn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390260mAn {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LJII(int i, int i2) {
        return (i & i2) != 0;
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(int i) {
        if (LJII(i, 1) || LJII(i, 2)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final String LIZIZ(Aweme aweme) {
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LIZ(aweme)) {
            return "private";
        }
        if (privacyPermissionService.LJIIJJI(aweme)) {
            return "only_friends";
        }
        if (privacyPermissionService.LJII(aweme)) {
            return "include";
        }
        if (privacyPermissionService.LJJIJIL(aweme)) {
            return "close_friend";
        }
        if (privacyPermissionService.LJJIJIIJIL(aweme)) {
            return "mate";
        }
        if (privacyPermissionService.LJIJI(aweme)) {
            return "mate_limited";
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    public static int LIZLLL(Aweme aweme) {
        AwemeStatus status;
        AwemeControl awemeControl = aweme.getAwemeControl();
        if (awemeControl == null || !awemeControl.canShare() || (status = aweme.getStatus()) == null || !status.isAllowShare() || C1086910eHW.LIZJ(aweme)) {
            return 0;
        }
        return 17;
    }

    @JvmStatic
    public static final int LJI(Aweme aweme) {
        boolean z;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAuthor() == null) {
            return 0;
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        boolean zLIZ = privacyPermissionService.LIZ(aweme);
        boolean zLJJJJLL = C21629519e6.LJJJJLL(aweme);
        if (zLIZ && zLJJJJLL) {
            if (C2255111D8g.LIZIZ.LJII(aweme)) {
                return LIZLLL(aweme);
            }
            return 12;
        }
        boolean z2 = true;
        if (!privacyPermissionService.LJII(aweme) && !privacyPermissionService.LJJIJIL(aweme) && !privacyPermissionService.LJJIJIIJIL(aweme) && !privacyPermissionService.LJIJI(aweme) && 0 == 0) {
            boolean zLJIIJJI = privacyPermissionService.LJIIJJI(aweme);
            if (aweme.getFollowStatus() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (zLJIIJJI) {
                if (zLJJJJLL) {
                    return LIZLLL(aweme) | 2 | 4;
                }
                if (z) {
                    if (aweme.isShareIgnoreVisibility() && C1093580eSH.LIZIZ.getCommonService().LIZ(aweme).LIZ) {
                        return LIZLLL(aweme) | 2 | 32;
                    }
                    return LIZLLL(aweme);
                }
            }
            User author = aweme.getAuthor();
            Intrinsics.checkNotNull(author);
            boolean zIsSecret = author.isSecret();
            if (aweme.getFollowStatus() != 1 && aweme.getFollowStatus() != 2) {
                z2 = false;
            }
            if (zIsSecret) {
                if (zLJJJJLL) {
                    return LIZLLL(aweme) | 2 | 4;
                }
                if (z2) {
                    if (aweme.isShareIgnoreVisibility() && C1093580eSH.LIZIZ.getCommonService().LIZ(aweme).LIZ) {
                        return LIZLLL(aweme) | 2 | 32;
                    }
                    return LIZLLL(aweme);
                }
            }
            return 0;
        }
        if (zLJJJJLL) {
            return LIZLLL(aweme) | 2;
        }
        if (aweme.isShareIgnoreVisibility() && C1093580eSH.LIZIZ.getCommonService().LIZ(aweme).LIZ) {
            return LIZLLL(aweme) | 2 | 32;
        }
        if (C21629519e6.LJIJI(aweme) && FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZJ()) {
            return LIZLLL(aweme) | 2;
        }
        return LIZLLL(aweme);
    }

    public static String LIZJ(Aweme aweme, String str) {
        if (aweme == null || !C21629519e6.LJIJI(aweme) || !FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZJ()) {
            return str;
        }
        if (str != null) {
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            return StringsKt__StringsJVMKt.replace$default(str, "本视频", brandService.getString("此{social_brand}", BrandService.LIZIZ), false, 4, (Object) null);
        }
        return null;
    }

    @JvmStatic
    public static final String LJ(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Pair<String, String> pairLJFF = LJFF(context, aweme);
        if (pairLJFF != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(pairLJFF.getFirst());
            sb.append(pairLJFF.getSecond());
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r3, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> r4) {
        /*
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r3 != 0) goto L8
            return
        L8:
            com.ss.android.ugc.aweme.profile.model.User r0 = r3.getAuthor()
            if (r0 == 0) goto L5f
            boolean r1 = r0.isSecret()
            r0 = 1
            if (r1 != r0) goto L5f
        L15:
            java.lang.String r2 = "normal"
            if (r0 == 0) goto L5d
            java.lang.String r1 = "sercret"
        L1b:
            java.lang.String r0 = "author_status"
            r4.invoke(r0, r1)
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r1.LIZ(r3)
            if (r0 == 0) goto L30
            java.lang.String r2 = "private"
        L2a:
            java.lang.String r0 = "item_status"
            r4.invoke(r0, r2)
            return
        L30:
            boolean r0 = r1.LJIIJJI(r3)
            if (r0 == 0) goto L39
            java.lang.String r2 = "only_friends"
            goto L2a
        L39:
            boolean r0 = r1.LJII(r3)
            if (r0 == 0) goto L42
            java.lang.String r2 = "include"
            goto L2a
        L42:
            boolean r0 = r1.LJJIJIL(r3)
            if (r0 == 0) goto L4b
            java.lang.String r2 = "close_friend"
            goto L2a
        L4b:
            boolean r0 = r1.LJJIJIIJIL(r3)
            if (r0 == 0) goto L54
            java.lang.String r2 = "mate"
            goto L2a
        L54:
            boolean r0 = r1.LJIJI(r3)
            if (r0 == 0) goto L2a
            java.lang.String r2 = "mate_limited"
            goto L2a
        L5d:
            r1 = r2
            goto L1b
        L5f:
            r0 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1390260mAn.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, kotlin.jvm.functions.Function2):void");
    }

    @JvmStatic
    public static final Pair<String, String> LJFF(Context context, Aweme aweme) {
        String nickname;
        String nickname2;
        Pair<String, String> pair;
        String nickname3;
        User author;
        String nickname4;
        String nickname5;
        Intrinsics.checkNotNullParameter(context, "context");
        AwemeStatusUtils.INSTANCE.getClass();
        String nickname6 = null;
        if (!AwemeStatusUtils.LIZ(aweme) && aweme != null) {
            C1389600m9j c1389600m9j = (C1389600m9j) PermissionUsageSceneDataImpl.LIZLLL().LIZJ(new C1348230l50(aweme, "share_panel_sub_title"), null, C1389600m9j.class);
            if (c1389600m9j != null) {
                if (C2255481D9r.LIZIZ.needHideSharePanelSubTitle(C21629519e6.LJJJJLL(aweme), Integer.valueOf(C2255411D9k.LIZ(aweme)))) {
                    return null;
                }
                if (C21629519e6.LJJJJLL(aweme)) {
                    if (AnonymousClass1164.LIZIZ.LJIILJJIL() && AwemeRawAdExtensions.LJIIZILJ(c1389600m9j.LIZ())) {
                        pair = new Pair<>(c1389600m9j.LIZ(), "");
                    } else if (AwemeRawAdExtensions.LJIIZILJ(c1389600m9j.LIZJ()) && AccountProxyService.userService().getCurUser().isSecret()) {
                        pair = new Pair<>(c1389600m9j.LIZJ(), "");
                    } else {
                        pair = new Pair<>(c1389600m9j.LJ(), "");
                    }
                } else if (C19452010wl.LIZIZ.LJFF().LJI(aweme) && AwemeRawAdExtensions.LJIIZILJ(c1389600m9j.LIZIZ())) {
                    String strLIZIZ = c1389600m9j.LIZIZ();
                    Intrinsics.checkNotNull(strLIZIZ);
                    Object[] objArr = new Object[1];
                    User author2 = aweme.getAuthor();
                    if (author2 == null || (nickname5 = author2.getNickname()) == null) {
                        nickname5 = "";
                    }
                    objArr[0] = nickname5;
                    String str = String.format(strLIZIZ, Arrays.copyOf(objArr, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    pair = new Pair<>(str, "");
                } else if (AwemeRawAdExtensions.LJIIZILJ(c1389600m9j.LIZLLL()) && (author = aweme.getAuthor()) != null && author.isSecret()) {
                    String strLIZLLL = c1389600m9j.LIZLLL();
                    Intrinsics.checkNotNull(strLIZLLL);
                    Object[] objArr2 = new Object[1];
                    User author3 = aweme.getAuthor();
                    if (author3 == null || (nickname4 = author3.getNickname()) == null) {
                        nickname4 = "";
                    }
                    objArr2[0] = nickname4;
                    String str2 = String.format(strLIZLLL, Arrays.copyOf(objArr2, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    pair = new Pair<>(str2, "");
                } else {
                    if (C1020003s3.LIZIZ(c1389600m9j.LJFF())) {
                        return null;
                    }
                    String strLJFF = c1389600m9j.LJFF();
                    Intrinsics.checkNotNull(strLJFF);
                    Object[] objArr3 = new Object[1];
                    User author4 = aweme.getAuthor();
                    if (author4 == null || (nickname3 = author4.getNickname()) == null) {
                        nickname3 = "";
                    }
                    objArr3[0] = nickname3;
                    String str3 = String.format(strLJFF, Arrays.copyOf(objArr3, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    pair = new Pair<>(str3, "");
                }
                String first = pair.getFirst();
                if (first == null || first.length() <= 0) {
                    return null;
                }
                return pair;
            }
            C19452010wl c19452010wl = C19452010wl.LIZIZ;
            if (c19452010wl.LJFF().LJI(aweme)) {
                User author5 = aweme.getAuthor();
                if (author5 != null) {
                    nickname2 = author5.getNickname();
                } else {
                    nickname2 = null;
                }
                String strLJ = c19452010wl.LJFF().LJIIIZ().LJ();
                if (strLJ == null || strLJ.length() == 0) {
                    return null;
                }
                return new Pair<>(context.getString(R.string.__res_0x7f111ab2, nickname2), strLJ);
            }
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.LJIIJJI(aweme) && !privacyPermissionService.LJJL(aweme)) {
                User author6 = aweme.getAuthor();
                if (author6 != null) {
                    nickname6 = author6.getNickname();
                }
                String sharePanelFriendsText = privacyPermissionService.LJIILJJIL().getSharePanelFriendsText(C21629519e6.LJJJJLL(aweme));
                if (C21629519e6.LJJJJLL(aweme)) {
                    if (sharePanelFriendsText == null) {
                        sharePanelFriendsText = context.getString(R.string.__res_0x7f111ab4);
                        Intrinsics.checkNotNullExpressionValue(sharePanelFriendsText, "getString(...)");
                    }
                    return new Pair<>(LIZJ(aweme, sharePanelFriendsText), "");
                }
                String string = context.getString(R.string.__res_0x7f111ab2, nickname6);
                if (sharePanelFriendsText == null) {
                    sharePanelFriendsText = context.getString(R.string.__res_0x7f111ab3);
                    Intrinsics.checkNotNullExpressionValue(sharePanelFriendsText, "getString(...)");
                }
                return new Pair<>(string, LIZJ(aweme, sharePanelFriendsText));
            }
            if (privacyPermissionService.LJJIJIIJIL(aweme)) {
                User author7 = aweme.getAuthor();
                if (author7 != null) {
                    nickname6 = author7.getNickname();
                }
                String sharePanelMateText = privacyPermissionService.LJIILJJIL().getSharePanelMateText(C21629519e6.LJJJJLL(aweme));
                if (C21629519e6.LJJJJLL(aweme)) {
                    if (sharePanelMateText == null) {
                        sharePanelMateText = context.getString(R.string.__res_0x7f111aaf);
                        Intrinsics.checkNotNullExpressionValue(sharePanelMateText, "getString(...)");
                    }
                    return new Pair<>(LIZJ(aweme, sharePanelMateText), "");
                }
                String string2 = context.getString(R.string.__res_0x7f111ab2, nickname6);
                if (sharePanelMateText == null) {
                    sharePanelMateText = context.getString(R.string.__res_0x7f111ab5);
                    Intrinsics.checkNotNullExpressionValue(sharePanelMateText, "getString(...)");
                }
                return new Pair<>(string2, LIZJ(aweme, sharePanelMateText));
            }
            if (privacyPermissionService.LJJIJIL(aweme)) {
                User author8 = aweme.getAuthor();
                if (author8 != null) {
                    nickname = author8.getNickname();
                } else {
                    nickname = null;
                }
                if (!C21629519e6.LJJJJLL(aweme)) {
                    String string3 = context.getString(R.string.__res_0x7f111ab6, nickname);
                    String string4 = context.getString(R.string.__res_0x7f111ab1);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    return new Pair<>(string3, LIZJ(aweme, string4));
                }
                String string5 = context.getString(R.string.__res_0x7f111aae);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                Pair<String, String> pair2 = new Pair<>(LIZJ(aweme, string5), "");
                if (!FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZJ() || (!C21629519e6.LJIJI(aweme) && !C21629519e6.LJJJZ(aweme))) {
                    return null;
                }
                return pair2;
            }
            if (privacyPermissionService.LJII(aweme)) {
                if (C21629519e6.LJJJJLL(aweme)) {
                    return null;
                }
                User author9 = aweme.getAuthor();
                if (author9 != null) {
                    nickname6 = author9.getNickname();
                }
                String string6 = context.getString(R.string.__res_0x7f111ab6, nickname6);
                String string7 = context.getString(R.string.__res_0x7f111ab7);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                return new Pair<>(string6, LIZJ(aweme, string7));
            }
            User author10 = aweme.getAuthor();
            if (author10 != null && author10.isSecret() && !C2255111D8g.LIZIZ.LJII(aweme)) {
                User author11 = aweme.getAuthor();
                if (author11 != null) {
                    nickname6 = author11.getNickname();
                }
                if (C21629519e6.LJJJJLL(aweme)) {
                    String string8 = context.getString(R.string.__res_0x7f111aba);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    return new Pair<>(LIZJ(aweme, string8), "");
                }
                String string9 = context.getString(R.string.__res_0x7f111ab8, nickname6);
                String string10 = context.getString(R.string.__res_0x7f111ab9);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                return new Pair<>(string9, LIZJ(aweme, string10));
            }
        }
        return null;
    }
}
