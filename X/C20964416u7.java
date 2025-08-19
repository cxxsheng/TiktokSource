package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ILinkMicInfo;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdk.model.RevSeiRegion;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16u7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20964416u7 {
    public static final boolean LIZIZ(int i) {
        return i == 2 || i == 4;
    }

    public static final boolean LIZJ(int i) {
        return i == 7;
    }

    public static final boolean LIZLLL(int i) {
        return i == 9 || i == 10 || i == 11;
    }

    public static final boolean LJ(int i) {
        return i == 4 || i == 6;
    }

    public static final boolean LJFF(int i) {
        return i == 21 || i == 20;
    }

    public static final boolean LJI(int i) {
        return i == 6;
    }

    public static final String LJIIIIZZ(int i) {
        switch (i) {
            case 1:
            case 3:
                return "single";
            case 2:
            case 5:
            case 8:
            default:
                return "";
            case 4:
                return "link_double";
            case 6:
                return "team_double";
            case 7:
                return "triple";
            case 9:
                return "single_link";
            case 10:
            case 11:
                return "triple_link";
        }
    }

    public static final String LIZ(ILinkMicInfo iLinkMicInfo) {
        Intrinsics.checkNotNullParameter(iLinkMicInfo, "<this>");
        String interactIdStr = iLinkMicInfo.getInteractIdStr();
        if (interactIdStr != null && interactIdStr.length() != 0) {
            String interactIdStr2 = iLinkMicInfo.getInteractIdStr();
            if (interactIdStr2 == null) {
                return "";
            }
            return interactIdStr2;
        }
        return String.valueOf(iLinkMicInfo.getInteractId());
    }

    public static final String LJIIIZ(List<? extends IAnchorLinkUser> list) {
        String idString;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                IBaseUser user = ((IPkLinkUserInfo) it.next()).getUser();
                if (user != null && (idString = user.getIdString()) != null) {
                    arrayList.add(idString);
                }
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
            if (strJoinToString$default != null) {
                return strJoinToString$default;
            }
        }
        return "";
    }

    public static final String LJIIJ(C17CX c17cx) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(c17cx, "<this>");
        StringBuilder sb = new StringBuilder("SeiAppData{ver=");
        sb.append(c17cx.getVersion());
        sb.append(",channelId=");
        sb.append(c17cx.getChannelId());
        sb.append(",timestamp=");
        sb.append(c17cx.getTimestamp());
        sb.append(",grids=");
        List<RevSeiRegion> listLIZLLL = c17cx.LIZLLL();
        if (listLIZLLL != null) {
            numValueOf = Integer.valueOf(listLIZLLL.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",[");
        List<RevSeiRegion> listLIZLLL2 = c17cx.LIZLLL();
        if (listLIZLLL2 != null) {
            for (RevSeiRegion revSeiRegion : listLIZLLL2) {
                Intrinsics.checkNotNullParameter(revSeiRegion, "<this>");
                StringBuilder sb2 = new StringBuilder("Region{type=");
                sb2.append(revSeiRegion.getType());
                sb2.append(",w=");
                String str = String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf(revSeiRegion.getWidth())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb2.append(str);
                sb2.append(",h=");
                String str2 = String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf(revSeiRegion.getHeight())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                sb2.append(str2);
                sb2.append(",x=");
                String str3 = String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf(revSeiRegion.getX())}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                sb2.append(str3);
                sb2.append(",y=");
                String str4 = String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf(revSeiRegion.getY())}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                sb2.append(str4);
                sb2.append(",stat=");
                sb2.append(revSeiRegion.getStatus());
                sb2.append(",uid=");
                sb2.append(revSeiRegion.getUidStr());
                sb2.append(",mute_audio=");
                sb2.append(revSeiRegion.getMuteAudio());
                sb2.append("}");
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb.append(string);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        sb.append("]}");
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public static final <T> void LJII(LiveData<T> liveData, Observer<T> observer) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        liveData.observeForever(observer);
        T value = liveData.getValue();
        if (value != null) {
            observer.onChanged(value);
        }
    }
}
