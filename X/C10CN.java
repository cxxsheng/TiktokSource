package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.10CN, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10CN implements C08VH {
    public static final C10CN LIZ = new C10CN();
    public static final CopyOnWriteArrayList<String> LIZIZ = new CopyOnWriteArrayList<>();
    public static final C10CJ LIZJ;
    public static final C10CJ LIZLLL;
    public static String LJ;

    static {
        C10CJ c10cj = C10CJ.LIZIZ;
        C10CJ c10cj2 = C10CJ.LIZIZ;
        LIZJ = c10cj2;
        LIZLLL = c10cj2;
        LJ = "猜你喜欢";
    }

    @Override // X.C08VH
    public final void LIZIZ(Aweme aweme) {
        String str;
        AlbumInfoStruct albumInfoStruct;
        if (aweme != null) {
            C10CJ c10cj = LIZJ;
            C10CJ c10cj2 = LIZLLL;
            String str2 = LJ;
            int value = PadChannelCardDataType.HIGH_LIGHT.getValue();
            String groupIdForMob = aweme.getGroupIdForMob();
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                str = albumInfoStruct.title;
            } else {
                str = null;
            }
            C10CF.LIZ(c10cj, c10cj2, str2, new C19244810Ap(new C10CI(groupIdForMob, 0, str, null, null, null), 0, value, null, null, null, 0, null));
        }
    }

    @Override // X.C08VH
    public final void LIZ(Aweme aweme) {
        String str;
        AlbumInfoStruct albumInfoStruct;
        if (aweme != null) {
            String groupIdForMob = aweme.getGroupIdForMob();
            if (groupIdForMob == null) {
                groupIdForMob = "";
            }
            CopyOnWriteArrayList<String> copyOnWriteArrayList = LIZIZ;
            if (!copyOnWriteArrayList.contains(groupIdForMob)) {
                copyOnWriteArrayList.add(groupIdForMob);
                C10CJ c10cj = LIZJ;
                C10CJ c10cj2 = LIZLLL;
                String str2 = LJ;
                int value = PadChannelCardDataType.HIGH_LIGHT.getValue();
                LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
                if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                    str = albumInfoStruct.title;
                } else {
                    str = null;
                }
                C10CF.LIZLLL(c10cj, c10cj2, str2, new C19244810Ap(new C10CI(groupIdForMob, 0, str, null, null, null), 0, value, null, null, null, 0, null));
            }
        }
    }
}
