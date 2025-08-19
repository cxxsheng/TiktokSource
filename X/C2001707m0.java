package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07m0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2001707m0 extends ViewModel {
    public static final /* synthetic */ int h = 0;
    public String a = "";
    public boolean b = true;
    public boolean c;
    public boolean d;
    public String e;
    public int f;
    public final NextLiveData<Pair<String, Boolean>> g;

    public C2001707m0() {
        NextLiveData<Pair<String, Boolean>> nextLiveData = new NextLiveData<>();
        nextLiveData.postValue(new Pair<>("", null));
        this.g = nextLiveData;
    }

    public final void clearData() {
        ALog.i("InterceptVideoPlay", "intercept clear data execute");
        this.a = "";
        this.b = true;
        this.f = 0;
        this.e = null;
        this.g.postValue(new Pair<>("", null));
    }

    public final void Zk1() {
        this.f++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("owner=");
        sb.append(this.a);
        sb.append(" intercept times = ");
        sb.append(this.f);
        ALog.i("InterceptVideoPlay", StringBuilderCache.release(sb));
    }

    public final String toString() {
        String first;
        boolean zBooleanValue;
        Boolean second;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("owner=");
        sb.append(this.a);
        sb.append(", isPlayingWhenPause=");
        sb.append(this.b);
        sb.append(", interceptCount=");
        sb.append(this.f);
        sb.append(", eventType=");
        Pair<String, Boolean> value = this.g.getValue();
        if (value == null || (first = value.getFirst()) == null) {
            first = "";
        }
        sb.append(first);
        sb.append(", isShowing=");
        Pair<String, Boolean> value2 = this.g.getValue();
        if (value2 != null && (second = value2.getSecond()) != null) {
            zBooleanValue = second.booleanValue();
        } else {
            zBooleanValue = false;
        }
        sb.append(zBooleanValue);
        return StringBuilderCache.release(sb);
    }

    public final boolean Yk1(String str) {
        Boolean second;
        Pair<String, Boolean> value;
        Boolean second2;
        String str2 = this.e;
        if (str2 != null && str2.length() != 0 && str != null && str.length() != 0) {
            if (!Intrinsics.areEqual(str, this.e) || (value = this.g.getValue()) == null || (second2 = value.getSecond()) == null) {
                return false;
            }
            return second2.booleanValue();
        }
        Pair<String, Boolean> value2 = this.g.getValue();
        if (value2 == null || (second = value2.getSecond()) == null) {
            return false;
        }
        return second.booleanValue();
    }
}
