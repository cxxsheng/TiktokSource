package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0geh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178160geh extends ViewModel {
    public String a;
    public String b;
    public List<String> c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public Pair<String, String> j;
    public Map<String, ? extends Object> k;
    public boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<Map<String, Object>> f2989m = new NextLiveData<>();
    public volatile boolean n;

    public final void Zk1(String str) {
        this.b = str;
    }

    public final void al1(String str) {
        this.d = str;
    }

    public final void bl1(String str) {
        this.f = str;
    }

    public final void cl1(Pair<String, String> pair) {
        this.j = pair;
    }

    public final void dl1(Map<String, ? extends Object> map) {
        this.k = map;
    }

    public final void el1(String str) {
        this.g = str;
    }

    public final void fl1(String str) {
        this.h = str;
    }

    public final void gl1(List<String> list) {
        this.c = list;
    }

    public final void hl1(String str) {
        this.a = str;
    }

    public final void il1(String str) {
        this.i = str;
    }

    public final void jl1(Map<String, ? extends Object> map) {
        this.n = true;
        this.f2989m.setValue(map);
    }

    public final String Yk1(NewRequestType requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        if (requestType != NewRequestType.PULL_REFRESH && requestType != NewRequestType.FIRST_BRUSH) {
            return this.e;
        }
        if (this.l) {
            return "";
        }
        return this.e;
    }
}
