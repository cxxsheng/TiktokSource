package X;

import android.content.Context;
import com.bytedance.dux.tools.ContextExtKt;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.ActiveStatusInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendSubIcon;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.vh.components.mob.SkylightBuryComponent;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yB3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1851700yB3 extends SkylightBuryComponent {
    public int LJLILLLLZI(RecommendFriendsInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.vh.components.mob.SkylightBuryComponent, X.AbstractC1852350yC6
    public final /* bridge */ /* synthetic */ InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
        return LJJZ(c0bii);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.vh.components.mob.SkylightBuryComponent, X.AbstractC1852350yC6
    public boolean LJJLL(C0BII c0bii) {
        C1852870yCw c1852870yCw;
        Object obj = null;
        if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
            obj = c1852870yCw.LIZJ;
        }
        if ((obj instanceof ActiveStatusInfo) && obj != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.vh.components.mob.SkylightBuryComponent
    /* renamed from: LJLIL */
    public final C1852040yBb LJJZ(C0BII c0bii) {
        Object obj;
        C1852870yCw c1852870yCw;
        Object obj2 = null;
        if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
            obj = c1852870yCw.LIZJ;
        } else {
            obj = null;
        }
        if (obj instanceof RecommendFriendsInfo) {
            obj2 = obj;
        }
        return new C1852040yBb(obj2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.vh.components.mob.SkylightBuryComponent, X.InterfaceC1851820yBF
    public String LJJ(RecommendFriendsInfo info, Boolean bool) {
        boolean zBooleanValue;
        String strLJIIIZ;
        Pair<Boolean, String> pairLJJIJLIJ;
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC1851850yBI interfaceC1851850yBI = (InterfaceC1851850yBI) LJJJZ(InterfaceC1851850yBI.class);
        if (interfaceC1851850yBI != null && (pairLJJIJLIJ = interfaceC1851850yBI.LJJIJLIJ(info)) != null) {
            zBooleanValue = pairLJJIJLIJ.getFirst().booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        if (info.LJIILJJIL() != null) {
            RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL = info.LJIILJJIL();
            if (recommendFriendSubIconLJIILJJIL != null && (strLJIIIZ = recommendFriendSubIconLJIILJJIL.LJIIIZ()) != null) {
                return strLJIIIZ;
            }
        } else if (zBooleanValue) {
            return "online";
        }
        return "recommend";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.vh.components.mob.SkylightBuryComponent, X.InterfaceC1851820yBF
    public final void LJJIJIIJI(RecommendFriendsInfo info, String text, String str, int i, boolean z) {
        boolean z2;
        boolean z3;
        String str2;
        RemoteImageView remoteImageViewLJI;
        String str3;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        int i2 = 0;
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        String strLJJ = LJJ(info, Boolean.valueOf(z2));
        if (info.LJJIFFI()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            str2 = "private";
        } else if (!info.LJIJJLI()) {
            str2 = "";
        } else {
            str2 = "group";
        }
        InterfaceC1852020yBZ interfaceC1852020yBZ = (InterfaceC1852020yBZ) LJJJZ(InterfaceC1852020yBZ.class);
        if (interfaceC1852020yBZ != null) {
            remoteImageViewLJI = interfaceC1852020yBZ.LJI();
        } else {
            remoteImageViewLJI = null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIL(i, "online_dot");
        c1849320y7D.LJJIFFI("chat_type", str2);
        c1849320y7D.LJJIFFI("to_conversation_id", info.LJII());
        String str4 = info.v;
        if (str4 == null) {
            str4 = "";
        }
        c1849320y7D.LJJIFFI("request_id", str4);
        if (remoteImageViewLJI != null && remoteImageViewLJI.getVisibility() == 0) {
            i2 = 1;
        }
        c1849320y7D.LJIL(i2, "has_avatar");
        c1849320y7D.LJIL(LJLILLLLZI(info), "has_emotion");
        if (!z) {
            text = "";
        }
        c1849320y7D.LJJIFFI("online_status", text);
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        c1849320y7D.LJJIFFI("to_user_id", str3);
        c1849320y7D.LJIL(LJJLIIIJ() + 1, "index");
        c1849320y7D.LJJIFFI("type", "friend");
        c1849320y7D.LJJIFFI("awe_type", strLJJ);
        c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ(info));
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = LJJLIIIIJ().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        C1852280yBz c1852280yBz = C1852280yBz.LIZIZ;
        if (str == null) {
            str = "";
        }
        String circleType = c1852280yBz.getCircleType(str);
        if (circleType != null) {
            c1849320y7D.LJJIFFI("circle_type", circleType);
        }
        c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        C1866710yZG.LJFF("online_board_cell_show", c1849320y7D.builder());
    }
}
