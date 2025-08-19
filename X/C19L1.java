package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.downgradeimpl.ShoppingAnchorServiceDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19L1, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19L1 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJ(Aweme aweme) {
        AnchorInfo anchorInfo;
        String title;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            Integer type = anchorInfo.getType();
            int type2 = AnchorBusinessType.MICRO_GAME.getTYPE();
            if (type != null && type.intValue() == type2) {
                AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                if (anchorInfo2 != null) {
                    title = anchorInfo2.getTitle();
                } else {
                    title = null;
                }
                if (!TextUtils.isEmpty(title)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LJFF(Aweme aweme) {
        AnchorInfo anchorInfo;
        String title;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            Integer type = anchorInfo.getType();
            int type2 = AnchorBusinessType.SCHOOL_DAILY.getTYPE();
            if (type != null && type.intValue() == type2) {
                AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                if (anchorInfo2 != null) {
                    title = anchorInfo2.getTitle();
                } else {
                    title = null;
                }
                if (!TextUtils.isEmpty(title)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZLLL(Aweme aweme) {
        AnchorInfo anchorInfo;
        String title;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            Integer type = anchorInfo.getType();
            int type2 = AnchorBusinessType.MEDIUM.getTYPE();
            if (type != null && type.intValue() == type2) {
                AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                if (anchorInfo2 != null) {
                    title = anchorInfo2.getTitle();
                } else {
                    title = null;
                }
                if (!TextUtils.isEmpty(title)) {
                    AnchorInfo anchorInfo3 = aweme.getAnchorInfo();
                    if (anchorInfo3 == null || !Intrinsics.areEqual(C451101iU.LIZ(anchorInfo3.getExtra()), ProfileManager.VERSION)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZ(AnchorType type, Aweme aweme) {
        Intrinsics.checkNotNullParameter(type, "type");
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (iPoiServiceLLJJJJLIIL == null) {
            return false;
        }
        return iPoiServiceLLJJJJLIIL.LLILLJJLI(type, aweme);
    }

    public static boolean LJI(Context context, Aweme aweme) {
        AnchorInfo anchorInfo;
        AccessibilityManager accessibilityManager;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            Integer type = anchorInfo.getType();
            int type2 = AnchorBusinessType.XIGUA.getTYPE();
            if (type != null && type.intValue() == type2) {
                if (context == null) {
                    return true;
                }
                Object systemService = context.getSystemService("accessibility");
                if (!(systemService instanceof AccessibilityManager) || (accessibilityManager = (AccessibilityManager) systemService) == null || !accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LIZIZ(String str, Aweme aweme, int i) {
        CommentDependService.Companion.getClass();
        if (!CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).getCommentHeaderManager().LJIIL(i, aweme, false)) {
            return false;
        }
        IShoppingAnchorService iShoppingAnchorServiceLJIIL = ShoppingAnchorServiceDowngradeImpl.LJIIL();
        if (iShoppingAnchorServiceLJIIL != null) {
            iShoppingAnchorServiceLJIIL.LJ();
        }
        if (aweme == null) {
            return false;
        }
        int anchorStyleType = aweme.getAnchorStyleType();
        if (anchorStyleType >= 9 && anchorStyleType != 14) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String str, Aweme aweme, int i) {
        int anchorStyleType;
        CommentDependService.Companion.getClass();
        if (!CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).getCommentHeaderManager().LJIIL(i, aweme, false)) {
            return false;
        }
        IShoppingAnchorService iShoppingAnchorServiceLJIIL = ShoppingAnchorServiceDowngradeImpl.LJIIL();
        if (iShoppingAnchorServiceLJIIL != null) {
            iShoppingAnchorServiceLJIIL.LJ();
        }
        if (aweme == null || 9 > (anchorStyleType = aweme.getAnchorStyleType()) || anchorStyleType >= 14) {
            return false;
        }
        return true;
    }
}
