package com.bytedance.android.btm.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BufferBtm implements Parcelable, Serializable {
    public final String btm;
    public final String btmShowId;
    public final String nodeId;
    public final String pageId;
    public final int step;
    public List<String> targetPagesBtm;
    public final String treeId;
    public int useTimes;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<BufferBtm> CREATOR = new Parcelable.Creator<BufferBtm>() { // from class: com.bytedance.android.btm.api.model.BufferBtm$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BufferBtm[] newArray(int i) {
            return new BufferBtm[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BufferBtm createFromParcel(Parcel parcel) {
            return new BufferBtm(parcel);
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getBtm() {
        return this.btm;
    }

    public final String getBtmShowId() {
        return this.btmShowId;
    }

    public final String getNodeId() {
        return this.nodeId;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final int getStep() {
        return this.step;
    }

    public final List<String> getTargetPagesBtm() {
        return this.targetPagesBtm;
    }

    public final String getTreeId() {
        return this.treeId;
    }

    public final int getUseTimes() {
        return this.useTimes;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("btm", this.btm);
            jSONObject.put("step", this.step);
            jSONObject.put("pageId", this.pageId);
            jSONObject.put("nodeId", this.nodeId);
            jSONObject.put("treeId", this.treeId);
            jSONObject.put("btmShowId", this.btmShowId);
            jSONObject.put("useTimes", this.useTimes);
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = this.targetPagesBtm.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            jSONObject.put("targetPagesBtm", jSONArray);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.api.mo.BufferBtm", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().safeApply {…ray)\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void setTargetPagesBtm(List<String> list) {
        this.targetPagesBtm = list;
    }

    public final void setUseTimes(int i) {
        this.useTimes = i;
    }

    public static final class Companion {
        public final BufferBtm copy(BufferBtm bufferBtm) {
            return create(bufferBtm.getBtm(), bufferBtm.getStep(), bufferBtm.getPageId(), bufferBtm.getNodeId(), bufferBtm.getTreeId(), bufferBtm.getBtmShowId(), bufferBtm.getUseTimes(), bufferBtm.getTargetPagesBtm());
        }

        public final BufferBtm fromString(String str) {
            if (str != null && str.length() != 0) {
                JSONObject jSONObject = new JSONObject(str);
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("targetPagesBtm");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        Intrinsics.checkExpressionValueIsNotNull(strOptString, "it.optString(i)");
                        arrayList.add(strOptString);
                    }
                }
                Companion companion = BufferBtm.Companion;
                String strOptString2 = jSONObject.optString("btm");
                Intrinsics.checkExpressionValueIsNotNull(strOptString2, "optString(\"btm\")");
                int iOptInt = jSONObject.optInt("step");
                String strOptString3 = jSONObject.optString("pageId");
                Intrinsics.checkExpressionValueIsNotNull(strOptString3, "optString(\"pageId\")");
                String strOptString4 = jSONObject.optString("nodeId");
                String strOptString5 = jSONObject.optString("treeId");
                String strOptString6 = jSONObject.optString("btmShowId");
                Intrinsics.checkExpressionValueIsNotNull(strOptString6, "optString(\"btmShowId\")");
                return companion.create(strOptString2, iOptInt, strOptString3, strOptString4, strOptString5, strOptString6, jSONObject.optInt("useTimes"), arrayList);
            }
            return null;
        }

        public final BufferBtm create(String str, int i, String str2, String str3, String str4, String str5, int i2, List<String> list) {
            String str6 = str3;
            String str7 = str4;
            if (str6 == null) {
                str6 = "";
            }
            if (str7 == null) {
                str7 = "";
            }
            return new BufferBtm(str, i, str2, str6, str7, str5, i2, list);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BufferBtm(Parcel parcel) {
        String string = parcel.readString();
        string = string == null ? "" : string;
        int i = parcel.readInt();
        String string2 = parcel.readString();
        string2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        string3 = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        string4 = string4 == null ? "" : string4;
        String string5 = parcel.readString();
        this(string, i, string2, string3, string4, string5 == null ? "" : string5, parcel.readInt(), new ArrayList());
        parcel.readList(this.targetPagesBtm, String.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.btm);
        parcel.writeInt(this.step);
        parcel.writeString(this.pageId);
        parcel.writeString(this.nodeId);
        parcel.writeString(this.treeId);
        parcel.writeString(this.btmShowId);
        parcel.writeInt(this.useTimes);
        parcel.writeList(this.targetPagesBtm);
    }

    public BufferBtm(String str, int i, String str2, String str3, String str4, String str5, int i2, List<String> list) {
        this.btm = str;
        this.step = i;
        this.pageId = str2;
        this.nodeId = str3;
        this.treeId = str4;
        this.btmShowId = str5;
        this.useTimes = i2;
        this.targetPagesBtm = list;
        this.useTimes = Math.max(i2, 1);
    }
}
