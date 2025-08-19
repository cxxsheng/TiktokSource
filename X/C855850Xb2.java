package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.keva.Keva;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuRefreshAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.ugc.aweme.DanmakuControlStruct;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xb2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855850Xb2 {
    public static final C855850Xb2 LIZ = new C855850Xb2();
    public static final Keva LIZIZ;
    public static int LIZJ;
    public static String LIZLLL;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("danmaku_author_management", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        LIZLLL = "";
    }

    public static boolean LIZIZ(Aweme aweme) {
        String authorUid;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        return Intrinsics.areEqual(authorUid, AccountProxyService.get().userService().getCurUserId());
    }

    public static void LIZJ(FragmentActivity context, Aweme aweme) {
        String aid;
        Keva keva;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LIZIZ(aweme)) {
            return;
        }
        String str = LIZLLL;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(str, aid)) {
            LIZJ = 0;
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            LIZLLL = aid2;
        }
        int i2 = LIZJ + 1;
        LIZJ = i2;
        if (i2 != 3 || (i = (keva = LIZIZ).getInt("toast_show_count", 0)) >= 2) {
            return;
        }
        keva.storeInt("toast_show_count", i + 1);
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(context, new NoticeBiz() { // from class: X.18fU
        });
        builder.setLeftTitle("长按找到弹幕设置可以批量管理");
        builder.setLeftIconAttrs(new ALambdaS885S0100000_1((Activity) context, 153));
        builder.setRightTitle("去管理");
        builder.setRightTextAttrs(new ALambdaS888S0100000_4((Activity) context, 201));
        builder.setRightIconAttrs(new ALambdaS885S0100000_1((Activity) context, 154));
        builder.setOutsideTouchable(true);
        builder.setPopViewClickAction(new ALambdaS493S0200000_20(context, aweme, 44));
        builder.build().show();
    }

    public static void LIZ(Context context, Aweme aweme, String enterFrom) {
        String aid;
        String authorUid;
        String aid2;
        DanmakuControlStruct danmakuControlStruct;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Uri.Builder builderBuildUpon = Uri.parse("aweme://hunter_lynxview/?channel=danmu_manager&bundle=pages%2Fdanmu_manager_page%2Ftemplate.js&surl=https%3A%2F%2Flf-cdn-tos.bytescm.com%2Fobj%2Fstatic%2Fies%2Fdouyin_main_frame_lynx%2Fdanmu_manager%2Fgecko%2Fall%2Fdanmu_manager%2Fpages%2Fdanmu_manager_page%2Ftemplate.js&should_full_screen=1&hide_nav_bar=1&status_bar_color=00000000&bdhm_bid=danmu_manager").buildUpon();
        String string = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("aweme_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("author_id", authorUid);
        if (aweme != null && (danmakuControlStruct = aweme.danmakuControl) != null) {
            string = Long.valueOf(danmakuControlStruct.danmakuCnt).toString();
        }
        Uri uriBuild = builderAppendQueryParameter2.appendQueryParameter("danmu_count", string).appendQueryParameter("enter_from", enterFrom).build();
        QLiveData<Unit> qLiveData = DanmakuRefreshAbility.c;
        if (aweme == null || (aid2 = aweme.getAid()) == null) {
            aid2 = "";
        }
        DanmakuRefreshAbility.d = aid2;
        SmartRouter.buildRoute(context, uriBuild.toString()).open();
    }
}
