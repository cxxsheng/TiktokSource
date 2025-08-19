package X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fCs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1122470fCs implements SheetAction {
    public static boolean a;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        return R.drawable.__res_0x7f085926;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f117ff5;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f085926;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return ChannelKey.addDesktopComponent.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    public C1122470fCs(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!a) {
            DesktopAppServiceImpl.LJIIZILJ().LJIILIIL("ug_aweme_desktop", "share_panel", new InterfaceC1110430etS() { // from class: X.0es1
                @Override // X.InterfaceC1110430etS
                public final void LJIILIIL(C1110350etK sceneInfo) {
                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                }

                @Override // X.InterfaceC1110430etS
                public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                    Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
                }

                @Override // X.InterfaceC1110430etS
                public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                    C1105450elQ.LJ(c1110350etK, c1110230et8);
                }

                @Override // X.InterfaceC1110430etS
                public final void LJFF(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                    C1105450elQ.LIZLLL(c1110350etK, c1110250etA);
                }

                @Override // X.InterfaceC1110430etS
                public final void LJII(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                    C1105450elQ.LIZJ(c1110350etK, c1110230et8);
                }

                @Override // X.InterfaceC1110430etS
                public final void LJIILJJIL(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                    C1105450elQ.LIZ(c1110350etK, c1110250etA);
                }

                @Override // X.InterfaceC1110430etS
                public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                    C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
                }

                @Override // X.InterfaceC1110430etS
                public final void LIZIZ(C1110350etK sceneInfo, String failType) {
                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    if (Intrinsics.areEqual(failType, "global_can_not_execute")) {
                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), C817760Vvn.LJFF(R.string.__res_0x7f117ff6), 1).show();
                    } else {
                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), C817760Vvn.LJFF(R.string.__res_0x7f117ff7), 1).show();
                    }
                }
            });
            a = true;
        }
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData("ug_aweme_desktop", "share_panel", "none_guide", "passAll", "0", StringBuilderCache.release(sb), null);
        desktopAppManager.getClass();
        DesktopAppManager.LJIIZILJ(false, desktopRequestData);
    }
}
