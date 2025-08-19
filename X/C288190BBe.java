package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C288190BBe extends C0XF0<C0B79, C288200BBf> {
    public final int b;
    public final boolean c;
    public final Function0<Unit> d;
    public boolean e;

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d41, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0BBf
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
            }
        };
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder holder, C0B79 item) {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.b == 4) {
            View view = holder.itemView;
            view.setPadding(view.getPaddingLeft(), UtilityKotlinExtentionsKt.LJIIJ(10), view.getPaddingRight(), view.getPaddingBottom());
            HashMap map = new HashMap();
            C295180Bar.LJJIIZI(C0BTH.LIZ(), map);
            C295180Bar.LJJIII(Integer.valueOf(C0BTH.LIZ()), null, map);
            map.put("request_page", "invite");
            Pair<String, String> pairLJFF = C295180Bar.LJFF();
            map.put(pairLJFF.getFirst(), pairLJFF.getSecond());
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_invite_user_button_show", map, IRoom.class, C274780Aj3.class);
        }
        boolean z = this.c;
        if (!C295180Bar.LJIIIIZZ()) {
            HashMap map2 = new HashMap();
            if (z) {
                str = "voice_live";
            } else {
                str = "video_live";
            }
            map2.put("live_type", str);
            C295180Bar.LJJIII(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map2);
            C295180Bar.LJJIJIIJI(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), map2);
            C295180Bar.LJJIJLIJ("livesdk_audience_invite_user_button_show", map2, new Object[0]);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS40S0100000_2(this, 397));
        if (!this.e) {
            this.e = true;
        }
    }

    public C288190BBe(int i, boolean z, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.b = i;
        this.c = z;
        this.d = onClick;
    }
}
