package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.hades.HadesEmojiWindowManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uYF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712320uYF {
    public final View LIZ;
    public final ViewGroup LIZIZ;
    public Function1<? super C1720340ulB, Unit> LIZJ;

    public C1712320uYF(ViewGroup longClickMenuContentViewGroup) {
        Intrinsics.checkNotNullParameter(longClickMenuContentViewGroup, "longClickMenuContentViewGroup");
        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(longClickMenuContentViewGroup, R.id.rn5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(longClickMenuContentViewGroup, R.id.rn6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final boolean LIZ(HadesEmojiWindowManager hadesEmojiWindowManager, boolean z) {
        Context context;
        Intrinsics.checkNotNullParameter(hadesEmojiWindowManager, "hadesEmojiWindowManager");
        if (z && C1748690vUu.LIZIZ((List) hadesEmojiWindowManager.LJIILJJIL.getValue())) {
            Function1<C1720340ulB, Unit> function1 = hadesEmojiWindowManager.LJIILL;
            Intrinsics.checkNotNullParameter(function1, "<set-?>");
            this.LIZJ = function1;
            ViewGroup viewGroup = this.LIZIZ;
            List<C1720340ulB> listLJJIJLIJ = EmojiServiceProxy.get().LJJIJLIJ();
            if (listLJJIJLIJ != null && !listLJJIJLIJ.isEmpty() && (context = viewGroup.getContext()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                int i = C1712390uYM.g;
                if (i >= 1) {
                    for (C1720340ulB c1720340ulB : CollectionsKt___CollectionsKt.take(listLJJIJLIJ, i - 1)) {
                        C04FW c04fw = new C04FW(context);
                        c04fw.setTag(c1720340ulB);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(HadesEmojiWindowManager.LJJII, HadesEmojiWindowManager.LJJIII);
                        int i2 = HadesEmojiWindowManager.LJJI;
                        int i3 = HadesEmojiWindowManager.LJJIFFI;
                        c04fw.setPadding(i2, i3, i2, i3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04fw, layoutParams);
                        c04fw.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f08490b));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bind HadesEmoji->key:");
                        sb.append(c1720340ulB.getText());
                        sb.append(",    localPath:");
                        sb.append(c1720340ulB.getLocalFilePath());
                        IMLog.LIZ(StringBuilderCache.release(sb));
                        EmojiServiceProxy.get().LJJ(c04fw.getSmallEmojiView(), c1720340ulB);
                        c04fw.setContentDescription(c1720340ulB.getText());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c04fw, new ACListenerS16S0200000_2(c04fw, this, 635));
                        viewGroup.addView(c04fw);
                    }
                    AppCompatImageView appCompatImageView = new AppCompatImageView(context);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(HadesEmojiWindowManager.LJJII, HadesEmojiWindowManager.LJJIII);
                    int i4 = HadesEmojiWindowManager.LJJI;
                    int i5 = HadesEmojiWindowManager.LJJ;
                    int i6 = i4 + i5;
                    int i7 = HadesEmojiWindowManager.LJJIFFI + i5;
                    appCompatImageView.setPadding(i6, i7, i6, i7);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, layoutParams2);
                    appCompatImageView.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f08490b));
                    Drawable drawable = ContextCompat.getDrawable(context, R.drawable.im_hades_panel_expand_icon);
                    if (drawable != null) {
                        DrawableCompat.wrap(drawable);
                        DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
                        appCompatImageView.setImageDrawable(drawable);
                    }
                    appCompatImageView.setContentDescription("更多跟赞表情");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS40S0100000_2(this, 2430));
                    viewGroup.addView(appCompatImageView);
                } else {
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("state", "RecentHadesCntLessThanZero");
                    c1849320y7D.LJJIFFI(MiPushMessage.KEY_DESC, "ExpandHadesEmojiPagerAdapter.COLUMN_COUNT less than 1");
                    C1866710yZG.LJFF("im_illegal_state", c1849320y7D.builder());
                }
            }
            this.LIZIZ.setVisibility(0);
            View view = this.LIZ;
            if (view != null) {
                view.setVisibility(0);
            }
            return true;
        }
        this.LIZIZ.setVisibility(8);
        View view2 = this.LIZ;
        if (view2 == null) {
            return false;
        }
        view2.setVisibility(8);
        return false;
    }
}
