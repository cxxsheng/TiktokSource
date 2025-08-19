package com.bytedance.android.livesdk.gift.platform.business.toolbar;

import X.AbstractC1934607bB;
import X.AbstractC1934707bC;
import X.C07NY;
import X.C07VH;
import X.C1486800ogV;
import X.C15979067i;
import X.C1617390s58;
import X.C1617410s5A;
import X.C1621630sBy;
import X.C1638160scd;
import X.C1641000shD;
import X.C1641790siU;
import X.C1641980sin;
import X.C1643510slG;
import X.C1643910slu;
import X.C1644030sm6;
import X.C1644060sm9;
import X.C1644670sn8;
import X.C1646420spx;
import X.C1646440spz;
import X.C1647510sri;
import X.C1647600srr;
import X.C1649330sue;
import X.C1933507b0;
import X.C1933707b2;
import X.C1933807b3;
import X.C1934207b7;
import X.C1934307b8;
import X.C21075617St;
import X.C21223317um;
import X.C658270Pl8;
import X.InterfaceC15980067j;
import X.InterfaceC1640520sgR;
import X.InterfaceC1640830sgw;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643890sls;
import X.InterfaceC1644080smB;
import X.InterfaceC1702006el;
import X.InterfaceC1702406ep;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revenue.model.extension.IMainRoom;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelViewPreloadService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListCacheRepo;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftListPreLoadService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.revenue.toolbar.RevRedDot;
import com.bytedance.android.livesdk.revenue.toolbar.RevResKeyEnum;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarButton;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarConstants;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.room.handler.enterroom.EnterKey;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessSession;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ToolbarGiftBehavior extends AbstractC1934707bC implements Observer<KVData>, InterfaceC1702006el, C07VH {
    public boolean A;
    public long B;
    public Disposable C;
    public Disposable D;
    public boolean E;
    public C1617410s5A F;
    public long G;
    public long H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public int f6527J;
    public long K;
    public long L;
    public IImageModel M;
    public final NextLiveData<Pair<Integer, Integer>> N;

    /* renamed from: O, reason: collision with root package name */
    public ILivePreviewBusinessBridge f6528O;
    public final C1617390s58 P;
    public final Context b;
    public final InterfaceC1644080smB c;
    public final InterfaceC1643890sls d;
    public final GiftListPreLoadService e;
    public final GiftPanelViewPreloadService f;
    public final C1647600srr g;
    public final C1647510sri h;
    public boolean i;
    public View j;
    public View k;
    public HSImageView l;

    /* renamed from: m, reason: collision with root package name */
    public AbstractDraweeController f6529m;
    public AnimatedDrawable2 n;
    public View o;
    public View p;
    public DataCenter q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6530t;
    public String u;
    public final int v;
    public final CompositeDisposable w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // X.InterfaceC1702006el
    public final NextLiveData<Pair<Integer, Integer>> LJIIZILJ() {
        return this.N;
    }

    public final boolean LJJIIZ() {
        if (!this.y && !this.z && !this.A) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1934707bC, X.InterfaceC1933107aw
    public final RevRedDot q() {
        if (this.r) {
            return RevRedDot.AnchorMoreGift;
        }
        return null;
    }

    @Override // X.AbstractC1934707bC, X.InterfaceC1933107aw
    public final boolean showRedDot() {
        if (this.r) {
            return this.x;
        }
        return false;
    }

    public final InterfaceC1642330sjM LJIL() {
        InterfaceC15980067j.LJJLIL.getClass();
        return (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
    }

    public final void LJJIIJ() {
        int i;
        View view = this.k;
        if (view != null) {
            C1638160scd.LJ(view);
        }
        View view2 = this.k;
        if (view2 != null) {
            if (C1641980sin.LJIIJ()) {
                i = R.drawable.__res_0x7f0872e5;
            } else {
                i = R.drawable.__res_0x7f0872e6;
            }
            view2.setBackground(C1621630sBy.LJIIJJI(i));
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        this.i = true;
        this.d.P60(RevToolbarConstants.Gift, this);
        ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).ok1().LIZLLL(RevToolbarButton.BroadCastGift, this);
    }

    @Override // X.C07VH
    public final void onStart() {
        this.i = false;
        if (C1644030sm6.LIZJ()) {
            this.d.I80(RevToolbarConstants.Gift, this, new ALambdaS916S0100000_32(this, 399));
        }
        ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).ok1().LIZ(RevToolbarButton.BroadCastGift, this);
    }

    public final void LJIJ() {
        IRoom iRoom;
        int i;
        DataCenter dataCenter = this.q;
        IRoom iRoom2 = null;
        if (dataCenter == null || (iRoom = (IRoom) dataCenter.get("data_enter_room", (String) null)) == null) {
            DataCenter dataCenter2 = this.q;
            if (dataCenter2 != null) {
                iRoom2 = (IRoom) dataCenter2.get("data_room", (String) null);
            }
            iRoom = iRoom2;
        }
        if (!this.r && !LJJIIJZLJL(iRoom)) {
            if (C1641000shD.LIZ() && iRoom != null && iRoom.isD3Room() && !this.s) {
                View view = this.k;
                if (view != null) {
                    view.setBackgroundResource(R.drawable.__res_0x7f085f77);
                    return;
                }
                return;
            }
            View view2 = this.k;
            if (view2 == null) {
                return;
            }
            if (!this.s) {
                if (C07NY.LIZ.getValue().booleanValue()) {
                    i = R.drawable.__res_0x7f08716c;
                } else {
                    i = R.drawable.__res_0x7f08716b;
                }
            } else if (C07NY.LIZ.getValue().booleanValue()) {
                i = R.drawable.__res_0x7f0843a0;
            } else {
                i = R.drawable.__res_0x7f086bec;
            }
            view2.setBackgroundResource(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.api.IImageModel LJIJJ() {
        /*
            r5 = this;
            X.0rmY r1 = X.C1640490sgO.LIZ()
            r4 = 0
            if (r1 == 0) goto L56
            java.lang.Class<X.0sgd> r0 = X.InterfaceC1640640sgd.class
            X.0frc r0 = X.C1486800ogV.LIZLLL(r1, r0)
            X.0sgd r0 = (X.InterfaceC1640640sgd) r0
            if (r0 == 0) goto L56
            com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode r0 = r0.sO0()
            if (r0 == 0) goto L56
            java.util.List r1 = r0.getPannelToolbarList()
        L1b:
            r3 = 5
            if (r1 == 0) goto L24
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L5b
        L24:
            boolean r0 = X.C1641980sin.LJIIJ()
            if (r0 == 0) goto L59
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r5.q
            java.lang.String r1 = ""
            if (r2 == 0) goto L39
            java.lang.String r0 = "live.intent.extra.VS_SEASON_ID"
            java.lang.Object r0 = r2.get(r0, r1)
            if (r0 == 0) goto L39
            r1 = r0
        L39:
            java.util.Map<java.lang.String, java.util.Map<java.lang.Integer, com.bytedance.android.live.api.IImageModel>> r0 = X.C1643910slu.LIZIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r1)
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L54
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object r1 = r1.get(r0)
            com.bytedance.android.live.api.IImageModel r1 = (com.bytedance.android.live.api.IImageModel) r1
        L4f:
            boolean r0 = r1 instanceof com.bytedance.android.live.api.IImageModel
            if (r0 == 0) goto L58
            return r1
        L54:
            r1 = r4
            goto L4f
        L56:
            r1 = r4
            goto L1b
        L58:
            return r4
        L59:
            if (r1 == 0) goto L81
        L5b:
            java.util.Iterator r2 = r1.iterator()
        L5f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L81
            java.lang.Object r1 = r2.next()
            com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData r1 = (com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData) r1
            int r0 = r1.getToolbarType()
            if (r0 != r3) goto L5f
            boolean r0 = X.C1641980sin.LJIIJ()
            if (r0 == 0) goto L7c
            com.bytedance.android.live.api.IImageModel r0 = r1.getVerticalIcon()
            return r0
        L7c:
            com.bytedance.android.live.api.IImageModel r0 = r1.getIcon()
            return r0
        L81:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.toolbar.ToolbarGiftBehavior.LJIJJ():com.bytedance.android.live.api.IImageModel");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII() {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.toolbar.ToolbarGiftBehavior.LJJII():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI() {
        /*
            r12 = this;
            com.bytedance.android.live.api.IImageModel r8 = r12.LJIJJ()
            if (r8 == 0) goto L52
            long r1 = java.lang.System.currentTimeMillis()
            android.content.Context r10 = r12.b
            java.lang.String r6 = "has cache for "
            java.util.List r0 = r8.getUrls()
            boolean r0 = r0.isEmpty()
            java.lang.String r5 = "create(...)"
            if (r0 == 0) goto L53
            X.023V<T> r0 = new io.reactivex.ObservableOnSubscribe() { // from class: X.023V
                static {
                    /*
                        X.023V r0 = new X.023V
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.023V<T>) X.023V.LIZ X.023V
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C023V.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C023V.<init>():void");
                }

                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(io.reactivex.ObservableEmitter<android.graphics.Bitmap> r2) {
                    /*
                        r1 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C023V.subscribe(io.reactivex.ObservableEmitter):void");
                }
            }
            io.reactivex.Observable r3 = io.reactivex.Observable.create(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
        L23:
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r3 = r3.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r5 = r3.observeOn(r0)
            kotlin.jvm.internal.ALambdaS58S0100100_32 r4 = new kotlin.jvm.internal.ALambdaS58S0100100_32
            r0 = 12
            r4.<init>(r12, r1, r0)
            Y.AConsumerS119S0100000_32 r3 = new Y.AConsumerS119S0100000_32
            r0 = 218(0xda, float:3.05E-43)
            r3.<init>(r4, r0)
            kotlin.jvm.internal.ALambdaS916S0100000_32 r2 = new kotlin.jvm.internal.ALambdaS916S0100000_32
            r0 = 395(0x18b, float:5.54E-43)
            r2.<init>(r12, r0)
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 218(0xda, float:3.05E-43)
            r1.<init>(r2, r0)
            r5.subscribe(r3, r1)
        L52:
            return
        L53:
            java.lang.String r9 = r8.getUri()
            if (r9 != 0) goto L5b
            java.lang.String r9 = "-1"
        L5b:
            java.util.LinkedHashMap<java.lang.String, com.facebook.imagepipeline.request.ImageRequest> r0 = X.C1643910slu.LIZ
            java.lang.Object r4 = r0.get(r9)
            com.facebook.imagepipeline.request.ImageRequest r4 = (com.facebook.imagepipeline.request.ImageRequest) r4
            java.util.List r3 = r8.getUrls()
            if (r3 == 0) goto L72
            r0 = 0
            java.lang.Object r11 = r3.get(r0)
            java.lang.String r11 = (java.lang.String) r11
            if (r11 != 0) goto L74
        L72:
            java.lang.String r11 = ""
        L74:
            com.facebook.imagepipeline.core.ImagePipelineFactory r0 = com.facebook.imagepipeline.core.ImagePipelineFactory.getInstance()
            com.facebook.imagepipeline.core.ImagePipeline r3 = r0.getImagePipeline()
            android.net.Uri r0 = android.net.Uri.parse(r11)
            boolean r7 = r3.isInBitmapMemoryCache(r0)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "isUrl ["
            r3.<init>(r0)
            r3.append(r11)
            java.lang.String r0 = "] InBitmapMemoryCache: "
            r3.append(r0)
            r3.append(r7)
            java.lang.String r0 = r3.toString()
            java.lang.String r7 = "VSPortraitToolBarIconLoader"
            com.bytedance.android.live.core.log.ALogger.w(r7, r0)
            if (r4 == 0) goto Le7
            com.facebook.imagepipeline.core.ImagePipelineFactory r0 = com.facebook.imagepipeline.core.ImagePipelineFactory.getInstance()
            com.facebook.imagepipeline.core.ImagePipeline r0 = r0.getImagePipeline()
            com.facebook.datasource.DataSource r4 = r0.fetchImageFromBitmapCache(r4, r10)
            java.lang.Object r0 = r4.getResult()     // Catch: java.lang.Exception -> Ld8
            com.facebook.common.references.CloseableReference r0 = (com.facebook.common.references.CloseableReference) r0     // Catch: java.lang.Exception -> Ld8
            if (r0 == 0) goto Le7
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld8
            r3.<init>(r6)     // Catch: java.lang.Exception -> Ld8
            r3.append(r9)     // Catch: java.lang.Exception -> Ld8
            java.lang.String r0 = "! yeah"
            r3.append(r0)     // Catch: java.lang.Exception -> Ld8
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Exception -> Ld8
            com.bytedance.android.live.core.log.ALogger.w(r7, r0)     // Catch: java.lang.Exception -> Ld8
            Y.AOSubscribeS362S0200000_12 r3 = new Y.AOSubscribeS362S0200000_12     // Catch: java.lang.Exception -> Ld8
            r0 = 2
            r3.<init>(r4, r8, r0)     // Catch: java.lang.Exception -> Ld8
            io.reactivex.Observable r3 = io.reactivex.Observable.create(r3)     // Catch: java.lang.Exception -> Ld8
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)     // Catch: java.lang.Exception -> Ld8
            goto L23
        Ld8:
            r6 = move-exception
            java.lang.String r5 = "c.b.a.l.co.ut.vsp6"
            java.lang.String r4 = "trloca"
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r4, r3, r0)
            com.bytedance.android.live.core.log.ALogger.e(r7, r6)
        Le7:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "no imagePipeline cache for "
            r3.<init>(r0)
            r3.append(r9)
            java.lang.String r0 = ", fall back load"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.bytedance.android.live.core.log.ALogger.e(r7, r0)
            io.reactivex.Observable r3 = com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIIJ(r8)
            java.lang.String r0 = "loadFirstAvailableImageBitmap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.toolbar.ToolbarGiftBehavior.LJIJI():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ() {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.toolbar.ToolbarGiftBehavior.LJJ():void");
    }

    @Override // X.AbstractC1934707bC, X.InterfaceC1933107aw
    public final ILiveEnterRoomCallback LJIILLIIL(ILivePreviewBusinessBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.f6528O = bridge;
        return this.P;
    }

    @Override // X.AbstractC1934707bC, X.InterfaceC1933107aw
    public final void LJIIJJI(C1644060sm9 button) {
        IRoomAuthStatus roomAuthStatus;
        Intrinsics.checkNotNullParameter(button, "button");
        IImageModel iImageModel = button.LIZ;
        if (iImageModel != null) {
            this.M = iImageModel;
            DataCenter dataCenter = this.q;
            IRoom iRoom = null;
            if (dataCenter != null && (iRoom = (IRoom) dataCenter.get("data_room", (String) null)) != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null) {
                roomAuthStatus.setEnableGift(true);
            }
            DataCenter dataCenter2 = this.q;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("data_room", iRoom);
            }
        }
    }

    public final void LJJIFFI(String str) {
        IImageModel iImageModelLJIJJ = LJIJJ();
        if (iImageModelLJIJJ != null) {
            if (str == null) {
                str = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            Map<String, Map<Integer, IImageModel>> map = C1643910slu.LIZIZ;
            Map<Integer, IImageModel> linkedHashMap = (Map) ((LinkedHashMap) map).get(str);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            linkedHashMap.put(5, iImageModelLJIJJ);
            map.put(str, linkedHashMap);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gift dynamic Icon put season cache for ");
            sb.append(str);
            C21223317um.LIZ("VS_TOOLBAR", StringBuilderCache.release(sb));
        }
    }

    public final boolean LJJIIJZLJL(IRoom iRoom) {
        if (iRoom != null) {
            InterfaceC1643890sls interfaceC1643890sls = this.d;
            RevToolbarConstants revToolbarConstants = RevToolbarConstants.Gift;
            boolean zLJIIJ = C1641980sin.LJIIJ();
            RevResKeyEnum revResKeyEnum = RevResKeyEnum.STATIC_ICON;
            if (interfaceC1643890sls.M80(revToolbarConstants, iRoom, zLJIIJ, revResKeyEnum)) {
                return true;
            }
            if (GiftUtilsKt.LJIILLIIL() && !C1641980sin.LJIIJ()) {
                return this.d.M80(revToolbarConstants, iRoom, true, revResKeyEnum);
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1933107aw
    public final void onClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.i) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.L < 300 && C1646440spz.LJIILIIL().LIZLLL()) {
            return;
        }
        this.L = jCurrentTimeMillis;
        LJJ();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Object data;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1570991504 && key.equals("data_is_followed") && (data = kVData.getData()) != null) {
            int iIntValue = ((Number) C1646420spx.LJIILJJIL.getValue(null, C1646420spx.LIZ[13])).intValue();
            if (iIntValue == 2 || iIntValue == 4) {
                if (Intrinsics.areEqual(data, Boolean.TRUE) && !LJJIIZ()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j = (jCurrentTimeMillis - this.I) / this.v;
                    long jLIZ = C1643510slG.LJ().LIZ();
                    long j2 = this.v;
                    long j3 = jLIZ / j2;
                    this.G = j3;
                    if (j3 < C21075617St.k.a / C21075617St.c && j < j3) {
                        this.H = jCurrentTimeMillis + ((j3 - j) * j2);
                        return;
                    }
                    return;
                }
                this.d.YK(RevToolbarConstants.Gift);
            }
        }
    }

    @Override // X.AbstractC1934707bC, X.InterfaceC1933107aw
    public final void LIZIZ(AbstractC1934607bB command) {
        int i;
        GiftContext giftContextLIZIZ;
        InterfaceC1702406ep interfaceC1702406ep;
        IRoomAuthStatus roomAuthStatus;
        IRoom iRoom;
        String str;
        Uri uri;
        Set<String> queryParameterNames;
        IMainRoom iMainRoom;
        Map<String, String> anchorAbMap;
        Intrinsics.checkNotNullParameter(command, "command");
        if (this.i) {
            return;
        }
        IRoom iRoom2 = null;
        boolean z = false;
        if (command instanceof C1933507b0) {
            DataCenter dataCenter = this.q;
            if (dataCenter != null) {
                iRoom = (IRoom) dataCenter.get("data_room", (String) null);
            } else {
                iRoom = null;
            }
            if (C1643510slG.LIZJ() == 1 && !this.E) {
                return;
            }
            if (iRoom != null && (iMainRoom = (IMainRoom) iRoom.castToOrNull(IMainRoom.class)) != null && (anchorAbMap = iMainRoom.getAnchorAbMap()) != null) {
                str = anchorAbMap.get("gift_hide_tip");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "2") && !this.E) {
                return;
            }
            C1933507b0 c1933507b0 = (C1933507b0) command;
            int i2 = c1933507b0.LJI;
            String str2 = "";
            if (i2 == 2) {
                this.f6530t = true;
                String str3 = c1933507b0.LIZJ;
                if (str3 != null) {
                    str2 = str3;
                }
                this.u = str2;
            } else if (c1933507b0.LJII == 10 && i2 == 3) {
                String str4 = c1933507b0.LIZJ;
                List excludeList = CollectionsKt__CollectionsKt.emptyList();
                Intrinsics.checkNotNullParameter(excludeList, "excludeList");
                HashMap map = new HashMap();
                if (str4 != null && str4.length() != 0 && (queryParameterNames = (uri = Uri.parse(str4)).getQueryParameterNames()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : queryParameterNames) {
                        if (!excludeList.contains(obj)) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String key = (String) it.next();
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        String queryParameter = uri.getQueryParameter(key);
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                        map.put(key, queryParameter);
                    }
                }
                C1649330sue.LJJJJLI.setValue(null, C1649330sue.LIZ[48], map);
            }
            View view = this.k;
            if (view != null) {
                this.c.f51(c1933507b0, c1933507b0.LJIIIZ, this.b, view, new ALambdaS863S0100000_32(this, 171));
                return;
            }
            return;
        }
        if (command instanceof C1933707b2) {
            DataCenter dataCenter2 = this.q;
            if (dataCenter2 != null) {
                iRoom2 = (IRoom) dataCenter2.get("data_room", (String) null);
            }
            if (GiftUtilsKt.LJIIZILJ() || (iRoom2 != null && (roomAuthStatus = iRoom2.getRoomAuthStatus()) != null && roomAuthStatus.isEnableGift())) {
                z = true;
            }
            this.E = z;
            return;
        }
        if (command instanceof C1934207b7) {
            if (!LJJIIZ() && (giftContextLIZIZ = C1644670sn8.LIZIZ()) != null && (interfaceC1702406ep = (InterfaceC1702406ep) giftContextLIZIZ.b1.LIZ(giftContextLIZIZ, GiftContext.p2[64])) != null) {
                interfaceC1702406ep.LIZ(AFLambdaS390S0000000_32.get$arr$(150));
                return;
            }
            return;
        }
        if (command instanceof C1933807b3) {
            View view2 = this.o;
            C1933807b3 c1933807b3 = (C1933807b3) command;
            if (c1933807b3.LIZ) {
                i = 0;
            } else {
                i = 8;
            }
            UIUtils.setViewVisibility(view2, i);
            if (c1933807b3.LIZIZ && c1933807b3.LIZ) {
                this.x = true;
                return;
            }
            return;
        }
        if ((command instanceof C1934307b8) && !LJJIIZ()) {
            this.d.de(RevToolbarConstants.Gift);
        }
    }

    @Override // X.InterfaceC1933107aw
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (System.currentTimeMillis() - this.B > PageSessionHandleDelay.DEFAULT) {
            View view2 = this.j;
            if (view2 != null && view2.getVisibility() == 0) {
                C1641790siU.LIZJ(0);
            } else {
                C1641790siU.LIZJ(1);
            }
        }
        ((InterfaceC1640830sgw) C658270Pl8.LIZ(InterfaceC1640830sgw.class)).unregisterPerformanceStrategyTask(550);
        this.s = false;
        HSImageView hSImageView = this.l;
        if (hSImageView != null) {
            hSImageView.setController(null);
        }
        AnimatedDrawable2 animatedDrawable2 = this.n;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
        this.n = null;
        this.w.clear();
        DataCenter dataCenter2 = this.q;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(this);
        }
        this.q = null;
        Disposable disposable = this.C;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.D;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04f1  */
    /* JADX WARN: Type inference failed for: r1v18, types: [X.0s5A] */
    @Override // X.InterfaceC1933107aw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLIL(android.view.View r14, com.bytedance.ies.sdk.widgets.DataCenter r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.toolbar.ToolbarGiftBehavior.LLLLLLIL(android.view.View, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0s58] */
    public ToolbarGiftBehavior(Context context, InterfaceC1644080smB bubbleService, InterfaceC1643890sls toolbarService, GiftListPreLoadService giftListPreLoadService, GiftPanelViewPreloadService giftPanelViewPreloadService, GiftListCacheRepo listGlobalCacheRepo, C1647600srr openDialogService, C1647510sri anchorGiftPanelProviderService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bubbleService, "bubbleService");
        Intrinsics.checkNotNullParameter(toolbarService, "toolbarService");
        Intrinsics.checkNotNullParameter(giftListPreLoadService, "giftListPreLoadService");
        Intrinsics.checkNotNullParameter(giftPanelViewPreloadService, "giftPanelViewPreloadService");
        Intrinsics.checkNotNullParameter(listGlobalCacheRepo, "listGlobalCacheRepo");
        Intrinsics.checkNotNullParameter(openDialogService, "openDialogService");
        Intrinsics.checkNotNullParameter(anchorGiftPanelProviderService, "anchorGiftPanelProviderService");
        this.b = context;
        this.c = bubbleService;
        this.d = toolbarService;
        this.e = giftListPreLoadService;
        this.f = giftPanelViewPreloadService;
        this.g = openDialogService;
        this.h = anchorGiftPanelProviderService;
        this.i = true;
        this.u = "";
        this.v = 1000;
        this.w = new CompositeDisposable();
        this.E = true;
        this.G = -1L;
        this.H = System.currentTimeMillis();
        this.f6527J = -1;
        NextLiveData<Pair<Integer, Integer>> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(new Pair<>(5, -1));
        this.N = nextLiveData;
        this.P = new ILiveEnterRoomCallback() { // from class: X.0s58
            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
            public final ILiveEnterRoomParams getEnterParams(ILivePreviewBusinessSession session) {
                Intrinsics.checkNotNullParameter(session, "session");
                return new ILiveEnterRoomParams() { // from class: X.0s4k
                    public final EnterKey.PreviewToolbar.Gift LIZ = EnterKey.PreviewToolbar.Gift.INSTANCE;
                    public final Bundle LIZIZ = new Bundle();
                    public final String LIZJ = "send_gift_btn";
                    public final Map<String, String> LIZLLL = MapsKt__MapsKt.emptyMap();

                    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                    public final Bundle getFirstRoomLogParams() {
                        return null;
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                    public final Bundle getBusinessBundle() {
                        return this.LIZIZ;
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                    public final String getClickMethod() {
                        return this.LIZJ;
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                    public final Map<String, String> getCommonLogParams() {
                        return this.LIZLLL;
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                    public final EnterKey getEnterKey() {
                        return this.LIZ;
                    }
                };
            }

            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
            public final void onBeforeEnterRoom(ILivePreviewBusinessSession session) {
                Intrinsics.checkNotNullParameter(session, "session");
                HashMap map = new HashMap();
                map.put("module_name", "send_gift_btn");
                ILivePreviewBusinessBridge iLivePreviewBusinessBridge = this.LIZ.f6528O;
                if (iLivePreviewBusinessBridge != null) {
                    iLivePreviewBusinessBridge.sendLogger("livesdk_preview_guide_click", map);
                }
                ILiveEnterRoomCallback.DefaultImpls.onBeforeEnterRoom(this, session);
            }
        };
    }
}
