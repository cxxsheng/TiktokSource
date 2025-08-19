package X;

import android.content.Context;
import com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle;
import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qyV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574840qyV {
    public InterfaceC1574150qxO LIZ;
    public C1525440pgp LIZIZ;
    public IHostResourceLoadDepend LIZJ;
    public Map<String, Object> LIZLLL;
    public ILokiComponentLifeCycle LJ;
    public List<? extends Object> LJFF;
    public InterfaceC1559530qZo LJI;
    public C1574080qxH LJII;
    public Map<String, ? extends List<String>> LJIIIIZZ;
    public final Context LJIIIZ;
    public final C1574930qye LJIIJ;
    public final C1574470qxu LJIIJJI;
    public final String LJIIL;

    public C1574840qyV(Context context, C1574930qye lokiModel, C1574470qxu lokiContainer, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lokiModel, "lokiModel");
        Intrinsics.checkNotNullParameter(lokiContainer, "lokiContainer");
        this.LJIIIZ = context;
        this.LJIIJ = lokiModel;
        this.LJIIJJI = lokiContainer;
        this.LJIIL = str;
        this.LJFF = CollectionsKt__CollectionsKt.emptyList();
        this.LJII = C1574080qxH.LJI;
    }
}
