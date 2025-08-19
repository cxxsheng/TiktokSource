package com.bytedance.android.live.ktv.common.model.bean;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2521409nd;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.model.UserHighScoreSongTag;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class KtvSongWaitingUser implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("user")
    public IBaseUser b;

    @SerializedName("ordered_song_names")
    public List<String> c;

    @SerializedName("apply_time_text")
    public String d;

    @SerializedName("high_score_song_tag")
    public UserHighScoreSongTag e;

    @SerializedName("multi_chorus_song_info")
    public UserMultiChorusSongInfo f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvSongWaitingUser(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }

    public final String getApplyTime() {
        return this.d;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final UserHighScoreSongTag getHighScoreSongTag() {
        return this.e;
    }

    public final IBaseUser getUser() {
        return this.b;
    }

    public KtvSongWaitingUser() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    public final String getFirstMusicSongId() {
        List<C2521409nd> list;
        C2521409nd c2521409nd;
        String string;
        UserMultiChorusSongInfo userMultiChorusSongInfo = this.f;
        if (userMultiChorusSongInfo == null || (list = userMultiChorusSongInfo.b) == null || (c2521409nd = (C2521409nd) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (string = Long.valueOf(c2521409nd.b).toString()) == null) {
            return "";
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0037 A[PHI: r0
      0x0037: PHI (r0v6 java.lang.String) = (r0v5 java.lang.String), (r0v11 java.lang.String) binds: [B:23:0x0032, B:18:0x0025] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getFirstMusicTile() {
        /*
            r2 = this;
            com.bytedance.android.live.ktv.common.model.bean.UserMultiChorusSongInfo r0 = r2.f
            if (r0 == 0) goto L35
            java.util.List<X.09nd> r0 = r0.b
            if (r0 == 0) goto L35
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L35
            r0 = 0
        Lf:
            java.lang.String r1 = ""
            if (r0 != 0) goto L28
            com.bytedance.android.live.ktv.common.model.bean.UserMultiChorusSongInfo r0 = r2.f
            if (r0 == 0) goto L27
            java.util.List<X.09nd> r0 = r0.b
            if (r0 == 0) goto L27
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.09nd r0 = (X.C2521409nd) r0
            if (r0 == 0) goto L27
            java.lang.String r0 = r0.c
            if (r0 != 0) goto L37
        L27:
            return r1
        L28:
            java.util.List<java.lang.String> r0 = r2.c
            if (r0 == 0) goto L27
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L37
            return r1
        L35:
            r0 = 1
            goto Lf
        L37:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ktv.common.model.bean.KtvSongWaitingUser.getFirstMusicTile():java.lang.String");
    }

    public final long getMusicCount() {
        boolean z;
        List<C2521409nd> list;
        UserMultiChorusSongInfo userMultiChorusSongInfo = this.f;
        if (userMultiChorusSongInfo != null && (list = userMultiChorusSongInfo.b) != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            UserMultiChorusSongInfo userMultiChorusSongInfo2 = this.f;
            if (userMultiChorusSongInfo2 == null) {
                return 0L;
            }
            return userMultiChorusSongInfo2.c;
        }
        if (this.c == null) {
            return 0L;
        }
        return r0.size();
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        IBaseUser user = getUser();
        int iHashCode5 = 0;
        if (user != null) {
            iHashCode = user.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        List<String> list = this.c;
        if (list != null) {
            iHashCode2 = list.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String applyTime = getApplyTime();
        if (applyTime != null) {
            iHashCode3 = applyTime.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        UserHighScoreSongTag highScoreSongTag = getHighScoreSongTag();
        if (highScoreSongTag != null) {
            iHashCode4 = highScoreSongTag.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        UserMultiChorusSongInfo userMultiChorusSongInfo = this.f;
        if (userMultiChorusSongInfo != null) {
            iHashCode5 = userMultiChorusSongInfo.hashCode();
        }
        return i4 + iHashCode5;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(541));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("ordered_song_names", 2, new C1607280rop(c260390A2g), null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("apply_time_text", 3, c260390A2g, null), new C21247917yk("multi_chorus_song_info", 5, new C21247617yh("webcast.data.UserMultiChorusSongInfo"), AFLambdaS301S0000000_5.get$arr$(540)), new C21247917yk("high_score_song_tag", 4, new C21247617yh("webcast.data.UserHighScoreSongTag"), AFLambdaS301S0000000_5.get$arr$(539)), c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvSongWaitingUser.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SongWaitingUser");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(KtvSongWaitingUser.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final boolean equals(Object obj) {
        String idString;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(KtvSongWaitingUser.class, obj.getClass())) {
            return false;
        }
        KtvSongWaitingUser ktvSongWaitingUser = (KtvSongWaitingUser) obj;
        IBaseUser user = getUser();
        String idString2 = null;
        if (user != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        IBaseUser user2 = ktvSongWaitingUser.getUser();
        if (user2 != null) {
            idString2 = user2.getIdString();
        }
        if (!Intrinsics.areEqual(idString, idString2) || !Intrinsics.areEqual(this.c, ktvSongWaitingUser.c) || !Intrinsics.areEqual(getApplyTime(), ktvSongWaitingUser.getApplyTime()) || !Intrinsics.areEqual(getHighScoreSongTag(), ktvSongWaitingUser.getHighScoreSongTag()) || !Intrinsics.areEqual(this.f, ktvSongWaitingUser.f)) {
            return false;
        }
        return true;
    }
}
