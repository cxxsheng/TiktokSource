package com.bytedance.android.livesdk.config.ai;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes16.dex */
public final class LiveHARConfig {

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("har_report_enable")
    public boolean LIZIZ;

    @SerializedName("event_trigger_list")
    public ArrayList<String> LIZJ;

    @SerializedName("timer_trigger_enable")
    public boolean LIZLLL;

    @SerializedName("timer_trigger_interval")
    public long LJ;

    @SerializedName("event_trigger_interval")
    public long LJFF;

    @SerializedName("add_predict_listener_enable")
    public boolean LJI;
    public final boolean LJII;

    public final long LIZ() {
        return this.LJFF;
    }

    public final ArrayList<String> LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LJ;
    }

    public final boolean getAddPredictListenerEnable() {
        return this.LJI;
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public LiveHARConfig() {
        boolean z;
        ArrayList<String> arrayList = new ArrayList<>();
        this.LIZJ = arrayList;
        this.LJ = 15000L;
        this.LJFF = 15000L;
        this.LJI = true;
        if (arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.LJII = true ^ z;
    }
}
