package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public class DrivePathV2 extends Path {
    public static final Parcelable.Creator<DrivePathV2> CREATOR = new Parcelable.Creator<DrivePathV2>() { // from class: com.amap.api.services.route.DrivePathV2.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DrivePathV2[] newArray(int i) {
            return null;
        }

        public static DrivePathV2 a(Parcel parcel) {
            return new DrivePathV2(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DrivePathV2 createFromParcel(Parcel parcel) {
            return a(parcel);
        }
    };
    public String a;
    public List<DriveStepV2> b;
    public int c;
    public Cost d;
    public ElecConsumeInfo e;
    public List<ChargeStationInfo> f;

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<ChargeStationInfo> getChargeStationInfo() {
        return this.f;
    }

    public Cost getCost() {
        return this.d;
    }

    public ElecConsumeInfo getElecConsumeInfo() {
        return this.e;
    }

    public int getRestriction() {
        return this.c;
    }

    public List<DriveStepV2> getSteps() {
        return this.b;
    }

    public String getStrategy() {
        return this.a;
    }

    public DrivePathV2() {
        this.b = new ArrayList();
        this.f = new ArrayList();
    }

    public void setChargeStationInfo(List<ChargeStationInfo> list) {
        this.f = list;
    }

    public void setCost(Cost cost) {
        this.d = cost;
    }

    public void setElecConsumeInfo(ElecConsumeInfo elecConsumeInfo) {
        this.e = elecConsumeInfo;
    }

    public void setRestriction(int i) {
        this.c = i;
    }

    public void setSteps(List<DriveStepV2> list) {
        this.b = list;
    }

    public void setStrategy(String str) {
        this.a = str;
    }

    public DrivePathV2(Parcel parcel) {
        super(parcel);
        this.b = new ArrayList();
        this.f = new ArrayList();
        this.a = parcel.readString();
        this.b = parcel.createTypedArrayList(DriveStepV2.CREATOR);
    }

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.b);
    }
}
