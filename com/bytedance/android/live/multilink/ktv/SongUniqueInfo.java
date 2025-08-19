package com.bytedance.android.live.multilink.ktv;

import X.C0A0Q;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2578009wl;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class SongUniqueInfo implements InterfaceC2508409lX {
    public static final C0A0Q Companion = new C0A0Q();
    public static final InterfaceC21248117ym<SongUniqueInfo> META;
    public static final InterfaceC21252217zR meta_is_public;
    public static final InterfaceC21252217zR meta_k_song_uid;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_song_id;
    public static final InterfaceC21252217zR meta_song_type;
    public static final InterfaceC21252217zR meta_user_id;

    @SerializedName("is_public")
    public boolean _isPublic;

    @SerializedName("k_song_uid")
    public long _kSongUid;

    @SerializedName("user_id")
    public long _mainUserId;

    @SerializedName("open_id")
    public String _openId;

    @SerializedName("song_id")
    public long _songId;

    @SerializedName("song_type")
    public long _songType;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Deprecated(message = "不要直接读取这个字段，SaaS有问题", replaceWith = @ReplaceWith(expression = "userId", imports = {}))
    public static /* synthetic */ void getMainUserId$annotations() {
    }

    @Deprecated(message = "不要直接读取这个字段，SaaS有问题", replaceWith = @ReplaceWith(expression = "userId", imports = {}))
    public static /* synthetic */ void getOpenId$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final long getKSongUid() {
        return this._kSongUid;
    }

    public final long getMainUserId() {
        return this._mainUserId;
    }

    public final String getOpenId() {
        return this._openId;
    }

    public final long getSongId() {
        return this._songId;
    }

    public final long getSongType() {
        return this._songType;
    }

    public final boolean get_isPublic() {
        return this._isPublic;
    }

    public final long get_kSongUid() {
        return this._kSongUid;
    }

    public final long get_mainUserId() {
        return this._mainUserId;
    }

    public final String get_openId() {
        return this._openId;
    }

    public final long get_songId() {
        return this._songId;
    }

    public final long get_songType() {
        return this._songType;
    }

    public final boolean isPublic() {
        return this._isPublic;
    }

    public final void setKSongUid(long j) {
        this._kSongUid = j;
    }

    public final void setMainUserId(long j) {
        this._mainUserId = j;
    }

    public final void setOpenId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._openId = str;
    }

    public final void setPublic(boolean z) {
        this._isPublic = z;
    }

    public final void setSongId(long j) {
        this._songId = j;
    }

    public final void setSongType(long j) {
        this._songType = j;
    }

    public final void set_isPublic(boolean z) {
        this._isPublic = z;
    }

    public final void set_kSongUid(long j) {
        this._kSongUid = j;
    }

    public final void set_mainUserId(long j) {
        this._mainUserId = j;
    }

    public final void set_openId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._openId = value;
    }

    public final void set_songId(long j) {
        this._songId = j;
    }

    public final void set_songType(long j) {
        this._songType = j;
    }

    public SongUniqueInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._openId = "";
    }

    public final String getUserId() {
        return C2578009wl.LIZLLL(Long.valueOf(getMainUserId()), getOpenId());
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("song_id", 1, c0a2z, null);
        meta_song_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("song_type", 3, c0a2z, null);
        meta_song_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("is_public", 4, C260360A2d.LIZJ, null);
        meta_is_public = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("k_song_uid", 5, c0a2z, null);
        meta_k_song_uid = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("user_id", 2, c0a2z, null);
        meta_user_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("open_id", 5000, C260390A2g.LIZJ, null);
        meta_open_id = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk5, c21247917yk6, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SongUniqueInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAudienceKtvMessage.SongUniqueInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(SongUniqueInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SongUniqueInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._openId = "";
        getDataNode().initWith(reader, META);
    }

    public final void setUserId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        C2578009wl.LIZIZ(value, new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.live.multilink.ktv.SongUniqueInfo$userId$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Long.valueOf(((SongUniqueInfo) this.receiver).getMainUserId());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((SongUniqueInfo) this.receiver).setMainUserId(((Number) obj).longValue());
            }
        }, new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.live.multilink.ktv.SongUniqueInfo$userId$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((SongUniqueInfo) this.receiver).getOpenId();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((SongUniqueInfo) this.receiver).setOpenId((String) obj);
            }
        });
    }
}
