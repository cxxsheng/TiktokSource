package com.bytedance.android.livesdk.interactivity.comment.input;

import X.C1621630sBy;
import X.C1674706aM;
import X.InterfaceC1162204Zt;
import X.InterfaceC1426605bR;
import X.InterfaceC1575530qzc;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FixedChatInfo;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class OGCFixedCommentAdapter extends RecyclerView.Adapter<OGCFixedCommentViewHolder> {
    public final InterfaceC1426605bR a;
    public final DataCenter b;
    public final List<Pair<Integer, String>> c;
    public final Lazy d;
    public final Lazy e;
    public final int f;
    public final int g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        OGCFixedCommentViewHolder holder = (OGCFixedCommentViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Pair text = (Pair) ((ArrayList) this.c).get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
        holder.f = ((Number) text.getFirst()).intValue();
        holder.h2(false);
        int i2 = holder.f;
        if (i2 != 1) {
            if (i2 == 2) {
                View view = (View) holder.g.getValue();
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIJJ(view);
                }
                View view2 = (View) holder.g.getValue();
                if (view2 != null) {
                    view2.setClickable(false);
                    return;
                }
                return;
            }
            return;
        }
        View view3 = (View) holder.g.getValue();
        if (view3 != null) {
            UtilityKotlinExtentionsKt.LJIL(view3);
        }
        View view4 = (View) holder.g.getValue();
        if (view4 != null) {
            view4.setClickable(true);
        }
        TextView textView = (TextView) holder.j.getValue();
        if (textView == null) {
            return;
        }
        textView.setText((CharSequence) text.getSecond());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d42b0, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        if (PadConfigUtils.LIZJ()) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            layoutParams.height = C1621630sBy.LIZJ(65.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        }
        OGCFixedCommentViewHolder oGCFixedCommentViewHolder = new OGCFixedCommentViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (IImageModel) this.d.getValue(), (IImageModel) this.e.getValue(), Integer.valueOf(this.f), Integer.valueOf(this.g));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(oGCFixedCommentViewHolder.itemView, new ACListenerS16S0200000_2(oGCFixedCommentViewHolder, this, 138));
        return oGCFixedCommentViewHolder;
    }

    public OGCFixedCommentAdapter(InterfaceC1426605bR actionHandler, DataCenter dataCenter) {
        InterfaceC1702406ep<InterfaceC1575530qzc> interfaceC1702406epDr;
        InterfaceC1575530qzc value;
        FixedChatInfo fixedChatInfoBZ;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<String> interfaceC1162204ZtKb;
        String value2;
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.a = actionHandler;
        this.b = dataCenter;
        this.c = new ArrayList();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 107));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 108));
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenter, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epDr = interfaceC1583400rCJLIZ.Dr()) != null && (value = interfaceC1702406epDr.getValue()) != null && (fixedChatInfoBZ = value.BZ()) != null) {
            List<String> list = fixedChatInfoBZ.a;
            if (list != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (true) {
                    String str = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    String strReplace$default = (String) it.next();
                    if (StringsKt__StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "%v", false, 2, (Object) null)) {
                        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.b, 0L)) != null && (interfaceC1162204ZtKb = roomDataContext.kb()) != null && (value2 = interfaceC1162204ZtKb.getValue()) != null) {
                            str = value2;
                        }
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, "%v", str, false, 4, (Object) null);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("replace cityName: result = ");
                        sb.append(strReplace$default);
                        ALogger.i("OGCFixedCommentAdapter", StringBuilderCache.release(sb));
                    }
                    arrayList.add(TuplesKt.to(1, strReplace$default));
                }
                ((ArrayList) this.c).clear();
                int i = 0;
                do {
                    ((ArrayList) this.c).add(TuplesKt.to(2, ""));
                    i++;
                } while (i < 2);
                ((ArrayList) this.c).addAll(arrayList);
                int i2 = 0;
                do {
                    ((ArrayList) this.c).add(TuplesKt.to(2, ""));
                    i2++;
                } while (i2 < 2);
            }
            String str2 = fixedChatInfoBZ.e;
            if (str2 != null && str2.length() > 0) {
                this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(fixedChatInfoBZ.e);
            }
            String str3 = fixedChatInfoBZ.d;
            if (str3 != null && str3.length() > 0) {
                this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(fixedChatInfoBZ.d);
            }
        }
    }
}
