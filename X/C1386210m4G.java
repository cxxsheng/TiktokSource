package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.social.camera.edit.StoryPermissionBubbleBeats;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0m4G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386210m4G {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, Context context, final View view) throws Resources.NotFoundException {
        if (PrivacyPermissionService.LIZIZ.LJJ() && StoryPermissionBubbleBeats.LJ.LIZIZ() && activity != null && context != null && view != null) {
            C1386130m48 c1386130m48 = new C1386130m48();
            c1386130m48.LIZ.LJIIIZ = 48;
            Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
            Intrinsics.checkNotNullExpressionValue(typefaceDefaultFromStyle, "defaultFromStyle(...)");
            c1386130m48.LIZ.LJIILLIIL = typefaceDefaultFromStyle;
            c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextReverse));
            Resources resources = activity.getResources();
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = R.color.white;
            if (resources != null) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.white);
            }
            c1386130m48.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            int iDip2Px = (int) UIUtils.dip2Px(42.0f);
            C1386110m46 c1386110m46 = c1386130m48.LIZ;
            c1386110m46.LJIIJJI = iDip2Px;
            c1386110m46.LJIIZILJ = true;
            c1386110m46.LJ = true;
            c1386110m46.LJFF = true;
            c1386110m46.LJIJI = true;
            c1386110m46.LJJIJIIJI = true;
            c1386130m48.LIZ.LIZIZ = SettingsManager.getInstance().getIntValue("story_publish_button_popover_dismiss_time", 5) * 1000;
            c1386130m48.LIZJ(13.0f);
            String stringValue = SettingsManager.getInstance().getStringValue("story_publish_button_popover_text", "轻触快速发布，仅你的互相关注的人可见");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            C1386110m46 c1386110m462 = c1386130m48.LIZ;
            c1386110m462.LJIIL = stringValue;
            c1386110m462.LJJI = new InterfaceC1386200m4F() { // from class: X.0m4H
                @Override // X.InterfaceC1386200m4F
                public final void bubbleShow() {
                    StoryPermissionBubbleBeats.LJ.getClass();
                    ((C1D5L) StoryPermissionBubbleBeats.LJFF.getValue()).trigger();
                }
            };
            final InterfaceC1386040m3z interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activity, 1678, c1386130m48);
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0RWA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                    if (iArr[0] + (view.getWidth() / 2) > interfaceC1386040m3zLIZ.getMeasuredWidth() / 2) {
                        interfaceC1386040m3zLIZ.LJIIJ(view, true, 0.0f, 0, (int) UIUtils.dip2Px(-20.0f), false);
                        return;
                    }
                    interfaceC1386040m3zLIZ.LJIIJ(view, false, r3.getWidth() / 2.0f, 0, (int) UIUtils.dip2Px(-20.0f), false);
                }
            });
        }
    }
}
