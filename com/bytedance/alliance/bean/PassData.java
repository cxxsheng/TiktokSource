package com.bytedance.alliance.bean;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.alliance.bean.PassData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes3.dex */
public class PassData implements Parcelable {
    public static final Parcelable.Creator<PassData> CREATOR = new Parcelable.Creator<PassData>() { // from class: X.0HWQ
        @Override // android.os.Parcelable.Creator
        public final PassData[] newArray(int i) {
            return new PassData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PassData createFromParcel(Parcel parcel) {
            return new PassData(parcel);
        }
    };

    @SerializedName("wakeup_device_id")
    public String a;

    @SerializedName("wakeup_aid")
    public String b;

    @SerializedName("session_id")
    public String c;

    @SerializedName("alliance_sdk_version_code")
    public String d;

    @SerializedName("alliance_sdk_version_name")
    public String e;

    @SerializedName("use_compose_data")
    public String f;

    @SerializedName("compose_data_sign")
    public String g;

    @SerializedName("compose_data")
    public String h;

    @SerializedName("source_app_package")
    public String i;

    @SerializedName("source_app_name")
    public String j;

    @SerializedName("passthrough_data")
    public String k;

    @SerializedName("need_improve_process_adj")
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("isolation")
    public boolean f5231m;

    @SerializedName("isolation_mode")
    public String n;

    @SerializedName("not_report_terminate_event")
    public boolean o;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public PassData() {
    }

    public PassData(Parcel parcel) {
        boolean z;
        boolean z2;
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.l = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f5231m = z2;
        this.n = parcel.readString();
        this.o = parcel.readByte() != 0;
    }

    public PassData(Bundle bundle) {
        this.a = bundle.getString("wakeup_device_id");
        this.b = bundle.getString("wakeup_aid");
        this.c = bundle.getString("session_id");
        this.d = bundle.getString("alliance_sdk_version_code");
        this.e = bundle.getString("alliance_sdk_version_name");
        this.f = bundle.getString("use_compose_data");
        this.g = bundle.getString("compose_data_sign");
        this.h = bundle.getString("compose_data");
        this.i = bundle.getString("source_app_package");
        this.j = bundle.getString("source_app_name");
        this.k = bundle.getString("passthrough_data");
        this.l = TextUtils.equals(bundle.getString("need_improve_process_adj"), ProfileManager.VERSION);
        this.f5231m = TextUtils.equals(bundle.getString("isolation"), ProfileManager.VERSION);
        this.n = bundle.getString("isolation_mode", "0");
        this.o = TextUtils.equals(bundle.getString("not_report_terminate_event"), ProfileManager.VERSION);
    }

    public PassData(Uri uri) {
        this.a = uri.getQueryParameter("wakeup_device_id");
        this.b = uri.getQueryParameter("wakeup_aid");
        this.c = uri.getQueryParameter("session_id");
        this.d = uri.getQueryParameter("alliance_sdk_version_code");
        this.e = uri.getQueryParameter("alliance_sdk_version_name");
        this.f = uri.getQueryParameter("use_compose_data");
        this.g = uri.getQueryParameter("compose_data_sign");
        this.h = uri.getQueryParameter("compose_data");
        this.i = uri.getQueryParameter("source_app_package");
        this.j = uri.getQueryParameter("source_app_name");
        this.k = uri.getQueryParameter("passthrough_data");
        this.l = TextUtils.equals(uri.getQueryParameter("need_improve_process_adj"), ProfileManager.VERSION);
        this.f5231m = TextUtils.equals(uri.getQueryParameter("isolation"), ProfileManager.VERSION);
        String queryParameter = uri.getQueryParameter("isolation_mode");
        this.n = queryParameter;
        if (TextUtils.isEmpty(queryParameter)) {
            this.n = "0";
        }
        this.o = TextUtils.equals(uri.getQueryParameter("not_report_terminate_event"), ProfileManager.VERSION);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f5231m ? (byte) 1 : (byte) 0);
        parcel.writeString(this.n);
        parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
    }
}
