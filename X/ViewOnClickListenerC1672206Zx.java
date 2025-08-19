package X;

import android.content.Context;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.admin.prompt.PrompterDataContext;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.06Zx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class ViewOnClickListenerC1672206Zx extends C0XF0<C1672406Zz, C1672306Zy> implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJII(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1672206Zx.class.getName());
            LJII(this, view);
        }
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3caf, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1672306Zy(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1672406Zz c1672406Zz) {
        C1672306Zy holder = (C1672306Zy) viewHolder;
        C1672406Zz item = c1672406Zz;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.b, this);
        UtilityKotlinExtentionsKt.LJJIFFI(holder.c, item.LIZJ);
        int i = item.LIZIZ - item.LIZ;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b12a);
        int i2 = item.LIZIZ;
        if (i == i2) {
            strLJJIII = C1621630sBy.LJJIIJ(R.string.__res_0x7f11b10c, Integer.valueOf(i), strLJJIII);
        } else if (1 <= i && i <= i2) {
            strLJJIII = C1621630sBy.LJJIIJ(R.string.__res_0x7f11b10b, Integer.valueOf(i), strLJJIII);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strLJJIII);
        Intrinsics.checkNotNull(strLJJIII);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLJJIII, String.valueOf(i), 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f0623b9)), iIndexOf$default, String.valueOf(i).length() + iIndexOf$default, 17);
        }
        holder.a.setText(spannableStringBuilder);
    }

    public static void LJII(ViewOnClickListenerC1672206Zx viewOnClickListenerC1672206Zx, View v) {
        viewOnClickListenerC1672206Zx.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        DisplayMetrics displayMetrics = v.getContext().getResources().getDisplayMetrics();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(displayMetrics.widthPixels / displayMetrics.density);
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(displayMetrics.heightPixels / displayMetrics.density);
        PrompterDataContext.f.getClass();
        String strLIZJ = C066Z.LIZJ();
        Object value = SettingKeyUtils.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!((Boolean) value).booleanValue()) {
            IWebDialogBuilder background = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).buildWebDialog(strLIZJ).setWidth(iRoundToInt).setHeight(Math.min(iRoundToInt2, 506)).setGravity(80).setLandScapeCustomGravity(true).setLandScapeCustomHeight(true).setBackground(0);
            background.setRadius(8, 8, 0, 0);
            BaseWebDialogFragment baseWebDialogFragmentBuild = background.setShowDim(false).build();
            C13472058x c13472058x = LiveDialogFragment.Companion;
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(v.getContext());
            c13472058x.getClass();
            C13472058x.LIZ(fragmentActivityLIZIZ, baseWebDialogFragmentBuild);
        } else {
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
            Context context = v.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Uri uriBuild = AnnieHelper.createH5SchemeBuilderByUrl(strLIZJ).appendQueryParameter("type", "popup").appendQueryParameter("width", String.valueOf(iRoundToInt)).appendQueryParameter("height", String.valueOf(Math.min(iRoundToInt2, 506))).appendQueryParameter("gravity", "bottom").appendQueryParameter("landscape_custom_gravity", ProfileManager.VERSION).appendQueryParameter("landscape_custom_height", ProfileManager.VERSION).appendQueryParameter("radius_top_left", "8").appendQueryParameter("radius_top_right", "8").appendQueryParameter("radius_bottom_right", "0").appendQueryParameter("radius_bottom_left", "0").appendQueryParameter("show_dim", "0").build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            iBaseBrowserService.showHybridDialog(context, uriBuild, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1672206Zx.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.roommanage.admin.bin.AdminPromptHeadlineItemBinder", "com_bytedance_android_livesdk_chatroom_roommanage_admin_binder_AdminPromptHeadlineItemBinder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
