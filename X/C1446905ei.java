package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.BatchManageVideoViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05ei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1446905ei extends BatchManageVideoViewHolder {
    public final DuxCheckBox P1;
    public final FrameLayout T1;

    /* JADX WARN: Multi-variable type inference failed */
    public final void K2() {
        if (!((Aweme) this.a).canCacheToLocal) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "该视频不支持缓存", null, null, 0, true, null, false, 220, null);
        } else {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "视频已缓存", null, null, 0, true, null, false, 220, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1DXP
    public final void x2(View view) {
        super.x2(view);
        DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
        Aweme aweme = (Aweme) this.a;
        downLoadUtils.getClass();
        if (DownLoadUtils.LIZ(aweme) && !DownLoadUtils.LIZLLL((Aweme) this.a)) {
            DuxCheckBox duxCheckBox = this.P1;
            if (duxCheckBox != null) {
                duxCheckBox.performClick();
                return;
            }
            return;
        }
        K2();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1446905ei(View view, String eventLabel, InterfaceC1477705jg interfaceC1477705jg) {
        super(view, eventLabel, interfaceC1477705jg);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        this.P1 = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c88);
        this.T1 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i0y);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.batch_manage.BatchManageVideoViewHolder
    public final void H2(int i, int i2, Aweme aweme, String str, boolean z) {
        super.H2(i, i2, aweme, str, z);
        DownLoadUtils.LIZ.getClass();
        if (DownLoadUtils.LIZ(aweme) && !DownLoadUtils.LIZLLL(aweme)) {
            this.itemView.setAlpha(1.0f);
            return;
        }
        this.itemView.setAlpha(0.5f);
        FrameLayout frameLayout = this.T1;
        if (frameLayout == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 3522));
    }
}
