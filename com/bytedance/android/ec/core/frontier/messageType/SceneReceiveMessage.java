package com.bytedance.android.ec.core.frontier.messageType;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SceneReceiveMessage {

    @SerializedName("msgID")
    public String LIZ;

    @SerializedName("bizMsgID")
    public String LIZIZ;

    @SerializedName("type")
    public String LIZJ;

    @SerializedName("itemID")
    public String LIZLLL;

    @SerializedName("seqID")
    public String LJ;

    @SerializedName("contentType")
    public String LJFF;

    @SerializedName("contentFormat")
    public String LJI;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SceneReceiveMessage)) {
            return false;
        }
        SceneReceiveMessage sceneReceiveMessage = (SceneReceiveMessage) obj;
        return Intrinsics.areEqual(this.LIZ, sceneReceiveMessage.LIZ) && Intrinsics.areEqual(this.LIZIZ, sceneReceiveMessage.LIZIZ) && Intrinsics.areEqual(this.LIZJ, sceneReceiveMessage.LIZJ) && Intrinsics.areEqual(this.LIZLLL, sceneReceiveMessage.LIZLLL) && Intrinsics.areEqual(this.LJ, sceneReceiveMessage.LJ) && Intrinsics.areEqual(this.LJFF, sceneReceiveMessage.LJFF) && Intrinsics.areEqual(this.LJI, sceneReceiveMessage.LJI) && Intrinsics.areEqual(this.LJII, sceneReceiveMessage.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneReceiveMessage(msgID=");
        sb.append(this.LIZ);
        sb.append(", bizMsgID=");
        sb.append(this.LIZIZ);
        sb.append(", sceneType=");
        sb.append(this.LIZJ);
        sb.append(", itemID=");
        sb.append(this.LIZLLL);
        sb.append(", seqID=");
        sb.append(this.LJ);
        sb.append(", contentType=");
        sb.append(this.LJFF);
        sb.append(", contentFormat=");
        sb.append(this.LJI);
        sb.append(", content=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String getContent() {
        return this.LJII;
    }

    public final String getContentFormat() {
        return this.LJI;
    }

    public SceneReceiveMessage() {
        this(null, null, null, null, null, null, null, null);
    }

    public SceneReceiveMessage(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
    }
}
