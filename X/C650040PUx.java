package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvGroupViewModel;
import com.bytedance.live.datacontext.ConstantKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0PUx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650040PUx extends C1627510sLS {
    public static final C269190Aa2 o;
    public static final /* synthetic */ KProperty<Object>[] p;
    public final C951570alE b;
    public final C951570alE c;
    public final C951570alE d;
    public final C951570alE e;
    public final C951570alE f;
    public final C951570alE g;
    public final C951570alE h;
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f1949m;
    public final C951570alE n;

    public final InterfaceC1702406ep<KtvGroupViewModel> Zk1() {
        return (InterfaceC1702406ep) this.c.LIZ(this, p[1]);
    }

    public final InterfaceC1162204Zt<Integer> al1() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, p[10]);
    }

    public final InterfaceC1162204Zt<Integer> bl1() {
        return (InterfaceC1162204Zt) this.f1949m.LIZ(this, p[11]);
    }

    public final InterfaceC1616790s4A<Boolean> cl1() {
        return (InterfaceC1616790s4A) this.i.LIZ(this, p[7]);
    }

    public final InterfaceC1162704Zy<KtvPreviewSongsViewModel> dl1() {
        return (InterfaceC1162704Zy) this.b.LIZ(this, p[0]);
    }

    public final InterfaceC1162204Zt<Long> el1() {
        return (InterfaceC1162204Zt) this.f.LIZ(this, p[4]);
    }

    public final InterfaceC1162704Zy<Float> fl1() {
        return (InterfaceC1162704Zy) this.j.LIZ(this, p[8]);
    }

    public final InterfaceC1162204Zt<Map<Integer, Float>> gl1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, p[9]);
    }

    public final InterfaceC1162204Zt<Boolean> hl1() {
        return (InterfaceC1162204Zt) this.h.LIZ(this, p[6]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C650040PUx.class, "previewViewModel", "getPreviewViewModel()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C650040PUx.class, "ktvGroupViewModel", "getKtvGroupViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C650040PUx.class, "requestDownloadMusic", "getRequestDownloadMusic()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C650040PUx.class, "downloadProcess", "getDownloadProcess()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C650040PUx.class, "relevantLiveSongId", "getRelevantLiveSongId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C650040PUx.class, "relevantLiveSongName", "getRelevantLiveSongName()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C650040PUx.class, "isMidiOpened", "isMidiOpened()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C650040PUx.class, "originSwitch", "getOriginSwitch()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C650040PUx.class, "reportMidiScore", "getReportMidiScore()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(C650040PUx.class, "scoreMap", "getScoreMap()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(C650040PUx.class, "midiSingLyricsLineCount", "getMidiSingLyricsLineCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(C650040PUx.class, "midiTotalLyricsLineCount", "getMidiTotalLyricsLineCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(C650040PUx.class, "ktvRoomEnterGetOrderSongSuccess", "getKtvRoomEnterGetOrderSongSuccess()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl13);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13};
        o = new C269190Aa2();
    }

    public C650040PUx() {
        ALogger.i("checkKtvRoomContext", "KtvRoomContext init");
        C183Q.LIZ(C650040PUx.class, this);
        this.b = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.d = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.e = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.f = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.g = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        Boolean bool = Boolean.FALSE;
        this.h = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.i = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.j = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.k = C1606420rnR.LIZ(this, new LinkedHashMap(), AFLambdaS390S0000000_32.get$arr$(332));
        this.l = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.f1949m = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.n = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
    }

    public final Disposable il1(Consumer<Boolean> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeKtvRoomEnterGetOrderSongSuccess:---");
        sb.append(this);
        ALogger.i("checkKtvRoomContext", StringBuilderCache.release(sb));
        Disposable disposableSubscribe = ((InterfaceC1162204Zt) this.n.LIZ(this, p[12])).onValueChanged().subscribe(consumer);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
