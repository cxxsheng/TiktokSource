package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.tools.ToolsExtKt;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15D6, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15D6 implements IBasePushPermissionLoadStrategy<IPushPermissionGuideData> {
    public final WeakReference<FragmentActivity> LIZ;
    public final WeakReference<Fragment> LIZIZ;
    public final C15DS LIZJ;

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final PermissionType getPermissionType() {
        return PermissionType.PERMISSION_TYPE_CUSTOMIZED;
    }

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
        return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15D9
            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadFailed(FailedType failedType) {
                Intrinsics.checkNotNullParameter(failedType, "failedType");
            }

            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                final IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
                if (iPushApiCreateIPushApibyMonsterPlugin != null) {
                    final C15D6 c15d6 = this.LIZ;
                    iPushApiCreateIPushApibyMonsterPlugin.tryShowSystemGuide(new InterfaceC453990HkQ() { // from class: X.15DA
                        @Override // X.InterfaceC453990HkQ
                        public final void showResult(boolean z) {
                            if (!z) {
                                C15D6 c15d62 = c15d6;
                                IPushPermissionGuideData iPushPermissionGuideData2 = uiComponent;
                                c15d62.getClass();
                                ToolsExtKt.runInUIThread(new ALambdaS567S0200000_42(c15d62, iPushPermissionGuideData2, 58));
                            }
                        }
                    }, uiComponent);
                }
            }
        };
    }

    public C15D6(FragmentActivity fragmentActivity) {
        this.LIZ = new WeakReference<>(fragmentActivity);
        this.LIZJ = new C15DS();
    }

    public C15D6(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZIZ = new WeakReference<>(fragment);
        this.LIZJ = new C15DS();
    }
}
