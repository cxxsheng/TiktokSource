package com.bytedance.android.livesdk.castscreen.padandpc.vm;

import X.C07HB;
import X.C07HE;
import X.C07HG;
import X.C2517009mv;
import Y.AConsumerS134S0100000_47;
import Y.AFunctionS478S0100000_47;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayType;
import com.bytedance.android.livesdk.castscreen.guide.PadAndPcGuideExpandType;
import com.bytedance.android.livesdk.castscreen.pad.vm.PadPlayViewModel;
import com.bytedance.android.livesdk.castscreen.padandpc.PadAndPcPlayDeviceListDialog;
import com.bytedance.android.livesdk.castscreen.pc.vm.CommonPlayViewModel;
import com.bytedance.android.livesdk.castscreen.pc.vm.PcPlayViewModel;
import com.bytedance.android.livesdk.castscreen.utils.LivePadPcTrace;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class PadAndPcPlayViewModel extends CommonPlayViewModel implements C07HB {

    /* renamed from: m, reason: collision with root package name */
    public final PcPlayViewModel f6239m = new PcPlayViewModel();
    public final PadPlayViewModel n = new PadPlayViewModel();
    public final PropertyOwner<List<C07HE>> o;
    public final PropertyOwner p;
    public final PropertyOwner<C07HE> q;
    public final PropertyOwner r;
    public final PropertyOwner<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final PropertyOwner f6240t;
    public final PropertyOwner<PadAndPcGuideExpandType> u;
    public final PropertyOwner v;
    public final PropertyOwner<String> w;
    public final PropertyOwner x;

    @Override // X.C07HB
    public final Property<List<C07HE>> Em0() {
        return this.p;
    }

    @Override // X.C07HB
    public final Property<C07HE> RS0() {
        return this.r;
    }

    @Override // X.C07HB
    public final PropertyOwner getPanelTitle() {
        return this.x;
    }

    @Override // X.C07HB
    public final PropertyOwner ld0() {
        return this.v;
    }

    @Override // X.C07HB
    public final PropertyOwner xz() {
        return this.f6240t;
    }

    @Override // com.bytedance.android.livesdk.castscreen.pc.vm.CommonPlayViewModel, X.C07HI
    public final void release() {
        Zk1(false);
        this.k.clear();
        this.f6239m.release();
        this.n.release();
        this.q.LIZJ(new C07HE(null, null, 3));
    }

    public PadAndPcPlayViewModel() {
        PropertyOwner<List<C07HE>> propertyOwner = new PropertyOwner<>(CollectionsKt__CollectionsKt.emptyList());
        this.o = propertyOwner;
        this.p = propertyOwner;
        PropertyOwner<C07HE> propertyOwner2 = new PropertyOwner<>(new C07HE(null, null, 3));
        this.q = propertyOwner2;
        this.r = propertyOwner2;
        PropertyOwner<Boolean> propertyOwner3 = new PropertyOwner<>(Boolean.TRUE);
        this.s = propertyOwner3;
        this.f6240t = propertyOwner3;
        PropertyOwner<PadAndPcGuideExpandType> propertyOwner4 = new PropertyOwner<>(PadAndPcGuideExpandType.None);
        this.u = propertyOwner4;
        this.v = propertyOwner4;
        PropertyOwner<String> propertyOwner5 = new PropertyOwner<>("正在寻找设备...");
        this.w = propertyOwner5;
        this.x = propertyOwner5;
    }

    @Override // X.C07HB
    public final void prepare() {
        RxUtilKt.LIZIZ(RxUtilKt.LJ(this.d).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 17), 9)), this.k);
        RxUtilKt.LIZIZ(this.o.map(new AFunctionS478S0100000_47((Function1) AFLambdaS355S0000000_3.get$arr$(88), 2)).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 18), 9)), this.k);
        PcPlayViewModel pcPlayViewModel = this.f6239m;
        RxUtilKt.LIZIZ(RxUtilKt.LJ(pcPlayViewModel.o).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 19), 9)), this.k);
        RxUtilKt.LIZIZ(RxUtilKt.LJ(pcPlayViewModel.q).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 20), 9)), this.k);
        RxUtilKt.LIZIZ(RxUtilKt.LJ(pcPlayViewModel.f.onEvent()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 21), 9)), this.k);
        pcPlayViewModel.h.onEvent().subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 22), 9));
        PadPlayViewModel padPlayViewModel = this.n;
        RxUtilKt.LIZIZ(RxUtilKt.LJ(padPlayViewModel.n).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 23), 9)), this.k);
        RxUtilKt.LIZIZ(RxUtilKt.LJ(padPlayViewModel.p).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 24), 9)), this.k);
        RxUtilKt.LIZIZ(RxUtilKt.LJ(padPlayViewModel.f.onEvent()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 25), 9)), this.k);
        padPlayViewModel.h.onEvent().subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 26), 9));
    }

    @Override // X.C07HB
    public final void Vf1(PadAndPcGuideExpandType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.u.LIZJ(type);
    }

    @Override // X.C07HB
    public final void Yk(Context context, RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PadAndPcPlayDeviceListDialog(context, roomContext, this.b));
    }

    @Override // X.C07HB
    public final void eW(long j, C07HG device, String schema) {
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.n.gl1(j, PlayType.PCPad, device, schema);
    }

    @Override // X.C07HB
    public final void AO0(long j, String anchorId, String str) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        LivePadPcTrace.AlogParamsBuilder alogParamsBuilder = new LivePadPcTrace.AlogParamsBuilder();
        alogParamsBuilder.LIZLLL("PadAndPcPlayViewModel");
        alogParamsBuilder.LIZIZ("开始扫描pad、pc设备");
        alogParamsBuilder.LIZJ();
        Zk1(true);
        this.q.LIZJ(new C07HE(null, null, 3));
        this.o.LIZJ(CollectionsKt__CollectionsKt.emptyList());
        this.f6239m.el1(j, anchorId, PlayType.PCPad, str);
        this.n.hl1(PlayType.PCPad);
    }

    @Override // X.C07HB
    public final void wo0(long j, String anchorId, C2517009mv device, String str) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(device, "device");
        this.f6239m.fl1(j, anchorId, PlayType.PCPad, device, str);
    }
}
