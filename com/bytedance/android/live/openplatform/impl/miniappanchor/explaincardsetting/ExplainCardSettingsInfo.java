package com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.GetPresetCardResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class ExplainCardSettingsInfo implements Parcelable {
    public static final Parcelable.Creator<ExplainCardSettingsInfo> CREATOR = new Parcelable.Creator<ExplainCardSettingsInfo>() { // from class: X.0oGf
        @Override // android.os.Parcelable.Creator
        public final ExplainCardSettingsInfo[] newArray(int i) {
            return new ExplainCardSettingsInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ExplainCardSettingsInfo createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ShelfMicroAppInfo shelfMicroAppInfo = (ShelfMicroAppInfo) parcel.readParcelable(ExplainCardSettingsInfo.class.getClassLoader());
            ShelfCardInfo shelfCardInfo = (ShelfCardInfo) parcel.readParcelable(ExplainCardSettingsInfo.class.getClassLoader());
            String string = parcel.readString();
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            return new ExplainCardSettingsInfo(shelfMicroAppInfo, shelfCardInfo, string, z, z2, parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt());
        }
    };

    @SerializedName("shelfMicroAppInfo")
    public final ShelfMicroAppInfo a;

    @SerializedName("shelfCardInfo")
    public final ShelfCardInfo b;

    @SerializedName("homePath")
    public final String c;

    @SerializedName("isShelf")
    public final boolean d;

    @SerializedName("isEdit")
    public final boolean e;

    @SerializedName("mountType")
    public final int f;

    @SerializedName("openExtra")
    public final String g;

    @SerializedName("mp_live_channel")
    public final String h;

    @SerializedName("card_position")
    public final int i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExplainCardSettingsInfo)) {
            return false;
        }
        ExplainCardSettingsInfo explainCardSettingsInfo = (ExplainCardSettingsInfo) obj;
        return Intrinsics.areEqual(this.a, explainCardSettingsInfo.a) && Intrinsics.areEqual(this.b, explainCardSettingsInfo.b) && Intrinsics.areEqual(this.c, explainCardSettingsInfo.c) && this.d == explainCardSettingsInfo.d && this.e == explainCardSettingsInfo.e && this.f == explainCardSettingsInfo.f && Intrinsics.areEqual(this.g, explainCardSettingsInfo.g) && Intrinsics.areEqual(this.h, explainCardSettingsInfo.h) && this.i == explainCardSettingsInfo.i;
    }

    public final int hashCode() {
        ShelfMicroAppInfo shelfMicroAppInfo = this.a;
        int iHashCode = (shelfMicroAppInfo == null ? 0 : shelfMicroAppInfo.hashCode()) * 31;
        ShelfCardInfo shelfCardInfo = this.b;
        int iHashCode2 = (iHashCode + (shelfCardInfo == null ? 0 : shelfCardInfo.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + (this.d ? 1231 : 1237)) * 31) + (this.e ? 1231 : 1237)) * 31) + this.f) * 31;
        String str2 = this.g;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        return ((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExplainCardSettingsInfo(shelfMicroAppInfo=");
        sb.append(this.a);
        sb.append(", shelfCardInfo=");
        sb.append(this.b);
        sb.append(", homePath=");
        sb.append(this.c);
        sb.append(", isShelf=");
        sb.append(this.d);
        sb.append(", isEdit=");
        sb.append(this.e);
        sb.append(", mountType=");
        sb.append(this.f);
        sb.append(", openExtra=");
        sb.append(this.g);
        sb.append(", mpLiveChannel=");
        sb.append(this.h);
        sb.append(", cardPosition=");
        sb.append(this.i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.a, i);
        dest.writeParcelable(this.b, i);
        dest.writeString(this.c);
        dest.writeInt(this.d ? 1 : 0);
        dest.writeInt(this.e ? 1 : 0);
        dest.writeInt(this.f);
        dest.writeString(this.g);
        dest.writeString(this.h);
        dest.writeInt(this.i);
    }

    public final int LIZJ() {
        return this.i;
    }

    public final String LIZLLL() {
        return this.c;
    }

    public final int LJ() {
        return this.f;
    }

    public final ShelfMicroAppInfo LJFF() {
        return this.a;
    }

    public final boolean LJI() {
        return this.e;
    }

    public final boolean LJII() {
        return this.d;
    }

    public ExplainCardSettingsInfo() {
        this(null, null, null, false, false, ShelfInfo.MountType.UnsetMount.getValue(), null, null, -1);
    }

    public final ShelfInfo LJIIIIZZ() {
        List listMutableListOf;
        ShelfMicroAppInfo shelfMicroAppInfo = this.a;
        ShelfCardInfo shelfCardInfo = this.b;
        if (shelfCardInfo != null) {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(shelfCardInfo);
        } else {
            listMutableListOf = null;
        }
        return new ShelfInfo(shelfMicroAppInfo, listMutableListOf, 0L, 0L, 0L, 0, this.f, null, null, null, null, 0, 0, null, null, null, false, this.g, this.c, this.h);
    }

    public static ExplainCardSettingsInfo LIZ(ExplainCardSettingsInfo explainCardSettingsInfo, ShelfCardInfo shelfCardInfo) {
        ShelfMicroAppInfo shelfMicroAppInfo = explainCardSettingsInfo.a;
        String str = explainCardSettingsInfo.c;
        boolean z = explainCardSettingsInfo.d;
        boolean z2 = explainCardSettingsInfo.e;
        int i = explainCardSettingsInfo.f;
        String str2 = explainCardSettingsInfo.g;
        String str3 = explainCardSettingsInfo.h;
        int i2 = explainCardSettingsInfo.i;
        explainCardSettingsInfo.getClass();
        return new ExplainCardSettingsInfo(shelfMicroAppInfo, shelfCardInfo, str, z, z2, i, str2, str3, i2);
    }

    public final ExplainCardSettingsInfo LIZIZ(GetPresetCardResponse data, final String str, String str2) throws JSONException {
        String strLJIJ;
        Object next;
        Pair pair;
        Intrinsics.checkNotNullParameter(data, "data");
        final String strLIZIZ = data.LIZIZ();
        final String strLJFF = data.LJFF();
        ShelfCardInfo shelfCardInfo = this.b;
        ShelfCardInfo shelfCardInfoLJFF = null;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (shelfCardInfo != null) {
            strLJIJ = shelfCardInfo.LJIJ();
        } else {
            strLJIJ = null;
        }
        int i = 0;
        Iterator it = SequencesKt__SequencesKt.sequenceOf(new Function0<Pair<? extends Integer, ? extends String>>() { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo$fillInfo$defaultSelectedCoverTypeAndUrl$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends String> invoke() {
                return TuplesKt.to(4, strLIZIZ);
            }
        }, new Function0<Pair<? extends Integer, ? extends String>>() { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo$fillInfo$defaultSelectedCoverTypeAndUrl$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends String> invoke() {
                return TuplesKt.to(1, strLJFF);
            }
        }, new Function0<Pair<? extends Integer, ? extends String>>() { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo$fillInfo$defaultSelectedCoverTypeAndUrl$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends String> invoke() {
                return TuplesKt.to(2, str);
            }
        }).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (IsNotNullOrEmptyKt.isNotNullOrEmpty((String) ((Pair) ((Function0) next).invoke()).getSecond())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Function0 function0 = (Function0) next;
        if (function0 == null || (pair = (Pair) function0.invoke()) == null) {
            pair = TuplesKt.to(3, strLJIJ);
        }
        ShelfCardInfo shelfCardInfo2 = this.b;
        if (shelfCardInfo2 != null) {
            int iIntValue = ((Number) pair.getFirst()).intValue();
            String str3 = (String) pair.getSecond();
            String strLIZJ = data.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = this.b.LJIJI();
            }
            try {
                String strLJIILJJIL = this.b.LJIILJJIL();
                if (strLJIILJJIL == null) {
                    strLJIILJJIL = "{}";
                }
                JSONObject jSONObject = new JSONObject(strLJIILJJIL);
                JSONObject jSONObject2 = new JSONObject();
                if (data.LJIIIIZZ()) {
                    i = 1;
                }
                jSONObject2.put("is_default_cover_from_cache", i);
                jSONObject2.put("is_default_title_from_cache", data.LJIIIZ() ? 1 : 0);
                jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.exp8.exp34", "fil1i", "org/json/JSONException", ProfileManager.VERSION);
            }
            shelfCardInfoLJFF = ShelfCardInfo.LJFF(shelfCardInfo2, null, strLIZJ, str3, null, false, null, 0L, 0, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, data.LJI(), 0, null, strLJFF, str, str2, strLJIJ, iIntValue, 0, 528416743, 4);
        }
        return LIZ(this, shelfCardInfoLJFF);
    }

    public ExplainCardSettingsInfo(ShelfMicroAppInfo shelfMicroAppInfo, ShelfCardInfo shelfCardInfo, String str, boolean z, boolean z2, int i, String str2, String str3, int i2) {
        this.a = shelfMicroAppInfo;
        this.b = shelfCardInfo;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = i;
        this.g = str2;
        this.h = str3;
        this.i = i2;
    }
}
