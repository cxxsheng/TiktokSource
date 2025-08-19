package com.bytedance.android.live.profit.redpacket;

import X.C1430400nDX;
import X.C17ST;
import X.C17SY;
import X.C17T3;
import X.C17T4;
import X.C21074517Si;
import X.C21075217Sp;
import X.C21075617St;
import X.C21075717Su;
import X.C21248617yr;
import X.C658270Pl8;
import X.InterfaceC1649470sus;
import Y.AFunctionS475S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S0000100_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes39.dex */
public final class RedPacketUtilsKt {
    public static final C21075617St LIZLLL() {
        return C21075717Su.LIZIZ();
    }

    public static final C21075617St LJ() {
        Intrinsics.checkNotNullParameter(C21075617St.b, "<this>");
        return new C21075617St(((InterfaceC1649470sus) C658270Pl8.LIZ(InterfaceC1649470sus.class)).Ds());
    }

    public static final String LJFF(IImageModel iImageModel) {
        List<String> urls;
        String str;
        if (iImageModel == null || (urls = iImageModel.getUrls()) == null || !(!urls.isEmpty()) || (str = urls.get(0)) == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.17Sp] */
    public static final C21075217Sp LJII(C21074517Si description) {
        final String strLJFF;
        Intrinsics.checkNotNullParameter(description, "description");
        final String str = description.LIZIZ;
        IImageModel iImageModel = description.LIZ;
        if (iImageModel != null) {
            strLJFF = LJFF(iImageModel);
        } else {
            strLJFF = "";
        }
        final long j = description.LIZJ;
        final long j2 = description.LIZLLL;
        return new Object(str, strLJFF, j, j2) { // from class: X.17Sp

            @SerializedName("text")
            public final String LIZ;

            @SerializedName("url")
            public final String LIZIZ;

            @SerializedName("gift_id")
            public final long LIZJ;

            @SerializedName("number")
            public final long LIZLLL;

            {
                this.LIZ = str;
                this.LIZIZ = strLJFF;
                this.LIZJ = j;
                this.LIZLLL = j2;
            }
        };
    }

    public static final C21075617St LIZ(C17SY c17sy) {
        Intrinsics.checkNotNullParameter(c17sy, "<this>");
        return new C21075617St((long) ((Number) RangesKt___RangesKt.coerceIn(Double.valueOf(c17sy.LIZJ.LIZLLL(c17sy.LIZLLL).LIZJ(LJ()).a), Double.valueOf(0L), (Comparable) null)).doubleValue());
    }

    public static final Observable<Long> LIZIZ(C17SY info) {
        Intrinsics.checkNotNullParameter(info, "info");
        C21075617St c21075617StLIZ = LIZ(info);
        long j = c21075617StLIZ.a / C21075617St.c;
        C21075617St rhs = C21075617St.h;
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        long j2 = c21075617StLIZ.a % rhs.a;
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        observableCompat.getClass();
        Observable map = ObservableCompat.LIZ(0L, 1L, timeUnit).delay(j2, TimeUnit.MILLISECONDS).take(1 + j).map(new AFunctionS475S0100000_43((Function1) new ALambdaS10S0000100_1(j, 2), 31));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return RxUtilKt.LJ(map);
    }

    public static final IImageModel LIZJ(C17SY c17sy) {
        String idString;
        Intrinsics.checkNotNullParameter(c17sy, "<this>");
        if (c17sy.LJIIL) {
            String webcastId = c17sy.LJI.getWebcastId();
            if (webcastId != null && webcastId.length() != 0) {
                idString = "";
            } else {
                idString = c17sy.LJI.getIdString();
            }
            String str = (String) ((List) C17ST.LIZLLL.getValue(null, C17ST.LIZ[2])).get(Math.abs(idString.hashCode() % 10));
            IImageModel iImageModel = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
            iImageModel.setUri(str);
            iImageModel.setUrls(CollectionsKt__CollectionsJVMKt.listOf(C1430400nDX.LIZ(str)));
            return iImageModel;
        }
        IImageModel avatarThumb = c17sy.LJI.getAvatarThumb();
        if (avatarThumb == null) {
            avatarThumb = IImageModel.CC.instantiate();
        }
        Intrinsics.checkNotNull(avatarThumb);
        return avatarThumb;
    }

    public static C17T4 LJI(C17SY c17sy, String countDown, ILuckyBoxReceiveResult.LuckyBoxResult luckyBoxResult, RedPacketDialogShowFrom showFrom) {
        String str;
        Intrinsics.checkNotNullParameter(c17sy, "<this>");
        Intrinsics.checkNotNullParameter(countDown, "countDown");
        Intrinsics.checkNotNullParameter(showFrom, "showFrom");
        String str2 = c17sy.LIZ;
        str2.toString();
        int i = c17sy.LJII;
        int i2 = c17sy.LJIJ;
        int i3 = c17sy.LJIIIZ;
        String idString = c17sy.LJI.getIdString();
        if (idString == null) {
            idString = "";
        }
        String nickName = c17sy.LJI.getNickName();
        if (nickName == null) {
            nickName = "";
        }
        String secUid = c17sy.LJI.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        C17T3 c17t3 = new C17T3(idString, nickName, secUid, LJFF(c17sy.LJI.getAvatarThumb()), C1430400nDX.LIZ((String) ((List) C17ST.LIZLLL.getValue(null, C17ST.LIZ[2])).get(Math.abs(c17sy.LJI.getIdString().hashCode()) % 10)), c17sy.LJIIL);
        List<C21074517Si> list = c17sy.LJIIJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(LJII((C21074517Si) it.next()));
        }
        String str3 = c17sy.LJIILIIL;
        long j = c17sy.LJIIIIZZ;
        long j2 = c17sy.LIZLLL.a;
        long j3 = C21075617St.c;
        String strValueOf = String.valueOf(j2 / j3);
        String strValueOf2 = String.valueOf(c17sy.LIZJ.a);
        String strValueOf3 = String.valueOf(c17sy.LJFF.LIZJ(c17sy.LJ).a / j3);
        String strValueOf4 = String.valueOf(c17sy.LJ.LIZJ(LIZLLL()).a / j3);
        String strValueOf5 = String.valueOf(c17sy.LJFF.LIZJ(LIZLLL()).a / j3);
        String strValueOf6 = String.valueOf(c17sy.LJIILJJIL);
        String str4 = "true";
        if (showFrom == RedPacketDialogShowFrom.RECEIVE) {
            str = "true";
        } else {
            str = "false";
        }
        if (showFrom != RedPacketDialogShowFrom.REWARD) {
            str4 = "false";
        }
        return new C17T4(str2, i2, i, i3, c17t3, arrayList, str3, j, countDown, strValueOf, strValueOf2, strValueOf3, strValueOf4, strValueOf5, strValueOf6, luckyBoxResult, str, str4, "", c17sy.LJIILL);
    }
}
