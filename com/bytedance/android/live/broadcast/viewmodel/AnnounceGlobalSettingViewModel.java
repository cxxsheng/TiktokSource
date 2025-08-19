package com.bytedance.android.live.broadcast.viewmodel;

import X.AbstractC212786188v;
import X.C1606420rnR;
import X.C1637570sbg;
import X.C212807189q;
import X.C212811189u;
import X.C289320BFn;
import X.C945080aal;
import X.C951570alE;
import X.C959580ay9;
import X.InterfaceC1162204Zt;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import com.bytedance.android.live.broadcast.dialog.AnnounceGlobalSettingDialog;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.heytap.mcssdk.constant.MessageConstant;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class AnnounceGlobalSettingViewModel extends AbstractC212786188v {

    /* renamed from: m, reason: collision with root package name */
    public static final C212811189u f5660m;
    public static final /* synthetic */ KProperty<Object>[] n;
    public static final String o;
    public static final int p;
    public static final int q;
    public final C951570alE k;
    public boolean l;

    public final InterfaceC1162204Zt<C959580ay9> jl1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, n[0]);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.189u] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AnnounceGlobalSettingViewModel.class, "uiState", "getUiState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        n = new KProperty[]{propertyReference1Impl};
        f5660m = new Object() { // from class: X.189u
        };
        o = "AnnounceGlobalSettingViewModel";
        p = 6;
        q = 7;
    }

    @Override // X.AbstractC212786188v
    public final void el1(C289320BFn action) {
        int i;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C212807189q) {
            AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
            if (this.l) {
                i = q;
            } else {
                i = p;
            }
            Observable observableSubmitAnnouncementOpt$default = AnnouncementApi.CC.submitAnnouncementOpt$default(announcementApi, 0, 0, "", "", false, "", 0L, 0, true, "", i, 0L, 0L, null, MessageConstant.CommandId.COMMAND_BASE, null);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableSubmitAnnouncementOpt$default.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 81), 89), new AConsumerS130S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(14), 89)), this.f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnounceGlobalSettingViewModel(Context context, AnnounceGlobalSettingDialog lifeOwner) {
        super(context, lifeOwner);
        Intrinsics.checkNotNullParameter(lifeOwner, "lifeOwner");
        this.k = C1606420rnR.LIZ(this, new C959580ay9(false), AFLambdaS390S0000000_32.get$arr$(332));
        this.l = true;
    }
}
