package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.playable.InteractivePlayableVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19IT, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19IT implements QModel {
    public final Fragment a;
    public final Aweme b;
    public final boolean c;
    public final boolean d;
    public final Function1<Integer, Unit> e;
    public final Function1<Aweme, Unit> f;
    public final Function2<Aweme, Long, Unit> g;
    public final Function1<Boolean, Unit> h;
    public final C1653660t1d i;
    public final Function2<String, JSONObject, Unit> j;
    public final ViewGroup k;
    public final Function2<Integer, Integer, Unit> l;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C19IT(Fragment fragment, Aweme aweme, boolean z, boolean z2, Function1 function1, Function1 function12, Function2 function2, Function1 function13, Function2 logAdPlayerEvent, ViewGroup viewGroup, Function2 function22) {
        C1653660t1d isResumedFromOtherVideo = InteractivePlayableVideoViewHolder.u4;
        Intrinsics.checkNotNullParameter(isResumedFromOtherVideo, "isResumedFromOtherVideo");
        Intrinsics.checkNotNullParameter(logAdPlayerEvent, "logAdPlayerEvent");
        this.a = fragment;
        this.b = aweme;
        this.c = z;
        this.d = z2;
        this.e = function1;
        this.f = function12;
        this.g = function2;
        this.h = function13;
        this.i = isResumedFromOtherVideo;
        this.j = logAdPlayerEvent;
        this.k = viewGroup;
        this.l = function22;
    }
}
