package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.02J2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02J2<V> implements Callable {
    public final /* synthetic */ EventMapBuilder a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public C02J2(EventMapBuilder eventMapBuilder, int i, String str, String str2) {
        this.a = eventMapBuilder;
        this.b = i;
        this.c = str;
        this.d = str2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.a.appendParam("code", this.b);
        this.a.appendParam("url", this.c);
        this.a.appendParam("page_type", this.d);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_web_transcode_fail", this.a.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobSearchWebTranscodeFail$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }
}
