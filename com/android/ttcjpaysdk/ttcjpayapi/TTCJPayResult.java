package com.android.ttcjpaysdk.ttcjpayapi;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes21.dex */
public class TTCJPayResult implements Parcelable {
    public static final Parcelable.Creator<TTCJPayResult> CREATOR = new Parcelable.Creator<TTCJPayResult>() { // from class: com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TTCJPayResult[] newArray(int i) {
            return new TTCJPayResult[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TTCJPayResult createFromParcel(Parcel parcel) {
            return new TTCJPayResult(parcel);
        }
    };
    public Map<String, String> mCallBackInfo;
    public volatile int mCode;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Map<String, String> getCallBackInfo() {
        return this.mCallBackInfo;
    }

    public int getCode() {
        return this.mCode;
    }

    public TTCJPayResult() {
        this.mCode = 104;
    }

    public boolean isCancelPayResult() {
        if (104 == this.mCode) {
            return true;
        }
        return false;
    }

    public boolean isForground() {
        if (117 == this.mCode) {
            return true;
        }
        return false;
    }

    public boolean isInsufficientBalancePayResult() {
        if (113 == this.mCode) {
            return true;
        }
        return false;
    }

    public void setCallBackInfo(Map<String, String> map) {
        this.mCallBackInfo = map;
    }

    public void setCode(int i) {
        this.mCode = i;
    }

    public TTCJPayResult(int i) {
        this.mCode = 104;
        this.mCode = i;
    }

    public TTCJPayResult(Parcel parcel) {
        this.mCode = 104;
        this.mCode = parcel.readInt();
        this.mCallBackInfo = parcel.readHashMap(HashMap.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mCode);
        parcel.writeMap(this.mCallBackInfo);
    }
}
