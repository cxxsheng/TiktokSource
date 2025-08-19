package X;

import Y.ACListenerS0S0401000_2;
import Y.ACListenerS5S1201000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146930fqK extends RecyclerView.Adapter<C1146940fqL> {
    public final List<C1146920fqJ> a;
    public final int b;
    public final Boolean c;
    public final Function0<Unit> d;
    public List<C1146920fqJ> e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C1146920fqJ> list = this.e;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d14e6, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1146940fqL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [T, kotlin.Unit] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1146920fqJ c1146920fqJ;
        boolean z;
        String strLJFF;
        Context context;
        Integer numLIZIZ;
        C1146920fqJ c1146920fqJ2;
        C1146920fqJ c1146920fqJ3;
        String strLIZIZ;
        C1146940fqL holder = (C1146940fqL) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C1146920fqJ> list = this.e;
        C1118050f5k c1118050f5kLIZ = null;
        if (list != null) {
            c1146920fqJ = list.get(i);
        } else {
            c1146920fqJ = null;
        }
        holder.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindData is called, apply records is null ? ");
        if (c1146920fqJ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALog.i("RedPacketReceivedAdapter", StringBuilderCache.release(sb));
        if (c1146920fqJ != null) {
            C1111090euW.LIZ(c1146920fqJ.LIZJ(), new ALambdaS962S0100000_25(holder, 5));
            DuxTextView duxTextView = holder.b;
            String strLJ = c1146920fqJ.LJ();
            String strRelease = "";
            if (strLJ == null) {
                strLJ = "";
            }
            duxTextView.setText(strLJ);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                DuxTextView duxTextView2 = holder.c;
                String strLIZIZ2 = c1146920fqJ.LIZIZ();
                if (strLIZIZ2 == null) {
                    strLIZIZ2 = "";
                }
                duxTextView2.setText(strLIZIZ2);
                DuxTextView duxTextView3 = holder.d;
                C1118040f5j c1118040f5jLJI = c1146920fqJ.LJI();
                if (c1118040f5jLJI != null && (strLIZIZ = c1118040f5jLJI.LIZIZ()) != null) {
                    Integer numLIZJ = c1118040f5jLJI.LIZJ();
                    if (numLIZJ != null && numLIZJ.intValue() == 1) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strLIZIZ);
                        String strLIZ = c1118040f5jLJI.LIZ();
                        if (strLIZ == null) {
                            strLIZ = "元";
                        }
                        sb2.append(strLIZ);
                        strRelease = StringBuilderCache.release(sb2);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strLIZIZ);
                        String strLIZ2 = c1118040f5jLJI.LIZ();
                        if (strLIZ2 == null) {
                            strLIZ2 = "金币";
                        }
                        sb3.append(strLIZ2);
                        strRelease = StringBuilderCache.release(sb3);
                    }
                }
                duxTextView3.setText(strRelease);
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            if (Intrinsics.areEqual(c1146920fqJ.LIZLLL(), Boolean.TRUE)) {
                holder.e.setVisibility(0);
            }
        }
        List<C1146920fqJ> list2 = this.e;
        if (list2 != null && (c1146920fqJ3 = list2.get(i)) != null) {
            strLJFF = c1146920fqJ3.LJFF();
        } else {
            strLJFF = null;
        }
        int i2 = this.b;
        Boolean bool = this.c;
        List<C1146920fqJ> list3 = this.e;
        if (list3 != null && (c1146920fqJ2 = list3.get(i)) != null) {
            c1118050f5kLIZ = c1146920fqJ2.LIZ();
        }
        Function0<Unit> onClick = this.d;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("initListener is called, schema is ");
        sb4.append(strLJFF);
        ALog.i("RedPacketReceivedAdapter", StringBuilderCache.release(sb4));
        if (strLJFF != null && (context = holder.itemView.getContext()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS5S1201000_2(i2, bool, context, strLJFF, 0));
            if (c1118050f5kLIZ != null && (numLIZIZ = c1118050f5kLIZ.LIZIZ()) != null && numLIZIZ.intValue() == 2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.f, new ACListenerS0S0401000_2(i2, onClick, c1118050f5kLIZ, bool, context, 1));
            }
        }
    }

    public C1146930fqK(List<C1146920fqJ> dataList, int i, Boolean bool, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.a = dataList;
        this.b = i;
        this.c = bool;
        this.d = onClick;
        this.e = dataList;
    }
}
