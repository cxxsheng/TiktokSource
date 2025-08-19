package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325200kTr extends C1325210kTs {

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f3174m;
    public final MutableLiveData n;
    public final MutableLiveData<C19815712Ye> o;
    public final MutableLiveData p;
    public final MutableLiveData<User> q;
    public final MutableLiveData r;
    public final MutableLiveData<C1325190kTq> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData f3175t;
    public final MutableLiveData<Boolean> u;
    public final MutableLiveData<Boolean> v;

    public final boolean Yk1() {
        C1325190kTq value = this.s.getValue();
        if (value != null) {
            return value.LJJ();
        }
        return false;
    }

    public C1325200kTr() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.f3174m = mutableLiveData;
        this.n = mutableLiveData;
        MutableLiveData<C19815712Ye> mutableLiveData2 = new MutableLiveData<>();
        this.o = mutableLiveData2;
        this.p = mutableLiveData2;
        MutableLiveData<User> mutableLiveData3 = new MutableLiveData<>();
        this.q = mutableLiveData3;
        this.r = mutableLiveData3;
        MutableLiveData<C1325190kTq> mutableLiveData4 = new MutableLiveData<>();
        this.s = mutableLiveData4;
        this.f3175t = mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>();
        this.u = mutableLiveData5;
        this.v = mutableLiveData5;
    }

    public final void Zk1(boolean z, Integer num, String mvId, String str, String str2, int i, boolean z2) {
        String str3;
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str4 = "0";
        if (z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("status", str3);
        if (!z) {
            eventMapBuilderNewBuilder.appendParam("error_code", num);
            eventMapBuilderNewBuilder.appendParam("error_msg", str);
            eventMapBuilderNewBuilder.appendParam("log_id", str2);
        }
        eventMapBuilderNewBuilder.appendParam("mv_id", mvId);
        eventMapBuilderNewBuilder.appendParam("type", 13);
        if (z2) {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("operation_type", str4);
        TrackerAttributionWrapper.LIZJ("mv_template_collection_error_state", "com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailInfoVM", "com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailInfoVM", "monitorCollect", "(ZLjava/lang/String;IZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "0", eventMapBuilderNewBuilder.builder());
    }
}
