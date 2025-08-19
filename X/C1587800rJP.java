package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rJP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587800rJP {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final InterfaceC1588880rL9 LIZJ;
    public final List<InterfaceC1586610rHU> LIZLLL;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(356));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(357));

    public final C1587540rIz LIZIZ(AbstractC1587520rIx<?> message) {
        C1588480rKV c1588480rKVLLJJI;
        C1587540rIz c1587540rIzLJIIJJI;
        boolean z;
        InterfaceC1588880rL9 interfaceC1588880rL9 = this.LIZJ;
        if (interfaceC1588880rL9 == null) {
            c1587540rIzLJIIJJI = message.LJIIJJI();
        } else {
            int i = C1588470rKU.LIZ;
            Intrinsics.checkNotNullParameter(message, "message");
            if (C1588470rKU.LJ()) {
                c1588480rKVLLJJI = interfaceC1588880rL9.LLJJ();
            } else {
                c1588480rKVLLJJI = interfaceC1588880rL9.LLJJI();
            }
            c1588480rKVLLJJI.getClass();
            c1587540rIzLJIIJJI = message.LJIIJJI();
            Intrinsics.checkNotNull(c1587540rIzLJIIJJI);
        }
        boolean z2 = message.LJ;
        IMiddlewareBaseInteractService iMiddlewareBaseInteractService = (IMiddlewareBaseInteractService) ServiceManager.getService(IMiddlewareBaseInteractService.class);
        if (iMiddlewareBaseInteractService != null && iMiddlewareBaseInteractService.isAudienceLinkEngineOn()) {
            z = true;
        } else {
            z = false;
        }
        if (z2 || z) {
            c1587540rIzLJIIJJI.LJIIJ = true;
        }
        Intrinsics.checkNotNull(c1587540rIzLJIIJJI);
        return c1587540rIzLJIIJJI;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<X.C1586890rHw, X.C1586990rI6> LIZ(X.AbstractC1587520rIx<?> r14) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1587800rJP.LIZ(X.0rIx):kotlin.Pair");
    }

    public C1587800rJP(InterfaceC1588880rL9 interfaceC1588880rL9, boolean z, final boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = interfaceC1588880rL9;
        this.LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1586610rHU[]{new InterfaceC1586610rHU() { // from class: X.0rHR
            @Override // X.InterfaceC1586610rHU
            public final void LIZ(AbstractC1587520rIx absTextMessage, C1586890rHw text) {
                ITextPieceImage imageValue;
                IImageModel imageModel;
                IRoom value;
                float fLJI;
                InterfaceC1591810rPs roomDataContext;
                InterfaceC1162204Zt<IRoom> room;
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(absTextMessage, "absTextMessage");
                for (RenderPiece renderPiece : text.LIZ) {
                    if (renderPiece.getType() == PieceType.IMAGE.getPieceType() && (imageValue = renderPiece.getImageValue()) != null && (imageModel = imageValue.getImageModel()) != null && imageModel.getImageType() == 65) {
                        Lazy lazy = PublicScreenABHelper.LIZ;
                        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null) {
                            value = room.getValue();
                        } else {
                            value = null;
                        }
                        if (!PublicScreenABHelper.LIZIZ(value)) {
                            renderPiece.setSchemaKey(null);
                            renderPiece.setConvertedSchema(null);
                        }
                        if (PublicScreenABHelper.LIZJ()) {
                            fLJI = PublicScreenABHelper.LJI();
                        } else {
                            fLJI = C1587840rJT.LIZ;
                        }
                        int iLJIIIZ = (int) (UtilityKotlinExtentionsKt.LJIIIZ(14.0f) * fLJI);
                        ITextPieceImage imageValue2 = renderPiece.getImageValue();
                        if (imageValue2 != null) {
                            imageValue2.setHeight(iLJIIIZ);
                        }
                    }
                }
            }
        }, new InterfaceC1586610rHU(z2) { // from class: X.0rHS
            public final boolean LIZ;

            {
                this.LIZ = z2;
            }

            @Override // X.InterfaceC1586610rHU
            public final void LIZ(AbstractC1587520rIx absTextMessage, C1586890rHw text) {
                ITextPieceImage imageValue;
                IImageModel imageModel;
                String str;
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(absTextMessage, "absTextMessage");
                if (absTextMessage.LJIJJLI) {
                    return;
                }
                for (RenderPiece renderPiece : text.LIZ) {
                    if (renderPiece.getType() == PieceType.IMAGE.getPieceType() && (imageValue = renderPiece.getImageValue()) != null && (imageModel = imageValue.getImageModel()) != null && imageModel.getImageType() == 70) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (this.LIZ) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        linkedHashMap.put("is_anchor", str);
                        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_activity_emoji_show", linkedHashMap, IRoom.class, C274780Aj3.class);
                        return;
                    }
                }
            }
        }});
    }
}
