package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.view.PlayEntireSongSwitchCache;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AwD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199661AwD extends RecyclerView.ViewHolder {
    public final InterfaceC2199691AwG a;
    public DmtSettingSwitch b;
    public ViewGroup c;
    public ViewGroup d;
    public ViewGroup e;
    public DmtTextView f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2199661AwD(View itemView, InterfaceC2199691AwG interfaceC2199691AwG) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC2199691AwG;
        this.b = (DmtSettingSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.thr);
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zn__res_0x7f0aa757);
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zny);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.thq);
        DmtSettingSwitch dmtSettingSwitch = this.b;
        if (dmtSettingSwitch != null) {
            dmtSettingSwitch.setEnableTouch(false);
        }
        DmtSettingSwitch dmtSettingSwitch2 = this.b;
        if (dmtSettingSwitch2 != null) {
            dmtSettingSwitch2.setChecked(((Keva) PlayEntireSongSwitchCache.LIZ.getValue()).getBoolean("profile_play_entire_song_stitch", true));
        }
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new DebounceOnClickListener() { // from class: X.1AwE
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    boolean zIsChecked;
                    DmtSettingSwitch dmtSettingSwitch3 = this.a.b;
                    if (dmtSettingSwitch3 != null) {
                        zIsChecked = dmtSettingSwitch3.isChecked();
                    } else {
                        zIsChecked = true;
                    }
                    boolean z = !zIsChecked;
                    DmtSettingSwitch dmtSettingSwitch4 = this.a.b;
                    if (dmtSettingSwitch4 != null) {
                        dmtSettingSwitch4.setChecked(z);
                    }
                    ((Keva) PlayEntireSongSwitchCache.LIZ.getValue()).storeBoolean("profile_play_entire_song_stitch", z);
                    InterfaceC2199691AwG interfaceC2199691AwG2 = this.a.a;
                    if (interfaceC2199691AwG2 != null) {
                        interfaceC2199691AwG2.LIZ();
                    }
                }
            });
        }
        ViewGroup viewGroup2 = this.e;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new DebounceOnClickListener() { // from class: X.1AwF
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    InterfaceC2199691AwG interfaceC2199691AwG2 = this.a.a;
                    if (interfaceC2199691AwG2 != null) {
                        interfaceC2199691AwG2.onPlayAllClick();
                    }
                }
            });
        }
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ths);
    }
}
