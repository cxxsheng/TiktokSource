package X;

import Y.ASListenerS9S0200000_29;
import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0nKo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434910nKo extends RecyclerView.Adapter<C1362830lSY> {
    public final LiveEffectContextFactoryDelegate$Type a;
    public InterfaceC1434980nKv b;
    public List<? extends EffectCategoryResponse> c;
    public Context d;
    public final SparseArray<C1434920nKp> e;
    public final Map<Integer, RecyclerView> f;
    public final HashMap<Integer, Integer[]> g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends EffectCategoryResponse> list;
        if (Lists.isEmpty(this.c) || (list = this.c) == null) {
            return 0;
        }
        return list.size();
    }

    public C1434910nKo(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = type;
        this.e = new SparseArray<>();
        this.f = new HashMap();
        this.g = new HashMap<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.d = parent.getContext();
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3b1f, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0lSY
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        EffectCategoryResponse effectCategoryResponse;
        LinearLayoutManager linearLayoutManager;
        C1362830lSY holder = (C1362830lSY) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends EffectCategoryResponse> list = this.c;
        if (list != null && (effectCategoryResponse = list.get(holder.getAdapterPosition())) != null) {
            ImageModel imageModel = new ImageModel();
            ArrayList arrayList = new ArrayList();
            String icon_selected_url = effectCategoryResponse.getIcon_selected_url();
            if (icon_selected_url != null && !StringsKt__StringsKt.isBlank(icon_selected_url)) {
                arrayList.add(icon_selected_url);
            }
            if (Lists.isEmpty(arrayList)) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.image)).setImageResource(R.drawable.__res_0x7f086755);
            } else {
                imageModel.setUrls(arrayList);
                ImageUtil.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.image), imageModel, 0);
            }
            ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.recycler_view)).setLayoutManager(new LinearLayoutManager(this.d, 0, false));
            if (this.e.get(holder.getAdapterPosition()) == null) {
                C1434920nKp c1434920nKp = new C1434920nKp(this.a);
                c1434920nKp.c = new InterfaceC1434980nKv() { // from class: X.0nKr
                    @Override // X.InterfaceC1434980nKv
                    public final void LIZ(Boolean bool, Sticker sticker) {
                        boolean zBooleanValue = bool.booleanValue();
                        C1434910nKo c1434910nKo = this.LIZ;
                        if (sticker == null) {
                            c1434910nKo.getClass();
                            return;
                        }
                        InterfaceC1434980nKv interfaceC1434980nKv = c1434910nKo.b;
                        if (interfaceC1434980nKv == null) {
                            return;
                        }
                        interfaceC1434980nKv.LIZ(Boolean.valueOf(zBooleanValue), sticker);
                    }
                };
                ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.recycler_view)).addOnScrollListener(new ASListenerS9S0200000_29(holder, this, 2));
                this.e.put(holder.getAdapterPosition(), c1434920nKp);
            }
            C1434920nKp c1434920nKp2 = this.e.get(holder.getAdapterPosition());
            if (((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.recycler_view)).getAdapter() == null) {
                ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.recycler_view)).setAdapter(c1434920nKp2);
                RecyclerView.Adapter adapter = ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.recycler_view)).getAdapter();
                Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.android.live.effect.sticker.ui.gestureV3.LiveGestureMagicAdapterVCD");
                C1434920nKp c1434920nKp3 = (C1434920nKp) adapter;
                c1434920nKp3.getClass();
                if (!Lists.isEmpty(effectCategoryResponse.getTotalEffects())) {
                    ((ArrayList) c1434920nKp3.e).clear();
                    boolean zEquals = "heartb".equals(effectCategoryResponse.getKey());
                    Iterator<Effect> it = effectCategoryResponse.getTotalEffects().iterator();
                    while (it.hasNext()) {
                        Sticker stickerLIZIZ = C1434660nKP.LIZIZ(it.next());
                        stickerLIZIZ.setDownloaded(c1434920nKp3.a.H4(stickerLIZIZ));
                        stickerLIZIZ.setDoubleHandGesture(zEquals);
                        ((ArrayList) c1434920nKp3.e).add(stickerLIZIZ);
                    }
                    if (c1434920nKp3.d == null) {
                        for (Sticker sticker : LiveEffectContext.LJIIIZ(c1434920nKp3.b).LIZ().getCurrentSticker(C1431860nFt.LIZIZ)) {
                            Iterator it2 = ((ArrayList) c1434920nKp3.e).iterator();
                            while (it2.hasNext()) {
                                Sticker sticker2 = (Sticker) it2.next();
                                if (Sticker.equals(sticker, sticker2)) {
                                    c1434920nKp3.d = sticker2;
                                }
                            }
                        }
                    }
                    c1434920nKp3.notifyDataSetChanged();
                }
                ((HashMap) this.f).put(Integer.valueOf(holder.getAdapterPosition()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.recycler_view));
                Integer[] numArr = this.g.get(Integer.valueOf(holder.getAdapterPosition()));
                if (numArr != null && numArr.length == 2) {
                    RecyclerView.LayoutManager layoutManager = ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.recycler_view)).getLayoutManager();
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        linearLayoutManager.scrollToPositionWithOffset(numArr[0].intValue(), numArr[1].intValue());
                    }
                }
            }
        }
    }
}
