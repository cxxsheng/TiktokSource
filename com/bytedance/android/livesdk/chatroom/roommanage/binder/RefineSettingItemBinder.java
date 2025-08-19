package com.bytedance.android.livesdk.chatroom.roommanage.binder;

import X.C05F3;
import X.C07HW;
import X.C07HZ;
import X.C07RT;
import X.C1627510sLS;
import X.C183P;
import X.C1904007Rb;
import X.InterfaceC1621510sBm;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes34.dex */
public class RefineSettingItemBinder extends C1904007Rb<C07HZ> {
    public RefineSettingItemBinder() {
        super(false);
    }

    @Override // X.C1904007Rb, X.C0XF0
    public /* bridge */ /* synthetic */ RecyclerView.ViewHolder LIZLLL(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return LIZLLL(layoutInflater, viewGroup);
    }

    @Override // X.C1904007Rb
    /* renamed from: LJIIIZ, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(final C07RT holder, final C07HZ item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        super.LIZIZ(item, holder);
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(Reflection.getOrCreateKotlinClass(C07HW.class));
        if ((c1627510sLSLJFF instanceof C07HW) && c1627510sLSLJFF != null) {
            LiveSwitchButton liveSwitchButton = holder.e;
            liveSwitchButton.setChecked(item.n);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(item.r.LIZIZ);
            sb.append(", ");
            sb.append(item.n);
            liveSwitchButton.setTag(StringBuilderCache.release(sb));
            LiveRoomPermission liveRoomPermission = item.r;
            if (liveRoomPermission.LJ) {
                if (liveRoomPermission.LJI == 1) {
                    holder.b.setText(liveRoomPermission.LIZJ);
                    liveSwitchButton.setAlpha(0.34f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton, C05F3.LIZ(500L, new ALambdaS887S0100000_3(item, 415)));
                    return;
                }
                return;
            }
            liveSwitchButton.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.07Ha
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton2, boolean z) {
                    item.LIZLLL(holder, z);
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton, C05F3.LIZ(500L, new ALambdaS887S0100000_3(liveSwitchButton, 416)));
        }
    }
}
