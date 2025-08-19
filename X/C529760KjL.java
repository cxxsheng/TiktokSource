package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.ChatAIPetMemorySyncMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529760KjL {
    public static final long LIZIZ() {
        return C539460Kyz.LIZ() / 1000;
    }

    public static final String LIZJ(ChatAIPetMemorySyncMessage chatAIPetMemorySyncMessage) {
        Intrinsics.checkNotNullParameter(chatAIPetMemorySyncMessage, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append(", SyncGroupID=");
        sb.append(chatAIPetMemorySyncMessage.SyncGroupID);
        sb.append(", SeqNum=");
        Long SeqNum = chatAIPetMemorySyncMessage.SeqNum;
        Intrinsics.checkNotNullExpressionValue(SeqNum, "SeqNum");
        sb.append(SeqNum.longValue());
        sb.append(", Cmd=");
        sb.append(chatAIPetMemorySyncMessage.Cmd);
        sb.append(", ConvType=");
        Integer ConvType = chatAIPetMemorySyncMessage.ConvType;
        Intrinsics.checkNotNullExpressionValue(ConvType, "ConvType");
        sb.append(ConvType.intValue());
        sb.append(", ConvShortID=");
        sb.append(chatAIPetMemorySyncMessage.ConvShortID);
        sb.append(", SourceDevice=");
        sb.append(chatAIPetMemorySyncMessage.SourceDevice);
        if (chatAIPetMemorySyncMessage.Ticket != null) {
            sb.append(", Ticket=");
            sb.append(chatAIPetMemorySyncMessage.Ticket);
        }
        sb.replace(0, 2, "ChatAIPetMemorySyncMessage{");
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final C529880KjX LIZ(C529510Kiw c529510Kiw, String scene) {
        C526470Ke2 c526470Ke2LJ;
        int iLJ;
        int iLIZLLL;
        C529580Kj3 c529580Kj3LIZJ;
        C529610Kj6 c529610Kj6LIZIZ;
        int iLJ2;
        int iLIZLLL2;
        C529580Kj3 c529580Kj3LIZJ2;
        Integer numLIZLLL;
        HashMap<String, C529560Kj1> mapLJII;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C529880KjX c529880KjX = new C529880KjX();
        C529900KjZ c529900KjZLIZJ = null;
        if (c529510Kiw != null) {
            c526470Ke2LJ = c529510Kiw.LJ();
        } else {
            c526470Ke2LJ = null;
        }
        C529860KjV c529860KjV = new C529860KjV();
        if (c526470Ke2LJ == null || (iLJ = c526470Ke2LJ.LJ()) == null) {
            iLJ = -1;
        }
        c529860KjV.LJIIIIZZ(iLJ);
        if (c526470Ke2LJ == null || (iLIZLLL = c526470Ke2LJ.LIZLLL()) == null) {
            iLIZLLL = 1;
        }
        c529860KjV.LJII(iLIZLLL);
        c529860KjV.LJFF(1);
        if (c526470Ke2LJ != null) {
            c529580Kj3LIZJ = c526470Ke2LJ.LIZJ();
        } else {
            c529580Kj3LIZJ = null;
        }
        c529860KjV.LJI(c529580Kj3LIZJ);
        c529880KjX.LJI(c529860KjV);
        if (c529510Kiw != null) {
            c529610Kj6LIZIZ = c529510Kiw.LIZIZ();
        } else {
            c529610Kj6LIZIZ = null;
        }
        C529870KjW c529870KjW = new C529870KjW();
        if (c529610Kj6LIZIZ == null || (iLJ2 = c529610Kj6LIZIZ.LJ()) == null) {
            iLJ2 = -1;
        }
        c529870KjW.LJIIIIZZ(iLJ2);
        if (c529610Kj6LIZIZ == null || (iLIZLLL2 = c529610Kj6LIZIZ.LIZLLL()) == null) {
            iLIZLLL2 = 1;
        }
        c529870KjW.LJII(iLIZLLL2);
        c529870KjW.LJFF(1);
        if (c529610Kj6LIZIZ != null) {
            c529580Kj3LIZJ2 = c529610Kj6LIZIZ.LIZJ();
        } else {
            c529580Kj3LIZJ2 = null;
        }
        c529870KjW.LJI(c529580Kj3LIZJ2);
        c529880KjX.LJ(c529870KjW);
        if (c529510Kiw != null) {
            c529900KjZLIZJ = c529510Kiw.LIZJ();
        }
        C529800KjP c529800KjP = new C529800KjP();
        if (c529900KjZLIZJ == null || (numLIZLLL = c529900KjZLIZJ.LIZLLL()) == null) {
            numLIZLLL = 1;
        }
        c529800KjP.LJI(numLIZLLL);
        c529800KjP.LJ(1);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c529900KjZLIZJ != null && (mapLJII = c529900KjZLIZJ.LJII()) != null) {
            for (Map.Entry<String, C529560Kj1> entry : mapLJII.entrySet()) {
                String key = entry.getKey();
                C529600Kj5 c529600Kj5 = new C529600Kj5();
                c529600Kj5.LIZJ(entry.getValue().LIZIZ());
                linkedHashMap.put(key, c529600Kj5);
            }
        }
        if (!linkedHashMap.isEmpty()) {
            c529800KjP.LJFF(linkedHashMap);
        }
        c529880KjX.LJFF(c529800KjP);
        return c529880KjX;
    }
}
