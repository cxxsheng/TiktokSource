package com.bytedance.alliance.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.alliance.bean.WakeUpLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class WakeUpLog implements Parcelable {
    public static final Parcelable.Creator<WakeUpLog> CREATOR = new Parcelable.Creator<WakeUpLog>() { // from class: X.0HW0
        @Override // android.os.Parcelable.Creator
        public final WakeUpLog[] newArray(int i) {
            return new WakeUpLog[i];
        }

        @Override // android.os.Parcelable.Creator
        public final WakeUpLog createFromParcel(Parcel parcel) {
            return new WakeUpLog(parcel);
        }
    };
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public JSONObject f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public WakeUpLog() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WakeUpLog:{wakeMethod:");
        sb.append(this.a);
        sb.append(",packageName:");
        sb.append(this.b);
        sb.append(",partnerName:");
        sb.append(this.c);
        sb.append(",sessionId:");
        sb.append(this.d);
        sb.append(",componentName:");
        sb.append(this.e);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public WakeUpLog(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        try {
            this.f = new JSONObject(parcel.readString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.be.WakeUpLog", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            this.f = null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        JSONObject jSONObject = this.f;
        if (jSONObject == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        parcel.writeString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
