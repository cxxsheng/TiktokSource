package X;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y8E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1849950y8E<T extends BaseInfo> {
    public final T LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public InterfaceC1849940y8D LIZLLL;

    public void LIZIZ() {
        throw null;
    }

    public void LIZJ() {
    }

    public final void LIZ(InterfaceC1849940y8D compatible) {
        RemoteImageView remoteImageViewLIZJ;
        View viewLIZLLL;
        List<View> listLJFF;
        Intrinsics.checkNotNullParameter(compatible, "compatible");
        this.LIZLLL = compatible;
        AppCompatTextView appCompatTextViewLIZIZ = compatible.LIZIZ();
        if (appCompatTextViewLIZIZ != null) {
            C1707880uR5.LIZLLL(appCompatTextViewLIZIZ);
        }
        InterfaceC1849940y8D interfaceC1849940y8D = this.LIZLLL;
        if (interfaceC1849940y8D != null && (listLJFF = interfaceC1849940y8D.LJFF()) != null) {
            for (View view : listLJFF) {
                if (view != null) {
                    C1707880uR5.LIZLLL(view);
                }
            }
        }
        InterfaceC1849940y8D interfaceC1849940y8D2 = this.LIZLLL;
        if (interfaceC1849940y8D2 != null && (viewLIZLLL = interfaceC1849940y8D2.LIZLLL()) != null) {
            C1707880uR5.LIZLLL(viewLIZLLL);
        }
        InterfaceC1849940y8D interfaceC1849940y8D3 = this.LIZLLL;
        if (interfaceC1849940y8D3 != null && (remoteImageViewLIZJ = interfaceC1849940y8D3.LIZJ()) != null) {
            remoteImageViewLIZJ.setActualImageResource(0);
            C1707880uR5.LJFF(remoteImageViewLIZJ);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(remoteImageViewLIZJ, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageViewLIZJ, null);
            remoteImageViewLIZJ.setClickable(false);
        }
        LIZIZ();
    }

    public C1849950y8E(T info, Integer num) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = info;
        this.LIZIZ = num;
        this.LIZJ = "status_component";
    }
}
