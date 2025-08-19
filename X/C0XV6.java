package X;

import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.AntiAddictionServiceImpl;
import com.ss.android.ugc.aweme.sidebar.SideBarConst$ModuleUiType;
import com.ss.android.ugc.aweme.slide.managetime.TimeManagerBubbleHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XV6, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XV6 extends C852090XOa {
    public C0XV7 q;

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJL() {
        super.LJJIJL();
        C0XV7 c0xv7 = this.q;
        if (LJJJJZ() != null && c0xv7 != null) {
            Lazy lazy = TimeManagerBubbleHelper.LIZ;
            String tag = c0xv7.LIZ;
            String identifier = c0xv7.LIZJ;
            int i = c0xv7.LIZLLL;
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bubble_show_");
            sb.append(identifier);
            sb.append('_');
            sb.append(tag);
            if (((Keva) TimeManagerBubbleHelper.LIZ.getValue()).getInt(StringBuilderCache.release(sb), 0) >= i) {
                LJJJZ(null);
            }
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        C0XV7 c0xv7 = this.q;
        if (LJJJJZ() != null && c0xv7 != null) {
            Lazy lazy = TimeManagerBubbleHelper.LIZ;
            String tag = c0xv7.LIZ;
            String identifier = c0xv7.LIZJ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bubble_show_");
            sb.append(identifier);
            sb.append('_');
            sb.append(tag);
            String strRelease = StringBuilderCache.release(sb);
            Lazy lazy2 = TimeManagerBubbleHelper.LIZ;
            ((Keva) lazy2.getValue()).storeInt(strRelease, ((Keva) lazy2.getValue()).getInt(strRelease, 0) + 1);
            final String str = c0xv7.LIZIZ;
            Task.callInBackground(new Callable() { // from class: X.01x2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    String str2 = str;
                    if (str2 == null) {
                        str2 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, str2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_anti_addiction_guide_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.slide.managetime.TimeManagerBubbleHelper", "com.ss.android.ugc.aweme.slide.managetime.TimeManagerBubbleHelper$mobBubbleShow$1", "call", "()V", "0");
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        String strLIZIZ;
        String strLIZJ;
        super.LJJIL();
        if (Intrinsics.areEqual(LJJIFFI(), SideBarConst$ModuleUiType.PROFILE_VERTICAL_LIST.getValue())) {
            Lazy lazy = TimeManagerBubbleHelper.LIZ;
            C0UY2 c0uy2LJIIJJI = ComplianceServiceProvider.antiAddictionService().LJIIJJI();
            if (c0uy2LJIIJJI != null && (strLIZIZ = c0uy2LJIIJJI.LIZIZ()) != null && (strLIZJ = c0uy2LJIIJJI.LIZJ()) != null) {
                String identifier = ComplianceServiceProvider.antiAddictionService().LJJI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bubble_click_");
                sb.append(identifier);
                sb.append('_');
                sb.append(strLIZIZ);
                String strRelease = StringBuilderCache.release(sb);
                Lazy lazy2 = TimeManagerBubbleHelper.LIZ;
                if (!((Keva) lazy2.getValue()).getBoolean(strRelease, false)) {
                    int iLIZ = c0uy2LJIIJJI.LIZ();
                    Intrinsics.checkNotNullParameter(identifier, "identifier");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("bubble_show_");
                    sb2.append(identifier);
                    sb2.append('_');
                    sb2.append(strLIZIZ);
                    if (((Keva) lazy2.getValue()).getInt(StringBuilderCache.release(sb2), 0) < iLIZ) {
                        C0XV7 c0xv7 = new C0XV7(strLIZIZ, strLIZJ, identifier, c0uy2LJIIJJI.LIZ());
                        this.q = c0xv7;
                        LJJJZ(c0xv7.LIZIZ);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XV6(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        IAntiAddictionService iAntiAddictionServiceLIZIZ = AntiAddictionServiceImpl.LIZIZ();
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            iAntiAddictionServiceLIZIZ.LJJJJIZL(activity, "navigation_panel");
            if (LJJJJZ() != null) {
                LJJJZ(null);
                C0XV7 c0xv7 = this.q;
                if (c0xv7 != null) {
                    Lazy lazy = TimeManagerBubbleHelper.LIZ;
                    String tag = c0xv7.LIZ;
                    String identifier = c0xv7.LIZJ;
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(identifier, "identifier");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bubble_click_");
                    sb.append(identifier);
                    sb.append('_');
                    sb.append(tag);
                    ((Keva) TimeManagerBubbleHelper.LIZ.getValue()).storeBoolean(StringBuilderCache.release(sb), true);
                    final String str = c0xv7.LIZIZ;
                    Task.callInBackground(new Callable() { // from class: X.01x1
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            String str2 = str;
                            if (str2 == null) {
                                str2 = "";
                            }
                            eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, str2);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_anti_addiction_guide_bubble_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.slide.managetime.TimeManagerBubbleHelper", "com.ss.android.ugc.aweme.slide.managetime.TimeManagerBubbleHelper$mobBubbleClick$1", "call", "()V", "0");
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        }
    }
}
