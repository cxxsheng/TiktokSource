package X;

import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.guide.FloatGuideVideoStrategy;
import com.example.ug.explore.api.widget.guide.VideoGuideDialog;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.ss.android.agilelogger.ALog;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ew4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1112050ew4 extends AbstractC464630I3u {
    public final C1119690f8O LIZ;

    public C1112050ew4(C1119690f8O config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }

    @Override // X.AbstractC464630I3u
    public final void LIZIZ(Context context, final Function0<Unit> onFinish, final Function0<Unit> onCancel, final Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        C1119690f8O c1119690f8O = this.LIZ;
        final InterfaceC298280Bfr interfaceC298280Bfr = c1119690f8O.LJ;
        final AppWidgetKey appWidgetKey = c1119690f8O.LIZ;
        c1119690f8O.LJ = new InterfaceC298280Bfr(bundle, this, interfaceC298280Bfr, onCancel, onFinish) { // from class: X.0ew3
            public final Bundle LIZ;
            public final String LIZIZ;
            public final /* synthetic */ Bundle LIZLLL;
            public final /* synthetic */ InterfaceC298280Bfr LJ;
            public final /* synthetic */ Function0<Unit> LJFF;
            public final /* synthetic */ Function0<Unit> LJI;

            @Override // X.InterfaceC298280Bfr
            public final void LIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoGuideStrategy onClickNextButton, widget: ");
                sb.append(this.LIZJ.getValue());
                ALog.d("VideoDialogGuideStrategy", StringBuilderCache.release(sb));
                C0I3S.LJIIZILJ(i, this.LIZ, this.LIZJ, this.LIZIZ, "next");
                InterfaceC298280Bfr interfaceC298280Bfr2 = this.LJ;
                if (interfaceC298280Bfr2 != null) {
                    interfaceC298280Bfr2.LIZ(i);
                }
            }

            @Override // X.InterfaceC298280Bfr
            public final void LIZJ(Bundle bundle2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoGuideStrategy onDialogShow, widget: ");
                sb.append(this.LIZJ.getValue());
                ALog.d("VideoDialogGuideStrategy", StringBuilderCache.release(sb));
                C0I3S.LJIJ(this.LIZJ, this.LIZIZ, 1, this.LIZ);
                C0I3S.LJIL(this.LIZJ);
                InterfaceC298280Bfr interfaceC298280Bfr2 = this.LJ;
                if (interfaceC298280Bfr2 != null) {
                    interfaceC298280Bfr2.LIZJ(this.LIZLLL);
                }
            }

            @Override // X.InterfaceC298280Bfr
            public final void LJ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoGuideStrategy onClickCloseButton, widget: ");
                sb.append(this.LIZJ.getValue());
                ALog.d("VideoDialogGuideStrategy", StringBuilderCache.release(sb));
                C0I3S.LJIIZILJ(i, this.LIZ, this.LIZJ, this.LIZIZ, "close");
                InterfaceC298280Bfr interfaceC298280Bfr2 = this.LJ;
                if (interfaceC298280Bfr2 != null) {
                    interfaceC298280Bfr2.LJ(i);
                }
                this.LJFF.invoke();
            }

            @Override // X.InterfaceC298280Bfr
            public final void LJFF(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoGuideStrategy onUsetTipsClicked, widget: ");
                sb.append(this.LIZJ.getValue());
                ALog.d("VideoDialogGuideStrategy", StringBuilderCache.release(sb));
                InterfaceC298280Bfr interfaceC298280Bfr2 = this.LJ;
                if (interfaceC298280Bfr2 != null) {
                    interfaceC298280Bfr2.LJFF(i);
                }
                C0I3S.LJIIZILJ(i, this.LIZ, this.LIZJ, this.LIZIZ, "lesson");
            }

            @Override // X.InterfaceC298280Bfr
            public final void onCancel(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoGuideStrategy onCancel, widget: ");
                sb.append(this.LIZJ.getValue());
                ALog.d("VideoDialogGuideStrategy", StringBuilderCache.release(sb));
                C0I3S.LJIIZILJ(i, this.LIZ, this.LIZJ, this.LIZIZ, "cancel");
                InterfaceC298280Bfr interfaceC298280Bfr2 = this.LJ;
                if (interfaceC298280Bfr2 != null) {
                    interfaceC298280Bfr2.onCancel(i);
                }
                this.LJFF.invoke();
            }

            @Override // X.InterfaceC298280Bfr
            public final void onPlayCompleted(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoGuideStrategy onPlayCompleted, widget: ");
                sb.append(this.LIZJ.getValue());
                ALog.d("VideoDialogGuideStrategy", StringBuilderCache.release(sb));
                InterfaceC298280Bfr interfaceC298280Bfr2 = this.LJ;
                if (interfaceC298280Bfr2 != null) {
                    interfaceC298280Bfr2.onPlayCompleted(i);
                }
            }

            @Override // X.InterfaceC298280Bfr
            public final void LIZIZ(int i, Bundle bundle2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoGuideStrategy onFinish, widget: ");
                sb.append(this.LIZJ.getValue());
                ALog.d("VideoDialogGuideStrategy", StringBuilderCache.release(sb));
                C0I3S.LJIIZILJ(i, this.LIZ, this.LIZJ, this.LIZIZ, "finish");
                InterfaceC298280Bfr interfaceC298280Bfr2 = this.LJ;
                if (interfaceC298280Bfr2 != null) {
                    interfaceC298280Bfr2.LIZIZ(i, this.LIZLLL);
                }
                this.LJI.invoke();
            }

            @Override // X.InterfaceC298280Bfr
            public final void LIZLLL(int i, int i2, Bundle bundle2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoGuideStrategy onStepChanged, widget: ");
                sb.append(this.LIZJ.getValue());
                ALog.d("VideoDialogGuideStrategy", StringBuilderCache.release(sb));
                InterfaceC298280Bfr interfaceC298280Bfr2 = this.LJ;
                if (interfaceC298280Bfr2 != null) {
                    interfaceC298280Bfr2.LIZLLL(i, i2, this.LIZLLL);
                }
            }

            {
                String str;
                List<AbstractC464630I3u> listLJIL;
                Bundle bundleLJIJ;
                this.LIZLLL = bundle;
                this.LJ = interfaceC298280Bfr;
                this.LJFF = onCancel;
                this.LJI = onFinish;
                AppWidgetUtils.LIZ.getClass();
                AppWidgetUtils.LIZLLL().getClass();
                BaseAppWidgetAction baseAppWidgetActionLIZ = AppWidgetMappingsUtil.LIZ(this.LIZJ);
                this.LIZ = (baseAppWidgetActionLIZ == null || (bundleLJIJ = baseAppWidgetActionLIZ.LJIJ(-1, bundle, null)) == null) ? new Bundle() : bundleLJIJ;
                this.getClass();
                Intrinsics.checkNotNullParameter(this.LIZJ, "appWidgetKey");
                AppWidgetUtils.LIZLLL().getClass();
                BaseAppWidgetAction baseAppWidgetActionLIZ2 = AppWidgetMappingsUtil.LIZ(this.LIZJ);
                if (baseAppWidgetActionLIZ2 != null && (listLJIL = baseAppWidgetActionLIZ2.LJIL(this.LIZJ, bundle)) != null && !listLJIL.isEmpty() && listLJIL.size() == 2 && (listLJIL.get(0) instanceof C1112050ew4) && (listLJIL.get(1) instanceof FloatGuideVideoStrategy)) {
                    this.LIZ.getClass();
                    str = "multi_video_window";
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
                this.LIZIZ = str;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new VideoGuideDialog(context, this.LIZ));
    }
}
