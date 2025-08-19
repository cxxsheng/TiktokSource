package X;

import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.view.RoundedConstraintLayout;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B8L, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B8L extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<C0BVM> a;
    public InterfaceC286350B4c b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C0B8L(int i) {
        List<C0BVM> cameraViewList = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(cameraViewList, "cameraViewList");
        this.a = cameraViewList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return !this.a.get(i).LJI ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d384d, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C0B8M(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d384b, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0B8O
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        int i2;
        InterfaceC1162704Zy<C0BVO> interfaceC1162704ZyPo1;
        C0BVO value;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0BVM c0bvm = (C0BVM) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
        if (c0bvm != null) {
            if (holder instanceof C0B8M) {
                C0B8M c0b8m = (C0B8M) holder;
                c0b8m.getClass();
                c0b8m.i = c0bvm;
                c0b8m.b.setText(c0bvm.LIZIZ);
                View viewLJIIJ = null;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1162704ZyPo1 = roomContextLIZLLL.po1()) != null && (value = interfaceC1162704ZyPo1.getValue()) != null) {
                    viewLJIIJ = value.LJIIJ(c0bvm.LIZ);
                }
                LinearLayout linearLayout = c0b8m.h;
                if (c0bvm.LJ) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                linearLayout.setVisibility(i2);
                if (c0bvm.LJFF) {
                    RoundedConstraintLayout roundedConstraintLayout = c0b8m.c;
                    float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(2);
                    float fLJIIIZ2 = UtilityKotlinExtentionsKt.LJIIIZ(8);
                    Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(c0b8m.itemView.getContext(), R.color.__res_0x7f06001c));
                    roundedConstraintLayout.d = fLJIIIZ2;
                    roundedConstraintLayout.e = fLJIIIZ;
                    if (numValueOf != null) {
                        roundedConstraintLayout.f = numValueOf.intValue();
                    }
                    roundedConstraintLayout.D1();
                    roundedConstraintLayout.invalidate();
                } else {
                    RoundedConstraintLayout roundedConstraintLayout2 = c0b8m.c;
                    roundedConstraintLayout2.d = UtilityKotlinExtentionsKt.LJIIIZ(8);
                    roundedConstraintLayout2.e = 0.0f;
                    roundedConstraintLayout2.D1();
                    roundedConstraintLayout2.invalidate();
                }
                if (viewLJIIJ != null) {
                    try {
                        c0b8m.h2(c0bvm, viewLJIIJ);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ada.cam56", "bi", "java/lang/Exception", ProfileManager.VERSION);
                        c0b8m.i2();
                    }
                } else {
                    c0b8m.i2();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0b8m.itemView, new ACListenerS43S0100000_6(c0b8m, 655));
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS19S0200000_6(this, c0bvm, 167));
        }
    }
}
