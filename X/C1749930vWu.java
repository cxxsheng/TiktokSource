package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.inputmethod.InputMethodManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0vWu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1749930vWu {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LJFF(final float f, View view) {
        if (view != null) {
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.046W
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view2, Outline outline) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(new Rect(0, 0, view2.getMeasuredWidth(), view2.getMeasuredHeight()), f);
                }
            });
            view.setClipToOutline(true);
        }
    }

    public static void LJI(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJ(view, i, 0, null);
    }

    @JvmStatic
    public static final void LIZ(SimpleDraweeView avatarView, boolean z) {
        Intrinsics.checkNotNullParameter(avatarView, "avatarView");
        GenericDraweeHierarchy hierarchy = avatarView.getHierarchy();
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setRoundAsCircle(!z);
        hierarchy.setRoundingParams(roundingParams);
    }

    @JvmStatic
    public static final float LIZIZ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    @JvmStatic
    public static final void LJII(SimpleDraweeView avatarView, IMContact iMContact) {
        Intrinsics.checkNotNullParameter(avatarView, "avatarView");
        LIZ(avatarView, C1754270vdu.LIZLLL().LJJIJIIJIL(iMContact));
    }

    public static void LIZJ(Activity activity, View view) {
        if (activity != null && view != null) {
            try {
                Object systemService = activity.getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
                IMLog2.LJIIJ(IMModuleTag.SWITCH_PANEL, "hideIme", null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.sug3.inp.ViewUtils", "hiime1", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.LIZLLL("ViewUtils", "hideIme error", e);
            }
        }
    }

    public static void LIZLLL(int i, Map map, boolean z) {
        String str;
        if (map == null) {
            return;
        }
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_show", str);
        map.put("retry_count", String.valueOf(i));
        C1866710yZG.LJFF("im_keyboard_show", map);
    }

    public static void LJ(final View view, final int i, final int i2, final Map map) {
        if (i2 >= 5) {
            IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("realShowIme count ");
            sb.append(i2);
            sb.append(" not show");
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            LIZLLL(i2, map, false);
            return;
        }
        Object systemService = view.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        final InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (!inputMethodManager.showSoftInput(view, i)) {
            IMModuleTag iMModuleTag2 = IMModuleTag.SWITCH_PANEL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("realShowIme count ");
            sb2.append(i2);
            sb2.append(" hasShow = ");
            sb2.append(inputMethodManager.showSoftInput(view, i));
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0vWv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    inputMethodManager.showSoftInput(view, i);
                    if (!inputMethodManager.showSoftInput(view, i)) {
                        C1749930vWu.LJ(view, i, i2 + 1, map);
                    }
                }
            }, 100L);
            return;
        }
        LIZLLL(i2, map, true);
        IMLog2.LJIIJ(IMModuleTag.SWITCH_PANEL, "has showSoftInput", null);
    }
}
