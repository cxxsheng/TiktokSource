package com.bytedance.android.live.revlink.impl.multianchor.scope;

import X.AnonymousClass1743;
import X.C07VH;
import X.C0AHR;
import X.C20877416g5;
import X.C20877616g7;
import X.C20880316gY;
import X.C20901916k2;
import X.C20939916qA;
import X.C20961716tg;
import X.C20986916xk;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1487320ohL;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import X.InterfaceC20901816k1;
import X.InterfaceC20920216mz;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import com.bytedance.android.livesdk.link.model.IAnchorLinkmicBackstageInviteMessage;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class MultiLinkAnchorBackstageService implements C07VH {
    public final InterfaceC1487320ohL a;
    public final InterfaceC1641590siA b;
    public final InterfaceC20901816k1 c;
    public final CompositeDisposable d;

    @Override // X.C07VH
    public final void onStop() {
        this.d.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        C21223317um.LIZLLL("MultiLinkAnchorBackstageService", "register message");
        InterfaceC1641590siA interfaceC1641590siA = this.b;
        C2482709hO c2482709hO = C2482709hO.LJFF;
        Lazy lazy = C2482809hP.LIZ;
        Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
        DisposableKt.bind(interfaceC1641590siA.i91((C0AHR) C2482809hP.LJJJJ.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 467)), this.d);
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.multianchor.scope.MultiLinkAnchorBackstageService$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, MultiLinkAnchorBackstageService.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) throws NumberFormatException {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) throws NumberFormatException {
            IClientAttachedInfo iClientAttachedInfoLIZIZ;
            C20961716tg c20961716tgLi1;
            String strLIZ;
            MultiLinkAnchorBackstageService multiLinkAnchorBackstageService = (MultiLinkAnchorBackstageService) this.receiver;
            multiLinkAnchorBackstageService.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive message ");
            sb.append(interfaceC1638720sdX);
            C21223317um.LIZLLL("MultiLinkAnchorBackstageService", StringBuilderCache.release(sb));
            if (interfaceC1638720sdX instanceof IAnchorLinkmicBackstageInviteMessage) {
                IAnchorLinkmicBackstageInviteMessage iAnchorLinkmicBackstageInviteMessage = (IAnchorLinkmicBackstageInviteMessage) interfaceC1638720sdX;
                if (iAnchorLinkmicBackstageInviteMessage.getScene() != 17) {
                    C20877416g5 c20877416g5 = new AnonymousClass1743() { // from class: X.16g5
                    };
                    C20939916qA c20939916qALJII = C20901916k2.LJII();
                    if (c20939916qALJII != null) {
                        iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qALJII, c20877416g5, "connection", null, null, null, null, 124);
                    } else {
                        iClientAttachedInfoLIZIZ = null;
                    }
                    InterfaceC20920216mz interfaceC20920216mzLJZ = multiLinkAnchorBackstageService.c.LJZ();
                    if (interfaceC20920216mzLJZ != null && (c20961716tgLi1 = interfaceC20920216mzLJZ.li1()) != null) {
                        int scene = iAnchorLinkmicBackstageInviteMessage.getScene();
                        long jLIZ = C20880316gY.LIZ(multiLinkAnchorBackstageService.a.getRoomContext().sF0());
                        long j = Long.parseLong(iAnchorLinkmicBackstageInviteMessage.getToRoomId());
                        int inviteType = iAnchorLinkmicBackstageInviteMessage.getInviteType();
                        int matchType = iAnchorLinkmicBackstageInviteMessage.getMatchType();
                        String toRevUid = iAnchorLinkmicBackstageInviteMessage.getToRevUid();
                        int bizType = iAnchorLinkmicBackstageInviteMessage.getBizType();
                        int inviteSource = iAnchorLinkmicBackstageInviteMessage.getInviteSource();
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) iAnchorLinkmicBackstageInviteMessage.getToRevInviteeFollowedUserIds(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                        if (iClientAttachedInfoLIZIZ != null) {
                            strLIZ = C20877616g7.LIZ(iClientAttachedInfoLIZIZ);
                        } else {
                            strLIZ = "";
                        }
                        c20961716tgLi1.LIZLLL(new C20986916xk(scene, jLIZ, j, inviteType, matchType, toRevUid, "", null, bizType, null, 0, null, 0L, inviteSource, null, 0, listSplit$default, null, null, null, 0, 0, 0L, null, strLIZ, null, null, null, 520019456), new AObjectS134S0000000_43(115), new AObjectS134S0000000_43(116), null);
                    }
                }
            }
        }
    }

    public MultiLinkAnchorBackstageService(InterfaceC1487320ohL roomService, InterfaceC1641590siA messageService, InterfaceC20901816k1 linkService) {
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        this.a = roomService;
        this.b = messageService;
        this.c = linkService;
        this.d = new CompositeDisposable();
    }
}
