package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qJA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549210qJA {

    @SerializedName("channel_name")
    public String LIZ;

    @SerializedName("preload_status")
    public boolean LIZIZ;

    @SerializedName("resource_info")
    public C1549260qJF LIZJ;

    @SerializedName("load_urls")
    public ArrayList<String> LIZLLL;

    @SerializedName("preload_success_requests")
    public ArrayList<C1549250qJE> LJ;

    @SerializedName("preload_fail_requests")
    public ArrayList<C1549250qJE> LJFF;

    public final void LJI() {
        this.LIZIZ = true;
    }

    public final ArrayList<String> LIZ() {
        return this.LIZLLL;
    }

    public final ArrayList<C1549250qJE> LIZIZ() {
        return this.LJFF;
    }

    public final ArrayList<C1549250qJE> LIZJ() {
        return this.LJ;
    }

    public final C1549260qJF LIZLLL() {
        return this.LIZJ;
    }

    public C1549210qJA() {
        this("", false, new C1549260qJF(0, 0, 0), new ArrayList(), new ArrayList(), new ArrayList());
    }

    public final void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final void LJFF(ArrayList<C1549250qJE> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.LJFF = arrayList;
    }

    public C1549210qJA(String channelName, boolean z, C1549260qJF resourceInfo, ArrayList<String> loadUrls, ArrayList<C1549250qJE> preloadSuccessRequests, ArrayList<C1549250qJE> preloadFailRequests) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        Intrinsics.checkNotNullParameter(loadUrls, "loadUrls");
        Intrinsics.checkNotNullParameter(preloadSuccessRequests, "preloadSuccessRequests");
        Intrinsics.checkNotNullParameter(preloadFailRequests, "preloadFailRequests");
        this.LIZ = channelName;
        this.LIZIZ = z;
        this.LIZJ = resourceInfo;
        this.LIZLLL = loadUrls;
        this.LJ = preloadSuccessRequests;
        this.LJFF = preloadFailRequests;
    }
}
