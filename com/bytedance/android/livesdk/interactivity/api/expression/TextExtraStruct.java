package com.bytedance.android.livesdk.interactivity.api.expression;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.interactivity.api.expression.TextExtraStruct;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes27.dex */
public class TextExtraStruct implements Parcelable, Serializable, Cloneable {
    public static final Parcelable.Creator<TextExtraStruct> CREATOR = new Parcelable.Creator<TextExtraStruct>() { // from class: X.0rvz
        @Override // android.os.Parcelable.Creator
        public final TextExtraStruct[] newArray(int i) {
            return new TextExtraStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextExtraStruct createFromParcel(Parcel parcel) {
            return new TextExtraStruct(parcel);
        }
    };
    public boolean boldText;
    public int color;
    public Object customSpan;
    public int end;
    public HashMap<String, Object> extraParams;
    public int start;
    public IBaseUser user;
    public String userId;
    public String webcastUid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TextExtraStruct() {
    }

    public int getColor() {
        return this.color;
    }

    public Object getCustomSpan() {
        return this.customSpan;
    }

    public int getEnd() {
        return this.end;
    }

    public int getStart() {
        return this.start;
    }

    public IBaseUser getUser() {
        return this.user;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getWebcastUid() {
        return this.webcastUid;
    }

    public boolean isBoldText() {
        return this.boldText;
    }

    public int hashCode() {
        int iHashCode;
        String str = this.userId;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return 0 + iHashCode;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public TextExtraStruct m307clone() {
        try {
            return (TextExtraStruct) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.exp11.tex49", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public void setBoldText(boolean z) {
        this.boldText = z;
    }

    public void setColor(int i) {
        this.color = i;
    }

    public void setCustomSpan(Object obj) {
        this.customSpan = obj;
    }

    public void setEnd(int i) {
        this.end = i;
    }

    public void setStart(int i) {
        this.start = i;
    }

    public void setUser(IBaseUser iBaseUser) {
        this.user = iBaseUser;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setWebcastUid(String str) {
        this.webcastUid = str;
    }

    public TextExtraStruct(Parcel parcel) {
        this.start = parcel.readInt();
        this.end = parcel.readInt();
        this.userId = parcel.readString();
        this.webcastUid = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextExtraStruct)) {
            return false;
        }
        return Objects.equals(this.userId, ((TextExtraStruct) obj).userId);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.start);
        parcel.writeInt(this.end);
        parcel.writeString(this.userId);
        parcel.writeString(this.webcastUid);
    }
}
