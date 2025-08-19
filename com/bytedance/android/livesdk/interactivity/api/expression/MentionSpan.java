package com.bytedance.android.livesdk.interactivity.api.expression;

import X.C1584090rDQ;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.style.ForegroundColorSpan;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.widget.text.ILiveSpan;
import com.bytedance.android.livesdk.interactivity.api.expression.MentionSpan;

/* loaded from: classes27.dex */
public class MentionSpan extends ForegroundColorSpan implements ILiveSpan {
    public static final Parcelable.Creator<MentionSpan> CREATOR = new Parcelable.Creator<MentionSpan>() { // from class: X.0rvy
        @Override // android.os.Parcelable.Creator
        public final MentionSpan[] newArray(int i) {
            return new MentionSpan[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MentionSpan createFromParcel(Parcel parcel) {
            return new MentionSpan(parcel);
        }
    };
    public final IBaseUser a;
    public final String b;
    public final String c;
    public final TextExtraStruct d;
    public final String e;
    public final boolean f;

    @Override // com.bytedance.android.live.core.widget.text.ILiveSpan
    public final int LIZ() {
        return 4;
    }

    @Override // com.bytedance.android.live.core.widget.text.ILiveSpan
    public final boolean canIgnoreEmojiSpanReplace() {
        return true;
    }

    @Override // android.text.style.ForegroundColorSpan, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.live.core.widget.text.ILiveSpan
    public final String getDesc() {
        return this.c;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        String str = this.b;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.c;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        TextExtraStruct textExtraStruct = this.d;
        if (textExtraStruct != null) {
            iHashCode3 = textExtraStruct.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str3 = this.e;
        if (str3 != null) {
            iHashCode4 = str3.hashCode();
        }
        return i3 + iHashCode4;
    }

    public MentionSpan(C1584090rDQ c1584090rDQ) {
        super(c1584090rDQ.LIZ);
        this.e = "";
        this.f = false;
        this.b = c1584090rDQ.LIZJ;
        this.c = c1584090rDQ.LIZIZ;
        this.e = c1584090rDQ.LIZLLL;
        this.a = c1584090rDQ.LJ;
        TextExtraStruct textExtraStruct = new TextExtraStruct();
        this.d = textExtraStruct;
        textExtraStruct.setUserId(c1584090rDQ.LIZJ);
        textExtraStruct.setWebcastUid(c1584090rDQ.LIZJ);
        textExtraStruct.setUser(c1584090rDQ.LJ);
        this.f = c1584090rDQ.LJFF;
    }

    public MentionSpan(Parcel parcel) {
        super(parcel);
        this.e = "";
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = (TextExtraStruct) parcel.readParcelable(TextExtraStruct.class.getClassLoader());
        this.e = parcel.readString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MentionSpan mentionSpan = (MentionSpan) obj;
        String str = this.b;
        if (str != null) {
            if (!str.equals(mentionSpan.b)) {
                return false;
            }
        } else if (mentionSpan.b != null) {
            return false;
        }
        String str2 = this.c;
        if (str2 != null) {
            if (!str2.equals(mentionSpan.c)) {
                return false;
            }
        } else if (mentionSpan.c != null) {
            return false;
        }
        TextExtraStruct textExtraStruct = this.d;
        if (textExtraStruct != null) {
            if (!textExtraStruct.equals(mentionSpan.d)) {
                return false;
            }
        } else if (mentionSpan.d != null) {
            return false;
        }
        String str3 = this.e;
        String str4 = mentionSpan.e;
        if (str3 != null) {
            return str3.equals(str4);
        }
        if (str4 == null) {
            return true;
        }
        return false;
    }

    @Override // android.text.style.ForegroundColorSpan, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeParcelable(this.d, i);
        parcel.writeString(this.e);
    }
}
