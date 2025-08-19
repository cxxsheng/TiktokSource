package com.bytedance.android.live.profit.redpacket;

import X.C0PBC;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C1588280rKB;
import X.C1634600sWt;
import X.C1634620sWv;
import X.C1641000shD;
import X.C1641050shI;
import X.C17OW;
import X.C17PU;
import X.C17QR;
import X.C17R6;
import X.C17RP;
import X.C17RW;
import X.C17S1;
import X.C17S5;
import X.C17S6;
import X.C17S7;
import X.C17SA;
import X.C17SB;
import X.C17SD;
import X.C17SE;
import X.C17SF;
import X.C17SR;
import X.C17SS;
import X.C17ST;
import X.C17SY;
import X.C20936016pX;
import X.C21075417Sr;
import X.C21075517Ss;
import X.C21075617St;
import X.C21198317qk;
import X.C658270Pl8;
import X.C776610URs;
import X.InterfaceC1486810ogW;
import X.InterfaceC1628150sMU;
import X.InterfaceC1642330sjM;
import X.InterfaceC20867216eR;
import X.InterfaceC20992016yZ;
import X.InterfaceC21071517Re;
import X.InterfaceC824070WEg;
import Y.AActionS602S0100000_43;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.redpacket.trace.RedPacketTraceMonitor;
import com.bytedance.android.live.profit.util.ProfitUtilsKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.sti.RevStiElementType;
import com.bytedance.android.livesdk.revenue.user.RevVcdAuthorizationSource;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class RedPacketIconModel extends C17S1<C17SA> {
    public static final C21075617St A = C21075517Ss.LIZ(5);
    public final RedPacketScope f;
    public final RedPacketViewModel g;
    public final C17QR h;
    public final InterfaceC1628150sMU i;
    public final InterfaceC1642330sjM j;
    public final RedPacketHybridService k;
    public final RedPacketRepository l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f6053m;
    public final CompositeDisposable n;
    public Disposable o;
    public boolean p;
    public String q;
    public boolean r;
    public C17RP s;

    /* renamed from: t, reason: collision with root package name */
    public final PropertyOwner<Integer> f6054t;
    public boolean u;
    public String v;
    public String w;
    public final String x;
    public int y;
    public final PropertyOwner<Boolean> z;

    public final IRoom getRoom() {
        return this.j.k6();
    }

    @Override // X.C17S1, com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void onDestroy() {
        this.f6053m.dispose();
    }

    @Override // X.C17S1, com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void LIZIZ() {
        C17RP c17rp = this.s;
        if (c17rp != null) {
            c17rp.LIZLLL();
        }
        this.n.clear();
    }

    @Override // X.C17S1, com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void onAppear() {
        ALogger.i("RedPacketIconMode", "on appear");
        if (this.o == null) {
            this.o = C0PBC.LIZJ(this.g.a.n).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS927S0100000_43(this, 205), 54));
        }
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void onClick() {
        LJJIIJZLJL(false);
        int i = this.y;
        if (i == 0) {
            C1634600sWt.LIZ(this.f, C1634620sWv.LIZIZ);
        } else {
            C1634600sWt.LIZJ(this.f, C1634620sWv.LIZIZ, String.valueOf(i), LJIIZILJ(this.y), this.w, this.x);
        }
    }

    @Override // X.C17S1
    public final void LJJII() {
        Disposable disposableSubscribe = C0PBC.LIZJ(this.g.e).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS927S0100000_43(this, 206), 54));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIJI(disposableSubscribe);
        Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C1588280rKB.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS927S0100000_43(this, 207), 54));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        LJIJI(disposableSubscribe2);
        Disposable disposableSubscribe3 = this.g.i.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS927S0100000_43(this, 213), 54));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        LJIJI(disposableSubscribe3);
        Disposable disposableSubscribe4 = C0PBC.LIZJ(this.g.k).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS927S0100000_43(this, 214), 54));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe4, "subscribe(...)");
        LJIJI(disposableSubscribe4);
        RxUtilKt.LIZIZ(C0PBC.LIZJ(this.l.r).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS927S0100000_43(this, 209), 54)), this.f6053m);
        RxUtilKt.LIZIZ(C0PBC.LIZJ(this.l.v).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS927S0100000_43(this, 210), 54)), this.f6053m);
        RxUtilKt.LIZIZ(C0PBC.LIZJ(this.l.f6056t).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS927S0100000_43(this, 211), 54)), this.f6053m);
        Disposable disposableSubscribe5 = C0PBC.LIZJ(this.g.a.l).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS927S0100000_43(this, 208), 54));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe5, "subscribe(...)");
        LJIJI(disposableSubscribe5);
    }

    public final void LJJIIZI() {
        String str;
        Uri.Builder builderBuildUpon = Uri.parse("sslocal://webcast_webview").buildUpon();
        ReadOnlyProperty readOnlyProperty = C17ST.LJ;
        KProperty<?>[] kPropertyArr = C17ST.LIZ;
        String str2 = (String) readOnlyProperty.getValue(null, kPropertyArr[3]);
        Integer num = (Integer) ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getClientABValue(C17ST.LJIIL);
        if (((Boolean) C17ST.LJIIJ.getValue(null, kPropertyArr[9])).booleanValue() || (num != null && num.intValue() == 1)) {
            builderBuildUpon = Uri.parse("sslocal://webcast_lynxview").buildUpon();
            str2 = (String) C17ST.LJIIJJI.getValue(null, kPropertyArr[10]);
        }
        Uri.Builder builderBuildUpon2 = Uri.parse(str2).buildUpon();
        IBaseUser owner = getRoom().getOwner();
        if (owner != null) {
            builderBuildUpon2.appendQueryParameter("anchor_id", owner.getIdString());
        }
        builderBuildUpon2.appendQueryParameter("room_id", String.valueOf(getRoom().getId()));
        IBaseUser currentUser = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser();
        Intrinsics.checkNotNullParameter(currentUser, "<this>");
        IBaseUseHonor userHonor = currentUser.getUserHonor();
        if (userHonor != null && userHonor.getLevel() == 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        builderBuildUpon2.appendQueryParameter("is_first_consume", str);
        builderBuildUpon2.appendQueryParameter("room_type", C17SR.LIZJ());
        Uri uriBuild = builderBuildUpon2.build();
        Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
        if (queryParameterNames != null) {
            for (String str3 : queryParameterNames) {
                builderBuildUpon.appendQueryParameter(str3, uriBuild.getQueryParameter(str3));
            }
        }
        InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
        Context context = getContext();
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        interfaceC824070WEg.S(context, string);
    }

    public final boolean LJJIIJ(boolean z) {
        IBaseUser owner;
        if (!C1641000shD.LIZ() || C17R6.LIZJ() == null || !C17R6.LIZJ().LIZJ() || (owner = getRoom().getOwner()) == null || !owner.isVcdAdversaryContentAuthorized()) {
            return false;
        }
        if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().isVcdAdversaryContentAuthorized() && !this.r && z) {
            C21198317qk.LIZLLL(C17R6.LIZJ().LIZIZ());
            this.r = true;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final InterfaceC21071517Re LJIIIIZZ(Object obj) {
        View view;
        C17SA state = (C17SA) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        ViewGroup viewGroup = null;
        if (state instanceof C17S7) {
            C17RP c17rp = (C17RP) LJIIIZ(C17RP.class);
            c17rp.setContentView(c17rp.LIZ());
            View contentView = c17rp.getContentView();
            if (contentView instanceof ViewGroup) {
                viewGroup = (ViewGroup) contentView;
            }
            C17SS.LIZLLL(viewGroup, state, this.h);
            c17rp.setContentRightMargin(C1641050shI.LIZIZ(10));
            c17rp.setContentTopMargin(C1641050shI.LIZIZ(6));
            this.s = c17rp;
            Disposable disposableSubscribe = C0PBC.LIZJ(this.f6054t).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 65), 54));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            LJIIJJI(disposableSubscribe);
            this.f6054t.LIZJ(0);
            return c17rp;
        }
        if (state instanceof C17S6) {
            InterfaceC21071517Re interfaceC21071517ReLJIIIZ = LJIIIZ(C17SB.class);
            C17SB c17sb = (C17SB) interfaceC21071517ReLJIIIZ;
            c17sb.setContentView(c17sb.LIZ());
            View contentView2 = c17sb.getContentView();
            if (contentView2 instanceof ViewGroup) {
                viewGroup = (ViewGroup) contentView2;
            }
            C17SS.LIZLLL(viewGroup, state, this.h);
            c17sb.setContentRightMargin(C1641050shI.LIZIZ(10));
            c17sb.setContentTopMargin(C1641050shI.LIZIZ(6));
            return interfaceC21071517ReLJIIIZ;
        }
        if (state instanceof C17S5) {
            InterfaceC21071517Re interfaceC21071517ReLJIIIZ2 = LJIIIZ(C17OW.class);
            C17OW c17ow = (C17OW) interfaceC21071517ReLJIIIZ2;
            HSImageView hSImageView = new HSImageView(getContext());
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilderNewInstance = GenericDraweeHierarchyBuilder.newInstance(getContext().getResources());
            genericDraweeHierarchyBuilderNewInstance.setFadeDuration(0);
            InterfaceC21071517Re currentView = getCurrentView();
            if (currentView != null && (view = currentView.getView()) != null) {
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    view.layout(0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
                    view.draw(canvas);
                    genericDraweeHierarchyBuilderNewInstance.setPlaceholderImage(new BitmapDrawable(getContext().getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                }
            }
            hSImageView.setHierarchy(genericDraweeHierarchyBuilderNewInstance.build());
            c17ow.setContentView(hSImageView);
            return interfaceC21071517ReLJIIIZ2;
        }
        if (state instanceof C17SE) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0103  */
    @Override // X.C17S1, com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(int r17) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.redpacket.RedPacketIconModel.LJIJ(int):void");
    }

    public final void LJJIIJZLJL(boolean z) {
        C17SD c17sd;
        String str;
        C17S5 c17s5;
        int i = this.y;
        if (i == 6 || i == 7) {
            this.z.LIZJ(Boolean.TRUE);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStiClicked--");
            sb.append(this.z.c.booleanValue());
            ALogger.i("RedPacketIconMode", StringBuilderCache.release(sb));
        }
        Object currentState = getCurrentState();
        C17SF c17sf = null;
        if ((currentState instanceof C17SD) && (c17sd = (C17SD) currentState) != null) {
            C17SF c17sfLIZ = c17sd.LIZ();
            if ((c17sd instanceof C17S5) && (c17s5 = (C17S5) c17sd) != null) {
                c17sf = c17s5.LIZ;
            }
            if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin()) {
                ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).i1(getContext(), AFLambdaS388S0000000_30.get$arr$(251));
            } else if (LJJIIJ(false)) {
                LJJIIZ(c17sf, CollectionsKt__CollectionsKt.emptyList(), RedPacketDialogShowFrom.STI_CLICK);
            } else {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                LJIJI(RxUtilKt.LJIIJJI(new C17PU((FragmentActivity) context).LIZ(RevVcdAuthorizationSource.RedPacketRush), "RedPacketIconModel", new ALambdaS516S0200000_43(this, c17sf, 40)));
            }
            C17SY currentPacket = c17sfLIZ.getState().getInfo();
            boolean zIsAnchor = this.j.isAnchor();
            Intrinsics.checkNotNullParameter(currentPacket, "currentPacket");
            long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(currentPacket.LJ.LIZJ(RedPacketUtilsKt.LIZLLL()).a / C21075617St.c, 0L);
            int i2 = currentPacket.LJIIIZ;
            Pair[] pairArr = new Pair[3];
            if (z) {
                str = "all";
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            pairArr[0] = TuplesKt.to("click_from", str);
            pairArr[1] = TuplesKt.to("money", String.valueOf(i2));
            pairArr[2] = TuplesKt.to("time", String.valueOf(jCoerceAtLeast));
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            C17SR.LIZ(mapMutableMapOf, currentPacket, zIsAnchor);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_redpackage_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                RedPacketTraceMonitor.LIZ(RedPacketTraceMonitor.EventName.TTLIVE_RED_PACKET_CLICK.getEventName(), "", MapsKt__MapsKt.emptyMap());
                LJIJI(RxUtilKt.LJIIJJI(RedPacketApiDataSource.LIZ(getRoom()), "RedPacketIconModel", AFLambdaS402S0000000_43.get$arr$(17)));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0324  */
    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1627830sLy LJIJJ(java.lang.Object r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 986
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.redpacket.RedPacketIconModel.LJIJJ(java.lang.Object, java.lang.Object):X.0sLy");
    }

    public final void LJJIIZ(C17SF c17sf, List<? extends ILuckyBoxReceiveResult.LuckyBoxResult> list, RedPacketDialogShowFrom redPacketDialogShowFrom) {
        Object next;
        if (c17sf == null) {
            Iterator it = ((Iterable) this.g.a.h.d).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (!C21075417Sr.LIZ(((RedPacket) next).getState())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            RedPacket redPacket = (RedPacket) next;
            if (redPacket != null) {
                this.k.LIZLLL(getContext(), redPacket, LJIILLIIL(), getRoom(), list, redPacketDialogShowFrom, null, AFLambdaS341S0000000_43.get$arr$(33));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void LJJIFFI(Object obj, Object obj2, InterfaceC21071517Re interfaceC21071517Re) {
        Object obj3;
        String str;
        C17SA curState = (C17SA) obj2;
        Intrinsics.checkNotNullParameter(curState, "curState");
        boolean z = curState instanceof C17SD;
        if (z && (interfaceC21071517Re instanceof C17RW)) {
            Disposable disposableSubscribe = RxUtilKt.LIZLLL(C0PBC.LIZJ(this.g.g)).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS516S0200000_43(interfaceC21071517Re, this, 39), 54));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            LJIIJJI(disposableSubscribe);
            if (curState instanceof C17S7) {
                C17S7 c17s7 = (C17S7) curState;
                LJIIJ(c17s7.LIZ.getState().getInfo().LJ.LIZJ(RedPacketUtilsKt.LIZLLL()).a, null, null, null);
                Disposable disposableSubscribe2 = LIZLLL().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS927S0100000_43(this, 212), 54));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
                LJIJI(disposableSubscribe2);
                View view = interfaceC21071517Re.getView();
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ns__res_0x7f0a5c81);
                simpleDraweeView.setActualImageResource(0);
                Intrinsics.checkNotNull(simpleDraweeView);
                ImageLoader.LJIIJJI(simpleDraweeView, RedPacketUtilsKt.LIZJ(c17s7.LIZ.getState().getInfo()));
            } else if (curState instanceof C17S5) {
                if (interfaceC21071517Re instanceof C17OW) {
                    View contentView = ((C17OW) interfaceC21071517Re).getContentView();
                    if (contentView instanceof HSImageView) {
                        if (((Number) this.g.g.c).intValue() == 0) {
                            C17SS.LIZJ(curState, this.h, RedPacketDressType.ShortTouchEmptyHideWebp);
                            str = "asset://com.ss.android.ies.live.sdk/ttlive_red_packet_sti_empty_hide.webp";
                        } else {
                            C17SS.LIZJ(curState, this.h, RedPacketDressType.ShortTouchEmptyMoreWebp);
                            str = "asset://com.ss.android.ies.live.sdk/ttlive_red_packet_sti_empty_more.webp";
                        }
                        DraweeView draweeView = (DraweeView) contentView;
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(ProfitUtilsKt.LIZ(null, ((C17S5) curState).LIZIZ, false, 13));
                        draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                        draweeView.getHierarchy();
                    }
                }
            } else if (curState instanceof C17S6) {
                if (!(obj instanceof C17S6) && (interfaceC21071517Re instanceof C17SB)) {
                    ((C17SB) interfaceC21071517Re).LIZJ();
                    Disposable disposableLIZ = Disposables.LIZ(new AActionS602S0100000_43(interfaceC21071517Re, 10));
                    Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
                    LJIIJJI(disposableLIZ);
                }
                String str2 = ((C17S6) curState).LIZ.getState().getInfo().LIZ;
                String str3 = this.v;
                str3.toString();
                if (Intrinsics.areEqual(str2, str3)) {
                    if (this.u) {
                        this.u = false;
                    }
                    showNormalState();
                    this.y = 0;
                }
            }
            String str4 = ((C17SD) curState).LIZ().getState().getInfo().LIZ;
            if (!Intrinsics.areEqual(this.q, str4)) {
                C1634600sWt.LIZIZ(this.f, C1634620sWv.LIZIZ);
                this.q = str4;
            }
        }
        if (!this.p && z && !(obj instanceof C17SD)) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f.getRedPacketContext().LIZIZ;
            C17SY currentPacket = ((C17SD) curState).LIZ().getState().getInfo();
            int iIntValue = ((Number) this.g.g.c).intValue();
            int iLIZ = this.g.LIZ();
            boolean zIsAnchor = this.j.isAnchor();
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            Intrinsics.checkNotNullParameter(currentPacket, "currentPacket");
            long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(currentPacket.LJ.LIZJ(RedPacketUtilsKt.LIZLLL()).a / C21075617St.c, 0L);
            RedPacketDataSource dataSource = currentPacket.LJIIJJI;
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("count", String.valueOf(iIntValue));
            pairArr[1] = TuplesKt.to("time", String.valueOf(jCoerceAtLeast));
            pairArr[2] = TuplesKt.to("money", String.valueOf(iLIZ));
            int[] iArr = C776610URs.LIZ;
            int i = iArr[dataSource.ordinal()];
            String str5 = "send";
            if (i == 1) {
                obj3 = "enter";
            } else if (i == 2) {
                obj3 = "send";
            } else {
                throw new NoWhenBranchMatchedException();
            }
            pairArr[3] = TuplesKt.to("show_time", obj3);
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            C17SR.LIZ(mapMutableMapOf, currentPacket, zIsAnchor);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
            C20936016pX c20936016pX = new C20936016pX();
            LogCommon logCommon = LogCommon.PAGE_SOURCE_LOG;
            c20936016pX.LIZIZ(logCommon);
            LogCommon logCommon2 = LogCommon.ROOM;
            c20936016pX.LIZIZ(logCommon2);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_redpackage_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                int i2 = iArr[dataSource.ordinal()];
                if (i2 == 1) {
                    str5 = "enter";
                } else if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                if (Intrinsics.areEqual(str5, "enter")) {
                    mapMutableMapOf.put("duration", String.valueOf(lValueOf));
                }
                C1148580fsz c1148580fsz2 = new C1148580fsz();
                new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(mapMutableMapOf);
                C20936016pX c20936016pX2 = new C20936016pX();
                c20936016pX2.LIZIZ(logCommon);
                c20936016pX2.LIZIZ(logCommon2);
                ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
                Object objLJFF2 = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF2 != null) {
                    ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_lucky_box_item_enter_room_show", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
                    this.p = true;
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketIconModel(RedPacketScope redPacketScope, RedPacketViewModel viewModel, C17QR redPacketDressService, InterfaceC1628150sMU stiService, InterfaceC1642330sjM roomDataService, RedPacketHybridService redPackerHybridService, RedPacketRepository redPacketRepository) {
        super(C17SE.LIZ, RevStiElementType.RegularLuckyBox.getTypeId());
        Intrinsics.checkNotNullParameter(redPacketScope, "redPacketScope");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(redPacketDressService, "redPacketDressService");
        Intrinsics.checkNotNullParameter(stiService, "stiService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(redPackerHybridService, "redPackerHybridService");
        Intrinsics.checkNotNullParameter(redPacketRepository, "redPacketRepository");
        this.f = redPacketScope;
        this.g = viewModel;
        this.h = redPacketDressService;
        this.i = stiService;
        this.j = roomDataService;
        this.k = redPackerHybridService;
        this.l = redPacketRepository;
        this.f6053m = new CompositeDisposable();
        this.n = new CompositeDisposable();
        this.q = "";
        this.f6054t = new PropertyOwner<>(0);
        this.v = "";
        this.w = "";
        this.x = "";
        this.z = new PropertyOwner<>(Boolean.FALSE);
    }
}
