package X;

import Y.ACListenerS31S0300000_32;
import Y.ACListenerS44S0200000_32;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profit.privilege.model.danmu.DanmakuTabList;
import com.bytedance.android.live.profit.privilege.model.danmu.ITabItem;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.DanmakuSectionProvider$DanmakuSectionController$init$1;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581730r9c extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final InterfaceC1581720r9b a;
    public final boolean b;
    public final boolean c;
    public final List<ITabItem> d;
    public int e;
    public int f;
    public int g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((ITabItem) ((ArrayList) this.d).get(i)).getStyle();
    }

    public final void LLLLIL(ITabItem iTabItem) {
        if (iTabItem != null) {
            int i = 0;
            for (ITabItem iTabItem2 : this.d) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (iTabItem.getStyle() == iTabItem2.getStyle() && iTabItem.getStatus() == 0) {
                    this.e = i;
                }
                i = i2;
            }
        }
    }

    public final void LLLLL(DanmakuTabList tabList) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(tabList.getList());
        if (this.c) {
            if (this.b && ((ArrayList) this.d).size() == 4 && this.c) {
                this.f = (((C1621630sBy.LJJI() - (C1621630sBy.LIZJ(12.0f) * 2)) - (C1621630sBy.LIZJ(10.0f) * 3)) - C1621630sBy.LIZJ(78.0f)) / 3;
                return;
            }
            return;
        }
        if (tabList.getList().get(0).getStyle() == 21) {
            ((ArrayList) this.d).remove(0);
        }
        if (((ArrayList) this.d).size() >= 3) {
            this.f = ((C1621630sBy.LJJI() - (C1621630sBy.LIZJ(12.0f) * 2)) - (C1621630sBy.LIZJ(10.0f) * (((ArrayList) this.d).size() - 1))) / ((ArrayList) this.d).size();
            if (PadConfigUtils.LIZ()) {
                this.f = UtilityKotlinExtentionsKt.LJIIJ(78);
            }
        }
        this.g = C1621630sBy.LIZJ(36.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 21) {
            if (this.b) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3c5a, parent, false);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3c5b, parent, false);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C1095430eVG(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        if (this.b) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3c5c, parent, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3c5d, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1581740r9d(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final void LLLLJI(ITabItem iTabItem, String str) {
        int level;
        String str2;
        IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("user_id", currentUser.getIdString());
        IBaseUseHonor userHonor = currentUser.getUserHonor();
        if (userHonor != null) {
            level = userHonor.getLevel();
        } else {
            level = 0;
        }
        pairArr[1] = TuplesKt.to("privilege_level", String.valueOf(level));
        if (this.b) {
            str2 = "portrait";
        } else {
            str2 = "landscape";
        }
        pairArr[2] = TuplesKt.to("screen_layout", str2);
        pairArr[3] = TuplesKt.to("click_results", str);
        pairArr[4] = TuplesKt.to("danmu_level", String.valueOf(iTabItem.getStyle()));
        pairArr[5] = TuplesKt.to("results_reason", iTabItem.getToast());
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null) {
            iInteractivityInjectService.buildVsRoomLog(null, mapMutableMapOf);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_danmu_tab_click", mapMutableMapOf, IRoom.class, C274780Aj3.class);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        IImageModel img;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ITabItem iTabItem = (ITabItem) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if (iTabItem == null) {
            return;
        }
        boolean z = holder instanceof C1581740r9d;
        int i2 = R.drawable.__res_0x7f086506;
        int i3 = R.drawable.__res_0x7f08650a;
        if (z) {
            if (this.f > 0) {
                ((C1581740r9d) holder).a.getLayoutParams().width = this.f;
            }
            C1581740r9d c1581740r9d = (C1581740r9d) holder;
            c1581740r9d.a.getLayoutParams().height = this.g;
            if (i == this.e && ((ITabItem) ((ArrayList) this.d).get(i)).getStatus() == 0) {
                ImageView imageView = c1581740r9d.a;
                if (!this.c) {
                    i2 = R.drawable.__res_0x7f086505;
                }
                imageView.setBackgroundResource(i2);
            } else {
                ImageView imageView2 = c1581740r9d.a;
                if (!this.c) {
                    i3 = R.drawable.__res_0x7f086509;
                }
                imageView2.setBackgroundResource(i3);
            }
            if (this.b) {
                ImageView imageView3 = c1581740r9d.a;
                if (this.c) {
                    img = iTabItem.getImgV2();
                } else {
                    img = iTabItem.getImg();
                }
                ImageUtil.LJ(imageView3, img, 0);
            } else {
                ImageUtil.LJ(c1581740r9d.a, iTabItem.getLandscapeImgV2(), 0);
            }
            int status = iTabItem.getStatus();
            if (status != 0) {
                if (status != 1) {
                    if (status == 2) {
                        c1581740r9d.b.setVisibility(8);
                        c1581740r9d.a.setImageAlpha(128);
                    }
                } else {
                    c1581740r9d.b.setVisibility(0);
                }
            } else {
                c1581740r9d.b.setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS31S0300000_32(iTabItem, this, holder, 2));
            return;
        }
        if (!(holder instanceof C1095430eVG)) {
            return;
        }
        if (i == this.e) {
            ((C1095430eVG) holder).a.setBackgroundResource(R.drawable.__res_0x7f086506);
        } else {
            ((C1095430eVG) holder).a.setBackgroundResource(R.drawable.__res_0x7f08650a);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((C1095430eVG) holder).a, new ACListenerS44S0200000_32(this, iTabItem, 5));
    }

    public C1581730r9c(DanmakuSectionProvider$DanmakuSectionController$init$1 onItemSelectedListener, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(onItemSelectedListener, "onItemSelectedListener");
        this.a = onItemSelectedListener;
        this.b = z;
        this.c = z2;
        this.d = new ArrayList();
        this.g = C1621630sBy.LIZJ(40.0f);
    }
}
