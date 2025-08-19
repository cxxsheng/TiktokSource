package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.model.interact.IScore;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionStatus;
import com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionScoreChangeContent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BuI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307230BuI extends C0CHR {
    public boolean b;
    public boolean c;
    public ILinkmicThemedCompetitionScoreChangeContent d;
    public Map<String, IScore> e;

    @Override // X.C0CHV
    public final void LIZIZ() {
        this.b = true;
    }

    @Override // X.C0CHV
    public final void detach() {
        this.b = false;
    }

    public C307230BuI() {
        ThemedCompetitionStatus.UNKNOWN.getValue();
        this.e = new LinkedHashMap();
    }

    @Override // X.C0CHR, X.C0CHV
    public final C315210CHc LIZJ(List<C0CI6> oldMergeDataList) {
        String idString;
        String scoreChangeUserIdStr;
        String idString2;
        C0CI6 c0ci6LIZ;
        String idString3;
        String idString4;
        String idString5;
        String idString6;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        boolean z = false;
        C0CI6 c0ci6 = null;
        for (C0CI6 c0ci62 : oldMergeDataList) {
            IBaseUser user = c0ci62.LIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            ILinkmicThemedCompetitionScoreChangeContent iLinkmicThemedCompetitionScoreChangeContent = this.d;
            if (iLinkmicThemedCompetitionScoreChangeContent != null) {
                scoreChangeUserIdStr = iLinkmicThemedCompetitionScoreChangeContent.getScoreChangeUserIdStr();
            } else {
                scoreChangeUserIdStr = null;
            }
            boolean z2 = true;
            if (Intrinsics.areEqual(idString, scoreChangeUserIdStr)) {
                HashMap map = new HashMap();
                map.putAll(c0ci62.LIZLLL);
                map.put("EXT_KEY_UPDATE_THEME_COMPETITION_CHANGE_CONTENT", this.d);
                Map<String, IScore> map2 = this.e;
                IBaseUser user2 = c0ci62.LIZ.getUser();
                if (user2 != null) {
                    idString5 = user2.getIdString();
                } else {
                    idString5 = null;
                }
                if (map2.containsKey(idString5)) {
                    Map<String, IScore> map3 = this.e;
                    IBaseUser user3 = c0ci62.LIZ.getUser();
                    if (user3 != null) {
                        idString6 = user3.getIdString();
                    } else {
                        idString6 = null;
                    }
                    map.put("EXT_KEY_UPDATE_THEME_COMPETITION_CHANGE_WIN_TYPE", ((LinkedHashMap) map3).get(idString6));
                }
                map.remove("EXT_KEY_UPDATE_THEME_COMPETITION_OPEN_STATUS_CHANGE");
                c0ci6LIZ = C0CI6.LIZ(c0ci62, null, null, null, map, 7);
            } else {
                Map<String, IScore> map4 = this.e;
                IBaseUser user4 = c0ci62.LIZ.getUser();
                if (user4 != null) {
                    idString2 = user4.getIdString();
                } else {
                    idString2 = null;
                }
                if (map4.containsKey(idString2)) {
                    HashMap map5 = new HashMap();
                    map5.putAll(c0ci62.LIZLLL);
                    Map<String, IScore> map6 = this.e;
                    IBaseUser user5 = c0ci62.LIZ.getUser();
                    if (user5 != null) {
                        idString3 = user5.getIdString();
                    } else {
                        idString3 = null;
                    }
                    map5.put("EXT_KEY_UPDATE_THEME_COMPETITION_CHANGE_WIN_TYPE", ((LinkedHashMap) map6).get(idString3));
                    map5.remove("EXT_KEY_UPDATE_THEME_COMPETITION_OPEN_STATUS_CHANGE");
                    c0ci6LIZ = C0CI6.LIZ(c0ci62, null, null, null, map5, 7);
                } else if (this.c) {
                    HashMap map7 = new HashMap();
                    map7.putAll(c0ci62.LIZLLL);
                    map7.put("EXT_KEY_UPDATE_THEME_COMPETITION_OPEN_STATUS_CHANGE", Boolean.valueOf(this.c));
                    map7.put("EXT_KEY_UPDATE_THEME_COMPETITION_CHANGE_CONTENT", null);
                    map7.put("EXT_KEY_UPDATE_THEME_COMPETITION_CHANGE_WIN_TYPE", null);
                    c0ci6LIZ = C0CI6.LIZ(c0ci62, null, null, null, map7, 7);
                } else {
                    z2 = z;
                    c0ci6LIZ = c0ci62;
                }
            }
            IBaseUser user6 = c0ci6LIZ.LIZ.getUser();
            if (user6 != null) {
                idString4 = user6.getIdString();
            } else {
                idString4 = null;
            }
            if (Intrinsics.areEqual(idString4, C307660Buz.LIZJ()) && c0ci6LIZ != c0ci62) {
                c0ci6 = c0ci6LIZ;
            }
            arrayList.add(c0ci6LIZ);
            z = z2;
        }
        this.c = false;
        return new C315210CHc(z, arrayList, c0ci6);
    }
}
