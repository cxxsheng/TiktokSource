package com.bytedance.android.format.live.rips.interaction.nocleanscreen;

import X.C1708080uRP;
import X.C2277931DzA;
import X.C674860QSj;
import X.C674870QSk;
import X.InterfaceC1162204Zt;
import X.InterfaceC1728110uxi;
import Y.ACListenerS74S0100000_37;
import Y.AConsumerS124S0100000_37;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveExplainServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.livesdk.chatroom.ui.SmoothLinearLayoutManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLiveDebugMessageUI extends RipsUI<NothingLogic, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public C674860QSj adapter;
    public ArrayList<String> dataList;
    public final ReadOnlyProperty explainServiceLogic$delegate;
    public final Lazy formatRoomContext$delegate;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public RecyclerView recycleView;
    public TextView tvMockExplainContent;
    public TextView tvMockExplainEnd;
    public TextView tvMockExplainStart;
    public TextView tvVolumeChangeInfo;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3b79;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final C2277931DzA getFormatRoomContext() {
        return (C2277931DzA) this.formatRoomContext$delegate.getValue();
    }

    public final FormatLiveExplainServiceLogic getExplainServiceLogic() {
        return (FormatLiveExplainServiceLogic) this.explainServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveDebugMessageUI.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveDebugMessageUI.class, "explainServiceLogic", "getExplainServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveExplainServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveDebugMessageUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.liveServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveServiceLogic.class, null);
        this.explainServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveExplainServiceLogic.class, null);
        this.formatRoomContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 48));
        StringBuilder sb = StringBuilderCache.get();
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        sb.append(new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date()));
        sb.append("：等待进房接口响应...");
        this.dataList = CollectionsKt__CollectionsKt.arrayListOf(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        this.recycleView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.fqp);
        this.tvMockExplainStart = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id._2pf_res_0x7f0aba7b);
        this.tvMockExplainContent = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id._2pd_res_0x7f0aba79);
        this.tvMockExplainEnd = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id._2pe_res_0x7f0aba7a);
        this.tvVolumeChangeInfo = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id._3kf_res_0x7f0ac002);
        return viewOnCreateView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0QSj, androidx.recyclerview.widget.RecyclerView$Adapter] */
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        InterfaceC1162204Zt interfaceC1162204Zt2;
        Observable observableOnValueChanged2;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        RecyclerView recyclerView = this.recycleView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new SmoothLinearLayoutManager(myView.getContext()));
        }
        ?? r1 = new RecyclerView.Adapter<C674870QSk>(this.dataList) { // from class: X.0QSj
            public final List<String> a;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(dataList, "dataList");
                this.a = dataList;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C674870QSk holder = (C674870QSk) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                String str = this.a.get(i);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                holder.a.setText(str);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3b78, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C674870QSk(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        };
        this.adapter = r1;
        RecyclerView recyclerView2 = this.recycleView;
        if (recyclerView2 != 0) {
            recyclerView2.setAdapter(r1);
        }
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1162204Zt2 = (InterfaceC1162204Zt) formatRoomContext.L0.LIZ(formatRoomContext, C2277931DzA.L1[52])) != null && (observableOnValueChanged2 = interfaceC1162204Zt2.onValueChanged()) != null) {
            observableOnValueChanged2.subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS933S0100000_49(this, 56), 5));
        }
        C2277931DzA formatRoomContext2 = getFormatRoomContext();
        if (formatRoomContext2 != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) formatRoomContext2.P0.LIZ(formatRoomContext2, C2277931DzA.L1[53])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 31), 5));
        }
        TextView textView = this.tvMockExplainStart;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS74S0100000_37(this, 1));
        }
        TextView textView2 = this.tvMockExplainContent;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS74S0100000_37(this, 2));
        }
        TextView textView3 = this.tvMockExplainEnd;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS74S0100000_37(this, 3));
        }
    }
}
